package com.example.viikko10;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ListInfoActivity extends AppCompatActivity {
    private TextView cityText;
    private TextView yearText;
    private TextView carInfoText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_info);

        cityText = findViewById(R.id.CityText);
        yearText = findViewById(R.id.YearText);
        carInfoText = findViewById(R.id.CarInfoText);

        CarDataStorage storage = CarDataStorage.getInstance();
        cityText.setText("City: " + storage.getCity());
        yearText.setText("Year: " + storage.getYear());

        ArrayList<CarData> carDataList = storage.getInstance().getCarDataList();
        StringBuilder info = new StringBuilder();

        int Amount = 0;

        for (CarData car : carDataList) {
            info.append(car.getType()).append(": ").append(car.getAmount()).append("\n");
            Amount += car.getAmount();
        }

        info.append("\n").append(Amount);
        carInfoText.setText(info.toString());
    }
}