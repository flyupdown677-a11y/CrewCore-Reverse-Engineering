package h;

/* JADX INFO: loaded from: classes.dex */
public final class m1 extends b.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1184b;

    public m1(String str) {
        t.e.e(str, "detected");
        this.f1184b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m1) && t.e.a(this.f1184b, ((m1) obj).f1184b);
    }

    public final int hashCode() {
        return this.f1184b.hashCode();
    }

    public final String toString() {
        return a.k.c("Adapted(detected=", this.f1184b, ")");
    }
}
