📘 ClassMate – Backend (Spring Boot + JWT)

ระบบ Backend สำหรับแอป ClassMate แอปจัดตารางเรียน + บันทึกโน้ต + โปรไฟล์ผู้ใช้
พัฒนาด้วย Spring Boot, JWT Authentication, และ REST API

🚀 ฟีเจอร์เด่น

🔐 Authentication
	•	สมัครสมาชิก (Register)
	•	เข้าสู่ระบบ (Login)
	•	ระบบ Token แบบ JWT
	•	ดึงข้อมูลผู้ใช้ผ่าน /api/v1/user/me

  📚 ตารางเรียน (Schedule)
	•	เพิ่มตารางเรียน
	•	ดูตารางเรียนของ “วันนี้”
	•	ดูตารางเรียนทั้งหมด
	•	ผูกข้อมูลกับผู้ใช้แต่ละคน

  📝 โน้ตประจำวิชา (Notes)
	•	เพิ่มโน้ต
	•	ดูโน้ตทั้งหมดของผู้ใช้
  🏗 เทคโนโลยีที่ใช้
ส่วน         เทคโนโลยี
Backend     Java 17, Spring Boot 3
Security    Spring Security + JWT
Database    H2 / MySQL (ตั้งค่าได้ใน application.properties)
Build Tool  Maven
API Format  REST + JSON

วิธีรันโปรเจกต์
Clone Repository
git clone https://github.com/kitpumin/classmate-app.git
cd classmate-app

รัน Spring Boot
mvn spring-boot:run

ระบบจะพร้อมใช้งานที่:http://localhost:8080

ผู้พัฒนา

Kitpumin Kaosayapunt
Bangkok University – CS / IT
Project: ClassMate Backend 🚀

