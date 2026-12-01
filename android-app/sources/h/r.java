package h;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class r extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f1267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1271e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(boolean z, ArrayList arrayList, int i2, int i3, Context context) {
        super(context);
        this.f1268b = z;
        this.f1269c = arrayList;
        this.f1270d = i2;
        this.f1271e = i3;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0098 A[EDGE_INSN: B:30:0x0098->B:31:0x0099 BREAK  A[LOOP:0: B:13:0x003c->B:64:?]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        ?? r2 = 1;
        r2 = 1;
        Object[] objArr = View.MeasureSpec.getMode(i2) != 0;
        boolean z = this.f1268b;
        int i4 = this.f1270d;
        ArrayList arrayList = this.f1269c;
        if (!z) {
            if (objArr != true) {
                r2 = 0;
                break;
            }
            int size = View.MeasureSpec.getSize(i2);
            if (arrayList.isEmpty()) {
                r2 = 0;
                break;
            }
            int size2 = ((size - ((arrayList.size() - 1) * i4)) / arrayList.size()) - (this.f1271e * 2);
            Iterator it = arrayList.iterator();
            t.e.d(it, "iterator(...)");
            loop0: while (true) {
                if (!it.hasNext()) {
                    r2 = 0;
                    break;
                }
                Object next = it.next();
                t.e.d(next, "next(...)");
                LinearLayout linearLayout = (LinearLayout) next;
                int childCount = linearLayout.getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = linearLayout.getChildAt(i5);
                    TextView textView = childAt instanceof TextView ? (TextView) childAt : null;
                    if (textView != null) {
                        CharSequence text = textView.getText();
                        t.e.d(text, "getText(...)");
                        Iterator it2 = y.i.C(text, new char[]{' '}, 6).iterator();
                        while (it2.hasNext()) {
                            if (textView.getPaint().measureText((String) it2.next()) > size2) {
                                break loop0;
                            }
                        }
                    }
                }
            }
        }
        if (!Boolean.valueOf((boolean) r2).equals(this.f1267a)) {
            this.f1267a = Boolean.valueOf((boolean) r2);
            setOrientation(r2);
            int size3 = arrayList.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size3) {
                Object obj = arrayList.get(i7);
                i7++;
                int i8 = i6 + 1;
                if (i6 < 0) {
                    j.l.J();
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = ((LinearLayout) obj).getLayoutParams();
                t.e.c(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.width = r2 != 0 ? -1 : 0;
                layoutParams2.weight = r2 != 0 ? 0.0f : 1.0f;
                layoutParams2.topMargin = (r2 == 0 || i6 <= 0) ? 0 : i4;
                layoutParams2.leftMargin = (r2 != 0 || i6 <= 0) ? 0 : i4;
                i6 = i8;
            }
        }
        super.onMeasure(i2, i3);
    }
}
