package dev.crewcore.v3;

import a.a2;
import a.a5;
import a.b3;
import a.b5;
import a.d4;
import a.e4;
import a.e5;
import a.f6;
import a.g4;
import a.g6;
import a.h4;
import a.i1;
import a.n0;
import a.n1;
import a.o1;
import a.o3;
import a.p3;
import a.q3;
import a.r3;
import a.s3;
import a.t3;
import a.w6;
import a.x6;
import a.z4;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Process;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;
import f.d;
import h.a0;
import h.b2;
import h.c;
import h.c0;
import h.e0;
import h.e2;
import h.g0;
import h.g1;
import h.j3;
import h.k1;
import h.m2;
import h.t;
import h.t0;
import h.t1;
import h.u1;
import h.w;
import h.w1;
import h.y0;
import h.y2;
import i.f;
import j.l;
import java.io.File;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import t.e;
import y.i;

/* JADX INFO: loaded from: classes.dex */
public final class LauncherActivity extends Activity {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static boolean f791w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f792x = i.N(i.y(i.y("https://crewcore.online/", "https://"), "http://"), '/');

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Set f793y = b.b.z(d.f861j, d.l, d.f862k);
    public static final Set z = b.b.y(d.f860i);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0 f796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y0 f797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t0 f798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w1 f800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w1 f801h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f802i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public y2 f803j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a2 f804k;
    public m2 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public w f805m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile boolean f808p;
    public boolean r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f809s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f810t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile boolean f812v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f794a = new f(new i1(3));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public t1 f806n = new t1(true, null, null, null, false, null, false, false, false, false, k1.f1160b, null, false, null, null, i(), g1.f1058b);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final f f807o = new f(new a5(this, 17));
    public s3 q = r3.f414b;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final z4 f811u = new z4(this, 4);

    public interface UiSectionSink {
        void attach(Activity activity, LinearLayout linearLayout);

        default a gameSignIn() {
            return a.f814a;
        }

        default Long gameSignInExpiresAt() {
            return null;
        }

        default void onLauncherStart(Activity activity) {
            e.e(activity, "activity");
        }

        void onViewUrl(String str);

        default void runVaultSelfTest(Context context, File file) {
            e.e(context, "context");
            e.e(file, "logDir");
        }

        default b signInReuse() {
            return b.f818a;
        }
    }

    public static void a(LauncherActivity launcherActivity, LauncherActivity launcherActivity2) {
        if (launcherActivity.o()) {
            return;
        }
        super.onBackPressed();
    }

    public static String b(s3 s3Var) {
        if (s3Var.equals(r3.f414b)) {
            return "unknown";
        }
        if (s3Var.equals(r3.f413a)) {
            return "shipped";
        }
        if (s3Var instanceof q3) {
            return "generated-ready";
        }
        if (s3Var instanceof o3) {
            return "generate";
        }
        if (!(s3Var instanceof p3)) {
            throw new i.b();
        }
        String lowerCase = ((p3) s3Var).f356a.name().toLowerCase(Locale.ROOT);
        e.d(lowerCase, "toLowerCase(...)");
        return "not-possible:".concat(lowerCase);
    }

    public static String i() {
        if (i.j("googleGameAuthInternal", "itch", true)) {
            return "itch.io";
        }
        if (i.j("googleGameAuthInternal", "google", true)) {
            return "Google";
        }
        return null;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        String string;
        e.e(context, "base");
        h4.f194b.getClass();
        if (Build.VERSION.SDK_INT < 33 && (string = context.getSharedPreferences("crewcore.v3.prefs", 0).getString("ui.language", null)) != null) {
            Locale localeForLanguageTag = Locale.forLanguageTag(string);
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(localeForLanguageTag);
            configuration.setLocales(new LocaleList(localeForLanguageTag));
            context = context.createConfigurationContext(configuration);
            e.d(context, "createConfigurationContext(...)");
        }
        super.attachBaseContext(context);
    }

    public final UiSectionSink c() {
        return (UiSectionSink) this.f794a.a();
    }

