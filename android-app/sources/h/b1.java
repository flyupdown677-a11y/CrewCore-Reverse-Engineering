package h;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.View;
import dev.crewcore.v3.GameHostActivity;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a.l1 f960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f961g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f962h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f963i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f964j;

    public b1(GameHostActivity gameHostActivity) {
        super(gameHostActivity);
        this.f955a = new Paint(1);
        this.f956b = new float[0];
        this.f958d = SystemClock.elapsedRealtime();
        this.f959e = true;
        this.f960f = new a.l1(13, this);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f962h = paint;
        this.f963i = new int[0];
        this.f964j = 1.0f;
        setImportantForAccessibility(2);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f959e = false;
        removeCallbacks(this.f960f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        t.e.e(canvas, "canvas");
        float height = getHeight();
        canvas.drawRect(0.0f, 0.0f, getWidth(), height, this.f962h);
        int i2 = this.f957c;
        if (i2 == 0) {
            return;
        }
        float fElapsedRealtime = (SystemClock.elapsedRealtime() - this.f958d) / 1000.0f;
        float f2 = ((0.23f * fElapsedRealtime) * getResources().getDisplayMetrics().density) % height;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * 4;
            float fSin = (((((float) Math.sin((0.9f * fElapsedRealtime) + this.f956b[i4 + 3])) * 0.5f) + 0.5f) * 0.82f) + 0.18f;
            float f3 = this.f956b[i4 + 2];
            float fH = this.f956b[i4 + 1] - ((((b.b.h(f3 / this.f964j, 0.0f, 1.0f) * 1.1f) + 0.45f) * f2) % height);
            if (fH < 0.0f) {
                fH += height;
            }
            int i5 = this.f963i[i3];
            int iArgb = Color.argb(b.b.i((int) (fSin * 190.0f), 0, 255), Color.red(i5), Color.green(i5), Color.blue(i5));
            Paint paint = this.f955a;
            paint.setColor(iArgb);
            canvas.drawCircle(this.f956b[i4], fH, f3, paint);
        }
        a.l1 l1Var = this.f960f;
        removeCallbacks(l1Var);
        if (this.f959e) {
            postDelayed(l1Var, 33L);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        int color;
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        this.f957c = b.b.i((int) ((1.0f / (getResources().getDisplayMetrics().density * 11000.0f)) * i2 * i3), 70, 260);
        float f2 = i3;
        i.f fVar = g0.f1054a;
        this.f962h.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f2, Color.parseColor("#0F0B28"), Color.parseColor("#120E2E"), Shader.TileMode.CLAMP));
        Random random = new Random(203299422L);
        this.f956b = new float[this.f957c * 4];
        Context context = getContext();
        t.e.d(context, "getContext(...)");
        this.f964j = g0.d(context, 2);
        int i6 = this.f957c;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i7 * 4;
            this.f956b[i8] = random.nextFloat() * i2;
            this.f956b[i8 + 1] = random.nextFloat() * f2;
            float fNextFloat = random.nextFloat();
            float[] fArr = this.f956b;
            fArr[i8 + 2] = ((0.65f * fNextFloat * fNextFloat) + 0.35f) * this.f964j;
            fArr[i8 + 3] = random.nextFloat() * 6.2831855f;
        }
        int i9 = this.f957c;
        int[] iArr = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            float fNextFloat2 = random.nextFloat();
            if (fNextFloat2 < 0.74f) {
                i.f fVar2 = g0.f1054a;
                color = Color.parseColor("#F4F2FF");
            } else if (fNextFloat2 < 0.9f) {
                i.f fVar3 = g0.f1054a;
                color = Color.parseColor("#A78BFA");
            } else {
                i.f fVar4 = g0.f1054a;
                color = Color.parseColor("#62D8F3");
            }
            iArr[i10] = color;
        }
        this.f963i = iArr;
    }
}
