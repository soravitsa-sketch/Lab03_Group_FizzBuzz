## สมาชิกในทีมและการแบ่งงาน

| รหัสนักศึกษา | ชื่อ - นามสกุล | Branch | ส่วนที่รับผิดชอบ |
| :--- | :--- | :--- | :--- |
| `673380294-1` | นายสรวิชญ์ ศาสนสุพินธุ์ | `Soravit_2941` | JUnit `Fizz` (ผลคูณของ 3) `Buzz` (ผลคูณของ 5) และ `FizzBuzz` (ผลคูณของ 3 และ 5)|
| `673380300-2` | นายเมธัส มณีวิจิตร  | `Methus_3002` | Code `Fizz` (ผลคูณของ 3) `Buzz` (ผลคูณของ 5) และ `FizzBuzz` (ผลคูณของ 3 และ 5) |

# โครงสร้างโปรเจกต์

```text
.
├── README.md
├── .gitignore
└── Project/                   # Source Code ภาษา Java + JUnit 5 (Maven)
    ├── pom.xml
    └── src/
        ├── main/java/com/se/
        │   ├── Condition.java
        │   ├── Fizz.java
        │   ├── Buzz.java
        │   ├── BuzzFizz.java
        │   ├── FizzBuzzEngine.java
        │   └── Main.java
        └── test/java/com/kku/se/fizzbuzz/
            ├── FizzTest.java
            ├── BuzzTest.java
            ├── FizzBuzzTest.java
            └── FizzBuzzEngineTest.java
```

# Test List

**กลุ่ม A:** Fizz Buzz และ Fizzbuzz (9 ข้อ)

| ข้อ | Test | ผลที่คาดหวัง |
| :--- | :------------------- | :--- |
| A1 | new Fizz().isMatch(3) และ isMatch(6) | true |
| A2 | new Fizz().isMatch(1) และ isMatch(5) | False |
| A3 | new Fizz().convert() | "Fizz" |
| A4 | new Buzz().isMatch(5) และ isMatch(10) | true |
| A5 | new Buzz().isMatch(1) และ isMatch(6) | False |
| A6 | new Buzz().convert() | "Buzz" |
| A7 | new FizzBuzz().isMatch(15) และ isMatch(30) | true |
| A8 | new FizzBuzz().isMatch(3) และ isMatch(5) | False |
| A9 | new FizzBuzz().convert() | "FizzBuzz" |

**กลุ่ม B:** FizzBuzzEngineTest (10 ข้อ)

| ข้อ | Test | ผลที่คาดหวัง |
| :--- | :------------------- | :--- |
| B1 | new FizzBuzzEngine(List.of(new Fizz())).run(0) | "" |
| B2 | new FizzBuzzEngine(List.of(new Buzz())).run(0) | "" |
| B3 | new FizzBuzzEngine(List.of(new FizzBuzz())).run(0) | "" |
| B4 | new FizzBuzzEngine(List.of(new Fizz())).run(10) | "1 2 Fizz 4 5 Fizz 7 8 Fizz 10" |
| B5 | new FizzBuzzEngine(List.of(new Buzz())).run(10) | "1 2 3 4 Buzz 6 7 8 9 Buzz" |
| B6 | new FizzBuzzEngine(List.of(new FizzBuzz())).run(15) | "1 2 3 ... 12 13 14 FizzBuzz" |
| B7 | new FizzBuzzEngine(List.of(new Fizz(), new Buzz())).run(10) | "1 2 Fizz 4 Buzz Fizz 7 8 Fizz Buzz" |
| B8 | new FizzBuzzEngine(List.of(new FizzBuzz(), new Fizz())).run(15) | "1 2 Fizz ... Fizz 13 14 FizzBuzz" |
| B9 | new FizzBuzzEngine(List.of(new FizzBuzz(), new Buzz())).run(15) | "1 2 3 4 Buzz ... Buzz 11 12 13 14 FizzBuzz" |
| B10 | new FizzBuzzEngine(List.of(new FizzBuzz(), new Fizz(), new Buzz())).run(15) | "1 2 Fizz 4 Buzz ... Buzz 11 Fizz 13 14 FizzBuzz" |

# Coder Plan

## Class Diagram

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="./images/classDiagram.svg">
  <img alt="Architecture Diagram" src="./images/classDiagram.svg">
</picture>

# Refactor Plan

1. ลดโค้ดซ้ำของ Fizz/Buzz
2. ตั้งชื่อตัวแปร/จัดรูปโค้ด

