# Contributing to Contact Book

Thanks for considering a contribution! This is a small, beginner-friendly
project, and contributions of all sizes are welcome — from fixing a typo to
adding a new feature.

## Before You Start

- Please read the [Code of Conduct](CODE_OF_CONDUCT.md). Participation in
  this project means you agree to abide by it.
- Check the [open issues](../../issues) to see if your idea or bug is already
  being tracked. If not, feel free to open a new issue to discuss it before
  writing code — this helps avoid duplicate work.

## How to Contribute

1. **Fork** the repository and clone your fork locally.
2. **Create a branch** for your change:
   ```bash
   git checkout -b feature/short-description
   ```
3. **Make your changes.** Please:
   - Keep methods small and focused (single responsibility).
   - Follow the existing package structure (`Main`, `ContactManager`,
     `ContactRepository`, `Contact`).
   - Add or update Javadoc comments for any public method you touch.
   - Match the existing code style (4-space indentation, braces on the same
     line, descriptive variable names).
4. **Add tests.** New logic in `ContactManager` or `Contact` should come with
   corresponding JUnit 5 tests in `src/test/java`.
5. **Run the test suite** before submitting:
   ```bash
   mvn test
   ```
6. **Commit your changes** with a clear, descriptive message:
   ```bash
   git commit -m "Add: phone number format validation"
   ```
7. **Push to your fork** and **open a Pull Request** against the `main`
   branch. In the PR description, explain:
   - What the change does
   - Why it's needed
   - How you tested it

## Reporting Bugs

Open an issue and include:
- Steps to reproduce
- What you expected to happen
- What actually happened
- Your Java version (`java -version`)

## Suggesting Features

Open an issue describing the feature, the problem it solves, and (if you
have one) a rough idea of how it could be implemented. The [Roadmap section
of the README](README.md#roadmap--ideas-for-contributors) has some ideas to
get you started if you're not sure what to work on.

## Code Style Summary

- Java 17, 4-space indentation
- One public class per file, matching the file name
- Prefer clear, descriptive names over comments explaining *what* code does;
  use comments to explain *why* when it's not obvious
- Keep the UI layer (`Main`) free of business logic — that belongs in
  `ContactManager`
- Keep persistence details (file format, file I/O) inside `ContactRepository`

## Questions?

Feel free to open an issue with the `question` label if anything here is
unclear.
