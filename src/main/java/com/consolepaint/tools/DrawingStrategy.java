package com.consolepaint.tools;

import com.consolepaint.model.Canvas;

public interface DrawingStrategy {

    void draw(Canvas canvas,
              int x1, int y1,
              int x2, int y2,
              char symbol);
}