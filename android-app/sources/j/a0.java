package j;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1465b;

    public /* synthetic */ a0(int i2, Object obj) {
        this.f1464a = i2;
        this.f1465b = obj;
    }

    @Override // j.e
    public final int a() {
        switch (this.f1464a) {
            case 0:
                return ((List) this.f1465b).size();
            default:
                return ((y.d) this.f1465b).f1583a.groupCount() + 1;
        }
    }

    @Override // j.e, java.util.List, java.util.Collection
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f1464a) {
            case 1:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i2) {
        switch (this.f1464a) {
            case 0:
                return ((List) this.f1465b).get(k.M(this, i2));
            default:
                String strGroup = ((y.d) this.f1465b).f1583a.group(i2);
                return strGroup == null ? "" : strGroup;
        }
    }

    @Override // j.e, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f1464a) {
            case 1:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // j.e, java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        switch (this.f1464a) {
            case 0:
                return new y(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // j.e, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f1464a) {
            case 1:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // j.e, java.util.List
    public ListIterator listIterator() {
        switch (this.f1464a) {
            case 0:
                return new y(this, 0);
            default:
                return super.listIterator();
        }
    }

    @Override // j.e, java.util.List
    public ListIterator listIterator(int i2) {
        switch (this.f1464a) {
            case 0:
                return new y(this, i2);
            default:
                return super.listIterator(i2);
        }
    }
}
