
# Problems to Programs — Java Project (Module 2)

A small Java (Maven) project that demonstrates **problem analysis → design → coding → testing**, plus the key ideas of **correctness, efficiency, readability, modularity, data types, data structures, ADTs, and algorithm properties**.

## Prerequisites
- Java 17+ (or change version in `pom.xml`)
- Maven 3.8+

## Build & Run
```bash
mvn -q -v                 # verify maven
mvn -q clean package      # compile & test
mvn -q exec:java -Dexec.mainClass=com.example.module2.App  # if you add exec plugin
# or run from IDE: run class com.example.module2.App
```

## What to explore
- **App**: A menu to explore demos
- **DataTypeDemo**: Java primitives/Strings
- **AverageCalculator**: Correctness & validation when computing averages
- **ArrayStack / LinkedQueue**: ADT interfaces + 2 implementations
- **SortDemo**: Efficiency (bubble sort vs Arrays.sort)
- **CorrectnessDemo**: Syntax (commented), runtime, and logical error illustrations

## Tests
```bash
mvn -q test
```

