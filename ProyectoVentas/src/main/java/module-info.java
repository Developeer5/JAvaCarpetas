module com.datasoft.proyectoventas {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.mongodb.driver.sync.client;
    requires org.mongodb.driver.core;


    opens com.datasoft.proyectoventas to javafx.fxml;
    opens com.datasoft.proyectoventas.productos to javafx.fxml;
    exports com.datasoft.proyectoventas;
}