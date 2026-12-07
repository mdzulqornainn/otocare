package org.otocare.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Unit test kelas utilitas Format. */
class FormatTest {

    @Test
    void sisaHariNegatifDitulisLewat() {
        assertEquals("Lewat 3 hari", Format.sisaHariRelatif(-3));
    }

    @Test
    void sisaHariNolDitulisHariIni() {
        assertEquals("Hari ini", Format.sisaHariRelatif(0));
    }

    @Test
    void sisaHariLebihDariSebulanDitulisBulan() {
        assertEquals("2 bulan lagi", Format.sisaHariRelatif(65));
    }

    @Test
    void inisialDuaKataPertama() {
        assertEquals("MD", Format.inisial("Muhammad Dzulqornain"));
    }

    @Test
    void namaBulanIndonesia() {
        assertEquals("November 2026", Format.bulan("2026-11"));
    }
}
