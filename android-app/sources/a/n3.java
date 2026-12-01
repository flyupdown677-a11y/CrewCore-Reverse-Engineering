package a;

/* JADX INFO: loaded from: classes.dex */
public final class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f315d;

    public n3(String str, String str2, String str3, String str4) {
        t.e.e(str, "libil2cpp");
        t.e.e(str2, "globalMetadata");
        t.e.e(str3, "libApk");
        t.e.e(str4, "metadataApk");
        this.f312a = str;
        this.f313b = str2;
        this.f314c = str3;
        this.f315d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n3)) {
            return false;
        }
        n3 n3Var = (n3) obj;
        return t.e.a(this.f312a, n3Var.f312a) && t.e.a(this.f313b, n3Var.f313b) && t.e.a(this.f314c, n3Var.f314c) && t.e.a(this.f315d, n3Var.f315d);
    }

    public final int hashCode() {
        return this.f315d.hashCode() + k.a(k.a(this.f312a.hashCode() * 31, 31, this.f313b), 31, this.f314c);
    }

    public final String toString() {
        StringBuilder sbD = k.d("GameInputs(libil2cpp=", this.f312a, ", globalMetadata=", this.f313b, ", libApk=");
        sbD.append(this.f314c);
        sbD.append(", metadataApk=");
        sbD.append(this.f315d);
        sbD.append(")");
        return sbD.toString();
    }
}
