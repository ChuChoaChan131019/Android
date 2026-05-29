package com.example.a2314288_lab9_bt1;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private BarChartView barChartView;
    private PowerChartView powerChartView;
    private PieChartView pieChartView;
    private EditText edtData;
    private Button btnDraw;
    private RadioGroup rgChartType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        barChartView = findViewById(R.id.barChartView);
        powerChartView = findViewById(R.id.powerChartView);
        pieChartView = findViewById(R.id.pieChartView);
        edtData = findViewById(R.id.edtData);
        btnDraw = findViewById(R.id.btnDraw);
        rgChartType = findViewById(R.id.rgChartType);

        rgChartType.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                barChartView.setVisibility(View.GONE);
                powerChartView.setVisibility(View.GONE);
                pieChartView.setVisibility(View.GONE);

                if (checkedId == R.id.rbBarChart1) {
                    barChartView.setVisibility(View.VISIBLE);
                } else if (checkedId == R.id.rbPowerChart) {
                    powerChartView.setVisibility(View.VISIBLE);
                } else if (checkedId == R.id.rbPieChart) {
                    pieChartView.setVisibility(View.VISIBLE);
                }
            }
        });

        btnDraw.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateCharts();
            }
        });

        // Initialize with default data
        updateCharts();
    }

    private void updateCharts() {
        String input = edtData.getText().toString().trim();
        List<Float> data = new ArrayList<>();

        if (input.isEmpty()) {
            data = Arrays.asList(450f, 1230f, 200f, 400f);
        } else {
            try {
                String[] parts = input.split(",");
                for (String part : parts) {
                    data.add(Float.parseFloat(part.trim()));
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Nhập sai định dạng!", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        List<Integer> colors = Arrays.asList(
                Color.GREEN, Color.BLUE, Color.RED, Color.YELLOW,
                Color.CYAN, Color.MAGENTA, Color.GRAY
        );

        int checkedId = rgChartType.getCheckedRadioButtonId();
        if (checkedId == R.id.rbBarChart1) {
            barChartView.setData(data, colors);
        } else if (checkedId == R.id.rbPowerChart) {
            powerChartView.setData(data);
        } else if (checkedId == R.id.rbPieChart) {
            pieChartView.setData(data, colors);
        }
    }
}
