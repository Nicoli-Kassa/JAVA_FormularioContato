# 🧾 Formulário de Contato - Interface Gráfica Java (Swing + AWT)

Este projeto é uma aplicação Java simples que simula um **formulário de contato** com interface gráfica, utilizando os pacotes `Swing` e `AWT`.

## 🖥️ Tecnologias Utilizadas

- **Java SE**
- **Swing**: para criação de componentes gráficos (JFrame, JTextField, JButton, etc).
- **AWT**: para layouts e eventos de mouse (FlowLayout, MouseAdapter, etc).
- **Padrão de arquitetura MVC**: separando as responsabilidades em Model, View e Controller.

## 📋 Funcionalidades

- Campo de nome e comentário.
- Caixa de seleção para interesse em AWS.
- Botões de seleção (radio) para receber novidades.
- Validação de campos obrigatórios.
- Interação visual ao passar o mouse no botão.
- Mensagem de sucesso com `JOptionPane`.

## 📂 Estrutura do Projeto

''' 
src/
└── org/example/
├── Main.java
├── model/
│ └── Contato.java
├── view/
│ └── FormularioView.java
└── controller/
└── FormularioController.java
'''


Desenvolvido para fins de prática com Java GUI.
