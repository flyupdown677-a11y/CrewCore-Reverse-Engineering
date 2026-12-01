package h;

/* JADX INFO: loaded from: classes.dex */
public final class o1 extends b.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f1227d;

    public o1(String str, String str2, String str3) {
        t.e.e(str, "detected");
        t.e.e(str2, "measured");
        t.e.e(str3, "reason");
        this.f1225b = str;
        this.f1226c = str2;
        this.f1227d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        return t.e.a(this.f1225b, o1Var.f1225b) && t.e.a(this.f1226c, o1Var.f1226c) && t.e.a(this.f1227d, o1Var.f1227d);
    }

    public final int hashCode() {
        return this.f1227d.hashCode() + a.k.a(this.f1225b.hashCode() * 31, 31, this.f1226c);
    }

    public final String toString() {
        StringBuilder sbD = a.k.d("CannotAdapt(detected=", this.f1225b, ", measured=", this.f1226c, ", reason=");
        sbD.append(this.f1227d);
        sbD.append(")");
        return sbD.toString();
    }
}
