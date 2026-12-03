# CP353004 Software Engineering — Lab#3 (Activity 3.3: Working with collaborators)

โปรเจกต์กลุ่มสำหรับปฏิบัติการ **Lab#3: Configuration Management using Git** (กิจกรรมที่ 3.3: Working with collaborators)  
รายวิชา **CP353004 Software Engineering** ปีการศึกษา 2/2569 — วิทยาลัยการคอมพิวเตอร์ มหาวิทยาลัยขอนแก่น

# โจทย์: Fizz Buzz

จงทําการพัฒนาซอฟต์แวร์ด้วยภาษา Java ตามกระบวนการของ TDD โดยใช้ JUnit สําหรับการทํา Unit testing โดย
กําหนดโปรแกรมดังกล่าวแสดงผลตัวเลข Integer 1-100 โดยมีเงื่อนไขดังต่อไปนี้

1. เมื่อแสดงผลถึงตัวเลขใดที่เป็นผลคูณของ 3 ให้แสดงผลด้วยคําว่า ‘Fizz’ แทนตัวเลขนั้น
2. เมื่อแสดงผลถึงตัวเลขใดที่เป็นผลคูณของ 5 ให้แสดงผลด้วยคําว่า ‘Buzz’ แทนตัวเลขนั้น
3. เมื่อแสดงผลถึงตัวเลขใดที่เป็นผลคูณของทั้ง 3 และ 5 ให้แสดงผลด้วยคําว่า ‘FizzBuzz’ แทนตัวเลขนั้น
4. ตัวเลขอื่น ๆ ที่ไม่เข้าเงื่อนไขข้างต้น ให้แสดงค่าตัวเลขตามปกติ

## สมาชิกในทีมและการแบ่งงาน

| รหัสนักศึกษา | ชื่อ - นามสกุล | Branch | ส่วนที่รับผิดชอบ |
| :--- | :--- | :--- | :--- |
| `673380294-1` | นายสรวิชญ์ ศาสนสุพินธุ์ | `Soravit_2941` | JUnit `Fizz` (ผลคูณของ 3) `Buzz` (ผลคูณของ 5) และ `FizzBuzz` (ผลคูณของ 3 และ 5)|
| `673380300-2` | นายเมธัส มณีวิจิตร  | `Methus_3002` | Code `Fizz` (ผลคูณของ 3) `Buzz` (ผลคูณของ 5) และ `FizzBuzz` (ผลคูณของ 3 และ 5) |

## โครงสร้าง Repository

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

## การรันทดสอบและรันโปรแกรม (Maven + Java 17)

```bash
cd Project
mvn test
mvn compile
java -cp target/classes com.se.App
```