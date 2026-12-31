# Agent-presented questionnaires (common AYA authoring contract)

**Owner-approved, normative for packet authoring, 2026-12-31.** This applies across AYA modules whenever a handoff asks the receiving assistant to collect answers from the end user. It complements the [common packet standard](../packet/AUTHORING_STANDARD.md), [structured artifact profile](../STRUCTURED_ARTIFACT_HANDOFF.md) and [pre-handoff workflow composition](README.md). This is an instruction/authoring contract, not a new cross-platform questionnaire renderer, agent API or assurance that a recipient can render controls.

## Discover, research, then ask

- Define the user's outcome, the exact host-supported output contract and the decisions that genuinely affect it. Include source-backed host capabilities, stable question meanings, permitted values, prerequisites, conflicts and an explicit unknown/inapplicable state where relevant.
- Where appropriate and permitted, ask the agent to find nonprivate, independently verifiable answers from authoritative sources (e.g. vendor documentation) before asking the user. Never take a guess as established fact. Distinguish evidence and source/version from inference, a user answer, and unresolved information. Ask for clarification if a source cannot resolve the actual situation.
- Ask for unresolved consequential choices and private facts that only the user can supply, in intelligible language. Minimize burden; do not oblige the user to answer questions already resolved by appropriate evidence, or research preferences on their behalf. Do not ask for passwords, tokens, private keys or other secrets; leave those for the host's ordinary secure local setup.
- State optionality and meaningful defaults; never treat an unanswered field, preselected suggestion, silence or submission of unrelated answers as approval. Preserve unset, false, unknown, skip and inapplicable distinctions. Allow correction or revisiting answers and resolve contradictions before generating output.

## Interaction instructions for the receiving agent

Whenever a packet requests a questionnaire, put the following requirement in the **actual transmitted task brief**, including a text-only alternative if offered; do not hide it in an optional attachment:

> Present questions using the most useful accessible interactive questionnaire controls available in your current interface: labelled text-entry fields, single-choice or multi-choice selectors, checkboxes or toggles, dropdowns and suitable numeric/date fields, with working Continue/Submit buttons that pass the user's answers to you. Group related questions into concise sections, show relevant conditional follow-ups and explain validation or optional choices. Let the user review and correct answers. Use genuine supported controls wherever possible; if your interface cannot provide them, fall back to a clear numbered text questionnaire with answer choices and a simple reply format. Do not simulate nonfunctional controls or require the user to run custom code merely to answer questions.

Use the recipient's own native interaction capabilities; do not mandate a provider-specific component, external hosted form, script, or browser permissions. Ask questions adaptively or together as appropriate; do not force one question per message. Show the actual consequence of a choice where it matters. In an accessible form, labels, instructions, errors and submission must remain understandable without colour or pointer-only operation. Do not use questionnaires for routine explanatory answers that need no user decisions.

## Complete and return the task

For a structured-file task, once answers and constraints are resolved, summarize the consequential decisions, remaining unknowns, and any necessary local actions. Generate the exact verified host-native format (no invented fields or AYA wrapper where forbidden); present prose, citations and uncertainty separately. Unsupported data stays omitted/unconfigured only where the real schema permits; otherwise pause and clarify. Give clear instructions for saving the artifact and manually returning to the actual host importer. Never claim the result is validated, applied, authenticated or activated merely because it was generated. The host independently validates and reviews every returned artifact. Neither submitting a questionnaire nor sharing an AYA packet authorizes host mutation.

For other modules, return the requested explanation, image, language pack or supported recipe under that module's existing contract. No production reply monitoring, implicit telemetry, credentials, remote execution, model hosting or automatic hand-back.

## Acceptance and authoring checks

1. Inspect the exact reviewed handoff and any offered short variant: question intent, applicable constraints, the interactive-control preference, usable text fallback and privacy/return boundaries survive without truncation.
2. Exercise a researchable and a user-only question, an unknown prerequisite, optional and conditional choices, an incompatible answer pair, revised answers and cancellation. The task requests only necessary answers, records uncertainty truthfully and keeps secret entry local.
3. In authorized representative-recipient QA, verify separately whether the recipient ingests the packet, supports rich controls, collects submitted/corrected answers or uses readable text fallback, and produces a usable artifact or answer. Record actual recipient/version and results; missing rich controls do not establish failure of the one-way handoff, nor does successful Share establish rich controls or output correctness.
4. For file-producing tasks, check sample outputs against the real host parser and preview/apply safety boundaries; test unknowns and invalid combinations, malformed files and incompatible versions. A questionnaire answer cannot bypass independent import validation or authorize side effects.
5. Keep the contract portable: for example a fictional design application can ask about output dimensions, file format and layout preference; a fictional event-planning application can ask about dates, time zones and notification choices. Their real importers and documented capabilities determine the accepted output, not AYA. Do not encode adopter-specific vocabulary or assume all assistants offer the same controls.
