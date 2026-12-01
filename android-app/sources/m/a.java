package m;

import a.k;
import j.e;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Enum[] f1506a;

    public a(Enum[] enumArr) {
        this.f1506a = enumArr;
    }

    @Override // j.e
    public final int a() {
        return this.f1506a.length;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    @Override // j.e, java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        Enum r0;
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r4 = (Enum) obj;
        int iOrdinal = r4.ordinal();
        if (iOrdinal >= 0) {
            Enum[] enumArr = this.f1506a;
            if (iOrdinal < enumArr.length) {
                r0 = enumArr[iOrdinal];
            } else {
                r0 = null;
            }
        } else {
            r0 = null;
        }
        return r0 == r4;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        Enum[] enumArr = this.f1506a;
        int length = enumArr.length;
        if (i2 < 0 || i2 >= length) {
            throw new IndexOutOfBoundsException(k.b("index: ", i2, ", size: ", length));
        }
        return enumArr[i2];
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    @Override // j.e, java.util.List
    public final int indexOf(Object obj) {
        Enum r1;
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r4 = (Enum) obj;
        int iOrdinal = r4.ordinal();
        if (iOrdinal >= 0) {
            Enum[] enumArr = this.f1506a;
            if (iOrdinal < enumArr.length) {
                r1 = enumArr[iOrdinal];
            } else {
                r1 = null;
            }
        } else {
            r1 = null;
        }
        if (r1 == r4) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // j.e, java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return indexOf((Enum) obj);
        }
        return -1;
    }
}
