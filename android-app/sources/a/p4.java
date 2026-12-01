package a;

import android.graphics.Insets;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import dev.crewcore.v3.LauncherActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p4 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f359b;

    public /* synthetic */ p4(int i2, Object obj) {
        this.f358a = i2;
        this.f359b = obj;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int systemWindowInsetTop;
        int systemWindowInsetBottom;
        switch (this.f358a) {
            case 0:
                x4 x4Var = (x4) this.f359b;
                LinearLayout linearLayout = x4Var.O;
                t.e.e(view, "<unused var>");
                t.e.e(windowInsets, "insets");
                DisplayCutout displayCutout = windowInsets.getDisplayCutout();
                if (displayCutout != null) {
                    ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        layoutParams2.leftMargin = displayCutout.getSafeInsetLeft() + x4Var.e(20);
                        layoutParams2.topMargin = displayCutout.getSafeInsetTop() + x4Var.e(20);
                        linearLayout.setLayoutParams(layoutParams2);
                    }
                    LinearLayout linearLayout2 = x4Var.f577m;
                    if (linearLayout2 != null) {
                        linearLayout2.setPadding(displayCutout.getSafeInsetLeft(), linearLayout2.getPaddingTop(), displayCutout.getSafeInsetRight(), linearLayout2.getPaddingBottom());
                    }
                }
                break;
            default:
                h.c0 c0Var = (h.c0) this.f359b;
                t.e.e(view, "<unused var>");
                t.e.e(windowInsets, "insets");
                if (Build.VERSION.SDK_INT >= 30) {
                    Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
                    t.e.d(insets, "getInsets(...)");
                    systemWindowInsetTop = insets.top;
                    systemWindowInsetBottom = insets.bottom;
                } else {
                    systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
                    systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
                }
                c0Var.f993g = systemWindowInsetBottom;
                LauncherActivity launcherActivity = c0Var.f987a;
                c0Var.f995i.setPadding(0, systemWindowInsetTop, 0, 0);
                c0Var.f996j.setPadding(0, h.g0.c(launcherActivity, 8), 0, h.g0.c(launcherActivity, 8) + systemWindowInsetBottom);
                break;
        }
        return windowInsets;
    }
}
