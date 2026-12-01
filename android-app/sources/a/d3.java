package a;

/* JADX INFO: loaded from: classes.dex */
public final class d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f86c;

    public d3(String str, String str2, String str3) {
        t.e.e(str, "stamp");
        t.e.e(str2, "reason");
        t.e.e(str3, "importance");
        this.f84a = str;
        this.f85b = str2;
        this.f86c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d3)) {
            return false;
        }
        d3 d3Var = (d3) obj;
        return t.e.a(this.f84a, d3Var.f84a) && t.e.a(this.f85b, d3Var.f85b) && t.e.a(this.f86c, d3Var.f86c);
    }

    public final int hashCode() {
        return this.f86c.hashCode() + k.a(this.f84a.hashCode() * 31, 31, this.f85b);
    }

    public final String toString() {
        StringBuilder sbD = k.d("Exit(stamp=", this.f84a, ", reason=", this.f85b, ", importance=");
        sbD.append(this.f86c);
        sbD.append(")");
        return sbD.toString();
    }
}
