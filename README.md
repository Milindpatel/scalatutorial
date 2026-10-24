# Scala tutorial

Small Scala 3 programs from following a beginner Scala tutorial. Each file is a standalone example with its own `main`:

| File | Covers |
| --- | --- |
| `Arrays.scala` | Arrays, `ArrayBuffer`, for-comprehensions with `yield` and guards, 2-D arrays, sorting |
| `Maps.scala` | Immutable and mutable `Map`s |
| `Tuples.scala` | Tuple field access and iteration |

## Running

Install [Scala CLI](https://scala-cli.virtuslab.org/install) (it downloads the right Scala and JDK pieces for you), then:

```sh
scala-cli run . --main-class Arrays
scala-cli run . --main-class Maps
scala-cli run . --main-class Tuples
```

The Scala version is pinned in `project.scala`. CI compiles the project and runs every example on each push.
