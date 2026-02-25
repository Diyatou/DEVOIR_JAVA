package diya.panierclient.Utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import java.io.IOException;

public class Navigation {
    try {
        Parent view = FXMLLoader.load(
                Navigation.class.getResource( "/diya/panierclient/views/" + fxml)
        );
        stackPane.getChildren().setAll(view);
    } catch (IOException e){
        throw new RuntimeException(e);

    }
}
