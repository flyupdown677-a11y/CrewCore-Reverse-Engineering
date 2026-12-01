package h;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1079a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Context context) {
        super(context);
        t.e.e(context, "context");
        setSingleLine(true);
        setEllipsize(TextUtils.TruncateAt.END);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        if (this.f1079a == 0.0f) {
            this.f1079a = getTextSize();
        }
        int size = (View.MeasureSpec.getSize(i2) - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        if (View.MeasureSpec.getMode(i2) != 0 && size > 0) {
            float textSize = getPaint().getTextSize();
            getPaint().setTextSize(this.f1079a);
            float fMeasureText = getPaint().measureText(getText(), 0, getText().length());
            float fMax = this.f1079a;
            float f2 = 0.6f * fMax;
            float f3 = size;
            if (fMeasureText > f3) {
                fMax = Math.max((fMax * f3) / fMeasureText, f2);
            }
            if (fMeasureText > f3) {
                getPaint().setTextSize(fMax);
                while (fMax > f2 && ((float) Math.ceil(getPaint().measureText(getText(), 0, getText().length()))) > f3) {
                    fMax = Math.max(fMax - 0.5f, f2);
                    getPaint().setTextSize(fMax);
                }
            }
            getPaint().setTextSize(textSize);
            if (Math.abs(fMax - getTextSize()) > 0.5f) {
                setTextSize(0, fMax);
            }
        }
        super.onMeasure(i2, i3);
    }
}
