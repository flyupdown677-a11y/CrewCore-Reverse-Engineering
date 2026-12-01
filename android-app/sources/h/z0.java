package h;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;
import dev.crewcore.v3.GameHostActivity;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z0 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f1438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a.l1 f1444g;

    public z0(GameHostActivity gameHostActivity) {
        String str;
        super(gameHostActivity);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f1438a = paint;
        this.f1439b = true;
        this.f1440c = SystemClock.elapsedRealtime();
        this.f1444g = new a.l1(11, this);
        setImportantForAccessibility(2);
        i.f fVar = g0.f1054a;
        List list = e2.f1025a;
        int iOrdinal = e2.f1026b.ordinal();
        if (iOrdinal == 0) {
            str = "#FF8A8A";
        } else if (iOrdinal == 1) {
            str = "#FDBA74";
        } else if (iOrdinal == 2) {
            str = "#86EFAC";
        } else {
            if (iOrdinal != 3) {
                throw new i.b();
            }
            str = "#FDE68A";
        }
        int color = Color.parseColor(str);
        this.f1441d = Color.red(color);
        this.f1442e = Color.green(color);
        this.f1443f = Color.blue(color);
    }

    public final void a() {
        if (this.f1439b) {
            this.f1439b = false;
            removeCallbacks(this.f1444g);
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1444g);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        t.e.e(canvas, "canvas");
        float height = getHeight() / 2.0f;
        float f2 = 1.4f * height;
        float fElapsedRealtime = ((SystemClock.elapsedRealtime() - this.f1440c) % 1200) / 1200.0f;
        for (int i2 = 0; i2 < 3; i2++) {
            float f3 = i2;
            int iArgb = Color.argb(b.b.i((int) ((((this.f1439b ? (((float) Math.cos((((fElapsedRealtime - (0.33333334f * f3)) + 1.0f) % 1.0f) * 6.2831855f)) * 0.5f) + 0.5f : 0.45f) * 0.7f) + 0.3f) * 255.0f), 0, 255), this.f1441d, this.f1442e, this.f1443f);
            Paint paint = this.f1438a;
            paint.setColor(iArgb);
            canvas.drawCircle((((height * 2.0f) + f2) * f3) + height, height, height, paint);
        }
        if (this.f1439b) {
            a.l1 l1Var = this.f1444g;
            removeCallbacks(l1Var);
            postDelayed(l1Var, 33L);
        }
    }
}
