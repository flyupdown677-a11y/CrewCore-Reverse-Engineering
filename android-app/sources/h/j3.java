package h;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.SoundPool;
import android.os.Build;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class j3 extends FrameLayout {
    public static final /* synthetic */ int n0 = 0;
    public long A;
    public long B;
    public long C;
    public final RectF D;
    public final RectF E;
    public final RectF F;
    public boolean G;
    public long H;
    public boolean I;
    public final RectF J;
    public final RectF K;
    public final int[] L;
    public final Path M;
    public final Paint N;
    public final Paint O;
    public final Paint P;
    public final Paint Q;
    public final Paint R;
    public final Paint S;
    public final boolean T;
    public boolean U;
    public boolean V;
    public int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s.a f1122a;
    public int a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s.a f1123b;
    public boolean b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1124c;
    public long c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p0 f1125d;
    public long d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a3 f1126e;
    public long e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f1127f;
    public final Random f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f1128g;
    public long g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i3 f1129h;
    public boolean h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearLayout f1130i;
    public long i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f1131j;
    public final Rect j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g3 f1132k;
    public final RectF k0;
    public long l;
    public final RectF l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f1133m;
    public final RectF m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f1134n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public s.a f1135o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f1136p;
    public int[] q;
    public int r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ForegroundColorSpan f1137s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1138t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1139u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f1140v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f1141w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1142x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1143y;
    public n2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(LauncherActivity launcherActivity, t tVar) {
        super(launcherActivity);
        t.e.e(tVar, "components");
        this.f1122a = new a.i1(18);
        this.f1123b = h3.f1094a;
        float f2 = getResources().getDisplayMetrics().density;
        this.f1124c = f2;
        p0 p0Var = new p0(launcherActivity);
        this.f1125d = p0Var;
        a3 a3Var = new a3(launcherActivity);
        this.f1126e = a3Var;
        TextView textView = new TextView(launcherActivity);
        i.f fVar = g0.f1054a;
        textView.setTextColor(Color.parseColor("#15131F"));
        textView.setTypeface(g0.f());
        textView.setTextSize(16.0f);
        textView.setLineSpacing(0.0f, 1.12f);
        final int i2 = 1;
        textView.setAccessibilityLiveRegion(1);
        final int i3 = 0;
        textView.setHyphenationFrequency(0);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f1127f = textView;
        TextView textView2 = new TextView(launcherActivity);
        textView2.setTextColor(Color.parseColor("#FFFFFFFF"));
        textView2.setTypeface(g0.f());
        textView2.setTextSize(15.0f);
        textView2.setGravity(17);
        textView2.setMinHeight(g0.c(launcherActivity, 44));
        int iC = g0.c(launcherActivity, 18);
        textView2.setPadding(iC, g0.c(launcherActivity, 6), iC, tVar.D() + g0.c(launcherActivity, 6));
        textView2.setBackground(tVar.E(16, "#7C3AED", "#6526D1", "#0B0920"));
        textView2.setStateListAnimator(tVar.t());
        textView2.setClickable(true);
        textView2.setFocusable(true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388613;
        layoutParams.topMargin = g0.c(launcherActivity, 10);
        textView2.setLayoutParams(layoutParams);
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: h.e3

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j3 f1034b;

            {
                this.f1034b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        this.f1034b.n();
                        break;
                    case 1:
                        j3.a(this.f1034b);
                        break;
                    default:
                        this.f1034b.f1122a.a();
                        break;
                }
            }
        });
        this.f1128g = textView2;
        i3 i3Var = new i3(launcherActivity, this);
        i3Var.setImportantForAccessibility(2);
        i3Var.setVisibility(8);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g0.c(launcherActivity, 14), g0.c(launcherActivity, 13));
        layoutParams2.gravity = 8388613;
        layoutParams2.topMargin = g0.c(launcherActivity, 6);
        i3Var.setLayoutParams(layoutParams2);
        this.f1129h = i3Var;
        LinearLayout linearLayout = new LinearLayout(launcherActivity);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(a3Var);
        int iC2 = g0.c(launcherActivity, 16);
        linearLayout.setPadding(iC2, g0.c(launcherActivity, 14), iC2, g0.c(launcherActivity, 14));
        linearLayout.setClickable(true);
        linearLayout.addView(textView);
        linearLayout.addView(i3Var);
        linearLayout.addView(textView2);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: h.e3

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j3 f1034b;

            {
                this.f1034b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        this.f1034b.n();
                        break;
                    case 1:
                        j3.a(this.f1034b);
                        break;
                    default:
                        this.f1034b.f1122a.a();
                        break;
                }
            }
        });
        this.f1130i = linearLayout;
        TextView textView3 = new TextView(launcherActivity);
        textView3.setText(launcherActivity.getString(R.string.tut_skip));
        textView3.setTextColor(Color.parseColor("#F4F2FF"));
        textView3.setTypeface(g0.f());
        textView3.setTextSize(15.0f);
        textView3.setGravity(17);
        textView3.setMinHeight(g0.c(launcherActivity, 44));
        textView3.setMinWidth(g0.c(launcherActivity, 64));
        int iC3 = g0.c(launcherActivity, 14);
        textView3.setPadding(iC3, 0, iC3, 0);
        textView3.setBackground(tVar.y(16, "#1D1848", "#7068C4"));
        textView3.setClickable(true);
        textView3.setFocusable(true);
        final int i4 = 2;
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: h.e3

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j3 f1034b;

            {
                this.f1034b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i4) {
                    case 0:
                        this.f1034b.n();
                        break;
                    case 1:
                        j3.a(this.f1034b);
                        break;
                    default:
                        this.f1034b.f1122a.a();
                        break;
                }
            }
        });
        this.f1131j = textView3;
        this.f1136p = "";
        this.q = new int[0];
        this.f1137s = new ForegroundColorSpan(0);
        this.D = new RectF();
        this.E = new RectF();
        this.F = new RectF();
        this.J = new RectF();
        this.K = new RectF();
        this.L = new int[2];
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        this.M = path;
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#0B0920"));
        this.N = paint;
        Paint paint2 = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        float f3 = 3.0f * f2;
        paint2.setStrokeWidth(f3);
        paint2.setColor(Color.parseColor("#A78BFA"));
        this.O = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(f2 * 2.0f);
        paint3.setColor(Color.parseColor("#A78BFA"));
        this.P = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(-1);
        this.Q = paint4;
        Paint paint5 = new Paint(1);
        paint5.setStyle(style);
        paint5.setStrokeWidth(f3);
        paint5.setColor(Color.parseColor("#0B0920"));
        this.R = paint5;
        Paint paint6 = new Paint(1);
        paint6.setStyle(style);
        paint6.setStrokeWidth(f3);
        paint6.setColor(-1);
        this.S = paint6;
        Object systemService = launcherActivity.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        this.T = accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
        this.W = -1;
        this.a0 = -1;
        this.f0 = new Random();
        this.h0 = true;
        setClipChildren(false);
        setClipToPadding(false);
        setClickable(false);
        if (Build.VERSION.SDK_INT >= 28) {
            setAccessibilityPaneTitle(launcherActivity.getString(R.string.tut_pane_title));
        }
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(linearLayout, new FrameLayout.LayoutParams(-2, -2));
        addView(p0Var, new FrameLayout.LayoutParams(0, 0));
        addView(textView3, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
        c3.f1006b.add(this);
        this.j0 = new Rect();
        this.k0 = new RectF();
        this.l0 = new RectF();
        this.m0 = new RectF();
    }

    public static void a(j3 j3Var) {
        if (j3Var.t()) {
            j3Var.setRevealed(j3Var.f1136p.length());
            j3Var.u();
        } else {
            if (j3Var.f1139u) {
                j3Var.o();
                return;
            }
            if (!j3Var.e()) {
                j3Var.k();
                return;
            }
            g3 g3Var = j3Var.f1132k;
            if ((g3Var != null ? g3Var.f1069f : null) != null) {
                j3Var.n();
            }
        }
    }

    public static boolean d(View view, float f2, float f3) {
        return view.getVisibility() == 0 && f2 >= ((float) view.getLeft()) && f2 < ((float) view.getRight()) && f3 >= ((float) view.getTop()) && f3 < ((float) view.getBottom());
    }

    private final void setRevealed(int i2) {
        this.r = i2;
        CharSequence text = this.f1127f.getText();
        Spannable spannable = text instanceof Spannable ? (Spannable) text : null;
        if (spannable == null) {
            return;
        }
        ForegroundColorSpan foregroundColorSpan = this.f1137s;
        spannable.removeSpan(foregroundColorSpan);
        if (i2 < this.f1136p.length()) {
            spannable.setSpan(foregroundColorSpan, i2, this.f1136p.length(), 33);
        }
    }

    public static k0 v(char c2) {
        char lowerCase = Character.toLowerCase(c2);
        if (lowerCase != 'a') {
            if (lowerCase != 'e') {
                if (lowerCase != 'i') {
                    if (lowerCase != 'o') {
                        if (lowerCase != 'u') {
                            if (lowerCase != 'y' && lowerCase != 237) {
                                if (lowerCase != 250) {
                                    if (lowerCase != 233 && lowerCase != 234) {
                                        switch (lowerCase) {
                                            case 224:
                                            case 225:
                                            case 226:
                                            case 227:
                                                break;
                                            default:
                                                switch (lowerCase) {
                                                    case 243:
                                                    case 244:
                                                    case 245:
                                                        break;
                                                    default:
                                                        return null;
                                                }
                                                break;
                                        }
                                    }
                                }
                            }
                        }
                        return k0.VOICE_U;
                    }
                    return k0.VOICE_O;
                }
                return k0.VOICE_I;
            }
            return k0.VOICE_E;
        }
        return k0.VOICE_A;
    }

    public final void b() {
        SoundPool soundPool = l0.f1167a;
        Context context = getContext();
        t.e.d(context, "getContext(...)");
        l0.c(context, k0.SUCCESS, 1.0f);
        performHapticFeedback(Build.VERSION.SDK_INT >= 30 ? 16 : 6);
    }

    public final void c(s.a aVar) {
        if (this.f1134n != 0) {
            return;
        }
        this.f1135o = aVar;
        f0 f0VarF = f();
        f0 f0Var = f0.f1036a;
        if (f0VarF == f0Var) {
            ViewParent parent = getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this);
            }
            s.a aVar2 = this.f1135o;
            this.f1135o = null;
            if (aVar2 != null) {
                aVar2.a();
                return;
            }
            return;
        }
        this.f1134n = SystemClock.uptimeMillis();
        a.i1 i1Var = new a.i1(18);
        p0 p0Var = this.f1125d;
        p0Var.getClass();
        if (p0Var.d() == f0Var) {
            p0Var.f1239h = true;
            p0Var.invalidate();
        } else {
            p0Var.f1240i = i1Var;
            p0Var.f1238g = SystemClock.uptimeMillis();
            p0Var.invalidate();
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02da  */
    /* JADX WARN: Code duplicated, block: B:106:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:111:0x031c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0320  */
    /* JADX WARN: Code duplicated, block: B:116:0x032c  */
    /* JADX WARN: Code duplicated, block: B:124:0x034c  */
    /* JADX WARN: Code duplicated, block: B:126:0x034f  */
    /* JADX WARN: Code duplicated, block: B:128:0x035b  */
    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    /* JADX WARN: Code duplicated, block: B:132:0x0364  */
    /* JADX WARN: Code duplicated, block: B:134:0x036f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0383  */
    /* JADX WARN: Code duplicated, block: B:142:0x0394  */
    /* JADX WARN: Code duplicated, block: B:143:0x0398  */
    /* JADX WARN: Code duplicated, block: B:147:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:14:0x004a  */
    /* JADX WARN: Code duplicated, block: B:150:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:170:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:173:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:175:0x0407  */
    /* JADX WARN: Code duplicated, block: B:177:0x040b  */
    /* JADX WARN: Code duplicated, block: B:178:0x040f  */
    /* JADX WARN: Code duplicated, block: B:197:0x044e  */
    /* JADX WARN: Code duplicated, block: B:208:0x046e  */
    /* JADX WARN: Code duplicated, block: B:211:0x047c  */
    /* JADX WARN: Code duplicated, block: B:212:0x048a  */
    /* JADX WARN: Code duplicated, block: B:217:0x0496  */
    /* JADX WARN: Code duplicated, block: B:242:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:243:0x0501  */
    /* JADX WARN: Code duplicated, block: B:259:0x057c  */
    /* JADX WARN: Code duplicated, block: B:267:0x035c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:45:0x0102  */
    /* JADX WARN: Code duplicated, block: B:47:0x0108  */
    /* JADX WARN: Code duplicated, block: B:49:0x0114  */
    /* JADX WARN: Code duplicated, block: B:52:0x013f  */
    /* JADX WARN: Code duplicated, block: B:58:0x015d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0164  */
    /* JADX WARN: Code duplicated, block: B:63:0x0171  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c9  */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float fH;
        boolean z;
        long j2;
        g3 g3Var;
        RectF rectF;
        boolean z2;
        float f2;
        RectF rectF2;
        float f3;
        boolean z3;
        float f4;
        boolean z4;
        Path path;
        Path.Direction direction;
        float f5;
        f0 f0Var;
        boolean z5;
        float f6;
        float f7;
        View view;
        float f8;
        long j3;
        float fC;
        float f9;
        boolean z6;
        p0 p0Var;
        n2 n2Var;
        long j4;
        long j5;
        long j6;
        float f10;
        int i2;
        long j7;
        int i3;
        int i4;
        k0 k0Var;
        k0 k0Var2;
        int iO;
        boolean z7;
        float f11;
        k0 k0VarV;
        long j8;
        float fH2;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        s.a aVar;
        long j9;
        boolean z8;
        float f18;
        RectF rectF3;
        float fH3;
        s.a aVar2;
        List list;
        float fH4;
        t.e.e(canvas, "canvas");
        long jUptimeMillis = SystemClock.uptimeMillis();
        f0 f0VarF = f();
        long j10 = this.l;
        if (j10 != 0) {
            fH = b.b.h((jUptimeMillis - j10) / 250.0f, 0.0f, 1.0f);
            if (fH >= 1.0f) {
                this.l = 0L;
            } else {
                z = true;
            }
            j2 = this.f1134n;
            if (j2 != 0) {
                fH4 = b.b.h((jUptimeMillis - j2) / 200.0f, 0.0f, 1.0f);
                fH *= 1.0f - fH4;
                if (fH4 >= 1.0f) {
                    post(new d3(this, 1));
                    return;
                }
                z = true;
            }
            g3Var = this.f1132k;
            rectF = this.J;
            if (g3Var != null || (aVar2 = g3Var.f1064a) == null || (list = (List) aVar2.a()) == null || !i(list, rectF)) {
                z2 = false;
            } else {
                z2 = true;
            }
            f2 = this.f1124c;
            rectF2 = this.D;
            if (z2) {
                j9 = this.H;
                if (j9 != 0) {
                    fH3 = b.b.h((jUptimeMillis - j9) / 350.0f, 0.0f, 1.0f);
                    float interpolation = b3.f965a.getInterpolation(fH3);
                    f4 = 1.0f;
                    RectF rectF4 = this.E;
                    z4 = true;
                    float f19 = rectF4.left;
                    float f20 = ((rectF.left - f19) * interpolation) + f19;
                    float f21 = rectF4.top;
                    f3 = fH;
                    float f22 = ((rectF.top - f21) * interpolation) + f21;
                    float f23 = rectF4.right;
                    float f24 = ((rectF.right - f23) * interpolation) + f23;
                    float f25 = rectF4.bottom;
                    rectF2.set(f20, f22, f24, ((rectF.bottom - f25) * interpolation) + f25);
                    if (fH3 >= 1.0f) {
                        this.H = 0L;
                    } else {
                        z8 = true;
                    }
                    f18 = 6.0f * f2;
                    if (this.G) {
                        rectF3 = this.F;
                        if (Math.abs(rectF3.top - rectF.top) <= f18 || Math.abs(rectF3.left - rectF.left) > f18 || Math.abs(rectF3.bottom - rectF.bottom) > f18) {
                            requestLayout();
                        }
                    } else {
                        requestLayout();
                    }
                    z3 = z8;
                } else {
                    f3 = fH;
                    f4 = 1.0f;
                    z4 = true;
                    rectF2.set(rectF);
                }
                z8 = z;
                f18 = 6.0f * f2;
                if (this.G) {
                    rectF3 = this.F;
                    if (Math.abs(rectF3.top - rectF.top) <= f18) {
                        requestLayout();
                    } else {
                        requestLayout();
                    }
                } else {
                    requestLayout();
                }
                z3 = z8;
            } else {
                f3 = fH;
                z3 = z;
                f4 = 1.0f;
                z4 = true;
                if (this.G) {
                    requestLayout();
                }
            }
            path = this.M;
            path.reset();
            float width = getWidth();
            float height = getHeight();
            direction = Path.Direction.CW;
            path.addRect(0.0f, 0.0f, width, height, direction);
            f5 = f2 * 16.0f;
            if (z2) {
                path.addRoundRect(rectF2, f5, f5, direction);
            }
            Paint paint = this.N;
            paint.setAlpha((int) (183.6f * f3));
            canvas.drawPath(path, paint);
            f0Var = f0.f1038c;
            if (f0VarF == f0Var || !c3.a()) {
                z5 = false;
            } else {
                z5 = z4;
            }
            if (z2) {
                Paint paint2 = this.O;
                paint2.setAlpha((int) (f3 * 255.0f));
                canvas.drawRoundRect(rectF2, f5, f5, paint2);
                if (z5) {
                    float f26 = (jUptimeMillis % 1200) / 1200.0f;
                    float interpolation2 = b3.f967c.getInterpolation(f26) * 12.0f * f2;
                    Paint paint3 = this.P;
                    paint3.setAlpha((int) ((f4 - f26) * 204.0f * f3));
                    float f27 = f5 + interpolation2;
                    float f28 = f3;
                    f7 = f2;
                    f6 = f28;
                    canvas.drawRoundRect(rectF2.left - interpolation2, rectF2.top - interpolation2, rectF2.right + interpolation2, rectF2.bottom + interpolation2, f27, f27, paint3);
                } else {
                    f6 = f3;
                    f7 = f2;
                }
            } else {
                f6 = f3;
                f7 = f2;
            }
            if (g3Var != 0 || (aVar = g3Var.f1065b) == null) {
                view = null;
            } else {
                view = (View) aVar.a();
            }
            if (g3Var == 0 && g3Var.f1066c && view != null) {
                RectF rectF5 = this.K;
                if (j(view, rectF5) && this.f1134n == 0) {
                    float fCenterX = rectF5.centerX();
                    float fCenterY = rectF5.centerY();
                    float f29 = 13.0f * f7;
                    f8 = 120.0f;
                    Paint paint4 = this.R;
                    Paint paint5 = this.Q;
                    if (z5) {
                        float f30 = jUptimeMillis % 1400;
                        if (f30 < 350.0f) {
                            f12 = f30;
                            float interpolation3 = b3.f965a.getInterpolation(f12 / 350.0f);
                            float f31 = (f4 - interpolation3) * 28.0f * f7;
                            fCenterX = f31 + fCenterX;
                            f15 = interpolation3;
                            f14 = f31 + fCenterY;
                            f13 = f29;
                            f16 = f4;
                        } else {
                            f12 = f30;
                            if (f12 < 450.0f) {
                                f17 = f4 - (((f12 - 350.0f) / 100.0f) * 0.12f);
                            } else if (f12 < 570.0f) {
                                f17 = 0.88f + (((f12 - 450.0f) / 120.0f) * 0.12f);
                            } else {
                                f13 = f29;
                                if (f12 > 1100.0f) {
                                    f15 = (1400 - f12) / 300.0f;
                                    f16 = f4;
                                    f14 = fCenterY;
                                } else {
                                    fCenterX = fCenterX;
                                    f14 = fCenterY;
                                    f15 = f4;
                                    f16 = f15;
                                }
                            }
                            f16 = f17;
                            f13 = f29;
                            f15 = f4;
                            f14 = fCenterY;
                        }
                        if (f12 >= 450.0f && f12 < 850.0f) {
                            float f32 = (f12 - 450.0f) / 400.0f;
                            Paint paint6 = this.S;
                            paint6.setAlpha((int) ((f4 - f32) * 204.0f * f6));
                            canvas.drawCircle(fCenterX, fCenterY, (b3.f967c.getInterpolation(f32) * 22.0f * f7) + f13, paint6);
                        }
                        paint5.setAlpha((int) (f15 * 235.0f * f6));
                        paint4.setAlpha((int) (f15 * 255.0f * f6));
                        float f33 = f13 * f16;
                        canvas.drawCircle(fCenterX, f14, f33, paint5);
                        canvas.drawCircle(fCenterX, f14, f33, paint4);
                    } else {
                        paint5.setAlpha((int) (f6 * 235.0f));
                        paint4.setAlpha((int) (f6 * 255.0f));
                        canvas.drawCircle(fCenterX, fCenterY, f29, paint5);
                        canvas.drawCircle(fCenterX, fCenterY, f29, paint4);
                        z5 = z5;
                        rectF2 = rectF2;
                    }
                } else {
                    z5 = z5;
                    rectF2 = rectF2;
                    f8 = 120.0f;
                }
            } else {
                z5 = z5;
                rectF2 = rectF2;
                f8 = 120.0f;
            }
            j3 = this.f1133m;
            if (j3 != 0) {
                j8 = jUptimeMillis - j3;
                float f34 = j8;
                fC = 0.85f + (b.b.C(f34 / 1000.0f, 800.0f, 0.6f) * 0.15f);
                fH2 = b.b.h(f34 / f8, 0.0f, f4) * f6;
                if (j8 > b3.f968d || t()) {
                    f9 = fH2;
                    z3 = z4;
                } else {
                    this.f1133m = 0L;
                    f9 = fH2;
                }
            } else {
                fC = f4;
                f9 = f6;
            }
            if (t()) {
                int i5 = (int) ((jUptimeMillis - this.f1133m) - 160);
                i3 = this.r;
                while (i3 < this.f1136p.length() && this.q[i3] <= i5) {
                    i3++;
                }
                i4 = this.r;
                if (i3 != i4) {
                    k0Var = null;
                    while (i4 < i3) {
                        k0VarV = v(this.f1136p.charAt(i4));
                        if (k0VarV != null) {
                            k0Var = k0VarV;
                        }
                        i4++;
                    }
                    setRevealed(i3);
                    if (k0Var != null) {
                        k0Var2 = k0Var;
                        if (jUptimeMillis - this.g0 >= 55) {
                            this.g0 = jUptimeMillis;
                            iO = y.i.o(this.f1136p, '?', i3, 4);
                            if (i3 <= iO || iO > i3 + 24) {
                                z7 = false;
                            } else {
                                z7 = z4;
                            }
                            float fNextFloat = (this.f0.nextFloat() * 0.11f) + 0.95f;
                            if (z7) {
                                f11 = 0.06f;
                            } else {
                                f11 = 0.0f;
                            }
                            float f35 = fNextFloat + f11;
                            SoundPool soundPool = l0.f1167a;
                            Context context = getContext();
                            t.e.d(context, "getContext(...)");
                            l0.c(context, k0Var2, f35);
                        }
                    }
                    if (!t()) {
                        u();
                    }
                }
            }
            if (t()) {
                z3 = z4;
            }
            if (t() || f() != f0Var) {
                z6 = z4;
            } else {
                int i6 = this.r;
                boolean z9 = v(i6 > 0 ? this.f1136p.charAt(i6 + (-1)) : ' ') != null ? z4 : false;
                if (z9 != this.h0 && jUptimeMillis - this.i0 >= 60) {
                    this.h0 = z9;
                    this.i0 = jUptimeMillis;
                }
                z6 = this.h0;
            }
            p0Var = this.f1125d;
            p0Var.setMouthOpen(z6);
            if (this.f1139u) {
                j7 = this.f1140v;
                if (j7 != 0) {
                    if (jUptimeMillis >= j7) {
                        o();
                    } else {
                        z3 = z4;
                    }
                }
            }
            if (g3Var != 0 || !g3Var.f1066c || g3Var.f1069f != null || e() || t() || this.f1139u) {
                this.A = 0L;
            } else {
                if (this.A == 0) {
                    this.A = jUptimeMillis;
                }
                if (jUptimeMillis - this.A >= 1700) {
                    this.A = 0L;
                    post(new d3(this, 2));
                } else {
                    z3 = z4;
                }
            }
            n2Var = this.z;
            if (n2Var != null && !t() && !this.f1139u && e()) {
                if (this.C == 0) {
                    this.C = jUptimeMillis;
                }
                if (jUptimeMillis - this.C >= this.B) {
                    this.z = null;
                    post(new m0(n2Var, z4 ? 1 : 0));
                } else {
                    z3 = true;
                }
            }
            if (!t() || this.f1139u) {
                j4 = jUptimeMillis;
                j5 = 0;
                this.e0 = 0L;
            } else {
                j5 = 0;
                if (this.e0 == 0) {
                    j4 = jUptimeMillis;
                    this.e0 = j4;
                } else {
                    j4 = jUptimeMillis;
                }
            }
            if (g3Var != 0 && g3Var.f1066c && g3Var.f1069f == null && z2 && this.f1134n == j5 && z5 && e()) {
                j6 = this.e0;
                if (j6 != j5 && j4 - Math.max(this.c0, j6) > 4500 && j4 - this.d0 > 5000) {
                    this.d0 = j4;
                    if (rectF2.centerX() >= (p0Var.getWidth() / 2.0f) + p0Var.getLeft()) {
                        f10 = 1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (p0Var.d() == f0Var && !p0Var.f1239h && p0Var.f1243m == 0) {
                        p0Var.f1244n = 0.0f;
                        p0Var.f1245o = 0.0f;
                        p0Var.f1246p = true;
                        p0Var.q = p0Var.z * 16.0f;
                        p0Var.r = 7.0f * f10;
                        p0Var.f1243m = SystemClock.uptimeMillis();
                        p0Var.f1247s = false;
                        p0Var.c(f10 * 0.9f);
                        p0Var.invalidate();
                    }
                    i2 = this.f1143y;
                    this.f1143y = i2 + 1;
                    if (i2 % 3 == 0 && !this.f1139u) {
                        String string = getContext().getString(R.string.tut_attention);
                        t.e.d(string, "getString(...)");
                        p(string, 1400L, null);
                    }
                }
            }
            LinearLayout linearLayout = this.f1130i;
            linearLayout.setScaleX(fC);
            linearLayout.setScaleY(fC);
            linearLayout.setAlpha(f9);
            this.f1131j.setAlpha(f6);
            p0Var.setAlpha(f6);
            super.dispatchDraw(canvas);
            if (isShown()) {
                if (!z3 || z5) {
                    postInvalidateOnAnimation();
                }
                return;
            }
        }
        fH = 1.0f;
        z = false;
        j2 = this.f1134n;
        if (j2 != 0) {
            fH4 = b.b.h((jUptimeMillis - j2) / 200.0f, 0.0f, 1.0f);
            fH *= 1.0f - fH4;
            if (fH4 >= 1.0f) {
                post(new d3(this, 1));
                return;
            }
            z = true;
        }
        g3Var = this.f1132k;
        rectF = this.J;
        if (g3Var != null) {
            z2 = false;
        } else {
            z2 = false;
        }
        f2 = this.f1124c;
        rectF2 = this.D;
        if (z2) {
            j9 = this.H;
            if (j9 != 0) {
                fH3 = b.b.h((jUptimeMillis - j9) / 350.0f, 0.0f, 1.0f);
                float interpolation4 = b3.f965a.getInterpolation(fH3);
                f4 = 1.0f;
                RectF rectF6 = this.E;
                z4 = true;
                float f110 = rectF6.left;
                float f210 = ((rectF.left - f110) * interpolation4) + f110;
                float f211 = rectF6.top;
                f3 = fH;
                float f212 = ((rectF.top - f211) * interpolation4) + f211;
                float f213 = rectF6.right;
                float f214 = ((rectF.right - f213) * interpolation4) + f213;
                float f215 = rectF6.bottom;
                rectF2.set(f210, f212, f214, ((rectF.bottom - f215) * interpolation4) + f215);
                if (fH3 >= 1.0f) {
                    this.H = 0L;
                } else {
                    z8 = true;
                }
                f18 = 6.0f * f2;
                if (this.G) {
                    rectF3 = this.F;
                    if (Math.abs(rectF3.top - rectF.top) <= f18) {
                        requestLayout();
                    } else {
                        requestLayout();
                    }
                } else {
                    requestLayout();
                }
                z3 = z8;
            } else {
                f3 = fH;
                f4 = 1.0f;
                z4 = true;
                rectF2.set(rectF);
            }
            z8 = z;
            f18 = 6.0f * f2;
            if (this.G) {
                rectF3 = this.F;
                if (Math.abs(rectF3.top - rectF.top) <= f18) {
                    requestLayout();
                } else {
                    requestLayout();
                }
            } else {
                requestLayout();
            }
            z3 = z8;
        } else {
            f3 = fH;
            z3 = z;
            f4 = 1.0f;
            z4 = true;
            if (this.G) {
                requestLayout();
            }
        }
        path = this.M;
        path.reset();
        float width2 = getWidth();
        float height2 = getHeight();
        direction = Path.Direction.CW;
        path.addRect(0.0f, 0.0f, width2, height2, direction);
        f5 = f2 * 16.0f;
        if (z2) {
            path.addRoundRect(rectF2, f5, f5, direction);
        }
        Paint paint7 = this.N;
        paint7.setAlpha((int) (183.6f * f3));
        canvas.drawPath(path, paint7);
        f0Var = f0.f1038c;
        if (f0VarF == f0Var) {
            z5 = false;
        } else {
            z5 = false;
        }
        if (z2) {
            Paint paint8 = this.O;
            paint8.setAlpha((int) (f3 * 255.0f));
            canvas.drawRoundRect(rectF2, f5, f5, paint8);
            if (z5) {
                float f216 = (jUptimeMillis % 1200) / 1200.0f;
                float interpolation5 = b3.f967c.getInterpolation(f216) * 12.0f * f2;
                Paint paint9 = this.P;
                paint9.setAlpha((int) ((f4 - f216) * 204.0f * f3));
                float f217 = f5 + interpolation5;
                float f218 = f3;
                f7 = f2;
                f6 = f218;
                canvas.drawRoundRect(rectF2.left - interpolation5, rectF2.top - interpolation5, rectF2.right + interpolation5, rectF2.bottom + interpolation5, f217, f217, paint9);
            } else {
                f6 = f3;
                f7 = f2;
            }
        } else {
            f6 = f3;
            f7 = f2;
        }
        if (g3Var != 0) {
            view = null;
        } else {
            view = null;
        }
        if (g3Var == 0) {
            z5 = z5;
            rectF2 = rectF2;
            f8 = 120.0f;
        } else {
            z5 = z5;
            rectF2 = rectF2;
            f8 = 120.0f;
        }
        j3 = this.f1133m;
        if (j3 != 0) {
            j8 = jUptimeMillis - j3;
            float f36 = j8;
            fC = 0.85f + (b.b.C(f36 / 1000.0f, 800.0f, 0.6f) * 0.15f);
            fH2 = b.b.h(f36 / f8, 0.0f, f4) * f6;
            if (j8 > b3.f968d) {
                f9 = fH2;
                z3 = z4;
            } else {
                f9 = fH2;
                z3 = z4;
            }
        } else {
            fC = f4;
            f9 = f6;
        }
        if (t()) {
            int i7 = (int) ((jUptimeMillis - this.f1133m) - 160);
            i3 = this.r;
            while (i3 < this.f1136p.length()) {
                i3++;
            }
            i4 = this.r;
            if (i3 != i4) {
                k0Var = null;
                while (i4 < i3) {
                    k0VarV = v(this.f1136p.charAt(i4));
                    if (k0VarV != null) {
                        k0Var = k0VarV;
                    }
                    i4++;
                }
                setRevealed(i3);
                if (k0Var != null) {
                    k0Var2 = k0Var;
                    if (jUptimeMillis - this.g0 >= 55) {
                        this.g0 = jUptimeMillis;
                        iO = y.i.o(this.f1136p, '?', i3, 4);
                        if (i3 <= iO) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        float fNextFloat2 = (this.f0.nextFloat() * 0.11f) + 0.95f;
                        if (z7) {
                            f11 = 0.06f;
                        } else {
                            f11 = 0.0f;
                        }
                        float f37 = fNextFloat2 + f11;
                        SoundPool soundPool2 = l0.f1167a;
                        Context context2 = getContext();
                        t.e.d(context2, "getContext(...)");
                        l0.c(context2, k0Var2, f37);
                    }
                }
                if (!t()) {
                    u();
                }
            }
        }
        if (t()) {
            z3 = z4;
        }
        if (t()) {
            z6 = z4;
        } else {
            z6 = z4;
        }
        p0Var = this.f1125d;
        p0Var.setMouthOpen(z6);
        if (this.f1139u) {
            j7 = this.f1140v;
            if (j7 != 0) {
                if (jUptimeMillis >= j7) {
                    o();
                } else {
                    z3 = z4;
                }
            }
        }
        if (g3Var != 0) {
            this.A = 0L;
        } else {
            this.A = 0L;
        }
        n2Var = this.z;
        if (n2Var != null) {
            if (this.C == 0) {
                this.C = jUptimeMillis;
            }
            if (jUptimeMillis - this.C >= this.B) {
                this.z = null;
                post(new m0(n2Var, z4 ? 1 : 0));
            } else {
                z3 = true;
            }
        }
        if (t()) {
            j4 = jUptimeMillis;
            j5 = 0;
            this.e0 = 0L;
        } else {
            j4 = jUptimeMillis;
            j5 = 0;
            this.e0 = 0L;
        }
        if (g3Var != 0) {
            j6 = this.e0;
            if (j6 != j5) {
                this.d0 = j4;
                if (rectF2.centerX() >= (p0Var.getWidth() / 2.0f) + p0Var.getLeft()) {
                    f10 = 1.0f;
                } else {
                    f10 = -1.0f;
                }
                if (p0Var.d() == f0Var) {
                    p0Var.f1244n = 0.0f;
                    p0Var.f1245o = 0.0f;
                    p0Var.f1246p = true;
                    p0Var.q = p0Var.z * 16.0f;
                    p0Var.r = 7.0f * f10;
                    p0Var.f1243m = SystemClock.uptimeMillis();
                    p0Var.f1247s = false;
                    p0Var.c(f10 * 0.9f);
                    p0Var.invalidate();
                }
                i2 = this.f1143y;
                this.f1143y = i2 + 1;
                if (i2 % 3 == 0) {
                    String string2 = getContext().getString(R.string.tut_attention);
                    t.e.d(string2, "getString(...)");
                    p(string2, 1400L, null);
                }
            }
        }
        LinearLayout linearLayout2 = this.f1130i;
        linearLayout2.setScaleX(fC);
        linearLayout2.setScaleY(fC);
        linearLayout2.setAlpha(f9);
        this.f1131j.setAlpha(f6);
        p0Var.setAlpha(f6);
        super.dispatchDraw(canvas);
        if (isShown()) {
            if (z3) {
            }
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049  */
    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        g3 g3Var;
        t.e.e(motionEvent, "ev");
        if (this.f1134n == 0) {
            if (motionEvent.getActionMasked() == 0) {
                u1.b();
                c3.c();
                this.c0 = SystemClock.uptimeMillis();
                invalidate();
                if (d(this.f1130i, motionEvent.getX(), motionEvent.getY())) {
                    z = true;
                } else if (d(this.f1131j, motionEvent.getX(), motionEvent.getY())) {
                    z = true;
                } else {
                    z = false;
                }
                this.V = z;
                if (!this.I) {
                    z2 = false;
                } else if (this.D.contains(motionEvent.getX(), motionEvent.getY())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.U = !this.V && (this.T || ((g3Var = this.f1132k) != null && g3Var.f1066c && z2));
            }
            if (!this.U) {
                if (this.V) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                if (motionEvent.getActionMasked() == 1) {
                    l();
                    g3 g3Var2 = this.f1132k;
                    if (g3Var2 != null && g3Var2.f1066c && g3Var2.f1065b != null && SystemClock.uptimeMillis() - this.f1141w >= 2500) {
                        int[] iArr = {R.string.tut_nudge_1, R.string.tut_nudge_2, R.string.tut_nudge_3};
                        Context context = getContext();
                        int i2 = this.f1142x;
                        this.f1142x = i2 + 1;
                        String string = context.getString(iArr[i2 % 3]);
                        t.e.d(string, "getString(...)");
                        p(string, 1600L, null);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        List list;
        int i2 = this.f1138t;
        g3 g3Var = this.f1132k;
        return i2 >= ((g3Var == null || (list = g3Var.f1068e) == null) ? 1 : list.size()) - 1;
    }

    public final f0 f() {
        Set set = c3.f1006b;
        Context context = getContext();
        t.e.d(context, "getContext(...)");
        return c3.b(context);
    }

    public final void g(int i2, int i3, int i4) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        r(true);
        LinearLayout linearLayout = this.f1130i;
        linearLayout.measure(iMakeMeasureSpec, i3);
        TextView textView = this.f1128g;
        if (textView.getVisibility() != 0) {
            return;
        }
        int measuredHeight = linearLayout.getMeasuredHeight();
        textView.measure(i3, i3);
        Iterator it = (i4 > i2 ? j.l.F(Integer.valueOf(i2), Integer.valueOf(i4)) : b.b.q(Integer.valueOf(i2))).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            int paddingLeft = ((iIntValue - linearLayout.getPaddingLeft()) - linearLayout.getPaddingRight()) - textView.getMeasuredWidth();
            i.f fVar = g0.f1054a;
            Context context = getContext();
            t.e.d(context, "getContext(...)");
            int iC = paddingLeft - g0.c(context, 12);
            Context context2 = getContext();
            t.e.d(context2, "getContext(...)");
            if (iC >= g0.c(context2, 120)) {
                r(false);
                TextView textView2 = this.f1127f;
                textView2.setMaxWidth(iC);
                linearLayout.measure(View.MeasureSpec.makeMeasureSpec(iIntValue, Integer.MIN_VALUE), i3);
                if (textView2.getLineCount() <= 2 && linearLayout.getMeasuredHeight() < measuredHeight) {
                    return;
                }
            }
        }
        r(true);
        linearLayout.measure(iMakeMeasureSpec, i3);
    }

    public final s.a getContentBottom() {
        return this.f1123b;
    }

    public final s.a getOnSkip() {
        return this.f1122a;
    }

    public final void h(int i2, int i3, int i4) {
        int iMin;
        i.f fVar = g0.f1054a;
        Context context = getContext();
        t.e.d(context, "getContext(...)");
        int iC = i2 - (g0.c(context, 16) * 2);
        Context context2 = getContext();
        t.e.d(context2, "getContext(...)");
        int iMin2 = Math.min(iC, g0.c(context2, 340));
        Context context3 = getContext();
        t.e.d(context3, "getContext(...)");
        if (i3 < g0.c(context3, 480)) {
            Context context4 = getContext();
            t.e.d(context4, "getContext(...)");
            int iC2 = i2 - (g0.c(context4, 16) * 2);
            Context context5 = getContext();
            t.e.d(context5, "getContext(...)");
            iMin = Math.min(iC2, g0.c(context5, 560));
        } else {
            iMin = 0;
        }
        g(iMin2, i4, iMin);
    }

    public final boolean i(List list, RectF rectF) {
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            View view = (View) it.next();
            RectF rectF2 = this.k0;
            if (j(view, rectF2)) {
                if (z) {
                    rectF.union(rectF2);
                } else {
                    rectF.set(rectF2);
                }
                z = true;
            }
        }
        if (z) {
            g3 g3Var = this.f1132k;
            if (g3Var == null || g3Var.f1070g) {
                Float f2 = (Float) this.f1123b.a();
                if (f2 != null) {
                    float fFloatValue = f2.floatValue();
                    if (rectF.bottom > fFloatValue) {
                        rectF.bottom = fFloatValue;
                    }
                }
                float height = getHeight() * 0.45f;
                if (height > 0.0f && rectF.height() > height) {
                    rectF.bottom = rectF.top + height;
                }
            }
            if (rectF.height() > 0.0f) {
                float f3 = this.f1124c;
                float f4 = -(8.0f * f3);
                rectF.inset(f4, f4);
                float f5 = f3 * 48.0f;
                if (rectF.width() < f5) {
                    rectF.inset((-(f5 - rectF.width())) / 2.0f, 0.0f);
                }
                if (rectF.height() < f5) {
                    rectF.inset(0.0f, (-(f5 - rectF.height())) / 2.0f);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean j(View view, RectF rectF) {
        if (!view.isAttachedToWindow() || !view.isShown() || view.getWidth() == 0) {
            return false;
        }
        Rect rect = this.j0;
        if (!view.getGlobalVisibleRect(rect)) {
            return false;
        }
        int[] iArr = this.L;
        getLocationInWindow(iArr);
        rectF.set(rect);
        rectF.offset(-iArr[0], -iArr[1]);
        return true;
    }

    public final void k() {
        g3 g3Var = this.f1132k;
        if (g3Var == null || e()) {
            return;
        }
        int i2 = this.f1138t + 1;
        this.f1138t = i2;
        this.f1136p = (CharSequence) g3Var.f1068e.get(i2);
        this.f1133m = f() == f0.f1036a ? 0L : SystemClock.uptimeMillis();
        SoundPool soundPool = l0.f1167a;
        Context context = getContext();
        t.e.d(context, "getContext(...)");
        l0.c(context, k0.POP, 1.15f);
        s();
        u();
        requestLayout();
        invalidate();
    }

    public final void l() {
        p0 p0Var = this.f1125d;
        f0 f0VarD = p0Var.d();
        f0 f0Var = f0.f1036a;
        if (f0VarD != f0Var) {
            p0Var.l = SystemClock.uptimeMillis();
            p0Var.c(0.6f);
            p0Var.invalidate();
        }
        if (f() == f0Var) {
            return;
        }
        TextView textView = this.f1131j;
        textView.animate().cancel();
        textView.setRotation(0.0f);
        textView.animate().rotationBy(0.0f).setDuration(0L).withEndAction(new d3(this, 3)).start();
    }

    public final f3 m(int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f2, int i9, int i10, boolean z) {
        int i11;
        int i12;
        int i13;
        int i14;
        g3 g3Var;
        s.a aVar;
        List list;
        RectF rectF;
        RectF rectF2 = this.F;
        float f3 = i4;
        int i15 = (int) ((rectF2.top - f3) - i5);
        int i16 = (int) ((i6 - rectF2.bottom) - f3);
        boolean z2 = i15 < i8 || i16 < i8 ? !(i15 < i8 && (i16 >= i8 || i15 < i16)) : i15 >= i16;
        if (!z2) {
            i15 = i16;
        }
        int i17 = i4 + ((int) this.f1126e.f949f);
        o0 o0Var = z2 ? o0.POINT_DOWN : o0.POINT_UP;
        int i18 = i2 - (i3 * 2);
        int i19 = i7 + ((int) (i9 * f2)) + i17;
        z2 z2Var = z2.f1452e;
        Float fValueOf = null;
        if (i18 >= i19) {
            int iMin = Math.min(i9, i15);
            if ((iMin >= i10 && i15 >= Math.max(iMin, i8)) || z) {
                if (iMin < i10) {
                    iMin = 0;
                }
                int i20 = (int) (iMin * f2);
                int iMax = Math.max(iMin, i8);
                int i21 = z2 ? ((int) (rectF2.top - f3)) - iMax : (int) (rectF2.bottom + f3);
                int i22 = z2 ? (i21 + iMax) - iMin : i21;
                if (iMin <= 0) {
                    i17 = 0;
                }
                int i23 = i20 + i17 + i7;
                int iCenterX = (int) rectF2.centerX();
                if (!z || (g3Var = this.f1132k) == null || (aVar = g3Var.f1071h) == null || (list = (List) aVar.a()) == null) {
                    i17 = i17;
                    i13 = iMin;
                } else {
                    Iterator it = list.iterator();
                    boolean z3 = false;
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        i17 = i17;
                        rectF = this.l0;
                        if (!zHasNext) {
                            break;
                        }
                        View view = (View) it.next();
                        iMin = iMin;
                        RectF rectF3 = this.k0;
                        if (j(view, rectF3)) {
                            if (z3) {
                                rectF.union(rectF3);
                            } else {
                                rectF.set(rectF3);
                            }
                            z3 = true;
                        }
                    }
                    i13 = iMin;
                    if (z3) {
                        fValueOf = Float.valueOf(rectF.centerX());
                    }
                }
                boolean z4 = fValueOf == null ? i2 - iCenterX >= iCenterX : fValueOf.floatValue() < ((float) (i2 / 2));
                int i24 = i20 / 2;
                int i25 = b.b.i(z4 ? iCenterX - i24 : (i24 + iCenterX) - i23, i3, Math.max(i3, (i2 - i3) - i23));
                if (z4) {
                    i14 = (i20 / 2) + i25;
                    i25 = i25 + i20 + i17;
                } else {
                    i14 = i25 + i7 + i17 + (i20 / 2);
                }
                int i26 = i25;
                int i27 = i14;
                if (z2) {
                    i21 = (i21 + iMax) - i8;
                }
                int i28 = b.b.i(i21, i5, Math.max(i5, i6 - i8));
                if (i13 != 0) {
                    z2Var = z4 ? z2.f1450c : z2.f1451d;
                }
                return new f3(i13, i22, i27, i26, i28, z2Var, o0Var, i7, i8);
            }
        } else {
            o0 o0Var2 = o0Var;
            int iMin2 = Math.min(i9, (i15 - i8) - i17);
            if (iMin2 >= i10 || z) {
                if (iMin2 < i10) {
                    iMin2 = 0;
                }
                int i29 = ((int) (iMin2 * f2)) / 2;
                int i30 = i2 - i3;
                int i31 = b.b.i((int) rectF2.centerX(), i3 + i29, i30 - i29);
                int i32 = iMin2 > 0 ? i17 : 0;
                if (z2) {
                    i11 = ((int) (rectF2.top - f3)) - iMin2;
                    i12 = (i11 - i32) - i8;
                } else {
                    i11 = (int) (rectF2.bottom + f3);
                    i12 = i11 + iMin2 + i32;
                }
                int i33 = b.b.i(i12, i5, Math.max(i5, i6 - i8));
                int i34 = b.b.i(i31 - (i7 / 2), i3, i30 - i7);
                if (iMin2 != 0) {
                    z2Var = z2 ? z2.f1449b : z2.f1448a;
                }
                return new f3(iMin2, i11, i31, i34, i33, z2Var, o0Var2, i7, i8);
            }
        }
        return null;
    }

    public final void n() {
        g3 g3Var = this.f1132k;
        if (g3Var == null || g3Var.f1069f == null) {
            return;
        }
        if (!e()) {
            k();
            return;
        }
        if (t()) {
            setRevealed(this.f1136p.length());
        }
        b();
        g3Var.f1072i.a();
    }

    public final void o() {
        g3 g3Var = this.f1132k;
        if (g3Var == null) {
            return;
        }
        this.f1139u = false;
        this.f1140v = 0L;
        List list = g3Var.f1068e;
        int i2 = this.f1138t;
        this.f1136p = (CharSequence) ((i2 < 0 || i2 >= list.size()) ? "" : list.get(i2));
        this.f1133m = 0L;
        s();
        setRevealed(this.f1136p.length());
        o0 o0Var = g3Var.f1067d;
        if (o0Var != null) {
            this.f1125d.setPose(o0Var);
        }
        u();
        requestLayout();
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0470  */
    /* JADX WARN: Code duplicated, block: B:173:0x0540  */
    /* JADX WARN: Code duplicated, block: B:176:0x0550  */
    /* JADX WARN: Code duplicated, block: B:177:0x0552  */
    /* JADX WARN: Code duplicated, block: B:191:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:199:0x05d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:201:0x05de  */
    /* JADX WARN: Code duplicated, block: B:202:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:205:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:207:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:208:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:209:0x05f9  */
    /* JADX WARN: Failed to calculate best type for var: r4v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v10 ??, new type: h.z2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v10 ??, new type: h.z2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v10 ??, new type: h.z2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v10 ??, new type: h.z2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v12 ??, new type: h.z2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v12 ??, new type: h.z2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v12 ??, new type: h.z2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v12 ??, new type: h.z2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v13 ??, new type: h.z2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v13 ??, new type: h.z2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v13 ??, new type: h.z2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v13 ??, new type: h.z2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v10 h.z2, new type: h.z2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:488)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        j3 j3Var;
        a3 a3Var;
        int i6;
        int iMin;
        int i7;
        int i8;
        int i9;
        int i10;
        o0 o0Var;
        int iMin2;
        int i11;
        int i12;
        f3 f3Var;
        o0 o0Var2;
        s.a aVar;
        List list;
        RectF rectF;
        boolean z2;
        int i13;
        p0 p0Var;
        int i14;
        int iOrdinal;
        int i15;
        Enum r4;
        g3 g3Var;
        int iOrdinal2;
        float f2;
        float fH;
        int iOrdinal3;
        float f3;
        int i16;
        int i17;
        s.a aVar2;
        List list2;
        int i18 = i4 - i2;
        int i19 = i5 - i3;
        WindowInsets rootWindowInsets = getRootWindowInsets();
        int systemWindowInsetTop = rootWindowInsets != null ? rootWindowInsets.getSystemWindowInsetTop() : 0;
        int systemWindowInsetBottom = rootWindowInsets != null ? rootWindowInsets.getSystemWindowInsetBottom() : 0;
        i.f fVar = g0.f1054a;
        Context context = getContext();
        t.e.d(context, "getContext(...)");
        int iC = g0.c(context, 16);
        Context context2 = getContext();
        t.e.d(context2, "getContext(...)");
        int iC2 = g0.c(context2, 12);
        Context context3 = getContext();
        t.e.d(context3, "getContext(...)");
        int iC3 = g0.c(context3, 8) + systemWindowInsetTop;
        int i20 = i18 - iC;
        TextView textView = this.f1131j;
        textView.layout(i20 - textView.getMeasuredWidth(), iC3, i20, textView.getMeasuredHeight() + iC3);
        int bottom = textView.getBottom();
        Context context4 = getContext();
        t.e.d(context4, "getContext(...)");
        int iC4 = bottom + g0.c(context4, 8);
        Context context5 = getContext();
        t.e.d(context5, "getContext(...)");
        int iC5 = (i19 - systemWindowInsetBottom) - g0.c(context5, 8);
        g3 g3Var2 = this.f1132k;
        RectF rectF2 = this.F;
        boolean z3 = (g3Var2 == null || (aVar2 = g3Var2.f1064a) == null || (list2 = (List) aVar2.a()) == null || !i(list2, rectF2)) ? false : true;
        this.G = z3;
        LinearLayout linearLayout = this.f1130i;
        int measuredWidth = linearLayout.getMeasuredWidth();
        int measuredHeight = linearLayout.getMeasuredHeight();
        p0 p0Var2 = this.f1125d;
        p0Var2.getClass();
        e eVar = f.f1035a;
        Context context6 = p0Var2.getContext();
        t.e.d(context6, "getContext(...)");
        Bitmap bitmapA = f.a(context6, R.drawable.guide_idle, false);
        float width = bitmapA == null ? 1.0f : bitmapA.getWidth() / bitmapA.getHeight();
        Context context7 = getContext();
        t.e.d(context7, "getContext(...)");
        int iMin3 = Math.min(g0.c(context7, 150), (int) (i19 * 0.22f));
        Context context8 = getContext();
        t.e.d(context8, "getContext(...)");
        int iC6 = g0.c(context8, 64);
        z2 z2Var = z2.f1452e;
        z2 z2Var2 = z2.f1448a;
        z2 z2Var3 = z2.f1450c;
        a3 a3Var2 = this.f1126e;
        LinearLayout linearLayout2 = linearLayout;
        if (z3) {
            j3Var = this;
            g3Var2 = g3Var2;
            z3 = z3;
            p0Var2 = p0Var2;
            width = width;
            linearLayout2 = linearLayout2;
            f3 f3VarM = j3Var.m(i18, iC, iC2, iC4, iC5, measuredWidth, measuredHeight, width, iMin3, iC6, false);
            if (f3VarM == null) {
                i6 = 2;
                float f4 = iC2;
                int i21 = ((int) (rectF2.left - f4)) - iC;
                int i22 = i20 - ((int) (rectF2.right + f4));
                boolean z4 = i22 >= i21;
                int iMax = Math.max(i21, i22);
                int i23 = ((int) a3Var2.f949f) + iC2;
                int i24 = iC5 - iC4;
                o0 o0Var3 = o0.POINT_RIGHT;
                o0 o0Var4 = o0.POINT_LEFT;
                f3 f3Var2 = null;
                if (measuredHeight <= i24 && (iMin2 = Math.min(iMin3, Math.min(i24, (int) (((iMax - measuredWidth) - i23) / width)))) >= iC6) {
                    i11 = iC2;
                    int i25 = (int) (iMin2 * width);
                    int iMax2 = Math.max(iMin2, measuredHeight) / 2;
                    int i26 = iC4 + iMax2;
                    i12 = iC5;
                    int i27 = b.b.i((int) rectF2.centerY(), i26, Math.max(i26, i12 - iMax2));
                    if (z4) {
                        int i28 = (int) (rectF2.right + f4);
                        f3Var = new f3(iMin2, i27 - (iMin2 / 2), (i25 / 2) + i28, i28 + i25 + i23, i27 - (measuredHeight / 2), z2Var3, o0Var4, measuredWidth, measuredHeight);
                        o0Var2 = o0Var3;
                    } else {
                        int i29 = (int) (rectF2.left - f4);
                        o0Var2 = o0Var3;
                        f3Var = new f3(iMin2, i27 - (iMin2 / 2), i29 - (i25 / 2), ((i29 - i25) - i23) - measuredWidth, i27 - (measuredHeight / 2), z2.f1451d, o0Var2, measuredWidth, measuredHeight);
                    }
                } else {
                    i11 = iC2;
                    i12 = iC5;
                    o0Var2 = o0Var3;
                    f3Var = null;
                }
                if (f3Var == null) {
                    int i30 = (int) (rectF2.right + f4);
                    int i31 = i20 - i30;
                    int i32 = ((int) (rectF2.left - f4)) - iC;
                    boolean z5 = i31 >= i32;
                    int iMax3 = Math.max(i32, i31);
                    Context context9 = j3Var.getContext();
                    t.e.d(context9, "getContext(...)");
                    if (iMax3 < g0.c(context9, 140)) {
                        f3VarM = null;
                    } else {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        Context context10 = j3Var.getContext();
                        t.e.d(context10, "getContext(...)");
                        j3Var.g(Math.min(iMax3, g0.c(context10, 340)), iMakeMeasureSpec, 0);
                        int measuredWidth2 = linearLayout2.getMeasuredWidth();
                        int measuredHeight2 = linearLayout2.getMeasuredHeight();
                        int i33 = i11 + ((int) a3Var2.f949f);
                        int iMin4 = Math.min(iMin3, (i24 - measuredHeight2) - i33);
                        if (iMin4 < iC6) {
                            j3Var.h(i18, j3Var.getHeight(), iMakeMeasureSpec);
                            f3VarM = null;
                        } else {
                            int i34 = iMin4 + i33 + measuredHeight2;
                            int i35 = b.b.i(((int) rectF2.centerY()) - (i34 / 2), iC4, Math.max(iC4, i12 - i34));
                            int i36 = z5 ? i30 : iC;
                            int i37 = (iMax3 / 2) + i36;
                            f3VarM = new f3(iMin4, i35, i37, b.b.i(i37 - (measuredWidth2 / 2), i36, Math.max(i36, (iMax3 + i36) - measuredWidth2)), i35 + iMin4 + i33, z2Var2, z5 ? o0Var4 : o0Var2, measuredWidth2, measuredHeight2);
                        }
                    }
                    if (f3VarM == null) {
                        a3Var = a3Var2;
                        int i38 = i12;
                        f3 f3VarM2 = j3Var.m(i18, iC, i11, iC4, i38, measuredWidth, measuredHeight, width, iMin3, iC6, true);
                        t.e.b(f3VarM2);
                        g3 g3Var3 = j3Var.f1132k;
                        if (g3Var3 != null && (aVar = g3Var3.f1071h) != null && (list = (List) aVar.a()) != null) {
                            Iterator it = list.iterator();
                            boolean z6 = false;
                            while (true) {
                                boolean zHasNext = it.hasNext();
                                rectF = j3Var.l0;
                                if (!zHasNext) {
                                    break;
                                }
                                View view = (View) it.next();
                                RectF rectF3 = j3Var.k0;
                                if (j3Var.j(view, rectF3)) {
                                    if (z6) {
                                        rectF.union(rectF3);
                                    } else {
                                        rectF.set(rectF3);
                                    }
                                    z6 = true;
                                }
                            }
                            if (z6) {
                                float f5 = -f4;
                                rectF.inset(f5, f5);
                                int i39 = f3VarM2.f1046d;
                                int i40 = f3VarM2.f1047e;
                                float f6 = i39 + f3VarM2.f1050h;
                                float f7 = f3VarM2.f1051i + i40;
                                RectF rectF4 = j3Var.m0;
                                rectF4.set(i39, i40, f6, f7);
                                if (RectF.intersects(rectF4, rectF)) {
                                    int i41 = ((int) rectF.left) - iC;
                                    int i42 = i20 - ((int) rectF.right);
                                    boolean z7 = i41 >= i42;
                                    int iMax4 = Math.max(i41, i42);
                                    i.f fVar2 = g0.f1054a;
                                    Context context11 = j3Var.getContext();
                                    t.e.d(context11, "getContext(...)");
                                    if (iMax4 >= g0.c(context11, 140)) {
                                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                                        Context context12 = j3Var.getContext();
                                        t.e.d(context12, "getContext(...)");
                                        j3Var.g(Math.min(iMax4, g0.c(context12, 340)), iMakeMeasureSpec2, 0);
                                        int measuredWidth3 = linearLayout2.getMeasuredWidth();
                                        int measuredHeight3 = linearLayout2.getMeasuredHeight();
                                        if (measuredHeight3 > i24) {
                                            j3Var.h(i18, j3Var.getHeight(), iMakeMeasureSpec2);
                                        } else {
                                            f3Var2 = new f3(0, f3VarM2.f1044b, f3VarM2.f1045c, z7 ? iC : i20 - measuredWidth3, b.b.i(i40, iC4, Math.max(iC4, i38 - measuredHeight3)), z2Var, f3VarM2.f1049g, measuredWidth3, measuredHeight3);
                                        }
                                    }
                                }
                            }
                        }
                        f3VarM = f3Var2 == null ? f3VarM2 : f3Var2;
                    } else {
                        a3Var = a3Var2;
                    }
                } else {
                    a3Var = a3Var2;
                    f3VarM = f3Var;
                }
            } else {
                a3Var = a3Var2;
                i6 = 2;
            }
            iMin = f3VarM.f1043a;
            i7 = f3VarM.f1044b;
            i8 = f3VarM.f1045c;
            i9 = f3VarM.f1046d;
            i10 = f3VarM.f1047e;
            z2 z2Var4 = f3VarM.f1048f;
            o0Var = f3VarM.f1049g;
            measuredWidth = f3VarM.f1050h;
            measuredHeight = f3VarM.f1051i;
        } else {
            int i43 = iC5 - iC4;
            int i44 = ((int) a3Var2.f949f) + iC2;
            int iMin5 = Math.min(iMin3, (i43 - measuredHeight) - iC2);
            iMin = Math.min(iMin3, i43);
            o0Var = o0.IDLE;
            if (iMin5 >= iC6 || iMin < iC6) {
                i16 = 2;
            } else {
                i16 = 2;
                int i45 = (int) (iMin * width);
                if (i18 - (iC * 2) >= measuredWidth + i44 + i45) {
                    int i46 = (i18 - ((i45 + i44) + measuredWidth)) / 2;
                    int i47 = (i43 / 2) + iC4;
                    i8 = (i45 / 2) + i46;
                    i7 = i47 - (iMin / 2);
                    i17 = i46 + i45 + i44;
                    i10 = b.b.i(i47 - (measuredHeight / 2), iC4, Math.max(iC4, iC5 - measuredHeight));
                    i6 = 2;
                }
                i9 = i17;
                a3Var = a3Var2;
                j3Var = this;
            }
            if (iMin5 < iC6) {
                iMin5 = 0;
            }
            int i48 = (int) ((i43 - (((iMin5 > 0 ? i44 : 0) + iMin5) + measuredHeight)) * 0.42f);
            if (i48 < 0) {
                i48 = 0;
            }
            i7 = iC4 + i48;
            i8 = i18 / 2;
            i10 = i7 + (iMin5 > 0 ? iMin5 + i44 : 0);
            i17 = (i18 - measuredWidth) / 2;
            if (iMin5 > 0) {
                z2Var = z2Var2;
            }
            iMin = iMin5;
            i6 = i16;
            i9 = i17;
            a3Var = a3Var2;
            j3Var = this;
        }
        float f8 = iMin;
        int i49 = (int) (width * f8);
        int i50 = i7 + iMin;
        int iAbs = Math.abs(i8 - j3Var.W);
        i.f fVar3 = g0.f1054a;
        Context context13 = j3Var.getContext();
        t.e.d(context13, "getContext(...)");
        if (iAbs <= g0.c(context13, 8)) {
            int iAbs2 = Math.abs(i50 - j3Var.a0);
            Context context14 = j3Var.getContext();
            t.e.d(context14, "getContext(...)");
            if (iAbs2 > g0.c(context14, 8)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = true;
        }
        if (iMin <= 0 || j3Var.W < 0 || p0Var2.getVisibility() != 0 || !z2) {
            i13 = iMin;
            p0Var = p0Var2;
        } else {
            float f9 = j3Var.W - i8;
            float f10 = j3Var.a0 - i50;
            boolean z8 = j3Var.b0;
            i13 = iMin;
            if (p0Var2.d() != f0.f1036a) {
                p0Var = p0Var2;
                if (!p0Var.f1239h) {
                    o0Var = o0Var;
                    measuredWidth = measuredWidth;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    measuredHeight = measuredHeight;
                    f8 = f8;
                    if (p0Var.f1243m != 0) {
                        i.c cVarE = p0Var.e(jUptimeMillis);
                        float fFloatValue = ((Number) cVarE.f1454a).floatValue();
                        float fFloatValue2 = ((Number) cVarE.f1455b).floatValue();
                        p0Var.f1244n = f9 + fFloatValue;
                        p0Var.f1245o = f10 + fFloatValue2;
                    } else {
                        p0Var.f1244n = f9;
                        p0Var.f1245o = f10;
                    }
                    boolean z9 = z8 && p0Var.d() == f0.f1038c;
                    p0Var.f1246p = z9;
                    p0Var.q = z9 ? Math.max(p0Var.z * 26.0f, ((float) Math.hypot(p0Var.f1244n, p0Var.f1245o)) * 0.22f) : 0.0f;
                    p0Var.r = 0.0f;
                    p0Var.f1243m = jUptimeMillis;
                    p0Var.f1247s = false;
                    if (p0Var.f1246p) {
                        p0Var.c(p0Var.f1244n > 0.0f ? 1.2f : -1.2f);
                    }
                    p0Var.invalidate();
                }
                j3Var.b0 = false;
                if (i13 > 0) {
                    j3Var.W = i8;
                    j3Var.a0 = i50;
                }
                int i51 = i8 - (i49 / 2);
                p0Var.layout(i51, i7, i51 + i49, i50);
                if (i13 > 0) {
                    i14 = 0;
                } else {
                    i14 = 4;
                }
                p0Var.setVisibility(i14);
                LinearLayout linearLayout3 = linearLayout2;
                linearLayout3.layout(i9, i10, i9 + measuredWidth, i10 + measuredHeight);
                iOrdinal = r4.ordinal();
                if (iOrdinal != 0 || iOrdinal == 1) {
                    a3 a3Var3 = a3Var;
                    i15 = measuredHeight;
                    z2 z2Var5 = r4;
                    a3Var3.f950g = z2Var5;
                    a3Var3.f951h = i8 - i9;
                    a3Var3.a();
                    a3Var3.invalidateSelf();
                    r4 = z2Var5;
                } else if (iOrdinal == i6 || iOrdinal == 3) {
                    a3 a3Var4 = a3Var;
                    z2 z2Var6 = r4;
                    i15 = measuredHeight;
                    float fH2 = b.b.h(((0.35f * f8) + i7) - i10, 0.0f, i15);
                    a3Var4.f950g = z2Var6;
                    a3Var4.f951h = fH2;
                    a3Var4.a();
                    a3Var4.invalidateSelf();
                    r4 = z2Var6;
                } else {
                    if (iOrdinal != 4) {
                        throw new i.b();
                    }
                    a3 a3Var5 = a3Var;
                    z2 z2Var7 = r4;
                    a3Var5.f950g = z2Var7;
                    a3Var5.f951h = 0.0f;
                    a3Var5.a();
                    a3Var5.invalidateSelf();
                    i15 = measuredHeight;
                    r4 = z2Var7;
                }
                g3Var = g3Var2;
                if (g3Var != null && g3Var.f1067d == null && z3) {
                    p0Var.setPose(o0Var);
                }
                iOrdinal2 = r4.ordinal();
                if (iOrdinal2 != 2) {
                    f2 = 0.0f;
                    fH = 0.0f;
                } else if (iOrdinal2 != 3) {
                    f2 = 0.0f;
                    fH = b.b.h(i8 - i9, 0.0f, measuredWidth);
                } else {
                    f2 = 0.0f;
                    fH = measuredWidth;
                }
                linearLayout3.setPivotX(fH);
                iOrdinal3 = r4.ordinal();
                if (iOrdinal3 != 0) {
                    f3 = f2;
                } else if (iOrdinal3 != 1) {
                    f3 = i15 / 2.0f;
                } else {
                    f3 = i15;
                }
                linearLayout3.setPivotY(f3);
            }
            p0Var = p0Var2;
        }
        i10 = i10;
        j3Var.b0 = false;
        if (i13 > 0) {
            j3Var.W = i8;
            j3Var.a0 = i50;
        }
        int i52 = i8 - (i49 / 2);
        p0Var.layout(i52, i7, i52 + i49, i50);
        if (i13 > 0) {
            i14 = 0;
        } else {
            i14 = 4;
        }
        p0Var.setVisibility(i14);
        LinearLayout linearLayout4 = linearLayout2;
        linearLayout4.layout(i9, i10, i9 + measuredWidth, i10 + measuredHeight);
        iOrdinal = r4.ordinal();
        if (iOrdinal != 0) {
            a3 a3Var6 = a3Var;
            i15 = measuredHeight;
            z2 z2Var8 = r4;
            a3Var6.f950g = z2Var8;
            a3Var6.f951h = i8 - i9;
            a3Var6.a();
            a3Var6.invalidateSelf();
            r4 = z2Var8;
        } else {
            a3 a3Var7 = a3Var;
            i15 = measuredHeight;
            z2 z2Var9 = r4;
            a3Var7.f950g = z2Var9;
            a3Var7.f951h = i8 - i9;
            a3Var7.a();
            a3Var7.invalidateSelf();
            r4 = z2Var9;
        }
        g3Var = g3Var2;
        if (g3Var != null) {
            p0Var.setPose(o0Var);
        }
        iOrdinal2 = r4.ordinal();
        if (iOrdinal2 != 2) {
            f2 = 0.0f;
            fH = 0.0f;
        } else if (iOrdinal2 != 3) {
            f2 = 0.0f;
            fH = b.b.h(i8 - i9, 0.0f, measuredWidth);
        } else {
            f2 = 0.0f;
            fH = measuredWidth;
        }
        linearLayout4.setPivotX(fH);
        iOrdinal3 = r4.ordinal();
        if (iOrdinal3 != 0) {
            f3 = f2;
        } else if (iOrdinal3 != 1) {
            f3 = i15 / 2.0f;
        } else {
            f3 = i15;
        }
        linearLayout4.setPivotY(f3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        setMeasuredDimension(size, size2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f1131j.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        h(size, size2, iMakeMeasureSpec);
        this.f1125d.measure(View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
    }

    public final void p(String str, long j2, o0 o0Var) {
        if (this.f1134n != 0 || this.f1132k == null) {
            return;
        }
        a.n0 n0Var = a.n0.f305a;
        Context context = getContext();
        t.e.d(context, "getContext(...)");
        n0Var.a(context, "tutorial:say=".concat(y.i.K(40, str.toString())));
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f1141w = jUptimeMillis;
        this.f1139u = true;
        this.f1136p = str;
        this.f1133m = f() != f0.f1036a ? jUptimeMillis : 0L;
        s();
        int iIntValue = 0;
        if (f() == f0.f1038c) {
            int[] iArr = this.q;
            t.e.e(iArr, "<this>");
            Integer numValueOf = iArr.length == 0 ? null : Integer.valueOf(iArr[iArr.length - 1]);
            iIntValue = (numValueOf != null ? numValueOf.intValue() : 0) + 160;
        }
        this.f1140v = jUptimeMillis + ((long) iIntValue) + j2;
        if (o0Var != null) {
            this.f1125d.setPose(o0Var);
        }
        u();
        requestLayout();
        invalidate();
    }

    public final void q(g3 g3Var) {
        List list;
        o0 o0Var = g3Var.f1067d;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z = this.f1132k == null;
        this.f1132k = g3Var;
        f0 f0Var = f0.f1036a;
        p0 p0Var = this.f1125d;
        if (z) {
            this.l = f() == f0Var ? 0L : jUptimeMillis;
            if (o0Var == null) {
                o0Var = o0.IDLE;
            }
            p0Var.getClass();
            p0.C.execute(new a.o1(o0Var, p0Var.getContext().getApplicationContext(), p0Var, 8));
            p0Var.f1232a = o0Var;
            p0Var.f1233b = null;
            p0Var.f1234c = null;
            p0Var.f1238g = 0L;
            p0Var.f1239h = false;
            p0Var.f1243m = 0L;
            p0Var.f1237f = p0Var.d() == f0Var ? 0L : SystemClock.uptimeMillis();
            p0Var.c(1.0f);
            p0Var.f1241j = SystemClock.uptimeMillis() + 2500 + ((long) p0Var.f1253y.nextInt(3500));
            p0Var.invalidate();
            SoundPool soundPool = l0.f1167a;
            Context context = getContext();
            t.e.d(context, "getContext(...)");
            l0.c(context, k0.APPEAR, 1.0f);
        } else {
            this.b0 = true;
            if (o0Var != null) {
                p0Var.setPose(o0Var);
            }
        }
        this.c0 = jUptimeMillis;
        this.f1143y = 0;
        this.f1139u = false;
        this.f1140v = 0L;
        this.z = null;
        this.f1133m = f() == f0Var ? 0L : jUptimeMillis;
        s.a aVar = g3Var.f1064a;
        RectF rectF = this.J;
        boolean z2 = (aVar == null || (list = (List) aVar.a()) == null || !i(list, rectF)) ? false : true;
        if (z2) {
            boolean z3 = this.I;
            RectF rectF2 = this.E;
            if (z3) {
                rectF2.set(this.D);
            } else {
                rectF2.set(rectF);
                float f2 = this.f1124c * (-40.0f);
                rectF2.inset(f2, f2);
            }
            if (f() == f0Var) {
                jUptimeMillis = 0;
            }
            this.H = jUptimeMillis;
        }
        this.I = z2;
        this.f1138t = 0;
        CharSequence charSequence = (CharSequence) j.k.R(g3Var.f1068e);
        if (charSequence == null) {
            charSequence = "";
        }
        this.f1136p = charSequence;
        s();
        String str = g3Var.f1069f;
        this.f1128g.setText(str != null ? str : "");
        u();
        setContentDescription(null);
        u1.b();
        c3.c();
        requestLayout();
        invalidate();
    }

    public final void r(boolean z) {
        int iC;
        LinearLayout linearLayout = this.f1130i;
        linearLayout.setOrientation(z ? 1 : 0);
        int iC2 = 0;
        linearLayout.setGravity(z ? 0 : 16);
        if (z) {
            this.f1127f.setMaxWidth(Integer.MAX_VALUE);
        }
        ViewGroup.LayoutParams layoutParams = this.f1128g.getLayoutParams();
        t.e.c(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = z ? 8388613 : 16;
        if (z) {
            i.f fVar = g0.f1054a;
            Context context = getContext();
            t.e.d(context, "getContext(...)");
            iC = g0.c(context, 10);
        } else {
            iC = 0;
        }
        layoutParams2.topMargin = iC;
        if (!z) {
            i.f fVar2 = g0.f1054a;
            Context context2 = getContext();
            t.e.d(context2, "getContext(...)");
            iC2 = g0.c(context2, 12);
        }
        layoutParams2.leftMargin = iC2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    public final void s() {
        int i2;
        SpannableString spannableString = new SpannableString(this.f1136p);
        this.q = new int[this.f1136p.length()];
        int length = this.f1136p.length();
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            this.q[i4] = i3;
            char cCharAt = this.f1136p.charAt(i4);
            if (cCharAt == '!') {
                i2 = 120;
            } else if (cCharAt == ',') {
                i2 = 60;
            } else if (cCharAt == '.' || cCharAt == '?') {
                i2 = 120;
            } else if (cCharAt == ':' || cCharAt == ';') {
                i2 = 60;
            } else {
                i2 = 0;
            }
            i3 += i2 + 33;
        }
        boolean z = f() == f0.f1038c && this.f1136p.length() > 0;
        this.r = z ? 0 : this.f1136p.length();
        if (z) {
            spannableString.setSpan(this.f1137s, 0, this.f1136p.length(), 33);
        }
        TextView.BufferType bufferType = TextView.BufferType.SPANNABLE;
        TextView textView = this.f1127f;
        textView.setText(spannableString, bufferType);
        textView.setContentDescription(this.f1136p.toString());
    }

    public final void setContentBottom(s.a aVar) {
        t.e.e(aVar, "<set-?>");
        this.f1123b = aVar;
    }

    public final void setOnSkip(s.a aVar) {
        t.e.e(aVar, "<set-?>");
        this.f1122a = aVar;
    }

    public final boolean t() {
        return this.r < this.f1136p.length();
    }

    public final void u() {
        g3 g3Var = this.f1132k;
        boolean zE = e();
        int i2 = 0;
        boolean z = (g3Var != null ? g3Var.f1069f : null) != null && zE;
        boolean z2 = (g3Var == null || zE || this.f1139u || t()) ? false : true;
        int i3 = z ? 0 : 8;
        if (!z2) {
            i2 = (g3Var == null || zE) ? 8 : 4;
        }
        TextView textView = this.f1128g;
        int visibility = textView.getVisibility();
        i3 i3Var = this.f1129h;
        if (visibility == i3 && i3Var.getVisibility() == i2) {
            return;
        }
        textView.setVisibility(i3);
        i3Var.setVisibility(i2);
        requestLayout();
    }
}
