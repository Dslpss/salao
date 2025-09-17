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

public class ProfissionaisController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtEspecialidade;

    @FXML
    private TextField txtTelefone;

    @FXML
    private TextField txtCpf;

    @FXML
    private Button btnSalvar;

    @FXML
    private Button btnLimpar;

    @FXML
    private Button btnAtualizar;

    @FXML
    private TableView<Profissional> tableProfissionais;

    @FXML
    private TableColumn<Profissional, String> colNome;

    @FXML
    private TableColumn<Profissional, String> colEspecialidade;

    @FXML
    private TableColumn<Profissional, String> colTelefone;

    @FXML
    private TableColumn<Profissional, String> colCpf;

    @FXML
    private void initialize() {
        // Configurar as colunas da tabela
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colEspecialidade.setCellValueFactory(new PropertyValueFactory<>("especialidade"));
        colTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        colCpf.setCellValueFactory(new PropertyValueFactory<>("cpf"));

        // Carregar dados iniciais
        atualizarLista();
    }

    @FXML
    private void salvarProfissional() {
        String nome = txtNome.getText();
        String especialidade = txtEspecialidade.getText();
        String telefone = txtTelefone.getText();
        String cpf = txtCpf.getText();

        if (nome.isEmpty() || especialidade.isEmpty() || telefone.isEmpty() || cpf.isEmpty()) {
            // Mostrar alerta de erro
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
            alert.setTitle("Erro");
            alert.setHeaderText("Campos obrigatórios");
            alert.setContentText("Por favor, preencha todos os campos.");
            alert.showAndWait();
            return;
        }

        Profissional profissional = new Profissional(nome, especialidade, telefone, cpf);
        ProfissionalDAO.inserirProfissional(profissional);

        // Limpar campos e atualizar lista
        limparCampos();
        atualizarLista();
    }

    @FXML
    private void limparCampos() {
        txtNome.clear();
        txtEspecialidade.clear();
        txtTelefone.clear();
        txtCpf.clear();
    }

    @FXML
    private void atualizarLista() {
        try {
            List<Profissional> profissionais = ProfissionalDAO.listarProfissionais();
            ObservableList<Profissional> observableList = FXCollections.observableArrayList(profissionais);
            tableProfissionais.setItems(observableList);
        } catch (Exception e) {
            // Mostrar alerta de erro
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
            alert.setTitle("Erro");
            alert.setHeaderText("Erro ao carregar lista");
            alert.setContentText("Erro ao carregar lista de profissionais: " + e.getMessage());
            alert.showAndWait();
            e.printStackTrace();
        }
    }
}