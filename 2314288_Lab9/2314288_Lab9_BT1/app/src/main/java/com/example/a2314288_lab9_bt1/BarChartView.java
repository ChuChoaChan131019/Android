package com.example.a2314288_lab9_bt1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class BarChartView extends View {
    private List<Float> data = new ArrayList<>();
    private List<Integer> colors = new ArrayList<>();
    private Paint paint;
    private Paint textPaint;

    public BarChartView(Context context) {
        super(context);
        init();
    }

    public BarChartView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.BLACK);
        textPaint.setTextSize(30);
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    public void setData(List<Float> data, List<Integer> colors) {
        this.data = data;
        this.colors = colors;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (data == null || data.isEmpty()) return;

        float width = getWidth();
        float height = getHeight();
        float paddingBottom = 60; // Space for labels
        float chartHeight = height - paddingBottom;
        float barWidth = width / data.size();
        
        float maxVal = 0;
        for (float val : data) if (val > maxVal) maxVal = val;

        for (int i = 0; i < data.size(); i++) {
            float val = data.get(i);
            float barHeight = (val / maxVal) * (chartHeight - 40);
            
            float left = i * barWidth + 5;
            float top = chartHeight - barHeight;
            float right = (i + 1) * barWidth - 5;
            float bottom = chartHeight;

            // Draw Bar
            if (colors != null && i < colors.size()) {
                paint.setColor(colors.get(i));
            } else {
                paint.setColor(Color.BLUE);
            }
            paint.setStyle(Paint.Style.FILL);
            canvas.drawRect(left, top, right, bottom, paint);
            
            // Draw Border
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(Color.BLACK);
            paint.setStrokeWidth(2);
            canvas.drawRect(left, top, right, bottom, paint);
            
            // Draw Legend/Value Label at bottom
            canvas.drawText(String.valueOf((int)val), (left + right) / 2, height - 10, textPaint);
        }
    }
}
