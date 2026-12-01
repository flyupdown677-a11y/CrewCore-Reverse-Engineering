package h;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class v1 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f1350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f1353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f1354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f1355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1357h;

    public v1(Activity activity) {
        super(activity);
        this.f1353d = new Paint(3);
        this.f1354e = new RectF();
        this.f1355f = SystemClock.uptimeMillis() % 2800;
        setImportantForAccessibility(2);
        u1.f1334b.add(this);
    }

    public final boolean getAlignCenter() {
        return this.f1356g;
    }

    public final boolean getAlwaysAwake() {
        return this.f1357h;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f2;
        float f3;
        t.e.e(canvas, "canvas");
        Bitmap bitmap = this.f1350a;
        if (bitmap == null) {
            return;
        }
        i.f fVar = g0.f1054a;
        Context context = getContext();
        t.e.d(context, "getContext(...)");
        f0 f0VarG = g0.g(context);
        long jUptimeMillis = SystemClock.uptimeMillis();
        float fMin = Math.min(getWidth() / bitmap.getWidth(), getHeight() / bitmap.getHeight());
        float width = bitmap.getWidth() * fMin;
        float height = getHeight();
        float height2 = height - (bitmap.getHeight() * fMin);
        float width2 = this.f1356g ? (getWidth() - width) / 2.0f : 0.0f;
        boolean z = !this.f1357h ? !(f0VarG == f0.f1038c && u1.a()) : f0VarG == f0.f1036a;
        if (z) {
            float f4 = -((float) Math.sin(((double) (((this.f1355f + jUptimeMillis) % 2800) / 2800.0f)) * 2.0d * 3.141592653589793d));
            f2 = f4 * height * 0.025f;
            f3 = f4 * 1.5f;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        long j2 = this.f1352c;
        boolean z2 = j2 != 0 && jUptimeMillis - j2 < 420;
        float f5 = 1.0f;
        if (z2) {
            float fH = b.b.h((jUptimeMillis - j2) / 420.0f, 0.0f, 1.0f) - 1.0f;
            f5 = (((((2.9f * fH) + 1.9f) * fH * fH) + 1.0f) * 0.16f) + 0.84f;
        } else {
            this.f1352c = 0L;
        }
        RectF rectF = this.f1354e;
        rectF.set(width2, height2, width2 + width, height);
        canvas.save();
        canvas.translate(0.0f, f2);
        float f6 = (width / 2.0f) + width2;
        float f7 = height * 0.85f;
        canvas.rotate(f3, f6, f7);
        canvas.scale(f5, f5, f6, f7);
        canvas.drawBitmap(bitmap, (Rect) null, rectF, this.f1353d);
        canvas.restore();
        if (isShown()) {
            if (z || z2) {
                if (!this.f1357h || z2) {
                    postInvalidateOnAnimation();
                } else {
                    postInvalidateDelayed(33L);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (z) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        if (i2 != 0) {
            this.f1350a = null;
            return;
        }
        if (this.f1350a != null || this.f1351b == 0) {
            return;
        }
        e eVar = f.f1035a;
        Context context = getContext();
        t.e.d(context, "getContext(...)");
        this.f1350a = f.a(context, this.f1351b, false);
        invalidate();
    }

    public final void setAlignCenter(boolean z) {
        this.f1356g = z;
    }

    public final void setAlwaysAwake(boolean z) {
        this.f1357h = z;
    }

    public final void setPose(int i2) {
        int i3 = this.f1351b;
        if (i2 == i3) {
            return;
        }
        boolean z = i3 == 0;
        this.f1351b = i2;
        e eVar = f.f1035a;
        Context context = getContext();
        t.e.d(context, "getContext(...)");
        this.f1350a = f.a(context, i2, false);
        if (!z) {
            i.f fVar = g0.f1054a;
            Context context2 = getContext();
            t.e.d(context2, "getContext(...)");
            if (g0.g(context2) != f0.f1036a) {
                this.f1352c = SystemClock.uptimeMillis();
            }
        }
        invalidate();
    }
}
