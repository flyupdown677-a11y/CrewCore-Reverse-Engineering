package a;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f80a;

    public d0(b0 b0Var) {
        this.f80a = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && this.f80a == ((d0) obj).f80a;
    }

    public final int hashCode() {
        return this.f80a.hashCode();
    }

    public final String toString() {
        return "Skip(reason=" + this.f80a + ")";
    }
}
