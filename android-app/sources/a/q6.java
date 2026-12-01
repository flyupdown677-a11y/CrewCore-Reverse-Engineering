package a;

/* JADX INFO: loaded from: classes.dex */
public final class q6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f389g;

    public q6(String str, String str2, boolean z, long j2, boolean z2, boolean z3, boolean z4) {
        this.f383a = str;
        this.f384b = str2;
        this.f385c = z;
        this.f386d = j2;
        this.f387e = z2;
        this.f388f = z3;
        this.f389g = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q6)) {
            return false;
        }
        q6 q6Var = (q6) obj;
        return t.e.a(this.f383a, q6Var.f383a) && t.e.a(this.f384b, q6Var.f384b) && this.f385c == q6Var.f385c && this.f386d == q6Var.f386d && this.f387e == q6Var.f387e && this.f388f == q6Var.f388f && this.f389g == q6Var.f389g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f389g) + ((Boolean.hashCode(this.f388f) + ((Boolean.hashCode(this.f387e) + ((Long.hashCode(this.f386d) + ((Boolean.hashCode(this.f385c) + k.a(this.f383a.hashCode() * 31, 31, this.f384b)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Key(<redacted>)";
    }
}
