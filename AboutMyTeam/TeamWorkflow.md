| No. | Name | Student ID | Responsibility | Branches |
|---|---|---|---|---|
| 1 | ศศิวิตรา วงษ์รุ่งอรุณเลิศ | 67338602-6 | FizzBuzz Logic |Sasiwita_6026|
| 2 |  ทัตพิชา วะสาร |  673380584-2| Buzz & FizzBuzz Logic |thadpeecha_673380584-2|
| 3 | พชรดนัย สุดชาติ | 673380593-1 | Unit Testing & Integration |Phacharadanai_5931|

## กระบวนการทำงานร่วมกันของทีม

1. สมาชิกแต่ละคนสร้าง branch ของตัวเอง ตั้งชื่อเป็น ชื่อจริง_รหัส 4 ตัวท้าย
2. ทำงานบน branch ของตัวเองเท่านั้น ไม่ push ลง main ตรงๆ
3. เขียนโค้ดตามกระบวนการ TDD คือเขียนเทสต์ก่อน (Red) เขียนโค้ดให้ผ่าน (Green) แล้วปรับปรุง (Refactor)
4. ก่อน merge ให้ git pull origin main และรัน mvn test ให้ผ่านทุกเทสต์
5. merge เข้า main ตามลำดับ: ศศิวิตรา (Fizz) → ทัตพิชา (Buzz, FizzBuzz) → พชรดนัย (Unit Test, Integration)
6. ถ้าเกิด conflict ให้ช่วยกันแก้ในกลุ่ม
7. โค้ดทั้งหมดเก็บไว้ในโฟลเดอร์ Project
