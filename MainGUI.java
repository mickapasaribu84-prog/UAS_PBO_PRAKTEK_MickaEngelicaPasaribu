import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainGUI extends JFrame {
    private JTextField txtNama = new JTextField(15);
    private JTextField txtBounty = new JTextField(15);
    private JButton btnTambah = new JButton("Tambahkan");
    private JTable table = new JTable();
    private DefaultTableModel tableModel;
    private TargetDAO dao = new TargetDAO();

    public MainGUI() {
        setTitle("Aplikasi Database Buronan (Bounty Target)");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Layout Panel Input
        JPanel panelInput = new JPanel(new GridLayout(3, 2, 5, 5));
        panelInput.add(new JLabel(" Nama Target:"));
        panelInput.add(txtNama);
        panelInput.add(new JLabel(" Harga Bounty:"));
        panelInput.add(txtBounty);
        panelInput.add(new JLabel());
        panelInput.add(btnTambah);

        // Setup JTable
        tableModel = new DefaultTableModel(new String[]{"ID", "Nama Target", "Harga Bounty"}, 0);
        table.setModel(tableModel);
        loadTableData();

        // Tambah ke Frame
        add(panelInput, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // [UAS] - Bukti Pemahaman: Suntikkan Lambda Listener pada tombol "Tambahkan"
        btnTambah.addActionListener(e -> {
            String nama = txtNama.getText();
            String bountyStr = txtBounty.getText();

            // Exception Defense (M10, M13): Try-Catch untuk NumberFormatException
            try {
                int bounty = Integer.parseInt(bountyStr);

                if (nama.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Nama target tidak boleh kosong!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Simpan ke database via DAO
                Target targetBaru = new Target(nama, bounty);
                dao.simpanTarget(targetBaru);

                // Refresh Tampilan JTable
                loadTableData();

                // Bersihkan form input
                txtNama.setText("");
                txtBounty.setText("");
                JOptionPane.showMessageDialog(this, "Target berhasil ditambahkan!");

            } catch (NumberFormatException ex) {
                // Munculkan JOptionPane error jika user menginput huruf di kolom bounty
                JOptionPane.showMessageDialog(this, "Harga Bounty harus berupa angka (Integer)!", "Format Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void loadTableData() {
        // [UAS] - Bukti Pemahaman: Membersihkan DefaultTableModel dengan setRowCount(0) dan me-refresh isi JTable
        tableModel.setRowCount(0);
        List<Target> list = dao.tampilkanData();
        for (Target t : list) {
            tableModel.addRow(new Object[]{t.getId(), t.getNamaTarget(), t.getHargaBounty()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGUI().setVisible(true));
    }
}