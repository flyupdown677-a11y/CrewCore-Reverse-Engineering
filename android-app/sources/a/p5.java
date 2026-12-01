package a;

/* JADX INFO: loaded from: classes.dex */
public final class p5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o5 f361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f363d;

    public p5(boolean z, o5 o5Var, Long l, int i2) {
        this.f360a = z;
        this.f361b = o5Var;
        this.f362c = l;
        this.f363d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p5)) {
            return false;
        }
        p5 p5Var = (p5) obj;
        return this.f360a == p5Var.f360a && this.f361b == p5Var.f361b && t.e.a(this.f362c, p5Var.f362c) && this.f363d == p5Var.f363d;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f360a) * 31;
        o5 o5Var = this.f361b;
        int iHashCode2 = (iHashCode + (o5Var == null ? 0 : o5Var.hashCode())) * 31;
        Long l = this.f362c;
        return Integer.hashCode(this.f363d) + ((iHashCode2 + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Recall(knowsPreviousSignIn=" + this.f360a + ", lastOutcome=" + this.f361b + ", lastEventAtEpochMs=" + this.f362c + ", applyCount=" + this.f363d + ")";
    }
}
