package h;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import dev.crewcore.v3.LauncherActivity;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f1102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f1103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1104g;

    public i0(LauncherActivity launcherActivity) {
        super(launcherActivity, (int) (150 * launcherActivity.getResources().getDisplayMetrics().density));
        float f2 = getResources().getDisplayMetrics().density;
        this.f1101d = f2;
        this.f1102e = new RectF();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f2 * 3.0f);
        i.f fVar = g0.f1054a;
        paint.setColor(Color.parseColor("#A78BFA"));
        this.f1103f = paint;
        u1.f1334b.add(this);
    }

    public final boolean getGlowing() {
        return this.f1104g;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        t.e.e(canvas, "canvas");
        super.onDraw(canvas);
        if (this.f1104g) {
            i.f fVar = g0.f1054a;
            Context context = getContext();
            t.e.d(context, "getContext(...)");
            f0 f0VarG = g0.g(context);
            float fUptimeMillis = (SystemClock.uptimeMillis() % 1800) / 1800.0f;
            boolean z = f0VarG == f0.f1038c && u1.a();
            int iSin = (int) ((z ? ((((float) Math.sin(((double) fUptimeMillis) * 2.0d * 3.141592653589793d)) * 0.5f) + 0.5f) * 0.9f : 0.0f) * 255);
            Paint paint = this.f1103f;
            paint.setAlpha(iSin);
            float strokeWidth = paint.getStrokeWidth() / 2.0f;
            float width = getWidth() - strokeWidth;
            float height = getHeight() - strokeWidth;
            RectF rectF = this.f1102e;
            rectF.set(strokeWidth, strokeWidth, width, height);
            float f2 = 16 * this.f1101d;
            canvas.drawRoundRect(rectF, f2, f2, paint);
            if (z && isShown()) {
                postInvalidateOnAnimation();
            }
        }
    }

    public final void setGlowing(boolean z) {
        this.f1104g = z;
        setWillNotDraw(!z);
        invalidate();
    }
}
