package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.List;

public class ClientesController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtTelefone;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtCpf;

    @FXML
    private Button btnSalvar;

    @FXML
    private Button btnLimpar;

    @FXML
    private Button btnAtualizar;

    @FXML
    private TableView<Cliente> tableClientes;

    @FXML
    private TableColumn<Cliente, String> colNome;

    @FXML
    private TableColumn<Cliente, String> colTelefone;

    @FXML
    private TableColumn<Cliente, String> colEmail;

    @FXML
    private TableColumn<Cliente, String> colCpf;

    @FXML
    private void initialize() {
        // Configurar as colunas da tabela
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colCpf.setCellValueFactory(new PropertyValueFactory<>("cpf"));

        // Carregar dados iniciais
        atualizarLista();
    }

    @FXML
    private void salvarCliente() {
        String nome = txtNome.getText();
        String telefone = txtTelefone.getText();
        String email = txtEmail.getText();
        String cpf = txtCpf.getText();

        if (nome.isEmpty() || telefone.isEmpty() || email.isEmpty() || cpf.isEmpty()) {
            // Mostrar alerta de erro
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
            alert.setTitle("Erro");
            alert.setHeaderText("Campos obrigatórios");
            alert.setContentText("Por favor, preencha todos os campos.");
            alert.showAndWait();
            return;
        }

        Cliente cliente = new Cliente(nome, telefone, email, cpf);
        ClienteDAO.inserirCliente(cliente);

        // Limpar campos e atualizar lista
        limparCampos();
        atualizarLista();
    }

    @FXML
    private void limparCampos() {
        txtNome.clear();
        txtTelefone.clear();
        txtEmail.clear();
        txtCpf.clear();
    }

    @FXML
    private void atualizarLista() {
        try {
            List<Cliente> clientes = ClienteDAO.listarClientes();
            ObservableList<Cliente> observableList = FXCollections.observableArrayList(clientes);
            tableClientes.setItems(observableList);
        } catch (Exception e) {
            // Mostrar alerta de erro
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
            alert.setTitle("Erro");
            alert.setHeaderText("Erro ao carregar lista");
            alert.setContentText("Erro ao carregar lista de clientes: " + e.getMessage());
            alert.showAndWait();
            e.printStackTrace();
        }
    }
}