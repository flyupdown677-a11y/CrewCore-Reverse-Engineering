package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Insets;
import android.os.Build;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.DiscordKeysSession$Store;
import dev.crewcore.v3.LauncherActivity;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f14c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s.a f15d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f16e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f17f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f18g;

    public a2(LauncherActivity launcherActivity, h.t tVar, h.c0 c0Var, a5 a5Var) {
        t.e.e(tVar, "components");
        t.e.e(c0Var, "shell");
        this.f12a = launcherActivity;
        this.f13b = tVar;
        this.f14c = c0Var;
        this.f15d = a5Var;
        this.f16e = launcherActivity.getSharedPreferences("crewcore.v3.prefs", 0);
        this.f18g = new ArrayList();
    }

    public static final v1 c(o0 o0Var, x1 x1Var) {
        try {
            String strK = n1.k(x1Var);
            t.e.e(strK, "body");
            c0 c0Var = o0Var.f335d;
            Socket socket = o0Var.f332a;
            if (socket != null) {
                c0.b(c0Var, socket, "200 OK", strK);
            }
        } catch (Throwable unused) {
        }
        return new v1(x1Var);
    }

    public void a(String str) {
        try {
            n0.f305a.b((File) this.f12a, "discord-link:" + str);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0139  */
    public w1 b(String str) throws IllegalAccessException, IOException, InvocationTargetException {
        d1 d1VarA;
        Object dVar;
        w1 v1Var;
        Object dVar2;
        Object dVar3;
        r1 r1VarL;
        c0 c0Var = (c0) this.f13b;
        SecureRandom secureRandom = (SecureRandom) this.f16e;
        f1 f1Var = (f1) this.f18g;
        i1 i1Var = (i1) this.f15d;
        f1Var.c(((Number) i1Var.a()).longValue());
        File[] fileArrListFiles = new File(f1Var.f118a, "BepInEx/plugins").listFiles();
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            int i2 = 0;
            while (i2 < length) {
                File file = fileArrListFiles[i2];
                String name = file.getName();
                File[] fileArr = fileArrListFiles;
                t.e.d(name, "getName(...)");
                String lowerCase = name.toLowerCase(Locale.ROOT);
                t.e.d(lowerCase, "toLowerCase(...)");
                if (file.isFile() && y.r.d(lowerCase, ".dll") && y.i.j(lowerCase, "modmenucrew", false)) {
                    t.e.e(secureRandom, "random");
                    synchronized (n1.f309a) {
                        d1VarA = f1Var.a(str, secureRandom);
                    }
                    if (d1VarA == null) {
                        return new v1(x1.f533b);
                    }
                    c0Var.getClass();
                    try {
                        try {
                            dVar = new o0(new ServerSocket(0, 16, InetAddress.getByName("127.0.0.1")), c0Var);
                        } catch (Throwable th) {
                            th = th;
                            dVar = new i.d(th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (dVar instanceof i.d) {
                        dVar = null;
                    }
                    o0 o0Var = (o0) dVar;
                    if (o0Var == null) {
                        return new v1(x1.f534c);
                    }
                    try {
                        a("listening:port=" + o0Var.f333b);
                        int i3 = o0Var.f333b;
                        y1 y1Var = (1 > i3 || i3 >= 65536) ? null : new y1(i3, n1.J(32, secureRandom), n1.J(24, secureRandom), d1VarA);
                        if (y1Var == null) {
                            v1Var = new v1(x1.f534c);
                        } else {
                            z1 z1VarD = c0Var.d(y1Var.a());
                            if (z1VarD.f626c) {
                                a("handoff:answered");
                                String strC = z1VarD.f624a;
                                if (strC == null) {
                                    String str2 = z1VarD.f625b;
                                    if (str2 != null) {
                                        Charset charset = StandardCharsets.UTF_8;
                                        t.e.d(charset, "UTF_8");
                                        byte[] bytes = str2.getBytes(charset);
                                        t.e.d(bytes, "getBytes(...)");
                                        if (bytes.length <= 16384 && (r1VarL = n1.L(bytes)) != null) {
                                            strC = r1VarL.c("auth_url");
                                        } else {
                                            strC = null;
                                        }
                                    } else {
                                        strC = null;
                                    }
                                }
                                y0 y0VarD = n1.d(strC);
                                if (y0VarD instanceof w0) {
                                    x1 x1VarA = ((p1) this.f14c).a(((w0) y0VarD).f516a);
                                    if (x1VarA != null) {
                                        a("browser:refused:" + x1VarA);
                                        v1Var = new v1(x1VarA);
                                    } else {
                                        a("browser:opened");
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        String strA = o0Var.a();
                                        long jCurrentTimeMillis2 = (System.currentTimeMillis() - jCurrentTimeMillis) / 1000;
                                        if (strA == null) {
                                            a("no-callback:waited=" + jCurrentTimeMillis2 + "s");
                                            v1Var = new v1(x1.f540i);
                                        } else {
                                            a("callback:received:waited=" + jCurrentTimeMillis2 + "s");
                                            b1 b1VarA = c1.a(strA);
                                            if (b1VarA instanceof z0) {
                                                z0 z0Var = (z0) b1VarA;
                                                String str3 = z0Var.f620b;
                                                if (str3 == null || !n1.a(str3, y1Var.f594b)) {
                                                    v1Var = c(o0Var, x1.f542k);
                                                } else {
                                                    String str4 = z0Var.f621c;
                                                    if (str4 == null || str4.length() == 0 || n1.a(str4, y1Var.f595c)) {
                                                        String str5 = z0Var.f619a;
                                                        if (str5 == null) {
                                                            str5 = null;
                                                            break;
                                                        }
                                                        if (str5.length() != 0 && str5.length() <= 4096) {
                                                            for (int i4 = 0; i4 < str5.length(); i4++) {
                                                                char cCharAt = str5.charAt(i4);
                                                                if ('!' <= cCharAt && cCharAt < 127) {
                                                                }
                                                            }
                                                        }
                                                        str5 = null;
                                                        break;
                                                        if (str5 == null) {
                                                            v1Var = c(o0Var, x1.f544n);
                                                        } else {
                                                            e2 e2Var = (e2) new b2(((Number) i1Var.a()).longValue(), d1VarA).c(str5);
                                                            if (e2Var instanceof c2) {
                                                                g1 g1Var = ((c2) e2Var).f63a;
                                                                String str6 = g1Var.f141a;
                                                                String str7 = g1Var.f142b;
                                                                if (str7.length() == 0) {
                                                                    str7 = z0Var.f622d;
                                                                }
                                                                String str8 = str7;
                                                                String str9 = g1Var.f143c;
                                                                if (str9.length() == 0) {
                                                                    str9 = z0Var.f623e;
                                                                }
                                                                long j2 = g1Var.f144d;
                                                                g1 g1Var2 = new g1(str6, str8, str9, j2, g1Var.f145e, g1Var.f146f);
                                                                if (f1Var.d(str5, g1Var2, d1VarA)) {
                                                                    r1 r1Var = (r1) this.f17f;
                                                                    if (r1Var != null) {
                                                                        try {
                                                                            i.f fVar = j1.f235a;
                                                                            Context context = ((s1) r1Var.f410b).f430a;
                                                                            t.e.e(context, "context");
                                                                            DiscordKeysSession$Store discordKeysSession$Store = (DiscordKeysSession$Store) j1.f235a.a();
                                                                            if (discordKeysSession$Store != null) {
                                                                                try {
                                                                                    dVar3 = Boolean.valueOf(discordKeysSession$Store.save(context, str5, j2));
                                                                                } catch (Throwable th3) {
                                                                                    dVar3 = new i.d(th3);
                                                                                }
                                                                                Object obj = Boolean.FALSE;
                                                                                if (dVar3 instanceof i.d) {
                                                                                    dVar3 = obj;
                                                                                }
                                                                            }
                                                                            dVar2 = i.h.f1461a;
                                                                        } catch (Throwable th4) {
                                                                            dVar2 = new i.d(th4);
                                                                        }
                                                                        a("keys-session:".concat(!(dVar2 instanceof i.d) ? "kept" : "failed"));
                                                                    }
                                                                    String strV = n1.V(y.i.r(g1Var2.f142b) ? null : g1Var2.a());
                                                                    t.e.e(strV, "body");
                                                                    c0 c0Var2 = o0Var.f335d;
                                                                    try {
                                                                        Socket socket = o0Var.f332a;
                                                                        if (socket != null) {
                                                                            c0.b(c0Var2, socket, "200 OK", strV);
                                                                        }
                                                                    } catch (Throwable unused) {
                                                                    }
                                                                    v1Var = new u1(g1Var2.a(), str6.length() == 0 ? "unknown" : d6.e(str6, "discord"), g1Var2.f144d, n1.h(str6, g1Var2.f143c));
                                                                } else {
                                                                    v1Var = c(o0Var, x1.r);
                                                                }
                                                            } else {
                                                                if (!(e2Var instanceof d2)) {
                                                                    throw new i.b();
                                                                }
                                                                v1Var = c(o0Var, ((d2) e2Var).f83a);
                                                            }
                                                        }
                                                    } else {
                                                        v1Var = c(o0Var, x1.l);
                                                    }
                                                }
                                            } else {
                                                if (!(b1VarA instanceof a1)) {
                                                    throw new i.b();
                                                }
                                                v1Var = c(o0Var, ((a1) b1VarA).f11a);
                                            }
                                        }
                                    }
                                } else {
                                    if (!(y0VarD instanceof x0)) {
                                        throw new i.b();
                                    }
                                    v1Var = new v1(strC == null ? x1.f536e : x1.f537f);
                                }
                            } else {
                                a("handoff:unreachable");
                                v1Var = new v1(x1.f535d);
                            }
                        }
                        o0Var.close();
                        return v1Var;
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            b.b.f(o0Var, th5);
                            throw th6;
                        }
                    }
                }
                i2++;
                fileArrListFiles = fileArr;
            }
        }
        return new v1(x1.f532a);
    }

    public String d(int i2) {
        String string = ((LauncherActivity) this.f12a).getString(i2);
        t.e.d(string, "getString(...)");
        return string;
    }

    public boolean e() {
        h.t tVar = (h.t) this.f13b;
        h.c0 c0Var = (h.c0) this.f14c;
        LauncherActivity launcherActivity = (LauncherActivity) this.f12a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16e;
        if (sharedPreferences.getInt("legal.terms_version", 0) >= 1) {
            return false;
        }
        if (((FrameLayout) this.f17f) != null) {
            return true;
        }
        int i2 = sharedPreferences.getInt("legal.terms_version", 0);
        n0.f305a.a(launcherActivity, "legal:shown:v1" + (i2 > 0 ? ":was-v" + i2 : ""));
        TextView textView = new TextView(launcherActivity);
        textView.setText(d(R.string.legal_title));
        i.f fVar = h.g0.f1054a;
        textView.setTextColor(Color.parseColor("#F4F2FF"));
        textView.setTypeface(h.g0.b());
        textView.setTextSize(24.0f);
        textView.setIncludeFontPadding(false);
        textView.setGravity(1);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setAccessibilityHeading(true);
        }
        TextView textViewD = h.t.d(tVar, "", "#FF6B73", 4);
        textViewD.setGravity(1);
        textViewD.setVisibility(8);
        TextView textViewC = tVar.c("", "#C2BDE8", 16.0f);
        String strD = d(R.string.legal_notice);
        List<i.c> listF = j.l.F(new i.c(d(R.string.legal_terms_name), d(R.string.legal_terms_url)), new i.c(d(R.string.legal_privacy_name), d(R.string.legal_privacy_url)));
        SpannableString spannableString = new SpannableString(strD);
        for (i.c cVar : listF) {
            String str = (String) cVar.f1454a;
            String str2 = (String) cVar.f1455b;
            int iP = y.i.p(strD, str, 0, false, 6);
            if (iP >= 0) {
                spannableString.setSpan(new h.k2(this, str2, textViewD), iP, str.length() + iP, 33);
            }
        }
        textViewC.setText(spannableString);
        textViewC.setGravity(1);
        textViewC.setMovementMethod(LinkMovementMethod.getInstance());
        textViewC.setHighlightColor(0);
        TextView textViewS = tVar.s(d(R.string.legal_unofficial), "#9C95D4");
        textViewS.setGravity(1);
        LinearLayout linearLayout = new LinearLayout(launcherActivity);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(h.t.C(tVar, "#262058", 24, "#7068C4", 20));
        int iC = h.g0.c(launcherActivity, 20);
        linearLayout.setPadding(iC, h.g0.c(launcherActivity, 52), iC, tVar.D() + iC);
        linearLayout.addView(textView);
        linearLayout.addView(tVar.o(12));
        linearLayout.addView(textViewC);
        linearLayout.addView(textViewD);
        linearLayout.addView(tVar.o(20));
        linearLayout.addView(h.t.u(tVar, d(R.string.legal_accept), Integer.valueOf(R.drawable.ic_check), new g3(3, this), 4).f942i);
        linearLayout.addView(tVar.o(12));
        linearLayout.addView(textViewS);
        h.v1 v1Var = new h.v1(launcherActivity);
        v1Var.setAlignCenter(true);
        v1Var.setPose(R.drawable.guide_wave);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.g0.c(launcherActivity, 120), h.g0.c(launcherActivity, 120));
        layoutParams.gravity = 1;
        v1Var.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(launcherActivity);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(v1Var);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = -h.g0.c(launcherActivity, 40);
        linearLayout2.addView(linearLayout, layoutParams2);
        boolean z = launcherActivity.getResources().getConfiguration().screenWidthDp > 432;
        ScrollView scrollView = new ScrollView(launcherActivity);
        scrollView.setFillViewport(true);
        FrameLayout frameLayout = new FrameLayout(launcherActivity);
        frameLayout.addView(linearLayout2, new FrameLayout.LayoutParams(z ? h.g0.c(launcherActivity, 400) : -1, -2, 17));
        scrollView.addView(frameLayout);
        if (h.g0.g(launcherActivity) != h.f0.f1036a) {
            linearLayout2.setAlpha(0.0f);
            linearLayout2.setScaleX(0.92f);
            linearLayout2.setScaleY(0.92f);
            linearLayout2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(280L).setInterpolator(new OvershootInterpolator(1.4f)).start();
        }
        FrameLayout frameLayout2 = new FrameLayout(launcherActivity);
        frameLayout2.setBackgroundColor(Color.parseColor("#C7120E2E"));
        frameLayout2.setClickable(true);
        frameLayout2.setFocusable(false);
        if (Build.VERSION.SDK_INT >= 28) {
            frameLayout2.setAccessibilityPaneTitle(d(R.string.legal_title));
        }
        frameLayout2.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
        final int iC2 = h.g0.c(launcherActivity, 16);
        frameLayout2.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: h.j2
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                int systemWindowInsetTop;
                int systemWindowInsetBottom;
                t.e.e(view, "v");
                t.e.e(windowInsets, "insets");
                if (Build.VERSION.SDK_INT >= 30) {
                    Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                    t.e.d(insets, "getInsets(...)");
                    systemWindowInsetTop = insets.top;
                    systemWindowInsetBottom = insets.bottom;
                } else {
                    systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
                    systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
                }
                int i3 = iC2;
                view.setPadding(i3, systemWindowInsetTop + i3, i3, systemWindowInsetBottom + i3);
                return windowInsets;
            }
        });
        frameLayout2.post(new l1(14, textView));
        c0Var.f994h.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        this.f17f = frameLayout2;
        FrameLayout frameLayout3 = c0Var.f994h;
        int childCount = frameLayout3.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = frameLayout3.getChildAt(i3);
            if (childAt != frameLayout2) {
                ((ArrayList) this.f18g).add(new i.c(childAt, Integer.valueOf(childAt.getImportantForAccessibility())));
                childAt.setImportantForAccessibility(4);
            }
        }
        frameLayout2.requestApplyInsets();
        return true;
    }

    public a2(File file, c0 c0Var, p1 p1Var, i1 i1Var, File file2, r1 r1Var) {
        SecureRandom secureRandom = new SecureRandom();
        this.f12a = file;
        this.f13b = c0Var;
        this.f14c = p1Var;
        this.f15d = i1Var;
        this.f16e = secureRandom;
        this.f17f = r1Var;
        this.f18g = new f1(file, file2);
    }
}
