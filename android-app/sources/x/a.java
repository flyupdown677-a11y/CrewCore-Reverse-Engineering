package x;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f1557a;

    public a(e eVar) {
        this.f1557a = new AtomicReference(eVar);
    }

    @Override // x.e
    public final Iterator iterator() {
        e eVar = (e) this.f1557a.getAndSet(null);
        if (eVar != null) {
            return eVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
