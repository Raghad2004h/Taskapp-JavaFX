
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;


/**
 *
 * @author Raghad Haniya 220221528
 */
public class MainApp extends Application{

    @Override
    public void start(Stage stage) throws Exception {
        
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/main.fxml"));
        
        Scene scene = new Scene(loader.load());
        
        stage.setTitle("Task System");
        stage.setScene(scene);
        stage.show();
    }
    
    public static void main(String[] arges){
        launch();
    }
    
}
