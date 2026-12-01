package h;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f1010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f1011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a.l1 f1013d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Context context) {
        super(context);
        t.e.e(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.f1010a = paint;
        this.f1011b = new RectF();
        this.f1012c = SystemClock.elapsedRealtime();
        this.f1013d = new a.l1(8, this);
        setImportantForAccessibility(2);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1013d);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        t.e.e(canvas, "canvas");
        float fMin = Math.min(getWidth(), getHeight());
        if (fMin <= 0.0f) {
            return;
        }
        float f2 = 0.11f * fMin;
        Paint paint = this.f1010a;
        paint.setStrokeWidth(f2);
        float f3 = (0.03f * fMin) + (f2 / 2.0f);
        float width = ((getWidth() - fMin) / 2.0f) + f3;
        float height = ((getHeight() - fMin) / 2.0f) + f3;
        float f4 = f3 * 2.0f;
        float f5 = (width + fMin) - f4;
        float f6 = (fMin + height) - f4;
        RectF rectF = this.f1011b;
        rectF.set(width, height, f5, f6);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f1012c;
        float fCos = ((0.5f - (((float) Math.cos(((jElapsedRealtime % 1700) / 1700.0f) * 6.2831855f)) * 0.5f)) * 256.0f) + 24.0f;
        canvas.drawArc(rectF, (((jElapsedRealtime % 1100) / 1100.0f) * 360.0f) - fCos, fCos, false, paint);
        a.l1 l1Var = this.f1013d;
        removeCallbacks(l1Var);
        postDelayed(l1Var, 33L);
    }

    public final void setTint(int i2) {
        Paint paint = this.f1010a;
        if (paint.getColor() == i2) {
            return;
        }
        paint.setColor(i2);
        invalidate();
    }
}
