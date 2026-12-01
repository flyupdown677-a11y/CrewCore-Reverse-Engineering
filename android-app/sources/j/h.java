package j;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f1475d = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f1477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1478c;

    public h() {
        this.f1477b = f1475d;
    }

    @Override // j.f
    public final int a() {
        return this.f1478c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int length;
        int i3 = this.f1478c;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(a.k.b("index: ", i2, ", size: ", i3));
        }
        if (i2 == i3) {
            addLast(obj);
            return;
        }
        if (i2 == 0) {
            addFirst(obj);
            return;
        }
        i();
        d(this.f1478c + 1);
        int iH = h(this.f1476a + i2);
        int i4 = this.f1478c;
        if (i2 < ((i4 + 1) >> 1)) {
            if (iH == 0) {
                Object[] objArr = this.f1477b;
                t.e.e(objArr, "<this>");
                iH = objArr.length;
            }
            int i5 = iH - 1;
            int i6 = this.f1476a;
            if (i6 == 0) {
                Object[] objArr2 = this.f1477b;
                t.e.e(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i6 - 1;
            }
            int i7 = this.f1476a;
            if (i5 >= i7) {
                Object[] objArr3 = this.f1477b;
                objArr3[length] = objArr3[i7];
                i.D(objArr3, objArr3, i7, i7 + 1, i5 + 1);
            } else {
                Object[] objArr4 = this.f1477b;
                i.D(objArr4, objArr4, i7 - 1, i7, objArr4.length);
                Object[] objArr5 = this.f1477b;
                objArr5[objArr5.length - 1] = objArr5[0];
                i.D(objArr5, objArr5, 0, 1, i5 + 1);
            }
            this.f1477b[i5] = obj;
            this.f1476a = length;
        } else {
            int iH2 = h(i4 + this.f1476a);
            if (iH < iH2) {
                Object[] objArr6 = this.f1477b;
                i.D(objArr6, objArr6, iH + 1, iH, iH2);
            } else {
                Object[] objArr7 = this.f1477b;
                i.D(objArr7, objArr7, 1, 0, iH2);
                Object[] objArr8 = this.f1477b;
                objArr8[0] = objArr8[objArr8.length - 1];
                i.D(objArr8, objArr8, iH + 1, iH, objArr8.length - 1);
            }
            this.f1477b[iH] = obj;
        }
        this.f1478c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        t.e.e(collection, "elements");
        int i3 = this.f1478c;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(a.k.b("index: ", i2, ", size: ", i3));
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i2 == this.f1478c) {
            return addAll(collection);
        }
        i();
        d(collection.size() + this.f1478c);
        int iH = h(this.f1478c + this.f1476a);
        int iH2 = h(this.f1476a + i2);
        int size = collection.size();
        if (i2 >= ((this.f1478c + 1) >> 1)) {
            int i4 = iH2 + size;
            if (iH2 < iH) {
                int i5 = size + iH;
                Object[] objArr = this.f1477b;
                if (i5 <= objArr.length) {
                    i.D(objArr, objArr, i4, iH2, iH);
                } else if (i4 >= objArr.length) {
                    i.D(objArr, objArr, i4 - objArr.length, iH2, iH);
                } else {
                    int length = iH - (i5 - objArr.length);
                    i.D(objArr, objArr, 0, length, iH);
                    Object[] objArr2 = this.f1477b;
                    i.D(objArr2, objArr2, i4, iH2, length);
                }
            } else {
                Object[] objArr3 = this.f1477b;
                i.D(objArr3, objArr3, size, 0, iH);
                Object[] objArr4 = this.f1477b;
                if (i4 >= objArr4.length) {
                    i.D(objArr4, objArr4, i4 - objArr4.length, iH2, objArr4.length);
                } else {
                    i.D(objArr4, objArr4, 0, objArr4.length - size, objArr4.length);
                    Object[] objArr5 = this.f1477b;
                    i.D(objArr5, objArr5, i4, iH2, objArr5.length - size);
                }
            }
            c(iH2, collection);
            return true;
        }
        int i6 = this.f1476a;
        int length2 = i6 - size;
        if (iH2 < i6) {
            Object[] objArr6 = this.f1477b;
            i.D(objArr6, objArr6, length2, i6, objArr6.length);
            if (size >= iH2) {
                Object[] objArr7 = this.f1477b;
                i.D(objArr7, objArr7, objArr7.length - size, 0, iH2);
            } else {
                Object[] objArr8 = this.f1477b;
                i.D(objArr8, objArr8, objArr8.length - size, 0, size);
                Object[] objArr9 = this.f1477b;
                i.D(objArr9, objArr9, 0, size, iH2);
            }
        } else if (length2 >= 0) {
            Object[] objArr10 = this.f1477b;
            i.D(objArr10, objArr10, length2, i6, iH2);
        } else {
            Object[] objArr11 = this.f1477b;
            length2 += objArr11.length;
            int i7 = iH2 - i6;
            int length3 = objArr11.length - length2;
            if (length3 >= i7) {
                i.D(objArr11, objArr11, length2, i6, iH2);
            } else {
                i.D(objArr11, objArr11, length2, i6, i6 + length3);
                Object[] objArr12 = this.f1477b;
                i.D(objArr12, objArr12, 0, this.f1476a + length3, iH2);
            }
        }
        this.f1476a = length2;
        c(f(iH2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        i();
        d(this.f1478c + 1);
        int length = this.f1476a;
        if (length == 0) {
            Object[] objArr = this.f1477b;
            t.e.e(objArr, "<this>");
            length = objArr.length;
        }
        int i2 = length - 1;
        this.f1476a = i2;
        this.f1477b[i2] = obj;
        this.f1478c++;
    }

    public final void addLast(Object obj) {
        i();
        d(a() + 1);
        this.f1477b[h(a() + this.f1476a)] = obj;
        this.f1478c = a() + 1;
    }

    @Override // j.f
    public final Object b(int i2) {
        int i3 = this.f1478c;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(a.k.b("index: ", i2, ", size: ", i3));
        }
        if (i2 == l.E(this)) {
            return removeLast();
        }
        if (i2 == 0) {
            return removeFirst();
        }
        i();
        int iH = h(this.f1476a + i2);
        Object[] objArr = this.f1477b;
        Object obj = objArr[iH];
        if (i2 < (this.f1478c >> 1)) {
            int i4 = this.f1476a;
            if (iH >= i4) {
                i.D(objArr, objArr, i4 + 1, i4, iH);
            } else {
                i.D(objArr, objArr, 1, 0, iH);
                Object[] objArr2 = this.f1477b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.f1476a;
                i.D(objArr2, objArr2, i5 + 1, i5, objArr2.length - 1);
            }
            Object[] objArr3 = this.f1477b;
            int i6 = this.f1476a;
            objArr3[i6] = null;
            this.f1476a = e(i6);
        } else {
            int iH2 = h(l.E(this) + this.f1476a);
            if (iH <= iH2) {
                Object[] objArr4 = this.f1477b;
                i.D(objArr4, objArr4, iH, iH + 1, iH2 + 1);
            } else {
                Object[] objArr5 = this.f1477b;
                i.D(objArr5, objArr5, iH, iH + 1, objArr5.length);
                Object[] objArr6 = this.f1477b;
                objArr6[objArr6.length - 1] = objArr6[0];
                i.D(objArr6, objArr6, 0, 1, iH2 + 1);
            }
            this.f1477b[iH2] = null;
        }
        this.f1478c--;
        return obj;
    }

    public final void c(int i2, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f1477b.length;
        while (i2 < length && it.hasNext()) {
            this.f1477b[i2] = it.next();
            i2++;
        }
        int i3 = this.f1476a;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.f1477b[i4] = it.next();
        }
        this.f1478c = collection.size() + this.f1478c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            i();
            g(this.f1476a, h(a() + this.f1476a));
        }
        this.f1476a = 0;
        this.f1478c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i2) {
        if (i2 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f1477b;
        if (i2 <= objArr.length) {
            return;
        }
        if (objArr == f1475d) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.f1477b = new Object[i2];
            return;
        }
        int length = objArr.length;
        int i3 = length + (length >> 1);
        if (i3 - i2 < 0) {
            i3 = i2;
        }
        if (i3 - 2147483639 > 0) {
            i3 = i2 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i3];
        i.D(objArr, objArr2, 0, this.f1476a, objArr.length);
        Object[] objArr3 = this.f1477b;
        int length2 = objArr3.length;
        int i4 = this.f1476a;
        i.D(objArr3, objArr2, length2 - i4, 0, i4);
        this.f1476a = 0;
        this.f1477b = objArr2;
    }

    public final int e(int i2) {
        Object[] objArr = this.f1477b;
        t.e.e(objArr, "<this>");
        if (i2 == objArr.length - 1) {
            return 0;
        }
        return i2 + 1;
    }

    public final int f(int i2) {
        return i2 < 0 ? i2 + this.f1477b.length : i2;
    }

    public final void g(int i2, int i3) {
        if (i2 < i3) {
            Object[] objArr = this.f1477b;
            t.e.e(objArr, "<this>");
            Arrays.fill(objArr, i2, i3, (Object) null);
        } else {
            Object[] objArr2 = this.f1477b;
            Arrays.fill(objArr2, i2, objArr2.length, (Object) null);
            Object[] objArr3 = this.f1477b;
            t.e.e(objArr3, "<this>");
            Arrays.fill(objArr3, 0, i3, (Object) null);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        int iA = a();
        if (i2 < 0 || i2 >= iA) {
            throw new IndexOutOfBoundsException(a.k.b("index: ", i2, ", size: ", iA));
        }
        return this.f1477b[h(this.f1476a + i2)];
    }

    public final int h(int i2) {
        Object[] objArr = this.f1477b;
        return i2 >= objArr.length ? i2 - objArr.length : i2;
    }

    public final void i() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i2;
        int iH = h(a() + this.f1476a);
        int length = this.f1476a;
        if (length < iH) {
            while (length < iH) {
                if (t.e.a(obj, this.f1477b[length])) {
                    i2 = this.f1476a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iH) {
            return -1;
        }
        int length2 = this.f1477b.length;
        while (length < length2) {
            if (t.e.a(obj, this.f1477b[length])) {
                i2 = this.f1476a;
            } else {
                length++;
            }
        }
        for (int i3 = 0; i3 < iH; i3++) {
            if (t.e.a(obj, this.f1477b[i3])) {
                length = i3 + this.f1477b.length;
                i2 = this.f1476a;
            }
        }
        return -1;
        return length - i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i2;
        int iH = h(this.f1478c + this.f1476a);
        int i3 = this.f1476a;
        if (i3 < iH) {
            length = iH - 1;
            if (i3 <= length) {
                while (!t.e.a(obj, this.f1477b[length])) {
                    if (length != i3) {
                        length--;
                    }
                }
                i2 = this.f1476a;
                return length - i2;
            }
            return -1;
        }
        if (i3 > iH) {
            for (int i4 = iH - 1; -1 < i4; i4--) {
                if (t.e.a(obj, this.f1477b[i4])) {
                    length = i4 + this.f1477b.length;
                    i2 = this.f1476a;
                    return length - i2;
                }
            }
            Object[] objArr = this.f1477b;
            t.e.e(objArr, "<this>");
            length = objArr.length - 1;
            int i5 = this.f1476a;
            if (i5 <= length) {
                while (!t.e.a(obj, this.f1477b[length])) {
                    if (length != i5) {
                        length--;
                    }
                }
                i2 = this.f1476a;
                return length - i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        b(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iH;
        t.e.e(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f1477b.length != 0) {
            int iH2 = h(this.f1478c + this.f1476a);
            int i2 = this.f1476a;
            if (i2 < iH2) {
                iH = i2;
                while (i2 < iH2) {
                    Object obj = this.f1477b[i2];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.f1477b[iH] = obj;
                        iH++;
                    }
                    i2++;
                }
                Object[] objArr = this.f1477b;
                t.e.e(objArr, "<this>");
                Arrays.fill(objArr, iH, iH2, (Object) null);
            } else {
                int length = this.f1477b.length;
                boolean z2 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.f1477b;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.f1477b[i3] = obj2;
                        i3++;
                    }
                    i2++;
                }
                iH = h(i3);
                for (int i4 = 0; i4 < iH2; i4++) {
                    Object[] objArr3 = this.f1477b;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.f1477b[iH] = obj3;
                        iH = e(iH);
                    }
                }
                z = z2;
            }
            if (z) {
                i();
                this.f1478c = f(iH - this.f1476a);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        i();
        Object[] objArr = this.f1477b;
        int i2 = this.f1476a;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.f1476a = e(i2);
        this.f1478c = a() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        i();
        int iH = h(l.E(this) + this.f1476a);
        Object[] objArr = this.f1477b;
        Object obj = objArr[iH];
        objArr[iH] = null;
        this.f1478c = a() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        b.b.e(i2, i3, this.f1478c);
        int i4 = i3 - i2;
        if (i4 == 0) {
            return;
        }
        if (i4 == this.f1478c) {
            clear();
            return;
        }
        if (i4 == 1) {
            b(i2);
            return;
        }
        i();
        if (i2 < this.f1478c - i3) {
            int iH = h((i2 - 1) + this.f1476a);
            int iH2 = h((i3 - 1) + this.f1476a);
            while (i2 > 0) {
                int i5 = iH + 1;
                int iMin = Math.min(i2, Math.min(i5, iH2 + 1));
                Object[] objArr = this.f1477b;
                int i6 = iH2 - iMin;
                int i7 = iH - iMin;
                i.D(objArr, objArr, i6 + 1, i7 + 1, i5);
                iH = f(i7);
                iH2 = f(i6);
                i2 -= iMin;
            }
            int iH3 = h(this.f1476a + i4);
            g(this.f1476a, iH3);
            this.f1476a = iH3;
        } else {
            int iH4 = h(this.f1476a + i3);
            int iH5 = h(this.f1476a + i2);
            int i8 = this.f1478c;
            while (true) {
                i8 -= i3;
                if (i8 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f1477b;
                i3 = Math.min(i8, Math.min(objArr2.length - iH4, objArr2.length - iH5));
                Object[] objArr3 = this.f1477b;
                int i9 = iH4 + i3;
                i.D(objArr3, objArr3, iH5, iH4, i9);
                iH4 = h(i9);
                iH5 = h(iH5 + i3);
            }
            int iH6 = h(this.f1478c + this.f1476a);
            g(f(iH6 - i4), iH6);
        }
        this.f1478c -= i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iH;
        t.e.e(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f1477b.length != 0) {
            int iH2 = h(this.f1478c + this.f1476a);
            int i2 = this.f1476a;
            if (i2 < iH2) {
                iH = i2;
                while (i2 < iH2) {
                    Object obj = this.f1477b[i2];
                    if (collection.contains(obj)) {
                        this.f1477b[iH] = obj;
                        iH++;
                    } else {
                        z = true;
                    }
                    i2++;
                }
                Object[] objArr = this.f1477b;
                t.e.e(objArr, "<this>");
                Arrays.fill(objArr, iH, iH2, (Object) null);
            } else {
                int length = this.f1477b.length;
                boolean z2 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.f1477b;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (collection.contains(obj2)) {
                        this.f1477b[i3] = obj2;
                        i3++;
                    } else {
                        z2 = true;
                    }
                    i2++;
                }
                iH = h(i3);
                for (int i4 = 0; i4 < iH2; i4++) {
                    Object[] objArr3 = this.f1477b;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (collection.contains(obj3)) {
                        this.f1477b[iH] = obj3;
                        iH = e(iH);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                i();
                this.f1478c = f(iH - this.f1476a);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        int iA = a();
        if (i2 < 0 || i2 >= iA) {
            throw new IndexOutOfBoundsException(a.k.b("index: ", i2, ", size: ", iA));
        }
        int iH = h(this.f1476a + i2);
        Object[] objArr = this.f1477b;
        Object obj2 = objArr[iH];
        objArr[iH] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    public h(int i2) {
        this.f1477b = new Object[1024];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        t.e.e(objArr, "array");
        int length = objArr.length;
        int i2 = this.f1478c;
        if (length < i2) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i2);
            t.e.c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        int iH = h(this.f1478c + this.f1476a);
        int i3 = this.f1476a;
        if (i3 < iH) {
            i.D(this.f1477b, objArr, 0, i3, iH);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f1477b;
            i.D(objArr2, objArr, 0, this.f1476a, objArr2.length);
            Object[] objArr3 = this.f1477b;
            i.D(objArr3, objArr, objArr3.length - this.f1476a, 0, iH);
        }
        int i4 = this.f1478c;
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        t.e.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        i();
        d(collection.size() + a());
        c(h(a() + this.f1476a), collection);
        return true;
    }
}
