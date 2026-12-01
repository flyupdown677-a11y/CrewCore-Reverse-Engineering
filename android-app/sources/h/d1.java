package h;

/* JADX INFO: loaded from: classes.dex */
public final class d1 extends b.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1015c;

    public d1(int i2, long j2) {
        this.f1014b = i2;
        this.f1015c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return this.f1014b == d1Var.f1014b && this.f1015c == d1Var.f1015c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1015c) + (Integer.hashCode(this.f1014b) * 31);
    }

    public final String toString() {
        return "Adapting(stage=" + this.f1014b + ", startedAtMs=" + this.f1015c + ")";
    }
}
