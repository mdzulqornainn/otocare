# 🚗 OtoCare — Aplikasi Pengingat Servis Kendaraan

OtoCare adalah aplikasi desktop berbasis **JavaFX** untuk membantu pemilik kendaraan mencatat mobil dan motor,
menyimpan riwayat servis, dan mendapatkan **pengingat servis berikutnya** berdasarkan **kilometer** maupun **tanggal**.

> Proyek Ujian Akhir Praktikum (UAP) mata kuliah **Pemrograman Berorientasi Objek (PBO)**.

## 🎯 Tujuan Proyek

Banyak pemilik kendaraan lupa jadwal ganti oli atau servis berkala sehingga kendaraan cepat rusak dan
biaya perbaikan membengkak. OtoCare bertujuan:
1. Mencatat data kendaraan dan seluruh riwayat servisnya di satu tempat.
2. Memberi **pengingat otomatis** kapan servis berikutnya harus dilakukan (berdasarkan KM dan tanggal).
3. Menyajikan ringkasan pengeluaran servis agar pemilik dapat mengatur biaya perawatan.
4. Menerapkan konsep **PBO**, arsitektur **MVC**, **Clean Code**, dan **Unit Testing** sesuai ketentuan UAP.

---

## ✨ Fitur Utama

| Fitur | Keterangan |
|---|---|
| 🔐 Login & Registrasi | Password disimpan dalam bentuk hash **SHA-256** |
| 🚙 CRUD Kendaraan | Tambah, lihat, ubah, hapus **Mobil** dan **Motor** |
| 🧾 Riwayat Servis | Catat tanggal, odometer, biaya, bengkel, dan catatan servis |
| 🔔 Pengingat Servis | Status otomatis **Aman / Segera Servis / Jatuh Tempo** + popup notifikasi |
| 📊 Dashboard | Ringkasan jumlah kendaraan, jadwal yang perlu perhatian, biaya bulan ini |
| 📈 Laporan Bulanan | Total & rata-rata pengeluaran servis per bulan |
| 💾 Simpan / Muat File | Simpan data kendaraan ke file (serialization) dan ekspor laporan `.txt` |

### Aturan Status Pengingat
| Status | Kondisi |
|---|---|
| 🟢 **Aman** | Masih jauh dari target |
| 🟡 **Segera Servis** | Sisa < 500 km **atau** ≤ 7 hari lagi |
| 🔴 **Jatuh Tempo** | Target KM sudah terlewati **atau** tanggal sudah lewat |

---

## 🛠️ Teknologi

- **Java 25**
- **JavaFX 25** (antarmuka grafis)
- **MySQL 8** + JDBC (`mysql-connector-j`)
- **Maven** (build & dependency)
- **JUnit 5** (unit testing)

---

## 📂 Struktur Project (MVC)

```
otocare/
├── pom.xml                         # konfigurasi Maven
├── schema.sql                      # skema database + data dummy
├── README.md
└── src/
    ├── main/
    │   ├── java/org/otocare/
    │   │   ├── Main.java           # [Controller] titik masuk, login, navigasi, notifikasi
    │   │   ├── model/              # [Model] data & aturan bisnis
    │   │   │   ├── Kendaraan.java        (induk, + class Stnk → komposisi)
    │   │   │   ├── Mobil.java            (extends Kendaraan)
    │   │   │   ├── Motor.java            (extends Kendaraan)
    │   │   │   ├── Remindable.java       (interface)
    │   │   │   ├── JadwalPengingat.java  (implements Remindable)
    │   │   │   ├── StatusPengingat.java  (enum)
    │   │   │   ├── RiwayatServis.java
    │   │   │   ├── KategoriServis.java
    │   │   │   ├── Pengguna.java
    │   │   │   ├── Bengkel.java          (agregasi + file I/O)
    │   │   │   ├── Montir.java           (asosiasi)
    │   │   │   └── LaporanBulanan.java
    │   │   ├── dao/                # akses database (JDBC)
    │   │   │   ├── DatabaseConnection.java
    │   │   │   ├── PenggunaDAO.java
    │   │   │   ├── KendaraanDAO.java
    │   │   │   ├── RiwayatDAO.java       (transaksi commit/rollback)
    │   │   │   └── PengingatDAO.java     (upsert ON DUPLICATE KEY)
    │   │   ├── ui/                 # [View] tampilan JavaFX
    │   │   │   ├── Halaman.java          (interface halaman)
    │   │   │   ├── HalamanDashboard.java
    │   │   │   ├── HalamanKendaraan.java
    │   │   │   ├── HalamanRiwayat.java
    │   │   │   ├── HalamanPengingat.java
    │   │   │   ├── HalamanLaporan.java
    │   │   │   ├── Tampilan.java         (komponen UI reusable)
    │   │   │   ├── Tabel.java
    │   │   │   └── Ilustrasi.java
    │   │   └── util/
    │   │       ├── Format.java           (format Rupiah, tanggal, dll.)
    │   │       └── Keamanan.java         (hash SHA-256)
    │   └── resources/css/style.css
    └── test/java/org/otocare/      # unit test JUnit 5
        ├── model/KendaraanTest.java
        ├── model/JadwalPengingatTest.java
        └── util/FormatTest.java
```

---

## 🗄️ Database

Database `otocare_db` terdiri dari 5 tabel:

```
users ──< kendaraan ──< riwayat_servis >── kategori_servis
                  └──< jadwal_pengingat >──┘
```

