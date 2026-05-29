package com.example.a2314288_lab9_bt1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class PowerChartView extends View {
    private List<Float> data = new ArrayList<>();
    private Paint paint;
    private Paint textPaint;
    private Paint largeTextPaint;
    private Paint labelPaint;

    public PowerChartView(Context context) {
        super(context);
        init();
    }

    public PowerChartView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        
        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.parseColor("#3498db"));
        textPaint.setTextSize(35);
        
        largeTextPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        largeTextPaint.setColor(Color.parseColor("#3498db"));
        largeTextPaint.setTextSize(120);
        largeTextPaint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));

        labelPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        labelPaint.setColor(Color.GRAY);
        labelPaint.setTextSize(35);
        labelPaint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
    }

    public void setData(List<Float> data) {
        this.data = data;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(Color.parseColor("#1A1A1A")); // Dark background

        float width = getWidth();
        float startY = 80;

        canvas.drawText("POWER NOW:", 40, startY, labelPaint);

        String powerVal = "250W";

        canvas.drawText(powerVal, 40, startY + 120, largeTextPaint);

        float totalKwh = 0;
        if (data != null) {
            for (float val : data) {
                totalKwh += val;
            }
        }
        canvas.drawText("USE TODAY: "+ totalKwh +" kWh", 40, startY + 180, textPaint);

        if (data == null || data.isEmpty()) return;

        float padding = 60;
        float chartTop = startY + 250;
        float chartBottom = getHeight() - padding;
        float chartWidth = width - 2 * padding;
        float chartHeight = chartBottom - chartTop;

        // Draw kWh label
        canvas.drawText("kWh", padding, chartTop - 20, textPaint);

        // Draw axes
        paint.setColor(Color.parseColor("#333333"));
        paint.setStrokeWidth(2);
        canvas.drawLine(padding, chartTop, padding, chartBottom, paint); // Y
        canvas.drawLine(padding, chartBottom, width - padding, chartBottom, paint); // X

        float barWidth = chartWidth / data.size() - 10;
        float maxVal = 0;
        for (float val : data) if (val > maxVal) maxVal = val;
        if (maxVal == 0) maxVal = 1;

        for (int i = 0; i < data.size(); i++) {
            float val = data.get(i);
            float barH = (val / maxVal) * (chartHeight - 60);
            float left = padding + i * (barWidth + 10) + 5;
            float top = chartBottom - barH;
            float right = left + barWidth;
            float bottom = chartBottom;

            paint.setColor(Color.parseColor("#3498db"));
            paint.setStyle(Paint.Style.FILL);
            canvas.drawRect(left, top, right, bottom, paint);

            // Draw value inside/above bar
            textPaint.setColor(Color.WHITE);
            textPaint.setTextSize(25);
            textPaint.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(String.valueOf((int)val), (left + right) / 2, top - 10, textPaint);
        }
        
        // Reset textPaint for next draw
        textPaint.setTextAlign(Paint.Align.LEFT);
        textPaint.setColor(Color.parseColor("#3498db"));
    }
}
