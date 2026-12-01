package t;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f1544a;

    public g(Class cls) {
        this.f1544a = cls;
    }

    @Override // t.b
    public final Class a() {
        return this.f1544a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return e.a(this.f1544a, ((g) obj).f1544a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1544a.hashCode();
    }

    public final String toString() {
        return this.f1544a.toString() + " (Kotlin reflection is not available)";
    }
}
