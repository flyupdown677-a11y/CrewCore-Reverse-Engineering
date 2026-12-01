package k;

import a.k;
import j.f;
import j.i;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import t.e;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f1497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f1500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f1501e;

    public b(Object[] objArr, int i2, int i3, b bVar, c cVar) {
        e.e(objArr, "backing");
        e.e(cVar, "root");
        this.f1497a = objArr;
        this.f1498b = i2;
        this.f1499c = i3;
        this.f1500d = bVar;
        this.f1501e = cVar;
        ((AbstractList) this).modCount = ((AbstractList) cVar).modCount;
    }

    @Override // j.f
    public final int a() {
        f();
        return this.f1499c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g();
        f();
        e(this.f1498b + this.f1499c, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        e.e(collection, "elements");
        g();
        f();
        int size = collection.size();
        d(this.f1498b + this.f1499c, collection, size);
        return size > 0;
    }

    @Override // j.f
    public final Object b(int i2) {
        g();
        f();
        int i3 = this.f1499c;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(k.b("index: ", i2, ", size: ", i3));
        }
        return h(this.f1498b + i2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        g();
        f();
        i(this.f1498b, this.f1499c);
    }

    public final void d(int i2, Collection collection, int i3) {
        ((AbstractList) this).modCount++;
        c cVar = this.f1501e;
        b bVar = this.f1500d;
        if (bVar != null) {
            bVar.d(i2, collection, i3);
        } else {
            c cVar2 = c.f1502d;
            cVar.d(i2, collection, i3);
        }
        this.f1497a = cVar.f1503a;
        this.f1499c += i3;
    }

    public final void e(int i2, Object obj) {
        ((AbstractList) this).modCount++;
        c cVar = this.f1501e;
        b bVar = this.f1500d;
        if (bVar != null) {
            bVar.e(i2, obj);
        } else {
            c cVar2 = c.f1502d;
            cVar.e(i2, obj);
        }
        this.f1497a = cVar.f1503a;
        this.f1499c++;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        f();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f1497a;
            int i2 = this.f1499c;
            if (i2 == list.size()) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (e.a(objArr[this.f1498b + i3], list.get(i3))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f() {
        if (((AbstractList) this.f1501e).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void g() {
        if (this.f1501e.f1505c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        f();
        int i3 = this.f1499c;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(k.b("index: ", i2, ", size: ", i3));
        }
        return this.f1497a[this.f1498b + i2];
    }

    public final Object h(int i2) {
        Object objH;
        ((AbstractList) this).modCount++;
        b bVar = this.f1500d;
        if (bVar != null) {
            objH = bVar.h(i2);
        } else {
            c cVar = c.f1502d;
            objH = this.f1501e.h(i2);
        }
        this.f1499c--;
        return objH;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        f();
        Object[] objArr = this.f1497a;
        int i2 = this.f1499c;
        int iHashCode = 1;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[this.f1498b + i3];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i2, int i3) {
        if (i3 > 0) {
            ((AbstractList) this).modCount++;
        }
        b bVar = this.f1500d;
        if (bVar != null) {
            bVar.i(i2, i3);
        } else {
            c cVar = c.f1502d;
            this.f1501e.i(i2, i3);
        }
        this.f1499c -= i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        f();
        for (int i2 = 0; i2 < this.f1499c; i2++) {
            if (e.a(this.f1497a[this.f1498b + i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        f();
        return this.f1499c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int j(int i2, int i3, Collection collection, boolean z) {
        int iJ;
        b bVar = this.f1500d;
        if (bVar != null) {
            iJ = bVar.j(i2, i3, collection, z);
        } else {
            c cVar = c.f1502d;
            iJ = this.f1501e.j(i2, i3, collection, z);
        }
        if (iJ > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f1499c -= iJ;
        return iJ;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        f();
        for (int i2 = this.f1499c - 1; i2 >= 0; i2--) {
            if (e.a(this.f1497a[this.f1498b + i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        g();
        f();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        e.e(collection, "elements");
        g();
        f();
        return j(this.f1498b, this.f1499c, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        e.e(collection, "elements");
        g();
        f();
        return j(this.f1498b, this.f1499c, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        g();
        f();
        int i3 = this.f1499c;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(k.b("index: ", i2, ", size: ", i3));
        }
        Object[] objArr = this.f1497a;
        int i4 = this.f1498b;
        Object obj2 = objArr[i4 + i2];
        objArr[i4 + i2] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i2, int i3) {
        b.b.e(i2, i3, this.f1499c);
        return new b(this.f1497a, this.f1498b + i2, i3 - i2, this, this.f1501e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        e.e(objArr, "array");
        f();
        int length = objArr.length;
        int i2 = this.f1499c;
        int i3 = this.f1498b;
        if (length < i2) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f1497a, i3, i2 + i3, objArr.getClass());
            e.d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        i.D(this.f1497a, objArr, 0, i3, i2 + i3);
        int i4 = this.f1499c;
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        f();
        return b.b.a(this.f1497a, this.f1498b, this.f1499c, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        f();
        int i3 = this.f1499c;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(k.b("index: ", i2, ", size: ", i3));
        }
        return new a(this, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        g();
        f();
        int i3 = this.f1499c;
        if (i2 >= 0 && i2 <= i3) {
            e(this.f1498b + i2, obj);
            return;
        }
        throw new IndexOutOfBoundsException(k.b("index: ", i2, ", size: ", i3));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        e.e(collection, "elements");
        g();
        f();
        int i3 = this.f1499c;
        if (i2 >= 0 && i2 <= i3) {
            int size = collection.size();
            d(this.f1498b + i2, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(k.b("index: ", i2, ", size: ", i3));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        f();
        Object[] objArr = this.f1497a;
        int i2 = this.f1499c;
        int i3 = this.f1498b;
        int i4 = i2 + i3;
        e.e(objArr, "<this>");
        b.b.l(i4, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i3, i4);
        e.d(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }
}
