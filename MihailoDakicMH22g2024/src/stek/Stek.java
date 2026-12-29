package stek;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class Stek extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private DefaultListModel<String> model = new DefaultListModel<String>();
	private JLabel lblBrojac;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Stek frame = new Stek();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Stek() {
		setTitle("Dakic Mihailo MH 22-2024");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JLabel lblNaslov = new JLabel("Stek - grupa A");
		lblNaslov.setFont(new Font("Times New Roman", Font.BOLD, 20));
		lblNaslov.setHorizontalAlignment(SwingConstants.CENTER);
		contentPane.add(lblNaslov, BorderLayout.NORTH);

		JList<String> list = new JList<String>(model);
		list.setBackground(Color.GRAY);
		contentPane.add(new JScrollPane(list), BorderLayout.CENTER);

		JPanel pnlWest = new JPanel();
		pnlWest.setLayout(new GridBagLayout());
		contentPane.add(pnlWest, BorderLayout.WEST);

		JButton btnDodaj = new JButton("Dodaj");
		btnDodaj.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dodaj();
			}
		});
		pnlWest.add(btnDodaj);

		JPanel pnlEast = new JPanel();
		pnlEast.setLayout(new BorderLayout());
		contentPane.add(pnlEast, BorderLayout.EAST);

		JButton btnUkloni = new JButton("Ukloni");
		btnUkloni.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ukloni();
			}
		});
		pnlEast.add(btnUkloni, BorderLayout.SOUTH);

		// SOUTH - brojac
		lblBrojac = new JLabel("Studenata u listi: 0");
		contentPane.add(lblBrojac, BorderLayout.SOUTH);
	}

	private void dodaj() {
		DlgStudent dialog = new DlgStudent();
		dialog.setLocationRelativeTo(this);
		dialog.setVisible(true);

		if (dialog.getStudent() != null) {
			model.add(0, dialog.getStudent());
			osveziBrojac();
		}
	}

	private void ukloni() {
		if (model.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Lista je prazna!", "Poruka",
					JOptionPane.INFORMATION_MESSAGE);
			return;
		}
		model.remove(0);
		osveziBrojac();
	}

	private void osveziBrojac() {
		lblBrojac.setText("Studenata u listi: " + model.getSize());
	}
}
