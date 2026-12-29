package stek;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class DlgStudent extends JDialog {

	private static final long serialVersionUID = 1L;
	private JTextField txtIme;
	private JTextField txtPrezime;
	private JTextField txtBroj;
	private JComboBox<String> cbSmer;
	private JComboBox<Integer> cbGodina;
	private String student = null;

	public DlgStudent() {
		setTitle("Student");
		setModal(true);
		setResizable(false);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());

		JPanel pnlNorth = new JPanel();
		pnlNorth.setLayout(new GridBagLayout());
		getContentPane().add(pnlNorth, BorderLayout.NORTH);

		txtIme = new JTextField(10);
		txtPrezime = new JTextField(10);
		txtBroj = new JTextField(10);
		cbSmer = new JComboBox<String>(new String[] { "IM", "MH", "IIS" });
		cbGodina = new JComboBox<Integer>();
		for (int g = 2012; g <= 2026; g++) {
			cbGodina.addItem(g);
		}

		dodajKomponentu(pnlNorth, new JLabel("Ime:"), 0, 0);
		dodajKomponentu(pnlNorth, txtIme, 2, 0);
		dodajKomponentu(pnlNorth, new JLabel("Prezime:"), 0, 1);
		dodajKomponentu(pnlNorth, txtPrezime, 2, 1);
		dodajKomponentu(pnlNorth, new JLabel("Broj indeksa:"), 0, 2);
		dodajKomponentu(pnlNorth, cbSmer, 1, 2);
		dodajKomponentu(pnlNorth, txtBroj, 2, 2);
		dodajKomponentu(pnlNorth, new JLabel("/"), 3, 2);
		dodajKomponentu(pnlNorth, cbGodina, 4, 2);

		JPanel pnlSouth = new JPanel();
		getContentPane().add(pnlSouth, BorderLayout.SOUTH);

		JButton btnPotvrdi = new JButton("Potvrdi");
		btnPotvrdi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				potvrdi();
			}
		});
		pnlSouth.add(btnPotvrdi);
		getRootPane().setDefaultButton(btnPotvrdi);

		JButton btnPonisti = new JButton("Poni\u0161ti");
		btnPonisti.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		pnlSouth.add(btnPonisti);
	}

	private void dodajKomponentu(JPanel panel, java.awt.Component c, int x, int y) {
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = x;
		gbc.gridy = y;
		gbc.insets = new Insets(0, 0, 5, 5);
		gbc.anchor = GridBagConstraints.WEST;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		panel.add(c, gbc);
	}

	private void potvrdi() {
		String ime = txtIme.getText().trim();
		String prezime = txtPrezime.getText().trim();
		String brojTekst = txtBroj.getText().trim();

		if (ime.isEmpty() || prezime.isEmpty() || brojTekst.isEmpty()) {
			greska("Sva polja su obavezna!");
			return;
		}

		int broj;
		try {
			broj = Integer.parseInt(brojTekst);
		} catch (NumberFormatException ex) {
			greska("Broj indeksa mora biti broj!");
			return;
		}

		if (broj <= 0) {
			greska("Broj indeksa mora biti ve\u0107i od nule!");
			return;
		}

		student = ime + " " + prezime + " " + cbSmer.getSelectedItem() + " "
				+ broj + "/" + cbGodina.getSelectedItem();
		dispose();
	}

	private void greska(String poruka) {
		JOptionPane.showMessageDialog(this, poruka, "Gre\u0161ka", JOptionPane.ERROR_MESSAGE);
	}

	public String getStudent() {
		return student;
	}
}
