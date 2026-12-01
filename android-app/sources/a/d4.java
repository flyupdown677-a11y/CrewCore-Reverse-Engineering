package a;

/* JADX INFO: loaded from: classes.dex */
public final class d4 extends e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f87a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y3 f88b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f89c;

    public d4(String str, y3 y3Var, long j2) {
        t.e.e(str, "key");
        this.f87a = str;
        this.f88b = y3Var;
        this.f89c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d4)) {
            return false;
        }
        d4 d4Var = (d4) obj;
        return t.e.a(this.f87a, d4Var.f87a) && this.f88b == d4Var.f88b && this.f89c == d4Var.f89c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f89c) + ((this.f88b.hashCode() + (this.f87a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Running(key=" + this.f87a + ", stage=" + this.f88b + ", startedAtMs=" + this.f89c + ")";
    }
}
