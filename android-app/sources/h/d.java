package h;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public class d extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1009c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, int i2) {
        super(context);
        t.e.e(context, "context");
        this.f1007a = i2;
        this.f1009c = (int) (8 * getResources().getDisplayMetrics().density);
        setOrientation(0);
    }

    public final int a() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ViewGroup.LayoutParams layoutParams = getChildAt(i2).getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if ((layoutParams2 != null ? layoutParams2.weight : 0.0f) > 0.0f) {
                return i2;
            }
        }
        return -1;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        if (!this.f1008b) {
            super.onLayout(z, i2, i3, i4, i5);
            return;
        }
        int iA = a();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i6 = 0; i6 < iA; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                t.e.c(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int i7 = paddingLeft + marginLayoutParams.leftMargin;
                childAt.layout(i7, marginLayoutParams.topMargin + paddingTop, childAt.getMeasuredWidth() + i7, childAt.getMeasuredHeight() + marginLayoutParams.topMargin + paddingTop);
                paddingLeft = childAt.getMeasuredWidth() + marginLayoutParams.rightMargin + i7;
            }
        }
        View childAt2 = getChildAt(iA);
        childAt2.layout(paddingLeft, paddingTop, childAt2.getMeasuredWidth() + paddingLeft, childAt2.getMeasuredHeight() + paddingTop);
        View childAt3 = getChildAt(getChildCount() - 1);
        ViewGroup.LayoutParams layoutParams2 = childAt3.getLayoutParams();
        t.e.c(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int paddingLeft2 = childAt2.getPaddingLeft() + paddingLeft;
        int measuredHeight = childAt2.getMeasuredHeight() + paddingTop + this.f1009c;
        childAt3.layout(paddingLeft2, measuredHeight, childAt3.getMeasuredWidth() + paddingLeft2, childAt3.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        this.f1008b = false;
        int iA = a();
        View childAt = getChildCount() > 0 ? getChildAt(getChildCount() - 1) : null;
        if (iA < 0 || childAt == null || iA == getChildCount() - 1 || childAt.getVisibility() == 8 || View.MeasureSpec.getMode(i2) == 0) {
            super.onMeasure(i2, i3);
            return;
        }
        int size = View.MeasureSpec.getSize(i2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int i4 = 0;
        int iMax = 0;
        for (int i5 = 0; i5 < iA; i5++) {
            View childAt2 = getChildAt(i5);
            if (childAt2.getVisibility() != 8) {
                int i6 = iMakeMeasureSpec;
                measureChildWithMargins(childAt2, i2, 0, i6, 0);
                iMakeMeasureSpec = i6;
                ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                t.e.c(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int measuredWidth = childAt2.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i4;
                iMax = Math.max(iMax, childAt2.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                i4 = measuredWidth;
            }
        }
        measureChildWithMargins(childAt, i2, 0, iMakeMeasureSpec, 0);
        ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
        t.e.c(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        int paddingLeft = ((size - getPaddingLeft()) - getPaddingRight()) - i4;
        if (((paddingLeft - childAt.getMeasuredWidth()) - marginLayoutParams2.leftMargin) - marginLayoutParams2.rightMargin >= this.f1007a) {
            super.onMeasure(i2, i3);
            return;
        }
        this.f1008b = true;
        View childAt3 = getChildAt(iA);
        childAt3.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), iMakeMeasureSpec);
        setMeasuredDimension(size, Math.max(getMinimumHeight(), getPaddingBottom() + getPaddingTop() + Math.max(iMax, childAt.getMeasuredHeight() + childAt3.getMeasuredHeight() + this.f1009c)));
    }
}
