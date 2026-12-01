package h;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends b.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1024b;

    public e1(String str) {
        t.e.e(str, "reason");
        this.f1024b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e1) && t.e.a(this.f1024b, ((e1) obj).f1024b);
    }

    public final int hashCode() {
        return this.f1024b.hashCode();
    }

    public final String toString() {
        return a.k.c("CannotAdapt(reason=", this.f1024b, ")");
    }
}
