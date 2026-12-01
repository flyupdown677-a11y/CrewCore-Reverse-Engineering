package a;

/* JADX INFO: loaded from: classes.dex */
public final class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f24f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f25g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f26h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f27i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f28j;

    public a3(String str, String str2, String str3, String str4, int i2, int i3, long j2, long j3, String str5, boolean z) {
        t.e.e(str, "packageName");
        t.e.e(str2, "path");
        this.f19a = str;
        this.f20b = str2;
        this.f21c = str3;
        this.f22d = str4;
        this.f23e = i2;
        this.f24f = i3;
        this.f25g = j2;
        this.f26h = j3;
        this.f27i = str5;
        this.f28j = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a3)) {
            return false;
        }
        a3 a3Var = (a3) obj;
        return t.e.a(this.f19a, a3Var.f19a) && t.e.a(this.f20b, a3Var.f20b) && t.e.a(this.f21c, a3Var.f21c) && t.e.a(this.f22d, a3Var.f22d) && this.f23e == a3Var.f23e && this.f24f == a3Var.f24f && this.f25g == a3Var.f25g && this.f26h == a3Var.f26h && t.e.a(this.f27i, a3Var.f27i) && this.f28j == a3Var.f28j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f28j) + k.a((Long.hashCode(this.f26h) + ((Long.hashCode(this.f25g) + ((Integer.hashCode(this.f24f) + ((Integer.hashCode(this.f23e) + k.a(k.a(k.a(this.f19a.hashCode() * 31, 31, this.f20b), 31, this.f21c), 31, this.f22d)) * 31)) * 31)) * 31)) * 31, 31, this.f27i);
    }

    public final String toString() {
        StringBuilder sbD = k.d("Snapshot(packageName=", this.f19a, ", path=", this.f20b, ", apkSha256=");
        sbD.append(this.f21c);
        sbD.append(", certificateSha256=");
        sbD.append(this.f22d);
        sbD.append(", hashedFiles=");
        sbD.append(this.f23e);
        sbD.append(", skippedFiles=");
        sbD.append(this.f24f);
        sbD.append(", skippedBytes=");
        sbD.append(this.f25g);
        sbD.append(", totalBytes=");
        sbD.append(this.f26h);
        sbD.append(", installer=");
        sbD.append(this.f27i);
        sbD.append(", genuine=");
        sbD.append(this.f28j);
        sbD.append(")");
        return sbD.toString();
    }
}
