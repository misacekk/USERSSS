package com.example.demo1;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.List;

public class HelloController {
    @FXML
    private TextField nameField, nicknameField, phoneField;
    @FXML
    private ListView<User> listViewUsers;
    @FXML
    private Button addContactButton,deleteButton,updateButton;

  @FXML
    protected void initialize() {
      listViewUsers.getItems().add(new User("Jan Novák","Pepa",582519578));
      listViewUsers.getItems().add(new User("Ondra Musil","Twink",202895822));    }

    @FXML
    private void handlePridejUsera() {
        try {
            String name = nameField.getText();
            String nickname = nicknameField.getText();
            String phoneText = phoneField.getText();

            if (name == null || name.isBlank()) return;
            if (nickname == null || nickname.isBlank()) return;
            if (phoneText == null || phoneText.isBlank()) return;

            int phone = Integer.parseInt(phoneText);

            listViewUsers.getItems().add(new User(name, nickname, phone));

        } catch (NumberFormatException e) {
            System.out.println("Telefon musí být číslo.");
        } catch (Exception e) {
            System.out.println("Chyba při přidávání uživatele: " + e.getMessage());
        }
    }
    @FXML
    private void handleUpravUsera() {
        try {
            User vybrany = listViewUsers.getSelectionModel().getSelectedItem();
            if (vybrany == null) return;

            String name = nameField.getText();
            String nickname = nicknameField.getText();
            String phoneText = phoneField.getText();

            if (name == null || name.isBlank()) return;
            if (nickname == null || nickname.isBlank()) return;
            if (phoneText == null || phoneText.isBlank()) return;

            int phone = Integer.parseInt(phoneText);



            vybrany.setName(name);
            vybrany.setNickname(nickname);
            vybrany.setPhone(phone);

            listViewUsers.refresh();

        } catch (Exception e) {
            System.out.println("Chyba při úpravě usera: " + e.getMessage());
        }
    }
    @FXML
    private void handleOdeberUsera() {
        try {
            User vybrany = listViewUsers.getSelectionModel().getSelectedItem();
            if (vybrany != null) listViewUsers.getItems().remove(vybrany);
        } catch (Exception e) {
            System.out.println("Chyba při odebírání usera: " + e.getMessage());
        }
    }

}


