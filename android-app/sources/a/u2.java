package a;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import dev.crewcore.v3.GameHostActivity;
import dev.crewcore.v3.LauncherActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u2 implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f479c;

    public /* synthetic */ u2(Activity activity, Activity activity2, int i2) {
        this.f477a = i2;
        this.f478b = activity;
        this.f479c = activity2;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        switch (this.f477a) {
            case 0:
                GameHostActivity.a((GameHostActivity) this.f478b, (GameHostActivity) this.f479c);
                break;
            default:
                LauncherActivity.a((LauncherActivity) this.f478b, (LauncherActivity) this.f479c);
                break;
        }
    }
}
