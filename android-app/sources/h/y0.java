package h;

import a.a5;
import a.g6;
import a.u5;
import a.v4;
import a.v5;
import a.x6;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Color;
import android.text.format.DateFormat;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;
import java.util.Arrays;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements b2 {
    public final i2 A;
    public final i2 B;
    public final TextView C;
    public final TextView D;
    public final LinearLayout E;
    public final a2 F;
    public final TextView G;
    public final LinearLayout H;
    public final LinearLayout I;
    public final ScrollView J;
    public t1 K;
    public boolean L;
    public final v4 M;
    public boolean N;
    public boolean O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LauncherActivity f1393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f1394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a5 f1395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a5 f1396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a5 f1397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a5 f1398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a5 f1399g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a5 f1400h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a5 f1401i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a5 f1402j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a5 f1403k;
    public final a5 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a5 f1404m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a5 f1405n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final a5 f1406o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final a5 f1407p;
    public final SharedPreferences q;
    public final v1 r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f1408s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final g f1409t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final w0 f1410u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final LinearLayout f1411v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f1412w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final d f1413x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d f1414y;
    public final i2 z;

    public y0(LauncherActivity launcherActivity, t tVar, a5 a5Var, a5 a5Var2, a5 a5Var3, a5 a5Var4, a5 a5Var5, a5 a5Var6, a5 a5Var7, a5 a5Var8, a5 a5Var9, a5 a5Var10, a5 a5Var11, a5 a5Var12, a5 a5Var13, a5 a5Var14) {
        int i2;
        int i3;
        LinearLayout linearLayoutH;
        t.e.e(tVar, "components");
        this.f1393a = launcherActivity;
        this.f1394b = tVar;
        this.f1395c = a5Var;
        this.f1396d = a5Var2;
        this.f1397e = a5Var3;
        this.f1398f = a5Var4;
        this.f1399g = a5Var5;
        this.f1400h = a5Var6;
        this.f1401i = a5Var7;
        this.f1402j = a5Var8;
        this.f1403k = a5Var9;
        this.l = a5Var10;
        this.f1404m = a5Var11;
        this.f1405n = a5Var12;
        this.f1406o = a5Var13;
        this.f1407p = a5Var14;
        SharedPreferences sharedPreferences = launcherActivity.getSharedPreferences("crewcore.v3.prefs", 0);
        this.q = sharedPreferences;
        h0 h0Var = new h0(launcherActivity);
        h0Var.setText(e(R.string.app_name));
        i.f fVar = g0.f1054a;
        h0Var.setTextColor(Color.parseColor("#F4F2FF"));
        h0Var.setTypeface(g0.b());
        h0Var.setTextSize(26.0f);
        h0Var.setIncludeFontPadding(false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        layoutParams.rightMargin = g0.c(launcherActivity, 8);
        h0Var.setLayoutParams(layoutParams);
        TextView textView = new TextView(launcherActivity);
        textView.setText(f(R.string.version_label, y.i.I("3.15-google-game-auth", '-', "3.15-google-game-auth")));
        textView.setTextColor(Color.parseColor("#C2BDE8"));
        textView.setTypeface(g0.f());
        textView.setTextSize(13.0f);
        textView.setBackground(tVar.y(16, "#1D1848", "#7068C4"));
        int iC = g0.c(launcherActivity, 10);
        textView.setPadding(iC, g0.c(launcherActivity, 4), iC, g0.c(launcherActivity, 4));
        LinearLayout linearLayoutZ = tVar.z(h0Var, textView);
        linearLayoutZ.setGravity(16);
        v1 v1Var = new v1(launcherActivity);
        this.r = v1Var;
        i iVar = new i(launcherActivity);
        TextView textView2 = new TextView(launcherActivity);
        textView2.setTextColor(Color.parseColor("#15131F"));
        textView2.setTypeface(g0.f());
        textView2.setTextSize(14.0f);
        textView2.setBackground(iVar);
        int iC2 = g0.c(launcherActivity, 12);
        textView2.setPadding(iC2, g0.c(launcherActivity, 9), iC2, g0.c(launcherActivity, 9) + iVar.f1100f);
        textView2.setAccessibilityLiveRegion(1);
        this.f1408s = textView2;
        g gVar = new g(launcherActivity);
        gVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        gVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f1409t = gVar;
        w0 w0Var = new w0(this, launcherActivity);
        w0Var.setOutlineProvider(new x0(g0.d(launcherActivity, 20)));
        w0Var.setClipToOutline(true);
        w0Var.setMinimumHeight(g0.c(launcherActivity, 184));
        w0Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        w0Var.addView(gVar);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(g0.c(launcherActivity, 164), g0.c(launcherActivity, 158));
        layoutParams2.gravity = 8388691;
        layoutParams2.leftMargin = g0.c(launcherActivity, 6);
        layoutParams2.bottomMargin = g0.c(launcherActivity, 2);
        w0Var.addView(v1Var, layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 8388659;
        layoutParams3.leftMargin = g0.c(launcherActivity, 120);
        layoutParams3.rightMargin = g0.c(launcherActivity, 12);
        layoutParams3.topMargin = g0.c(launcherActivity, 14);
        layoutParams3.bottomMargin = g0.c(launcherActivity, 14);
        w0Var.addView(textView2, layoutParams3);
        w0Var.setForeground(tVar.y(20, "#00000000", "#0B0920"));
        this.f1410u = w0Var;
        TextView textViewF = tVar.f(e(R.string.home_coach_title));
        TextView textViewS = tVar.s(e(R.string.home_coach_body), "#C2BDE8");
        textViewS.setPadding(0, g0.c(launcherActivity, 2), 0, 0);
        LinearLayout linearLayoutH2 = tVar.h(textViewF, textViewS);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        linearLayoutH2.setLayoutParams(layoutParams4);
        TextView textView3 = new TextView(launcherActivity);
        textView3.setText(e(R.string.home_coach_ok));
        textView3.setTextColor(Color.parseColor("#FFFFFFFF"));
        textView3.setTypeface(g0.f());
        textView3.setTextSize(15.0f);
        textView3.setGravity(17);
        textView3.setMinHeight(g0.c(launcherActivity, 44));
        int iC3 = g0.c(launcherActivity, 14);
        textView3.setPadding(iC3, g0.c(launcherActivity, 6), iC3, tVar.D() + g0.c(launcherActivity, 6));
        textView3.setBackground(tVar.E(16, "#7C3AED", "#6526D1", "#0B0920"));
        textView3.setStateListAnimator(tVar.t());
        textView3.setClickable(true);
        final int i4 = 0;
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: h.u0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ y0 f1332b;

            {
                this.f1332b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i4;
                y0 y0Var = this.f1332b;
                switch (i5) {
                    case 0:
                        LinearLayout linearLayout = y0Var.f1411v;
                        y0Var.q.edit().putBoolean("ui.home_coach_seen", true).apply();
                        i.f fVar2 = g0.f1054a;
                        LauncherActivity launcherActivity2 = y0Var.f1393a;
                        if (g0.g(launcherActivity2) != f0.f1036a) {
                            linearLayout.animate().alpha(0.0f).translationY(-g0.c(launcherActivity2, 8)).setDuration(180L).withEndAction(new a.l1(10, y0Var)).start();
                        } else {
                            linearLayout.setVisibility(8);
                        }
                        break;
                    case 1:
                        try {
                            y0Var.f1393a.getSharedPreferences("crewcore.account", 0).edit().putBoolean("guestFallback", true).apply();
                            break;
                        } catch (Throwable unused) {
                        }
                        y0Var.f1413x.setVisibility(8);
                        y0Var.f1405n.a();
                        break;
                    default:
                        u5 u5Var = v5.f510a;
                        v5.b(y0Var.f1393a, v5.f510a, true);
                        y0Var.f1406o.a();
                        y0Var.b();
                        break;
                }
            }
        });
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = g0.c(launcherActivity, 12);
        textView3.setLayoutParams(layoutParams5);
        LinearLayout linearLayoutZ2 = tVar.z(linearLayoutH2, textView3);
        linearLayoutZ2.setGravity(16);
        linearLayoutZ2.setBackground(tVar.y(20, "#262058", "#7C3AED"));
        int iC4 = g0.c(launcherActivity, 12);
        linearLayoutZ2.setPadding(iC4, iC4, iC4, iC4);
        linearLayoutZ2.setVisibility(sharedPreferences.getBoolean("ui.home_coach_seen", false) ? 8 : 0);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.bottomMargin = g0.c(launcherActivity, 12);
        linearLayoutZ2.setLayoutParams(layoutParams6);
        this.f1411v = linearLayoutZ2;
        TextView textViewS2 = tVar.s(e(R.string.home_guest_off_body), "#C2BDE8");
        textViewS2.setPadding(0, g0.c(launcherActivity, 2), 0, 0);
        this.f1412w = textViewS2;
        LinearLayout linearLayoutH3 = tVar.h(tVar.f(e(R.string.home_guest_off_title)), textViewS2);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2);
        layoutParams7.weight = 1.0f;
        linearLayoutH3.setLayoutParams(layoutParams7);
        TextView textView4 = new TextView(launcherActivity);
        textView4.setText(e(R.string.home_guest_off_action));
        textView4.setTextColor(Color.parseColor("#FFFFFFFF"));
        textView4.setTypeface(g0.f());
        textView4.setTextSize(15.0f);
        textView4.setGravity(17);
        textView4.setMinHeight(g0.c(launcherActivity, 44));
        int iC5 = g0.c(launcherActivity, 14);
        textView4.setPadding(iC5, g0.c(launcherActivity, 6), iC5, tVar.D() + g0.c(launcherActivity, 6));
        textView4.setBackground(tVar.E(16, "#7C3AED", "#6526D1", "#0B0920"));
        textView4.setStateListAnimator(tVar.t());
        final int i5 = 1;
        textView4.setClickable(true);
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: h.u0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ y0 f1332b;

            {
                this.f1332b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                y0 y0Var = this.f1332b;
                switch (i6) {
                    case 0:
                        LinearLayout linearLayout = y0Var.f1411v;
                        y0Var.q.edit().putBoolean("ui.home_coach_seen", true).apply();
                        i.f fVar2 = g0.f1054a;
                        LauncherActivity launcherActivity2 = y0Var.f1393a;
                        if (g0.g(launcherActivity2) != f0.f1036a) {
                            linearLayout.animate().alpha(0.0f).translationY(-g0.c(launcherActivity2, 8)).setDuration(180L).withEndAction(new a.l1(10, y0Var)).start();
                        } else {
                            linearLayout.setVisibility(8);
                        }
                        break;
                    case 1:
                        try {
                            y0Var.f1393a.getSharedPreferences("crewcore.account", 0).edit().putBoolean("guestFallback", true).apply();
                            break;
                        } catch (Throwable unused) {
                        }
                        y0Var.f1413x.setVisibility(8);
                        y0Var.f1405n.a();
                        break;
                    default:
                        u5 u5Var = v5.f510a;
                        v5.b(y0Var.f1393a, v5.f510a, true);
                        y0Var.f1406o.a();
                        y0Var.b();
                        break;
                }
            }
        });
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams8.leftMargin = g0.c(launcherActivity, 12);
        textView4.setLayoutParams(layoutParams8);
        d dVarA = tVar.a(linearLayoutH3, textView4);
        dVarA.setGravity(16);
        dVarA.setBackground(tVar.y(20, "#262058", "#F7C531"));
        int iC6 = g0.c(launcherActivity, 12);
        dVarA.setPadding(iC6, iC6, iC6, iC6);
        dVarA.setVisibility(8);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams9.topMargin = g0.c(launcherActivity, 12);
        dVarA.setLayoutParams(layoutParams9);
        this.f1413x = dVarA;
        TextView textViewF2 = tVar.f(e(R.string.home_mods_off_title));
        TextView textViewS3 = tVar.s(e(R.string.home_mods_off_body), "#C2BDE8");
        textViewS3.setPadding(0, g0.c(launcherActivity, 2), 0, 0);
        LinearLayout linearLayoutH4 = tVar.h(textViewF2, textViewS3);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(0, -2);
        layoutParams10.weight = 1.0f;
        linearLayoutH4.setLayoutParams(layoutParams10);
        TextView textView5 = new TextView(launcherActivity);
        textView5.setText(e(R.string.home_mods_off_action));
        textView5.setTextColor(Color.parseColor("#FFFFFFFF"));
        textView5.setTypeface(g0.f());
        textView5.setTextSize(15.0f);
        textView5.setGravity(17);
        textView5.setMinHeight(g0.c(launcherActivity, 44));
        int iC7 = g0.c(launcherActivity, 14);
        textView5.setPadding(iC7, g0.c(launcherActivity, 6), iC7, tVar.D() + g0.c(launcherActivity, 6));
        textView5.setBackground(tVar.E(16, "#7C3AED", "#6526D1", "#0B0920"));
        textView5.setStateListAnimator(tVar.t());
        textView5.setClickable(true);
        final int i6 = 2;
        textView5.setOnClickListener(new View.OnClickListener(this) { // from class: h.u0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ y0 f1332b;

            {
                this.f1332b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i6;
                y0 y0Var = this.f1332b;
                switch (i7) {
                    case 0:
                        LinearLayout linearLayout = y0Var.f1411v;
                        y0Var.q.edit().putBoolean("ui.home_coach_seen", true).apply();
                        i.f fVar2 = g0.f1054a;
                        LauncherActivity launcherActivity2 = y0Var.f1393a;
                        if (g0.g(launcherActivity2) != f0.f1036a) {
                            linearLayout.animate().alpha(0.0f).translationY(-g0.c(launcherActivity2, 8)).setDuration(180L).withEndAction(new a.l1(10, y0Var)).start();
                        } else {
                            linearLayout.setVisibility(8);
                        }
                        break;
                    case 1:
                        try {
                            y0Var.f1393a.getSharedPreferences("crewcore.account", 0).edit().putBoolean("guestFallback", true).apply();
                            break;
                        } catch (Throwable unused) {
                        }
                        y0Var.f1413x.setVisibility(8);
                        y0Var.f1405n.a();
                        break;
                    default:
                        u5 u5Var = v5.f510a;
                        v5.b(y0Var.f1393a, v5.f510a, true);
                        y0Var.f1406o.a();
                        y0Var.b();
                        break;
                }
            }
        });
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams11.leftMargin = g0.c(launcherActivity, 12);
        textView5.setLayoutParams(layoutParams11);
        d dVarA2 = tVar.a(linearLayoutH4, textView5);
        dVarA2.setGravity(16);
        dVarA2.setBackground(tVar.y(20, "#262058", "#F7C531"));
        int iC8 = g0.c(launcherActivity, 12);
        dVarA2.setPadding(iC8, iC8, iC8, iC8);
        dVarA2.setVisibility(8);
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams12.topMargin = g0.c(launcherActivity, 12);
        dVarA2.setLayoutParams(layoutParams12);
        this.f1414y = dVarA2;
        i2 i2Var = new i2(launcherActivity, tVar, 1);
        this.z = i2Var;
        i2 i2Var2 = new i2(launcherActivity, tVar, 2);
        h2 h2Var = i2Var2.f1107b;
        g2 g2Var = g2.f1059a;
        h2.a(h2Var, g2Var, "", false, 4);
        this.A = i2Var2;
        i2 i2Var3 = new i2(launcherActivity, tVar, 3);
        h2.a(i2Var3.f1107b, g2Var, "", false, 4);
        this.B = i2Var3;
        TextView textViewS4 = tVar.s("", "#C2BDE8");
        textViewS4.setPadding(0, g0.c(launcherActivity, 12), 0, 0);
        textViewS4.setVisibility(8);
        this.C = textViewS4;
        TextView textViewB = tVar.B(e(R.string.home_tasks_optional));
        textViewB.setPadding(0, g0.c(launcherActivity, 12), 0, g0.c(launcherActivity, 4));
        this.D = textViewB;
        LinearLayout linearLayoutE = tVar.e(tVar.f(e(R.string.home_tasks_title)), tVar.o(8), i2Var.f1112g, textViewS4, textViewB, i2Var2.f1112g, i2Var3.f1112g);
        this.E = linearLayoutE;
        a2 a2VarU = t.u(tVar, e(R.string.action_play), null, new v0(this, 0), 2);
        View view = a2VarU.f942i;
        this.F = a2VarU;
        TextView textViewS5 = tVar.s("", "#C2BDE8");
        textViewS5.setGravity(17);
        textViewS5.setPadding(g0.c(launcherActivity, 12), g0.c(launcherActivity, 8), g0.c(launcherActivity, 12), 0);
        textViewS5.setVisibility(8);
        this.G = textViewS5;
        LinearLayout linearLayoutI = t.I(tVar, e(R.string.home_play_vanilla_now), null, null, new v0(this, 1), 6);
        linearLayoutI.setVisibility(8);
        this.H = linearLayoutI;
        View viewI = t.I(tVar, e(R.string.action_run_checks), Integer.valueOf(R.drawable.ic_refresh), null, new v0(this, 2), 4);
        LinearLayout linearLayoutI2 = t.I(tVar, e(R.string.action_share_logs), Integer.valueOf(R.drawable.ic_share), null, new v0(this, 3), 4);
        linearLayoutI2.setVisibility(8);
        this.I = linearLayoutI2;
        Configuration configuration = launcherActivity.getResources().getConfiguration();
        int i7 = configuration.screenWidthDp;
        boolean z = i7 >= 600 && i7 > configuration.screenHeightDp;
        ScrollView scrollView = new ScrollView(launcherActivity);
        scrollView.setFillViewport(true);
        scrollView.setClipToPadding(false);
        int iC9 = g0.c(launcherActivity, g0.i(launcherActivity));
        if (z) {
            if (launcherActivity.getResources().getConfiguration().screenHeightDp < 480) {
                linearLayoutH = tVar.h(linearLayoutZ, tVar.o(12), view, textViewS5, linearLayoutI, tVar.o(16), w0Var);
                i3 = 6;
                i2 = 0;
            } else {
                i2 = 0;
                i3 = 6;
                linearLayoutH = tVar.h(linearLayoutZ, tVar.o(12), w0Var, tVar.o(16), view, textViewS5, linearLayoutI);
            }
            LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(i2, -2);
            layoutParams13.weight = 1.0f;
            layoutParams13.setMarginEnd(g0.c(launcherActivity, 16));
            linearLayoutH.setLayoutParams(layoutParams13);
            View[] viewArr = new View[i3];
            viewArr[i2] = linearLayoutZ2;
            viewArr[1] = linearLayoutE;
            viewArr[2] = dVarA;
            viewArr[3] = dVarA2;
            viewArr[4] = viewI;
            viewArr[5] = linearLayoutI2;
            LinearLayout linearLayoutH5 = tVar.h(viewArr);
            LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(i2, -2);
            layoutParams14.weight = 1.0f;
            linearLayoutH5.setLayoutParams(layoutParams14);
            linearLayoutH5.setPadding(i2, g0.c(launcherActivity, 56), i2, i2);
            LinearLayout linearLayout = new LinearLayout(launcherActivity);
            linearLayout.setOrientation(i2);
            linearLayout.setPadding(iC9, g0.c(launcherActivity, 16), iC9, g0.c(launcherActivity, 96));
            linearLayout.addView(linearLayoutH);
            linearLayout.addView(linearLayoutH5);
            FrameLayout.LayoutParams layoutParams15 = new FrameLayout.LayoutParams(Math.min(g0.c(launcherActivity, 1040), launcherActivity.getResources().getDisplayMetrics().widthPixels), -2);
            layoutParams15.gravity = 1;
            scrollView.addView(linearLayout, layoutParams15);
        } else {
            LinearLayout linearLayoutH6 = tVar.h(linearLayoutZ, tVar.o(12), w0Var, tVar.o(16), linearLayoutZ2, linearLayoutE, dVarA, dVarA2, tVar.o(16), view, textViewS5, linearLayoutI, viewI, linearLayoutI2, tVar.o(32));
            linearLayoutH6.setPadding(iC9, g0.c(launcherActivity, 16), iC9, g0.c(launcherActivity, 96));
            scrollView.addView(linearLayoutH6, tVar.v());
        }
        this.J = scrollView;
        this.M = new v4(2, this);
    }

    @Override // h.b2
    public final void a(t1 t1Var) {
        t.e.e(t1Var, "state");
        this.K = t1Var;
        d(t1Var);
        ScrollView scrollView = this.J;
        v4 v4Var = this.M;
        scrollView.removeCallbacks(v4Var);
        scrollView.postDelayed(v4Var, 1000L);
    }

    @Override // h.b2
    public final void b() {
        t1 t1Var = this.K;
        if (t1Var != null) {
            d(t1Var);
        }
        ScrollView scrollView = this.J;
        v4 v4Var = this.M;
        scrollView.removeCallbacks(v4Var);
        scrollView.postDelayed(v4Var, 1000L);
    }

    @Override // h.b2
    public final View c() {
        return this.J;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:116:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:118:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:120:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:122:0x0304  */
    /* JADX WARN: Code duplicated, block: B:123:0x030c  */
    /* JADX WARN: Code duplicated, block: B:124:0x031c  */
    /* JADX WARN: Code duplicated, block: B:125:0x032c  */
    /* JADX WARN: Code duplicated, block: B:126:0x033c  */
    /* JADX WARN: Code duplicated, block: B:127:0x034c  */
    /* JADX WARN: Code duplicated, block: B:128:0x035c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0371  */
    /* JADX WARN: Code duplicated, block: B:132:0x0389  */
    /* JADX WARN: Code duplicated, block: B:133:0x038c  */
    /* JADX WARN: Code duplicated, block: B:136:0x039d  */
    /* JADX WARN: Code duplicated, block: B:137:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:140:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:141:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:149:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:152:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:153:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:156:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:157:0x040d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0417  */
    /* JADX WARN: Code duplicated, block: B:160:0x045d  */
    /* JADX WARN: Code duplicated, block: B:162:0x0463  */
    /* JADX WARN: Code duplicated, block: B:163:0x0479  */
    /* JADX WARN: Code duplicated, block: B:170:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:173:0x04b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:175:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:178:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:179:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:182:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:183:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:186:0x04d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:196:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:199:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:201:0x0523  */
    /* JADX WARN: Code duplicated, block: B:203:0x0538  */
    /* JADX WARN: Code duplicated, block: B:204:0x055b  */
    /* JADX WARN: Code duplicated, block: B:207:0x0564  */
    /* JADX WARN: Code duplicated, block: B:211:0x0570  */
    /* JADX WARN: Code duplicated, block: B:214:0x057d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:216:0x0581  */
    /* JADX WARN: Code duplicated, block: B:218:0x0585  */
    /* JADX WARN: Code duplicated, block: B:219:0x0588  */
    /* JADX WARN: Code duplicated, block: B:222:0x0591 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:223:0x0593  */
    /* JADX WARN: Code duplicated, block: B:224:0x0597  */
    /* JADX WARN: Code duplicated, block: B:229:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:231:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:232:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:235:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:236:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:239:0x0608  */
    /* JADX WARN: Code duplicated, block: B:242:0x060f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:250:0x0621  */
    /* JADX WARN: Code duplicated, block: B:253:0x062e  */
    /* JADX WARN: Code duplicated, block: B:254:0x0630  */
    /* JADX WARN: Code duplicated, block: B:257:0x063c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:258:0x063e  */
    /* JADX WARN: Code duplicated, block: B:262:0x0657  */
    /* JADX WARN: Code duplicated, block: B:263:0x065a  */
    /* JADX WARN: Code duplicated, block: B:266:0x0666  */
    /* JADX WARN: Code duplicated, block: B:269:0x0671  */
    /* JADX WARN: Code duplicated, block: B:270:0x0676  */
    /* JADX WARN: Code duplicated, block: B:273:0x069e  */
    /* JADX WARN: Code duplicated, block: B:274:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:277:0x06aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:279:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:282:0x06b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:285:0x06c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:288:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:289:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:293:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:296:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:299:0x0709 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:304:0x0713  */
    /* JADX WARN: Code duplicated, block: B:307:0x071c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:310:0x0738  */
    /* JADX WARN: Code duplicated, block: B:312:0x073d  */
    /* JADX WARN: Code duplicated, block: B:313:0x0752 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:314:0x0754  */
    /* JADX WARN: Code duplicated, block: B:315:0x0765  */
    /* JADX WARN: Code duplicated, block: B:317:0x0769  */
    /* JADX WARN: Code duplicated, block: B:319:0x0777  */
    /* JADX WARN: Code duplicated, block: B:321:0x077e  */
    /* JADX WARN: Code duplicated, block: B:322:0x078f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:323:0x0791  */
    /* JADX WARN: Code duplicated, block: B:324:0x07a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:325:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:326:0x07b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:327:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:328:0x07c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:329:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:330:0x07cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:331:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:332:0x07de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:333:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:334:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:335:0x07f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:350:0x0837  */
    /* JADX WARN: Code duplicated, block: B:352:0x083a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:354:0x0850 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:355:0x0852 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:357:0x086c  */
    /* JADX WARN: Code duplicated, block: B:360:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:362:0x08a9  */
    /* JADX WARN: Code duplicated, block: B:367:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:378:0x04dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x023a  */
    public final void d(t1 t1Var) {
        g2 g2Var;
        LauncherActivity launcherActivity;
        String str;
        Integer numValueOf;
        LauncherActivity launcherActivity2;
        boolean z;
        String str2;
        int i2;
        int i3;
        int i4;
        String str3;
        String str4;
        String str5;
        boolean z2;
        String strF;
        CharSequence text;
        int i5;
        boolean zA;
        i2 i2Var;
        int i6;
        int i7;
        Object dVar;
        a.t1 t1Var2;
        Long l;
        boolean z3;
        boolean z4;
        g2 g2Var2;
        g2 g2Var3;
        boolean z5;
        i2 i2Var2;
        g6 g6Var;
        g2 g2Var4;
        Object dVar2;
        boolean z6;
        Object obj;
        Object obj2;
        boolean z7;
        boolean z8;
        i2 i2Var3;
        int i8;
        i2 i2Var4;
        int i9;
        boolean z9;
        int i10;
        final a2 a2Var;
        Context context;
        LinearLayout linearLayout;
        TextView textView;
        z1 z1Var;
        f0 f0Var;
        z1 z1Var2;
        boolean z10;
        int i11;
        String strE;
        boolean z11;
        String str6;
        ImageView imageView;
        boolean z12;
        String strE2;
        LauncherActivity launcherActivity3;
        final long jE;
        final x1 x1Var;
        boolean z13;
        int i12;
        boolean z14;
        k.c cVar;
        int i13;
        boolean z15;
        boolean z16;
        boolean z17;
        int i14;
        LauncherActivity launcherActivity4;
        i.c cVar2;
        boolean z18;
        i.c cVar3;
        String str7;
        TextView textView2;
        int i15;
        int i16;
        String str8;
        Object dVar3;
        Long l2;
        String strE3;
        Integer numValueOf2 = Integer.valueOf(R.drawable.mascot_help);
        boolean z19 = this.L;
        b.b bVarB = t1Var.b();
        String str9 = t1Var.f1323p;
        h1 h1Var = t1Var.f1322o;
        g6 g6Var2 = t1Var.f1310b;
        boolean z20 = bVarB instanceof p1;
        g2 g2Var5 = g2.f1060b;
        g2 g2Var6 = g2.f1062d;
        LauncherActivity launcherActivity5 = this.f1393a;
        boolean z21 = false;
        try {
            try {
                if (!z20) {
                    z20 = z20;
                    g2Var = g2Var6;
                    launcherActivity = launcherActivity5;
                    str9 = str9;
                    if (bVarB instanceof r1) {
                        if (g6Var2 == null || (str5 = g6Var2.f170d) == null) {
                            str5 = "2026.11.3";
                        }
                        this.z.a(g2Var5, e(R.string.home_task_game_found), f(R.string.home_task_game_found_sub, str5), null, false, z19, null);
                    } else {
                        boolean z22 = bVarB instanceof s1;
                        g2 g2Var7 = g2.f1061c;
                        a5 a5Var = this.f1400h;
                        a5 a5Var2 = this.f1397e;
                        int i17 = R.string.home_task_action_details;
                        if (!z22) {
                            if (bVarB instanceof m1) {
                                if (g6Var2 == null || (str4 = g6Var2.f170d) == null) {
                                    str4 = ((m1) bVarB).f1184b;
                                }
                                this.z.a(g2Var5, e(R.string.home_task_game_found), f(R.string.home_task_game_adapted_sub, str4), null, false, z19, null);
                            } else if (bVarB instanceof n1) {
                                n1 n1Var = (n1) bVarB;
                                long jCurrentTimeMillis = (System.currentTimeMillis() - n1Var.f1203d) / 1000;
                                if (jCurrentTimeMillis < 0) {
                                    jCurrentTimeMillis = 0;
                                }
                                int i18 = n1Var.f1202c;
                                if (i18 == 0) {
                                    i3 = 2;
                                    i4 = R.string.home_task_game_adapting_step_read;
                                } else if (i18 != 1) {
                                    i3 = 2;
                                    i4 = i18 != 2 ? R.string.home_task_game_adapting_step_finish : R.string.home_task_game_adapting_step_two;
                                } else {
                                    i3 = 2;
                                    i4 = R.string.home_task_game_adapting_step_one;
                                }
                                if (g6Var2 == null || (str3 = g6Var2.f170d) == null) {
                                    str3 = n1Var.f1201b;
                                }
                                String strF2 = f(R.string.home_task_game_adapting, str3);
                                String strE4 = e(i4);
                                long j2 = 60;
                                Object[] objArrCopyOf = Arrays.copyOf(new Object[]{Long.valueOf(jCurrentTimeMillis / j2), Long.valueOf(jCurrentTimeMillis % j2)}, i3);
                                str = "%d:%02d";
                                this.z.a(g2Var, strF2, f(R.string.home_task_game_adapting_sub, strE4, String.format(str, objArrCopyOf)), null, false, z19, null);
                            } else {
                                h1Var = h1Var;
                                str = "%d:%02d";
                                if (bVarB instanceof o1) {
                                    o1 o1Var = (o1) bVarB;
                                    String str10 = o1Var.f1227d;
                                    boolean zA2 = t.e.a(str10, "FAILED");
                                    if (g6Var2 == null || (str2 = g6Var2.f170d) == null) {
                                        str2 = o1Var.f1225b;
                                    }
                                    String strF3 = f(R.string.home_task_game_cannot_adapt, str2);
                                    int iHashCode = str10.hashCode();
                                    if (iHashCode != -2024427263) {
                                        if (iHashCode != -1166291365) {
                                            if (iHashCode == 2131528142 && str10.equals("UNITY_VERSION")) {
                                                i2 = R.string.home_task_game_cannot_adapt_unity;
                                            } else {
                                                i2 = R.string.home_task_game_cannot_adapt_failed;
                                            }
                                        } else if (str10.equals("STORAGE")) {
                                            i2 = R.string.home_task_game_cannot_adapt_storage;
                                        } else {
                                            i2 = R.string.home_task_game_cannot_adapt_failed;
                                        }
                                    } else if (str10.equals("MEMORY")) {
                                        i2 = R.string.home_task_game_cannot_adapt_memory;
                                    } else {
                                        i2 = R.string.home_task_game_cannot_adapt_failed;
                                    }
                                    String strE5 = e(i2);
                                    if (zA2) {
                                        i17 = R.string.interop_action_retry;
                                    }
                                    String strE6 = e(i17);
                                    if (zA2) {
                                        a5Var2 = this.f1407p;
                                    }
                                    this.z.a(g2Var7, strF3, strE5, strE6, false, z19, a5Var2);
                                    z = false;
                                    launcherActivity2 = launcherActivity;
                                    z21 = true;
                                } else {
                                    if (bVarB instanceof q1) {
                                        this.z.a(g2Var7, e(R.string.home_task_game_missing), e(R.string.home_task_game_missing_sub), e(R.string.home_task_action_install), true, z19, a5Var);
                                        launcherActivity2 = launcherActivity;
                                    } else {
                                        if (!(bVarB instanceof l1)) {
                                            throw new i.b();
                                        }
                                        f.d dVar4 = ((l1) bVarB).f1177b;
                                        switch (dVar4) {
                                            case f853b:
                                            case f854c:
                                            case f861j:
                                            case f862k:
                                            case l:
                                            case f863m:
                                            case f864n:
                                                numValueOf = null;
                                                break;
                                            case f855d:
                                            case f856e:
                                            case f857f:
                                            case f858g:
                                            case f859h:
                                            case f860i:
                                                numValueOf = Integer.valueOf(R.string.home_action_reinstall_game);
                                                break;
                                            default:
                                                throw new i.b();
                                        }
                                        String strE7 = e(R.string.home_task_game_problem);
                                        String strT = b.b.t(launcherActivity, dVar4);
                                        if (numValueOf != null) {
                                            i17 = R.string.home_task_action_reinstall;
                                        }
                                        String strE8 = e(i17);
                                        if (numValueOf == null) {
                                            a5Var = a5Var2;
                                        }
                                        launcherActivity2 = launcherActivity;
                                        this.z.a(g2Var7, strE7, strT, strE8, true, z19, a5Var);
                                    }
                                    z = true;
                                }
                            }
                            z2 = bVarB instanceof q1;
                            if (z2) {
                                strF = f(R.string.home_status_not_installed_advice, e(R.string.action_run_checks));
                            } else if (bVarB instanceof l1) {
                                switch (((l1) bVarB).f1177b) {
                                    case null:
                                    case 1:
                                        strF = f(R.string.remedy_send_logs, e(R.string.action_share_logs), LauncherActivity.f792x);
                                        break;
                                    case 2:
                                    case 3:
                                        strF = f(R.string.remedy_game_copy_64_bit, e(R.string.action_run_checks));
                                        break;
                                    case 4:
                                    case 6:
                                        strF = f(R.string.remedy_reinstall_game, e(R.string.action_run_checks));
                                        break;
                                    case 5:
                                    case 7:
                                        strF = f(R.string.remedy_game_updated, e(R.string.action_run_checks));
                                        break;
                                    case 8:
                                    case 9:
                                    case 10:
                                        strF = f(R.string.remedy_reinstall_files, e(R.string.action_run_checks));
                                        break;
                                    case 11:
                                        strF = f(R.string.remedy_free_storage, e(R.string.action_run_checks));
                                        break;
                                    case 12:
                                        strF = e(R.string.remedy_64_bit_only);
                                        break;
                                    default:
                                        throw new i.b();
                                }
                            } else {
                                strF = "";
                            }
                            TextView textView3 = this.C;
                            textView3.setText(strF);
                            text = textView3.getText();
                            t.e.d(text, "getText(...)");
                            if (text.length() == 0) {
                                i5 = 8;
                            } else {
                                i5 = 0;
                            }
                            textView3.setVisibility(i5);
                            zA = v5.a(launcherActivity2, v5.f510a);
                            i2Var = this.A;
                            i0 i0Var = i2Var.f1112g;
                            if (zA) {
                                i6 = 0;
                            } else {
                                i6 = 8;
                            }
                            i0Var.setVisibility(i6);
                            if (zA) {
                                i7 = 8;
                            } else {
                                i7 = 0;
                            }
                            this.f1414y.setVisibility(i7);
                            dVar = a.c0.f(launcherActivity2);
                            if (dVar instanceof i.d) {
                                dVar = null;
                            }
                            t1Var2 = (a.t1) dVar;
                            l = (Long) this.f1402j.a();
                            if (t1Var2 != null) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z4 = t1Var.f1317i;
                            g2Var2 = g2.f1059a;
                            if (z3) {
                                String strE9 = e(R.string.home_task_discord_done);
                                t.e.b(t1Var2);
                                i2Var2 = i2Var;
                                z5 = z2;
                                this.A.a(g2Var5, strE9, f(R.string.home_task_discord_done_sub, t1Var2.f447a), null, false, z19, null);
                                g2Var3 = g2Var5;
                                g6Var = g6Var2;
                                g2Var4 = g2Var2;
                            } else {
                                g2Var3 = g2Var5;
                                z5 = z2;
                                if (l != null) {
                                    String strE10 = e(R.string.home_task_discord);
                                    long j3 = 60;
                                    String strF4 = f(R.string.home_task_discord_waiting_sub, String.format(str, Arrays.copyOf(new Object[]{Long.valueOf(l.longValue() / j3), Long.valueOf(l.longValue() % j3)}, 2)));
                                    i2Var2 = i2Var;
                                    g2 g2Var8 = g2Var;
                                    g6Var = g6Var2;
                                    this.A.a(g2Var8, strE10, strF4, null, false, z19, null);
                                    g2Var4 = g2Var2;
                                } else {
                                    i2Var2 = i2Var;
                                    g6Var = g6Var2;
                                    if (z4) {
                                        g2Var4 = g2Var2;
                                        this.A.a(g2Var4, e(R.string.home_task_discord), e(R.string.home_task_discord_sub), e(R.string.home_task_action_sign_in), false, z19, new v0(this, 4));
                                    } else {
                                        g2Var4 = g2Var2;
                                        this.A.a(g2Var4, e(R.string.home_task_discord), e(R.string.home_task_discord_later_sub), null, false, z19, null);
                                    }
                                }
                            }
                            dVar2 = (dev.crewcore.v3.a) this.f1403k.a();
                            z6 = dVar2 instanceof i.d;
                            obj = dev.crewcore.v3.a.f814a;
                            if (z6) {
                                dVar2 = obj;
                            }
                            obj2 = (dev.crewcore.v3.a) dVar2;
                            if (obj2 != obj || str9 == null) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (obj2 == dev.crewcore.v3.a.f816c) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            i2Var3 = this.B;
                            i0 i0Var2 = i2Var3.f1112g;
                            if (z7) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            i0Var2.setVisibility(i8);
                            if (z7) {
                                str8 = str9 != null ? str9 : "";
                                if (z8) {
                                    try {
                                        dVar3 = (Long) this.l.a();
                                    } catch (Throwable th) {
                                        dVar3 = new i.d(th);
                                    }
                                    if (dVar3 instanceof i.d) {
                                        dVar3 = null;
                                    }
                                    l2 = (Long) dVar3;
                                    String strE11 = e(R.string.home_task_free_on);
                                    if (l2 != null) {
                                        String str11 = DateFormat.getTimeFormat(launcherActivity2).format(new Date(l2.longValue() * 1000));
                                        t.e.d(str11, "format(...)");
                                        strE3 = f(R.string.home_task_free_on_until, str11);
                                    } else {
                                        strE3 = e(R.string.home_task_free_on_sub);
                                    }
                                    i2Var4 = i2Var3;
                                    this.B.a(g2Var3, strE11, strE3, null, false, z19, null);
                                } else {
                                    i2Var4 = i2Var3;
                                    this.B.a(g2Var4, f(R.string.home_task_free, str8), e(R.string.home_task_free_sub), e(R.string.home_task_action_turn_on), false, z19, this.f1398f);
                                }
                            } else {
                                i2Var4 = i2Var3;
                            }
                            if (i2Var2.f1112g.getVisibility() != 0 || i2Var4.f1112g.getVisibility() == 0) {
                                i9 = 0;
                            } else {
                                i9 = 8;
                            }
                            this.D.setVisibility(i9);
                            if (!a.n1.i(launcherActivity2) || z8) {
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                            if (z9) {
                                i10 = 0;
                            } else {
                                i10 = 8;
                            }
                            this.f1413x.setVisibility(i10);
                            if (z9) {
                                if (z7) {
                                    i16 = R.string.home_guest_off_body_free;
                                } else {
                                    i16 = R.string.home_guest_off_body;
                                }
                                this.f1412w.setText(e(i16));
                            }
                            a2Var = this.F;
                            a2Var.getClass();
                            context = a2Var.f934a;
                            linearLayout = a2Var.f942i;
                            textView = a2Var.f938e;
                            z1Var = a2Var.f939f;
                            f0Var = f0.f1036a;
                            z1Var2 = z1.f1445a;
                            if (z1Var != z1Var2) {
                                a2Var.f939f = z1Var2;
                                a2Var.a();
                                i.f fVar = g0.f1054a;
                                if (g0.g(context) != f0Var) {
                                    linearLayout.setScaleX(0.94f);
                                    linearLayout.setScaleY(0.94f);
                                    linearLayout.animate().scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(new OvershootInterpolator(2.2f)).start();
                                }
                            }
                            z10 = bVarB instanceof o1;
                            if (z10) {
                                i11 = R.string.interop_action_play_vanilla;
                            } else {
                                i11 = R.string.action_play;
                            }
                            strE = e(i11);
                            a2Var.f936c = strE;
                            if (!a2Var.f943j) {
                                textView.setText(strE);
                            }
                            if (!t1Var.f1309a || g6Var == null || t1Var.f1311c == null || t1Var.f1312d != null || (t1Var.q instanceof d1)) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            linearLayout.setEnabled(z11);
                            i.f fVar2 = g0.f1054a;
                            if (z11) {
                                str6 = "#FFFFFFFF";
                            } else {
                                str6 = "#C2BDE8";
                            }
                            textView.setTextColor(Color.parseColor(str6));
                            imageView = a2Var.f940g;
                            if (imageView != null) {
                                imageView.setImageTintList(ColorStateList.valueOf(Color.parseColor(z11 ? "#FFFFFFFF" : "#C2BDE8")));
                            }
                            z12 = t1Var.f1316h;
                            strE2 = e(R.string.action_play_busy);
                            if (a2Var.f943j == z12) {
                                launcherActivity3 = launcherActivity2;
                            } else {
                                a2Var.f943j = z12;
                                launcherActivity3 = launcherActivity2;
                                jE = g0.e(context, 150L);
                                if (!z12) {
                                    strE2 = a2Var.f936c;
                                }
                                x1Var = new x1(a2Var, strE2, z12);
                                if (jE == 0) {
                                    x1Var.a();
                                } else {
                                    textView.animate().alpha(0.0f).setDuration(jE / ((long) 2)).setInterpolator(e0.f1022b).withEndAction(new Runnable() { // from class: h.y1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            x1Var.a();
                                            a2Var.f938e.animate().alpha(1.0f).setDuration(jE / ((long) 2)).setInterpolator(e0.f1021a).start();
                                        }
                                    }).start();
                                }
                            }
                            z13 = bVarB instanceof n1;
                            if (z13) {
                                i12 = 0;
                            } else {
                                i12 = 8;
                            }
                            this.H.setVisibility(i12);
                            if (z21 || z10) {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            cVar = new k.c(10);
                            if (!z3 && zA) {
                                cVar.add(e(R.string.home_note_discord));
                            }
                            if (z7 && !z8) {
                                if (a.n1.i(launcherActivity3)) {
                                    i15 = R.string.home_note_google_guest;
                                } else {
                                    i15 = R.string.home_note_google;
                                }
                                cVar.add(e(i15));
                            }
                            k.c cVarC = b.b.c(cVar);
                            String strS = j.k.S(cVarC, "\n", null, 62);
                            TextView textView4 = this.G;
                            textView4.setText(strS);
                            if (z14 || cVarC.isEmpty()) {
                                i13 = 8;
                            } else {
                                i13 = 0;
                            }
                            textView4.setVisibility(i13);
                            a.v vVar = t1Var.l;
                            z15 = vVar instanceof a.r;
                            z16 = vVar instanceof a.s;
                            z17 = vVar instanceof a.t;
                            if (!z15 || z16 || z17 || z) {
                                i14 = 0;
                            } else {
                                i14 = 8;
                            }
                            this.I.setVisibility(i14);
                            if (!z20 && h1Var != null) {
                                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_jetpack), e(e2.c(R.string.home_say_unpacking)));
                            } else if (z20) {
                                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_search), e(e2.c(R.string.home_say_checking)));
                            } else if (z5) {
                                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_search), e(R.string.home_say_missing));
                            } else {
                                if (bVarB instanceof l1) {
                                    cVar3 = new i.c(numValueOf2, e(R.string.home_say_problem));
                                } else if (bVarB instanceof s1) {
                                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_update), e(R.string.home_say_untested));
                                } else if (z13) {
                                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_update), e(R.string.home_say_adapting));
                                } else if (z10 != 0) {
                                    cVar3 = new i.c(numValueOf2, e(R.string.home_say_cannot_adapt));
                                } else if (z15) {
                                    cVar3 = new i.c(numValueOf2, e(R.string.home_say_crashed));
                                } else {
                                    if (!z16) {
                                        if (z17) {
                                            cVar3 = new i.c(numValueOf2, e(R.string.home_say_nomods_memory));
                                        } else if (l != null) {
                                            cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_phone), e(R.string.home_say_discord_waiting));
                                        } else {
                                            if (z7 || z8) {
                                                launcherActivity4 = launcherActivity3;
                                            } else {
                                                if (this.N) {
                                                    z18 = this.O;
                                                    launcherActivity4 = launcherActivity3;
                                                } else {
                                                    this.N = true;
                                                    try {
                                                        y.g gVar = a.c.f59a;
                                                        launcherActivity4 = launcherActivity3;
                                                        try {
                                                            if (a.c.b(new x6(launcherActivity4).b()) == a.b.f38b) {
                                                                z21 = true;
                                                            }
                                                        } catch (Exception unused) {
                                                        }
                                                    } catch (Exception unused2) {
                                                        launcherActivity4 = launcherActivity3;
                                                    }
                                                    z18 = z21;
                                                    this.O = z18;
                                                }
                                                if (z18) {
                                                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_chat), e(R.string.home_say_guest));
                                                }
                                            }
                                            if (z3 && zA) {
                                                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_key), e(R.string.home_say_ready_no_discord));
                                            } else if (z7 || z8) {
                                                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                            } else {
                                                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_ready), e(e2.c(R.string.home_say_ready)));
                                            }
                                        }
                                        int iIntValue = ((Number) cVar2.f1454a).intValue();
                                        str7 = (String) cVar2.f1455b;
                                        this.r.setPose(iIntValue);
                                        textView2 = this.f1408s;
                                        if (!t.e.a(textView2.getText().toString(), str7)) {
                                            textView2.setText(str7);
                                            if (z19 && g0.g(launcherActivity4) != f0Var) {
                                                textView2.setPivotX(g0.c(launcherActivity4, 16));
                                                textView2.setPivotY(textView2.getHeight());
                                                textView2.setScaleX(0.85f);
                                                textView2.setScaleY(0.85f);
                                                textView2.setAlpha(0.4f);
                                                textView2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(new OvershootInterpolator(1.6f)).start();
                                            }
                                        }
                                        if (this.L) {
                                        }
                                        this.L = true;
                                        w0 w0Var = this.f1410u;
                                        t tVar = this.f1394b;
                                        tVar.l(w0Var);
                                        tVar.l(this.E);
                                    }
                                    cVar3 = new i.c(numValueOf2, e(R.string.home_say_nomods));
                                }
                                cVar2 = cVar3;
                            }
                            launcherActivity4 = launcherActivity3;
                            int iIntValue2 = ((Number) cVar2.f1454a).intValue();
                            str7 = (String) cVar2.f1455b;
                            this.r.setPose(iIntValue2);
                            textView2 = this.f1408s;
                            if (!t.e.a(textView2.getText().toString(), str7)) {
                                textView2.setText(str7);
                                if (z19) {
                                    textView2.setPivotX(g0.c(launcherActivity4, 16));
                                    textView2.setPivotY(textView2.getHeight());
                                    textView2.setScaleX(0.85f);
                                    textView2.setScaleY(0.85f);
                                    textView2.setAlpha(0.4f);
                                    textView2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(new OvershootInterpolator(1.6f)).start();
                                }
                            }
                            if (this.L) {
                                this.L = true;
                                w0 w0Var2 = this.f1410u;
                                t tVar2 = this.f1394b;
                                tVar2.l(w0Var2);
                                tVar2.l(this.E);
                            }
                        }
                        String strE12 = e(R.string.home_task_game_untested);
                        s1 s1Var = (s1) bVarB;
                        boolean z23 = s1Var.f1287d;
                        String strF5 = f(R.string.home_task_game_untested_sub, s1Var.f1285b, s1Var.f1286c);
                        if (z23) {
                            i17 = R.string.home_task_action_update;
                        }
                        String strE13 = e(i17);
                        if (!z23) {
                            a5Var = a5Var2;
                        }
                        this.z.a(g2Var7, strE12, strF5, strE13, false, z19, a5Var);
                    }
                    z21 = true;
                    h1Var = h1Var;
                    str = "%d:%02d";
                    launcherActivity2 = launcherActivity;
                    z = false;
                    z2 = bVarB instanceof q1;
                    if (z2) {
                        strF = f(R.string.home_status_not_installed_advice, e(R.string.action_run_checks));
                    } else if (bVarB instanceof l1) {
                        switch (((l1) bVarB).f1177b) {
                            case null:
                            case 1:
                                strF = f(R.string.remedy_send_logs, e(R.string.action_share_logs), LauncherActivity.f792x);
                                break;
                            case 2:
                            case 3:
                                strF = f(R.string.remedy_game_copy_64_bit, e(R.string.action_run_checks));
                                break;
                            case 4:
                            case 6:
                                strF = f(R.string.remedy_reinstall_game, e(R.string.action_run_checks));
                                break;
                            case 5:
                            case 7:
                                strF = f(R.string.remedy_game_updated, e(R.string.action_run_checks));
                                break;
                            case 8:
                            case 9:
                            case 10:
                                strF = f(R.string.remedy_reinstall_files, e(R.string.action_run_checks));
                                break;
                            case 11:
                                strF = f(R.string.remedy_free_storage, e(R.string.action_run_checks));
                                break;
                            case 12:
                                strF = e(R.string.remedy_64_bit_only);
                                break;
                            default:
                                throw new i.b();
                        }
                    } else {
                        strF = "";
                    }
                    TextView textView5 = this.C;
                    textView5.setText(strF);
                    text = textView5.getText();
                    t.e.d(text, "getText(...)");
                    if (text.length() == 0) {
                        i5 = 8;
                    } else {
                        i5 = 0;
                    }
                    textView5.setVisibility(i5);
                    zA = v5.a(launcherActivity2, v5.f510a);
                    i2Var = this.A;
                    i0 i0Var3 = i2Var.f1112g;
                    if (zA) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    i0Var3.setVisibility(i6);
                    if (zA) {
                        i7 = 8;
                    } else {
                        i7 = 0;
                    }
                    this.f1414y.setVisibility(i7);
                    dVar = a.c0.f(launcherActivity2);
                    if (dVar instanceof i.d) {
                        dVar = null;
                    }
                    t1Var2 = (a.t1) dVar;
                    l = (Long) this.f1402j.a();
                    if (t1Var2 != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = t1Var.f1317i;
                    g2Var2 = g2.f1059a;
                    if (z3) {
                        String strE14 = e(R.string.home_task_discord_done);
                        t.e.b(t1Var2);
                        i2Var2 = i2Var;
                        z5 = z2;
                        this.A.a(g2Var5, strE14, f(R.string.home_task_discord_done_sub, t1Var2.f447a), null, false, z19, null);
                        g2Var3 = g2Var5;
                        g6Var = g6Var2;
                        g2Var4 = g2Var2;
                    } else {
                        g2Var3 = g2Var5;
                        z5 = z2;
                        if (l != null) {
                            String strE15 = e(R.string.home_task_discord);
                            long j4 = 60;
                            String strF6 = f(R.string.home_task_discord_waiting_sub, String.format(str, Arrays.copyOf(new Object[]{Long.valueOf(l.longValue() / j4), Long.valueOf(l.longValue() % j4)}, 2)));
                            i2Var2 = i2Var;
                            g2 g2Var9 = g2Var;
                            g6Var = g6Var2;
                            this.A.a(g2Var9, strE15, strF6, null, false, z19, null);
                            g2Var4 = g2Var2;
                        } else {
                            i2Var2 = i2Var;
                            g6Var = g6Var2;
                            if (z4) {
                                g2Var4 = g2Var2;
                                this.A.a(g2Var4, e(R.string.home_task_discord), e(R.string.home_task_discord_later_sub), null, false, z19, null);
                            } else {
                                g2Var4 = g2Var2;
                                this.A.a(g2Var4, e(R.string.home_task_discord), e(R.string.home_task_discord_sub), e(R.string.home_task_action_sign_in), false, z19, new v0(this, 4));
                            }
                        }
                    }
                    dVar2 = (dev.crewcore.v3.a) this.f1403k.a();
                    z6 = dVar2 instanceof i.d;
                    obj = dev.crewcore.v3.a.f814a;
                    if (z6) {
                        dVar2 = obj;
                    }
                    obj2 = (dev.crewcore.v3.a) dVar2;
                    if (obj2 != obj) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    if (obj2 == dev.crewcore.v3.a.f816c) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    i2Var3 = this.B;
                    i0 i0Var4 = i2Var3.f1112g;
                    if (z7) {
                        i8 = 0;
                    } else {
                        i8 = 8;
                    }
                    i0Var4.setVisibility(i8);
                    if (z7) {
                        if (str9 != null) {
                        }
                        if (z8) {
                            dVar3 = (Long) this.l.a();
                            if (dVar3 instanceof i.d) {
                                dVar3 = null;
                            }
                            l2 = (Long) dVar3;
                            String strE16 = e(R.string.home_task_free_on);
                            if (l2 != null) {
                                String str12 = DateFormat.getTimeFormat(launcherActivity2).format(new Date(l2.longValue() * 1000));
                                t.e.d(str12, "format(...)");
                                strE3 = f(R.string.home_task_free_on_until, str12);
                            } else {
                                strE3 = e(R.string.home_task_free_on_sub);
                            }
                            i2Var4 = i2Var3;
                            this.B.a(g2Var3, strE16, strE3, null, false, z19, null);
                        } else {
                            i2Var4 = i2Var3;
                            this.B.a(g2Var4, f(R.string.home_task_free, str8), e(R.string.home_task_free_sub), e(R.string.home_task_action_turn_on), false, z19, this.f1398f);
                        }
                    } else {
                        i2Var4 = i2Var3;
                    }
                    if (i2Var2.f1112g.getVisibility() != 0) {
                        i9 = 0;
                    } else {
                        i9 = 0;
                    }
                    this.D.setVisibility(i9);
                    if (a.n1.i(launcherActivity2)) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        i10 = 0;
                    } else {
                        i10 = 8;
                    }
                    this.f1413x.setVisibility(i10);
                    if (z9) {
                        if (z7) {
                            i16 = R.string.home_guest_off_body_free;
                        } else {
                            i16 = R.string.home_guest_off_body;
                        }
                        this.f1412w.setText(e(i16));
                    }
                    a2Var = this.F;
                    a2Var.getClass();
                    context = a2Var.f934a;
                    linearLayout = a2Var.f942i;
                    textView = a2Var.f938e;
                    z1Var = a2Var.f939f;
                    f0Var = f0.f1036a;
                    z1Var2 = z1.f1445a;
                    if (z1Var != z1Var2) {
                        a2Var.f939f = z1Var2;
                        a2Var.a();
                        i.f fVar3 = g0.f1054a;
                        if (g0.g(context) != f0Var) {
                            linearLayout.setScaleX(0.94f);
                            linearLayout.setScaleY(0.94f);
                            linearLayout.animate().scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(new OvershootInterpolator(2.2f)).start();
                        }
                    }
                    z10 = bVarB instanceof o1;
                    if (z10) {
                        i11 = R.string.interop_action_play_vanilla;
                    } else {
                        i11 = R.string.action_play;
                    }
                    strE = e(i11);
                    a2Var.f936c = strE;
                    if (!a2Var.f943j) {
                        textView.setText(strE);
                    }
                    if (t1Var.f1309a) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    linearLayout.setEnabled(z11);
                    i.f fVar4 = g0.f1054a;
                    if (z11) {
                        str6 = "#FFFFFFFF";
                    } else {
                        str6 = "#C2BDE8";
                    }
                    textView.setTextColor(Color.parseColor(str6));
                    imageView = a2Var.f940g;
                    if (imageView != null) {
                        imageView.setImageTintList(ColorStateList.valueOf(Color.parseColor(z11 ? "#FFFFFFFF" : "#C2BDE8")));
                    }
                    z12 = t1Var.f1316h;
                    strE2 = e(R.string.action_play_busy);
                    if (a2Var.f943j == z12) {
                        launcherActivity3 = launcherActivity2;
                    } else {
                        a2Var.f943j = z12;
                        launcherActivity3 = launcherActivity2;
                        jE = g0.e(context, 150L);
                        if (!z12) {
                            strE2 = a2Var.f936c;
                        }
                        x1Var = new x1(a2Var, strE2, z12);
                        if (jE == 0) {
                            x1Var.a();
                        } else {
                            textView.animate().alpha(0.0f).setDuration(jE / ((long) 2)).setInterpolator(e0.f1022b).withEndAction(new Runnable() { // from class: h.y1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    x1Var.a();
                                    a2Var.f938e.animate().alpha(1.0f).setDuration(jE / ((long) 2)).setInterpolator(e0.f1021a).start();
                                }
                            }).start();
                        }
                    }
                    z13 = bVarB instanceof n1;
                    if (z13) {
                        i12 = 0;
                    } else {
                        i12 = 8;
                    }
                    this.H.setVisibility(i12);
                    if (z21) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    cVar = new k.c(10);
                    if (!z3) {
                        cVar.add(e(R.string.home_note_discord));
                    }
                    if (z7) {
                        if (a.n1.i(launcherActivity3)) {
                            i15 = R.string.home_note_google_guest;
                        } else {
                            i15 = R.string.home_note_google;
                        }
                        cVar.add(e(i15));
                    }
                    k.c cVarC2 = b.b.c(cVar);
                    String strS2 = j.k.S(cVarC2, "\n", null, 62);
                    TextView textView6 = this.G;
                    textView6.setText(strS2);
                    if (z14) {
                        i13 = 8;
                    } else {
                        i13 = 8;
                    }
                    textView6.setVisibility(i13);
                    a.v vVar2 = t1Var.l;
                    z15 = vVar2 instanceof a.r;
                    z16 = vVar2 instanceof a.s;
                    z17 = vVar2 instanceof a.t;
                    if (z15) {
                        i14 = 0;
                    } else {
                        i14 = 0;
                    }
                    this.I.setVisibility(i14);
                    if (!z20) {
                        if (z20) {
                            cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_search), e(e2.c(R.string.home_say_checking)));
                        } else if (z5) {
                            cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_search), e(R.string.home_say_missing));
                        } else {
                            if (bVarB instanceof l1) {
                                cVar3 = new i.c(numValueOf2, e(R.string.home_say_problem));
                            } else if (bVarB instanceof s1) {
                                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_update), e(R.string.home_say_untested));
                            } else if (z13) {
                                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_update), e(R.string.home_say_adapting));
                            } else if (z10 != 0) {
                                cVar3 = new i.c(numValueOf2, e(R.string.home_say_cannot_adapt));
                            } else if (z15) {
                                cVar3 = new i.c(numValueOf2, e(R.string.home_say_crashed));
                            } else if (!z16) {
                                cVar3 = new i.c(numValueOf2, e(R.string.home_say_nomods));
                            } else if (z17) {
                                cVar3 = new i.c(numValueOf2, e(R.string.home_say_nomods_memory));
                            } else if (l != null) {
                                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_phone), e(R.string.home_say_discord_waiting));
                            } else if (z7) {
                                launcherActivity4 = launcherActivity3;
                                if (z3) {
                                    if (z7) {
                                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                    } else {
                                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                    }
                                } else if (z7) {
                                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                } else {
                                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                }
                            } else {
                                launcherActivity4 = launcherActivity3;
                                if (z3) {
                                    if (z7) {
                                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                    } else {
                                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                    }
                                } else if (z7) {
                                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                } else {
                                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                }
                            }
                            cVar2 = cVar3;
                        }
                        launcherActivity4 = launcherActivity3;
                    } else {
                        if (z20) {
                            cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_search), e(e2.c(R.string.home_say_checking)));
                        } else if (z5) {
                            cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_search), e(R.string.home_say_missing));
                        } else {
                            if (bVarB instanceof l1) {
                                cVar3 = new i.c(numValueOf2, e(R.string.home_say_problem));
                            } else if (bVarB instanceof s1) {
                                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_update), e(R.string.home_say_untested));
                            } else if (z13) {
                                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_update), e(R.string.home_say_adapting));
                            } else if (z10 != 0) {
                                cVar3 = new i.c(numValueOf2, e(R.string.home_say_cannot_adapt));
                            } else if (z15) {
                                cVar3 = new i.c(numValueOf2, e(R.string.home_say_crashed));
                            } else if (!z16) {
                                cVar3 = new i.c(numValueOf2, e(R.string.home_say_nomods));
                            } else if (z17) {
                                cVar3 = new i.c(numValueOf2, e(R.string.home_say_nomods_memory));
                            } else if (l != null) {
                                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_phone), e(R.string.home_say_discord_waiting));
                            } else if (z7) {
                                launcherActivity4 = launcherActivity3;
                                if (z3) {
                                    if (z7) {
                                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                    } else {
                                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                    }
                                } else if (z7) {
                                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                } else {
                                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                }
                            } else {
                                launcherActivity4 = launcherActivity3;
                                if (z3) {
                                    if (z7) {
                                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                    } else {
                                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                    }
                                } else if (z7) {
                                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                } else {
                                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                                }
                            }
                            cVar2 = cVar3;
                        }
                        launcherActivity4 = launcherActivity3;
                    }
                    int iIntValue3 = ((Number) cVar2.f1454a).intValue();
                    str7 = (String) cVar2.f1455b;
                    this.r.setPose(iIntValue3);
                    textView2 = this.f1408s;
                    if (!t.e.a(textView2.getText().toString(), str7)) {
                        textView2.setText(str7);
                        if (z19) {
                            textView2.setPivotX(g0.c(launcherActivity4, 16));
                            textView2.setPivotY(textView2.getHeight());
                            textView2.setScaleX(0.85f);
                            textView2.setScaleY(0.85f);
                            textView2.setAlpha(0.4f);
                            textView2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(new OvershootInterpolator(1.6f)).start();
                        }
                    }
                    if (this.L) {
                        this.L = true;
                        w0 w0Var3 = this.f1410u;
                        t tVar3 = this.f1394b;
                        tVar3.l(w0Var3);
                        tVar3.l(this.E);
                    }
                }
                if (h1Var == null) {
                    launcherActivity = launcherActivity5;
                    this.z.a(g2Var6, e(R.string.home_task_game_searching), e(R.string.home_task_game_searching_sub), null, false, z19, null);
                } else {
                    launcherActivity = launcherActivity5;
                    String strE17 = e(R.string.home_task_game_unpacking);
                    int i19 = h1Var.f1082c;
                    this.z.a(g2Var6, strE17, (i19 < 0 || i19 >= 101) ? f(R.string.home_task_game_unpacking_files, Integer.valueOf(h1Var.f1080a), Integer.valueOf(h1Var.f1081b)) : f(R.string.home_task_game_unpacking_sub, Integer.valueOf(i19)), null, false, z19, null);
                }
                g2Var = g2Var6;
                str = "%d:%02d";
                dVar = a.c0.f(launcherActivity2);
            } catch (Throwable th2) {
                dVar = new i.d(th2);
            }
            dVar2 = (dev.crewcore.v3.a) this.f1403k.a();
        } catch (Throwable th3) {
            dVar2 = new i.d(th3);
        }
        z21 = false;
        z = false;
        launcherActivity2 = launcherActivity;
        z2 = bVarB instanceof q1;
        if (z2) {
            strF = f(R.string.home_status_not_installed_advice, e(R.string.action_run_checks));
        } else if (bVarB instanceof l1) {
            switch (((l1) bVarB).f1177b) {
                case f853b:
                case f854c:
                    strF = f(R.string.remedy_send_logs, e(R.string.action_share_logs), LauncherActivity.f792x);
                    break;
                case f855d:
                case f856e:
                    strF = f(R.string.remedy_game_copy_64_bit, e(R.string.action_run_checks));
                    break;
                case f857f:
                case f859h:
                    strF = f(R.string.remedy_reinstall_game, e(R.string.action_run_checks));
                    break;
                case f858g:
                case f860i:
                    strF = f(R.string.remedy_game_updated, e(R.string.action_run_checks));
                    break;
                case f861j:
                case f862k:
                case l:
                    strF = f(R.string.remedy_reinstall_files, e(R.string.action_run_checks));
                    break;
                case f863m:
                    strF = f(R.string.remedy_free_storage, e(R.string.action_run_checks));
                    break;
                case f864n:
                    strF = e(R.string.remedy_64_bit_only);
                    break;
                default:
                    throw new i.b();
            }
        } else {
            strF = "";
        }
        TextView textView7 = this.C;
        textView7.setText(strF);
        text = textView7.getText();
        t.e.d(text, "getText(...)");
        if (text.length() == 0) {
            i5 = 8;
        } else {
            i5 = 0;
        }
        textView7.setVisibility(i5);
        zA = v5.a(launcherActivity2, v5.f510a);
        i2Var = this.A;
        i0 i0Var5 = i2Var.f1112g;
        if (zA) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        i0Var5.setVisibility(i6);
        if (zA) {
            i7 = 8;
        } else {
            i7 = 0;
        }
        this.f1414y.setVisibility(i7);
        if (dVar instanceof i.d) {
            dVar = null;
        }
        t1Var2 = (a.t1) dVar;
        l = (Long) this.f1402j.a();
        if (t1Var2 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        z4 = t1Var.f1317i;
        g2Var2 = g2.f1059a;
        if (z3) {
            String strE18 = e(R.string.home_task_discord_done);
            t.e.b(t1Var2);
            i2Var2 = i2Var;
            z5 = z2;
            this.A.a(g2Var5, strE18, f(R.string.home_task_discord_done_sub, t1Var2.f447a), null, false, z19, null);
            g2Var3 = g2Var5;
            g6Var = g6Var2;
            g2Var4 = g2Var2;
        } else {
            g2Var3 = g2Var5;
            z5 = z2;
            if (l != null) {
                String strE19 = e(R.string.home_task_discord);
                long j5 = 60;
                String strF7 = f(R.string.home_task_discord_waiting_sub, String.format(str, Arrays.copyOf(new Object[]{Long.valueOf(l.longValue() / j5), Long.valueOf(l.longValue() % j5)}, 2)));
                i2Var2 = i2Var;
                g2 g2Var10 = g2Var;
                g6Var = g6Var2;
                this.A.a(g2Var10, strE19, strF7, null, false, z19, null);
                g2Var4 = g2Var2;
            } else {
                i2Var2 = i2Var;
                g6Var = g6Var2;
                if (z4) {
                    g2Var4 = g2Var2;
                    this.A.a(g2Var4, e(R.string.home_task_discord), e(R.string.home_task_discord_later_sub), null, false, z19, null);
                } else {
                    g2Var4 = g2Var2;
                    this.A.a(g2Var4, e(R.string.home_task_discord), e(R.string.home_task_discord_sub), e(R.string.home_task_action_sign_in), false, z19, new v0(this, 4));
                }
            }
        }
        z6 = dVar2 instanceof i.d;
        obj = dev.crewcore.v3.a.f814a;
        if (z6) {
            dVar2 = obj;
        }
        obj2 = (dev.crewcore.v3.a) dVar2;
        if (obj2 != obj) {
            z7 = false;
        } else {
            z7 = false;
        }
        if (obj2 == dev.crewcore.v3.a.f816c) {
            z8 = true;
        } else {
            z8 = false;
        }
        i2Var3 = this.B;
        i0 i0Var6 = i2Var3.f1112g;
        if (z7) {
            i8 = 0;
        } else {
            i8 = 8;
        }
        i0Var6.setVisibility(i8);
        if (z7) {
            if (str9 != null) {
            }
            if (z8) {
                dVar3 = (Long) this.l.a();
                if (dVar3 instanceof i.d) {
                    dVar3 = null;
                }
                l2 = (Long) dVar3;
                String strE110 = e(R.string.home_task_free_on);
                if (l2 != null) {
                    String str13 = DateFormat.getTimeFormat(launcherActivity2).format(new Date(l2.longValue() * 1000));
                    t.e.d(str13, "format(...)");
                    strE3 = f(R.string.home_task_free_on_until, str13);
                } else {
                    strE3 = e(R.string.home_task_free_on_sub);
                }
                i2Var4 = i2Var3;
                this.B.a(g2Var3, strE110, strE3, null, false, z19, null);
            } else {
                i2Var4 = i2Var3;
                this.B.a(g2Var4, f(R.string.home_task_free, str8), e(R.string.home_task_free_sub), e(R.string.home_task_action_turn_on), false, z19, this.f1398f);
            }
        } else {
            i2Var4 = i2Var3;
        }
        if (i2Var2.f1112g.getVisibility() != 0) {
            i9 = 0;
        } else {
            i9 = 0;
        }
        this.D.setVisibility(i9);
        if (a.n1.i(launcherActivity2)) {
            z9 = false;
        } else {
            z9 = false;
        }
        if (z9) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        this.f1413x.setVisibility(i10);
        if (z9) {
            if (z7) {
                i16 = R.string.home_guest_off_body_free;
            } else {
                i16 = R.string.home_guest_off_body;
            }
            this.f1412w.setText(e(i16));
        }
        a2Var = this.F;
        a2Var.getClass();
        context = a2Var.f934a;
        linearLayout = a2Var.f942i;
        textView = a2Var.f938e;
        z1Var = a2Var.f939f;
        f0Var = f0.f1036a;
        z1Var2 = z1.f1445a;
        if (z1Var != z1Var2) {
            a2Var.f939f = z1Var2;
            a2Var.a();
            i.f fVar5 = g0.f1054a;
            if (g0.g(context) != f0Var) {
                linearLayout.setScaleX(0.94f);
                linearLayout.setScaleY(0.94f);
                linearLayout.animate().scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(new OvershootInterpolator(2.2f)).start();
            }
        }
        z10 = bVarB instanceof o1;
        if (z10) {
            i11 = R.string.interop_action_play_vanilla;
        } else {
            i11 = R.string.action_play;
        }
        strE = e(i11);
        a2Var.f936c = strE;
        if (!a2Var.f943j) {
            textView.setText(strE);
        }
        if (t1Var.f1309a) {
            z11 = false;
        } else {
            z11 = false;
        }
        linearLayout.setEnabled(z11);
        i.f fVar6 = g0.f1054a;
        if (z11) {
            str6 = "#FFFFFFFF";
        } else {
            str6 = "#C2BDE8";
        }
        textView.setTextColor(Color.parseColor(str6));
        imageView = a2Var.f940g;
        if (imageView != null) {
            imageView.setImageTintList(ColorStateList.valueOf(Color.parseColor(z11 ? "#FFFFFFFF" : "#C2BDE8")));
        }
        z12 = t1Var.f1316h;
        strE2 = e(R.string.action_play_busy);
        if (a2Var.f943j == z12) {
            launcherActivity3 = launcherActivity2;
        } else {
            a2Var.f943j = z12;
            launcherActivity3 = launcherActivity2;
            jE = g0.e(context, 150L);
            if (!z12) {
                strE2 = a2Var.f936c;
            }
            x1Var = new x1(a2Var, strE2, z12);
            if (jE == 0) {
                x1Var.a();
            } else {
                textView.animate().alpha(0.0f).setDuration(jE / ((long) 2)).setInterpolator(e0.f1022b).withEndAction(new Runnable() { // from class: h.y1
                    @Override // java.lang.Runnable
                    public final void run() {
                        x1Var.a();
                        a2Var.f938e.animate().alpha(1.0f).setDuration(jE / ((long) 2)).setInterpolator(e0.f1021a).start();
                    }
                }).start();
            }
        }
        z13 = bVarB instanceof n1;
        if (z13) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        this.H.setVisibility(i12);
        if (z21) {
            z14 = false;
        } else {
            z14 = false;
        }
        cVar = new k.c(10);
        if (!z3) {
            cVar.add(e(R.string.home_note_discord));
        }
        if (z7) {
            if (a.n1.i(launcherActivity3)) {
                i15 = R.string.home_note_google_guest;
            } else {
                i15 = R.string.home_note_google;
            }
            cVar.add(e(i15));
        }
        k.c cVarC3 = b.b.c(cVar);
        String strS3 = j.k.S(cVarC3, "\n", null, 62);
        TextView textView8 = this.G;
        textView8.setText(strS3);
        if (z14) {
            i13 = 8;
        } else {
            i13 = 8;
        }
        textView8.setVisibility(i13);
        a.v vVar3 = t1Var.l;
        z15 = vVar3 instanceof a.r;
        z16 = vVar3 instanceof a.s;
        z17 = vVar3 instanceof a.t;
        if (z15) {
            i14 = 0;
        } else {
            i14 = 0;
        }
        this.I.setVisibility(i14);
        if (!z20) {
            if (z20) {
                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_search), e(e2.c(R.string.home_say_checking)));
            } else if (z5) {
                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_search), e(R.string.home_say_missing));
            } else {
                if (bVarB instanceof l1) {
                    cVar3 = new i.c(numValueOf2, e(R.string.home_say_problem));
                } else if (bVarB instanceof s1) {
                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_update), e(R.string.home_say_untested));
                } else if (z13) {
                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_update), e(R.string.home_say_adapting));
                } else if (z10 != 0) {
                    cVar3 = new i.c(numValueOf2, e(R.string.home_say_cannot_adapt));
                } else if (z15) {
                    cVar3 = new i.c(numValueOf2, e(R.string.home_say_crashed));
                } else if (!z16) {
                    cVar3 = new i.c(numValueOf2, e(R.string.home_say_nomods));
                } else if (z17) {
                    cVar3 = new i.c(numValueOf2, e(R.string.home_say_nomods_memory));
                } else if (l != null) {
                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_phone), e(R.string.home_say_discord_waiting));
                } else if (z7) {
                    launcherActivity4 = launcherActivity3;
                    if (z3) {
                        if (z7) {
                            cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                        } else {
                            cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                        }
                    } else if (z7) {
                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                    } else {
                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                    }
                } else {
                    launcherActivity4 = launcherActivity3;
                    if (z3) {
                        if (z7) {
                            cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                        } else {
                            cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                        }
                    } else if (z7) {
                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                    } else {
                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                    }
                }
                cVar2 = cVar3;
            }
            launcherActivity4 = launcherActivity3;
        } else {
            if (z20) {
                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_search), e(e2.c(R.string.home_say_checking)));
            } else if (z5) {
                cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_search), e(R.string.home_say_missing));
            } else {
                if (bVarB instanceof l1) {
                    cVar3 = new i.c(numValueOf2, e(R.string.home_say_problem));
                } else if (bVarB instanceof s1) {
                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_update), e(R.string.home_say_untested));
                } else if (z13) {
                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_update), e(R.string.home_say_adapting));
                } else if (z10 != 0) {
                    cVar3 = new i.c(numValueOf2, e(R.string.home_say_cannot_adapt));
                } else if (z15) {
                    cVar3 = new i.c(numValueOf2, e(R.string.home_say_crashed));
                } else if (!z16) {
                    cVar3 = new i.c(numValueOf2, e(R.string.home_say_nomods));
                } else if (z17) {
                    cVar3 = new i.c(numValueOf2, e(R.string.home_say_nomods_memory));
                } else if (l != null) {
                    cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_phone), e(R.string.home_say_discord_waiting));
                } else if (z7) {
                    launcherActivity4 = launcherActivity3;
                    if (z3) {
                        if (z7) {
                            cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                        } else {
                            cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                        }
                    } else if (z7) {
                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                    } else {
                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                    }
                } else {
                    launcherActivity4 = launcherActivity3;
                    if (z3) {
                        if (z7) {
                            cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                        } else {
                            cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                        }
                    } else if (z7) {
                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                    } else {
                        cVar2 = new i.c(Integer.valueOf(R.drawable.mascot_party), e(e2.c(R.string.home_say_all)));
                    }
                }
                cVar2 = cVar3;
            }
            launcherActivity4 = launcherActivity3;
        }
        int iIntValue4 = ((Number) cVar2.f1454a).intValue();
        str7 = (String) cVar2.f1455b;
        this.r.setPose(iIntValue4);
        textView2 = this.f1408s;
        if (!t.e.a(textView2.getText().toString(), str7)) {
            textView2.setText(str7);
            if (z19) {
                textView2.setPivotX(g0.c(launcherActivity4, 16));
                textView2.setPivotY(textView2.getHeight());
                textView2.setScaleX(0.85f);
                textView2.setScaleY(0.85f);
                textView2.setAlpha(0.4f);
                textView2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(new OvershootInterpolator(1.6f)).start();
            }
        }
        if (this.L) {
            this.L = true;
            w0 w0Var4 = this.f1410u;
            t tVar4 = this.f1394b;
            tVar4.l(w0Var4);
            tVar4.l(this.E);
        }
    }

    public final String e(int i2) {
        String string = this.f1393a.getString(i2);
        t.e.d(string, "getString(...)");
        return string;
    }

    public final String f(int i2, Object... objArr) {
        String string = this.f1393a.getString(i2, Arrays.copyOf(objArr, objArr.length));
        t.e.d(string, "getString(...)");
        return string;
    }
}
