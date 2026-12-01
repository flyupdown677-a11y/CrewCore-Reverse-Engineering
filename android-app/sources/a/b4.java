package a;

/* JADX INFO: loaded from: classes.dex */
public final class b4 extends e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y3 f50b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51c;

    public b4(String str, y3 y3Var, String str2) {
        t.e.e(str, "key");
        this.f49a = str;
        this.f50b = y3Var;
        this.f51c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b4)) {
            return false;
        }
        b4 b4Var = (b4) obj;
        return t.e.a(this.f49a, b4Var.f49a) && this.f50b == b4Var.f50b && t.e.a(this.f51c, b4Var.f51c);
    }

    public final int hashCode() {
        return this.f51c.hashCode() + ((this.f50b.hashCode() + (this.f49a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Failed(key=" + this.f49a + ", stage=" + this.f50b + ", detail=" + this.f51c + ")";
    }
}
