package a;

import android.os.FileObserver;

/* JADX INFO: loaded from: classes.dex */
public final class i extends FileObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f205a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, String str) {
        super(str, 392);
        this.f205a = jVar;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i2, String str) {
        s.a aVar;
        if (str == null || (aVar = (s.a) this.f205a.f226b.get(str)) == null) {
            return;
        }
        aVar.a();
    }
}
