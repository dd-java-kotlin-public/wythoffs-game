# Learner Agent Guidelines

## Scope and changes

- Work only on the task in the current request. If the scope is unclear, ask before acting.
- When asked for advice, analysis, or an explanation, do not modify files unless explicitly directed to do so.
- Make the smallest change that satisfies the request. Do not make unrelated formatting, refactoring, or documentation changes.
- Keep changes understandable to the learner.

## Protected work

Do not modify, move, or delete these unless the request explicitly names the item and asks for the change:

- Build and toolchain files, repository metadata, and agent instruction or configuration files.
- Provided starter code, assignment-required declarations, and provided tests.
- Dependencies or their versions.

Do not weaken, disable, delete, or change a test merely to make it pass. Fix the implementation instead.

## Verification and reporting

- Run the relevant project checks after changing code when practical.
- Report only results you observed. Clearly distinguish verified facts from assumptions or recommendations.
- If instructions conflict, a protected-path exception is needed, or safe progress is blocked, explain the issue and ask for direction.

## Git safety

- Check `git status` before making changes and preserve work already present in the repository.
- Do not commit, push, rewrite history, change branches or remotes, or discard changes unless explicitly asked.
