# MotorPakar - Sistem Pakar Diagnosa Kerusakan Sepeda Motor Matic

Aplikasi desktop berbasis **Java Swing** dan **MySQL** menggunakan arsitektur **DAO (Data Access Object)** dan metode **Forward Chaining** untuk mendiagnosa kerusakan sepeda motor matic.

## Struktur Project
- `src/model` : Class entitas (`TipeMotor`, `Kerusakan`, `Gejala`, `Aturan`)
- `src/database` : Koneksi JDBC & DAO (`Koneksi`, `BaseDAO`, `TipeMotorDAO`, `KerusakanDAO`, `GejalaDAO`, `AturanDAO`)
- `src/pakar` : Mesin inferensi & evaluasi hasil (`MesinInferensi`, `HasilEvaluasi`)
- `src/gui` : Antarmuka Java Swing (`MenuUtama`, `FormDiagnosa`, `HasilDiagnosa`, `FormKelolaKerusakan`, `FormKelolaMotor`)
- `database/db_motorpakar.sql` : Script SQL database dan data awal

## Cara Menjalankan
1. Import `database/db_motorpakar.sql` ke MySQL / phpMyAdmin.
2. Buka folder `DIAGNOSA_KERUSAKAN_MOTOR` di NetBeans.
3. Tambahkan library `mysql-connector-j.jar` pada folder **Libraries**.
4. Jalankan `gui.MenuUtama`.
