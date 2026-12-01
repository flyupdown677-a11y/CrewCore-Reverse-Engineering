package h;

import a.a5;
import a.z4;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;
import java.text.DateFormat;
import java.util.Arrays;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class t0 implements b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LauncherActivity f1294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f1295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f1296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b2 f1297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a5 f1298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a5 f1299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a5 f1300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a5 f1301h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a5 f1302i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z4 f1303j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f1304k;
    public final TextView l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextView f1305m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final FrameLayout f1306n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final FrameLayout f1307o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final FrameLayout f1308p;

    public t0(LauncherActivity launcherActivity, t tVar, b2 b2Var, b2 b2Var2, FrameLayout frameLayout, a5 a5Var, a5 a5Var2, a5 a5Var3, a5 a5Var4, a5 a5Var5, z4 z4Var) {
        t.e.e(tVar, "components");
        t.e.e(b2Var, "technical");
        t.e.e(b2Var2, "about");
        this.f1294a = launcherActivity;
        this.f1295b = tVar;
        this.f1296c = b2Var;
        this.f1297d = b2Var2;
        this.f1298e = a5Var;
        this.f1299f = a5Var2;
        this.f1300g = a5Var3;
        this.f1301h = a5Var4;
        this.f1302i = a5Var5;
        this.f1303j = z4Var;
        a2 a2VarU = t.u(tVar, h(R.string.action_share_logs), Integer.valueOf(R.drawable.ic_share), new q0(this, 0), 4);
        LinearLayout linearLayoutJ = tVar.J(h(R.string.action_run_checks), Integer.valueOf(R.drawable.ic_refresh), new q0(this, 1));
        TextView textViewD = t.d(tVar, "", null, 6);
        this.f1304k = textViewD;
        View viewI = t.I(tVar, i(R.string.help_open_support, LauncherActivity.f792x), Integer.valueOf(R.drawable.ic_open_in_new), null, new q0(this, 2), 4);
        TextView textViewD2 = t.d(tVar, "", "#FF6B73", 4);
        textViewD2.setVisibility(8);
        this.l = textViewD2;
        String strH = h(R.string.technical_details);
        Integer numValueOf = Integer.valueOf(R.drawable.ic_chevron_right);
        View viewI2 = t.I(tVar, strH, null, numValueOf, new q0(this, 3), 2);
        View viewI3 = t.I(tVar, h(R.string.help_row_tutorial), null, numValueOf, new q0(this, 4), 2);
        View viewI4 = t.I(tVar, h(R.string.help_row_about), null, numValueOf, new q0(this, 5), 2);
        View viewF = f(R.string.legal_terms_link, R.string.legal_terms_url);
        View viewF2 = f(R.string.legal_privacy_link, R.string.legal_privacy_url);
        TextView textViewS = tVar.s("", "#9C95D4");
        textViewS.setVisibility(8);
        this.f1305m = textViewS;
        v1 v1Var = new v1(launcherActivity);
        v1Var.setLayoutParams(new LinearLayout.LayoutParams(g0.c(launcherActivity, 86), g0.c(launcherActivity, 83)));
        v1Var.setPose(R.drawable.mascot_help);
        FrameLayout frameLayoutG = g(h(R.string.technical_details), b2Var.c(), null);
        this.f1306n = frameLayoutG;
        FrameLayout frameLayoutG2 = g(h(R.string.help_row_about), b2Var2.c(), frameLayout);
        this.f1307o = frameLayoutG2;
        FrameLayout frameLayout2 = new FrameLayout(launcherActivity);
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        ScrollView scrollView = new ScrollView(launcherActivity);
        LinearLayout linearLayoutH = tVar.h(b.b.x(tVar, launcherActivity, v1Var, h(R.string.nav_help), h(R.string.help_subtitle)), tVar.o(16), a2VarU.f942i, tVar.o(8), t.d(tVar, h(R.string.help_logs_body), null, 6), textViewD2, tVar.o(20), tVar.e(tVar.f(h(R.string.card_title_something_wrong)), tVar.o(8), textViewD, tVar.o(12), linearLayoutJ, tVar.o(4), viewI), tVar.o(20), tVar.B(h(R.string.help_faq_title)), tVar.o(8), d(R.string.help_faq_no_menu_q, i(R.string.help_faq_no_menu_a, h(R.string.nav_home))), tVar.o(8), d(R.string.help_faq_free_chat_q, i(R.string.help_faq_free_chat_a, h(R.string.nav_account))), tVar.o(8), d(R.string.help_faq_slow_q, h(R.string.help_faq_slow_a)), tVar.o(20), tVar.e(tVar.f(h(R.string.help_permissions_title)), tVar.o(4), t.d(tVar, h(R.string.help_permissions_body), null, 6)), tVar.o(20), tVar.B(h(R.string.help_section_more)), tVar.o(8), tVar.e(viewI3, tVar.j(), viewI2, tVar.j(), viewI4, tVar.j(), viewF, tVar.j(), viewF2), tVar.o(8), textViewS, tVar.o(32));
        int iC = g0.c(launcherActivity, g0.i(launcherActivity));
        linearLayoutH.setPadding(iC, g0.c(launcherActivity, 24), iC, g0.c(launcherActivity, 96));
        scrollView.addView(linearLayoutH, tVar.v());
        frameLayout2.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout2.addView(frameLayoutG);
        frameLayout2.addView(frameLayoutG2);
        this.f1308p = frameLayout2;
    }

    @Override // h.b2
    public final void a(t1 t1Var) {
        int i2;
        t.e.e(t1Var, "state");
        this.f1296c.a(t1Var);
        this.f1297d.a(t1Var);
        if (t1Var.f1309a) {
            i2 = R.string.help_situation_checking;
        } else if (t1Var.f1312d != null) {
            i2 = R.string.help_situation_problem;
        } else {
            b.b bVar = t1Var.q;
            if (bVar instanceof e1) {
                i2 = R.string.help_situation_cannot_adapt;
            } else {
                i2 = bVar instanceof d1 ? R.string.help_situation_adapting : R.string.help_situation_ok;
            }
        }
        this.f1304k.setText(h(i2));
        Long l = (Long) this.f1302i.a();
        TextView textView = this.f1305m;
        if (l == null) {
            textView.setVisibility(8);
        } else {
            textView.setText(i(R.string.legal_accepted_on, DateFormat.getDateInstance(2, this.f1294a.getResources().getConfiguration().getLocales().get(0)).format(new Date(l.longValue()))));
            textView.setVisibility(0);
        }
    }

    @Override // h.b2
    public final View c() {
        return this.f1308p;
    }

    public final LinearLayout d(int i2, String str) {
        String strH = h(i2);
        t tVar = this.f1295b;
        return t.m(tVar, strH, null, t.d(tVar, str, "#C2BDE8", 4), 110);
    }

    public final void e(FrameLayout frameLayout) {
        i.f fVar = g0.f1054a;
        LauncherActivity launcherActivity = this.f1294a;
        long jE = g0.e(launcherActivity, 230L);
        if (jE == 0) {
            frameLayout.setVisibility(8);
        } else {
            frameLayout.animate().alpha(0.0f).translationX(g0.d(launcherActivity, 16)).setDuration(jE).setInterpolator(e0.f1022b).withEndAction(new a.l1(9, frameLayout)).start();
        }
    }

    public final LinearLayout f(int i2, final int i3) {
        LinearLayout linearLayoutI = t.I(this.f1295b, h(i2), null, Integer.valueOf(R.drawable.ic_open_in_new), new s.a() { // from class: h.s0
            @Override // s.a
            public final Object a() {
                int i4 = i3;
                t0 t0Var = this.f1283a;
                String strH = t0Var.h(i4);
                if (!b.b.s(t0Var.f1294a, strH)) {
                    t0Var.f1303j.c(t0Var.i(R.string.browser_unavailable_for, y.i.N(y.i.F(strH, "://", strH), '/')));
                }
                return i.h.f1461a;
            }
        }, 2);
        linearLayoutI.setContentDescription(i(R.string.legal_opens_browser, h(i2)));
        return linearLayoutI;
    }

    public final FrameLayout g(String str, final View view, View view2) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        LauncherActivity launcherActivity = this.f1294a;
        FrameLayout frameLayout = new FrameLayout(launcherActivity);
        i.f fVar = g0.f1054a;
        frameLayout.setBackgroundColor(Color.parseColor("#120E2E"));
        frameLayout.setVisibility(8);
        frameLayout.setClickable(true);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        String strH = h(R.string.action_back);
        Integer numValueOf = Integer.valueOf(R.drawable.ic_arrow_back);
        q0 q0Var = new q0(this, 6);
        t tVar = this.f1295b;
        LinearLayout linearLayoutI = t.I(tVar, strH, numValueOf, null, q0Var, 4);
        linearLayoutI.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        t tVar2 = this.f1295b;
        LinearLayout linearLayoutH = tVar.h(linearLayoutI, tVar2.o(4), tVar2.A(str, false));
        int iC = g0.c(launcherActivity, g0.i(launcherActivity));
        linearLayoutH.setPadding(iC, g0.c(launcherActivity, 16), iC, 0);
        frameLayout.addView(linearLayoutH, new FrameLayout.LayoutParams(-1, -2));
        final FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = g0.c(launcherActivity, 88);
        frameLayout.addView(view, layoutParams);
        linearLayoutH.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: h.r0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                int i10 = i5 - i3;
                if (i10 == i9 - i7) {
                    return;
                }
                FrameLayout.LayoutParams layoutParams2 = layoutParams;
                if (layoutParams2.topMargin != i10) {
                    layoutParams2.topMargin = i10;
                    View view4 = view;
                    view4.post(new a.q1(view4, layoutParams2, 9));
                }
            }
        });
        if (view2 != null) {
            ViewParent parent2 = view2.getParent();
            ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(view2);
            }
            frameLayout.addView(view2, new FrameLayout.LayoutParams(-1, -1));
        }
        view.setVisibility(0);
        return frameLayout;
    }

    public final String h(int i2) {
        String string = this.f1294a.getString(i2);
        t.e.d(string, "getString(...)");
        return string;
    }

    public final String i(int i2, Object... objArr) {
        String string = this.f1294a.getString(i2, Arrays.copyOf(objArr, objArr.length));
        t.e.d(string, "getString(...)");
        return string;
    }

    public final void j(FrameLayout frameLayout) {
        frameLayout.setVisibility(0);
        i.f fVar = g0.f1054a;
        LauncherActivity launcherActivity = this.f1294a;
        long jE = g0.e(launcherActivity, 230L);
        if (jE == 0) {
            return;
        }
        frameLayout.setAlpha(0.0f);
        frameLayout.setTranslationX(g0.d(launcherActivity, 16));
        frameLayout.animate().alpha(1.0f).translationX(0.0f).setDuration(jE).setInterpolator(e0.f1021a).start();
    }
}
