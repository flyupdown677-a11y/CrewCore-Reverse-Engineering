package h;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import dev.crewcore.v3.LauncherActivity;

/* JADX INFO: loaded from: classes.dex */
public final class i extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f1096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f1097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Path f1098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f1099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1100f;

    public i(LauncherActivity launcherActivity) {
        float f2 = launcherActivity.getResources().getDisplayMetrics().density;
        this.f1095a = f2;
        Paint paint = new Paint(1);
        i.f fVar = g0.f1054a;
        paint.setColor(Color.parseColor("#FFFFFF"));
        this.f1096b = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(3.0f * f2);
        paint2.setColor(Color.parseColor("#0B0920"));
        paint2.setStrokeJoin(Paint.Join.ROUND);
        this.f1097c = paint2;
        this.f1098d = new Path();
        this.f1099e = new RectF();
        this.f1100f = (int) (10 * f2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        t.e.e(canvas, "canvas");
        Paint paint = this.f1096b;
        Path path = this.f1098d;
        canvas.drawPath(path, paint);
        canvas.drawPath(path, this.f1097c);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        t.e.e(rect, "bounds");
        float strokeWidth = this.f1097c.getStrokeWidth() / 2.0f;
        float f2 = rect.left + strokeWidth;
        float f3 = rect.top + strokeWidth;
        float f4 = rect.right - strokeWidth;
        int i2 = rect.bottom;
        int i3 = this.f1100f;
        float f5 = (i2 - i3) - strokeWidth;
        RectF rectF = this.f1099e;
        rectF.set(f2, f3, f4, f5);
        float f6 = this.f1095a;
        float f7 = 16.0f * f6;
        Path path = this.f1098d;
        path.reset();
        path.addRoundRect(rectF, f7, f7, Path.Direction.CW);
        Path path2 = new Path();
        path2.moveTo((22.0f * f6) + rectF.left, rectF.bottom - 1.0f);
        path2.lineTo((10.0f * f6) + rectF.left, rectF.bottom + i3);
        path2.lineTo((f6 * 38.0f) + rectF.left, rectF.bottom - 1.0f);
        path2.close();
        path.op(path2, Path.Op.UNION);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f1096b.setAlpha(i2);
        this.f1097c.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f1096b.setColorFilter(colorFilter);
    }
}
