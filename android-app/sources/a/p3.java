package a;

/* JADX INFO: loaded from: classes.dex */
public final class p3 extends s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t3 f356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f357b;

    public p3(t3 t3Var, String str) {
        this.f356a = t3Var;
        this.f357b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) obj;
        return this.f356a == p3Var.f356a && t.e.a(this.f357b, p3Var.f357b);
    }

    public final int hashCode() {
        int iHashCode = this.f356a.hashCode() * 31;
        String str = this.f357b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "NotPossible(reason=" + this.f356a + ", key=" + this.f357b + ")";
    }
}
