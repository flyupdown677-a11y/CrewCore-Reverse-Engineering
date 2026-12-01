package h;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends b.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1105b;

    public i1(String str) {
        t.e.e(str, "detail");
        this.f1105b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i1) && t.e.a(this.f1105b, ((i1) obj).f1105b);
    }

    public final int hashCode() {
        return this.f1105b.hashCode();
    }

    public final String toString() {
        return a.k.c("Active(detail=", this.f1105b, ")");
    }
}
