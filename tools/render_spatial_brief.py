#!/usr/bin/env python3
"""Render a reviewed companion brief for a valid spatial manifest; no media sharing."""
from __future__ import annotations
import argparse
import json
from pathlib import Path

if __package__:
    from .handoff_instructions import provenance, instructions
    from .validate_spatial_composition import validate
else:
    from handoff_instructions import provenance, instructions
    from validate_spatial_composition import validate


def render_brief(packet: dict, host_name: str, version: str | None = None) -> str:
    errors = validate(packet)
    if errors:
        raise ValueError("Invalid spatial manifest: " + "; ".join(errors))
    if not host_name.strip():
        raise ValueError("A public host display name is required.")
    # No raw file paths, assets or manifest content are added to the brief. The
    # separately reviewed manifest and selected images are the actual context.
    return (
        provenance(host_name.strip(), version) + "\n\n"
        "Application-authored task: Produce a photorealistic concept visualization from "
        "the separately reviewed spatial manifest and selected source/reference images. "
        "Treat supplied annotations, selected operations and instructions as host-provided "
        "context; actual user selections only where separately identified. Treat overlays "
        "as annotation maps, preserve unmarked areas, perspective and unrelated equipment, "
        "use supplied assets without invented product details, and retain the original. "
        "Ask if inputs are missing, contradictory or materially ambiguous. Return a saveable "
        "image and explain unresolved changes; never claim engineering, compliance, "
        "installation feasibility or actual import. The host independently validates and "
        "reviews manual return.\n\n" + instructions("creative")
    )


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("manifest", type=Path)
    parser.add_argument("--app-name", required=True)
    parser.add_argument("--app-version")
    args = parser.parse_args()
    try:
        print(render_brief(json.loads(args.manifest.read_text(encoding="utf-8")),
                           args.app_name, args.app_version))
    except (OSError, ValueError) as exc:
        parser.exit(1, f"{exc}\n")


if __name__ == "__main__":
    main()
