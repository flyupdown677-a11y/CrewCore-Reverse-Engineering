package a;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f352c;

    public p(String str, String str2, String str3) {
        t.e.e(str, "modsLoaded");
        t.e.e(str2, "stage");
        t.e.e(str3, "next");
        this.f350a = str;
        this.f351b = str2;
        this.f352c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return t.e.a(this.f350a, pVar.f350a) && t.e.a(this.f351b, pVar.f351b) && t.e.a(this.f352c, pVar.f352c);
    }

    public final int hashCode() {
        return this.f352c.hashCode() + k.a(this.f350a.hashCode() * 31, 31, this.f351b);
    }

    public final String toString() {
        StringBuilder sbD = k.d("Finding(modsLoaded=", this.f350a, ", stage=", this.f351b, ", next=");
        sbD.append(this.f352c);
        sbD.append(")");
        return sbD.toString();
    }
}
