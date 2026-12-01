package x;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Iterator, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f1562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1563b = -2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p.h f1564c;

    public d(p.h hVar) {
        this.f1564c = hVar;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [s.a, t.f] */
    public final void a() {
        Object objC;
        int i2 = this.f1563b;
        p.h hVar = this.f1564c;
        if (i2 == -2) {
            objC = ((t.f) hVar.f1524b).a();
        } else {
            s.l lVar = (s.l) hVar.f1525c;
            Object obj = this.f1562a;
            t.e.b(obj);
            objC = lVar.c(obj);
        }
        this.f1562a = objC;
        this.f1563b = objC == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f1563b < 0) {
            a();
        }
        return this.f1563b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f1563b < 0) {
            a();
        }
        if (this.f1563b == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f1562a;
        t.e.c(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.f1563b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
