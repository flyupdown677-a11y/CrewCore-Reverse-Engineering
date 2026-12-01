package k;

import j.f;
import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ListIterator, u.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1493b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f1496e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1492a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1494c = -1;

    public a(c cVar, int i2) {
        this.f1496e = cVar;
        this.f1493b = i2;
        this.f1495d = ((AbstractList) cVar).modCount;
    }

    public void a() {
        if (((AbstractList) ((b) this.f1496e).f1501e).modCount != this.f1495d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f1492a) {
            case 0:
                a();
                b bVar = (b) this.f1496e;
                int i2 = this.f1493b;
                this.f1493b = i2 + 1;
                bVar.add(i2, obj);
                this.f1494c = -1;
                this.f1495d = ((AbstractList) bVar).modCount;
                break;
            default:
                b();
                c cVar = (c) this.f1496e;
                int i3 = this.f1493b;
                this.f1493b = i3 + 1;
                cVar.add(i3, obj);
                this.f1494c = -1;
                this.f1495d = ((AbstractList) cVar).modCount;
                break;
        }
    }

    public void b() {
        if (((AbstractList) ((c) this.f1496e)).modCount != this.f1495d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1492a) {
            case 0:
                return this.f1493b < ((b) this.f1496e).f1499c;
            default:
                return this.f1493b < ((c) this.f1496e).f1504b;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f1492a) {
            case 0:
                return this.f1493b > 0;
            default:
                return this.f1493b > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f1492a) {
            case 0:
                a();
                int i2 = this.f1493b;
                b bVar = (b) this.f1496e;
                if (i2 >= bVar.f1499c) {
                    throw new NoSuchElementException();
                }
                this.f1493b = i2 + 1;
                this.f1494c = i2;
                return bVar.f1497a[bVar.f1498b + i2];
            default:
                b();
                int i3 = this.f1493b;
                c cVar = (c) this.f1496e;
                if (i3 >= cVar.f1504b) {
                    throw new NoSuchElementException();
                }
                this.f1493b = i3 + 1;
                this.f1494c = i3;
                return cVar.f1503a[i3];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f1492a) {
            case 0:
                break;
        }
        return this.f1493b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f1492a) {
            case 0:
                a();
                int i2 = this.f1493b;
                if (i2 <= 0) {
                    throw new NoSuchElementException();
                }
                int i3 = i2 - 1;
                this.f1493b = i3;
                this.f1494c = i3;
                b bVar = (b) this.f1496e;
                return bVar.f1497a[bVar.f1498b + i3];
            default:
                b();
                int i4 = this.f1493b;
                if (i4 <= 0) {
                    throw new NoSuchElementException();
                }
                int i5 = i4 - 1;
                this.f1493b = i5;
                this.f1494c = i5;
                return ((c) this.f1496e).f1503a[i5];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i2;
        switch (this.f1492a) {
            case 0:
                i2 = this.f1493b;
                break;
            default:
                i2 = this.f1493b;
                break;
        }
        return i2 - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f1492a) {
            case 0:
                b bVar = (b) this.f1496e;
                a();
                int i2 = this.f1494c;
                if (i2 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                bVar.b(i2);
                this.f1493b = this.f1494c;
                this.f1494c = -1;
                this.f1495d = ((AbstractList) bVar).modCount;
                return;
            default:
                c cVar = (c) this.f1496e;
                b();
                int i3 = this.f1494c;
                if (i3 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                cVar.b(i3);
                this.f1493b = this.f1494c;
                this.f1494c = -1;
                this.f1495d = ((AbstractList) cVar).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f1492a) {
            case 0:
                a();
                int i2 = this.f1494c;
                if (i2 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((b) this.f1496e).set(i2, obj);
                return;
            default:
                b();
                int i3 = this.f1494c;
                if (i3 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((c) this.f1496e).set(i3, obj);
                return;
        }
    }

    public a(b bVar, int i2) {
        this.f1496e = bVar;
        this.f1493b = i2;
        this.f1495d = ((AbstractList) bVar).modCount;
    }
}
