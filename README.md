# Library_Without_a_Counter

## GitHub Repository Guidelines

### 1. Shared Repository Structure

All project members will use one shared GitHub repository to store and manage the project files.

The repository will contain three main folders:

- `Doc` – Contains project documentation, reports, and README files.
- `Diagram` – Contains UML diagrams, flowcharts, and other project diagrams.
- `Source Codes` – Contains all project source code files.

### 2. Branching Convention

Each project folder will have its own branch to organize contributions.

- `main` – Contains the complete and stable project.
- `Doc` – Used for updating and uploading documentation.
- `Diagram` – Used for creating and updating project diagrams.
- `Source-Codes` – Used for adding and updating source code.

Members should work on the appropriate branch depending on the files they are editing. Once changes are reviewed, they can be merged into the `main` branch.

### 3. Commit Message Convention

Follow this format:

`type: short description`

| Prefix | Description | Example |
|---|---|---|
| `feat` | Adding a new feature | `feat: add login system` |
| `fix` | Fixing errors or bugs | `fix: correct program errors` |
| `docs` | Updating documentation | `docs: update project README` |
| `design` | Updating diagrams | `design: add class diagram` |
| `style` | Improving code formatting | `style: improve code formatting` |
| `test` | Adding or updating tests | `test: add validation test cases` |
| `refactor` | Improving existing code | `refactor: simplify login code` |

### 4. Commit Message Rules

- Always use lowercase prefixes.
- Keep messages short and understandable.
- Describe the actual changes made.
- Avoid unclear messages such as `update`, `changes`, or `final`.
- Commit related changes together.

### 5. Push and Merge Guidelines

1. Select the appropriate branch before making changes.
2. Pull the latest updates before working.
3. Commit changes using the agreed format.
4. Push changes to the shared repository.
5. Review changes before merging into `main`.
6. Keep the `main` branch updated with the latest approved project files.
