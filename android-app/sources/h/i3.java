package h;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.SystemClock;
import android.view.View;
import dev.crewcore.v3.LauncherActivity;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class i3 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f1115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f1116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j3 f1117c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(LauncherActivity launcherActivity, j3 j3Var) {
        super(launcherActivity);
        this.f1117c = j3Var;
        Paint paint = new Paint(1);
        i.f fVar = g0.f1054a;
        paint.setColor(Color.parseColor("#7C3AED"));
        this.f1115a = paint;
        this.f1116b = new Path();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float fCos;
        float f2 = this.f1117c.f1124c;
        t.e.e(canvas, "canvas");
        long jUptimeMillis = SystemClock.uptimeMillis();
        Set set = c3.f1006b;
        Context context = getContext();
        t.e.d(context, "getContext(...)");
        f0 f0VarB = c3.b(context);
        f0 f0Var = f0.f1038c;
        if (f0VarB == f0Var) {
            fCos = (0.5f - (((float) Math.cos(((jUptimeMillis % 900) / 900.0f) * 6.2831855f)) * 0.5f)) * f2 * 3.0f;
        } else {
            fCos = 0.0f;
        }
        Path path = this.f1116b;
        path.reset();
        path.moveTo(0.0f, fCos);
        path.lineTo(getWidth(), fCos);
        path.lineTo(getWidth() / 2.0f, (getHeight() - (f2 * 3.0f)) + fCos);
        path.close();
        canvas.drawPath(path, this.f1115a);
        if (isShown()) {
            Context context2 = getContext();
            t.e.d(context2, "getContext(...)");
            if (c3.b(context2) == f0Var) {
                postInvalidateOnAnimation();
            }
        }
    }
}
