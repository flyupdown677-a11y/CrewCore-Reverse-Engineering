package x;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Iterator, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f1569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p.h f1570b;

    public l(p.h hVar) {
        this.f1570b = hVar;
        this.f1569a = ((e) hVar.f1524b).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1569a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((s.l) this.f1570b.f1525c).c(this.f1569a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
