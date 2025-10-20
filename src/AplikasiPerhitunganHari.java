import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.time.format.TextStyle;
import java.util.*;
import com.toedter.calendar.JCalendar;

public class AplikasiPerhitunganHari extends JFrame {
    private JComboBox<String> comboBulan;
    private JSpinner spinnerTahun;
    private JButton btnHitung, btnSelisih;
    private JLabel lblHasil, lblInfoTambahan;
    private JCalendar kalender1, kalender2;

    public AplikasiPerhitunganHari() {
        setTitle("Aplikasi Perhitungan Hari");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 600);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(12, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblBulan = new JLabel("Pilih Bulan:");
        comboBulan = new JComboBox<>(new String[]{
                "Januari", "Februari", "Maret", "April", "Mei", "Juni",
                "Juli", "Agustus", "September", "Oktober", "November", "Desember"
        });

        JLabel lblTahun = new JLabel("Masukkan Tahun:");
        spinnerTahun = new JSpinner(new SpinnerNumberModel(2025, 1, 9999, 1));

        JLabel lblKalender1 = new JLabel("Pilih Bulan & Tahun (opsional):");
        kalender1 = new JCalendar();

        JLabel lblKalender2 = new JLabel("Pilih Tanggal Kedua (untuk menghitung selisih hari):");
        kalender2 = new JCalendar();

        btnHitung = new JButton("Hitung Jumlah Hari");
        btnSelisih = new JButton("Hitung Selisih Dua Tanggal");

        lblHasil = new JLabel("Hasil akan ditampilkan di sini", SwingConstants.CENTER);
        lblInfoTambahan = new JLabel("", SwingConstants.CENTER);

        panel.add(lblBulan);
        panel.add(comboBulan);
        panel.add(lblTahun);
        panel.add(spinnerTahun);
        panel.add(lblKalender1);
        panel.add(kalender1);
        panel.add(btnHitung);
        panel.add(lblHasil);
        panel.add(lblInfoTambahan);
        panel.add(lblKalender2);
        panel.add(kalender2);
        panel.add(btnSelisih);

        add(panel);

        // Event Tombol Hitung
        btnHitung.addActionListener(e -> hitungHari());

        // Event Tombol Selisih
        btnSelisih.addActionListener(e -> hitungSelisih());

        // Event Perubahan Tahun
        spinnerTahun.addChangeListener(e -> hitungHari());
    }

    // === Fungsi Hitung Jumlah Hari ===
    private void hitungHari() {
        int bulan = comboBulan.getSelectedIndex() + 1;
        int tahun = (int) spinnerTahun.getValue();

        YearMonth ym = YearMonth.of(tahun, bulan);
        int jumlahHari = ym.lengthOfMonth();

        LocalDate first = ym.atDay(1);
        LocalDate last = ym.atEndOfMonth();

        lblHasil.setText("Jumlah hari pada " + comboBulan.getSelectedItem() + " " + tahun + " adalah " + jumlahHari + " hari.");
        lblInfoTambahan.setText("Hari pertama: " +
                first.getDayOfWeek().getDisplayName(TextStyle.FULL, new Locale("id", "ID")) +
                " | Hari terakhir: " +
                last.getDayOfWeek().getDisplayName(TextStyle.FULL, new Locale("id", "ID")));
    }

    // === Fungsi Hitung Selisih Hari ===
    private void hitungSelisih() {
        Calendar cal1 = kalender1.getCalendar();
        Calendar cal2 = kalender2.getCalendar();

        LocalDate tanggal1 = LocalDate.of(
                cal1.get(Calendar.YEAR),
                cal1.get(Calendar.MONTH) + 1,
                cal1.get(Calendar.DAY_OF_MONTH)
        );
        LocalDate tanggal2 = LocalDate.of(
                cal2.get(Calendar.YEAR),
                cal2.get(Calendar.MONTH) + 1,
                cal2.get(Calendar.DAY_OF_MONTH)
        );

        long selisih = Math.abs(java.time.temporal.ChronoUnit.DAYS.between(tanggal1, tanggal2));

        JOptionPane.showMessageDialog(this,
                "Selisih antara dua tanggal adalah " + selisih + " hari.",
                "Hasil Selisih Hari",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AplikasiPerhitunganHari().setVisible(true));
    }
}
