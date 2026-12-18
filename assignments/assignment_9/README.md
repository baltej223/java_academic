# Lab Experiment 9 - Object Serialization

## Run Questions 1, 3, 4, and 5

From this directory:

```sh
javac SerializationLab9.java
java SerializationLab9
```

The program writes `students.dat`, `department.dat`, `account.dat`, and `hospital.dat` in the current directory. Q1 prints three students; Q3 prints the department hierarchy and checks shared course identity with `==`; Q4 shows that the transient password becomes `null` and the static login count remains the value in the running class; Q5 uses custom `writeObject`/`readObject` methods and checks the restored circular reference.

## Question 2: evolve Employee while keeping its class name

The versioned source trees deliberately use the same package and class name (`q2.Employee`). Compile and run them in sequence from this directory:

```sh
mkdir -p q2/v1/out q2/v2/out
javac -d q2/v1/out q2/v1/src/q2/Employee.java q2/v1/src/q2/WriteOld.java
java -cp q2/v1/out q2.WriteOld
javac -d q2/v2/out q2/v2/src/q2/Employee.java q2/v2/src/q2/ReadModified.java q2/v2/src/q2/ReadMismatched.java
java -cp q2/v2/out q2.ReadModified
```

The modified class retains UID `42L`. The old stream has no `department` or `joiningYear`; deserialization therefore supplies Java defaults (`null` and `0`). To demonstrate the incompatible UID, change `42L` to `43L` in `q2/v2/src/q2/Employee.java`, recompile the v2 sources, then run `java -cp q2/v2/out q2.ReadMismatched`. The stream descriptor still contains `42L`, so Java raises `InvalidClassException`.
