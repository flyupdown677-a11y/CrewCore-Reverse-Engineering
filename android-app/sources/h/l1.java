package h;

/* JADX INFO: loaded from: classes.dex */
public final class l1 extends b.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f.d f1177b;

    public l1(f.d dVar) {
        t.e.e(dVar, "code");
        this.f1177b = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l1) && this.f1177b == ((l1) obj).f1177b;
    }

    public final int hashCode() {
        return this.f1177b.hashCode();
    }

    public final String toString() {
        return "ActionRequired(code=" + this.f1177b + ")";
    }
}
