package h;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class s extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f1277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Switch f1278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f1279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f1282f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(ImageView imageView, Switch r2, LinearLayout linearLayout, int i2, int i3, TextView textView, Context context) {
        super(context);
        this.f1277a = imageView;
        this.f1278b = r2;
        this.f1279c = linearLayout;
        this.f1280d = i2;
        this.f1281e = i3;
        this.f1282f = textView;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        ImageView imageView = this.f1277a;
        if (imageView != null && View.MeasureSpec.getMode(i2) != 0) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            Switch r3 = this.f1278b;
            r3.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            int size = ((View.MeasureSpec.getSize(i2) - getPaddingLeft()) - getPaddingRight()) - r3.getMeasuredWidth();
            ViewGroup.LayoutParams layoutParams = this.f1279c.getLayoutParams();
            t.e.c(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            int i4 = size - ((LinearLayout.LayoutParams) layoutParams).rightMargin;
            int i5 = this.f1280d;
            int i6 = this.f1281e;
            boolean z = ((float) ((i4 - i5) - i6)) >= this.f1282f.getTextSize() * 9.0f;
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            t.e.c(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
            layoutParams3.width = z ? i5 : 0;
            if (!z) {
                i5 = 0;
            }
            layoutParams3.height = i5;
            layoutParams3.rightMargin = z ? i6 : 0;
        }
        super.onMeasure(i2, i3);
    }
}
