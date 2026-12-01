package a;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final char f274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f276e;

    public l(String str, String str2, char c2, String str3, String str4) {
        t.e.e(str, "time");
        t.e.e(str2, "tid");
        t.e.e(str3, "tag");
        t.e.e(str4, "message");
        this.f272a = str;
        this.f273b = str2;
        this.f274c = c2;
        this.f275d = str3;
        this.f276e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return t.e.a(this.f272a, lVar.f272a) && t.e.a(this.f273b, lVar.f273b) && this.f274c == lVar.f274c && t.e.a(this.f275d, lVar.f275d) && t.e.a(this.f276e, lVar.f276e);
    }

    public final int hashCode() {
        return this.f276e.hashCode() + k.a((Character.hashCode(this.f274c) + k.a(this.f272a.hashCode() * 31, 31, this.f273b)) * 31, 31, this.f275d);
    }

    public final String toString() {
        StringBuilder sbD = k.d("LogcatLine(time=", this.f272a, ", tid=", this.f273b, ", level=");
        sbD.append(this.f274c);
        sbD.append(", tag=");
        sbD.append(this.f275d);
        sbD.append(", message=");
        sbD.append(this.f276e);
        sbD.append(")");
        return sbD.toString();
    }
}
