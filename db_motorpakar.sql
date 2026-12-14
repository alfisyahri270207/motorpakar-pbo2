CREATE DATABASE IF NOT EXISTS db_motorpakar;
USE db_motorpakar;

CREATE TABLE IF NOT EXISTS tipe_motor (
    id_motor VARCHAR(10) PRIMARY KEY,
    nama_motor VARCHAR(100) NOT NULL,
    jenis_mesin VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS kerusakan (
    id_kerusakan VARCHAR(10) PRIMARY KEY,
    id_motor VARCHAR(10),
    nama_kerusakan VARCHAR(100) NOT NULL,
    deskripsi TEXT,
    solusi TEXT,
    estimasi_biaya VARCHAR(50),
    FOREIGN KEY (id_motor) REFERENCES tipe_motor(id_motor) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS gejala (
    id_gejala VARCHAR(10) PRIMARY KEY,
    nama_gejala VARCHAR(255) NOT NULL,
    gambar VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS aturan (
    id_aturan INT AUTO_INCREMENT PRIMARY KEY,
    id_kerusakan VARCHAR(10),
    id_gejala VARCHAR(10),
    bobot DOUBLE DEFAULT 1.0,
    FOREIGN KEY (id_kerusakan) REFERENCES kerusakan(id_kerusakan) ON DELETE CASCADE,
    FOREIGN KEY (id_gejala) REFERENCES gejala(id_gejala) ON DELETE CASCADE
);

INSERT INTO tipe_motor VALUES
('M01', 'Honda Beat FI', 'Injeksi (PGM-FI)'),
('M02', 'Yamaha NMAX 155', 'Injeksi (Blue Core VVA)'),
('M03', 'Honda Vario 125/150', 'Injeksi (eSP)');

INSERT INTO kerusakan VALUES
('K01', 'M01', 'CVT Selip / Roller Aus', 'Komponen roller pada pulley depan sudah peyang atau v-belt mulai retak sehingga akselerasi tidak optimal.', 'Ganti satu set roller, bersihkan rumah CVT dari debu, dan periksa ketebalan v-belt.', 'Rp 150.000 - Rp 250.000'),
('K02', 'M01', 'Fuel Pump Lemah / Filter Bensin Kotor', 'Tekanan pompa bahan bakar di bawah standar atau saringan bensin tersumbat kotoran tangki.', 'Kuras tangki bahan bakar, ganti filter fuel pump atau rotak pompa bensin.', 'Rp 200.000 - Rp 450.000'),
('K03', 'M01', 'Aki (Battery) Soak / Kiprok Lemah', 'Tegangan aki di bawah 12V atau sistem pengisian dari kiprok/regulator tidak normal.', 'Periksa tegangan pengisian kiprok dengan multitester dan ganti aki kering baru.', 'Rp 220.000 - Rp 350.000'),
('K04', 'M02', 'Sensor TPS / Throttle Body Kotor', 'Penumpukan kerak karbon pada katup throttle body dan pembacaan sensor posisi gas tidak akurat.', 'Lakukan pembersihan throttle body menggunakan injector cleaner dan reset ECU/TPS.', 'Rp 100.000 - Rp 180.000');

INSERT INTO gejala VALUES
('G001', 'Tarikan awal motor terasa berat dan bergetar (gredek)', 'G001.jpg'),
('G002', 'Terdengar suara berdecit atau kasar dari box CVT sebelah kiri', 'G002.jpg'),
('G003', 'Motor sering brebet atau tersendat saat digas mendadak', 'G003.jpg'),
('G004', 'Mesin tiba-tiba mati saat kecepatan tinggi dan susah hidup kembali', 'G004.jpg'),
('G005', 'Electric starter tidak berfungsi (hanya bunyi cetek)', 'G005.jpg'),
('G006', 'Klakson terdengar pelan dan lampu utama redup saat mesin mati', 'G006.jpg'),
('G007', 'Putaran langsam (idle) mesin naik turun tidak stabil', 'G007.jpg'),
('G008', 'Lampu indikator MIL / Check Engine berkedip di speedometer', 'G008.jpg');

INSERT INTO aturan (id_kerusakan, id_gejala, bobot) VALUES
('K01', 'G001', 1.0),
('K01', 'G002', 1.0),
('K02', 'G003', 1.0),
('K02', 'G004', 1.0),
('K03', 'G005', 1.0),
('K03', 'G006', 1.0),
('K04', 'G003', 0.8),
('K04', 'G007', 1.0),
('K04', 'G008', 1.0);
