# AI-assisted testing workflow

AI can help draft QA work from sanitized evidence. The browser, test runner, and reviewer provide the evidence for each assertion and result. OpenAI Codex drafted this implementation and ran the local validation commands. The Claude, GitHub Copilot, and ChatGPT examples below are proposed uses. Human review of the generated code and approval for publication are pending.

## Practical prompts

| Task | Tool | Sanitized example prompt |
| --- | --- | --- |
| Scenario generation | ChatGPT | “A signed-out form has email and password fields, submit, and a visibility toggle. Suggest positive and negative UI scenarios. Mark scenarios needing authenticated access.” |
| Test case design | Claude | “Convert the observed blank-input and malformed-email behavior into Arrange, Act, Assert cases. Identify which uses field messages and which uses native browser validity.” |
| Selenium development | GitHub Copilot | “Suggest a TestNG method using this sanitized page-object interface. Assert the password input changes between masked and visible states. Use the existing wait helper.” |
| Page Object refactoring | OpenAI Codex | “Refactor the duplicate interactions in this fixture. Keep locators inside the page class and assertions in the tests.” |
| Automation debugging | OpenAI Codex | “Investigate this sanitized timeout with the local synthetic fixture. Identify the wait condition and reproduce the failure before editing.” |
| Locator review | GitHub Copilot | “Suggest a CSS selector using this sanitized input’s stable name and form scope. The generated ID changes between sessions.” |
| Edge-case identification | Claude | “Given these verified input rules, propose valid boundaries, invalid formats, and empty values. Mark unknown rules for manual verification.” |
| Maintainability review | GitHub Copilot | “Review this TestNG method for duplicate setup, brittle waits, and weak assertions. Suggest small changes that preserve behavior.” |
| Regression analysis | ChatGPT | “Map this sanitized test inventory to the observed features. List coverage gaps and state the access needed to verify each.” |
| Documentation | OpenAI Codex | “Draft setup and coverage documentation from the actual Maven commands and sanitized runner summary. Distinguish fixture results, staging results, and pending cases.” |

## Review and evidence

1. The tester records the behavior, role, input, and expected result from an approved session.
2. The tester writes or accepts a draft using sanitized DOM excerpts, synthetic records, and scrubbed diagnostics. Keep account details, customer data, tokens, and proprietary payloads out of prompts.
3. A reviewer checks selector uniqueness, wait conditions, assertions, and scope against the observed behavior. A manually designed test records the tester’s original design. AI-assisted changes record the suggestion and reviewer decision.
4. Record a script as human-reviewed only when a reviewer has examined it. Record a pass only after TestNG executes the case successfully in the stated environment. Store execution evidence with the suite and run date.
