package k;

import a.k;
import j.f;
import j.i;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import t.e;

/* JADX INFO: loaded from: classes.dex */
public final class c extends f implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f1502d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f1503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1505c;

    static {
        c cVar = new c(0);
        cVar.f1505c = true;
        f1502d = cVar;
    }

    public c(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f1503a = new Object[i2];
    }

    @Override // j.f
    public final int a() {
        return this.f1504b;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        f();
        int i2 = this.f1504b;
        ((AbstractList) this).modCount++;
        g(i2, 1);
        this.f1503a[i2] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        e.e(collection, "elements");
        f();
        int size = collection.size();
        d(this.f1504b, collection, size);
        return size > 0;
    }

    @Override // j.f
    public final Object b(int i2) {
        f();
        int i3 = this.f1504b;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(k.b("index: ", i2, ", size: ", i3));
        }
        return h(i2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        f();
        i(0, this.f1504b);
    }

    public final void d(int i2, Collection collection, int i3) {
        ((AbstractList) this).modCount++;
        g(i2, i3);
        Iterator it = collection.iterator();
        for (int i4 = 0; i4 < i3; i4++) {
            this.f1503a[i2 + i4] = it.next();
        }
    }

    public final void e(int i2, Object obj) {
        ((AbstractList) this).modCount++;
        g(i2, 1);
        this.f1503a[i2] = obj;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f1503a;
            int i2 = this.f1504b;
            if (i2 == list.size()) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (e.a(objArr[i3], list.get(i3))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f() {
        if (this.f1505c) {
            throw new UnsupportedOperationException();
        }
    }

    public final void g(int i2, int i3) {
        int i4 = this.f1504b + i3;
        if (i4 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f1503a;
        if (i4 > objArr.length) {
            int length = objArr.length;
            int i5 = length + (length >> 1);
            if (i5 - i4 < 0) {
                i5 = i4;
            }
            if (i5 - 2147483639 > 0) {
                i5 = i4 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i5);
            e.d(objArrCopyOf, "copyOf(...)");
            this.f1503a = objArrCopyOf;
        }
        Object[] objArr2 = this.f1503a;
        i.D(objArr2, objArr2, i2 + i3, i2, this.f1504b);
        this.f1504b += i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        int i3 = this.f1504b;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(k.b("index: ", i2, ", size: ", i3));
        }
        return this.f1503a[i2];
    }

    public final Object h(int i2) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f1503a;
        Object obj = objArr[i2];
        i.D(objArr, objArr, i2, i2 + 1, this.f1504b);
        Object[] objArr2 = this.f1503a;
        int i3 = this.f1504b - 1;
        e.e(objArr2, "<this>");
        objArr2[i3] = null;
        this.f1504b--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f1503a;
        int i2 = this.f1504b;
        int iHashCode = 1;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[i3];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i2, int i3) {
        if (i3 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f1503a;
        i.D(objArr, objArr, i2, i2 + i3, this.f1504b);
        Object[] objArr2 = this.f1503a;
        int i4 = this.f1504b;
        e.e(objArr2, "<this>");
        for (int i5 = i4 - i3; i5 < i4; i5++) {
            objArr2[i5] = null;
        }
        this.f1504b -= i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i2 = 0; i2 < this.f1504b; i2++) {
            if (e.a(this.f1503a[i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f1504b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int j(int i2, int i3, Collection collection, boolean z) {
        int i4 = 0;
        int i5 = 0;
        while (i4 < i3) {
            int i6 = i2 + i4;
            if (collection.contains(this.f1503a[i6]) == z) {
                Object[] objArr = this.f1503a;
                i4++;
                objArr[i5 + i2] = objArr[i6];
                i5++;
            } else {
                i4++;
            }
        }
        int i7 = i3 - i5;
        Object[] objArr2 = this.f1503a;
        i.D(objArr2, objArr2, i2 + i5, i3 + i2, this.f1504b);
        Object[] objArr3 = this.f1503a;
        int i8 = this.f1504b;
        e.e(objArr3, "<this>");
        for (int i9 = i8 - i7; i9 < i8; i9++) {
            objArr3[i9] = null;
        }
        if (i7 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f1504b -= i7;
        return i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i2 = this.f1504b - 1; i2 >= 0; i2--) {
            if (e.a(this.f1503a[i2], obj)) {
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
        f();
        return j(0, this.f1504b, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        e.e(collection, "elements");
        f();
        return j(0, this.f1504b, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        f();
        int i3 = this.f1504b;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(k.b("index: ", i2, ", size: ", i3));
        }
        Object[] objArr = this.f1503a;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i2, int i3) {
        b.b.e(i2, i3, this.f1504b);
        return new b(this.f1503a, i2, i3 - i2, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        e.e(objArr, "array");
        int length = objArr.length;
        int i2 = this.f1504b;
        if (length < i2) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f1503a, 0, i2, objArr.getClass());
            e.d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        i.D(this.f1503a, objArr, 0, 0, i2);
        int i3 = this.f1504b;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return b.b.a(this.f1503a, 0, this.f1504b, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        int i3 = this.f1504b;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(k.b("index: ", i2, ", size: ", i3));
        }
        return new a(this, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        e.e(collection, "elements");
        f();
        int i3 = this.f1504b;
        if (i2 >= 0 && i2 <= i3) {
            int size = collection.size();
            d(i2, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(k.b("index: ", i2, ", size: ", i3));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        f();
        int i3 = this.f1504b;
        if (i2 >= 0 && i2 <= i3) {
            ((AbstractList) this).modCount++;
            g(i2, 1);
            this.f1503a[i2] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(k.b("index: ", i2, ", size: ", i3));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        Object[] objArr = this.f1503a;
        int i2 = this.f1504b;
        e.e(objArr, "<this>");
        b.b.l(i2, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, 0, i2);
        e.d(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }
}
