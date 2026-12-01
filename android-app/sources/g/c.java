package g;

import android.app.Activity;
import dev.crewcore.v3.panels.LauncherUiSectionImpl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LauncherUiSectionImpl f875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f876c;

    public /* synthetic */ c(LauncherUiSectionImpl launcherUiSectionImpl, Activity activity, int i2) {
        this.f874a = i2;
        this.f875b = launcherUiSectionImpl;
        this.f876c = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f874a) {
            case 0:
                LauncherUiSectionImpl.reuseSavedAddress$lambda$61$lambda$58(this.f875b, this.f876c);
                break;
            case 1:
                LauncherUiSectionImpl.reuseSavedAddress$lambda$61(this.f875b, this.f876c);
                break;
            default:
                LauncherUiSectionImpl.runFlow$lambda$50(this.f875b, this.f876c);
                break;
        }
    }
}
