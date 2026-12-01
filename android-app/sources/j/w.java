package j;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1487b;

    public w(int i2, Object obj) {
        this.f1486a = i2;
        this.f1487b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f1486a == wVar.f1486a && t.e.a(this.f1487b, wVar.f1487b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f1486a) * 31;
        Object obj = this.f1487b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f1486a + ", value=" + this.f1487b + ')';
    }
}
