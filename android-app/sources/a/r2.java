package a;

import android.app.Activity;
import android.content.Context;
import dev.crewcore.v3.GameHostActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GameHostActivity f412b;

    public /* synthetic */ r2(GameHostActivity gameHostActivity, int i2) {
        this.f411a = i2;
        this.f412b = gameHostActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f411a;
        GameHostActivity gameHostActivity = this.f412b;
        switch (i2) {
            case 0:
                int i3 = GameHostActivity.D;
                Context applicationContext = gameHostActivity.getApplicationContext();
                t.e.d(applicationContext, "getApplicationContext(...)");
                n1.P(applicationContext, gameHostActivity.j(), gameHostActivity.f769c, "before");
                break;
            default:
                Activity activity = gameHostActivity.f767a;
                if (activity != null) {
                    gameHostActivity.r("window:at=post-tap:".concat(n1.e(gameHostActivity, activity, gameHostActivity.q)));
                    break;
                }
                break;
        }
    }
}
