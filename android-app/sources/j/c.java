package j;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b implements ListIterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f1469d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, int i2) {
        super(eVar);
        this.f1469d = eVar;
        int iA = eVar.a();
        if (i2 < 0 || i2 > iA) {
            throw new IndexOutOfBoundsException(a.k.b("index: ", i2, ", size: ", iA));
        }
        this.f1467b = i2;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f1467b > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f1467b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f1467b - 1;
        this.f1467b = i2;
        return this.f1469d.get(i2);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f1467b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
