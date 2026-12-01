package j;

import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Iterator, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Enumeration f1481a;

    public n(Enumeration enumeration) {
        this.f1481a = enumeration;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1481a.hasMoreElements();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f1481a.nextElement();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
