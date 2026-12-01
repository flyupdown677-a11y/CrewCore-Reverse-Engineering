package h;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f1291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final WeakHashMap f1292c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1293a;

    static {
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        t.e.d(setNewSetFromMap, "newSetFromMap(...)");
        f1291b = setNewSetFromMap;
        f1292c = new WeakHashMap();
    }

    public t(Context context) {
        Object dVar;
        Object dVar2;
        Object dVar3;
        t.e.e(context, "context");
        this.f1293a = context;
        i.f fVar = g0.f1054a;
        if (g0.f1055b != null) {
            return;
        }
        Resources resources = context.getApplicationContext().getResources();
        try {
            dVar = resources.getFont(R.font.crew_display);
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        g0.f1055b = (Typeface) (dVar instanceof i.d ? null : dVar);
        try {
            dVar2 = resources.getFont(R.font.crew_body);
        } catch (Throwable th2) {
            dVar2 = new i.d(th2);
        }
        g0.f1056c = (Typeface) (dVar2 instanceof i.d ? null : dVar2);
        try {
            dVar3 = resources.getFont(R.font.crew_body_bold);
        } catch (Throwable th3) {
            dVar3 = new i.d(th3);
        }
        g0.f1057d = (Typeface) (dVar3 instanceof i.d ? null : dVar3);
    }

    public static LayerDrawable C(t tVar, String str, int i2, String str2, int i3) {
        boolean z = (i3 & 4) == 0;
        String str3 = (i3 & 8) != 0 ? "#0B0920" : str2;
        tVar.getClass();
        i.f fVar = g0.f1054a;
        Context context = tVar.f1293a;
        int iC = g0.c(context, 5);
        int iC2 = z ? g0.c(context, 3) : 0;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(g0.d(context, i2));
        gradientDrawable.setColor(Color.parseColor("#0B0920"));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(g0.d(context, i2));
        gradientDrawable2.setColor(Color.parseColor(str));
        gradientDrawable2.setStroke(g0.c(context, str3.equals("#0B0920") ? 3 : 2), Color.parseColor(str3));
        LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2});
        layerDrawable.setLayerInset(0, 0, iC, 0, 0);
        layerDrawable.setLayerInset(1, 0, iC2, 0, iC - iC2);
        return layerDrawable;
    }

    public static LinearLayout I(t tVar, String str, Integer num, Integer num2, s.a aVar, int i2) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            num2 = null;
        }
        tVar.getClass();
        t.e.e(str, "label");
        Context context = tVar.f1293a;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(num2 != null ? 16 : 17);
        linearLayout.setBackground(tVar.x());
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setStateListAnimator(tVar.t());
        linearLayout.setOnClickListener(new m(aVar, 0));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        i.f fVar = g0.f1054a;
        Context context2 = linearLayout.getContext();
        t.e.d(context2, "getContext(...)");
        linearLayout.setMinimumHeight(g0.c(context2, 48));
        Context context3 = linearLayout.getContext();
        t.e.d(context3, "getContext(...)");
        int iC = g0.c(context3, 8);
        linearLayout.setPadding(linearLayout.getPaddingLeft(), iC, linearLayout.getPaddingRight(), iC);
        if (num != null) {
            ImageView imageViewP = p(tVar, num.intValue(), "#C2BDE8", 16);
            ViewGroup.LayoutParams layoutParams = imageViewP.getLayoutParams();
            t.e.c(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            Context context4 = imageViewP.getContext();
            t.e.d(context4, "getContext(...)");
            ((LinearLayout.LayoutParams) layoutParams).rightMargin = g0.c(context4, 6);
            linearLayout.addView(imageViewP);
        }
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(Color.parseColor("#C2BDE8"));
        textView.setTypeface(g0.f());
        textView.setTextSize(15.0f);
        linearLayout.addView(textView);
        if (num2 != null) {
            View view = new View(context);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, 1);
            layoutParams2.weight = 1.0f;
            view.setLayoutParams(layoutParams2);
            linearLayout.addView(view);
            linearLayout.addView(p(tVar, num2.intValue(), "#9C95D4", 18));
        }
        return linearLayout;
    }

    public static /* synthetic */ TextView d(t tVar, String str, String str2, int i2) {
        if ((i2 & 2) != 0) {
            str2 = "#C2BDE8";
        }
        return tVar.c(str, str2, 15.0f);
    }

    public static final void g(ArrayList arrayList, t tVar, int i2) {
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            boolean z = i3 == i2;
            ((LinearLayout) arrayList.get(i3)).setSelected(z);
            ((LinearLayout) arrayList.get(i3)).setBackground(w(tVar.y(12, z ? "#2E2766" : "#1D1848", z ? "#7C3AED" : "#0B0920")));
            View childAt = ((LinearLayout) arrayList.get(i3)).getChildAt(0);
            TextView textView = childAt instanceof TextView ? (TextView) childAt : null;
            if (textView != null) {
                i.f fVar = g0.f1054a;
                textView.setTextColor(Color.parseColor(z ? "#F4F2FF" : "#C2BDE8"));
            }
            i3++;
        }
    }

    public static View k(t tVar) {
        tVar.getClass();
        View view = new View(tVar.f1293a);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        i.f fVar = g0.f1054a;
        gradientDrawable.setColor(Color.parseColor("#9C95D4"));
        view.setBackground(gradientDrawable);
        Context context = view.getContext();
        t.e.d(context, "getContext(...)");
        int iC = g0.c(context, 8);
        Context context2 = view.getContext();
        t.e.d(context2, "getContext(...)");
        view.setLayoutParams(new LinearLayout.LayoutParams(iC, g0.c(context2, 8)));
        return view;
    }

    public static LinearLayout m(final t tVar, String str, String str2, final View view, int i2) {
        String str3 = (i2 & 2) != 0 ? null : str2;
        Context context = tVar.f1293a;
        final t.h hVar = new t.h();
        hVar.f1545a = false;
        final ImageView imageViewP = p(tVar, R.drawable.ic_chevron_down, "#9C95D4", 20);
        imageViewP.setRotation(0.0f);
        ViewGroup.LayoutParams layoutParams = imageViewP.getLayoutParams();
        t.e.c(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        i.f fVar = g0.f1054a;
        Context context2 = imageViewP.getContext();
        t.e.d(context2, "getContext(...)");
        ((LinearLayout.LayoutParams) layoutParams).leftMargin = g0.c(context2, 8);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        layoutParams2.weight = 1.0f;
        linearLayout.setLayoutParams(layoutParams2);
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText(str);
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
        textView.setTextSize(18.0f);
        linearLayout.addView(textView);
        if (str3 != null) {
            TextView textView2 = new TextView(linearLayout.getContext());
            textView2.setText(str3);
            textView2.setTextColor(Color.parseColor("#9C95D4"));
            textView2.setTypeface(g0.h());
            textView2.setTextSize(13.0f);
            Context context3 = textView2.getContext();
            t.e.d(context3, "getContext(...)");
            textView2.setPadding(0, g0.c(context3, 2), 0, 0);
            linearLayout.addView(textView2);
        }
        view.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClickable(true);
        linearLayout2.setFocusable(true);
        linearLayout2.setBackground(w(tVar.y(12, "#1D1848", null)));
        linearLayout2.setStateListAnimator(tVar.t());
        Context context4 = linearLayout2.getContext();
        t.e.d(context4, "getContext(...)");
        linearLayout2.setMinimumHeight(g0.c(context4, 48));
        linearLayout2.addView(linearLayout);
        linearLayout2.addView(imageViewP);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayoutE = tVar.e(linearLayout2, view);
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: h.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewPropertyAnimator duration;
                ViewPropertyAnimator interpolator;
                t.h hVar2 = hVar;
                boolean z = hVar2.f1545a;
                final boolean z2 = !z;
                hVar2.f1545a = z2;
                t tVar2 = tVar;
                tVar2.getClass();
                i.f fVar2 = g0.f1054a;
                long jE = g0.e(tVar2.f1293a, 240L);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = imageViewP.animate();
                if (viewPropertyAnimatorAnimate != null) {
                    ViewPropertyAnimator viewPropertyAnimatorRotation = viewPropertyAnimatorAnimate.rotation(!z ? 180.0f : 0.0f);
                    if (viewPropertyAnimatorRotation != null && (duration = viewPropertyAnimatorRotation.setDuration(jE)) != null && (interpolator = duration.setInterpolator(e0.f1023c)) != null) {
                        interpolator.start();
                    }
                }
                final View view3 = view;
                if (jE == 0) {
                    view3.setVisibility(z ? 8 : 0);
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    layoutParams3.height = -2;
                    view3.setLayoutParams(layoutParams3);
                    return;
                }
                Object parent = view3.getParent();
                View view4 = parent instanceof View ? (View) parent : null;
                ViewGroup.LayoutParams layoutParams4 = view3.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                int width = view4 == null ? 0 : ((view4.getWidth() - view4.getPaddingLeft()) - view4.getPaddingRight()) - (marginLayoutParams != null ? marginLayoutParams.leftMargin + marginLayoutParams.rightMargin : 0);
                if (width <= 0) {
                    view3.setVisibility(z ? 8 : 0);
                    ViewGroup.LayoutParams layoutParams5 = view3.getLayoutParams();
                    layoutParams5.height = -2;
                    view3.setLayoutParams(layoutParams5);
                    return;
                }
                view3.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight = view3.getMeasuredHeight();
                int i3 = !z ? measuredHeight : 0;
                if (z) {
                    int height = view3.getHeight();
                    Integer numValueOf = height > 0 ? Integer.valueOf(height) : null;
                    if (numValueOf != null) {
                        measuredHeight = numValueOf.intValue();
                    }
                } else {
                    measuredHeight = b.b.i(view3.getHeight(), 0, measuredHeight);
                }
                WeakHashMap weakHashMap = t.f1292c;
                ValueAnimator valueAnimator = (ValueAnimator) weakHashMap.remove(view3);
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                view3.setVisibility(0);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(measuredHeight, i3);
                weakHashMap.put(view3, valueAnimatorOfInt);
                valueAnimatorOfInt.setDuration(jE);
                valueAnimatorOfInt.setInterpolator(e0.f1023c);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: h.l
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        t.e.e(valueAnimator2, "a");
                        View view5 = view3;
                        ViewGroup.LayoutParams layoutParams6 = view5.getLayoutParams();
                        Object animatedValue = valueAnimator2.getAnimatedValue();
                        t.e.c(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                        layoutParams6.height = ((Integer) animatedValue).intValue();
                        view5.setLayoutParams(layoutParams6);
                        view5.setAlpha(z2 ? b.b.h(valueAnimator2.getAnimatedFraction(), 0.0f, 1.0f) : b.b.h(1.0f - valueAnimator2.getAnimatedFraction(), 0.0f, 1.0f));
                    }
                });
                valueAnimatorOfInt.addListener(new q(view3, z2));
                valueAnimatorOfInt.start();
            }
        });
        return linearLayoutE;
    }

    public static ImageView p(t tVar, int i2, String str, int i3) {
        tVar.getClass();
        ImageView imageView = new ImageView(tVar.f1293a);
        imageView.setImageResource(i2);
        i.f fVar = g0.f1054a;
        imageView.setImageTintList(ColorStateList.valueOf(Color.parseColor(str)));
        Context context = imageView.getContext();
        t.e.d(context, "getContext(...)");
        int iC = g0.c(context, i3);
        Context context2 = imageView.getContext();
        t.e.d(context2, "getContext(...)");
        imageView.setLayoutParams(new LinearLayout.LayoutParams(iC, g0.c(context2, i3)));
        imageView.setImportantForAccessibility(2);
        return imageView;
    }

    public static LinearLayout q(t tVar, String str, String str2) {
        tVar.getClass();
        t.e.e(str, "label");
        t.e.e(str2, "value");
        LinearLayout linearLayout = new LinearLayout(tVar.f1293a);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(48);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        i.f fVar = g0.f1054a;
        Context context = linearLayout.getContext();
        t.e.d(context, "getContext(...)");
        layoutParams.topMargin = g0.c(context, 8);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText(str);
        textView.setTextColor(Color.parseColor("#9C95D4"));
        textView.setTypeface(g0.h());
        textView.setTextSize(15.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        layoutParams2.weight = 0.42f;
        textView.setLayoutParams(layoutParams2);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(linearLayout.getContext());
        textView2.setText(str2);
        textView2.setTextColor(Color.parseColor("#F4F2FF"));
        textView2.setTypeface(g0.h());
        textView2.setTextSize(15.0f);
        textView2.setGravity(8388613);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2);
        layoutParams3.weight = 0.58f;
        textView2.setLayoutParams(layoutParams3);
        linearLayout.addView(textView2);
        return linearLayout;
    }

    public static LinearLayout r(t tVar, String str, String str2, String str3, String str4, s.a aVar, int i2) {
        String str5 = (i2 & 2) != 0 ? null : str2;
        String str6 = (i2 & 8) != 0 ? "#9C95D4" : str4;
        boolean z = (i2 & 16) == 0;
        tVar.getClass();
        t.e.e(str, "title");
        t.e.e(str6, "trailingColour");
        Context context = tVar.f1293a;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.addView(tVar.i(str));
        if (str5 != null) {
            TextView textView = new TextView(linearLayout.getContext());
            textView.setText(str5);
            i.f fVar = g0.f1054a;
            textView.setTextColor(Color.parseColor("#9C95D4"));
            textView.setTypeface(g0.h());
            textView.setTextSize(13.0f);
            Context context2 = textView.getContext();
            t.e.d(context2, "getContext(...)");
            textView.setPadding(0, g0.c(context2, 2), 0, 0);
            linearLayout.addView(textView);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        i.f fVar2 = g0.f1054a;
        Context context3 = linearLayout2.getContext();
        t.e.d(context3, "getContext(...)");
        int iC = g0.c(context3, 12);
        linearLayout2.setPadding(0, iC, 0, iC);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        if (aVar != null) {
            linearLayout2.setBackground(w(tVar.y(12, "#1D1848", null)));
            linearLayout2.setClickable(true);
            linearLayout2.setFocusable(true);
            linearLayout2.setStateListAnimator(tVar.t());
            linearLayout2.setOnClickListener(new m(aVar, 2));
            Context context4 = linearLayout2.getContext();
            t.e.d(context4, "getContext(...)");
            linearLayout2.setMinimumHeight(g0.c(context4, 48));
        }
        linearLayout2.addView(linearLayout);
        if (str3 != null) {
            TextView textView2 = new TextView(linearLayout2.getContext());
            textView2.setText(str3);
            textView2.setTextColor(Color.parseColor(str6));
            textView2.setTypeface(g0.f());
            textView2.setTextSize(13.0f);
            linearLayout2.addView(textView2);
        }
        if (z) {
            ImageView imageViewP = p(tVar, R.drawable.ic_chevron_right, "#9C95D4", 18);
            ViewGroup.LayoutParams layoutParams2 = imageViewP.getLayoutParams();
            t.e.c(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            Context context5 = imageViewP.getContext();
            t.e.d(context5, "getContext(...)");
            ((LinearLayout.LayoutParams) layoutParams2).leftMargin = g0.c(context5, 8);
            linearLayout2.addView(imageViewP);
        }
        return linearLayout2;
    }

    public static a2 u(t tVar, String str, Integer num, s.a aVar, int i2) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        Integer num2 = num;
        z1 z1Var = (i2 & 4) != 0 ? z1.f1446b : z1.f1445a;
        tVar.getClass();
        t.e.e(str, "label");
        return new a2(tVar.f1293a, tVar, str, num2, aVar, z1Var);
    }

    public static RippleDrawable w(GradientDrawable gradientDrawable) {
        i.f fVar = g0.f1054a;
        return new RippleDrawable(ColorStateList.valueOf(Color.parseColor("#26FFFFFF")), gradientDrawable, null);
    }

    public final TextView A(String str, boolean z) {
        Context context = this.f1293a;
        TextView h0Var = z ? new h0(context) : new TextView(context);
        h0Var.setText(str);
        i.f fVar = g0.f1054a;
        h0Var.setTextColor(Color.parseColor("#F4F2FF"));
        h0Var.setTypeface(g0.b());
        h0Var.setTextSize(28.0f);
        h0Var.setIncludeFontPadding(false);
        return h0Var;
    }

    public final TextView B(String str) {
        TextView textView = new TextView(this.f1293a);
        String upperCase = str.toUpperCase(Locale.ROOT);
        t.e.d(upperCase, "toUpperCase(...)");
        textView.setText(upperCase);
        i.f fVar = g0.f1054a;
        textView.setTextColor(Color.parseColor("#9C95D4"));
        textView.setTypeface(g0.f());
        textView.setTextSize(12.0f);
        textView.setLetterSpacing(0.1f);
        return textView;
    }

    public final int D() {
        i.f fVar = g0.f1054a;
        return g0.c(this.f1293a, 5);
    }

    public final StateListDrawable E(int i2, String str, String str2, String str3) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, C(this, "#262058", i2, "#0B0920", 20));
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, C(this, str2, i2, str3, 16));
        stateListDrawable.addState(new int[0], C(this, str, i2, str3, 20));
        return stateListDrawable;
    }

    public final LinearLayout F(int i2, String str) {
        String str2;
        String str3;
        LinearLayout linearLayout = new LinearLayout(this.f1293a);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        i.f fVar = g0.f1054a;
        Context context = linearLayout.getContext();
        t.e.d(context, "getContext(...)");
        layoutParams.topMargin = g0.c(context, 12);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText(String.valueOf(i2));
        List list = e2.f1025a;
        int iOrdinal = e2.f1026b.ordinal();
        if (iOrdinal == 0) {
            str2 = "#FF8A8A";
        } else if (iOrdinal == 1) {
            str2 = "#FDBA74";
        } else if (iOrdinal == 2) {
            str2 = "#86EFAC";
        } else {
            if (iOrdinal != 3) {
                throw new i.b();
            }
            str2 = "#FDE68A";
        }
        textView.setTextColor(Color.parseColor(str2));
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
        textView.setTextSize(13.0f);
        textView.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        int iOrdinal2 = e2.f1026b.ordinal();
        if (iOrdinal2 == 0) {
            str3 = "#3A1636";
        } else if (iOrdinal2 == 1) {
            str3 = "#3A1C1C";
        } else if (iOrdinal2 == 2) {
            str3 = "#12322A";
        } else {
            if (iOrdinal2 != 3) {
                throw new i.b();
            }
            str3 = "#352A16";
        }
        gradientDrawable.setColor(Color.parseColor(str3));
        textView.setBackground(gradientDrawable);
        Context context2 = textView.getContext();
        t.e.d(context2, "getContext(...)");
        int iC = g0.c(context2, 24);
        Context context3 = textView.getContext();
        t.e.d(context3, "getContext(...)");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iC, g0.c(context3, 24));
        Context context4 = textView.getContext();
        t.e.d(context4, "getContext(...)");
        layoutParams2.rightMargin = g0.c(context4, 12);
        textView.setLayoutParams(layoutParams2);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(linearLayout.getContext());
        textView2.setText(str);
        textView2.setTextColor(Color.parseColor("#C2BDE8"));
        textView2.setTypeface(g0.h());
        textView2.setTextSize(15.0f);
        linearLayout.addView(textView2);
        return linearLayout;
    }

    public final s G(String str, String str2, String str3, boolean z, int i2, final s.l lVar) {
        ImageView imageView;
        i.f fVar = g0.f1054a;
        Context context = this.f1293a;
        int iC = g0.c(context, 56);
        int iC2 = g0.c(context, 12);
        if (i2 == 0) {
            imageView = null;
        } else {
            imageView = new ImageView(context);
            imageView.setImageResource(i2);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setImportantForAccessibility(2);
            imageView.setBackground(y(12, "#262058", null));
            imageView.setClipToOutline(true);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iC, iC);
            layoutParams.rightMargin = iC2;
            imageView.setLayoutParams(layoutParams);
        }
        TextView textView = new TextView(context);
        textView.setText(str2);
        textView.setTextColor(Color.parseColor("#9C95D4"));
        textView.setTypeface(g0.h());
        textView.setTextSize(13.0f);
        Context context2 = textView.getContext();
        t.e.d(context2, "getContext(...)");
        textView.setPadding(0, g0.c(context2, 2), 0, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        layoutParams2.weight = 1.0f;
        Context context3 = linearLayout.getContext();
        t.e.d(context3, "getContext(...)");
        layoutParams2.rightMargin = g0.c(context3, 12);
        linearLayout.setLayoutParams(layoutParams2);
        linearLayout.addView(i(str));
        linearLayout.addView(textView);
        if (str3 != null && str3.length() != 0) {
            TextView textView2 = new TextView(linearLayout.getContext());
            textView2.setText(str3);
            textView2.setTextColor(Color.parseColor("#C2BDE8"));
            textView2.setTypeface(g0.f());
            textView2.setTextSize(13.0f);
            Context context4 = textView2.getContext();
            t.e.d(context4, "getContext(...)");
            textView2.setPadding(0, g0.c(context4, 4), 0, 0);
            linearLayout.addView(textView2);
        }
        Switch r7 = new Switch(context);
        r7.setChecked(z);
        r7.setThumbTintList(new ColorStateList(new int[][]{new int[]{android.R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor("#A78BFA"), Color.parseColor("#9C95D4")}));
        r7.setTrackTintList(new ColorStateList(new int[][]{new int[]{android.R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor("#7C3AED"), Color.parseColor("#0B0920")}));
        r7.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: h.p
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                t.e.e(compoundButton, "<unused var>");
                lVar.c(Boolean.valueOf(z2));
            }
        });
        s sVar = new s(imageView, r7, linearLayout, iC, iC2, textView, this.f1293a);
        sVar.setOrientation(0);
        sVar.setGravity(16);
        Context context5 = sVar.getContext();
        t.e.d(context5, "getContext(...)");
        int iC3 = g0.c(context5, 12);
        sVar.setPadding(0, iC3, 0, iC3);
        sVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        Context context6 = sVar.getContext();
        t.e.d(context6, "getContext(...)");
        sVar.setMinimumHeight(g0.c(context6, 48));
        sVar.setBackground(w(y(12, "#1D1848", null)));
        sVar.setClickable(true);
        sVar.setFocusable(true);
        sVar.setOnClickListener(new j(0, r7));
        if (imageView != null) {
            sVar.addView(imageView);
        }
        sVar.addView(linearLayout);
        sVar.addView(r7);
        return sVar;
    }

    public final TextView H(String str) {
        TextView textView = new TextView(this.f1293a);
        textView.setText(str);
        i.f fVar = g0.f1054a;
        textView.setTextColor(Color.parseColor("#C2BDE8"));
        Typeface typeface = Typeface.MONOSPACE;
        t.e.d(typeface, "MONOSPACE");
        textView.setTypeface(typeface);
        textView.setTextSize(13.0f);
        Context context = textView.getContext();
        t.e.d(context, "getContext(...)");
        textView.setLineSpacing(g0.j(context, 2), 1.0f);
        textView.setTextIsSelectable(true);
        return textView;
    }

    public final LinearLayout J(String str, Integer num, s.a aVar) {
        t.e.e(str, "label");
        Context context = this.f1293a;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setBackground(E(18, "#262058", "#2E2766", "#7068C4"));
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setStateListAnimator(t());
        linearLayout.setOnClickListener(new m(aVar, 1));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        i.f fVar = g0.f1054a;
        Context context2 = linearLayout.getContext();
        t.e.d(context2, "getContext(...)");
        linearLayout.setMinimumHeight(g0.c(context2, 52));
        Context context3 = linearLayout.getContext();
        t.e.d(context3, "getContext(...)");
        int iC = g0.c(context3, 8);
        Context context4 = linearLayout.getContext();
        t.e.d(context4, "getContext(...)");
        int iC2 = g0.c(context4, 12);
        Context context5 = linearLayout.getContext();
        t.e.d(context5, "getContext(...)");
        linearLayout.setPadding(iC2, iC, g0.c(context5, 12), D() + iC);
        if (num != null) {
            ImageView imageViewP = p(this, num.intValue(), "#C2BDE8", 18);
            ViewGroup.LayoutParams layoutParams = imageViewP.getLayoutParams();
            t.e.c(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            Context context6 = imageViewP.getContext();
            t.e.d(context6, "getContext(...)");
            ((LinearLayout.LayoutParams) layoutParams).rightMargin = g0.c(context6, 8);
            linearLayout.addView(imageViewP);
        }
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(Color.parseColor("#F4F2FF"));
        textView.setTypeface(g0.f());
        textView.setTextSize(15.0f);
        linearLayout.addView(textView);
        return linearLayout;
    }

    public final d a(View... viewArr) {
        Context context = this.f1293a;
        d dVar = new d(context, g0.c(context, 150));
        dVar.setGravity(16);
        dVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        for (View view : viewArr) {
            dVar.addView(view);
        }
        return dVar;
    }

    public final void b(int i2, int i3, final s.l lVar) {
        i.f fVar = g0.f1054a;
        long jE = g0.e(this.f1293a, 220L);
        if (jE == 0 || i2 == i3) {
            lVar.c(Integer.valueOf(i3));
            return;
        }
        ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(i2, i3);
        valueAnimatorOfArgb.setDuration(jE);
        valueAnimatorOfArgb.setInterpolator(e0.f1023c);
        valueAnimatorOfArgb.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: h.n
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                t.e.e(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                t.e.c(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                lVar.c((Integer) animatedValue);
            }
        });
        valueAnimatorOfArgb.start();
    }

    public final TextView c(String str, String str2, float f2) {
        t.e.e(str, "text");
        t.e.e(str2, "colourHex");
        TextView textView = new TextView(this.f1293a);
        textView.setText(str);
        i.f fVar = g0.f1054a;
        textView.setTextColor(Color.parseColor(str2));
        textView.setTypeface(g0.h());
        textView.setTextSize(f2);
        Context context = textView.getContext();
        t.e.d(context, "getContext(...)");
        textView.setLineSpacing(g0.j(context, 3), 1.0f);
        return textView;
    }

    public final LinearLayout e(View... viewArr) {
        t.e.e(viewArr, "children");
        LinearLayout linearLayout = new LinearLayout(this.f1293a);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(C(this, "#1D1848", 20, null, 28));
        i.f fVar = g0.f1054a;
        Context context = linearLayout.getContext();
        t.e.d(context, "getContext(...)");
        int iC = g0.c(context, 16);
        linearLayout.setPadding(iC, iC, iC, D() + iC);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        for (View view : viewArr) {
            linearLayout.addView(view);
        }
        return linearLayout;
    }

    public final TextView f(String str) {
        t.e.e(str, "text");
        TextView textView = new TextView(this.f1293a);
        textView.setText(str);
        i.f fVar = g0.f1054a;
        textView.setTextColor(Color.parseColor("#F4F2FF"));
        textView.setTypeface(g0.b());
        textView.setTextSize(18.0f);
        textView.setIncludeFontPadding(false);
        return textView;
    }

    public final LinearLayout h(View... viewArr) {
        t.e.e(viewArr, "children");
        LinearLayout linearLayout = new LinearLayout(this.f1293a);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        for (View view : viewArr) {
            linearLayout.addView(view);
        }
        return linearLayout;
    }

    public final TextView i(String str) {
        t.e.e(str, "text");
        TextView textView = new TextView(this.f1293a);
        textView.setText(str);
        i.f fVar = g0.f1054a;
        textView.setTextColor(Color.parseColor("#F4F2FF"));
        textView.setTypeface(g0.f());
        textView.setTextSize(16.0f);
        return textView;
    }

    public final View j() {
        View view = new View(this.f1293a);
        i.f fVar = g0.f1054a;
        view.setBackgroundColor(Color.parseColor("#0B0920"));
        Context context = view.getContext();
        t.e.d(context, "getContext(...)");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g0.c(context, 1));
        Context context2 = view.getContext();
        t.e.d(context2, "getContext(...)");
        layoutParams.topMargin = g0.c(context2, 12);
        Context context3 = view.getContext();
        t.e.d(context3, "getContext(...)");
        layoutParams.bottomMargin = g0.c(context3, 12);
        view.setLayoutParams(layoutParams);
        return view;
    }

    public final void l(View view) {
        t.e.e(view, "view");
        int visibility = view.getVisibility();
        Set set = f1291b;
        if (visibility != 0) {
            set.remove(view);
        }
        if (!set.add(view)) {
            view.setAlpha(1.0f);
            view.setTranslationY(0.0f);
            return;
        }
        Context context = this.f1293a;
        long jE = g0.e(context, 200L);
        if (jE == 0) {
            view.setAlpha(1.0f);
            view.setTranslationY(0.0f);
        } else {
            view.setAlpha(0.0f);
            view.setTranslationY(g0.d(context, 6));
            view.animate().alpha(1.0f).translationY(0.0f).setDuration(jE).setInterpolator(e0.f1021a).start();
        }
    }

    public final void n(View view, String str) {
        int color;
        t.e.e(view, "view");
        t.e.e(str, "toHex");
        Drawable background = view.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable == null) {
            return;
        }
        ColorStateList color2 = gradientDrawable.getColor();
        if (color2 != null) {
            color = color2.getDefaultColor();
        } else {
            i.f fVar = g0.f1054a;
            color = Color.parseColor(str);
        }
        i.f fVar2 = g0.f1054a;
        b(color, Color.parseColor(str), new a.z(7, gradientDrawable));
    }

    public final View o(int i2) {
        View view = new View(this.f1293a);
        i.f fVar = g0.f1054a;
        Context context = view.getContext();
        t.e.d(context, "getContext(...)");
        view.setLayoutParams(new LinearLayout.LayoutParams(1, g0.c(context, i2)));
        return view;
    }

    public final TextView s(String str, String str2) {
        t.e.e(str, "text");
        TextView textView = new TextView(this.f1293a);
        textView.setText(str);
        i.f fVar = g0.f1054a;
        textView.setTextColor(Color.parseColor(str2));
        textView.setTypeface(g0.h());
        textView.setTextSize(13.0f);
        Context context = textView.getContext();
        t.e.d(context, "getContext(...)");
        textView.setLineSpacing(g0.j(context, 2), 1.0f);
        return textView;
    }

    public final StateListAnimator t() {
        StateListAnimator stateListAnimator = new StateListAnimator();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat((Object) null, "scaleX", 0.985f), ObjectAnimator.ofFloat((Object) null, "scaleY", 0.985f));
        i.f fVar = g0.f1054a;
        Context context = this.f1293a;
        animatorSet.setDuration(g0.e(context, 90L));
        PathInterpolator pathInterpolator = e0.f1023c;
        animatorSet.setInterpolator(pathInterpolator);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(ObjectAnimator.ofFloat((Object) null, "scaleX", 1.0f), ObjectAnimator.ofFloat((Object) null, "scaleY", 1.0f));
        animatorSet2.setDuration(g0.e(context, 90L));
        animatorSet2.setInterpolator(pathInterpolator);
        stateListAnimator.addState(new int[]{android.R.attr.state_pressed}, animatorSet);
        stateListAnimator.addState(new int[0], animatorSet2);
        return stateListAnimator;
    }

    public final FrameLayout.LayoutParams v() {
        Context context = this.f1293a;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(context.getResources().getConfiguration().screenWidthDp > 600 ? g0.c(context, 560) : -1, -2);
        layoutParams.gravity = 1;
        return layoutParams;
    }

    public final RippleDrawable x() {
        i.f fVar = g0.f1054a;
        return new RippleDrawable(ColorStateList.valueOf(Color.parseColor("#26FFFFFF")), null, y(12, "#FFFFFFFF", null));
    }

    public final GradientDrawable y(int i2, String str, String str2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        i.f fVar = g0.f1054a;
        Context context = this.f1293a;
        gradientDrawable.setCornerRadius(g0.d(context, i2));
        gradientDrawable.setColor(Color.parseColor(str));
        if (str2 != null) {
            gradientDrawable.setStroke(g0.c(context, str2.equals("#0B0920") ? 3 : 2), Color.parseColor(str2));
        }
        return gradientDrawable;
    }

    public final LinearLayout z(View... viewArr) {
        LinearLayout linearLayout = new LinearLayout(this.f1293a);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        for (View view : viewArr) {
            linearLayout.addView(view);
        }
        return linearLayout;
    }
}
