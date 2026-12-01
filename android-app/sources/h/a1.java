package h;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import dev.crewcore.v3.GameHostActivity;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a.l1 f932i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f933j;

    public a1(GameHostActivity gameHostActivity) {
        super(gameHostActivity);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f924a = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        this.f925b = paint2;
        this.f926c = new RectF();
        this.f927d = true;
        this.f932i = new a.l1(12, this);
        this.f933j = 1;
        setImportantForAccessibility(2);
        paint.setColor(g0.a("#A78BFA", 0.7f));
        paint2.setColor(Color.parseColor("#A78BFA"));
    }

    public final void a() {
        this.f930g = this.f929f;
        this.f927d = false;
        removeCallbacks(this.f932i);
        invalidate();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f2;
        t.e.e(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.f931h;
        if (j2 == 0) {
            f2 = 0.0f;
        } else {
            long j3 = jElapsedRealtime - j2;
            if (j3 > 250) {
                j3 = 250;
            }
            f2 = j3 / 1000.0f;
        }
        this.f931h = jElapsedRealtime;
        if (f2 > 0.0f) {
            float fPow = 1.0f - ((float) Math.pow(0.02d, f2 / 0.55f));
            float f3 = this.f930g;
            float f4 = this.f929f;
            float f5 = ((f4 - f3) * fPow) + f3;
            this.f930g = f5;
            if (Math.abs(f4 - f5) < 8.0E-4f) {
                this.f930g = this.f929f;
            }
        }
        float f6 = height / 2.0f;
        float f7 = 0.5f * height;
        int i2 = this.f933j;
        float f8 = (width - ((i2 - 1) * f7)) / i2;
        if (f8 <= 0.0f) {
            return;
        }
        float f9 = 0.0f;
        for (int i3 = 0; i3 < i2; i3++) {
            RectF rectF = this.f926c;
            rectF.set(f9, 0.0f, f9 + f8, height);
            canvas.drawRoundRect(rectF, f6, f6, this.f924a);
            float fH = b.b.h(this.f930g - i3, 0.0f, 1.0f);
            if (fH > 0.0f) {
                float fMax = Math.max(height, fH * f8);
                if (fMax > f8) {
                    fMax = f8;
                }
                rectF.set(f9, 0.0f, fMax + f9, height);
                canvas.drawRoundRect(rectF, f6, f6, this.f925b);
            }
            f9 += f8 + f7;
        }
        if (this.f930g == this.f929f) {
            return;
        }
        a.l1 l1Var = this.f932i;
        removeCallbacks(l1Var);
        if (this.f927d) {
            postDelayed(l1Var, 33L);
        }
    }

    public final void setFailed(boolean z) {
        String str;
        if (this.f928e == z) {
            return;
        }
        this.f928e = z;
        Paint paint = this.f925b;
        i.f fVar = g0.f1054a;
        if (z) {
            str = "#FF6B73";
        } else {
            List list = e2.f1025a;
            int iOrdinal = e2.f1026b.ordinal();
            if (iOrdinal == 0) {
                str = "#D12E2E";
            } else if (iOrdinal == 1) {
                str = "#C2410C";
            } else if (iOrdinal == 2) {
                str = "#15803D";
            } else {
                if (iOrdinal != 3) {
                    throw new i.b();
                }
                str = "#A16207";
            }
        }
        paint.setColor(Color.parseColor(str));
        if (z) {
            a();
        } else {
            invalidate();
        }
    }
}
