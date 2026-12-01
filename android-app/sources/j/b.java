package j;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class b implements Iterator, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1466a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1468c;

    public b(Object[] objArr) {
        t.e.e(objArr, "array");
        this.f1468c = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1466a) {
            case 0:
                return this.f1467b < ((e) this.f1468c).a();
            case 1:
                return ((Iterator) this.f1468c).hasNext();
            default:
                return this.f1467b < ((Object[]) this.f1468c).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1466a) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                e eVar = (e) this.f1468c;
                int i2 = this.f1467b;
                this.f1467b = i2 + 1;
                return eVar.get(i2);
            case 1:
                int i3 = this.f1467b;
                this.f1467b = i3 + 1;
                if (i3 >= 0) {
                    return new w(i3, ((Iterator) this.f1468c).next());
                }
                l.J();
                throw null;
            default:
                try {
                    Object[] objArr = (Object[]) this.f1468c;
                    int i4 = this.f1467b;
                    this.f1467b = i4 + 1;
                    return objArr[i4];
                } catch (ArrayIndexOutOfBoundsException e2) {
                    this.f1467b--;
                    throw new NoSuchElementException(e2.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1466a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(Iterator it) {
        t.e.e(it, "iterator");
        this.f1468c = it;
    }

    public b(e eVar) {
        this.f1468c = eVar;
    }
}
