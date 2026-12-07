# OtoCare - Aplikasi Pengingat Servis Kendaraan

Aplikasi desktop JavaFX untuk mencatat kendaraan (mobil/motor), riwayat servis,
pengingat servis (berdasarkan KM dan tanggal), dan laporan bulanan.

**Teknologi:** Java 25, JavaFX 25, MySQL (JDBC), Maven, JUnit 5.

## Fitur
- Login pengguna
- CRUD kendaraan (Mobil & Motor)
- Riwayat servis
- Pengingat servis dengan status AMAN / SEGERA SERVIS / JATUH TEMPO
- Dashboard dan laporan bulanan

## Struktur Project (MVC)
```
src/main/java/org/otocare/
├── model/   Kendaraan, Mobil, Motor, JadwalPengingat (implements Remindable), RiwayatServis, dll.   -> Model
├── dao/     DatabaseConnection, KendaraanDAO, RiwayatDAO, PengingatDAO, PenggunaDAO              -> akses data
├── ui/      Halaman*, Tabel, Tampilan, Ilustrasi                                                  -> View
├── util/    Format, Keamanan                                                                      -> utilitas
└── Main.java  titik masuk aplikasi & navigasi                                                      -> Controller
src/test/java/   unit test JUnit 5
schema.sql       skema database MySQL
```

## Cara Menjalankan
1. Nyalakan MySQL (Laragon), lalu jalankan `schema.sql` di HeidiSQL.
2. Buka project di IntelliJ IDEA lalu Reload Maven.
3. Jalankan `org.otocare.Main`, atau di panel Maven pilih Plugins → javafx → javafx:run.

## Cara Menjalankan Test
- IntelliJ: panel **Maven → Lifecycle → test**, atau klik kanan `src/test/java` lalu **Run 'All Tests'**.
- Terminal (jika Maven terpasang): `mvn test`

Test yang tersedia (pola Arrange-Act-Assert):
- `KendaraanTest`: validasi plat, odometer tidak boleh turun, jumlah pintu, polymorphism `getTipe()`
- `JadwalPengingatTest`: penentuan status pengingat
- `FormatTest`: format teks sisa hari, inisial, nama bulan

## Clean Code & Refactoring
| Code smell | Refactoring |
|---|---|
| Magic Number `2`/`6` di `Mobil` | Replace Magic Number with Constant → `PINTU_MINIMAL`, `PINTU_MAKSIMAL` |
| Magic Number `30` di `Format` | Replace Magic Number with Constant → `HARI_PER_BULAN` |
| Kondisi panjang di `cekStatus()` | Decompose Conditional → `sudahLewat()`, `sudahDekat()` |
| `cekStatus()` bergantung `LocalDate.now()` (sulit dites) | Overloading `cekStatus(LocalDate)` dan `getSisaHari(LocalDate)` |

## Konsep PBO
- **Encapsulation:** field private dan setter dengan validasi (plat, odometer, jumlah pintu)
- **Inheritance:** `Kendaraan` → `Mobil`, `Motor`
- **Polymorphism:** override `getTipe()`, `getInfo()`; interface `Remindable`; overloading constructor dan `cekStatus`
- **Composition:** `Kendaraan` memiliki `Stnk`
