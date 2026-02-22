package com.template;

import javafx.fxml.FXML;
import javafx.scene.chart.XYChart;
import javafx.scene.chart.LineChart;

public class MainController {
    @FXML
    private LineChart<String, Number> wisatawanPalu;

    public void initialize(){
        XYChart.Series<String, Number> Data = new XYChart.Series<>();
        Data.setName("Jumlah");
        Data.getData().add(new XYChart.Data<>("2020", 15000));
        Data.getData().add(new XYChart.Data<>("2021", 20000));
        Data.getData().add(new XYChart.Data<>("2022", 8000));
        Data.getData().add(new XYChart.Data<>("2023", 12000));
        Data.getData().add(new XYChart.Data<>("2024", 25000));

        wisatawanPalu.getData().add(Data);
    }
}
