package f;

import a.k;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f852d;

    public c(String str, String str2, long j2, boolean z) {
        this.f849a = str;
        this.f850b = str2;
        this.f851c = j2;
        this.f852d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return t.e.a(this.f849a, cVar.f849a) && t.e.a(this.f850b, cVar.f850b) && this.f851c == cVar.f851c && this.f852d == cVar.f852d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f852d) + ((Long.hashCode(this.f851c) + k.a(this.f849a.hashCode() * 31, 31, this.f850b)) * 31);
    }

    public final String toString() {
        StringBuilder sbD = k.d("PayloadEntry(relativePath=", this.f849a, ", sha256=", this.f850b, ", sizeBytes=");
        sbD.append(this.f851c);
        sbD.append(", executable=");
        sbD.append(this.f852d);
        sbD.append(")");
        return sbD.toString();
    }
}
