package j;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class z extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1491a;

    public z(ArrayList arrayList) {
        this.f1491a = arrayList;
    }

    @Override // j.f
    public final int a() {
        return this.f1491a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        this.f1491a.add(k.N(this, i2), obj);
    }

    @Override // j.f
    public final Object b(int i2) {
        return this.f1491a.remove(k.M(this, i2));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f1491a.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        return this.f1491a.get(k.M(this, i2));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new y(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return new y(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        return this.f1491a.set(k.M(this, i2), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        return new y(this, i2);
    }
}
