package org.otocare.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

/** Unit test aturan status pengingat servis. */
class JadwalPengingatTest {

    private static final LocalDate HARI_INI = LocalDate.of(2026, 12, 7);

    private JadwalPengingat buat(int odometer, Integer targetKm, LocalDate targetTanggal) {
        return new JadwalPengingat(1, 1, 1, "BE 1234 AB", "Toyota", "Ganti Oli",
                odometer, targetKm, targetTanggal);
    }

    @Test
    void jatuhTempoJikaKmTerlewati() {
        assertEquals(StatusPengingat.JATUH_TEMPO, buat(10_500, 10_000, null).cekStatus(HARI_INI));
    }

    @Test
    void segeraServisJikaSisaKmKurangDari500() {
        assertEquals(StatusPengingat.SEGERA_SERVIS, buat(9_700, 10_000, null).cekStatus(HARI_INI));
    }

    @Test
    void segeraServisJikaTanggalTujuhHariLagi() {
        assertEquals(StatusPengingat.SEGERA_SERVIS, buat(0, null, HARI_INI.plusDays(7)).cekStatus(HARI_INI));
    }

    @Test
    void jatuhTempoJikaTanggalLewat() {
        assertEquals(StatusPengingat.JATUH_TEMPO, buat(0, null, HARI_INI.minusDays(1)).cekStatus(HARI_INI));
    }

    @Test
    void amanJikaMasihJauh() {
        assertEquals(StatusPengingat.AMAN, buat(5_000, 10_000, HARI_INI.plusDays(60)).cekStatus(HARI_INI));
    }

    @Test
    void wajibPunyaTarget() {
        assertThrows(IllegalArgumentException.class, () -> buat(0, null, null));
    }
}
