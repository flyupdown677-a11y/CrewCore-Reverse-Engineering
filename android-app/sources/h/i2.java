package h;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.crewcore.v3.LauncherActivity;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f1106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h2 f1107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f1108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f1109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s.a f1110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f1111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i0 f1112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f1113h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1114i;

    public i2(LauncherActivity launcherActivity, t tVar, int i2) {
        t.e.e(tVar, "components");
        this.f1106a = tVar;
        h2 h2Var = new h2(launcherActivity);
        h2.a(h2Var, g2.f1059a, String.valueOf(i2), false, 4);
        this.f1107b = h2Var;
        TextView textView = new TextView(launcherActivity);
        i.f fVar = g0.f1054a;
        textView.setTextColor(Color.parseColor("#F4F2FF"));
        Typeface typefaceCreate = g0.f1057d;
        if (typefaceCreate == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                Typeface typeface = Typeface.SANS_SERIF;
                typefaceCreate = Typeface.create(Typeface.SANS_SERIF, 600, false);
                t.e.b(typefaceCreate);
            } else {
                Object objA = g0.f1054a.a();
                t.e.d(objA, "getValue(...)");
                typefaceCreate = (Typeface) objA;
            }
        }
        textView.setTypeface(typefaceCreate);
        textView.setTextSize(16.0f);
        textView.setIncludeFontPadding(false);
        this.f1108c = textView;
        TextView textView2 = new TextView(launcherActivity);
        textView2.setTextColor(Color.parseColor("#C2BDE8"));
        textView2.setTypeface(g0.h());
        textView2.setTextSize(13.0f);
        Context context = textView2.getContext();
        t.e.d(context, "getContext(...)");
        textView2.setPadding(0, g0.c(context, 3), 0, 0);
        this.f1109d = textView2;
        TextView textView3 = new TextView(launcherActivity);
        textView3.setTypeface(g0.f());
        textView3.setTextSize(15.0f);
        textView3.setGravity(17);
        textView3.setClickable(true);
        textView3.setFocusable(true);
        textView3.setStateListAnimator(tVar.t());
        Context context2 = textView3.getContext();
        t.e.d(context2, "getContext(...)");
        textView3.setMinHeight(g0.c(context2, 40));
        Context context3 = textView3.getContext();
        t.e.d(context3, "getContext(...)");
        textView3.setMinWidth(g0.c(context3, 72));
        Context context4 = textView3.getContext();
        t.e.d(context4, "getContext(...)");
        int iC = g0.c(context4, 14);
        Context context5 = textView3.getContext();
        t.e.d(context5, "getContext(...)");
        int iC2 = g0.c(context5, 6);
        Context context6 = textView3.getContext();
        t.e.d(context6, "getContext(...)");
        textView3.setPadding(iC, iC2, iC, tVar.D() + g0.c(context6, 6));
        textView3.setOnClickListener(new j(1, this));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        Context context7 = textView3.getContext();
        t.e.d(context7, "getContext(...)");
        layoutParams.leftMargin = g0.c(context7, 12);
        textView3.setLayoutParams(layoutParams);
        this.f1111f = textView3;
        i0 i0Var = new i0(launcherActivity);
        i0Var.setOrientation(0);
        i0Var.setGravity(16);
        Context context8 = i0Var.getContext();
        t.e.d(context8, "getContext(...)");
        int iC3 = g0.c(context8, 12);
        i0Var.setPadding(iC3, iC3, iC3, iC3);
        Context context9 = i0Var.getContext();
        t.e.d(context9, "getContext(...)");
        i0Var.setMinimumHeight(g0.c(context9, 64));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        Context context10 = i0Var.getContext();
        t.e.d(context10, "getContext(...)");
        layoutParams2.topMargin = g0.c(context10, 8);
        i0Var.setLayoutParams(layoutParams2);
        i0Var.addView(h2Var);
        LinearLayout linearLayout = new LinearLayout(i0Var.getContext());
        linearLayout.setOrientation(1);
        Context context11 = linearLayout.getContext();
        t.e.d(context11, "getContext(...)");
        linearLayout.setPadding(g0.c(context11, 12), 0, 0, 0);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2);
        layoutParams3.weight = 1.0f;
        linearLayout.setLayoutParams(layoutParams3);
        i0Var.addView(linearLayout);
        i0Var.addView(textView3);
        this.f1112g = i0Var;
    }

    public final void a(g2 g2Var, String str, String str2, String str3, boolean z, boolean z2, s.a aVar) {
        h2.a(this.f1107b, g2Var, null, z2, 2);
        this.f1108c.setText(str);
        this.f1109d.setText(str2);
        this.f1110e = aVar;
        boolean zA = t.e.a(str3, this.f1114i);
        t tVar = this.f1106a;
        if (!zA || !Boolean.valueOf(z).equals(this.f1113h)) {
            int i2 = str3 == null ? 8 : 0;
            TextView textView = this.f1111f;
            textView.setVisibility(i2);
            textView.setText(str3 != null ? str3 : "");
            if (z) {
                Set set = t.f1291b;
                textView.setBackground(tVar.E(16, "#7C3AED", "#6526D1", "#0B0920"));
                i.f fVar = g0.f1054a;
                textView.setTextColor(Color.parseColor("#FFFFFFFF"));
            } else {
                textView.setBackground(tVar.E(16, "#2E2766", "#262058", "#7068C4"));
                i.f fVar2 = g0.f1054a;
                textView.setTextColor(Color.parseColor("#F4F2FF"));
            }
        }
        boolean zEquals = Boolean.valueOf(z).equals(this.f1113h);
        i0 i0Var = this.f1112g;
        if (!zEquals) {
            i0Var.setBackground(z ? tVar.y(16, "#262058", "#7C3AED") : tVar.y(16, "#262058", null));
            i0Var.setGlowing(z);
        }
        this.f1113h = Boolean.valueOf(z);
        this.f1114i = str3;
        i0Var.setContentDescription(str + ". " + str2);
    }
}
