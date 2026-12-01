package a;

import android.graphics.Color;
import android.os.SystemClock;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class v4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f509b;

    public /* synthetic */ v4(int i2, Object obj) {
        this.f508a = i2;
        this.f509b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = true;
        switch (this.f508a) {
            case 0:
                x4 x4Var = (x4) this.f509b;
                if (x4Var.f573h != s4.f437d) {
                    x4Var.a();
                    x4Var.f580p.postDelayed(this, 1000L);
                    break;
                }
                break;
            case 1:
                h.c cVar = (h.c) this.f509b;
                if (cVar.q) {
                    if (cVar.f984s && (cVar.f971c == null || !s1.f429d.get())) {
                        h.c cVar2 = (h.c) this.f509b;
                        cVar2.q = false;
                        cVar2.f984s = false;
                        cVar2.f974f.removeCallbacks(cVar2.f986u);
                        cVar2.f976h.setEnabled(true);
                        cVar2.f973e.a();
                        w1 w1Var = null;
                        if (((h.c) this.f509b).f971c != null) {
                            w1 w1Var2 = s1.f428c;
                            s1.f428c = null;
                            w1Var = w1Var2;
                        }
                        if (w1Var == null) {
                            h.c cVar3 = (h.c) this.f509b;
                            cVar3.f974f.setText(cVar3.f(R.string.account_discord_not_signed_in));
                            TextView textView = ((h.c) this.f509b).f974f;
                            i.f fVar = h.g0.f1054a;
                            textView.setTextColor(Color.parseColor("#9C95D4"));
                        } else {
                            ((h.c) this.f509b).d(w1Var);
                            ((h.c) this.f509b).f972d.c(w1Var);
                        }
                    } else {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        h.c cVar4 = (h.c) this.f509b;
                        long j2 = (jElapsedRealtime - cVar4.f985t) / 1000;
                        TextView textView2 = cVar4.f974f;
                        long j3 = 60;
                        String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2 / j3), Long.valueOf(j2 % j3)}, 2));
                        textView2.setText(j2 < 25 ? cVar4.g(R.string.account_discord_waiting_browser, str) : j2 < 75 ? cVar4.g(R.string.account_discord_waiting_finish, str) : cVar4.g(R.string.account_discord_waiting_still, str));
                        ((h.c) this.f509b).f974f.postDelayed(this, 1000L);
                    }
                    break;
                }
                break;
            default:
                h.y0 y0Var = (h.y0) this.f509b;
                ScrollView scrollView = y0Var.J;
                scrollView.removeCallbacks(this);
                h.t1 t1Var = y0Var.K;
                if (t1Var != null && scrollView.isShown()) {
                    y0Var.d(t1Var);
                    if (y0Var.f1402j.a() == null && !(t1Var.q instanceof h.d1)) {
                        z = false;
                    }
                    scrollView.postDelayed(this, z ? 1000L : 20000L);
                }
                break;
        }
    }
}
