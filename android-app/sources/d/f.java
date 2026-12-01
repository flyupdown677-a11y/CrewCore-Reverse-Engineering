package d;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f extends t.d implements s.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f707i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i2, Object obj, Class cls, String str, String str2, int i3) {
        super(i2, obj, cls, str, str2);
        this.f707i = i3;
    }

    @Override // s.a
    public final Object a() {
        switch (this.f707i) {
            case 0:
                g gVar = (g) this.f1536b;
                gVar.b();
                c cVar = gVar.f712d;
                if (cVar != null) {
                    cVar.close();
                }
                gVar.f712d = null;
                gVar.f713e = null;
                return i.h.f1461a;
            default:
                ((a) this.f1536b).getClass();
                return Long.valueOf(SystemClock.elapsedRealtime());
        }
    }
}
