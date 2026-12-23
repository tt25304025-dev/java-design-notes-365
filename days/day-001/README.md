# Day 001 — Objects and references

If two cups come from one class, does pouring into one change the other?

## Predict

Start with two empty objects, `a` and `b`. Pour 150 mL into `a`. Assign `Cup c = a;` and pour another 50 mL through `c`. Predict the readings before you run the program.

![Two distinct cups start empty. A reaches 150 mL. C refers to the same cup as A, so both read 200 mL while B stays empty.](media/day-001-ja.jpg)

[Animated walkthrough](media/day-001-ja.webp) · [Java source](Demo.java)

## Run

From this directory with JDK 17 or later, run the following commands.

```sh
javac --release 17 -d out Demo.java
java -cp out Demo
```

Expected output from the example

```text
A=150 mL, B=0 mL
A=200 mL, B=0 mL, C=200 mL
All checks passed.
```

## Why the values differ

Each call to `new Cup()` creates a distinct object with its own `ml` field. Assignment copies a reference value. It does not copy the underlying object. Both `a` and `c` refer to the first cup. Adding their readings would count the same water twice. The total across the two cups is 200 mL.

## Boundaries and trade-offs

Zero and negative additions must throw `IllegalArgumentException` and leave the volume unchanged. The example checks this explicitly. It does not model a maximum cup capacity. Shared mutable state is useful when both callers should see changes. An independent measurement needs a snapshot instead.

## Try it

Replace `Cup c = a;` with `Cup c = new Cup();`. Predict which check will fail. Update the check to expect separate objects holding 150, 0 and 50 mL respectively.

## Sources

- [Dev.java on objects and classes](https://dev.java/learn/language/oop/classes/)
- [Java Language Specification 17, section 4.3.1 on objects and references](https://docs.oracle.com/javase/specs/jls/se17/html/jls-4.html#jls-4.3.1)