| Tabel | Keterangan |
|---|---|
| `users` | Akun pengguna (password hash SHA-256) |
| `kendaraan` | Data mobil/motor milik user (FK `users`, ON DELETE CASCADE) |
| `kategori_servis` | Jenis servis: ganti oli, servis rem, dll. |
| `riwayat_servis` | Catatan servis (CHECK `biaya >= 0`) |
| `jadwal_pengingat` | Target KM/tanggal (UNIQUE per kendaraan + kategori) |

---

## ▶️ Cara Menjalankan

### Prasyarat
| Kebutuhan | Versi | Keterangan |
|---|---|---|
| **JDK** | 25 | Sesuai `maven.compiler.release` di `pom.xml` |
| **Maven** | 3.9+ | Sudah bawaan IntelliJ IDEA; build tool proyek ini (tidak memakai Gradle) |
| **JavaFX** | 25 | Diunduh otomatis oleh Maven |
| **MySQL** | 8.0+ | Lewat Laragon / XAMPP |
| **JUnit** | 5.11 | Diunduh otomatis oleh Maven |
| **IDE** | IntelliJ IDEA | Disarankan |

### Langkah
1. **Clone repository**
   ```bash
   git clone https://github.com/<username>/otocare.git
   ```
2. **Siapkan database**: nyalakan MySQL di Laragon, buka HeidiSQL, lalu jalankan file `schema.sql`.
   > ⚠️ Script ini menghapus lalu membuat ulang database `otocare_db`.
3. **Cek koneksi**: default `localhost:3306`, user `root`, password kosong
   (bisa diubah di `dao/DatabaseConnection.java` atau lewat environment variable
   `OTOCARE_DB_URL`, `OTOCARE_DB_USER`, `OTOCARE_DB_PASS`).
4. **Buka di IntelliJ IDEA** → klik **Reload All Maven Projects**.
5. **Jalankan aplikasi**: run `org.otocare.Main`, atau panel Maven → **Plugins → javafx → javafx:run**.

### Akun Demo
| Username | Password |
|---|---|
| `admin` | `admin123` |

---

## 🧪 Cara Menjalankan Test

**Lewat IntelliJ IDEA:**
- Panel **Maven → Lifecycle → test**, atau
- Klik kanan folder `src/test/java` → **Run 'All Tests'**

**Lewat terminal** (jika Maven terpasang):
```bash
mvn test
```

### Daftar Test (pola Arrange–Act–Assert)
| Kelas Test | Yang diuji |
|---|---|
| `KendaraanTest` | Validasi plat nomor, odometer tidak boleh turun, jumlah pintu, polymorphism `getTipe()`, nomor STNK |
| `JadwalPengingatTest` | Penentuan status Aman / Segera Servis / Jatuh Tempo, validasi target wajib |
| `FormatTest` | Format sisa hari, inisial nama, nama bulan Indonesia |

---

## 🧱 Penerapan Konsep PBO

| Konsep | Penerapan |
|---|---|
| **Encapsulation** | Semua atribut `private`; setter memvalidasi data (plat, odometer, jumlah pintu, biaya) |
| **Inheritance** | `Mobil` dan `Motor` mewarisi `Kendaraan` |
| **Polymorphism (Override)** | `getTipe()`, `getInfo()`, `getDetailKhusus()` berbeda untuk Mobil & Motor |
| **Polymorphism (Overloading)** | Dua constructor `Kendaraan`; `cekStatus()` & `cekStatus(LocalDate)` |
| **Interface** | `Remindable` (pengingat), `Halaman` (setiap halaman UI) |
| **Komposisi** | `Kendaraan` memiliki `Stnk` (dibuat di dalam constructor) |
| **Agregasi** | `Bengkel` menampung daftar `Kendaraan` yang dibuat di luar |
| **Asosiasi** | `Montir.servis(Kendaraan)` |
| **Enum** | `StatusPengingat` (label + warna badge) |
| **Exception Handling** | `IllegalArgumentException` untuk input salah, `SQLException` untuk database |
| **File I/O** | Serialization & ekspor teks di `Bengkel` |

---

## 🧹 Clean Code & Refactoring

| Code Smell | Teknik Refactoring | Hasil |
|---|---|---|
| Magic Number `2` & `6` di `Mobil` | Replace Magic Number with Constant | `PINTU_MINIMAL`, `PINTU_MAKSIMAL` |
| Magic Number `30` di `Format` | Replace Magic Number with Constant | `HARI_PER_BULAN` |
| Kondisi panjang di `cekStatus()` | Decompose Conditional | `sudahLewat()`, `sudahDekat()` |
| `cekStatus()` bergantung `LocalDate.now()` | Overloading parameter tanggal | `cekStatus(LocalDate)` dapat diuji |

Praktik lain yang diterapkan:
- Query memakai **PreparedStatement** (aman dari SQL Injection)
- **Transaksi** database saat mencatat servis (commit / rollback)
- Komponen UI yang dipakai berulang dikumpulkan di `Tampilan` dan `Tabel` (menghindari duplikasi)

### Catatan Code Review (rencana pengembangan)
- `Main.java` dan `HalamanKendaraan.java` masih cukup panjang → akan dipecah menjadi kelas yang lebih kecil.

---

## 👤 Pembuat

**Muhammad Dzulqornain**
Mata Kuliah Pemrograman Berorientasi Objek
