package h;

import a.g6;
import a.n5;
import a.w6;

/* JADX INFO: loaded from: classes.dex */
public final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g6 f1310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w6 f1311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f.d f1312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1317i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1318j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b.b f1319k;
    public final a.v l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f1320m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final n5 f1321n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h1 f1322o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f1323p;
    public final b.b q;

    public t1(boolean z, g6 g6Var, w6 w6Var, f.d dVar, boolean z2, String str, boolean z3, boolean z4, boolean z5, boolean z6, b.b bVar, a.v vVar, boolean z7, n5 n5Var, h1 h1Var, String str2, b.b bVar2) {
        t.e.e(bVar, "runtimeOutcome");
        t.e.e(bVar2, "interop");
        this.f1309a = z;
        this.f1310b = g6Var;
        this.f1311c = w6Var;
        this.f1312d = dVar;
        this.f1313e = z2;
        this.f1314f = str;
        this.f1315g = z3;
        this.f1316h = z4;
        this.f1317i = z5;
        this.f1318j = z6;
        this.f1319k = bVar;
        this.l = vVar;
        this.f1320m = z7;
        this.f1321n = n5Var;
        this.f1322o = h1Var;
        this.f1323p = str2;
        this.q = bVar2;
    }

    public static t1 a(t1 t1Var, boolean z, g6 g6Var, w6 w6Var, f.d dVar, boolean z2, String str, boolean z3, boolean z4, boolean z5, b.b bVar, a.v vVar, boolean z6, n5 n5Var, h1 h1Var, String str2, b.b bVar2, int i2) {
        boolean z7 = (i2 & 1) != 0 ? t1Var.f1309a : z;
        g6 g6Var2 = (i2 & 2) != 0 ? t1Var.f1310b : g6Var;
        w6 w6Var2 = (i2 & 4) != 0 ? t1Var.f1311c : w6Var;
        f.d dVar2 = (i2 & 8) != 0 ? t1Var.f1312d : dVar;
        boolean z8 = (i2 & 16) != 0 ? t1Var.f1313e : z2;
        String str3 = (i2 & 32) != 0 ? t1Var.f1314f : str;
        boolean z9 = (i2 & 64) != 0 ? t1Var.f1315g : z3;
        boolean z10 = (i2 & 128) != 0 ? t1Var.f1316h : z4;
        boolean z11 = (i2 & 256) != 0 ? t1Var.f1317i : z5;
        boolean z12 = (i2 & 512) != 0 ? t1Var.f1318j : true;
        b.b bVar3 = (i2 & 1024) != 0 ? t1Var.f1319k : bVar;
        a.v vVar2 = (i2 & 2048) != 0 ? t1Var.l : vVar;
        boolean z13 = (i2 & 4096) != 0 ? t1Var.f1320m : z6;
        n5 n5Var2 = (i2 & 8192) != 0 ? t1Var.f1321n : n5Var;
        boolean z14 = z7;
        h1 h1Var2 = (i2 & 16384) != 0 ? t1Var.f1322o : h1Var;
        String str4 = (i2 & 32768) != 0 ? t1Var.f1323p : str2;
        b.b bVar4 = (i2 & 65536) != 0 ? t1Var.q : bVar2;
        t1Var.getClass();
        t.e.e(bVar3, "runtimeOutcome");
        t.e.e(bVar4, "interop");
        return new t1(z14, g6Var2, w6Var2, dVar2, z8, str3, z9, z10, z11, z12, bVar3, vVar2, z13, n5Var2, h1Var2, str4, bVar4);
    }

    public final b.b b() {
        g6 g6Var;
        if (!this.f1309a && (g6Var = this.f1310b) != null) {
            String str = g6Var.f170d;
            long j2 = g6Var.f171e;
            if (this.f1311c != null) {
                f.d dVar = this.f1312d;
                if (dVar != null) {
                    return dVar == f.d.f854c ? q1.f1262b : new l1(dVar);
                }
                String str2 = (str == null ? "?" : str) + " (" + j2 + ")";
                b.b bVar = this.q;
                if (!(bVar instanceof f1)) {
                    if (bVar instanceof c1) {
                        return new m1(str2);
                    }
                    if (bVar instanceof d1) {
                        d1 d1Var = (d1) bVar;
                        return new n1(str2, d1Var.f1014b, d1Var.f1015c);
                    }
                    if (bVar instanceof e1) {
                        return new o1(str2, "2026.11.3 (7616)", ((e1) bVar).f1024b);
                    }
                    if (!t.e.a(bVar, g1.f1058b)) {
                        throw new i.b();
                    }
                    if (!t.e.a(str, "2026.11.3") || j2 != 7616) {
                        if (str == null) {
                            str = "?";
                        }
                        return new s1(str + " (" + j2 + ")", "2026.11.3 (7616)", j2 < 7616);
                    }
                }
                return r1.f1274b;
            }
        }
        return p1.f1254b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return this.f1309a == t1Var.f1309a && t.e.a(this.f1310b, t1Var.f1310b) && t.e.a(this.f1311c, t1Var.f1311c) && this.f1312d == t1Var.f1312d && this.f1313e == t1Var.f1313e && t.e.a(this.f1314f, t1Var.f1314f) && this.f1315g == t1Var.f1315g && this.f1316h == t1Var.f1316h && this.f1317i == t1Var.f1317i && this.f1318j == t1Var.f1318j && t.e.a(this.f1319k, t1Var.f1319k) && t.e.a(this.l, t1Var.l) && this.f1320m == t1Var.f1320m && this.f1321n == t1Var.f1321n && t.e.a(this.f1322o, t1Var.f1322o) && t.e.a(this.f1323p, t1Var.f1323p) && t.e.a(this.q, t1Var.q);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f1309a) * 31;
        g6 g6Var = this.f1310b;
        int iHashCode2 = (iHashCode + (g6Var == null ? 0 : g6Var.hashCode())) * 31;
        w6 w6Var = this.f1311c;
        int iHashCode3 = (iHashCode2 + (w6Var == null ? 0 : w6Var.hashCode())) * 31;
        f.d dVar = this.f1312d;
        int iHashCode4 = (Boolean.hashCode(this.f1313e) + ((iHashCode3 + (dVar == null ? 0 : dVar.hashCode())) * 31)) * 31;
        String str = this.f1314f;
        int iHashCode5 = (this.f1319k.hashCode() + ((Boolean.hashCode(this.f1318j) + ((Boolean.hashCode(this.f1317i) + ((Boolean.hashCode(this.f1316h) + ((Boolean.hashCode(this.f1315g) + ((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        a.v vVar = this.l;
        int iHashCode6 = (Boolean.hashCode(this.f1320m) + ((iHashCode5 + (vVar == null ? 0 : vVar.hashCode())) * 31)) * 31;
        n5 n5Var = this.f1321n;
        int iHashCode7 = (iHashCode6 + (n5Var == null ? 0 : n5Var.hashCode())) * 31;
        h1 h1Var = this.f1322o;
        int iHashCode8 = (iHashCode7 + (h1Var == null ? 0 : h1Var.hashCode())) * 31;
        String str2 = this.f1323p;
        return this.q.hashCode() + ((iHashCode8 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "LoaderUiState(checking=" + this.f1309a + ", target=" + this.f1310b + ", payload=" + this.f1311c + ", blocking=" + this.f1312d + ", engineAvailable=" + this.f1313e + ", engineFailure=" + this.f1314f + ", engineBooted=" + this.f1315g + ", launching=" + this.f1316h + ", discordAvailable=" + this.f1317i + ", runtimeSpent=" + this.f1318j + ", runtimeOutcome=" + this.f1319k + ", lastSession=" + this.l + ", hasEverSignedIn=" + this.f1320m + ", account=" + this.f1321n + ", checkingProgress=" + this.f1322o + ", providerShortName=" + this.f1323p + ", interop=" + this.q + ")";
    }
}
