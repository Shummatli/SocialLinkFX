package com.example.sociallinkfx;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.Set;
import java.util.stream.Collectors;

public class HelloController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button addUserButton;
    @FXML private ComboBox<String> user1ComboBox;
    @FXML private ComboBox<String> user2ComboBox;
    @FXML private Button addFriendButton;
    @FXML private ComboBox<String> senderComboBox;
    @FXML private ComboBox<String> receiverComboBox;
    @FXML private TextArea messageArea;
    @FXML private Button sendMessageButton;
    @FXML private ListView<String> usersListView;
    @FXML private Label statusLabel;

    private SocialNetwork socialNetwork;

    @FXML
    public void initialize() {
        socialNetwork = new SocialNetwork();
        socialNetwork.loadData(); // Proqram başlayanda məlumatları yüklə
        updateUsersUI();
        statusLabel.setText("Sistem hazırdır.");
    }

    @FXML
    protected void addUser() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        if (username.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Status: İstifadəçi adı və şifrə boş ola bilməz.");
            return;
        }
        try {
            socialNetwork.addUser(username, password);
            statusLabel.setText("Status: " + username + " adlı istifadəçi uğurla əlavə edildi.");
            usernameField.clear();
            passwordField.clear();
            updateUsersUI();
        } catch (UserExistsException e) {
            statusLabel.setText("Status: Xəta - " + e.getMessage());
        }
    }

    @FXML
    protected void addFriend() {
        String user1 = user1ComboBox.getValue();
        String user2 = user2ComboBox.getValue();
        if (user1 == null || user2 == null) {
            statusLabel.setText("Status: Dostluq üçün hər iki istifadəçini seçin.");
            return;
        }
        try {
            socialNetwork.addFriend(user1, user2);
            statusLabel.setText("Status: " + user1 + " və " + user2 + " dost oldular.");
        } catch (UserNotFoundException | FriendshipException e) {
            statusLabel.setText("Status: Xəta - " + e.getMessage());
        }
    }

    @FXML
    protected void sendMessage() {
        String sender = senderComboBox.getValue();
        String receiver = receiverComboBox.getValue();
        String message = messageArea.getText();
        if (sender == null || receiver == null || message.isEmpty()) {
            statusLabel.setText("Status: Göndərən, alan və mesaj boş ola bilməz.");
            return;
        }
        try {
            socialNetwork.sendMessage(sender, receiver, message);
            statusLabel.setText("Status: Mesaj '" + receiver + "' adlı istifadəçiyə göndərildi.");
            messageArea.clear();
        } catch (UserNotFoundException | FriendshipException e) {
            statusLabel.setText("Status: Xəta - " + e.getMessage());
        }
    }

    private void updateUsersUI() {
        Set<String> usernames = socialNetwork.getUsernames();

        // Update ComboBoxes
        user1ComboBox.getItems().setAll(usernames);
        user2ComboBox.getItems().setAll(usernames);
        senderComboBox.getItems().setAll(usernames);
        receiverComboBox.getItems().setAll(usernames);

        // Update ListView
        usersListView.getItems().setAll(usernames);
    }

    // Bu metod SocialNetwork sinifinə getUsernames() metodu əlavə edildikdən sonra düzgün işləyəcək.
    public void refreshUserLists(Set<String> usernames) {
        user1ComboBox.getItems().setAll(usernames);
        user2ComboBox.getItems().setAll(usernames);
        senderComboBox.getItems().setAll(usernames);
        receiverComboBox.getItems().setAll(usernames);
        usersListView.getItems().setAll(usernames);
    }
}
