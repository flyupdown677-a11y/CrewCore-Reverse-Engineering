package h;

import a.a5;
import a.g6;
import a.w6;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m2 implements b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LauncherActivity f1185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f1186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a5 f1187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a5 f1188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f1190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f1191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f1192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearLayout f1193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinearLayout f1194j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinearLayout f1195k;
    public final LinearLayout l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinearLayout f1196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final View f1197n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TextView f1198o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TextView f1199p;
    public final TextView q;
    public final ScrollView r;

    public m2(LauncherActivity launcherActivity, t tVar, a5 a5Var, a5 a5Var2) {
        t.e.e(tVar, "components");
        this.f1185a = launcherActivity;
        this.f1186b = tVar;
        this.f1187c = a5Var;
        this.f1188d = a5Var2;
        String strD = d(R.string.value_placeholder);
        this.f1189e = strD;
        TextView textView = new TextView(launcherActivity);
        i.f fVar = g0.f1054a;
        textView.setTextColor(Color.parseColor("#9C95D4"));
        textView.setTypeface(g0.f());
        textView.setTextSize(13.0f);
        this.f1190f = textView;
        TextView textViewH = tVar.H("");
        this.f1191g = textViewH;
        final int i2 = 1;
        LinearLayout linearLayoutM = t.m(tVar, d(R.string.tools_startup_title), d(R.string.tools_startup_subtitle), tVar.h(tVar.o(12), textViewH), 72);
        View childAt = linearLayoutM.getChildAt(0);
        t.e.c(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) childAt;
        linearLayout.addView(textView, linearLayout.getChildCount() - 1);
        LinearLayout linearLayoutQ = t.q(tVar, d(R.string.tools_target_app_id), strD);
        this.f1192h = linearLayoutQ;
        LinearLayout linearLayoutQ2 = t.q(tVar, d(R.string.tools_target_version), strD);
        this.f1193i = linearLayoutQ2;
        LinearLayout linearLayoutQ3 = t.q(tVar, d(R.string.tools_target_architecture), strD);
        this.f1194j = linearLayoutQ3;
        LinearLayout linearLayoutQ4 = t.q(tVar, d(R.string.tools_target_unity), strD);
        this.f1195k = linearLayoutQ4;
        LinearLayout linearLayoutQ5 = t.q(tVar, d(R.string.tools_target_certificate), strD);
        this.l = linearLayoutQ5;
        LinearLayout linearLayoutQ6 = t.q(tVar, d(R.string.tools_target_tested_against), strD);
        this.f1196m = linearLayoutQ6;
        LinearLayout linearLayoutM2 = t.m(tVar, d(R.string.tools_target_title), d(R.string.tools_target_subtitle), tVar.h(tVar.o(8), linearLayoutQ, linearLayoutQ2, linearLayoutQ3, linearLayoutQ4, linearLayoutQ5, linearLayoutQ6), 108);
        View viewK = t.k(tVar);
        this.f1197n = viewK;
        TextView textViewS = tVar.s("", "#9C95D4");
        this.f1198o = textViewS;
        TextView textViewH2 = tVar.H("");
        this.f1199p = textViewH2;
        LinearLayout linearLayoutM3 = t.m(tVar, d(R.string.tools_mod_files_title), d(R.string.tools_mod_files_subtitle), tVar.h(tVar.o(12), textViewS, tVar.o(8), textViewH2), 108);
        View childAt2 = linearLayoutM3.getChildAt(0);
        t.e.c(childAt2, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout2 = (LinearLayout) childAt2;
        ViewGroup.LayoutParams layoutParams = viewK.getLayoutParams();
        t.e.c(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).rightMargin = g0.c(launcherActivity, 8);
        linearLayout2.addView(viewK, linearLayout2.getChildCount() - 1);
        t.d(tVar, d(R.string.tools_runtime_idle), "#C2BDE8", 4);
        final int i3 = 0;
        tVar.J(d(R.string.tools_runtime_action), null, new s.a(this) { // from class: h.l2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ m2 f1179b;

            {
                this.f1179b = this;
            }

            @Override // s.a
            public final Object a() {
                switch (i3) {
                    case 0:
                        this.f1179b.f1187c.a();
                        break;
                    default:
                        this.f1179b.f1188d.a();
                        break;
                }
                return i.h.f1461a;
            }
        });
        LinearLayout linearLayoutE = tVar.e(tVar.f(d(R.string.tools_logs_title)), tVar.o(4), tVar.s(d(R.string.tools_logs_body), "#9C95D4"), tVar.o(12), tVar.J(d(R.string.action_share_logs), Integer.valueOf(R.drawable.ic_share), new s.a(this) { // from class: h.l2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ m2 f1179b;

            {
                this.f1179b = this;
            }

            @Override // s.a
            public final Object a() {
                switch (i2) {
                    case 0:
                        this.f1179b.f1187c.a();
                        break;
                    default:
                        this.f1179b.f1188d.a();
                        break;
                }
                return i.h.f1461a;
            }
        }));
        TextView textViewH3 = tVar.H("");
        this.q = textViewH3;
        LinearLayout linearLayoutM4 = t.m(tVar, d(R.string.tools_build_title), d(R.string.tools_build_subtitle), tVar.h(tVar.o(12), textViewH3), 108);
        ScrollView scrollView = new ScrollView(launcherActivity);
        scrollView.setFillViewport(true);
        scrollView.setClipToPadding(false);
        View[] viewArr = (View[]) j.l.G(linearLayoutM, tVar.o(12), linearLayoutM2, tVar.o(12), linearLayoutM3, tVar.o(12), null, null, linearLayoutE, tVar.o(12), linearLayoutM4, tVar.o(32)).toArray(new View[0]);
        LinearLayout linearLayoutH = tVar.h((View[]) Arrays.copyOf(viewArr, viewArr.length));
        int iC = g0.c(launcherActivity, g0.i(launcherActivity));
        linearLayoutH.setPadding(iC, g0.c(launcherActivity, 24), iC, g0.c(launcherActivity, 96));
        scrollView.addView(linearLayoutH);
        this.r = scrollView;
    }

    public static void e(LinearLayout linearLayout, String str) {
        View childAt = linearLayout.getChildAt(1);
        t.e.c(childAt, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) childAt;
        textView.setText(str);
        i.f fVar = g0.f1054a;
        textView.setTextColor(Color.parseColor("#F4F2FF"));
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:106:0x021b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0223  */
    /* JADX WARN: Code duplicated, block: B:111:0x022f  */
    /* JADX WARN: Code duplicated, block: B:116:0x024e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0252  */
    /* JADX WARN: Code duplicated, block: B:121:0x0263  */
    /* JADX WARN: Code duplicated, block: B:129:0x0285  */
    /* JADX WARN: Code duplicated, block: B:130:0x0288  */
    /* JADX WARN: Code duplicated, block: B:133:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:134:0x02c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:138:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:71:0x014c  */
    /* JADX WARN: Code duplicated, block: B:75:0x016d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0170  */
    /* JADX WARN: Code duplicated, block: B:79:0x018e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0191  */
    /* JADX WARN: Code duplicated, block: B:82:0x0195  */
    /* JADX WARN: Code duplicated, block: B:83:0x0198  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:97:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ea  */
    @Override // h.b2
    public final void a(t1 t1Var) {
        int i2;
        String str;
        String strName;
        String strName2;
        String strName3;
        String str2;
        String string;
        String str3;
        String str4;
        String strConcat;
        String str5;
        String str6;
        boolean z;
        String str7;
        String str8;
        f.d dVar;
        String str9;
        f.d dVar2;
        String strT;
        StringBuilder sb;
        String str10;
        String str11;
        String strName4;
        StringBuilder sb2;
        String str12;
        long j2;
        String str13;
        String str14;
        String strConcat2;
        String str15;
        List list;
        String str16;
        List list2;
        f.d dVar3;
        t.e.e(t1Var, "state");
        boolean z2 = t1Var.f1315g;
        String str17 = t1Var.f1314f;
        boolean z3 = t1Var.f1313e;
        w6 w6Var = t1Var.f1311c;
        g6 g6Var = t1Var.f1310b;
        boolean z4 = t1Var.f1309a;
        f.d dVar4 = t1Var.f1312d;
        if (z4) {
            i2 = R.string.tools_state_checking;
        } else {
            i2 = dVar4 == null ? R.string.tools_state_all_good : R.string.tools_state_problem;
        }
        String strD = d(i2);
        if (z4) {
            str = "#62D8F3";
        } else {
            str = dVar4 == null ? "#3FD07A" : "#FF6B73";
        }
        TextView textView = this.f1190f;
        textView.setText(strD);
        t tVar = this.f1186b;
        tVar.getClass();
        int currentTextColor = textView.getCurrentTextColor();
        i.f fVar = g0.f1054a;
        tVar.b(currentTextColor, Color.parseColor(str), new a.z(8, textView));
        StringBuilder sb3 = new StringBuilder();
        String str18 = "-";
        if (g6Var == null || (dVar3 = g6Var.f167a) == null || (strName = dVar3.name()) == null) {
            strName = "-";
        }
        sb3.append("game     ".concat(strName));
        sb3.append('\n');
        if (w6Var == null || (strName2 = w6Var.f525a.name()) == null) {
            strName2 = "-";
        }
        sb3.append("modfiles ".concat(strName2));
        sb3.append('\n');
        if (dVar4 == null || (strName3 = dVar4.name()) == null) {
            strName3 = "none";
        }
        sb3.append("blocking ".concat(strName3));
        String string2 = sb3.toString();
        t.e.d(string2, "toString(...)");
        this.f1191g.setText(string2);
        String str19 = this.f1189e;
        if (g6Var == null || (str2 = g6Var.f168b) == null) {
            str2 = str19;
        }
        e(this.f1192h, str2);
        String str20 = "getString(...)";
        LauncherActivity launcherActivity = this.f1185a;
        if (g6Var != null) {
            String strD2 = g6Var.f170d;
            if (strD2 == null) {
                strD2 = d(R.string.value_unknown_short);
            }
            string = launcherActivity.getString(R.string.home_env_version_value, Arrays.copyOf(new Object[]{strD2, Long.valueOf(g6Var.f171e)}, 2));
            str20 = "getString(...)";
            t.e.d(string, str20);
        } else {
            string = str19;
        }
        e(this.f1193i, string);
        if (g6Var == null || (list2 = g6Var.f177k) == null || (str3 = (String) j.k.R(list2)) == null) {
            str3 = str19;
        }
        e(this.f1194j, str3);
        if (g6Var == null || (str4 = g6Var.f178m) == null) {
            str4 = str19;
        }
        e(this.f1195k, str4);
        if (g6Var != null && (str16 = g6Var.l) != null) {
            strConcat = y.i.K(16, str16).concat("...");
            if (strConcat == null) {
            }
            e(this.l, strConcat);
            if (g6Var == null && t.e.a(g6Var.f170d, "2026.11.3")) {
                str5 = "#FF6B73";
                str6 = "#3FD07A";
                z = g6Var.f171e == 7616;
                str7 = str5;
                String string3 = launcherActivity.getString(R.string.tools_target_tested_value, Arrays.copyOf(new Object[]{"2026.11.3", 7616L, "2022.3.62f3"}, 3));
                t.e.d(string3, str20);
                if (z) {
                    str8 = str6;
                } else {
                    str8 = "#F7C531";
                }
                View childAt = this.f1196m.getChildAt(1);
                t.e.c(childAt, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView2 = (TextView) childAt;
                textView2.setText(string3);
                textView2.setTextColor(Color.parseColor(str8));
                dVar = f.d.f853b;
                if (w6Var == null) {
                    str9 = "#9C95D4";
                } else if (w6Var.f525a == dVar) {
                    str9 = str6;
                } else {
                    str9 = str7;
                }
                tVar.n(this.f1197n, str9);
                if (w6Var == null) {
                    strT = d(R.string.tools_mod_files_unchecked);
                } else {
                    dVar2 = w6Var.f525a;
                    if (dVar2 == dVar) {
                        strT = d(R.string.tools_mod_files_ok);
                    } else {
                        strT = b.b.t(launcherActivity, dVar2);
                    }
                }
                this.f1198o.setText(strT);
                sb = new StringBuilder();
                if (z3) {
                    str10 = "loaded";
                } else {
                    str10 = "unavailable";
                }
                sb.append("engine   ".concat(str10));
                sb.append('\n');
                if (str17 != null) {
                    sb.append("failure  ".concat(str17));
                    sb.append('\n');
                }
                if (g6Var != null || (list = g6Var.f177k) == null || (str11 = (String) j.k.R(list)) == null) {
                    str11 = "-";
                }
                sb.append("cpu      ".concat(str11));
                sb.append('\n');
                sb.append("booted   " + z2);
                sb.append('\n');
                if (w6Var != null || (strName4 = w6Var.f525a.name()) == null) {
                    strName4 = "-";
                }
                sb.append("state    ".concat(strName4));
                if (w6Var != null && (str15 = w6Var.f528d) != null) {
                    sb.append('\n');
                    sb.append(str15);
                }
                String string4 = sb.toString();
                t.e.d(string4, "toString(...)");
                this.f1199p.setText(string4);
                sb2 = new StringBuilder();
                if (g6Var != null || (str12 = g6Var.f168b) == null) {
                    str12 = "-";
                }
                sb2.append("package  ".concat(str12));
                sb2.append('\n');
                if (g6Var != null && (str14 = g6Var.l) != null && (strConcat2 = y.i.K(24, str14).concat("...")) != null) {
                    str18 = strConcat2;
                }
                sb2.append("cert     ".concat(str18));
                sb2.append('\n');
                if (g6Var != null) {
                    j2 = g6Var.f173g;
                } else {
                    j2 = 0;
                }
                sb2.append("apk size " + j2 + " bytes");
                sb2.append('\n');
                sb2.append(String.format("features 0x%08X", Arrays.copyOf(new Object[]{4}, 1)));
                sb2.append("\nvariant  googleGameAuthInternal/release\nversion  3.15-google-game-auth\n");
                if (z3) {
                    str17 = "loaded";
                } else if (str17 == null) {
                    str17 = "unavailable";
                }
                sb2.append("engine   ".concat(str17));
                sb2.append('\n');
                sb2.append("booted   " + z2);
                if (g6Var != null && (str13 = g6Var.f179n) != null) {
                    sb2.append('\n');
                    sb2.append("detail   ".concat(str13));
                }
                String string5 = sb2.toString();
                t.e.d(string5, "toString(...)");
                this.q.setText(string5);
            }
            str5 = "#FF6B73";
            str6 = "#3FD07A";
            str7 = str5;
            String string6 = launcherActivity.getString(R.string.tools_target_tested_value, Arrays.copyOf(new Object[]{"2026.11.3", 7616L, "2022.3.62f3"}, 3));
            t.e.d(string6, str20);
            if (z) {
                str8 = str6;
            } else {
                str8 = "#F7C531";
            }
            View childAt2 = this.f1196m.getChildAt(1);
            t.e.c(childAt2, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView3 = (TextView) childAt2;
            textView3.setText(string6);
            textView3.setTextColor(Color.parseColor(str8));
            dVar = f.d.f853b;
            if (w6Var == null) {
                str9 = "#9C95D4";
            } else if (w6Var.f525a == dVar) {
                str9 = str6;
            } else {
                str9 = str7;
            }
            tVar.n(this.f1197n, str9);
            if (w6Var == null) {
                strT = d(R.string.tools_mod_files_unchecked);
            } else {
                dVar2 = w6Var.f525a;
                if (dVar2 == dVar) {
                    strT = d(R.string.tools_mod_files_ok);
                } else {
                    strT = b.b.t(launcherActivity, dVar2);
                }
            }
            this.f1198o.setText(strT);
            sb = new StringBuilder();
            if (z3) {
                str10 = "loaded";
            } else {
                str10 = "unavailable";
            }
            sb.append("engine   ".concat(str10));
            sb.append('\n');
            if (str17 != null) {
                sb.append("failure  ".concat(str17));
                sb.append('\n');
            }
            if (g6Var != null) {
                str11 = "-";
            } else {
                str11 = "-";
            }
            sb.append("cpu      ".concat(str11));
            sb.append('\n');
            sb.append("booted   " + z2);
            sb.append('\n');
            if (w6Var != null) {
                strName4 = "-";
            } else {
                strName4 = "-";
            }
            sb.append("state    ".concat(strName4));
            if (w6Var != null) {
                sb.append('\n');
                sb.append(str15);
            }
            String string7 = sb.toString();
            t.e.d(string7, "toString(...)");
            this.f1199p.setText(string7);
            sb2 = new StringBuilder();
            if (g6Var != null) {
                str12 = "-";
            } else {
                str12 = "-";
            }
            sb2.append("package  ".concat(str12));
            sb2.append('\n');
            if (g6Var != null) {
                str18 = strConcat2;
            }
            sb2.append("cert     ".concat(str18));
            sb2.append('\n');
            if (g6Var != null) {
                j2 = g6Var.f173g;
            } else {
                j2 = 0;
            }
            sb2.append("apk size " + j2 + " bytes");
            sb2.append('\n');
            sb2.append(String.format("features 0x%08X", Arrays.copyOf(new Object[]{4}, 1)));
            sb2.append("\nvariant  googleGameAuthInternal/release\nversion  3.15-google-game-auth\n");
            if (z3) {
                str17 = "loaded";
            } else if (str17 == null) {
                str17 = "unavailable";
            }
            sb2.append("engine   ".concat(str17));
            sb2.append('\n');
            sb2.append("booted   " + z2);
            if (g6Var != null) {
                sb2.append('\n');
                sb2.append("detail   ".concat(str13));
            }
            String string8 = sb2.toString();
            t.e.d(string8, "toString(...)");
            this.q.setText(string8);
        }
        strConcat = str19;
        e(this.l, strConcat);
        if (g6Var == null) {
            str5 = "#FF6B73";
            str6 = "#3FD07A";
        } else {
            str5 = "#FF6B73";
            str6 = "#3FD07A";
        }
        str7 = str5;
        String string9 = launcherActivity.getString(R.string.tools_target_tested_value, Arrays.copyOf(new Object[]{"2026.11.3", 7616L, "2022.3.62f3"}, 3));
        t.e.d(string9, str20);
        if (z) {
            str8 = str6;
        } else {
            str8 = "#F7C531";
        }
        View childAt3 = this.f1196m.getChildAt(1);
        t.e.c(childAt3, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView4 = (TextView) childAt3;
        textView4.setText(string9);
        textView4.setTextColor(Color.parseColor(str8));
        dVar = f.d.f853b;
        if (w6Var == null) {
            str9 = "#9C95D4";
        } else if (w6Var.f525a == dVar) {
            str9 = str6;
        } else {
            str9 = str7;
        }
        tVar.n(this.f1197n, str9);
        if (w6Var == null) {
            strT = d(R.string.tools_mod_files_unchecked);
        } else {
            dVar2 = w6Var.f525a;
            if (dVar2 == dVar) {
                strT = d(R.string.tools_mod_files_ok);
            } else {
                strT = b.b.t(launcherActivity, dVar2);
            }
        }
        this.f1198o.setText(strT);
        sb = new StringBuilder();
        if (z3) {
            str10 = "loaded";
        } else {
            str10 = "unavailable";
        }
        sb.append("engine   ".concat(str10));
        sb.append('\n');
        if (str17 != null) {
            sb.append("failure  ".concat(str17));
            sb.append('\n');
        }
        if (g6Var != null) {
            str11 = "-";
        } else {
            str11 = "-";
        }
        sb.append("cpu      ".concat(str11));
        sb.append('\n');
        sb.append("booted   " + z2);
        sb.append('\n');
        if (w6Var != null) {
            strName4 = "-";
        } else {
            strName4 = "-";
        }
        sb.append("state    ".concat(strName4));
        if (w6Var != null) {
            sb.append('\n');
            sb.append(str15);
        }
        String string10 = sb.toString();
        t.e.d(string10, "toString(...)");
        this.f1199p.setText(string10);
        sb2 = new StringBuilder();
        if (g6Var != null) {
            str12 = "-";
        } else {
            str12 = "-";
        }
        sb2.append("package  ".concat(str12));
        sb2.append('\n');
        if (g6Var != null) {
            str18 = strConcat2;
        }
        sb2.append("cert     ".concat(str18));
        sb2.append('\n');
        if (g6Var != null) {
            j2 = g6Var.f173g;
        } else {
            j2 = 0;
        }
        sb2.append("apk size " + j2 + " bytes");
        sb2.append('\n');
        sb2.append(String.format("features 0x%08X", Arrays.copyOf(new Object[]{4}, 1)));
        sb2.append("\nvariant  googleGameAuthInternal/release\nversion  3.15-google-game-auth\n");
        if (z3) {
            str17 = "loaded";
        } else if (str17 == null) {
            str17 = "unavailable";
        }
        sb2.append("engine   ".concat(str17));
        sb2.append('\n');
        sb2.append("booted   " + z2);
        if (g6Var != null) {
            sb2.append('\n');
            sb2.append("detail   ".concat(str13));
        }
        String string11 = sb2.toString();
        t.e.d(string11, "toString(...)");
        this.q.setText(string11);
    }

    @Override // h.b2
    public final View c() {
        return this.r;
    }

    public final String d(int i2) {
        String string = this.f1185a.getString(i2);
        t.e.d(string, "getString(...)");
        return string;
    }
}
