package com.mycompany.jasarentalsepeda;

import com.mycompany.jasarentalsepeda.controller.RentalController;
import com.mycompany.jasarentalsepeda.view.RentalView;
import javafx.application.Application;
import javafx.stage.Stage;

public class JasaRentalSepeda extends Application {
    @Override
    public void start(Stage stage) {
        RentalView view = new RentalView();
        RentalController controller = new RentalController(view);
        controller.start(stage);
    }

    public static void main(String[] args) { launch(args); }
}
