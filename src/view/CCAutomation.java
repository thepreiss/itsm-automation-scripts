package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.openqa.selenium.WebDriver;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.Scanner;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;
import java.awt.Window.Type;
import javax.swing.JToggleButton;
import java.awt.Color;
import java.awt.Toolkit;
import javax.swing.DropMode;
import javax.swing.JFormattedTextField;

public class CCAutomation extends JFrame {

	private JPanel contentPane;
	private JTextField txtCorporateMail;
	private JTextField txtMotivoTC;
	private JLabel lblMotivoTC;
	private JTextField txtContato;
	private JTextField txtTelefone;
	private JComboBox cmbStatus;
	private JComboBox cmbLoginType;
	private JTextArea txtProvidencias;
	private String chamados;
	private model.EdgeWEBDriver browser = new model.EdgeWEBDriver();
	private WebDriver driver;
	private controller.Authentication auth = new controller.Authentication();
	private controller.Macro macro = new controller.Macro();
	private boolean authControl = false;
	private String dataAG = "", horaAG = "", horaAGfim = ""; 
	private JTextField txtTecnico;
	
	class WindowEventHandler extends WindowAdapter {
		  public void windowClosing(WindowEvent evt) {
		    if (driver != null) {
		    	System.out.println(driver);
		    	driver = browser.DropSession();
		    	System.exit(0);
		    } else {
		    	System.exit(0);
		    }
		  }
		}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CCAutomation frame = new CCAutomation();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
	public String getMail() {
		return this.txtCorporateMail.getText();
	}
	public String getMotivoTC() {
		return this.txtMotivoTC.getText();
	}
	public String getContato() {
		return this.txtContato.getText();
	}
	public String getTelefone() {
		return this.txtTelefone.getText();
	}
	public String getTipoOperacao() {
		return this.cmbStatus.getSelectedItem().toString();
	}
	public String getProvidencias() {
		return this.txtProvidencias.getText();
	}
	public String getChamados() {
		return this.chamados;
	}
	public String getTecnico() {
		return this.txtTecnico.getText();
	}

