package tech.truverion.id.rec;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

public class FaceView extends View {
    private final Paint shade = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint outline = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF guide = new RectF();
    private final Path mask = new Path();
    private final float density;
    private boolean recognized;

    public FaceView(Context context, AttributeSet attrs) {
        super(context, attrs);
        density = getResources().getDisplayMetrics().density;
        shade.setColor(0x88091310);
        outline.setStyle(Paint.Style.STROKE);
        outline.setStrokeCap(Paint.Cap.ROUND);
    }

    public void setRecognized(boolean recognized) {
        if (this.recognized == recognized) return;
        this.recognized = recognized;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        float cardWidth = Math.min(width * 0.94f, height * 0.40f * 1.586f);
        float cardHeight = cardWidth / 1.586f;
        guide.set((width - cardWidth) / 2, (height - cardHeight) / 2,
                (width + cardWidth) / 2, (height + cardHeight) / 2);

        float radius = 14 * density;
        mask.reset();
        mask.setFillType(Path.FillType.EVEN_ODD);
        mask.addRect(0, 0, width, height, Path.Direction.CW);
        mask.addRoundRect(guide, radius, radius, Path.Direction.CW);
        canvas.drawPath(mask, shade);

        outline.setColor(recognized ? Color.rgb(84, 255, 158) : Color.WHITE);
        outline.setStrokeWidth(2 * density);
        canvas.drawRoundRect(guide, radius, radius, outline);
    }
}