    public final void d() {
        j(t1.a(this.f806n, false, null, null, null, false, null, false, true, false, null, null, false, null, null, null, null, 130943));
        startActivity(new Intent(this, (Class<?>) GameHostActivity.class).putExtra("dev.crewcore.v3.extra.targetPackage", "com.innersloth.spacemafia").putExtra("dev.crewcore.v3.extra.launchTicket", b3.f48a));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e.e(motionEvent, "ev");
        if (motionEvent.getActionMasked() == 0) {
            u1.b();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        t1 t1Var = this.f806n;
        g6 g6Var = t1Var.f1310b;
        w6 w6Var = t1Var.f1311c;
        if (g6Var == null || w6Var == null) {
            String string = getString(R.string.logs_wait_for_checks);
            e.d(string, "getString(...)");
            n(string);
        } else if (this.f812v) {
            String string2 = getString(R.string.logs_collecting);
            e.d(string2, "getString(...)");
            n(string2);
        } else {
            this.f812v = true;
            String string3 = getString(R.string.logs_collecting);
            e.d(string3, "getString(...)");
            n(string3);
            new Thread(new o1(this, g6Var, w6Var, 3), "crewcore-export").start();
        }
    }

    public final void f() {
        d dVar;
        g6 g6Var;
        String string;
        t3 t3Var;
        a2 a2Var = this.f804k;
        if (a2Var != null && a2Var.e()) {
            n0.f305a.a(this, "legal:play-held");
            return;
        }
        y2 y2Var = this.f803j;
        final int i2 = 0;
        final int i3 = 1;
        if (y2Var != null && y2Var.c()) {
            n0.f305a.a(y2Var.f1418a, "tutorial:done:play");
            y2Var.f1424g.edit().putBoolean("done", true).remove("step").remove("replay").remove("news").apply();
            y2Var.f1420c.f998m = null;
            y2Var.f1422e.f1376f = null;
            y2Var.f1426i = null;
            y2Var.f1427j = false;
            y2Var.f1429m = false;
            y2Var.f1428k = false;
            y2Var.f1430n = 0L;
            j3 j3Var = y2Var.f1425h;
            if (j3Var != null) {
                j3Var.c(new i1(16));
            }
            y2Var.f1425h = null;
        }
        t1 t1Var = this.f806n;
        g6 g6Var2 = t1Var.f1310b;
        w6 w6Var = t1Var.f1311c;
        if (g6Var2 == null || w6Var == null) {
            k(true);
            return;
        }
        d dVar2 = g6Var2.f167a;
        d dVar3 = d.f853b;
        if (dVar2 == dVar3 || z.contains(dVar2)) {
            dVar = w6Var.f525a;
            if (dVar == dVar3) {
                dVar = null;
            }
        } else {
            dVar = g6Var2.f167a;
        }
        if (dVar != null) {
            n(b.b.t(this, dVar));
            return;
        }
        File fileB = new x6(this).b();
        s3 s3Var = this.q;
        if (s3Var instanceof o3) {
            String string2 = getString(R.string.interop_snack_adapting);
            e.d(string2, "getString(...)");
            n(string2);
            return;
        }
        final int i4 = 2;
        String str = "?";
        if (s3Var instanceof p3) {
            p3 p3Var = (p3) s3Var;
            g6 g6Var3 = this.f806n.f1310b;
            if (g6Var3 != null) {
                String str2 = g6Var3.f170d;
                if (str2 == null) {
                    str2 = "?";
                }
                String str3 = str2 + " (" + g6Var3.f171e + ")";
                if (str3 != null) {
                    str = str3;
                }
            }
            int iOrdinal = p3Var.f356a.ordinal();
            if (iOrdinal == 0) {
                string = getString(R.string.interop_cannot_unity, str);
            } else if (iOrdinal == 1) {
                string = getString(R.string.interop_cannot_memory, str);
            } else if (iOrdinal == 2) {
                string = getString(R.string.interop_cannot_storage, str);
            } else {
                if (iOrdinal != 3) {
                    throw new i.b();
                }
                string = getString(R.string.interop_cannot_failed, str);
            }
            e.b(string);
            AlertDialog.Builder negativeButton = new AlertDialog.Builder(this).setTitle(getString(R.string.interop_cannot_title)).setMessage(string).setPositiveButton(getString(R.string.interop_action_play_vanilla), new DialogInterface.OnClickListener(this) { // from class: a.d5

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ LauncherActivity f91b;

                {
                    this.f91b = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i5) {
                    int i6 = i2;
                    LauncherActivity launcherActivity = this.f91b;
                    switch (i6) {
                        case 0:
                            boolean z2 = LauncherActivity.f791w;
                            launcherActivity.h();
                            break;
                        case 1:
                            boolean z3 = LauncherActivity.f791w;
                            launcherActivity.m();
                            break;
                        default:
                            LauncherActivity.f791w = true;
                            launcherActivity.f();
                            break;
                    }
                }
            }).setNegativeButton(getString(R.string.action_cancel), new e5(0));
            if (p3Var.f357b != null && (t3Var = p3Var.f356a) != t3.f452a && t3Var != t3.f453b) {
                negativeButton.setNeutralButton(getString(R.string.interop_action_retry), new DialogInterface.OnClickListener(this) { // from class: a.d5

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ LauncherActivity f91b;

                    {
                        this.f91b = this;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i5) {
                        int i6 = i3;
                        LauncherActivity launcherActivity = this.f91b;
                        switch (i6) {
                            case 0:
                                boolean z2 = LauncherActivity.f791w;
                                launcherActivity.h();
                                break;
                            case 1:
                                boolean z3 = LauncherActivity.f791w;
                                launcherActivity.m();
                                break;
                            default:
                                LauncherActivity.f791w = true;
                                launcherActivity.f();
                                break;
                        }
                    }
                });
            }
            e.b(negativeButton);
            b.b.A(negativeButton);
            return;
        }
        if (s3Var instanceof q3) {
            n1.T(fileB, ((q3) s3Var).f376a);
            n0 n0Var = n0.f305a;
            n0Var.b(fileB, "interop:select:generated");
            g4 g4Var = g4.f151a;
            if (!g4.f155e) {
                d();
                return;
            }
            n0Var.b(fileB, "interop:restart:before-play");
            startActivity(new Intent(this, (Class<?>) RestartActivity.class).putExtra("dev.crewcore.v3.restart.MAIN_PID", Process.myPid()));
            finishAffinity();
            Process.killProcess(Process.myPid());
            return;
        }
        if (e.a(s3Var, r3.f413a)) {
            n1.T(fileB, null);
            d();
            return;
        }
        if (!e.a(s3Var, r3.f414b)) {
            throw new i.b();
        }
        n1.T(fileB, null);
        if (!f791w && (g6Var = this.f806n.f1310b) != null) {
            String str4 = g6Var.f170d;
            long j2 = g6Var.f171e;
            if (!e.a(str4, "2026.11.3") || j2 != 7616) {
                n0.f305a.a(this, "play:version-mismatch:installed=" + j2 + ":measured=7616");
                AlertDialog.Builder negativeButton2 = new AlertDialog.Builder(this).setTitle(getString(R.string.play_version_notice_title)).setMessage(getString(j2 < 7616 ? R.string.play_version_notice_message_old : R.string.play_version_notice_message_new, (str4 != null ? str4 : "?") + " (" + j2 + ")", "2026.11.3 (7616)")).setPositiveButton(getString(R.string.action_play), new DialogInterface.OnClickListener(this) { // from class: a.d5

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ LauncherActivity f91b;

                    {
                        this.f91b = this;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i5) {
                        int i6 = i4;
                        LauncherActivity launcherActivity = this.f91b;
                        switch (i6) {
                            case 0:
                                boolean z2 = LauncherActivity.f791w;
                                launcherActivity.h();
                                break;
                            case 1:
                                boolean z3 = LauncherActivity.f791w;
                                launcherActivity.m();
                                break;
                            default:
                                LauncherActivity.f791w = true;
                                launcherActivity.f();
                                break;
                        }
                    }
                }).setNegativeButton(getString(R.string.action_cancel), new e5(0));
                e.d(negativeButton2, "setNegativeButton(...)");
                b.b.A(negativeButton2);
                return;
            }
        }
        d();
    }

    public final void g() {
        Object dVar;
        Iterator it = l.F(Uri.parse("market://details?id=com.innersloth.spacemafia"), Uri.parse("https://play.google.com/store/apps/details?id=com.innersloth.spacemafia")).iterator();
        while (it.hasNext()) {
            try {
                startActivity(new Intent("android.intent.action.VIEW", (Uri) it.next()).addFlags(268435456));
                dVar = Boolean.TRUE;
            } catch (Throwable th) {
                dVar = new i.d(th);
            }
            Object obj = Boolean.FALSE;
            if (dVar instanceof i.d) {
                dVar = obj;
            }
            if (((Boolean) dVar).booleanValue()) {
                return;
            }
        }
        String string = getString(R.string.store_unavailable);
        e.d(string, "getString(...)");
        n(string);
    }

    public final void h() {
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage("com.innersloth.spacemafia");
        if (launchIntentForPackage == null) {
            g();
        } else {
            n0.f305a.a(this, "interop:play-vanilla");
            startActivity(launchIntentForPackage.addFlags(268435456));
        }
    }

    public final void j(t1 t1Var) {
        this.f806n = t1Var;
        c0 c0Var = this.f796c;
        if (c0Var == null) {
            e.g("shell");
            throw null;
        }
        e.e(t1Var, "state");
        for (Object obj : c0Var.f989c.values()) {
            e.d(obj, "next(...)");
            ((b2) obj).a(t1Var);
        }
    }

    public final void k(boolean z2) {
        if (!this.f808p) {
            this.f808p = true;
            j(t1.a(this.f806n, true, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, 131070));
            new Thread(new b5(this, z2, 1)).start();
        } else if (z2) {
            String string = getString(R.string.checks_already_running);
            e.d(string, "getString(...)");
            n(string);
        }
    }

    public final void l(final long j2) {
        Object dVar;
        if (isFinishing() || isDestroyed() || this.f806n.f1316h) {
            return;
        }
        try {
            UiSectionSink uiSectionSinkC = c();
            dVar = uiSectionSinkC != null ? uiSectionSinkC.signInReuse() : null;
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = null;
        }
        b bVar = (b) dVar;
        if (bVar == null) {
            bVar = b.f818a;
        }
        boolean z2 = SystemClock.elapsedRealtime() >= j2;
        int iOrdinal = bVar.ordinal();
        f6 f6Var = f6.f131c;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        throw new i.b();
                    }
                    f6Var = f6.f130b;
                }
            } else if (!z2) {
                f6Var = f6.f129a;
            }
        }
        int iOrdinal2 = f6Var.ordinal();
        if (iOrdinal2 == 0) {
            c0 c0Var = this.f796c;
            if (c0Var != null) {
                c0Var.f994h.postDelayed(new Runnable() { // from class: a.j5
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z3 = LauncherActivity.f791w;
                        this.f248a.l(j2);
                    }
                }, 250L);
                return;
            } else {
                e.g("shell");
                throw null;
            }
        }
        if (iOrdinal2 == 1) {
            n0.f305a.a(this, "resume:stay:sign-in-lapsed");
            String string = getString(R.string.resume_snack_sign_in_lapsed);
            e.d(string, "getString(...)");
            n(string);
            return;
        }
        if (iOrdinal2 != 2) {
            throw new i.b();
        }
        n0 n0Var = n0.f305a;
        String lowerCase = bVar.name().toLowerCase(Locale.ROOT);
        e.d(lowerCase, "toLowerCase(...)");
        n0Var.a(this, "resume:play:sign-in=" + lowerCase + (z2 ? ":waited-out" : ""));
        f();
    }

    public final void m() {
        String str;
        s3 s3Var = this.q;
        p3 p3Var = s3Var instanceof p3 ? (p3) s3Var : null;
        if (p3Var == null || (str = p3Var.f357b) == null) {
            return;
        }
        getSharedPreferences("crewcore.v3.interop", 0).edit().putBoolean("failed:".concat(str), false).apply();
        k(true);
    }

    public final void n(String str) {
        t tVar = this.f795b;
        if (tVar == null) {
            e.g("components");
            throw null;
        }
        c0 c0Var = this.f796c;
        if (c0Var == null) {
            e.g("shell");
            throw null;
        }
        FrameLayout frameLayout = c0Var.f994h;
        LinearLayout linearLayout = c0Var.f997k;
        int height = linearLayout.getHeight() > 0 ? linearLayout.getHeight() : c0Var.f993g;
        Context context = tVar.f1293a;
        e.e(frameLayout, "host");
        e.e(str, "message");
        View viewFindViewWithTag = frameLayout.findViewWithTag("crewcore.snackbar");
        if (viewFindViewWithTag != null) {
            frameLayout.removeView(viewFindViewWithTag);
        }
        TextView textView = new TextView(context);
        textView.setTag("crewcore.snackbar");
        textView.setText(str);
        f fVar = g0.f1054a;
        textView.setTextColor(Color.parseColor("#F4F2FF"));
        textView.setTypeface(g0.h());
        textView.setTextSize(15.0f);
        textView.setBackground(tVar.y(12, "#262058", "#0B0920"));
        Context context2 = textView.getContext();
        e.d(context2, "getContext(...)");
        int iC = g0.c(context2, 16);
        Context context3 = textView.getContext();
        e.d(context3, "getContext(...)");
        int iC2 = g0.c(context3, 14);
        textView.setPadding(iC, iC2, iC, iC2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        Context context4 = textView.getContext();
        e.d(context4, "getContext(...)");
        int iC3 = g0.c(context4, 16);
        layoutParams.setMargins(iC3, iC3, iC3, height + iC3);
        textView.setLayoutParams(layoutParams);
        frameLayout.addView(textView);
        long jE = g0.e(context, 220L);
        if (jE > 0) {
            textView.setAlpha(0.0f);
            textView.setTranslationY(g0.d(context, 8));
            textView.animate().alpha(1.0f).translationY(0.0f).setDuration(jE).setInterpolator(e0.f1021a).start();
        }
        textView.postDelayed(new o1(textView, tVar, frameLayout, 6), 2600L);
    }

    public final boolean o() {
        j3 j3Var;
        a2 a2Var = this.f804k;
        if (a2Var != null && ((FrameLayout) a2Var.f17f) != null) {
            n0 n0Var = n0.f305a;
            LauncherActivity launcherActivity = (LauncherActivity) a2Var.f12a;
            n0Var.a(launcherActivity, "legal:declined:back");
            launcherActivity.finishAndRemoveTask();
            return true;
        }
        y2 y2Var = this.f803j;
        if (y2Var == null || (j3Var = y2Var.f1425h) == null) {
            w wVar = this.f805m;
            if (wVar == null) {
                e.g("credits");
                throw null;
            }
            if (!wVar.e()) {
                t0 t0Var = this.f798e;
                if (t0Var == null) {
                    e.g("help");
                    throw null;
                }
                FrameLayout frameLayout = t0Var.f1306n;
                FrameLayout frameLayout2 = t0Var.f1307o;
                if (frameLayout2.getVisibility() == 0) {
                    t0Var.e(frameLayout2);
                    return true;
                }
                if (frameLayout.getVisibility() == 0) {
                    t0Var.e(frameLayout);
                    return true;
                }
                c0 c0Var = this.f796c;
                if (c0Var == null) {
                    e.g("shell");
                    throw null;
                }
                a0 a0Var = c0Var.f991e;
                a0 a0Var2 = a0.HOME;
                if (a0Var == a0Var2) {
                    return false;
                }
                c0Var.b(a0Var2, true);
                return true;
            }
        } else {
            j3Var.l();
            if (SystemClock.uptimeMillis() - j3Var.f1141w >= 2500) {
                String string = j3Var.getContext().getString(R.string.tut_back, j3Var.getContext().getString(R.string.tut_skip));
                e.d(string, "getString(...)");
                j3Var.p(string, 1800L, null);
                return true;
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (o()) {
            return;
        }
        super.onBackPressed();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:109:0x0257  */
    /* JADX WARN: Code duplicated, block: B:116:0x0279  */
    /* JADX WARN: Code duplicated, block: B:117:0x027b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0287  */
    /* JADX WARN: Code duplicated, block: B:125:0x0299  */
    /* JADX WARN: Code duplicated, block: B:126:0x029e  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:130:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:135:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:136:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:141:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:142:0x02e6 A[Catch: Exception -> 0x02fe, TRY_LEAVE, TryCatch #9 {Exception -> 0x02fe, blocks: (B:139:0x02d5, B:142:0x02e6), top: B:516:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0305  */
    /* JADX WARN: Code duplicated, block: B:153:0x030b  */
    /* JADX WARN: Code duplicated, block: B:156:0x031d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0329  */
    /* JADX WARN: Code duplicated, block: B:176:0x036f  */
    /* JADX WARN: Code duplicated, block: B:177:0x0372  */
    /* JADX WARN: Code duplicated, block: B:179:0x0398  */
    /* JADX WARN: Code duplicated, block: B:183:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:189:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:191:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:192:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:194:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:195:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:202:0x0408 A[PHI: r2 r3 r4
      0x0408: PHI (r2v13 java.util.Iterator) = (r2v5 java.util.Iterator), (r2v5 java.util.Iterator), (r2v6 java.util.Iterator) binds: [B:201:0x0406, B:207:0x041c, B:584:0x0408] A[DONT_GENERATE, DONT_INLINE]
      0x0408: PHI (r3v13 java.util.Set) = (r3v7 java.util.Set), (r3v7 java.util.Set), (r3v8 java.util.Set) binds: [B:201:0x0406, B:207:0x041c, B:584:0x0408] A[DONT_GENERATE, DONT_INLINE]
      0x0408: PHI (r4v20 a.s5) = (r4v15 a.s5), (r4v15 a.s5), (r4v16 a.s5) binds: [B:201:0x0406, B:207:0x041c, B:584:0x0408] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:221:0x046a  */
    /* JADX WARN: Code duplicated, block: B:223:0x0470  */
    /* JADX WARN: Code duplicated, block: B:225:0x0474 A[LOOP:9: B:224:0x0472->B:225:0x0474, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:226:0x047f  */
    /* JADX WARN: Code duplicated, block: B:228:0x048c  */
    /* JADX WARN: Code duplicated, block: B:230:0x0494  */
    /* JADX WARN: Code duplicated, block: B:292:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:44:0x0112  */
    /* JADX WARN: Code duplicated, block: B:516:0x02d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:577:0x04e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:579:0x04e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:0x04e5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:587:0x03b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x03a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:592:0x0293 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x0281 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ed  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:197:0x03ef
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.processExcHandler(ExcHandlersRegionMaker.java:154)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:77)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // android.app.Activity
    public final void onCreate(android.os.Bundle r41) {
        /*
            Method dump skipped, instruction units count: 2670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dev.crewcore.v3.LauncherActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        g4 g4Var = g4.f151a;
        z4 z4Var = this.f811u;
        e.e(z4Var, "l");
        g4.f156f.remove(z4Var);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        e.e(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        if (intent.getBooleanExtra("dev.crewcore.v3.extra.resumePlay", false) && (intent.getFlags() & 1048576) == 0) {
            intent.removeExtra("dev.crewcore.v3.extra.resumePlay");
            this.f809s = true;
            String string = getString(R.string.resume_snack_reopening);
            e.d(string, "getString(...)");
            n(string);
            k(false);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        c cVar;
        super.onResume();
        List list = e2.f1025a;
        LocalDate localDateNow = LocalDate.now();
        e.d(localDateNow, "now(...)");
        if (e2.b(localDateNow)) {
            recreate();
            return;
        }
        c0 c0Var = this.f796c;
        if (c0Var == null) {
            e.g("shell");
            throw null;
        }
        if (c0Var.f991e == a0.HOME) {
            y0 y0Var = this.f797d;
            if (y0Var == null) {
                e.g("home");
                throw null;
            }
            y0Var.b();
        }
        c0 c0Var2 = this.f796c;
        if (c0Var2 == null) {
            e.g("shell");
            throw null;
        }
        if (c0Var2.f991e == a0.ACCOUNT && (cVar = this.f799f) != null) {
            cVar.b();
        }
        t1 t1Var = this.f806n;
        boolean z2 = t1Var.f1316h;
        if (t1Var.f1310b != null && t1Var.f1311c != null && t1Var.f1312d == null) {
            j(t1.a(t1Var, false, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, 130943));
        }
        if (z2 || this.f810t) {
            this.f810t = false;
            k(false);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        e.e(bundle, "outState");
        super.onSaveInstanceState(bundle);
        c0 c0Var = this.f796c;
        if (c0Var != null) {
            bundle.putString("crewcore.tab", c0Var.f991e.name());
        } else {
            e.g("shell");
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        u1.b();
        g4 g4Var = g4.f151a;
        if (!g4.f153c) {
            g4.f154d = SystemClock.elapsedRealtime();
        }
        g4.f153c = true;
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        g4 g4Var = g4.f151a;
        g4.f153c = false;
        e4 e4Var = g4.f152b;
        d4 d4Var = e4Var instanceof d4 ? (d4) e4Var : null;
        if (d4Var != null) {
            n0.f305a.a(this, "interop:launcher:left-screen-while-running:stage=" + d4Var.f88b);
        }
        h.e eVar = h.f.f1035a;
        h.f.f1035a.evictAll();
    }

    @Override // android.app.Activity
    public final void onTopResumedActivityChanged(boolean z2) {
        super.onTopResumedActivityChanged(z2);
        if (z2) {
            t1 t1Var = this.f806n;
            if (t1Var.f1316h && t1Var.f1310b != null && t1Var.f1311c != null && t1Var.f1312d == null) {
                n0.f305a.a(this, "launch:back-on-top-before-game-showed");
                j(t1.a(this.f806n, false, null, null, null, false, null, false, false, false, null, null, false, null, null, null, null, 130943));
            }
        }
    }
}
