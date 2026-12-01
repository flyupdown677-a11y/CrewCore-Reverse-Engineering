package a;

/* JADX INFO: loaded from: classes.dex */
public final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f449c;

    public t1(String str, String str2, long j2) {
        this.f447a = str;
        this.f448b = str2;
        this.f449c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return t.e.a(this.f447a, t1Var.f447a) && t.e.a(this.f448b, t1Var.f448b) && this.f449c == t1Var.f449c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f449c) + k.a(this.f447a.hashCode() * 31, 31, this.f448b);
    }

    public final String toString() {
        StringBuilder sbD = k.d("Remembered(displayName=", this.f447a, ", shortId=", this.f448b, ", expiresAtEpochSeconds=");
        sbD.append(this.f449c);
        sbD.append(")");
        return sbD.toString();
    }
}
