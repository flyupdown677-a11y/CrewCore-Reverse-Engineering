package v;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1555d;

    public b(int i2, int i3, int i4) {
        this.f1552a = i4;
        this.f1553b = i3;
        boolean z = false;
        if (i4 <= 0 ? i2 >= i3 : i2 <= i3) {
            z = true;
        }
        this.f1554c = z;
        this.f1555d = z ? i2 : i3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1554c;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public final int nextInt() {
        int i2 = this.f1555d;
        if (i2 != this.f1553b) {
            this.f1555d = this.f1552a + i2;
            return i2;
        }
        if (!this.f1554c) {
            throw new NoSuchElementException();
        }
        this.f1554c = false;
        return i2;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
