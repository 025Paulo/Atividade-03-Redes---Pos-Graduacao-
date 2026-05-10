// @author Paulo Batista

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

public class FormCliente extends JFrame {

    private JLabel labelNome;
    private JTextField txtNome;
    private JLabel labelIdade;
    private JTextField txtIdade;
    private JLabel labelRetorno;
    private JTextArea txtAreaRetorno;
    private JScrollPane scrollPane;
    private JButton btnEnviar;

    public FormCliente() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Cliente");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setSize(400, 350);
        setLocationRelativeTo(null);

        JPanel painelCampos = new JPanel();
        painelCampos.setLayout(new GridLayout(5, 1, 5, 5));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        labelNome = new JLabel("Nome");
        txtNome = new JTextField();

        labelIdade = new JLabel("Idade");
        txtIdade = new JTextField();

        labelRetorno = new JLabel("Retorno do Servidor");
        txtAreaRetorno = new JTextArea(4, 30);
        txtAreaRetorno.setEditable(false);
        scrollPane = new JScrollPane(txtAreaRetorno);

        painelCampos.add(labelNome);
        painelCampos.add(txtNome);
        painelCampos.add(labelIdade);
        painelCampos.add(txtIdade);
        painelCampos.add(labelRetorno);

        JPanel painelBotao = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnEnviar = new JButton("Enviar");
        painelBotao.add(btnEnviar);

        add(painelCampos, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(painelBotao, BorderLayout.SOUTH);

        btnEnviar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                enviarDados();
            }
        });
    }

    private void enviarDados() {
        String nome = txtNome.getText().trim();
        String idadeStr = txtIdade.getText().trim();

        if (nome.isEmpty() || idadeStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
            return;
        }

        try {
            int idade = Integer.parseInt(idadeStr);
            Pessoa pessoa = new Pessoa(nome, idade);

            Socket socket = new Socket("127.0.0.1", 50000);

            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            oos.writeObject(pessoa);
            oos.flush();

            String resposta = in.readLine();
            txtAreaRetorno.setText("Recebeu do servidor:\n" + resposta);

            oos.close();
            in.close();
            socket.close();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Idade deve ser um número inteiro.");
        } catch (IOException ex) {
            txtAreaRetorno.setText("Erro ao conectar ao servidor:\n" + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FormCliente().setVisible(true);
        });
    }
}