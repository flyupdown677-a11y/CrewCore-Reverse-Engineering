package a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.GameHostActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class x4 {
    public static final Set T = b.b.z("resources-ready", "crypto-ready");
    public static final int[] U = {R.string.launch_tip_1, R.string.launch_tip_2, R.string.launch_tip_3};
    public final ArrayList A;
    public int B;
    public final TextView C;
    public final h.b1 D;
    public final h.a1 E;
    public final h.v1 F;
    public final ImageView G;
    public final TextView H;
    public final TextView I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public final h.z0 P;
    public final TextView Q;
    public o4 R;
    public final long S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GameHostActivity f566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s2 f568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t4[] f569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r4 f572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s4 f573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f575j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f576k;
    public String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LinearLayout f577m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f578n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final HashSet f579o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Handler f580p;
    public final j4 q;
    public boolean r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f581s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final v4 f582t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final FrameLayout f583u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final w4 f584v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinearLayout f585w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f586x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f587y;
    public final LinearLayout z;

    public x4(GameHostActivity gameHostActivity, File file, File file2, s2 s2Var) {
        Object dVar;
        t.e.e(file, "workspaceDir");
        this.f566a = gameHostActivity;
        this.f567b = file;
        this.f568c = s2Var;
        this.f569d = t4.values();
        this.f572g = r4.f415a;
        this.f573h = s4.f434a;
        this.f579o = new HashSet();
        this.f580p = new Handler(Looper.getMainLooper());
        this.q = new j4(file, file2, new p1(1, this));
        this.r = true;
        this.f582t = new v4(0, this);
        this.f583u = new FrameLayout(gameHostActivity);
        this.f584v = new w4(gameHostActivity);
        this.f585w = new LinearLayout(gameHostActivity);
        this.f586x = new TextView(gameHostActivity);
        this.f587y = new TextView(gameHostActivity);
        this.z = new LinearLayout(gameHostActivity);
        List listF = j.l.F(Integer.valueOf(R.string.launch_phase_open), Integer.valueOf(R.string.launch_phase_mod), Integer.valueOf(R.string.launch_phase_menu));
        ArrayList arrayList = new ArrayList(j.m.K(listF));
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            TextView textView = new TextView(this.f566a);
            textView.setText(l(iIntValue));
            arrayList.add(textView);
        }
        this.A = arrayList;
        this.B = -1;
        this.C = new TextView(this.f566a);
        this.D = new h.b1(this.f566a);
        this.E = new h.a1(this.f566a);
        h.v1 v1Var = new h.v1(this.f566a);
        v1Var.setAlignCenter(true);
        v1Var.setAlwaysAwake(true);
        v1Var.setPose(R.drawable.mascot_jetpack);
        this.F = v1Var;
        ImageView imageView = new ImageView(this.f566a);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setImportantForAccessibility(2);
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            dVar = BitmapFactory.decodeResource(this.f566a.getResources(), h.e2.a(R.drawable.bg_loading), options);
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        Bitmap bitmap = (Bitmap) (dVar instanceof i.d ? null : dVar);
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
        }
        this.G = imageView;
        this.H = new TextView(this.f566a);
        this.I = new TextView(this.f566a);
        this.J = new TextView(this.f566a);
        this.K = new TextView(this.f566a);
        this.L = new TextView(this.f566a);
        this.M = new TextView(this.f566a);
        this.N = new TextView(this.f566a);
        this.O = new LinearLayout(this.f566a);
        this.P = new h.z0(this.f566a);
        this.Q = new TextView(this.f566a);
        this.S = 60000L;
    }

    public static LinearLayout.LayoutParams b() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        return layoutParams;
    }

    public static final GradientDrawable j(x4 x4Var, String str) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(x4Var.e(12));
        i.f fVar = h.g0.f1054a;
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setStroke(x4Var.e(1), Color.parseColor("#0B0920"));
        return gradientDrawable;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0240  */
    /* JADX WARN: Code duplicated, block: B:136:0x0245  */
    public final void a() {
        String strM;
        int i2;
        String str;
        String strL;
        String strG;
        String strL2;
        s4 s4Var = this.f573h;
        if (s4Var == s4.f436c || s4Var == s4.f437d) {
            return;
        }
        int i3 = this.f570e;
        t4[] t4VarArr = this.f569d;
        t4 t4Var = t4VarArr[Math.min(i3, t4VarArr.length - 1)];
        String strG2 = g(t4Var);
        TextView textView = this.f586x;
        if (!t.e.a(textView.getText(), strG2)) {
            textView.setText(strG2);
        }
        if (this.f581s <= 0) {
            strM = "";
        } else {
            long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.f581s) / 1000;
            if (jElapsedRealtime < 0) {
                jElapsedRealtime = 0;
            }
            strM = m(R.string.launch_elapsed, Long.valueOf(jElapsedRealtime));
        }
        String str2 = m(R.string.launch_counter, Integer.valueOf(Math.min(this.f570e + 1, t4VarArr.length)), Integer.valueOf(t4VarArr.length)) + (strM.length() == 0 ? "" : "  ·  ".concat(strM));
        TextView textView2 = this.f587y;
        if (!t.e.a(textView2.getText(), str2)) {
            textView2.setText(str2);
        }
        switch (t4Var) {
            case f457b:
            case f458c:
            case f459d:
            case f460e:
                i2 = 0;
                break;
            case f461f:
            case f462g:
            case f463h:
            case f464i:
            case f465j:
                i2 = 1;
                break;
            case f466k:
            case l:
                i2 = 2;
                break;
            default:
                throw new i.b();
        }
        if (i2 != this.B) {
            this.B = i2;
            ArrayList arrayList = this.A;
            int size = arrayList.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                int i6 = i4 + 1;
                if (i4 < 0) {
                    j.l.J();
                    throw null;
                }
                TextView textView3 = (TextView) obj;
                if (i4 < i2) {
                    str = "#3FD07A";
                } else {
                    str = i4 == i2 ? "#F4F2FF" : "#9C95D4";
                }
                i.f fVar = h.g0.f1054a;
                textView3.setTextColor(Color.parseColor(str));
                if (i4 == i2) {
                    str = "#7C3AED";
                }
                textView3.setCompoundDrawablesRelative(i(str), null, null, null);
                i4 = i6;
            }
        }
        int iOrdinal = this.f572g.ordinal();
        if (iOrdinal == 0) {
            strL = null;
        } else if (iOrdinal == 1) {
            strL = l(R.string.launch_account_waiting);
        } else if (iOrdinal == 2) {
            strL = l(R.string.launch_account_signing_in);
        } else if (iOrdinal == 3) {
            strL = l(R.string.launch_account_signed_in);
        } else if (iOrdinal != 4) {
            if (iOrdinal != 5) {
                throw new i.b();
            }
            strL = null;
        } else {
            strL = l(R.string.launch_account_guest);
        }
        long j2 = this.S;
        if (strL == null) {
            strL = (this.f581s <= 0 || SystemClock.elapsedRealtime() - this.f581s < j2 || this.f570e < 9) ? null : l(R.string.launch_still_starting);
        } else {
            r4 r4Var = this.f572g;
            if ((r4Var == r4.f416b || r4Var == r4.f417c) && this.f581s > r7 && SystemClock.elapsedRealtime() - this.f581s >= j2) {
                strL = strL + " — " + l(R.string.launch_account_first_launch);
            }
        }
        String str3 = strL != null ? strL : "";
        TextView textView4 = this.C;
        if (!t.e.a(textView4.getText(), str3)) {
            textView4.setText(str3);
        }
        textView4.setVisibility(strL == null ? 8 : 0);
        i.f fVar2 = h.g0.f1054a;
        textView4.setTextColor(Color.parseColor(this.f572g != r4.f418d ? "#C2BDE8" : "#3FD07A"));
        int i7 = this.f570e;
        int length = t4VarArr.length;
        h.a1 a1Var = this.E;
        if (length <= 0) {
            a1Var.getClass();
        } else {
            a1Var.f933j = length;
            a1Var.f929f = b.b.i(i7, 0, length);
            a1Var.invalidate();
        }
        if (this.f570e > 1) {
            this.I.setVisibility(8);
        }
        if (this.f576k) {
            strG = this.l;
            if (strG == null) {
                strG = g(t4Var);
            }
        } else if (this.f570e >= 9) {
            if (this.f578n) {
                strL2 = l(R.string.launch_strip_minor_gate);
            } else {
                int iOrdinal2 = this.f572g.ordinal();
                if (iOrdinal2 == 0) {
                    if (this.r) {
                        strL2 = l(R.string.launch_strip_account);
                    } else {
                        strL2 = null;
                    }
                } else if (iOrdinal2 == 1 || iOrdinal2 == 2) {
                    strL2 = l(R.string.launch_strip_account);
                } else if (iOrdinal2 == 3) {
                    strL2 = l(R.string.launch_account_signed_in);
                } else if (iOrdinal2 != 4) {
                    if (iOrdinal2 != 5) {
                        throw new i.b();
                    }
                    if (this.r) {
                        strL2 = l(R.string.launch_strip_account);
                    } else {
                        strL2 = null;
                    }
                } else {
                    strL2 = l(R.string.launch_account_guest);
                }
            }
            strG = strL2 == null ? g(t4Var) : strL2;
        } else {
            strG = g(t4Var);
        }
        if (strM.length() != 0) {
            strG = strG + "  ·  " + strM;
        }
        TextView textView5 = this.Q;
        if (t.e.a(textView5.getText(), strG)) {
            return;
        }
        textView5.setText(strG);
    }

    public final void c(t4 t4Var) {
        int iOrdinal = t4Var.ordinal() + 1;
        if (iOrdinal <= this.f570e) {
            return;
        }
        this.f570e = iOrdinal;
        a();
        n();
    }

    public final void d(String str) {
        s4 s4Var = this.f573h;
        s4 s4Var2 = s4.f437d;
        if (s4Var == s4Var2 || s4Var == s4.f436c) {
            return;
        }
        this.f573h = s4Var2;
        this.q.b();
        n0.f305a.b(this.f567b, "launch-screen:dismissed=".concat(str));
        h.b1 b1Var = this.D;
        b1Var.f959e = false;
        b1Var.removeCallbacks(b1Var.f960f);
        this.E.a();
        this.P.a();
        i.f fVar = h.g0.f1054a;
        long jE = h.g0.e(this.f566a, 220L);
        if (jE == 0) {
            k();
            return;
        }
        try {
            this.f583u.animate().alpha(0.0f).setDuration(jE).setInterpolator(h.e0.f1022b).start();
        } catch (Throwable unused) {
        }
        this.f580p.postDelayed(new o4(this, 5), jE);
    }

    public final int e(int i2) {
        i.f fVar = h.g0.f1054a;
        return h.g0.c(this.f566a, i2);
    }

    public final void f(String str) {
        if (this.f573h != s4.f434a) {
            return;
        }
        this.f573h = s4.f435b;
        n0.f305a.b(this.f567b, "launch-screen:handover=".concat(str));
        LinearLayout linearLayout = this.O;
        linearLayout.setVisibility(0);
        a();
        o4 o4Var = this.R;
        Handler handler = this.f580p;
        if (o4Var != null) {
            handler.removeCallbacks(o4Var);
        }
        o4 o4Var2 = new o4(this, 6);
        this.R = o4Var2;
        handler.postDelayed(o4Var2, 150000L);
        h.b1 b1Var = this.D;
        b1Var.f959e = false;
        b1Var.removeCallbacks(b1Var.f960f);
        this.E.a();
        if (this.f576k) {
            handler.postDelayed(new o4(this, 1), 6000L);
        }
        i.f fVar = h.g0.f1054a;
        long jE = h.g0.e(this.f566a, 230L);
        w4 w4Var = this.f584v;
        if (jE == 0) {
            w4Var.setVisibility(8);
            return;
        }
        linearLayout.setAlpha(0.0f);
        try {
            linearLayout.animate().alpha(1.0f).setDuration(jE).setInterpolator(h.e0.f1021a).start();
            w4Var.animate().alpha(0.0f).setDuration(jE).setInterpolator(h.e0.f1022b).start();
        } catch (Throwable unused) {
        }
        handler.postDelayed(new o4(this, 2), jE);
    }

    public final String g(t4 t4Var) {
        String strL = l(t4Var.f468a);
        Integer num = this.f571f;
        return (t4Var != t4.f464i || num == null) ? strL : m(R.string.launch_step_with_count, strL, num);
    }

    public final void h(String str) {
        if (this.f576k) {
            return;
        }
        this.f576k = true;
        this.l = str;
        this.P.a();
        this.Q.setText(str);
        if (this.f573h == s4.f435b) {
            this.f580p.postDelayed(new o4(this, 3), 6000L);
        }
    }

    public final GradientDrawable i(String str) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        i.f fVar = h.g0.f1054a;
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setSize(e(10), e(10));
        gradientDrawable.setBounds(0, 0, e(10), e(10));
        return gradientDrawable;
    }

    public final void k() {
        FrameLayout frameLayout = this.f583u;
        this.f580p.removeCallbacksAndMessages(null);
        try {
            this.G.setImageDrawable(null);
        } catch (Throwable unused) {
        }
        try {
            h.v1 v1Var = this.F;
            v1Var.f1350a = null;
            v1Var.f1351b = 0;
        } catch (Throwable unused2) {
        }
        try {
            ViewParent parent = frameLayout.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(frameLayout);
            }
        } catch (Throwable unused3) {
        }
    }

    public final String l(int i2) {
        String string = this.f566a.getString(i2);
        t.e.d(string, "getString(...)");
        return string;
    }

    public final String m(int i2, Object... objArr) {
        String string = this.f566a.getString(i2, Arrays.copyOf(objArr, objArr.length));
        t.e.d(string, "getString(...)");
        return string;
    }

    public final void n() {
        r4 r4Var;
        s4 s4Var = this.f573h;
        if ((s4Var != s4.f435b && s4Var != s4.f434a) || this.f570e < this.f569d.length || (r4Var = this.f572g) == r4.f416b || r4Var == r4.f417c || this.r) {
            return;
        }
        this.f580p.postDelayed(new o4(this, 0), 1200L);
    }
}
