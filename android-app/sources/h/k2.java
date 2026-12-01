package h;

import android.graphics.Color;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k2 extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a.a2 f1162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextView f1164c;

    public k2(a.a2 a2Var, String str, TextView textView) {
        this.f1162a = a2Var;
        this.f1163b = str;
        this.f1164c = textView;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        t.e.e(view, "widget");
        LauncherActivity launcherActivity = (LauncherActivity) this.f1162a.f12a;
        String str = this.f1163b;
        boolean zS = b.b.s(launcherActivity, str);
        TextView textView = this.f1164c;
        if (zS) {
            textView.setVisibility(8);
            return;
        }
        String string = launcherActivity.getString(R.string.browser_unavailable_for, Arrays.copyOf(new Object[]{y.i.N(y.i.F(str, "://", str), '/')}, 1));
        t.e.d(string, "getString(...)");
        textView.setText(string);
        textView.setVisibility(0);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        t.e.e(textPaint, "ds");
        i.f fVar = g0.f1054a;
        textPaint.setColor(Color.parseColor("#A78BFA"));
        textPaint.setUnderlineText(true);
    }
}
