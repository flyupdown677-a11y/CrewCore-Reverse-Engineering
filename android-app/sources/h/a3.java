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
public final class a3 extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Path f947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public z2 f950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f951h;

    public a3(LauncherActivity launcherActivity) {
        float f2 = launcherActivity.getResources().getDisplayMetrics().density;
        this.f944a = f2;
        Paint paint = new Paint(1);
        paint.setColor(-1);
        this.f945b = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(3.0f * f2);
        i.f fVar = g0.f1054a;
        paint2.setColor(Color.parseColor("#0B0920"));
        paint2.setStrokeJoin(Paint.Join.ROUND);
        this.f946c = paint2;
        this.f947d = new Path();
        this.f948e = new RectF();
        this.f949f = f2 * 12.0f;
        this.f950g = z2.f1452e;
    }

    public final void a() {
        Rect bounds = getBounds();
        t.e.d(bounds, "getBounds(...)");
        float strokeWidth = this.f946c.getStrokeWidth() / 2.0f;
        float f2 = bounds.left + strokeWidth;
        float f3 = bounds.top + strokeWidth;
        float f4 = bounds.right - strokeWidth;
        float f5 = bounds.bottom - strokeWidth;
        RectF rectF = this.f948e;
        rectF.set(f2, f3, f4, f5);
        Path path = this.f947d;
        path.reset();
        float f6 = this.f944a;
        float fMin = Math.min(18.0f * f6, Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f));
        path.addRoundRect(rectF, fMin, fMin, Path.Direction.CW);
        if (this.f950g == z2.f1452e || rectF.isEmpty()) {
            return;
        }
        float f7 = f6 * 11.0f;
        Path path2 = new Path();
        int iOrdinal = this.f950g.ordinal();
        float f8 = this.f949f;
        if (iOrdinal == 0 || iOrdinal == 1) {
            float f9 = bounds.left + this.f951h;
            float f10 = rectF.left + fMin + f7;
            float f11 = (rectF.right - fMin) - f7;
            float fH = f11 < f10 ? (f10 + f11) / 2.0f : b.b.h(f9, f10, f11);
            z2 z2Var = this.f950g;
            z2 z2Var2 = z2.f1449b;
            float f12 = z2Var == z2Var2 ? rectF.bottom : rectF.top;
            float f13 = z2Var == z2Var2 ? f8 + f12 : f12 - f8;
            path2.moveTo(fH - f7, f12);
            path2.lineTo(fH, f13);
            path2.lineTo(fH + f7, f12);
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            float f14 = bounds.top + this.f951h;
            float f15 = rectF.top + fMin + f7;
            float f16 = (rectF.bottom - fMin) - f7;
            float fH2 = f16 < f15 ? (f15 + f16) / 2.0f : b.b.h(f14, f15, f16);
            z2 z2Var3 = this.f950g;
            z2 z2Var4 = z2.f1451d;
            float f17 = z2Var3 == z2Var4 ? rectF.right : rectF.left;
            float f18 = z2Var3 == z2Var4 ? f8 + f17 : f17 - f8;
            path2.moveTo(f17, fH2 - f7);
            path2.lineTo(f18, fH2);
            path2.lineTo(f17, fH2 + f7);
        } else if (iOrdinal != 4) {
            throw new i.b();
        }
        path2.close();
        path.op(path2, Path.Op.UNION);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        t.e.e(canvas, "canvas");
        Paint paint = this.f945b;
        Path path = this.f947d;
        canvas.drawPath(path, paint);
        canvas.drawPath(path, this.f946c);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        t.e.e(rect, "bounds");
        a();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f945b.setAlpha(i2);
        this.f946c.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f945b.setColorFilter(colorFilter);
    }
}
