package h;

/* JADX INFO: loaded from: classes.dex */
public final class s1 extends b.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1287d;

    public s1(String str, String str2, boolean z) {
        t.e.e(str, "detected");
        t.e.e(str2, "measured");
        this.f1285b = str;
        this.f1286c = str2;
        this.f1287d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return t.e.a(this.f1285b, s1Var.f1285b) && t.e.a(this.f1286c, s1Var.f1286c) && this.f1287d == s1Var.f1287d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f1287d) + a.k.a(this.f1285b.hashCode() * 31, 31, this.f1286c);
    }

    public final String toString() {
        StringBuilder sbD = a.k.d("Untested(detected=", this.f1285b, ", measured=", this.f1286c, ", gameIsOlder=");
        sbD.append(this.f1287d);
        sbD.append(")");
        return sbD.toString();
    }
}
