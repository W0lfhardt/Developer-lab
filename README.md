# Developer Lab

<img src="https://raw.githubusercontent.com/W0lfhardt/w0lfhardt/main/assets/portfolio-lab.jpg" width="600" alt="Software engineering laboratory" />

A personal software development lab: small, focused exercises with a clear scope, executable examples and regression checks.

| Exercise | Focus | Status |
| --- | --- | --- |
| [Bug Zoo](01-bug-zoo-csharp/) | C# / .NET 10 debugging, invariants, immutable snapshots, xUnit | Completed exercise; 26 tests passed |
| [Dungeon Inventory](02-dungeon-inventory-java/) | Java 21 domain modelling, collections, stacking, capacity and filtering | Runnable AI-assisted reference; 16 checks passed |

## Run the projects

Bug Zoo (requires .NET 10 SDK):

```bash
cd 01-bug-zoo-csharp
dotnet test BugZoo.slnx
dotnet run --project src/BugZoo
```

Dungeon Inventory (requires Java 21 JDK and Bash):

```bash
cd 02-dungeon-inventory-java
bash test.sh
bash run.sh
```

## Learning and authorship

Bug Zoo documents Anthony Mets's original debugging work with AI tutoring; see the exercise README for provenance. Dungeon Inventory is an explicitly AI-assisted reference implementation completed later by Leona / ChatGPT at Anthony's request. It is not presented as an exercise completed independently by Anthony.

The [original learning plan](docs/ORIGINAL-LEARNING-PLAN.md) is retained as historical context. Planned exercises are not active projects.

[Full-stack learning archive](https://github.com/W0lfhardt/Learning) · [Profile](https://github.com/W0lfhardt)
