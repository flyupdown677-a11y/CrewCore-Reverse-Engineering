package a;

/* JADX INFO: loaded from: classes.dex */
public final class w6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f.d f525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f528d;

    public w6(f.d dVar, int i2, String str, String str2, int i3) {
        i2 = (i3 & 2) != 0 ? 0 : i2;
        str = (i3 & 4) != 0 ? null : str;
        str2 = (i3 & 8) != 0 ? null : str2;
        this.f525a = dVar;
        this.f526b = i2;
        this.f527c = str;
        this.f528d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w6)) {
            return false;
        }
        w6 w6Var = (w6) obj;
        return this.f525a == w6Var.f525a && this.f526b == w6Var.f526b && t.e.a(this.f527c, w6Var.f527c) && t.e.a(this.f528d, w6Var.f528d);
    }

    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.f526b) + (this.f525a.hashCode() * 31)) * 31;
        String str = this.f527c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f528d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "Result(code=" + this.f525a + ", installedFiles=" + this.f526b + ", workspaceDir=" + this.f527c + ", detail=" + this.f528d + ")";
    }
}
