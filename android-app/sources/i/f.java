package i;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class f implements a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s.a f1457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f1458b = g.f1460a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1459c = this;

    public f(s.a aVar) {
        this.f1457a = aVar;
    }

    public final Object a() {
        Object objA;
        Object obj = this.f1458b;
        g gVar = g.f1460a;
        if (obj != gVar) {
            return obj;
        }
        synchronized (this.f1459c) {
            objA = this.f1458b;
            if (objA == gVar) {
                s.a aVar = this.f1457a;
                t.e.b(aVar);
                objA = aVar.a();
                this.f1458b = objA;
                this.f1457a = null;
            }
        }
        return objA;
    }

    public final String toString() {
        return this.f1458b != g.f1460a ? String.valueOf(a()) : "Lazy value not initialized yet.";
    }
}
