package controller;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URL;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.stream.Collectors;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuBar;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import modle.Task;
import until.FileUtil;


/**
 * FXML Controller class
 *
 * @author raghad haniya 220221528
 */
public class MyController implements Initializable {

    @FXML
    private ListView<Task> listView;

    @FXML
    private Label totalLabel;

    private List<Task> tasks;

    private int fontSize = 14;
    @FXML
    private TextField titleField;
    @FXML
    private ComboBox<String> statusBox;
    @FXML
    private TextField userField;
    @FXML
    private DatePicker datePicker;

    private PrintWriter writer;
    @FXML
    private MenuBar menubar;


    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            tasks = FileUtil.loadTasks("tasks.csv");  // هنا هيحط البيانات باوبجيكت من نوع تاسك
            listView.getItems().addAll(tasks);   //  بعدين هيعرضه في ليست فيو
            totalLabel.setText("Total Tasks: " + tasks.size());  // هنا هيعرض عدد ال تاسكس
            statusBox.getItems().addAll("open", "closed");  // هناهخلي يختار بس بين هدول الكلمتين
            writer = new PrintWriter(new FileWriter("tasks.csv", true));  // هاي بتفتح الملف وبتمكني اكتب بيانات جديدة بدون ما امسح القديم
        } catch (IOException ex) {
            showAlert("error", "Error", "File Error", "Cannot open file");
        }
    }

    public boolean validateTask() {

        if (titleField.getText().isBlank()) {
            showAlert("warning", "Validation", "Title Missing", "Enter task title");
            return false;
        }

        if (statusBox.getValue() == null) {
            showAlert("warning", "Validation", "Status Missing", "Select open or closed");
            return false;
        }

        if (userField.getText().isBlank()) {
            showAlert("warning", "Validation", "User Missing", "Enter user name");
            return false;
        }

        if (datePicker.getValue() == null) {
            showAlert("warning", "Validation", "Date Missing", "Select date");
            return false;
        }

        return true;
    }

    @FXML
    private void showAliTasks(ActionEvent event) {
        
        // اول شي هحول الليست ل ستريم
        List<Task> result = tasks.stream() 
                .filter(t -> t.getUser().equalsIgnoreCase("Ali")) // هيفلتر البيانات ويرتبهم تصاعدي وبعدين يحولهم ل لليست
                .sorted(Comparator.comparing(Task::getId))
                .collect(Collectors.toList());

        listView.getItems().setAll(result);  // هنا هيمحي كلشي بالليست فيو ويحط بس بيانات علي
    }

    @FXML
    private void earliestTasks(ActionEvent event) {
        /* هنا برضه هنحول الليست لستريم بعدين هنرتبهم بناء عل التاريخ
        وبعدين هعرض بس اول  وبعدين هحولهم لليست وبعدين 
        وهعرضهم بالليست فيو وامحي كلشي 
        */
        List<Task> result = tasks.stream()
                .sorted(Comparator.comparing(Task::getDate))
                .limit(4)
                .collect(Collectors.toList());

        listView.getItems().setAll(result);
    }

    @FXML
    private void filterTasks(ActionEvent event) {
        /* هنا فلتر البينات الي بتبدا بحرف أ وطولها سبعة
        وبرضه هرجع احولها لليست عشان اعرضهم بالليست فيو
        */
        
        List<Task> result = tasks.stream()
                .filter(t -> t.getTitle().toLowerCase().startsWith("a")
                        && t.getTitle().length() == 7)
                .collect(Collectors.toList());

        listView.getItems().setAll(result);
    }

    @FXML
    private void topUser(ActionEvent event) {
        
        String user = tasks.stream()
                .collect(Collectors.groupingBy(Task::getUser, Collectors.counting())) // هنا هحسب كم تاسك لكل مستخدم
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue()) // هنا هجيب اكبر عدد تاسكس
                .get()
                .getKey(); // وبعدين هجيب اسم المستخدم 

        showAlert("information", "Top User", "Result", user);
    }

    @FXML
    private void countStatus(ActionEvent event) {
        
        long open = tasks.stream()
                .filter(t -> t.getStatus().equalsIgnoreCase("open"))
                .count();  // هنا جبنا عدد التاسكس المفتوحة

        long closed = tasks.stream()
                .filter(t -> t.getStatus().equalsIgnoreCase("closed"))
                .count(); // وهنا عدد المغلقة 

        totalLabel.setText("Open: " + open + " | Closed: " + closed);  // وهنا هعرضهم وطبعا همحسي اي شي مكتوب بالليست فيو بالاول
    }

    @FXML
    private void countSami(ActionEvent event) {
        
        long count = tasks.stream() // هحسب عدد التاسك ل سامي
                .filter(t -> t.getUser().equalsIgnoreCase("Sami"))
                .count();

        totalLabel.setText("Sami Tasks: " + count); // وهعرضهم
    }
    
    @FXML
    private void exitApp(ActionEvent event) {
        
        ((Stage) menubar.getScene().getWindow()).close(); // خسكر النافذة 
        writer.close(); // هنا بسكر الملف 
    }
    
    @FXML
    private void showAbout(ActionEvent event) {
        
        showAlert("information", "About", "Task System",
                "JavaFX Project\nRaghad Haniya");
    }
    
    @FXML
    private void increaseFont(ActionEvent event) {
        
        fontSize += 2;
        listView.setStyle("-fx-font-size:" + fontSize + "px");
    }

    @FXML
    private void decreaseFont(ActionEvent event) {
        
        fontSize -= 2;
        listView.setStyle("-fx-font-size:" + fontSize + "px");
    }



    @FXML
    public void saveTask() {
   // اول شي بتأكد من البيانات
        if (validateTask()) {

            int newId = tasks.size() + 1; // بعدين هضيف  اي دي جديد برقم اخر عنصر وبضيف عليه واحد
// هنا هنشئ تاسك جديدة واحط فيها البيانات الجديدة
            Task t = new Task(
                    newId,
                    titleField.getText(),
                    statusBox.getValue(),
                    userField.getText(),
                    datePicker.getValue()
            );

            // هنا اول شي بضيفها بالميموري وبعدين بعرضها بالليست فيو تبعتي
            tasks.add(t);
            listView.getItems().add(t);

            // الان بكتب العناصر من الليست تبعتي وبحوله ل سترينج وبضيفه بالملف تبعي بسطر جديد
            writer.write(newId + "," +
                    t.getTitle() + "," +
                    t.getStatus() + "," +
                    t.getUser() + "," +
                    t.getDate() + "\n");

            writer.flush(); // اكتب البيانات هلأ

            showAlert("information", "Success", "Saved", "Task added successfully");

            clearFields();
        }
    }

    public void clearFields() {
        titleField.clear();
        userField.clear();
        statusBox.setValue(null);
        datePicker.setValue(null);
    }

    public void showAlert(String type, String title, String header, String content) {

        Alert alert;

        if (type.equals("information")) {
            alert = new Alert(Alert.AlertType.INFORMATION);
        } else if (type.equals("warning")) {
            alert = new Alert(Alert.AlertType.WARNING);
        } else {
            alert = new Alert(Alert.AlertType.ERROR);
        }

        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    
    
}
