package org.otocare.model;

/** Kendaraan jenis mobil; menambah atribut jumlah pintu (Inheritance). */
public class Mobil extends Kendaraan {
    private static final long serialVersionUID = 1L;
    /** Jumlah pintu paling sedikit. */
    public static final int PINTU_MINIMAL = 2;
    /** Jumlah pintu paling banyak. */
    public static final int PINTU_MAKSIMAL = 6;
    private int jumlahPintu;

    public Mobil(String platNomor, String merk, String pemilik, int jumlahPintu) {
        super(platNomor, merk, pemilik);
        setJumlahPintu(jumlahPintu);
    }

    public Mobil(int id, String platNomor, String merk, String pemilik, int odometer, int jumlahPintu) {
        super(id, platNomor, merk, pemilik, odometer);
        setJumlahPintu(jumlahPintu);
    }

    public int getJumlahPintu() { return jumlahPintu; }
    public void setJumlahPintu(int jumlahPintu) {
        if (jumlahPintu < PINTU_MINIMAL || jumlahPintu > PINTU_MAKSIMAL) {
            throw new IllegalArgumentException("Jumlah pintu harus berada pada rentang " + PINTU_MINIMAL + " sampai " + PINTU_MAKSIMAL + "!");
        }
        this.jumlahPintu = jumlahPintu;
    }

    @Override
    public String getTipe() { return "Mobil"; }

    @Override
    public String getDetailKhusus() { return jumlahPintu + " pintu"; }

    @Override
    public String getNilaiKhusus() { return String.valueOf(jumlahPintu); }

    @Override
    public String getInfo() {
        return "[MOBIL] " + super.getInfo() + " | Jumlah Pintu: " + jumlahPintu;
    }
}
