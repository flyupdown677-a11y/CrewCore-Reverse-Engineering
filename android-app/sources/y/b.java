package y;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1574a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v.c f1577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f1579f;

    public b(c cVar) {
        this.f1579f = cVar;
        int i2 = b.b.i(0, 0, cVar.f1580a.length());
        this.f1575b = i2;
        this.f1576c = i2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    /* JADX WARN: Type inference failed for: r0v1, types: [s.p, t.f] */
    public final void a() {
        i.c cVar;
        c cVar2 = this.f1579f;
        CharSequence charSequence = cVar2.f1580a;
        int i2 = this.f1576c;
        if (i2 < 0) {
            this.f1574a = 0;
            this.f1577d = null;
            return;
        }
        int i3 = cVar2.f1581b;
        if (i3 > 0) {
            int i4 = this.f1578e + 1;
            this.f1578e = i4;
            if (i4 >= i3) {
                this.f1577d = new v.c(this.f1575b, i.l(charSequence), 1);
                this.f1576c = -1;
            } else if (i2 > charSequence.length() && (cVar = (i.c) cVar2.f1582c.b(charSequence, Integer.valueOf(this.f1576c))) != null) {
                int iIntValue = ((Number) cVar.f1454a).intValue();
                int iIntValue2 = ((Number) cVar.f1455b).intValue();
                this.f1577d = b.b.B(this.f1575b, iIntValue);
                int i5 = iIntValue + iIntValue2;
                this.f1575b = i5;
                this.f1576c = i5 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.f1577d = new v.c(this.f1575b, i.l(charSequence), 1);
                this.f1576c = -1;
            }
        } else if (i2 > charSequence.length()) {
            this.f1577d = new v.c(this.f1575b, i.l(charSequence), 1);
            this.f1576c = -1;
        } else {
            int iIntValue3 = ((Number) cVar.f1454a).intValue();
            int iIntValue4 = ((Number) cVar.f1455b).intValue();
            this.f1577d = b.b.B(this.f1575b, iIntValue3);
            int i6 = iIntValue3 + iIntValue4;
            this.f1575b = i6;
            this.f1576c = i6 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.f1574a = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f1574a == -1) {
            a();
        }
        return this.f1574a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f1574a == -1) {
            a();
        }
        if (this.f1574a == 0) {
            throw new NoSuchElementException();
        }
        v.c cVar = this.f1577d;
        t.e.c(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f1577d = null;
        this.f1574a = -1;
        return cVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
