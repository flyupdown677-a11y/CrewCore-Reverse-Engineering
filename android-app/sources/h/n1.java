package h;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends b.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1203d;

    public n1(String str, int i2, long j2) {
        t.e.e(str, "detected");
        this.f1201b = str;
        this.f1202c = i2;
        this.f1203d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        return t.e.a(this.f1201b, n1Var.f1201b) && this.f1202c == n1Var.f1202c && this.f1203d == n1Var.f1203d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1203d) + ((Integer.hashCode(this.f1202c) + (this.f1201b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Adapting(detected=" + this.f1201b + ", stage=" + this.f1202c + ", startedAtMs=" + this.f1203d + ")";
    }
}
