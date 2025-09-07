module devtitans.antoshchuk.demo34 {
    requires javafx.controls;
    requires javafx.fxml;


    opens devtitans.antoshchuk.demo34 to javafx.fxml;
    exports devtitans.antoshchuk.demo34;
    exports devtitans.antoshchuk.demo34.controller;
    opens devtitans.antoshchuk.demo34.controller to javafx.fxml;
}