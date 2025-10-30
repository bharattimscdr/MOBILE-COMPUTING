package com.tims.co2_1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

// This is our special class that knows how to draw shapes!
// We extend View because every visual item on the screen is a View.
public class ShapeView extends View {

    // Paint objects are like our colored pencils and brushes.
    private Paint paintBlue;
    private Paint paintRed;
    private Paint paintGreen;

    // We need to set up the drawing tools when the view is created.
    public ShapeView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        // 1. Setting up the RED 'brush' for the circle.
        paintRed = new Paint();
        paintRed.setColor(Color.RED);
        paintRed.setStyle(Paint.Style.FILL); // Fill the circle with color.
        paintRed.setAntiAlias(true); // Makes the edges smooth.

        // 2. Setting up the GREEN 'brush' for the rectangle.
        paintGreen = new Paint();
        paintGreen.setColor(Color.GREEN);
        paintGreen.setStyle(Paint.Style.STROKE); // Only draw the outline/border.
        paintGreen.setStrokeWidth(10); // Make the border thickness 10 pixels.
        paintGreen.setAntiAlias(true);

        // 3. Setting up the BLUE 'pen' for the line.
        paintBlue = new Paint();
        paintBlue.setColor(Color.BLUE);
        paintBlue.setStrokeWidth(15); // Make the line thickness 15 pixels.
        paintBlue.setAntiAlias(true);
    }

    // This is the most important method! It's called whenever Android needs
    // to redraw our view (like when the screen loads or changes).
    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // The 'canvas' is our digital paper where we draw.

        // ----------------------------------------------------
        // SHAPE 1: Draw a Circle (using the RED Paint)
        // Syntax: drawCircle(center_x, center_y, radius, paint)
        // ----------------------------------------------------
        int centerX = getWidth() / 2; // Center of the screen (horizontally)
        int centerY = getHeight() / 4; // 1/4th down the screen (vertically)
        int radius = 150; // Size of the circle in pixels

        canvas.drawCircle(centerX, centerY, radius, paintRed);

        // ----------------------------------------------------
        // SHAPE 2: Draw a Rectangle (using the GREEN Paint)
        // Syntax: drawRect(left, top, right, bottom, paint)
        // ----------------------------------------------------
        int left = centerX - 250;
        int top = centerY + 300;
        int right = centerX + 250;
        int bottom = top + 150;

        canvas.drawRect(left, top, right, bottom, paintGreen);

        // ----------------------------------------------------
        // SHAPE 3: Draw a Line (using the BLUE Paint)
        // Syntax: drawLine(start_x, start_y, end_x, end_y, paint)
        // ----------------------------------------------------
        int startX = centerX - 300;
        int startY = bottom + 200;
        int endX = centerX + 300;
        int endY = startY; // Keeping Y the same makes it a horizontal line

        canvas.drawLine(startX, startY, endX, endY, paintBlue);

        // Bonus: Draw some text (like a title)
        Paint textPaint = new Paint();
        textPaint.setColor(Color.BLACK);
        textPaint.setTextSize(50);
        textPaint.setTextAlign(Paint.Align.CENTER);

        canvas.drawText("Drawing Shapes Example", centerX, 100, textPaint);
    }
}
