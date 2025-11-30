import javax.swing.*;

public class FormGaji extends JFrame {

    public FormGaji() {
        setTitle("Hitung Gaji Karyawan");
        setSize(500, 450);                 // <- Diperbesar
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel lblGol = new JLabel("Golongan (A/B/C):");
        lblGol.setBounds(30, 30, 150, 25);
        add(lblGol);

        JTextField txtGol = new JTextField();
        txtGol.setBounds(180, 30, 200, 25);
        add(txtGol);

        JLabel lblJam = new JLabel("Jam Lembur:");
        lblJam.setBounds(30, 70, 150, 25);
        add(lblJam);

        JTextField txtJam = new JTextField();
        txtJam.setBounds(180, 70, 200, 25);
        add(txtJam);

        JButton btnHitung = new JButton("Hitung");
        btnHitung.setBounds(180, 120, 120, 35);
        add(btnHitung);

        // AREA HASIL DIBUAT BERSCROLL
        JTextArea hasil = new JTextArea();
        hasil.setEditable(false);

        JScrollPane scroll = new JScrollPane(hasil);
        scroll.setBounds(30, 180, 430, 200);   // <- Tidak terpotong & luas
        add(scroll);

        btnHitung.addActionListener(e -> {
            String gol = txtGol.getText();
            int jam = Integer.parseInt(txtJam.getText());

            Karyawan k = new Karyawan(gol, jam);

            hasil.setText(
                "=== HASIL GAJI ===\n" +
                "Golongan: " + gol +
                "\nGaji Pokok: Rp " + k.getGajiPokok() +
                "\nPersen Lembur: " + k.getPersenLembur() + "%" +
                "\nGaji Lembur: Rp " + k.hitungLembur() +
                "\nTotal Gaji: Rp " + k.totalGaji()
            );
        });

        setVisible(true);
    }
}
