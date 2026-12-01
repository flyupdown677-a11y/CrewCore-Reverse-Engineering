package h;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.SoundPool;
import android.os.SystemClock;
import android.view.View;
import dev.crewcore.v3.LauncherActivity;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends View {
    public static final ExecutorService C;
    public final float[] A;
    public final ConcurrentHashMap B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o0 f1232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o0 f1233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o0 f1234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f1237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a.i1 f1240i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f1241j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f1242k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f1243m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1244n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f1245o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1246p;
    public float q;
    public float r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1247s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f1248t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f1249u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1250v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Paint f1251w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RectF f1252x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Random f1253y;
    public final float z;

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new n0());
        t.e.d(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        C = executorServiceNewSingleThreadExecutor;
    }

    public p0(LauncherActivity launcherActivity) {
        super(launcherActivity);
        this.f1250v = true;
        this.f1251w = new Paint(3);
        this.f1252x = new RectF();
        this.f1253y = new Random();
        this.z = getResources().getDisplayMetrics().density;
        this.A = new float[198];
        this.B = new ConcurrentHashMap();
        setImportantForAccessibility(2);
        c3.f1006b.add(this);
    }

    public static float b(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int[] iArr = new int[width];
        int height = bitmap.getHeight();
        int i2 = 0;
        while (i2 < height) {
            Bitmap bitmap2 = bitmap;
            bitmap2.getPixels(iArr, 0, bitmap.getWidth(), 0, i2, bitmap.getWidth(), 1);
            for (int i3 = 0; i3 < width; i3++) {
                if ((iArr[i3] >>> 24) > 16) {
                    return i2 / bitmap2.getHeight();
                }
            }
            i2++;
            bitmap = bitmap2;
        }
        return 0.0f;
    }

    public static float f(float f2, float f3, float f4) {
        float fH = b.b.h((f4 - f2) / (f3 - f2), 0.0f, 1.0f);
        return (3.0f - (fH * 2.0f)) * fH * fH;
    }

    public final void a(Canvas canvas, Bitmap bitmap, int i2, float f2, float f3) {
        Object objPutIfAbsent;
        float fAbs = Math.abs(f2);
        Paint paint = this.f1251w;
        RectF rectF = this.f1252x;
        if (fAbs < 0.05f && Math.abs(f3) < 0.05f) {
            canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
            return;
        }
        Integer numValueOf = Integer.valueOf(e2.a(i2));
        ConcurrentHashMap concurrentHashMap = this.B;
        Object objValueOf = concurrentHashMap.get(numValueOf);
        if (objValueOf == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, (objValueOf = Float.valueOf(b(bitmap))))) != null) {
            objValueOf = objPutIfAbsent;
        }
        float fFloatValue = (((Float) objValueOf).floatValue() * rectF.height()) + rectF.top;
        float fMax = Math.max(1.0f, rectF.bottom - fFloatValue);
        int i3 = 0;
        for (int i4 = 0; i4 < 11; i4++) {
            float fHeight = ((rectF.height() * i4) / 10) + rectF.top;
            float fH = b.b.h((fHeight - fFloatValue) / fMax, -1.0f, 2.0f);
            float f4 = f(0.34f, 0.0f, fH);
            float f5 = f(0.52f, 0.38f, fH) * f(0.06f, 0.16f, fH);
            int i5 = 0;
            while (i5 < 9) {
                float f6 = i5 / 8.0f;
                float fWidth = (rectF.width() * f6) + rectF.left;
                float f7 = f(0.26f, 0.44f, Math.abs(f6 - 0.5f)) * f5;
                int i6 = i3 + 1;
                float f8 = (((0.8f * f7) + f4) * f2) + fWidth;
                float f9 = fMax;
                float[] fArr = this.A;
                fArr[i3] = f8;
                i3 += 2;
                fArr[i6] = (f7 * f3) + fHeight;
                i5++;
                fMax = f9;
            }
        }
        canvas.drawBitmapMesh(bitmap, 8, 10, this.A, 0, null, 0, paint);
    }

    public final void c(float f2) {
        if (d() != f0.f1038c) {
            return;
        }
        this.f1248t = SystemClock.uptimeMillis();
        this.f1249u = f2;
    }

    public final f0 d() {
        Set set = c3.f1006b;
        Context context = getContext();
        t.e.d(context, "getContext(...)");
        return c3.b(context);
    }

    public final i.c e(long j2) {
        Float fValueOf = Float.valueOf(0.0f);
        long j3 = this.f1243m;
        if (j3 == 0) {
            return new i.c(fValueOf, fValueOf);
        }
        long j4 = j2 - j3;
        if (!this.f1246p) {
            float interpolation = 1.0f - b3.f965a.getInterpolation(b.b.h(j4 / 200.0f, 0.0f, 1.0f));
            return new i.c(Float.valueOf(this.f1244n * interpolation), Float.valueOf(this.f1245o * interpolation));
        }
        if (j4 < 90) {
            return new i.c(Float.valueOf(this.f1244n), Float.valueOf(this.f1245o));
        }
        if (j4 >= 410) {
            return new i.c(fValueOf, fValueOf);
        }
        float f2 = (j4 - 90) / 320.0f;
        float f3 = 1.0f - ((3.0f - (2.0f * f2)) * (f2 * f2));
        return new i.c(Float.valueOf(this.f1244n * f3), Float.valueOf((this.f1245o * f3) - ((1.0f - f2) * ((this.q * 4.0f) * f2))));
    }

    public final void g(o0 o0Var, long j2) {
        o0 o0Var2 = this.f1232a;
        boolean z = o0Var2 != null;
        this.f1233b = o0Var2;
        this.f1232a = o0Var;
        this.f1234c = null;
        this.f1235d = 0L;
        this.f1236e = j2;
        if (z) {
            c(0.8f);
            SoundPool soundPool = l0.f1167a;
            Context context = getContext();
            t.e.d(context, "getContext(...)");
            l0.c(context, k0.POP, 1.0f);
        }
    }

    public final boolean getMouthOpen() {
        return this.f1250v;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x030b  */
    /* JADX WARN: Code duplicated, block: B:108:0x030e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0318  */
    /* JADX WARN: Code duplicated, block: B:115:0x0328  */
    /* JADX WARN: Code duplicated, block: B:119:0x033d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0397 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0399  */
    /* JADX WARN: Code duplicated, block: B:123:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:126:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:128:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:129:0x0413  */
    /* JADX WARN: Code duplicated, block: B:130:0x041a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0420  */
    /* JADX WARN: Code duplicated, block: B:140:0x0461  */
    /* JADX WARN: Code duplicated, block: B:143:0x0466  */
    /* JADX WARN: Code duplicated, block: B:144:0x046f  */
    /* JADX WARN: Code duplicated, block: B:147:0x048a  */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        long j2;
        float fFloatValue;
        float f2;
        float f3;
        float fH;
        boolean z;
        long j3;
        float f4;
        float fSin;
        float f5;
        float f6;
        long j4;
        float f7;
        boolean z2;
        float f8;
        boolean z3;
        boolean z4;
        int iIntValue;
        int i2;
        Bitmap bitmapA;
        float width;
        float height;
        float f9;
        float f10;
        float fSin2;
        o0 o0Var;
        float f11;
        float fMin;
        float fSin3;
        long j5;
        float f12;
        float f13;
        float f14;
        t.e.e(canvas, "canvas");
        if (this.f1239h) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        f0 f0VarD = d();
        o0 o0Var2 = this.f1234c;
        if (o0Var2 != null && jUptimeMillis - this.f1235d >= 70) {
            g(o0Var2, jUptimeMillis);
        }
        o0 o0Var3 = this.f1232a;
        if (o0Var3 == null) {
            return;
        }
        long j6 = this.f1237f;
        float f15 = this.z;
        if (j6 != 0) {
            long j7 = jUptimeMillis - j6;
            float f16 = j7;
            float fC = b.b.C(f16 / 1000.0f, 800.0f, 0.6f);
            f2 = ((0.4f * fC) + 0.6f) * 1.0f;
            fFloatValue = ((1.0f - fC) * 24.0f * f15) + 0.0f;
            fH = b.b.h(f16 / 150.0f, 0.0f, 1.0f) * 1.0f;
            if (j7 > b3.f968d) {
                this.f1237f = 0L;
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            f3 = f2;
        } else {
            j2 = 0;
            fFloatValue = 0.0f;
            f2 = 1.0f;
            f3 = 1.0f;
            fH = 1.0f;
            z = false;
        }
        long j8 = this.f1238g;
        if (j8 != j2) {
            float fH2 = b.b.h((jUptimeMillis - j8) / 200.0f, 0.0f, 1.0f);
            float interpolation = b3.f966b.getInterpolation(fH2);
            float f17 = 1.0f - (0.15f * interpolation);
            f2 *= f17;
            f3 *= f17;
            fFloatValue += f15 * 16.0f * interpolation;
            fH *= 1.0f - interpolation;
            if (fH2 >= 1.0f) {
                this.f1238g = 0L;
                this.f1239h = true;
                a.i1 i1Var = this.f1240i;
                this.f1240i = null;
                post(new m0(i1Var, 0));
                return;
            }
            z = true;
        }
        long j9 = this.f1243m;
        if (j9 != 0) {
            long j10 = jUptimeMillis - j9;
            i.c cVarE = e(jUptimeMillis);
            f4 = 0.6f;
            float fFloatValue2 = ((Number) cVarE.f1454a).floatValue() + 0.0f;
            fFloatValue += ((Number) cVarE.f1455b).floatValue();
            if (!this.f1246p) {
                j3 = jUptimeMillis;
                f14 = fFloatValue2;
                fSin = 0.0f;
            } else if (j10 < 90) {
                float interpolation2 = b3.f967c.getInterpolation(j10 / 90.0f);
                f3 *= 1.0f - (0.1f * interpolation2);
                f2 *= (0.06f * interpolation2) + 1.0f;
                if (j10 > 45) {
                    j3 = jUptimeMillis;
                    fSin = (this.r * interpolation2) + 0.0f;
                    f14 = fFloatValue2;
                } else {
                    j3 = jUptimeMillis;
                    f14 = fFloatValue2;
                    fSin = 0.0f;
                }
            } else if (j10 < 410) {
                f14 = fFloatValue2;
                float f18 = (j10 - 90) / 320.0f;
                j3 = jUptimeMillis;
                float fSin4 = (1.0f - (f18 * 0.6f)) * ((float) Math.sin(3.1415927f * f18)) * 0.08f;
                f3 *= fSin4 + 1.0f;
                f2 *= 1.0f - (fSin4 * 0.6f);
                fSin = this.r + 0.0f;
                if (f18 < 0.08f && !this.f1247s) {
                    SoundPool soundPool = l0.f1167a;
                    Context context = getContext();
                    t.e.d(context, "getContext(...)");
                    long j11 = this.f1243m;
                    if (j11 != l0.f1170d) {
                        l0.f1170d = j11;
                        l0.c(context, k0.HOP, 1.0f);
                    }
                }
            } else {
                j3 = jUptimeMillis;
                f14 = fFloatValue2;
                if (!this.f1247s) {
                    this.f1247s = true;
                    c(0.9f);
                    SoundPool soundPool2 = l0.f1167a;
                    Context context2 = getContext();
                    t.e.d(context2, "getContext(...)");
                    l0.c(context2, k0.LAND, 1.0f);
                }
                float f19 = j10 - 410;
                float fC2 = 1.0f - b.b.C(f19 / 1000.0f, 600.0f, 0.45f);
                f3 *= 1.0f - (fC2 * 0.12f);
                f2 *= (fC2 * 0.08f) + 1.0f;
                fSin = ((1.0f - b.b.h(f19 / 260.0f, 0.0f, 1.0f)) * this.r) + 0.0f;
            }
            if (j10 >= (this.f1246p ? 670L : 200L)) {
                this.f1243m = 0L;
                f5 = f14;
            } else {
                f5 = f14;
                z = true;
            }
        } else {
            j3 = jUptimeMillis;
            f4 = 0.6f;
            fSin = 0.0f;
            f5 = 0.0f;
        }
        if (this.f1234c != null) {
            float interpolation3 = 1.0f - (b3.f967c.getInterpolation(b.b.h((j3 - this.f1235d) / 70.0f, 0.0f, 1.0f)) * 0.05f);
            f2 *= interpolation3;
            f3 *= interpolation3;
            z = true;
        }
        long j12 = this.f1236e;
        if (j12 != 0) {
            long j13 = j3 - j12;
            float f20 = j13;
            float fC3 = (b.b.C(f20 / 1000.0f, 800.0f, f4) * 0.12f) + 0.88f;
            f2 *= fC3;
            f3 *= fC3;
            float fH3 = b.b.h(f20 / 130.0f, 0.0f, 1.0f);
            if (j13 > b3.f968d) {
                this.f1236e = 0L;
                this.f1233b = null;
                f6 = fH3;
                j4 = 0;
            } else {
                f6 = fH3;
                j4 = 0;
                z = true;
            }
        } else {
            f6 = 1.0f;
            j4 = 0;
        }
        long j14 = this.l;
        if (j14 != j4) {
            long j15 = j3 - j14;
            if (j15 < 360) {
                float f21 = j15 / 360.0f;
                fSin += (1.0f - f21) * ((float) Math.sin(3.0f * f21 * 6.2831855f)) * 6.0f;
                z = true;
            } else {
                this.l = 0L;
            }
        }
        f0 f0Var = f0.f1038c;
        boolean z5 = f0VarD == f0Var && c3.a();
        if (z5) {
            f7 = 6.2831855f;
            float fCos = 0.5f - (((float) Math.cos(((j3 % 3600) / 3600.0f) * 6.2831855f)) * 0.5f);
            f3 *= (0.02f * fCos) + 1.0f;
            f2 *= 1.0f - (fCos * 0.01f);
        } else {
            f7 = 6.2831855f;
        }
        Integer num = o0Var3.f1223b;
        if (z5 && num != null && this.f1234c == null) {
            z2 = z5;
            f8 = f5;
            if (this.f1236e == 0 && this.f1243m == 0 && j3 >= this.f1241j) {
                this.f1242k = j3 + 130;
                this.f1241j = SystemClock.uptimeMillis() + 2500 + ((long) this.f1253y.nextInt(3500));
            }
            if (num != null || j3 >= this.f1242k) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                t.e.b(num);
                iIntValue = num.intValue();
                z4 = z3;
            } else {
                z4 = z3;
                if (this.f1250v && this.f1236e == 0) {
                    iIntValue = o0Var3.f1224c;
                } else {
                    iIntValue = o0Var3.f1222a;
                }
            }
            i2 = iIntValue;
            e eVar = f.f1035a;
            Context context3 = getContext();
            t.e.d(context3, "getContext(...)");
            bitmapA = f.a(context3, i2, false);
            if (bitmapA == null) {
                return;
            }
            float fMin2 = Math.min(getWidth() / bitmapA.getWidth(), getHeight() / bitmapA.getHeight());
            width = bitmapA.getWidth() * fMin2;
            height = bitmapA.getHeight() * fMin2;
            float width2 = (getWidth() - width) / 2.0f;
            f9 = f6;
            boolean z6 = z4;
            this.f1252x.set(width2, getHeight() - height, width2 + width, getHeight());
            float width3 = getWidth() / 2.0f;
            float height2 = getHeight();
            if (f0VarD == f0Var) {
                if (z2) {
                    fSin3 = (((float) Math.sin(((j3 % 2600) / 2600.0f) * f7)) * 0.006f * width) + 0.0f;
                } else {
                    fSin3 = 0.0f;
                }
                j5 = this.f1248t;
                if (j5 != 0) {
                    f13 = j3 - j5;
                    if (f13 < 1100.0f) {
                        float fExp = (float) Math.exp((-f13) / 260.0f);
                        float fSin5 = (this.f1249u * 0.022f * width * fExp * ((float) Math.sin((f13 / 340.0f) * f7))) + fSin3;
                        fSin2 = (((float) Math.sin((f13 / 300.0f) * f7)) * Math.abs(this.f1249u) * 0.014f * height * fExp) + 0.0f;
                        f10 = fSin5;
                        z = true;
                    } else {
                        f12 = 0.0f;
                        this.f1248t = 0L;
                    }
                } else {
                    f12 = 0.0f;
                }
                f10 = fSin3;
                fSin2 = f12;
            } else {
                f10 = 0.0f;
                fSin2 = 0.0f;
            }
            canvas.save();
            canvas.translate(f8, fFloatValue);
            canvas.rotate(fSin, width3, height2);
            canvas.scale(f2, f3, width3, height2);
            o0Var = this.f1233b;
            Paint paint = this.f1251w;
            if (o0Var != null || f9 >= 1.0f) {
                f11 = fSin2;
            } else {
                Context context4 = getContext();
                t.e.d(context4, "getContext(...)");
                Bitmap bitmapA2 = f.a(context4, o0Var.f1222a, false);
                if (bitmapA2 != null) {
                    paint.setAlpha((int) ((1.0f - f9) * fH * 255.0f));
                    f11 = fSin2;
                    a(canvas, bitmapA2, o0Var.f1222a, f10, f11);
                } else {
                    f11 = fSin2;
                }
            }
            float f22 = fH * 255.0f;
            if (o0Var != null) {
                fMin = Math.min(1.0f, f9 * 2.0f);
            } else {
                fMin = 1.0f;
            }
            paint.setAlpha((int) (fMin * f22));
            a(canvas, bitmapA, i2, f10, f11);
            canvas.restore();
            if (isShown()) {
                if (!z || z2 || z6) {
                    postInvalidateOnAnimation();
                }
                return;
            }
        }
        z2 = z5;
        f8 = f5;
        if (num != null) {
            z3 = false;
        } else {
            z3 = false;
        }
        if (z3) {
            t.e.b(num);
            iIntValue = num.intValue();
            z4 = z3;
        } else {
            z4 = z3;
            if (this.f1250v) {
                iIntValue = o0Var3.f1222a;
            } else {
                iIntValue = o0Var3.f1222a;
            }
        }
        i2 = iIntValue;
        e eVar2 = f.f1035a;
        Context context5 = getContext();
        t.e.d(context5, "getContext(...)");
        bitmapA = f.a(context5, i2, false);
        if (bitmapA == null) {
            return;
        }
        float fMin3 = Math.min(getWidth() / bitmapA.getWidth(), getHeight() / bitmapA.getHeight());
        width = bitmapA.getWidth() * fMin3;
        height = bitmapA.getHeight() * fMin3;
        float width4 = (getWidth() - width) / 2.0f;
        f9 = f6;
        boolean z7 = z4;
        this.f1252x.set(width4, getHeight() - height, width4 + width, getHeight());
        float width5 = getWidth() / 2.0f;
        float height3 = getHeight();
        if (f0VarD == f0Var) {
            if (z2) {
                fSin3 = (((float) Math.sin(((j3 % 2600) / 2600.0f) * f7)) * 0.006f * width) + 0.0f;
            } else {
                fSin3 = 0.0f;
            }
            j5 = this.f1248t;
            if (j5 != 0) {
                f13 = j3 - j5;
                if (f13 < 1100.0f) {
                    float fExp2 = (float) Math.exp((-f13) / 260.0f);
                    float fSin6 = (this.f1249u * 0.022f * width * fExp2 * ((float) Math.sin((f13 / 340.0f) * f7))) + fSin3;
                    fSin2 = (((float) Math.sin((f13 / 300.0f) * f7)) * Math.abs(this.f1249u) * 0.014f * height * fExp2) + 0.0f;
                    f10 = fSin6;
                    z = true;
                } else {
                    f12 = 0.0f;
                    this.f1248t = 0L;
                }
            } else {
                f12 = 0.0f;
            }
            f10 = fSin3;
            fSin2 = f12;
        } else {
            f10 = 0.0f;
            fSin2 = 0.0f;
        }
        canvas.save();
        canvas.translate(f8, fFloatValue);
        canvas.rotate(fSin, width5, height3);
        canvas.scale(f2, f3, width5, height3);
        o0Var = this.f1233b;
        Paint paint2 = this.f1251w;
        if (o0Var != null) {
            f11 = fSin2;
        } else {
            f11 = fSin2;
        }
        float f23 = fH * 255.0f;
        if (o0Var != null) {
            fMin = Math.min(1.0f, f9 * 2.0f);
        } else {
            fMin = 1.0f;
        }
        paint2.setAlpha((int) (fMin * f23));
        a(canvas, bitmapA, i2, f10, f11);
        canvas.restore();
        if (isShown()) {
            if (z) {
            }
            postInvalidateOnAnimation();
        }
    }

    public final void setMouthOpen(boolean z) {
        if (this.f1250v != z) {
            this.f1250v = z;
            invalidate();
        }
    }

    public final void setPose(o0 o0Var) {
        t.e.e(o0Var, "next");
        o0 o0Var2 = this.f1234c;
        if (o0Var2 == null) {
            o0Var2 = this.f1232a;
        }
        if (o0Var == o0Var2) {
            return;
        }
        C.execute(new a.o1(o0Var, getContext().getApplicationContext(), this, 8));
        long jUptimeMillis = SystemClock.uptimeMillis();
        int iOrdinal = d().ordinal();
        if (iOrdinal == 1) {
            g(o0Var, jUptimeMillis);
        } else if (iOrdinal != 2) {
            this.f1233b = null;
            this.f1232a = o0Var;
            this.f1234c = null;
            this.f1236e = 0L;
        } else {
            this.f1234c = o0Var;
            this.f1235d = jUptimeMillis;
        }
        invalidate();
    }
}
