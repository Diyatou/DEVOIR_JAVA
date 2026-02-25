module diya.panierclient {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires jakarta.persistence;
    requires com.fasterxml.jackson.annotation;
    requires static lombok;
    requires org.hibernate.orm.core;
    opens diya.panierclient to javafx.fxml;
    exports diya.panierclient;


    opens diya.panierclient.Models to org.hibernate.orm.core;
    opens diya.panierclient.Controller to javafx.fxml;
    requires java.sql;
    opens diya.panierclient to org.hibernate.orm.core, java.persistence, javafx.fxml;
    opens diya.tp_jpa_javafx.views.Etudiant to javafx.fxml;
    exports diya.panierclient;

}