package d;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f754b;

    public t(boolean z, boolean z2) {
        this.f753a = z;
        this.f754b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f753a == tVar.f753a && this.f754b == tVar.f754b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f754b) + (Boolean.hashCode(this.f753a) * 31);
    }

    public final String toString() {
        return "Decision(keepRecord=" + this.f753a + ", retryThisProcess=" + this.f754b + ")";
    }
}
