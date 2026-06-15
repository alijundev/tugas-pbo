# 📚 Sistem Manajemen Buku

Aplikasi **CRUD (Create, Read, Update, Delete)** sederhana untuk manajemen data buku, dibangun menggunakan Java dengan koneksi ke database MySQL. Dilengkapi fitur ekspor laporan ke PDF menggunakan JasperReports.

---

## 📋 Daftar Isi

- [Fitur](#-fitur)
- [Tech Stack](#-tech-stack)
- [Struktur Project](#-struktur-project)
- [Penjelasan Setiap File](#-penjelasan-setiap-file)
- [Prasyarat](#-prasyarat)
- [Cara Menjalankan](#-cara-menjalankan)
- [Skema Database](#-skema-database)
- [Screenshot Menu](#-screenshot-menu)

---

## ✨ Fitur

| No | Fitur | Deskripsi |
|----|-------|-----------|
| 1 | **Tambah Buku** | Menambahkan data buku baru (judul, penulis, tahun terbit) |
| 2 | **Lihat Buku** | Menampilkan seluruh data buku dalam format tabel |
| 3 | **Update Buku** | Mengubah data buku berdasarkan ID |
| 4 | **Hapus Buku** | Menghapus data buku berdasarkan ID |
| 5 | **Buat Report** | Mengekspor data buku ke file PDF menggunakan JasperReports |

---

## 🛠 Tech Stack

| Teknologi | Versi | Kegunaan |
|-----------|-------|----------|
| **Java** | 25 | Bahasa pemrograman utama |
| **Maven** | - | Build tool & dependency management |
| **MySQL** | 8.4 | Database relasional |
| **Docker Compose** | - | Menjalankan MySQL dalam container |
| **MySQL Connector/J** | 9.3.0 | JDBC driver untuk koneksi Java ↔ MySQL |
| **JasperReports** | 6.21.3 | Library untuk generate laporan PDF |

---

## 📁 Struktur Project

```
sistem-manajemen-buku/
│
├── pom.xml                         # Konfigurasi Maven (dependency & build)
├── compose.yaml                    # Docker Compose untuk MySQL
├── .gitignore                      # File yang diabaikan Git
├── README.md                       # Dokumentasi project (file ini)
│
├── database/
│   └── init.sql                    # SQL script inisialisasi tabel & data awal
│
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── manajemenbuku/
        │           ├── Main.java               # Entry point + menu CRUD
        │           ├── DatabaseConnection.java  # Koneksi ke database MySQL
        │           └── ReportBuku.java          # Generate laporan PDF
        │
        └── resources/
            └── laporan_buku.jrxml              # Template laporan JasperReports
```

---

## 📄 Penjelasan Setiap File

### Source Code Java (`src/main/java/com/manajemenbuku/`)

#### `Main.java`
Entry point aplikasi. Berisi:
- Method `main()` — menampilkan menu interaktif di terminal (loop `do-while`)
- Method `tambahBuku()` — INSERT data buku ke database menggunakan `PreparedStatement`
- Method `lihatBuku()` — SELECT semua data buku dan tampilkan ke terminal
- Method `updateBuku()` — UPDATE data buku berdasarkan ID
- Method `hapusBuku()` — DELETE data buku berdasarkan ID

> Semua operasi database menggunakan **try-with-resources** agar koneksi otomatis ditutup.

#### `DatabaseConnection.java`
Kelas utilitas yang menyediakan koneksi ke database MySQL. Berisi:
- Konstanta `DB_URL`, `USERNAME`, `PASSWORD` untuk konfigurasi koneksi
- Method `getConnection()` — mengembalikan objek `Connection` menggunakan `DriverManager`

#### `ReportBuku.java`
Kelas untuk generate laporan PDF. Berisi:
- Method `generateReport()` — compile template `.jrxml`, isi dengan data dari database, lalu ekspor ke `laporan_buku.pdf`

### Resources (`src/main/resources/`)

#### `laporan_buku.jrxml`
Template laporan JasperReports berformat XML. Mendefinisikan:
- Query SQL: `SELECT id, judul, penulis, tahun_terbit FROM buku`
- Layout halaman A4 dengan judul "LAPORAN DATA BUKU"
- Kolom tabel: ID, Judul, Penulis, Tahun

### Konfigurasi

#### `pom.xml`
File konfigurasi Maven yang mengatur:
- **Group ID**: `com.manajemenbuku`
- **Artifact ID**: `sistem-manajemen-buku`
- **Java version**: 15
- **Dependencies**: MySQL Connector/J, JasperReports
- **Plugins**: `exec-maven-plugin` (untuk run), `maven-jar-plugin` (untuk build JAR)

#### `compose.yaml`
Docker Compose untuk menjalankan MySQL 8.4:
- Container name: `mysql_manajemen_buku`
- Port: `3306`
- Auto-inisialisasi database dengan `database/init.sql`
- Data disimpan di Docker volume `mysql_data` (persisten)

#### `database/init.sql`
Script SQL dump yang dijalankan otomatis saat MySQL container pertama kali start:
- Membuat tabel `buku` (id, judul, penulis, tahun_terbit)
- Menyisipkan 2 data sampel

#### `.gitignore`
Mengabaikan file yang tidak perlu di-commit: `target/`, `*.class`, `lib/`, file IDE

---

## 🚀 Cara Menjalankan

### 1. Jalankan Database MySQL

```bash
docker compose up -d
```

Ini akan:
- Menjalankan MySQL 8.4 di port `3306`
- Membuat database `sistem_manajemen_buku`
- Membuat tabel `buku` dan mengisi data sampel dari `database/init.sql`

### 2. Compile Project

```bash
mvn compile
```

### 3. Jalankan Aplikasi

```bash
mvn exec:java
```

---

## 🗄 Skema Database

**Database**: `sistem_manajemen_buku`

**Tabel**: `buku`

| Kolom | Tipe | Keterangan |
|-------|------|------------|
| `id` | `INT` (PK, AUTO_INCREMENT) | ID unik buku |
| `judul` | `VARCHAR(100)` | Judul buku |
| `penulis` | `VARCHAR(100)` | Nama penulis |
| `tahun_terbit` | `INT` | Tahun terbit buku |

---

## 🖥 Screenshot Menu

```
===== CRUD BUKU =====
1. Tambah Buku
2. Lihat Buku
3. Update Buku
4. Hapus Buku
5. Buat report
6. Keluar
Pilih:
```

---

## 👤 Sulfikar Alijun (F1G124052)

Tugas Java Report — Mata Kuliah Object Oriented Programming (OOP)
