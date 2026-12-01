package h;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f1431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f1433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h0 f1434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f1435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c0 f1437g;

    public z(final c0 c0Var, a0 a0Var) {
        String str;
        String str2;
        this.f1437g = c0Var;
        this.f1431a = a0Var;
        View view = new View(c0Var.f987a);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        i.f fVar = g0.f1054a;
        gradientDrawable.setCornerRadius(g0.d(c0Var.f987a, 16));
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
        gradientDrawable.setColor(Color.parseColor(str));
        view.setBackground(gradientDrawable);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(g0.c(c0Var.f987a, 56), g0.c(c0Var.f987a, 32));
        layoutParams.gravity = 17;
        view.setLayoutParams(layoutParams);
        this.f1432b = view;
        ImageView imageView = new ImageView(c0Var.f987a);
        imageView.setImageResource(a0Var.f923c);
        imageView.setImageTintList(ColorStateList.valueOf(Color.parseColor("#9C95D4")));
        imageView.setImportantForAccessibility(2);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(g0.c(c0Var.f987a, 22), g0.c(c0Var.f987a, 22));
        layoutParams2.gravity = 17;
        imageView.setLayoutParams(layoutParams2);
        this.f1433c = imageView;
        FrameLayout frameLayout = new FrameLayout(c0Var.f987a);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g0.c(c0Var.f987a, 56), g0.c(c0Var.f987a, 32));
        layoutParams3.gravity = 1;
        frameLayout.setLayoutParams(layoutParams3);
        frameLayout.addView(view);
        frameLayout.addView(imageView);
        h0 h0Var = new h0(c0Var.f987a);
        h0Var.setText(c0Var.f987a.getString(a0Var.f922b));
        h0Var.setTextColor(Color.parseColor("#9C95D4"));
        h0Var.setTypeface(g0.f());
        h0Var.setTextSize(12.0f);
        h0Var.setGravity(17);
        h0Var.setPadding(0, g0.c(c0Var.f987a, 3), 0, 0);
        h0Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f1434d = h0Var;
        final LinearLayout linearLayout = new LinearLayout(c0Var.f987a);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setBackground(c0Var.f988b.x());
        linearLayout.setStateListAnimator(c0Var.f988b.t());
        linearLayout.setPadding(0, g0.c(c0Var.f987a, 8), 0, g0.c(c0Var.f987a, 8));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        linearLayout.setLayoutParams(layoutParams4);
        linearLayout.setContentDescription(c0Var.f987a.getString(a0Var.f922b));
        linearLayout.addView(frameLayout);
        linearLayout.addView(h0Var);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: h.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                linearLayout.performHapticFeedback(4);
                c0Var.b(this.f1431a, true);
            }
        });
        this.f1435e = linearLayout;
        boolean z = a0Var == a0.HOME;
        this.f1436f = z;
        if (z) {
            imageView.setImageTintList(ColorStateList.valueOf(Color.parseColor("#FFFFFFFF")));
            int iOrdinal2 = e2.f1026b.ordinal();
            if (iOrdinal2 == 0) {
                str2 = "#FF8A8A";
            } else if (iOrdinal2 == 1) {
                str2 = "#FDBA74";
            } else if (iOrdinal2 == 2) {
                str2 = "#86EFAC";
            } else {
                if (iOrdinal2 != 3) {
                    throw new i.b();
                }
                str2 = "#FDE68A";
            }
            h0Var.setTextColor(Color.parseColor(str2));
            view.setAlpha(1.0f);
            linearLayout.setSelected(true);
        }
    }

    public final void a(boolean z, boolean z2) {
        String str;
        long jE;
        long jE2;
        int color;
        if (this.f1436f == z) {
            return;
        }
        this.f1436f = z;
        this.f1435e.setSelected(z);
        String str2 = z ? "#FFFFFFFF" : "#9C95D4";
        if (z) {
            List list = e2.f1025a;
            int iOrdinal = e2.f1026b.ordinal();
            if (iOrdinal == 0) {
                str = "#FF8A8A";
            } else if (iOrdinal == 1) {
                str = "#FDBA74";
            } else if (iOrdinal == 2) {
                str = "#86EFAC";
            } else {
                if (iOrdinal != 3) {
                    throw new i.b();
                }
                str = "#FDE68A";
            }
        } else {
            str = "#C2BDE8";
        }
        if (z2) {
            i.f fVar = g0.f1054a;
            jE = g0.e(this.f1437g.f987a, 165L);
        } else {
            jE = 0;
        }
        if (z2) {
            i.f fVar2 = g0.f1054a;
            jE2 = g0.e(this.f1437g.f987a, 180L);
        } else {
            jE2 = 0;
        }
        if (jE == 0) {
            ImageView imageView = this.f1433c;
            i.f fVar3 = g0.f1054a;
            imageView.setImageTintList(ColorStateList.valueOf(Color.parseColor(str2)));
            this.f1434d.setTextColor(Color.parseColor(str));
            this.f1432b.setAlpha(z ? 1.0f : 0.0f);
            this.f1433c.setScaleX(1.0f);
            this.f1433c.setScaleY(1.0f);
            return;
        }
        t tVar = this.f1437g.f988b;
        ImageView imageView2 = this.f1433c;
        t.e.e(imageView2, "view");
        ColorStateList imageTintList = imageView2.getImageTintList();
        if (imageTintList != null) {
            color = imageTintList.getDefaultColor();
        } else {
            i.f fVar4 = g0.f1054a;
            color = Color.parseColor(str2);
        }
        i.f fVar5 = g0.f1054a;
        tVar.b(color, Color.parseColor(str2), new a.z(6, imageView2));
        t tVar2 = this.f1437g.f988b;
        h0 h0Var = this.f1434d;
        t.e.e(h0Var, "view");
        tVar2.b(h0Var.getCurrentTextColor(), Color.parseColor(str), new a.z(8, h0Var));
        ViewPropertyAnimator duration = this.f1432b.animate().alpha(z ? 1.0f : 0.0f).setDuration(jE);
        PathInterpolator pathInterpolator = e0.f1023c;
        duration.setInterpolator(pathInterpolator).start();
        final float f2 = z ? 1.04f : 0.94f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(jE2);
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: h.y
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float f3;
                t.e.e(valueAnimator, "it");
                float animatedFraction = valueAnimator.getAnimatedFraction();
                float f4 = f2;
                if (animatedFraction < 0.5f) {
                    f3 = ((animatedFraction / 0.5f) * (f4 - 1.0f)) + 1.0f;
                } else {
                    f3 = (((animatedFraction - 0.5f) / 0.5f) * (1.0f - f4)) + f4;
                }
                z zVar = this;
                zVar.f1433c.setScaleX(f3);
                zVar.f1433c.setScaleY(f3);
            }
        });
        valueAnimatorOfFloat.start();
    }
}
