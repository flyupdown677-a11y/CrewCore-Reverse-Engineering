package v;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f1556d = new c(1, 0, 1);

    @Override // v.a
    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (isEmpty() && ((c) obj).isEmpty()) {
            return true;
        }
        c cVar = (c) obj;
        return this.f1549a == cVar.f1549a && this.f1550b == cVar.f1550b;
    }

    @Override // v.a
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f1549a * 31) + this.f1550b;
    }

    @Override // v.a
    public final boolean isEmpty() {
        return this.f1549a > this.f1550b;
    }

    @Override // v.a
    public final String toString() {
        return this.f1549a + ".." + this.f1550b;
    }
}
