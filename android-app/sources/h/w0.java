package h;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import dev.crewcore.v3.LauncherActivity;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y0 f1370a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(y0 y0Var, LauncherActivity launcherActivity) {
        super(launcherActivity);
        this.f1370a = y0Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int size = View.MeasureSpec.getSize(i2);
        y0 y0Var = this.f1370a;
        TextView textView = y0Var.f1408s;
        Drawable drawable = y0Var.f1409t.getDrawable();
        int iMax = Math.max(Math.min((int) (size * ((drawable == null || drawable.getIntrinsicWidth() <= 0) ? 0.56574076f : drawable.getIntrinsicHeight() / drawable.getIntrinsicWidth())), (int) (getResources().getDisplayMetrics().heightPixels * 0.4f)), getMinimumHeight());
        measureChildWithMargins(textView, i2, 0, View.MeasureSpec.makeMeasureSpec(0, 0), 0);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        t.e.c(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int measuredHeight = textView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        i.f fVar = g0.f1054a;
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(Math.max(iMax, g0.c(y0Var.f1393a, 96) + measuredHeight), 1073741824));
    }
}
