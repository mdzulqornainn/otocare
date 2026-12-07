package org.otocare.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/** Unit test Kendaraan, Mobil, Motor (Encapsulation, Inheritance, Polymorphism). */
class KendaraanTest {

    @Test
    void platNomorDiubahKeHurufBesar() {
        // Arrange & Act
        Kendaraan k = new Mobil("be 1234 ab", "Toyota", "Dzul", 4);
        // Assert
        assertEquals("BE 1234 AB", k.getPlatNomor());
    }

    @Test
    void platNomorTidakValidDitolak() {
        assertThrows(IllegalArgumentException.class, () -> new Motor("123ABC", "Honda", "Dzul", "Matic"));
    }

    @Test
    void odometerTidakBolehTurun() {
        Kendaraan k = new Mobil(1, "BE 1234 AB", "Toyota", "Dzul", 10_000, 4);
        assertThrows(IllegalArgumentException.class, () -> k.setOdometer(9_000));
    }

    @Test
    void odometerBolehNaik() {
        Kendaraan k = new Mobil(1, "BE 1234 AB", "Toyota", "Dzul", 10_000, 4);
        k.setOdometer(12_000);
        assertEquals(12_000, k.getOdometer());
    }

    @Test
    void jumlahPintuDiLuarRentangDitolak() {
        assertThrows(IllegalArgumentException.class, () -> new Mobil("BE 1234 AB", "Toyota", "Dzul", 8));
    }

    @Test
    void polymorphismGetTipe() {
        Kendaraan mobil = new Mobil("BE 1234 AB", "Toyota", "Dzul", 4);
        Kendaraan motor = new Motor("BE 5678 CD", "Honda", "Dzul", "Matic");
        assertEquals("Mobil", mobil.getTipe());
        assertEquals("Motor", motor.getTipe());
    }

    @Test
    void nomorStnkDibentukDariPlat() {
        Kendaraan k = new Motor("BE 5678 CD", "Honda", "Dzul", "Matic");
        assertEquals("STNK-BE5678CD", k.getNomorStnk());
    }
}
