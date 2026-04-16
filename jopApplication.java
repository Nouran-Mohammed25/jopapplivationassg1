/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package JFXAssignment1;

/**
 *
 * @author nouran mohammed 220191336
 */


import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import java.io.*;
import java.time.LocalDate;
import java.util.Random;

public class jopApplication {

    @FXML private AnchorPane rootPane;
    @FXML private TextField textName, textAddress, textPhone;
    @FXML private DatePicker Birthdate;
    @FXML private ListView<String> Available, Selected;
    @FXML private TextArea CoverLetter;
    @FXML private Slider sliderFont;
    @FXML private ImageView img;
    @FXML private ColorPicker Background;
    @FXML private RadioButton Single, Married, Divorced;
    @FXML private ToggleGroup socialStatusGroup;

    @FXML
    public void initialize() throws FileNotFoundException {
        Available.getItems().addAll("Java", "JavaFX", "OOP");

        //  تعطيل التواريخ 
        Birthdate.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                setDisable(empty || date.isAfter(LocalDate.of(2010, 1, 1)));
            }
        });
        //  الحالة الاجتماعية 
    RadioButton selectedStatus = (RadioButton) socialStatusGroup.getSelectedToggle();
            String status = (selectedStatus != null) ? selectedStatus.getText() : "Not Specified";
        try (PrintWriter pw = new PrintWriter(new File(textName.getText() + ".txt"))) {
        pw.println("Name: " + textName.getText());
        pw.println("Social Status: " + status); 
        
    }
//     تغيير حجم الخط
        sliderFont.valueProperty().addListener((obs, oldVal, newVal) -> {
            CoverLetter.setStyle("-fx-font-size: " + newVal.intValue() + "px;");
        });
    }

    //  3skills
    @FXML private void addSkill() {
        String item = Available.getSelectionModel().getSelectedItem();
        if (item != null) { Selected.getItems().add(item); Available.getItems().remove(item); }
    }
    @FXML private void removeSkill() {
        String item = Selected.getSelectionModel().getSelectedItem();
        if (item != null) { Available.getItems().add(item); Selected.getItems().remove(item); }
    }

    //  2upload img 
    @FXML private void uploadImage() {
        FileChooser fc = new FileChooser();
        File file = fc.showOpenDialog(null);
        if (file != null) img.setImage(new Image(file.toURI().toString()));
    }

    //  7background
    @FXML private void changeBgColor() {
        String color = "#" + Integer.toHexString(Background.getValue().hashCode()).substring(0, 6);
        rootPane.setStyle("-fx-background-color: " + color + ";");
    }

    //   أوامر القوائم 
    @FXML private void setFontArial() { rootPane.setStyle(rootPane.getStyle() + "-fx-font-family: 'Arial';"); }
    @FXML private void setFontSerif() { rootPane.setStyle(rootPane.getStyle() + "-fx-font-family: 'Serif';"); }
    @FXML private void setSize16() { rootPane.setStyle(rootPane.getStyle() + "-fx-font-size: 16px;"); }
    @FXML private void setStyleBold() { rootPane.setStyle(rootPane.getStyle() + "-fx-font-weight: bold;"); }

    @FXML private void showAbout() {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("About System");
        a.setHeaderText("IUG IT College");
        a.setContentText("Job Application App\nDeveloper: nouran\nAssignment 1 - Programming 3");
        a.showAndWait();
    }
    
    
//9 validation and save
    @FXML private void saveAll() throws FileNotFoundException {
        
        if (textName.getText().isEmpty() || textPhone.getText().isEmpty() || Selected.getItems().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "يرجى تعبئة كافة الحقول!").show();
            return;

        }
        
       
 
        String fileName = textName.getText() + "_" + new Random().nextInt(100) + ".txt";
        try (PrintWriter pw = new PrintWriter(new File(fileName))) {
            pw.println("Name: " + textName.getText());
            pw.println("Skills: " + Selected.getItems());
            new Alert(Alert.AlertType.INFORMATION, "تم حفظ الملف بنجاح باسم: " + fileName).show();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML private void exitApp() { System.exit(0); }
}