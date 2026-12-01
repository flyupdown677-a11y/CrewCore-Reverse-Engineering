package a;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f531c;

    public x(boolean z, boolean z2, long j2) {
        this.f529a = z;
        this.f530b = z2;
        this.f531c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f529a == xVar.f529a && this.f530b == xVar.f530b && this.f531c == xVar.f531c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f531c) + ((Boolean.hashCode(this.f530b) + (Boolean.hashCode(this.f529a) * 31)) * 31);
    }

    public final String toString() {
        return "ClipFacts(plainText=" + this.f529a + ", markedSensitive=" + this.f530b + ", timestampMillis=" + this.f531c + ")";
    }
}
