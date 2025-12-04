module org.hotea.proiectjava.trekit {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;
    requires java.sql;
    requires jbcrypt;
    requires org.postgresql.jdbc;
//    requires org.hotea.proiectjava.trekit;


    opens org.hotea.proiectjava.trekit to javafx.fxml;
    exports org.hotea.proiectjava.trekit;
    opens org.hotea.proiectjava.trekit.Controllers to javafx.fxml;
    exports org.hotea.proiectjava.trekit.Controllers;

}