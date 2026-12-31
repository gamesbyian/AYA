# Structured Artifact Handoff · portable schema-driven output profile

**Shared authoring:** use the [Common Packet Authoring Standard](packet/AUTHORING_STANDARD.md), [Structured profile](packet/PROFILES.md#structured-artifact) and [Module Portability Standard](MODULE_PORTABILITY.md). The host supplies its own verified schema, field semantics, dependencies, actual import route and version constraints. AYA's profile does not know any host-specific recipe format.

**Implementation status:** the **unpublished Android source SDK** now provides `AyaStructuredTask`, `AyaStructuredKitVerifier`, `Aya.launchStructuredBundled()` and `AyaComponentAction.Structured`. The launcher uses the canonical installed-version AYA-RAS guard, a second exact-version kit check, editable local review, and deliberate Copy/Share; no host importer, automatic reply retrieval, browser/PWA adapter, third-party assistant attachment acceptance, physical-device or publicly distributed library is implied. Browser/PWA developers may independently implement the one-way convention using their platform's APIs.

## Purpose and suitable hosts

Any app that imports machine-readable files can give a user its verified file contract so a chosen agent can prepare a compatible artifact. Examples include procedural graphics presets, animation timelines, editor layouts, chart configurations, scene descriptions, audio-effect presets, and application configuration files. These are **feature categories**, not bundled products or adapters. Every host defines its own actual format and semantics.

A typical flow is: host feature → optional AYA card → editable brief and approved reference → user chooses their assistant or Copy → assistant proposes data → user saves file → user explicitly returns to the host importer → host validates, previews and applies with appropriate confirmation. AYA ends at the controlled handoff.

The host must have an operational, safe importer. If it cannot parse, validate or apply the requested output, it must not advertise that workflow merely because the agent could produce JSON. An AYA-generated packet is documentation, not an import implementation.

## Portable structured task contract (unpublished Android SDK)

`AyaStructuredTask` carries the host-verified `artifactRole`, lower-case `fileExtension`, `mimeType`, `schemaVersion` and true `importInstructions`. The runtime receives an editable direction, an exact-version AYA-RAS guide, and a separate developer-authored `aya-structured-kit/v1` asset. It reads at most 1 MiB of kit, caps the combined reviewed package at 2 MiB, checks installed package/version, rejects unsafe kit paths and malformed UTF-8, then opens the normal local question or review dialog. The structural verifier additionally checks that kit schema revision, extension and MIME type **exactly match the typed task**, preventing two different host output contracts from being silently shared. The host creates, validates, previews and applies any returned file; AYA does not receive or import it.

An optional **current artifact** is intentionally **not** accepted by this API yet. Any future attachment must use a separate unchecked-by-default user approval and a bounded, auditable payload. Do not misuse image-generation requirements to describe structured files.

## Source-preview Android usage

```kotlin
val task = AyaStructuredTask(
    artifactRole = "chart configuration",
    fileExtension = ".json",
    mimeType = "application/json",
    schemaVersion = "chart-3",
    importInstructions = "File > Import > Preview > Apply"
)
val result = Aya.launchStructuredBundled(
    activity = activity,
    task = task,
    kitAsset = "aya-structured-kit.md",
    guideAsset = "aya-guide.md",
    direction = "Create a horizontal categorical chart"
)
// This result describes opening local UI, never agent receipt or import.
```

The sample values above belong to a **fictional feature**, not an AYA output format. The integrating host bundles its independently audited asset with this exact seven-section format:

```markdown
---
schema_version: aya-structured-kit/v1
app_id: dev.example.chart
app_version: 1.0
schema_revision: chart-3
artifact_extension: .json
artifact_mime: application/json
source_revision: example-build
owner: example developer
---
## Artifact output contract
## Field semantics and bounds
## Interactions and precedence
## State preservation and migration
## Worked valid and invalid examples
## Agent clarification and safety
## Host import and recovery
```

These headings and metadata are **structural** requirements; empty headings, invented schema descriptions or untested examples are not evidence that an actual host importer can accept any generated file. Use the host's real verified format, not the fixture.

## Offline authoring validation

Before bundling a structured kit, the developer can run the stdlib-only checker against a source-derived asset and independently verified installed package/version, extension, MIME and importer revision:

```sh
python3 tools/validate_structured_kit.py path/to/actual-host-kit.md \
  --app-id dev.example.chart --app-version 1.0 \
  --schema-revision chart-3 --extension .json \
  --mime-type application/json
```

These arguments and the included [fictional chart kit](structured/examples/chart-kit.md) are examples, **not** claims that a real chart importer is implemented in AYA. This offline check rejects stale/foreign metadata, missing/empty or **heading-only** sections, unexpected material before the first section, duplicates, unsafe file contracts, unresolved placeholders, symlink paths and oversized/malformed UTF-8 kits. The Android verifier enforces the same section-content boundary. It neither validates JSON Schema nor parses generated artifacts; actual importer compatibility, field semantics, examples, privacy and recipient ingestion must be verified separately.

## Required developer-authored schema and semantics

The host integration must document:
1. The authoritative real importer/parser revision, extension, MIME and accepted top-level shape. Include a JSON Schema where applicable; XML, YAML and other formats retain their *actual* native contracts.
2. Required and optional fields, types, enums, defaults, exact numeric bounds, quantization, units, normalization, unknown-field and duplicate-field policy.
3. Activation conditions and unsupported combinations. A syntactically valid field may be ignored when its feature or mode is inactive.
4. Interactions and precedence: controls that compose, override, mask, inherit, lock, interpolate or constrain other controls, including order-sensitive behavior.
5. Effect scale and meaning, not merely numeric slider ranges. Do not claim linear or calibrated perceptual behavior without repeatable evidence.
6. Minimal valid and realistic complex examples accepted by the *shipped* importer, plus intentionally invalid examples and the expected rejection reason.
7. Preservation rules for existing unknown/unchanged fields, embedded assets, IDs, external references and version migration. No automatic dropping of state.
8. Save/import instructions, preview, rejection messaging, transactional application, recovery and undo limitations.
9. Independently tested sample user briefs, expected artifact semantics and parser/renderer results.
10. Explicit privacy consent for any current document, design, media, asset metadata or user-specific context. No hidden source assets, tokens or private data.

A strict-root native format must be returned unchanged: do **not** wrap it in an AYA envelope or append explanation fields unless the verified importer specifically permits that. Any agent-side caveats belong outside the import file. The host must treat all generated content as untrusted and must never execute arbitrary generated code or destructive operations solely because a schema accepts the file.

## Research-and-interview configuration tasks

For a host that imports configuration files, the brief may ask the chosen agent to research reliable public documentation, identify unresolved requirements, collect user preferences through an accessible [interactive questionnaire](workflow/AGENT_QUESTIONNAIRES.md) with real input/selection/submit controls where available, then produce a configuration file for one or several supported targets. Include actual installed-version schema, field interactions, context-specific support and verification limits. Distinguish public evidence, user answers, optional/unset values and unknowns; never solicit secrets, invent fields or treat a suggested default or questionnaire submission as authorization to apply. Keep explanations and sources outside the native file, unless the schema explicitly accepts them. A user-authorized save/return and independent host parser, impact preview, authentication and activation remain separate.

No new SDK runtime is needed for this task pattern: use the existing editable brief and exact-version kit, including the question/response guidance in the Agent clarification and safety section. Test both rich-control and readable text-fallback instructions, conditional choices, incomplete inputs, and native-imported sample files as required by the common questionnaire contract. Actual receiving-agent interaction and artifact generation remain separate controlled-trial evidence.

## Credential requirements and local completion

For host-importable configurations that require authentication or other sensitive values, keep a deliberate **nonsecret configuration proposal → user-reviewed host import → secure local completion** boundary. Independently authored files may also be imported under the host's own credential policy; the AYA-generated proposal itself stays nonsecret.

**Optional native credential portability (host-owned):** A host may deliberately support user-directed configuration export/import with plaintext credential fields, independent of AYA. For hosts adopting this option, include ordinary supported usernames by default with an opt-out (if a field itself functions as a secret, treat it as such); passwords, API keys and tokens are excluded by default and individually or collectively opt-in only after a clear warning that the resulting plaintext file gives its holder access and copied/shared/cloud versions may persist. Show what is selected without revealing saved secrets, allow cancellation and require a fresh choice on each export. Accept supported supplied credentials on explicit native import with masked secret review, a plaintext warning, independently verified exact target and authentication under the host's trust policy. Collect only missing or failed required credentials, not values already successfully verified; preserve scoped protected storage, separate activation and recovery. Reject unknown or unsafe fields rather than treating any arbitrary value as credentials. Other credential categories and exports remain governed by the host's existing policies. AYA neither adds this capability to hosts nor permits it in automatic handoffs: do not attach a credential-bearing file automatically, disclose stored values, solicit secrets, or generate a secret-bearing artifact. Describe the real host contract and instruct the agent to omit credential values (or use the schema's supported absent/placeholder representation); a user can independently import a native file containing values without sending it to the agent.

**Host authors:** describe the actual installed-version local setup experience, supported authentication methods/field meanings and schema for a secret-free agent proposal (including valid/invalid examples and omission of any supported native credential fields). If the real native format supports it, expose optional, versioned declarative credential requirements/acquisition guidance associated with a supported target and known host field. The packet may document a short human-readable explanation, how/where to obtain it, applicability and a verified public documentation reference; never actual credential values, vault references that grant access, secret-bearing URLs, arbitrary destination, or extensible executable form definitions. If the format has no such metadata, request separate human-readable instructions; never insert invented schema fields. An installed host may offer one consolidated native screen for all missing inputs, independent service verification and resume/finish-later; describe only the experience that actually exists. The host derives needed fields, scope and recipients from actual authentication capabilities and trusted configuration, not from hints. Treat imported labels/explanations/links as untrusted data: bounded validated metadata, safe plain-text rendering, independently established appropriate documentation links only, never automatic loading, secret submission to third parties, or trust bypass. Existing exact authenticated scope may be explicitly reused through the host's own storage and fresh checks, without exposing its secrets. Separate verification and activation; the host owns cancellation, persistence and safe recovery.

**Receiving-agent instruction (include in the actual reviewed brief and every offered compact variant when applicable):**

> Never request or accept secret values (passwords, API keys, access/refresh tokens, cookies, recovery codes, private keys, or other authentication material) in the conversation, questionnaire, attachment or configuration. Respect the host's rules for other sensitive fields, including account names/identifiers. Use only the host's documented nonsecret subset of the actual schema; if the native format permits credentials, omit their values and leave completion to the host. If authentication is needed, research trustworthy public instructions for obtaining the appropriate credential; distinguish unknowns and do not guess. Before giving the user the file, explain which credentials will be needed, what they are for, how to find them and what secure local completion/verification steps to expect in the installed host. Tell the user to enter values only in the host's secure credential UI (or its verified native authentication flow), never here. Include guidance metadata only if the native schema supports it, and keep explanations and source links separately available in prose. Invite the user to return to this conversation for help locating credentials, without disclosing them or sending secret-bearing screenshots/logs. Do not authenticate, activate anything, or claim a generated file has been tested or applied merely because it was produced.

If a user inadvertently provides a secret, do not repeat, embed, forward, use or ask for it again; advise the user to treat exposed credentials as potentially compromised and replace/revoke through the actual service as appropriate. Keep external follow-up optional: AYA does not collect credentials, link conversations, watch replies, read the host's credential fields, manage a credential vault or guarantee agent availability. Any host-initiated follow-up Help packet is separately reviewed, explicitly shared and contains only minimized nonsecret context. AYA supplies authoring guidance, not a credential collection runtime.

**Acceptance:** inspect real full/short transmitted instructions and exact installed host behavior; run synthetic single- and multi-target fixtures with no credentials, missing/optional/unsupported requirements, repeated exact scope and distinct targets, malformed or malicious guidance, bad auth and partial verified completion/cancel/resume where supported. Verify unexpected fields, secrets embedded in guidance or AYA proposals, credential-directed URLs and cross-scope use cannot bypass native validation or redirect credentials; instructions cannot alter field authority. Test agent return guidance and follow-up without including secret values (including when a user offers one), separately from actual recipient support and native import. Apply to unrelated plausible hosts (e.g. a fictional backup client needing storage-service authentication and a fictional scheduling tool connecting to multiple calendars); keep actual supported methods, schemas and screen semantics host-authored.

For a host supporting optional native credential portability, additionally check default username inclusion and opt-out; default secret exclusion; individual/all opt-in with plaintext warning and cancellation; exact selected output bytes; masked review and no unnecessary re-entry; independently verified supplied/missing/invalid inputs across distinct scopes; no automatic network or activation, no leak into ordinary logs/state or any AYA payload. Use fictional fixtures for at least two substantially different hosts, and report implementation evidence separately from the contract.

## Transport-agnostic authoring and delivery

Use a platform-appropriate, user-approved path:
- **Android:** `Aya.launchStructuredBundled()` provides the version-checked, typed source-preview path through review/Copy/`ACTION_SEND` with disclosed temporary URI permissions. The host still owns output/import behavior; no general marketplace component is published.
- **Browser/PWA:** user-initiated Share with `navigator.canShare` checks where supported, or Copy/Save for manual attachment. Browser file-sharing availability does not imply Android Sharesheet compatibility.
- **Other integrations:** preserve the same editable preview, version consistency, consent and manual return boundary, without claiming unimplemented platform support.

The receiving agent might reply in prose, include code fences, omit the attachment, or generate invalid data. The host's own parser and import preview are authoritative; the user must not be told a file is compatible before validation.

## Required acceptance gates

- Independently derive a feature inventory and schema from a *real* host build. Never copy a hypothetical fixture into a shipping packet.
- Test minimal, maximal, nested, conditional, inactive and interdependent fields; unsupported ranges; migrations; malformed, oversized, stale and foreign files; and unchanged-property preservation.
- Verify the reviewed packet includes all essential semantic constraints and the exact user-approved optional current artifact.
- Verify host import is user-invoked and separately validates content, permissions, side effects and recoverability.
- Test each OS/browser/assistant transport combination directly. Record unknowns; do not infer that share success means recipient ingestion or artifact production.
- Confirm the module's vocabulary and operations remain applicable to at least two unrelated classes of structured-file hosts, without carrying an external project's UI, repository paths, naming conventions or schema.

## Future work

The typed Android launcher and Kotlin negative tests now exist as unpublished source. Remaining work includes independent consuming-host APK/device acceptance, real validated output parser/importer round trips, optional current-artifact consent design, visual-builder adapter wiring, dated recipient trials and public distribution. No host-specific branches, branded menus or proprietary formats belong in this portable module.
