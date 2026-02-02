module gitexercise {
    requires javafx.controls;
    requires javafx.fxml;

    opens gitexercise to javafx.fxml;
    exports gitexercise;
}
