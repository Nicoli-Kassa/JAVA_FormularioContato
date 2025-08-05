package org.example.controller;

import org.example.model.Contato;
import org.example.view.FormularioView;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class FormularioController {
    private final FormularioView view;

    public FormularioController(FormularioView view) {
        this.view = view;
        configurarEventos();
    }

    private void configurarEventos() {
        view.getBotaoEnviar().addActionListener(enviarAction());
        view.getBotaoEnviar().addMouseListener(mouseHoverEffect());
    }

    private ActionListener enviarAction() {
        return e -> {
            String nome = view.getNome();
            String comentario = view.getComentario();

            if (nome.isEmpty() || comentario.isEmpty()) {
                mostrarErro("Por favor, preencha todos os campos obrigatórios.");
                return;
            }

            Contato contato = new Contato(
                    nome,
                    comentario,
                    view.isInteresseAWS(),
                    view.getReceberNovidades()
            );

            System.out.println(contato);
            mostrarSucesso("Formulário enviado com sucesso!");
        };
    }

    private MouseAdapter mouseHoverEffect() {
        return new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                view.getBotaoEnviar().setText("Clique para enviar");
            }

            public void mouseExited(MouseEvent e) {
                view.getBotaoEnviar().setText("Enviar");
            }
        };
    }

    private void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(view.getFrame(), mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    private void mostrarSucesso(String mensagem) {
        JOptionPane.showMessageDialog(view.getFrame(), mensagem, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }
}
