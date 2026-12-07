package tech.truverion.id.rec;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;

public class FaceView extends View {
    private final Paint shade = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint outline = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF guide = new RectF();
    private final RectF detected = new RectF();
    private final float density;
    private Rect position;
    private Size frameSize;

    public FaceView(Context context, AttributeSet attrs) {
        super(context, attrs);
        density = getResources().getDisplayMetrics().density;
        shade.setColor(0x88091310);
        outline.setStyle(Paint.Style.STROKE);
        outline.setStrokeCap(Paint.Cap.ROUND);
    }

    public void setDetection(Rect position, Size frameSize) {
        this.position = position;
        this.frameSize = frameSize;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        float cardWidth = Math.min(width * 0.86f, height * 0.70f * 1.586f);
        float cardHeight = cardWidth / 1.586f;
        guide.set((width - cardWidth) / 2, (height - cardHeight) / 2,
                (width + cardWidth) / 2, (height + cardHeight) / 2);

        canvas.drawRect(0, 0, width, guide.top, shade);
        canvas.drawRect(0, guide.bottom, width, height, shade);
        canvas.drawRect(0, guide.top, guide.left, guide.bottom, shade);
        canvas.drawRect(guide.right, guide.top, width, guide.bottom, shade);

        outline.setColor(Color.WHITE);
        outline.setStrokeWidth(density);
        canvas.drawRect(guide, outline);
        outline.setStrokeWidth(3 * density);
        float corner = Math.min(22 * density, cardHeight / 3);
        drawCorner(canvas, guide.left, guide.top, corner, corner);
        drawCorner(canvas, guide.right, guide.top, -corner, corner);
        drawCorner(canvas, guide.left, guide.bottom, corner, -corner);
        drawCorner(canvas, guide.right, guide.bottom, -corner, -corner);

        if (position == null || frameSize == null) return;
        float scale = Math.max(width / frameSize.getWidth(), height / frameSize.getHeight());
        float insetX = (width - frameSize.getWidth() * scale) / 2;
        float insetY = (height - frameSize.getHeight() * scale) / 2;
        detected.set(insetX + position.left * scale, insetY + position.top * scale,
                insetX + position.right * scale, insetY + position.bottom * scale);
        outline.setColor(Color.rgb(101, 235, 190));
        outline.setStrokeWidth(2 * density);
        canvas.drawRoundRect(detected, 6 * density, 6 * density, outline);
    }

    private void drawCorner(Canvas canvas, float x, float y, float dx, float dy) {
        canvas.drawLine(x, y, x + dx, y, outline);
        canvas.drawLine(x, y, x, y + dy, outline);
    }
}
