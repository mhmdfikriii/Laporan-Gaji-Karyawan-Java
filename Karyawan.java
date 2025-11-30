public class Karyawan {

    private String golongan;
    private int jamLembur;

    // Array gaji pokok berdasarkan golongan
    private int[] gaji = {5000000, 6500000, 9500000};

    // Array persen lembur
    private int[] persenLembur = {30, 32, 34, 36, 38};

    public Karyawan(String golongan, int jamLembur) {
        this.golongan = golongan.toUpperCase();
        this.jamLembur = jamLembur;
    }

    public int getIndexGolongan() {
        switch (golongan) {
            case "A": return 0;
            case "B": return 1;
            case "C": return 2;
            default: return -1;
        }
    }

    public int getGajiPokok() {
        int idx = getIndexGolongan();
        return (idx >= 0) ? gaji[idx] : 0;
    }

    public int getPersenLembur() {
        if (jamLembur == 1) return persenLembur[0];
        if (jamLembur == 2) return persenLembur[1];
        if (jamLembur == 3) return persenLembur[2];
        if (jamLembur == 4) return persenLembur[3];
        if (jamLembur >= 5) return persenLembur[4];
        return 0;
    }

    public double hitungLembur() {
        return getGajiPokok() * (getPersenLembur() / 100.0);
    }

    public double totalGaji() {
        return getGajiPokok() + hitungLembur();
    }
}
