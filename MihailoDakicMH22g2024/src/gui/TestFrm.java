package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.Random;
import java.awt.event.ActionEvent;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;

public class TestFrm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private final Random rand = new Random();

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TestFrm frame = new TestFrm();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public TestFrm() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(800, 400, 1300, 1000);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panelNorth = new JPanel();
		contentPane.add(panelNorth, BorderLayout.NORTH);

		JLabel lblNewLabel = new JLabel("Aplikacija za promenu boja");
		lblNewLabel.setFont(new Font("Arial Black", Font.BOLD, 22));
		panelNorth.add(lblNewLabel);

		JPanel panelCenter = new JPanel();
		contentPane.add(panelCenter, BorderLayout.CENTER);
		GridBagLayout gbl_panelCenter = new GridBagLayout();
		gbl_panelCenter.columnWidths = new int[] { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 15, 0, 0, 0, 0 };
		gbl_panelCenter.rowHeights = new int[] { 0, 0, 0, 0, 0, 15, 0, 15, 0, 15, 0, 0, 0 };
		gbl_panelCenter.columnWeights = new double[] { 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0,
				0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE };
		gbl_panelCenter.rowWeights = new double[] { 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0,
				Double.MIN_VALUE };
		panelCenter.setLayout(gbl_panelCenter);

		JLabel lblCrvena = new JLabel("crvena");
		lblCrvena.setFont(new Font("Dialog", Font.BOLD, 20));
		GridBagConstraints gbc_lblCrvena = new GridBagConstraints();
		gbc_lblCrvena.insets = new Insets(0, 0, 5, 5);
		gbc_lblCrvena.gridx = 15;
		gbc_lblCrvena.gridy = 4;
		panelCenter.add(lblCrvena, gbc_lblCrvena);

		JButton btnRed = new JButton("crvena");
		btnRed.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				panelCenter.setBackground(Color.red);
			}
		});
		btnRed.setFont(new Font("Dialog", Font.BOLD, 20));
		GridBagConstraints gbc_btnRed = new GridBagConstraints();
		gbc_btnRed.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnRed.insets = new Insets(0, 0, 5, 5);
		gbc_btnRed.gridx = 18;
		gbc_btnRed.gridy = 4;
		panelCenter.add(btnRed, gbc_btnRed);

		JLabel lblPlava = new JLabel("plava");
		lblPlava.setFont(new Font("Dialog", Font.BOLD, 20));
		GridBagConstraints gbc_lblPlava = new GridBagConstraints();
		gbc_lblPlava.insets = new Insets(0, 0, 5, 5);
		gbc_lblPlava.gridx = 15;
		gbc_lblPlava.gridy = 6;
		panelCenter.add(lblPlava, gbc_lblPlava);

		JButton btnBlue = new JButton("plava");
		btnBlue.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panelCenter.setBackground(Color.blue);
			}
		});
		btnBlue.setFont(new Font("Dialog", Font.BOLD, 20));
		GridBagConstraints gbc_btnBlue = new GridBagConstraints();
		gbc_btnBlue.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnBlue.insets = new Insets(0, 0, 5, 5);
		gbc_btnBlue.gridx = 18;
		gbc_btnBlue.gridy = 6;
		panelCenter.add(btnBlue, gbc_btnBlue);

		JLabel lblZuta = new JLabel("zuta");
		lblZuta.setFont(new Font("Dialog", Font.BOLD, 20));
		GridBagConstraints gbc_lblZuta = new GridBagConstraints();
		gbc_lblZuta.insets = new Insets(0, 0, 5, 5);
		gbc_lblZuta.gridx = 15;
		gbc_lblZuta.gridy = 8;
		panelCenter.add(lblZuta, gbc_lblZuta);

		JButton btnYellow = new JButton("zuta");
		btnYellow.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panelCenter.setBackground(Color.yellow);
			}
		});
		btnYellow.setFont(new Font("Dialog", Font.BOLD, 20));
		GridBagConstraints gbc_btnYellow = new GridBagConstraints();
		gbc_btnYellow.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnYellow.insets = new Insets(0, 0, 5, 5);
		gbc_btnYellow.gridx = 18;
		gbc_btnYellow.gridy = 8;
		panelCenter.add(btnYellow, gbc_btnYellow);

		JLabel lblNewLabel_1 = new JLabel("nasumicna");
		lblNewLabel_1.setFont(new Font("Dialog", Font.BOLD, 20));
		GridBagConstraints gbc_lblNewLabel_1 = new GridBagConstraints();
		gbc_lblNewLabel_1.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel_1.gridx = 15;
		gbc_lblNewLabel_1.gridy = 10;
		panelCenter.add(lblNewLabel_1, gbc_lblNewLabel_1);

		JButton btnRandom = new JButton("nasumicna");
		btnRandom.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int red = rand.nextInt(256);
				int green = rand.nextInt(256);
				int blue = rand.nextInt(256);
				Color color = new Color(red, green, blue);
				panelCenter.setBackground(color);
			}
		});
		btnRandom.setFont(new Font("Dialog", Font.BOLD, 20));
		GridBagConstraints gbc_btnRandom = new GridBagConstraints();
		gbc_btnRandom.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnRandom.insets = new Insets(0, 0, 5, 5);
		gbc_btnRandom.gridx = 18;
		gbc_btnRandom.gridy = 10;
		panelCenter.add(btnRandom, gbc_btnRandom);

		JPanel panelSouth = new JPanel();
		contentPane.add(panelSouth, BorderLayout.SOUTH);

		JButton btnMsg = new JButton("Klikni me");
		btnMsg.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				JOptionPane.showMessageDialog(null, "Prvi korak ka izradi grafickog intrefejsa");
			}
		});
		btnMsg.setFont(new Font("Dialog", Font.BOLD, 19));
		panelSouth.add(btnMsg);

	}

}
