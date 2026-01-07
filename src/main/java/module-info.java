module com.example.auctiop2phybrid {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.auctiop2phybrid to javafx.fxml;
    exports com.example.auctiop2phybrid;
}