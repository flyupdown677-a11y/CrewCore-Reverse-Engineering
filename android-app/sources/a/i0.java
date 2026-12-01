package a;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f207b;

    public i0(String str, String str2) {
        t.e.e(str, "stamp");
        this.f206a = str;
        this.f207b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return t.e.a(this.f206a, i0Var.f206a) && t.e.a(this.f207b, i0Var.f207b);
    }

    public final int hashCode() {
        return this.f207b.hashCode() + (this.f206a.hashCode() * 31);
    }

    public final String toString() {
        return "NativeSignal(stamp=" + this.f206a + ", text=" + this.f207b + ")";
    }
}
