# COSC6025 - Tugas Personal 1: Sistem Data Mahasiswa (Java OOP)

Program Java sederhana untuk mengelola data mahasiswa menggunakan prinsip
Object-Oriented Programming (OOP): class, object, enkapsulasi, dan method.

## Struktur
- `Mahasiswa.java` — class Mahasiswa (atribut, constructor, getter/setter, method).
- `Main.java` — program utama (membuat objek, input, dan menampilkan hasil).

## Fitur
1. Membuat dan menampilkan data 5 mahasiswa (nama, NIM, jurusan, IPK).
2. Enkapsulasi atribut `ipk` (private) dengan getter/setter.
3. `cekKelulusan()` — status Lulus / Belum Lulus berdasarkan IPK.
4. `updateIpk()` — memperbarui IPK berdasarkan input pengguna.
5. `hitungPredikat()` — menentukan predikat akademik.

## Cara Menjalankan
```bash
javac Mahasiswa.java Main.java
java Main
```
Saat diminta, masukkan NIM mahasiswa dan IPK baru (contoh: `2440002`, lalu `3.25`).
