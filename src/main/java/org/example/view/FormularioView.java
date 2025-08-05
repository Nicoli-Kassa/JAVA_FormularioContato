package org.example.view;

import javax.swing.*;
import java.awt.*;

public class FormularioView {
    private JFrame frame;
    private JTextField campoNome = new JTextField(20);
    private JTextArea campoComentario = new JTextArea(5, 20);
    private JCheckBox checkInteresseAWS = new JCheckBox("Tem interesse em AWS?");
    private JRadioButton radioSim = new JRadioButton("Sim");
    private JRadioButton radioNao = new JRadioButton("Não");
    private JButton botaoEnviar = new JButton("Enviar");

    public FormularioView() {
        frame = new JFrame("Formulário de Contato");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 350);
        frame.setLocationRelativeTo(null);
        frame.add(criarPainelPrincipal());
    }

    public void exibir() {
        frame.setVisible(true);
    }

    private JPanel criarPainelPrincipal() {
        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        painel.add(criarLinha("Nome:", campoNome));
        painel.add(Box.createVerticalStrut(10));

        JScrollPane scroll = new JScrollPane(campoComentario);
        painel.add(criarLinha("Comentário:", scroll));
        painel.add(Box.createVerticalStrut(10));

        painel.add(checkInteresseAWS);
        painel.add(Box.createVerticalStrut(10));

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(radioSim);
        grupo.add(radioNao);
        JPanel radios = new JPanel(new FlowLayout(FlowLayout.LEFT));
        radios.setBorder(BorderFactory.createTitledBorder("Deseja receber novidades?"));
        radios.add(radioSim);
        radios.add(radioNao);
        painel.add(radios);

        painel.add(Box.createVerticalStrut(10));
        painel.add(botaoEnviar);

        return painel;
    }

    private JPanel criarLinha(String label, Component campo) {
        JPanel linha = new JPanel(new FlowLayout(FlowLayout.LEFT));
        linha.add(new JLabel(label));
        linha.add(campo);
        return linha;
    }

    // Getters
    public String getNome() { return campoNome.getText().trim(); }

    public String getComentario() { return campoComentario.getText().trim(); }

    public boolean isInteresseAWS() { return checkInteresseAWS.isSelected(); }

    public String getReceberNovidades() {
        if (radioSim.isSelected()) return "Sim";
        if (radioNao.isSelected()) return "Não";
        return "Não informado";
    }

    public JButton getBotaoEnviar() { return botaoEnviar; }

    public JFrame getFrame() { return frame; }
}
