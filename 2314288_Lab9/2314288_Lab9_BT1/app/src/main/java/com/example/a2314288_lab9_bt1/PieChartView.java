package com.example.a2314288_lab9_bt1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class PieChartView extends View {
    private List<Float> data = new ArrayList<>();
    private List<Integer> colors = new ArrayList<>();
    private Paint paint;
    private Paint textPaint;
    private RectF rectF;

    public PieChartView(Context context) {
        super(context);
        init();
    }

    public PieChartView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.BLACK);
        textPaint.setTextSize(30);
        rectF = new RectF();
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

        float total = 0;
        for (float val : data) total += val;

        int width = getWidth();
        int height = getHeight();
        
        // Use part of height for chart, part for legend
        int chartAreaHeight = (int) (height * 0.7);
        int size = Math.min(width, chartAreaHeight) - 100;
        
        rectF.set((width - size) / 2f, 50, (width + size) / 2f, 50 + size);

        float startAngle = 0;
        for (int i = 0; i < data.size(); i++) {
            float sweepAngle = (data.get(i) / total) * 360f;
            paint.setColor(colors.get(i % colors.size()));
            paint.setStyle(Paint.Style.FILL);
            canvas.drawArc(rectF, startAngle, sweepAngle, true, paint);
            
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(Color.WHITE);
            canvas.drawArc(rectF, startAngle, sweepAngle, true, paint);
            
            startAngle += sweepAngle;
        }

        // Draw Legend
        float legendY = 50 + size + 60;
        float itemWidth = width / (float) data.size();
        for (int i = 0; i < data.size(); i++) {
            float x = i * itemWidth + 20;
            paint.setColor(colors.get(i % colors.size()));
            paint.setStyle(Paint.Style.FILL);
            canvas.drawRect(x, legendY, x + 30, legendY + 30, paint);
            canvas.drawText(String.valueOf(data.get(i)), x + 40, legendY + 25, textPaint);
        }
        
        textPaint.setColor(Color.RED);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextAlign(Paint.Align.LEFT);
        textPaint.setColor(Color.BLACK);
    }
}
