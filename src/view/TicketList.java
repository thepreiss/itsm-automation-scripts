package view;

import java.awt.BorderLayout;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import net.bytebuddy.asm.Advice.This;

import javax.swing.JTextPane;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.Scanner;
import java.awt.event.ActionEvent;

public class TicketList extends JDialog {
	
	private JTextArea txtChamados;	

	private final JPanel contentPanel = new JPanel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			TicketList dialog = new TicketList();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public TicketList() {
		getContentPane().setLayout(null);
		setTitle("Lista de chamados");
		setResizable(false);
		setAlwaysOnTop(true);
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			txtChamados = new JTextArea();
			txtChamados.setLineWrap(true);
			txtChamados.setBounds(10, 11, 414, 206);
			contentPanel.add(txtChamados);
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton btnOK = new JButton("OK");
				btnOK.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						PrintWriter writer;
						try {
							writer = new PrintWriter("./data/tickets.txt", "UTF-8");
							writer.print(txtChamados.getText());
							System.out.println("Saved new ticket list!");
							writer.close();
						} catch (FileNotFoundException | UnsupportedEncodingException e1) {
							e1.printStackTrace();
						}
						dispose();
					}
				});
				btnOK.setActionCommand("OK");
				buttonPane.add(btnOK);
				getRootPane().setDefaultButton(btnOK);
			}
		}
		
		
		try {
			File file = new File("./data/tickets.txt");

		    try (Scanner sc = new Scanner(file)) {
		    	sc.useDelimiter("\\Z");
				txtChamados.setText(sc.next());
				System.out.println("Loaded saved ticket list.");
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
	
	}

}
