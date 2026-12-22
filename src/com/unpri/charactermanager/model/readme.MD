# CHARACTER MANAGER
## Implementasi Core, Mini-Challenge, dan Fitur Analitik

![alt text](screenshot-output..png)

https://docs.google.com/document/d/1CiTL9_E9DyCGUJoQJ7N_TUJ4FuZCxxaSXg6ZAS-Ccf0/edit?usp=sharing

**Nama:** Katerina Hutagalung  
**NIM:** 253303621250  
**Program Studi:** Sistem Informasi  
**Fakultas:** Sains dan Teknologi  
**Universitas:** Universitas Prima Indonesia  

---

## 1. Deskripsi Project

Character Manager merupakan program berbasis Java yang digunakan untuk mengelola data karakter. Program ini menerapkan konsep Object-Oriented Programming (OOP), khususnya Encapsulation, penggunaan Object, Reference, ArrayList, Static, dan Method.

Program ini dikembangkan untuk memenuhi tugas implementasi core, mini-challenge, serta fitur analitik pada Character Manager.

## 2. Struktur Program

Project Character Manager terdiri dari beberapa class utama:

- `Character.java` : Menyimpan atribut dan informasi karakter.
- `CharacterType.java` : Menentukan tipe karakter seperti WARRIOR, MAGE, ARCHER, dan HEALER.
- `CharacterManager.java` : Mengelola penambahan, pencarian, penghapusan, dan analisis karakter.
- `Main.java` : Menjalankan program dan melakukan pengujian seluruh fitur.

## 3. Implementasi Core

Fitur utama yang diterapkan dalam program:

1. `equals()` digunakan untuk membandingkan karakter berdasarkan nama.
2. `addCharacter()` digunakan untuk menambahkan karakter baru.
3. `findByName()` digunakan untuk mencari karakter berdasarkan nama.
4. `removeCharacter()` digunakan untuk menghapus karakter.
5. `getTotalCharacters()` digunakan untuk mengetahui jumlah karakter.
6. `getAllCharacters()` digunakan untuk mendapatkan salinan daftar karakter.

Program juga menerapkan validasi agar nama karakter yang sama tidak dapat ditambahkan lebih dari satu kali.

## 4. Implementasi Mini-Challenge

Dua method tambahan yang diterapkan:

### a. getAverageLevel()

Method ini digunakan untuk menghitung rata-rata level seluruh karakter yang tersimpan. Jika belum terdapat karakter, method mengembalikan nilai 0 sehingga tidak terjadi pembagian dengan nol.

### b. findByType(CharacterType type)

Method ini digunakan untuk mencari dan mengembalikan seluruh karakter berdasarkan tipe tertentu, misalnya WARRIOR, MAGE, ARCHER, atau HEALER.

Kedua method diuji melalui Main.java untuk memastikan hasilnya sesuai.

## 5. Fitur Analitik Tambahan

### findStrongest()

Fitur analitik tambahan yang dirancang adalah `findStrongest()`.

Method ini digunakan untuk menemukan karakter dengan level tertinggi dalam daftar karakter.

Fitur ini membantu pengguna mengetahui karakter yang memiliki level paling tinggi tanpa harus memeriksa setiap karakter secara manual.

Method dirancang dengan memperhatikan konsep Encapsulation sehingga tidak mengekspos ArrayList asli kepada pengguna.

## 6. Penerapan Konsep OOP

Beberapa konsep OOP yang diterapkan:

- **Encapsulation:** Melindungi atribut objek dan mengatur akses melalui method.
- **Reference:** Memahami bahwa variabel objek menyimpan referensi menuju objek.
- **Static:** Digunakan pada atribut yang nilainya dimiliki bersama oleh seluruh objek dalam class.
- **ArrayList:** Digunakan untuk menyimpan kumpulan karakter secara dinamis.
- **Method:** Memisahkan setiap fungsi agar program lebih terstruktur dan mudah dikembangkan.

## 7. Pengujian Program

Pengujian dilakukan melalui Main.java untuk memastikan seluruh fitur bekerja dengan benar.

Pengujian meliputi:

1. Menambahkan karakter.
2. Menolak karakter dengan nama duplikat.
3. Mencari karakter berdasarkan nama.
4. Menghapus karakter.
5. Menghitung jumlah karakter.
6. Menguji salinan ArrayList.
7. Menghitung rata-rata level karakter.
8. Mencari karakter berdasarkan tipe.
9. Mencari karakter dengan level tertinggi.

## 8. Cara Menjalankan Program

1. Buka folder project Character Manager menggunakan Visual Studio Code.
2. Pastikan JDK sudah terpasang.
3. Buka file Main.java.
4. Jalankan program menggunakan tombol Run atau terminal.

## 9. Kesimpulan

Melalui pengembangan Character Manager, saya mempelajari penerapan konsep Object-Oriented Programming dalam membangun aplikasi sederhana menggunakan Java.

Saya juga memahami pentingnya Encapsulation, Reference, penggunaan ArrayList, validasi data, serta pembuatan method untuk mengelola dan menganalisis data karakter.

Pengembangan ini membantu meningkatkan pemahaman dalam membuat program yang terstruktur, mudah diuji, dan dapat dikembangkan lebih lanjut.

---

