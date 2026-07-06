package com.gestorclientes.controller;

import com.gestorclientes.model.Cliente;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class GestorClientesController {

    //1. Injeção dos componentes do FXML (@FXML liga pelo fx:id)
    @FXML
    private TextField txtNome;
    @FXML
    private TextField txtIdade;
    @FXML
    private TextField txtEmail;

    @FXML
    private TableView<Cliente> tabelaClientes;
    @FXML
    private TableColumn<Cliente, String> colNome;
    @FXML
    private TableColumn<Cliente, Integer> colIdade;
    @FXML
    private TableColumn<Cliente, String> colEmail;

    // 2. A lista observável que alimenta a tabela
    private ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();

    // Nome do ficheiro onde os clientes ficam gravados
    private static final String FICHEIRO = "clientes.txt";

    // 3. initialize() corre automaticamente ao abrir o ecrã
    @FXML
    public void initialize() {
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colIdade.setCellValueFactory(new PropertyValueFactory<>("idade"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        tabelaClientes.setItems(listaClientes);
        carregarClientes();
    }

    // 4. Evento do botão "Adicionar" (o onAction do FXML aponta para aqui)

    @FXML
    public void adicionarCliente() {
        String nome = txtNome.getText();
        String idadeTexto = txtIdade.getText();
        String email = txtEmail.getText();

        // Validação: campos vazios -> Alert ERROR
        if (nome.isEmpty() || idadeTexto.isEmpty() || email.isEmpty()) {
            mostrarAlerta("Por favor, preenche todos os campos.");
            return;
        }

        // Validação: idade tem de ser um número
        int idade;
        try {
            idade = Integer.parseInt(idadeTexto);
        } catch (NumberFormatException e) {
            mostrarAlerta("A idade tem de ser um número válido.");
            return;
        }

        // Criar o cliente e adicionar à tabela
        Cliente cliente = new Cliente(nome, idade, email);
        listaClientes.add(cliente);
        gravarNoFicheiro(cliente);

        // Limpar as caixas para a próxima inserção
        txtNome.setText("");
        txtIdade.setText("");
        txtEmail.setText("");
    }

    // 5. Método auxiliar para mostrar o alerta de erro
    private void mostrarAlerta(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Erro");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
    // Grava um cliente no ficheiro, em modo append ("nome;idade;email")
    private void gravarNoFicheiro(Cliente cliente) {
        try (FileWriter escritor = new FileWriter(FICHEIRO, true)) {
            escritor.write(cliente.getNome() + ";" + cliente.getIdade() + ";" + cliente.getEmail() + "\n");
        } catch (IOException e) {
            mostrarAlerta("Erro ao gravar no ficheiro: " + e.getMessage());
        }
    }

    // Lê o ficheiro no arranque e preenche a tabela
    private void carregarClientes() {
        File ficheiro = new File(FICHEIRO);
        if (!ficheiro.exists()) {
            return; // ainda não existe ficheiro, nada para carregar
        }
        try (Scanner leitor = new Scanner(ficheiro)) {
            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                String[] partes = linha.split(";");
                if (partes.length == 3) {
                    String nome = partes[0];
                    int idade = Integer.parseInt(partes[1]);
                    String email = partes[2];
                    listaClientes.add(new Cliente(nome, idade, email));
                }
            }
        } catch (IOException e) {
            mostrarAlerta("Erro ao ler o ficheiro: " + e.getMessage());
        }
    }
}