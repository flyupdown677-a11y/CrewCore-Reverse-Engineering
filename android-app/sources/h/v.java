package h;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1347c;

    public v(String str, String str2, String str3) {
        this.f1345a = str;
        this.f1346b = str2;
        this.f1347c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return t.e.a(this.f1345a, vVar.f1345a) && t.e.a(this.f1346b, vVar.f1346b) && t.e.a(this.f1347c, vVar.f1347c);
    }

    public final int hashCode() {
        int iA = a.k.a(this.f1345a.hashCode() * 31, 31, this.f1346b);
        String str = this.f1347c;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbD = a.k.d("Component(name=", this.f1345a, ", licence=", this.f1346b, ", asset=");
        sbD.append(this.f1347c);
        sbD.append(")");
        return sbD.toString();
    }
}