	/**
	 * Create the frame.
	 */
	public CCAutomation() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(CCAutomation.class.getResource("/resources/glass.png")));
		setResizable(false);
		setTitle("CCAutomation");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 527, 364);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblCorporateMail = new JLabel("E-mail corporativo:");
		lblCorporateMail.setBounds(10, 11, 75, 14);
		contentPane.add(lblCorporateMail);
		
		txtCorporateMail = new JTextField();
		txtCorporateMail.setBounds(82, 8, 208, 20);
		contentPane.add(txtCorporateMail);
		txtCorporateMail.setColumns(10);
		
		cmbStatus = new JComboBox();
		cmbStatus.setModel(new DefaultComboBoxModel(new String[] {"TC", "AG", "N2", "PS", "AD", "P1", "PR"}));
		cmbStatus.setBounds(82, 39, 208, 22);
		cmbStatus.addItemListener(new ItemListener() {
		    public void itemStateChanged(ItemEvent arg0) {
		    	txtProvidencias.setText("");
		        if (cmbStatus.getSelectedItem().toString().compareTo("AG") == 0 ) {
		        	txtMotivoTC.setEnabled(false);
		        	lblMotivoTC.setEnabled(false);
		        	txtContato.setEnabled(true);
		        	txtTelefone.setEnabled(true);
		        	txtTecnico.setEnabled(true);
		        } else if (cmbStatus.getSelectedItem().toString().compareTo("TC") == 0) {
		        	txtMotivoTC.setEnabled(true);
		        	lblMotivoTC.setEnabled(true);
		        	txtContato.setEnabled(true);
		        	txtTelefone.setEnabled(true);
		        	txtTecnico.setEnabled(false);
		        } else if (cmbStatus.getSelectedItem().toString().compareTo("N2") == 0) {
		        	txtMotivoTC.setEnabled(false);
		        	lblMotivoTC.setEnabled(false);
		        	txtContato.setEnabled(false);
		        	txtTelefone.setEnabled(false);
		        	txtTecnico.setEnabled(true);
		        } else if (cmbStatus.getSelectedItem().toString().compareTo("PS") == 0) {
		        	txtMotivoTC.setEnabled(false);
        			lblMotivoTC.setEnabled(false);
        			txtContato.setEnabled(false);
        			txtTelefone.setEnabled(false);
        			txtTecnico.setEnabled(false);
		        } else if (cmbStatus.getSelectedItem().toString().compareTo("AD") == 0) {
		        	txtMotivoTC.setEnabled(false);
        			lblMotivoTC.setEnabled(false);
        			txtContato.setEnabled(true);
        			txtTelefone.setEnabled(true);
        			txtTecnico.setEnabled(false);
		        } else if (cmbStatus.getSelectedItem().toString().compareTo("P1") == 0) {
		        	txtMotivoTC.setEnabled(false);
        			lblMotivoTC.setEnabled(false);
        			txtContato.setEnabled(false);
        			txtTelefone.setEnabled(false);
        			txtTecnico.setEnabled(false);
		        } else if (cmbStatus.getSelectedItem().toString().compareTo("PR") == 0) {
		        	txtMotivoTC.setEnabled(false);
        			lblMotivoTC.setEnabled(false);
        			txtContato.setEnabled(true);
        			txtTelefone.setEnabled(true);
        			txtTecnico.setEnabled(true);
		        }
		    }
		});
		contentPane.add(cmbStatus);
		
		
		JLabel lblStatus = new JLabel("Status:");
		lblStatus.setBounds(10, 43, 69, 14);
		contentPane.add(lblStatus);
		
		JLabel lblTicketCall = new JLabel("Dados para o chamado");
		lblTicketCall.setHorizontalAlignment(SwingConstants.CENTER);
		lblTicketCall.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblTicketCall.setBounds(99, 72, 225, 31);
		contentPane.add(lblTicketCall);
		
		JLabel lblProvidencias = new JLabel("Providências adotadas:");
		lblProvidencias.setBounds(10, 106, 269, 14);
		contentPane.add(lblProvidencias);
		
		txtProvidencias = new JTextArea();
		txtProvidencias.setLineWrap(true);
		txtProvidencias.setBounds(20, 123, 259, 58);
		contentPane.add(txtProvidencias);
		
		lblMotivoTC = new JLabel("Motivo TC:");
		lblMotivoTC.setBounds(10, 192, 75, 14);
		contentPane.add(lblMotivoTC);
		
		txtMotivoTC = new JTextField();
		txtMotivoTC.setBounds(71, 189, 208, 20);
		contentPane.add(txtMotivoTC);
		txtMotivoTC.setColumns(10);
		
		JLabel lblContato = new JLabel("Contato:");
		lblContato.setBounds(10, 224, 62, 14);
		contentPane.add(lblContato);
		
		txtContato = new JTextField();
		txtContato.setBounds(71, 221, 208, 20);
		contentPane.add(txtContato);
		txtContato.setColumns(10);
		
		JLabel lblTelefone = new JLabel("Telefone:");
		lblTelefone.setBounds(10, 249, 62, 14);
		contentPane.add(lblTelefone);
		
		txtTelefone = new JTextField();
		txtTelefone.setBounds(71, 246, 208, 20);
		contentPane.add(txtTelefone);
		txtTelefone.setColumns(10);
		
		JLabel lblTipoLoginW3 = new JLabel("Autenticação W3");
		lblTipoLoginW3.setHorizontalAlignment(SwingConstants.CENTER);
		lblTipoLoginW3.setBounds(343, 11, 121, 14);
		contentPane.add(lblTipoLoginW3);
		
		JButton btnChamados = new JButton("Chamados");
		btnChamados.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new TicketList().setVisible(true);
			}
		});
		btnChamados.setBounds(322, 72, 168, 58);
		contentPane.add(btnChamados);
		
		JButton btnExecutar = new JButton("Mudar status");
		btnExecutar.setForeground(SystemColor.textHighlight);
		btnExecutar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(txtCorporateMail.getText().isBlank()) {
					JOptionPane.showMessageDialog(null, "Campo em branco!", "Há campo sem preenchimento", 0, null);
					return;
				} else  if (!authControl){
					int option = JOptionPane.showConfirmDialog(null, "Executar a macro?\n\nSerá aberta uma janela do Edge.\nAutentique para executar a macro.","Atenção", JOptionPane.YES_NO_OPTION);
					if(option == 0) {
						if(driver == null) {
							try {
								driver = browser.CreateSession();
							} catch (Exception error) {
								JOptionPane.showMessageDialog(null, "Necessário atualizar o EdgeDriver na pasta CCAutomation.","Versão do WEBDriver não permitida!", JOptionPane.OK_OPTION);
								return;
							}
							
						} else {
							System.out.println(driver.getWindowHandles());
						}
					} else {
						return;
					}
				}
				try {
					PrintWriter writer;
					try {
						writer = new PrintWriter("./data/last_user.txt", "UTF-8");
						writer.print(txtCorporateMail.getText());
						writer.close();
					} catch (FileNotFoundException | UnsupportedEncodingException e1) {
						e1.printStackTrace();
					}
					if (!authControl) {
						if (cmbLoginType.getSelectedItem().equals("QR Code")) {
							auth.Login(1, driver, txtCorporateMail.getText());
						} else if (cmbLoginType.getSelectedItem().equals("Convencional")) {
							auth.Login(2, driver, txtCorporateMail.getText());
						}

						authControl = true;
						txtCorporateMail.setEnabled(false);
						cmbLoginType.setEnabled(false);
					}
					if (cmbStatus.getSelectedItem().equals("TC")) {
						System.out.println("Started TC");
						macro.changeStatusTC(getMotivoTC(), getProvidencias(), getContato(), getTelefone(), driver);
						JOptionPane.showMessageDialog(null, "Concluido");
					} else if (cmbStatus.getSelectedItem().equals("AG")) {
						while (dataAG.equals("") || horaAG.equals("") || horaAGfim.equals("")) {
							dataAG = JOptionPane.showInputDialog(
									"Digite a data do agendamento, no formato dd/mm/aaaa. \n Acrescente os separadores.");
							horaAG = JOptionPane.showInputDialog(
									"Digite a hora inicial do agendamento, no formato HH:mm. \n Acrescente os separadores.");
							horaAGfim = JOptionPane.showInputDialog(
									"Digite a hora final do agendamento, no formato HH:mm. \n Acrescente os separadores.");
						}
						macro.changeStatusAG(getProvidencias(), dataAG, horaAG, horaAGfim, getContato(), getTelefone(), getTecnico(), driver);
					} else if (cmbStatus.getSelectedItem().equals("N2")) {
						System.out.println("Started N2");
						macro.changeStatusN2(getProvidencias(), getTecnico(), driver);
						JOptionPane.showMessageDialog(null, "Concluido");
					} else if (cmbStatus.getSelectedItem().equals("PS")) {
						System.out.println("Started PS");
						macro.changeStatusPS(getProvidencias(), driver);
						JOptionPane.showMessageDialog(null, "Concluido");
					} else if (cmbStatus.getSelectedItem().equals("AD")) {
						while (dataAG.equals("") || horaAG.equals("") || horaAGfim.equals("")) {
							dataAG = JOptionPane.showInputDialog(
									"Digite a data do agendamento, no formato dd/mm/aaaa. \n Acrescente os separadores.");
							horaAG = JOptionPane.showInputDialog(
									"Digite a hora inicial da janela, no formato HH:mm. \n Acrescente os separadores.");
							horaAGfim = JOptionPane.showInputDialog(
									"Digite a hora final da janela, no formato HH:mm. \n Acrescente os separadores. Lembre-se que usualmente são 4 h.");
						}
						macro.changeStatusAD(getProvidencias(), dataAG, horaAG, horaAGfim, getContato(), getTelefone(), driver);
					} else if (cmbStatus.getSelectedItem().equals("P1")) {
						System.out.println("Started P1");
						macro.changeStatusP1(getProvidencias(), driver);
						JOptionPane.showMessageDialog(null, "Concluido");
					} else if (cmbStatus.getSelectedItem().equals("PR")) {
						System.out.println("Started PR");
						while (dataAG.equals("") || horaAG.equals("")) {
							dataAG = JOptionPane.showInputDialog(
									"Digite a data de programação, no formato dd/mm/aaaa. \n Acrescente os separadores.");
							horaAG = JOptionPane.showInputDialog(
									"Digite a hora inicial da programação, no formato HH:mm. \n Acrescente os separadores.");
						}
						macro.changeStatusPR(getProvidencias(), dataAG, horaAG, getContato(), getTelefone(), getTecnico(), driver);
						JOptionPane.showMessageDialog(null, "Concluido");
					}
				} catch (Exception e1) {
					if (driver != null) {
						driver.quit();
						driver = null;
					}
					JOptionPane.showMessageDialog(null, "Erro: " + e1);
				}
			}
		});
		btnExecutar.setBounds(322, 141, 168, 53);
		contentPane.add(btnExecutar);
		
		cmbLoginType = new JComboBox();
		cmbLoginType.setModel(new DefaultComboBoxModel(new String[] {"QR Code", "Convencional"}));
		cmbLoginType.setBounds(323, 39, 167, 22);
		contentPane.add(cmbLoginType);
		
		JButton btnDescricaoContato = new JButton("Mudar Defeito");
		btnDescricaoContato.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int cont = JOptionPane.showConfirmDialog(null, "Essa função apaga a descrição do chamado e substitui pelos dados que você preenche! \n Se você for RRM ou clicou por engano, não prossiga! \n NÃO SERÁ POSSÍVEL REVERTER AOS DADOS ANTERIORES","CUIDADO!", JOptionPane.YES_NO_OPTION);
				if (cont == 0) {
					if(txtCorporateMail.getText().isBlank()) {
						JOptionPane.showMessageDialog(null, "Campo em branco!", "Há campo sem preenchimento", 0, null);
					} else  if (!authControl){
						int option = JOptionPane.showConfirmDialog(null, "Executar a macro?\n\nSerá aberta uma janela do Edge.\nAutentique para executar a macro.","Atenção", JOptionPane.YES_NO_OPTION);
						if(option == 0) {
							if(driver == null) {
								try {
									driver = browser.CreateSession();
								} catch (Exception error) {
									JOptionPane.showMessageDialog(null, "Necessário atualizar o EdgeDriver na pasta CCAutomation.","Versão do WEBDriver não permitida!", JOptionPane.OK_OPTION);
									return;
								}
							} else {
								System.out.println(driver.getWindowHandles());
							}
							try {
								PrintWriter writer;
								try {
									writer = new PrintWriter("./data/last_user.txt", "UTF-8");
									writer.print(txtCorporateMail.getText());
									writer.close();
								} catch (FileNotFoundException | UnsupportedEncodingException e1) {
									e1.printStackTrace();
								}
								if (!authControl) {
									if (cmbLoginType.getSelectedItem().equals("QR Code")) {
										auth.Login(1, driver, txtCorporateMail.getText());
									} else if (cmbLoginType.getSelectedItem().equals("Convencional")) {
										auth.Login(2, driver, txtCorporateMail.getText());
									}
									
									authControl = true;
									txtCorporateMail.setEnabled(false);
									cmbLoginType.setEnabled(false);
								}
								
								String contato = "";
								String defeito = "";
								
								while (contato.equals("") || defeito.equals("")) {
									contato = JOptionPane.showInputDialog("Digite nova informação para o campo CONTATO do chamado.");
									defeito = JOptionPane.showInputDialog("Digite nova informação para o campo DEFEITO do chamado.");									
								}
								
								macro.changeProblemContact(contato, defeito, driver);
							} catch (Exception e1) {
								if (driver != null) {
									driver.quit();
									driver = null;
								}
								JOptionPane.showMessageDialog(null, "Erro: " + e1);
							}
						}
					}					
				}
				
			}
		});
		btnDescricaoContato.setForeground(Color.RED);
		btnDescricaoContato.setBounds(322, 268, 167, 31);
		contentPane.add(btnDescricaoContato);
		
		JLabel lblFunction = new JLabel("Funcionalidade extra");
		lblFunction.setBounds(322, 249, 168, 14);
		contentPane.add(lblFunction);
		
		JLabel lblTecnico = new JLabel("Técnico:");
		lblTecnico.setBounds(10, 276, 62, 14);
		contentPane.add(lblTecnico);
		
		txtTecnico = new JTextField();
		txtTecnico.setColumns(10);
		txtTecnico.setBounds(71, 273, 208, 20);
		contentPane.add(txtTecnico);
		
		try {
			File file = new File("./data/last_user.txt");
		        BufferedReader br = new BufferedReader(new FileReader(file));
		 
		        String st;

		        try {
					if ((st = br.readLine()) != null)
						txtCorporateMail.setText(st);
					br.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		        	
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
