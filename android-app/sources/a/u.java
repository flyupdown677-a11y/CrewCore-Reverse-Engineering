package a;

/* JADX INFO: loaded from: classes.dex */
public final class u extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f472a;

    public u(int i2) {
        this.f472a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && this.f472a == ((u) obj).f472a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f472a);
    }

    public final String toString() {
        return "Ok(plugins=" + this.f472a + ")";
    }
}
