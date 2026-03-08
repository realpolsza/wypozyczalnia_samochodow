module org.example.wypozyczalnia_samochodow {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires javafx.graphics;
    requires javafx.base;
    requires java.sql;
    requires mysql.connector.j;
    requires jdk.compiler;
    requires java.desktop;


    opens org.example.wypozyczalnia_samochodow to javafx.fxml;
    exports org.example.wypozyczalnia_samochodow;
    exports model;
    opens model to javafx.fxml;
}