package h;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import dev.crewcore.v3.LauncherActivity;

/* JADX INFO: loaded from: classes.dex */
public final class h2 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g2 f1083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f1087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f1088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f1089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f1090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f1091i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f1092j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f1093k;
    public final Path l;

    public h2(LauncherActivity launcherActivity) {
        super(launcherActivity);
        this.f1083a = g2.f1059a;
        this.f1084b = "1";
        float f2 = getResources().getDisplayMetrics().density;
        this.f1086d = f2;
        this.f1087e = new RectF();
        this.f1088f = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(2.0f * f2);
        i.f fVar = g0.f1054a;
        paint.setColor(Color.parseColor("#0B0920"));
        this.f1089g = paint;
        Paint paint2 = new Paint(1);
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setTypeface(g0.f());
        paint2.setTextSize(getResources().getDisplayMetrics().scaledDensity * 13.0f);
        this.f1090h = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        float f3 = f2 * 3.0f;
        paint3.setStrokeWidth(f3);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        paint3.setStrokeJoin(Paint.Join.ROUND);
        paint3.setColor(Color.parseColor("#0B2A17"));
        this.f1091i = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(style);
        paint4.setStrokeWidth(f3);
        paint4.setStrokeCap(cap);
        paint4.setColor(Color.parseColor("#62D8F3"));
        this.f1092j = paint4;
        this.f1093k = new Path();
        this.l = new Path();
        setImportantForAccessibility(2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    public static void a(h2 h2Var, g2 g2Var, String str, boolean z, int i2) {
        long jUptimeMillis;
        if ((i2 & 2) != 0) {
            str = h2Var.f1084b;
        }
        boolean z2 = false;
        if ((i2 & 4) != 0) {
            z = false;
        }
        h2Var.getClass();
        t.e.e(str, "newLabel");
        g2 g2Var2 = g2.f1060b;
        if (g2Var == g2Var2 && h2Var.f1083a != g2Var2) {
            z2 = true;
        }
        h2Var.f1083a = g2Var;
        h2Var.f1084b = str;
        if (z2 && z) {
            i.f fVar = g0.f1054a;
            Context context = h2Var.getContext();
            t.e.d(context, "getContext(...)");
            if (g0.g(context) != f0.f1036a) {
                jUptimeMillis = SystemClock.uptimeMillis();
            } else {
                jUptimeMillis = 0;
            }
        } else {
            jUptimeMillis = 0;
        }
        h2Var.f1085c = jUptimeMillis;
        h2Var.invalidate();
    }

    public final g2 getState() {
        return this.f1083a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f2;
        float f3;
        String str;
        t.e.e(canvas, "canvas");
        long jUptimeMillis = SystemClock.uptimeMillis();
        float width = getWidth();
        Paint paint = this.f1089g;
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        long j2 = this.f1085c;
        boolean z = false;
        boolean z2 = j2 != 0 && jUptimeMillis - j2 < 700;
        if (z2) {
            float f4 = jUptimeMillis - j2;
            float fH = b.b.h(f4 / 450.0f, 0.0f, 1.0f) - 1.0f;
            f3 = (((((2.9f * fH) + 1.9f) * fH * fH) + 1.0f) * 0.5f) + 0.5f;
            float fH2 = 1.0f - b.b.h(b.b.h((f4 - 220.0f) / 420.0f, 0.0f, 1.0f), 0.0f, 1.0f);
            f2 = 1.0f - ((fH2 * fH2) * fH2);
        } else {
            this.f1085c = 0L;
            f2 = 1.0f;
            f3 = 1.0f;
        }
        canvas.save();
        float f5 = width / 2.0f;
        canvas.scale(f3, f3, f5, f5);
        float f6 = width - strokeWidth;
        RectF rectF = this.f1087e;
        rectF.set(strokeWidth, strokeWidth, f6, f6);
        i.f fVar = g0.f1054a;
        int iOrdinal = this.f1083a.ordinal();
        if (iOrdinal != 1) {
            str = iOrdinal != 2 ? "#2B2560" : "#F7C531";
        } else {
            str = "#3FD07A";
        }
        int color = Color.parseColor(str);
        Paint paint2 = this.f1088f;
        paint2.setColor(color);
        float f7 = this.f1086d;
        float f8 = 8.0f * f7;
        canvas.drawRoundRect(rectF, f8, f8, paint2);
        canvas.drawRoundRect(rectF, f8, f8, paint);
        int iOrdinal2 = this.f1083a.ordinal();
        if (iOrdinal2 == 1) {
            Path path = this.f1093k;
            path.reset();
            path.moveTo(0.27f * width, 0.52f * width);
            path.lineTo(0.44f * width, 0.68f * width);
            path.lineTo(0.74f * width, width * 0.34f);
            Paint paint3 = this.f1091i;
            if (f2 >= 1.0f) {
                canvas.drawPath(path, paint3);
            } else {
                PathMeasure pathMeasure = new PathMeasure(path, false);
                Path path2 = this.l;
                path2.reset();
                pathMeasure.getSegment(0.0f, pathMeasure.getLength() * f2, path2, true);
                canvas.drawPath(path2, paint3);
            }
        } else if (iOrdinal2 != 3) {
            g2 g2Var = this.f1083a;
            g2 g2Var2 = g2.f1061c;
            int color2 = Color.parseColor(g2Var == g2Var2 ? "#15131F" : "#F4F2FF");
            Paint paint4 = this.f1090h;
            paint4.setColor(color2);
            canvas.drawText(this.f1083a == g2Var2 ? "!" : this.f1084b, f5, f5 - ((paint4.ascent() + paint4.descent()) / 2.0f), paint4);
        } else {
            float f9 = f7 * 6.0f;
            float f10 = width - f9;
            rectF.set(f9, f9, f10, f10);
            canvas.drawArc(rectF, ((jUptimeMillis % 900) / 900.0f) * 360.0f, 260.0f, false, this.f1092j);
        }
        canvas.restore();
        if (this.f1083a == g2.f1062d) {
            Context context = getContext();
            t.e.d(context, "getContext(...)");
            if (g0.g(context) != f0.f1036a) {
                z = true;
            }
        }
        if (isShown()) {
            if (z2 || z) {
                postInvalidateOnAnimation();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4 = (int) (28 * this.f1086d);
        setMeasuredDimension(i4, i4);
    }
}
