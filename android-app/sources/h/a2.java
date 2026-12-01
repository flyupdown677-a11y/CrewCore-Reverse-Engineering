package h;

import android.content.Context;
import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s.a f937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z1 f939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d0 f941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearLayout f942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f943j;

    public a2(Context context, t tVar, String str, Integer num, s.a aVar, z1 z1Var) {
        ImageView imageViewP;
        t.e.e(context, "context");
        t.e.e(tVar, "components");
        t.e.e(str, "label");
        this.f934a = context;
        this.f935b = tVar;
        this.f936c = str;
        this.f937d = aVar;
        TextView textView = new TextView(context);
        textView.setText(this.f936c);
        i.f fVar = g0.f1054a;
        textView.setTextColor(Color.parseColor("#FFFFFFFF"));
        textView.setTypeface(g0.b());
        textView.setTextSize(21.0f);
        textView.setIncludeFontPadding(false);
        this.f938e = textView;
        this.f939f = z1Var;
        if (num != null) {
            imageViewP = t.p(tVar, num.intValue(), "#FFFFFFFF", 20);
            ViewGroup.LayoutParams layoutParams = imageViewP.getLayoutParams();
            t.e.c(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            Context context2 = imageViewP.getContext();
            t.e.d(context2, "getContext(...)");
            ((LinearLayout.LayoutParams) layoutParams).rightMargin = g0.c(context2, 8);
        } else {
            imageViewP = null;
        }
        this.f940g = imageViewP;
        d0 d0Var = new d0(tVar.f1293a);
        d0Var.setTint(Color.parseColor("#FFFFFFFF"));
        Context context3 = d0Var.getContext();
        t.e.d(context3, "getContext(...)");
        int iC = g0.c(context3, 18);
        Context context4 = d0Var.getContext();
        t.e.d(context4, "getContext(...)");
        d0Var.setLayoutParams(new LinearLayout.LayoutParams(iC, g0.c(context4, 18)));
        d0Var.setVisibility(8);
        ViewGroup.LayoutParams layoutParams2 = d0Var.getLayoutParams();
        t.e.c(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        Context context5 = d0Var.getContext();
        t.e.d(context5, "getContext(...)");
        ((LinearLayout.LayoutParams) layoutParams2).rightMargin = g0.c(context5, 8);
        this.f941h = d0Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        int i2 = 1;
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        Context context6 = linearLayout.getContext();
        t.e.d(context6, "getContext(...)");
        linearLayout.setMinimumHeight(g0.c(context6, 64));
        Context context7 = linearLayout.getContext();
        t.e.d(context7, "getContext(...)");
        int iC2 = g0.c(context7, 12);
        linearLayout.setPadding(linearLayout.getPaddingLeft(), iC2, linearLayout.getPaddingRight(), tVar.D() + iC2);
        linearLayout.addView(d0Var);
        if (imageViewP != null) {
            linearLayout.addView(imageViewP);
        }
        linearLayout.addView(textView);
        linearLayout.setOnClickListener(new a.x2(this, linearLayout, i2));
        this.f942i = linearLayout;
        a();
        linearLayout.setStateListAnimator(tVar.t());
    }

    public final void a() {
        String str;
        String str2;
        z1 z1Var = this.f939f;
        z1 z1Var2 = z1.f1445a;
        if (z1Var == z1Var2) {
            List list = e2.f1025a;
            int iOrdinal = e2.f1026b.ordinal();
            if (iOrdinal == 0) {
                str = "#D12E2E";
            } else if (iOrdinal == 1) {
                str = "#C2410C";
            } else if (iOrdinal == 2) {
                str = "#15803D";
            } else {
                if (iOrdinal != 3) {
                    throw new i.b();
                }
                str = "#A16207";
            }
        } else {
            str = "#7C3AED";
        }
        if (this.f939f == z1Var2) {
            List list2 = e2.f1025a;
            int iOrdinal2 = e2.f1026b.ordinal();
            if (iOrdinal2 == 0) {
                str2 = "#A82222";
            } else if (iOrdinal2 == 1) {
                str2 = "#9A3412";
            } else if (iOrdinal2 == 2) {
                str2 = "#166534";
            } else {
                if (iOrdinal2 != 3) {
                    throw new i.b();
                }
                str2 = "#854D0E";
            }
        } else {
            str2 = "#6526D1";
        }
        this.f942i.setBackground(this.f935b.E(24, str, str2, "#0B0920"));
    }
}
