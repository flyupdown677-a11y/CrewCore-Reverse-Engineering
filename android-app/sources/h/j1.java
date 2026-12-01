package h;

/* JADX INFO: loaded from: classes.dex */
public final class j1 extends b.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1120b;

    public j1(String str) {
        t.e.e(str, "detail");
        this.f1120b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j1) && t.e.a(this.f1120b, ((j1) obj).f1120b);
    }

    public final int hashCode() {
        return this.f1120b.hashCode();
    }

    public final String toString() {
        return a.k.c("Failed(detail=", this.f1120b, ")");
    }
}
