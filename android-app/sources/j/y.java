package j;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class y implements ListIterator, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1488a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ListIterator f1489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1490c;

    public y(a0 a0Var, int i2) {
        this.f1490c = a0Var;
        this.f1489b = ((List) a0Var.f1465b).listIterator(k.N(a0Var, i2));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f1488a) {
            case 0:
                ListIterator listIterator = this.f1489b;
                listIterator.add(obj);
                listIterator.previous();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1488a) {
            case 0:
                break;
        }
        return this.f1489b.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f1488a) {
            case 0:
                break;
        }
        return this.f1489b.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f1488a) {
            case 0:
                break;
        }
        return this.f1489b.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        int iPreviousIndex;
        int iE;
        switch (this.f1488a) {
            case 0:
                z zVar = (z) this.f1490c;
                iPreviousIndex = this.f1489b.previousIndex();
                iE = l.E(zVar);
                break;
            default:
                a0 a0Var = (a0) this.f1490c;
                iPreviousIndex = this.f1489b.previousIndex();
                iE = l.E(a0Var);
                break;
        }
        return iE - iPreviousIndex;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f1488a) {
            case 0:
                break;
        }
        return this.f1489b.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int iNextIndex;
        int iE;
        switch (this.f1488a) {
            case 0:
                z zVar = (z) this.f1490c;
                iNextIndex = this.f1489b.nextIndex();
                iE = l.E(zVar);
                break;
            default:
                a0 a0Var = (a0) this.f1490c;
                iNextIndex = this.f1489b.nextIndex();
                iE = l.E(a0Var);
                break;
        }
        return iE - iNextIndex;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f1488a) {
            case 0:
                this.f1489b.remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f1488a) {
            case 0:
                this.f1489b.set(obj);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public y(z zVar, int i2) {
        this.f1490c = zVar;
        this.f1489b = zVar.f1491a.listIterator(k.N(zVar, i2));
    }
}
