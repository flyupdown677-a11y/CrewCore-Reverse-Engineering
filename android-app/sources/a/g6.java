package a;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f.d f167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f177k;
    public final String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f178m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f179n;

    public /* synthetic */ g6(f.d dVar, String str, long j2, String str2, long j3, long j4, int i2, String str3, String str4, String str5, int i3) {
        this(dVar, "com.innersloth.spacemafia", (i3 & 4) == 0, (i3 & 8) != 0 ? null : str, (i3 & 16) != 0 ? 0L : j2, (i3 & 32) != 0 ? null : str2, (i3 & 64) != 0 ? 0L : j3, (i3 & 128) != 0 ? 0L : j4, (i3 & 256) != 0 ? 0 : i2, (i3 & 512) != 0 ? null : str3, j.t.f1483a, (i3 & 2048) != 0 ? null : str4, null, (i3 & 8192) != 0 ? null : str5);
    }

    public static g6 a(g6 g6Var, f.d dVar, List list, String str, String str2, int i2) {
        f.d dVar2 = (i2 & 1) != 0 ? g6Var.f167a : dVar;
        String str3 = g6Var.f168b;
        boolean z = g6Var.f169c;
        String str4 = g6Var.f170d;
        long j2 = g6Var.f171e;
        String str5 = g6Var.f172f;
        long j3 = g6Var.f173g;
        long j4 = g6Var.f174h;
        int i3 = g6Var.f175i;
        String str6 = g6Var.f176j;
        List list2 = (i2 & 1024) != 0 ? g6Var.f177k : list;
        String str7 = g6Var.l;
        String str8 = (i2 & 4096) != 0 ? g6Var.f178m : str;
        String str9 = (i2 & 8192) != 0 ? g6Var.f179n : str2;
        t.e.e(dVar2, "code");
        t.e.e(str3, "packageName");
        t.e.e(list2, "supportedAbis");
        return new g6(dVar2, str3, z, str4, j2, str5, j3, j4, i3, str6, list2, str7, str8, str9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g6)) {
            return false;
        }
        g6 g6Var = (g6) obj;
        return this.f167a == g6Var.f167a && t.e.a(this.f168b, g6Var.f168b) && this.f169c == g6Var.f169c && t.e.a(this.f170d, g6Var.f170d) && this.f171e == g6Var.f171e && t.e.a(this.f172f, g6Var.f172f) && this.f173g == g6Var.f173g && this.f174h == g6Var.f174h && this.f175i == g6Var.f175i && t.e.a(this.f176j, g6Var.f176j) && t.e.a(this.f177k, g6Var.f177k) && t.e.a(this.l, g6Var.l) && t.e.a(this.f178m, g6Var.f178m) && t.e.a(this.f179n, g6Var.f179n);
    }

    public final int hashCode() {
        int iHashCode = (Boolean.hashCode(this.f169c) + k.a(this.f167a.hashCode() * 31, 31, this.f168b)) * 31;
        String str = this.f170d;
        int iHashCode2 = (Long.hashCode(this.f171e) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.f172f;
        int iHashCode3 = (Integer.hashCode(this.f175i) + ((Long.hashCode(this.f174h) + ((Long.hashCode(this.f173g) + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31)) * 31)) * 31;
        String str3 = this.f176j;
        int iHashCode4 = (this.f177k.hashCode() + ((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.l;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f178m;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f179n;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return "Report(code=" + this.f167a + ", packageName=" + this.f168b + ", installed=" + this.f169c + ", versionName=" + this.f170d + ", versionCode=" + this.f171e + ", apkPath=" + this.f172f + ", apkSizeBytes=" + this.f173g + ", baseApkSizeBytes=" + this.f174h + ", splitApkCount=" + this.f175i + ", nativeLibraryDir=" + this.f176j + ", supportedAbis=" + this.f177k + ", signingCertSha256=" + this.l + ", unityVersion=" + this.f178m + ", detail=" + this.f179n + ")";
    }

    public g6(f.d dVar, String str, boolean z, String str2, long j2, String str3, long j3, long j4, int i2, String str4, List list, String str5, String str6, String str7) {
        this.f167a = dVar;
        this.f168b = str;
        this.f169c = z;
        this.f170d = str2;
        this.f171e = j2;
        this.f172f = str3;
        this.f173g = j3;
        this.f174h = j4;
        this.f175i = i2;
        this.f176j = str4;
        this.f177k = list;
        this.l = str5;
        this.f178m = str6;
        this.f179n = str7;
    }
}
