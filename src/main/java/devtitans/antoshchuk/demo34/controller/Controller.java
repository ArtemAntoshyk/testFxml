package devtitans.antoshchuk.demo34.controller;

import devtitans.antoshchuk.demo34.HelloApplication;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.HashMap;

public class Controller {

    private static HashMap<String, Controller> controllers = new HashMap<String, Controller>();

    Stage stage = new Stage();

    private Scene loadScene(String fileName) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(fileName));
        Scene scene = new Scene(fxmlLoader.load(),451, 617);
        Controller controller = fxmlLoader.getController();
        controllers.put(fileName, controller);
        System.out.println(controllers);
        return scene;
    }

    public void openWindow(String fileName, String title) throws IOException {
        Stage stage = new Stage();
        stage.setTitle(title);
        stage.setScene(loadScene(fileName));
        stage.show();
    }

    public void changeScene(String fileName, Stage stage) throws IOException {
        stage.setScene(loadScene(fileName));
    }

    public Controller getController(String fileName) {
        return controllers.get(fileName);
    }

    public void addLoadedSceneWithController(String fileName, Controller controller) {
        controllers.put(fileName, controller);
    }
}
