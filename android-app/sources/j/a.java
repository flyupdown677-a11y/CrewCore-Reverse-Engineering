package j;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a extends t.f implements s.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1463b;

    public /* synthetic */ a(int i2, Object obj) {
        this.f1462a = i2;
        this.f1463b = obj;
    }

    @Override // s.l
    public final Object c(Object obj) {
        switch (this.f1462a) {
            case 0:
                return obj == ((e) this.f1463b) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                String str = (String) obj;
                t.e.e(str, "it");
                ((ArrayList) this.f1463b).add(str);
                return i.h.f1461a;
            default:
                v.c cVar = (v.c) obj;
                t.e.e(cVar, "it");
                return y.i.E((String) this.f1463b, cVar);
        }
    }
}
