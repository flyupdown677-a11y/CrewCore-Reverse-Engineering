package a;

/* JADX INFO: loaded from: classes.dex */
public final class u5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f491f;

    public u5(int i2, int i3, int i4, String str, String str2, boolean z) {
        this.f486a = str;
        this.f487b = str2;
        this.f488c = i2;
        this.f489d = i3;
        this.f490e = z;
        this.f491f = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u5)) {
            return false;
        }
        u5 u5Var = (u5) obj;
        return this.f486a.equals(u5Var.f486a) && this.f487b.equals(u5Var.f487b) && this.f488c == u5Var.f488c && this.f489d == u5Var.f489d && this.f490e == u5Var.f490e && this.f491f == u5Var.f491f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f491f) + ((Boolean.hashCode(this.f490e) + ((Integer.hashCode(this.f489d) + ((Integer.hashCode(this.f488c) + k.a(this.f486a.hashCode() * 31, 31, this.f487b)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbD = k.d("Mod(guid=", this.f486a, ", dll=", this.f487b, ", nameRes=");
        sbD.append(this.f488c);
        sbD.append(", bodyRes=");
        sbD.append(this.f489d);
        sbD.append(", defaultOn=");
        sbD.append(this.f490e);
        sbD.append(", artRes=");
        sbD.append(this.f491f);
        sbD.append(")");
        return sbD.toString();
    }
}
