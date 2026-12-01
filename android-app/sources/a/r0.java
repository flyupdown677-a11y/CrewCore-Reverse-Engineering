package a;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Long f397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f401k;
    public final Float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Float f402m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Integer f403n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Integer f404o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f405p;
    public final Boolean q;
    public final String r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Integer f406s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f407t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f408u;

    public r0(String str, int i2, String str2, Long l, Long l2, Boolean bool, Long l3, Long l4, Boolean bool2, Integer num, Boolean bool3, Float f2, Float f3, Integer num2, Integer num3, String str3, Boolean bool4, String str4, Integer num4, String str5, String str6) {
        String str7 = Build.MANUFACTURER;
        String str8 = Build.MODEL;
        String str9 = Build.VERSION.SECURITY_PATCH;
        t.e.e(str7, "manufacturer");
        t.e.e(str8, "model");
        t.e.e(str4, "userLine");
        this.f391a = str;
        this.f392b = i2;
        this.f393c = str2;
        this.f394d = l;
        this.f395e = l2;
        this.f396f = bool;
        this.f397g = l3;
        this.f398h = l4;
        this.f399i = bool2;
        this.f400j = num;
        this.f401k = bool3;
        this.l = f2;
        this.f402m = f3;
        this.f403n = num2;
        this.f404o = num3;
        this.f405p = str3;
        this.q = bool4;
        this.r = str4;
        this.f406s = num4;
        this.f407t = str5;
        this.f408u = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        String str = Build.MANUFACTURER;
        if (!t.e.a(str, str)) {
            return false;
        }
        String str2 = Build.MODEL;
        if (!t.e.a(str2, str2) || !this.f391a.equals(r0Var.f391a) || this.f392b != r0Var.f392b) {
            return false;
        }
        String str3 = Build.VERSION.SECURITY_PATCH;
        return t.e.a(str3, str3) && t.e.a(this.f393c, r0Var.f393c) && t.e.a(this.f394d, r0Var.f394d) && t.e.a(this.f395e, r0Var.f395e) && t.e.a(this.f396f, r0Var.f396f) && t.e.a(this.f397g, r0Var.f397g) && t.e.a(this.f398h, r0Var.f398h) && t.e.a(this.f399i, r0Var.f399i) && t.e.a(this.f400j, r0Var.f400j) && t.e.a(this.f401k, r0Var.f401k) && t.e.a(this.l, r0Var.l) && t.e.a(this.f402m, r0Var.f402m) && t.e.a(this.f403n, r0Var.f403n) && t.e.a(this.f404o, r0Var.f404o) && t.e.a(this.f405p, r0Var.f405p) && t.e.a(this.q, r0Var.q) && t.e.a(this.r, r0Var.r) && t.e.a(this.f406s, r0Var.f406s) && t.e.a(this.f407t, r0Var.f407t) && t.e.a(this.f408u, r0Var.f408u);
    }

    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.f392b) + k.a(k.a(Build.MANUFACTURER.hashCode() * 31, 31, Build.MODEL), 31, this.f391a)) * 31;
        String str = Build.VERSION.SECURITY_PATCH;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f393c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.f394d;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f395e;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool = this.f396f;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l3 = this.f397g;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.f398h;
        int iHashCode8 = (iHashCode7 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Boolean bool2 = this.f399i;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.f400j;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool3 = this.f401k;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Float f2 = this.l;
        int iHashCode12 = (iHashCode11 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.f402m;
        int iHashCode13 = (iHashCode12 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Integer num2 = this.f403n;
        int iHashCode14 = (iHashCode13 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f404o;
        int iHashCode15 = (iHashCode14 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.f405p;
        int iHashCode16 = (iHashCode15 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool4 = this.q;
        int iA = k.a((iHashCode16 + (bool4 == null ? 0 : bool4.hashCode())) * 31, 31, this.r);
        Integer num4 = this.f406s;
        int iHashCode17 = (iA + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str4 = this.f407t;
        int iHashCode18 = (iHashCode17 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f408u;
        return iHashCode18 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.SECURITY_PATCH;
        StringBuilder sbD = k.d("Facts(manufacturer=", str, ", model=", str2, ", androidRelease=");
        sbD.append(this.f391a);
        sbD.append(", sdk=");
        sbD.append(this.f392b);
        sbD.append(", securityPatch=");
        sbD.append(str3);
        sbD.append(", socModel=");
        sbD.append(this.f393c);
        sbD.append(", ramTotalMb=");
        sbD.append(this.f394d);
        sbD.append(", ramAvailMb=");
        sbD.append(this.f395e);
        sbD.append(", lowRamDevice=");
        sbD.append(this.f396f);
        sbD.append(", storageFreeMb=");
        sbD.append(this.f397g);
        sbD.append(", pageSizeKb=");
        sbD.append(this.f398h);
        sbD.append(", powerSave=");
        sbD.append(this.f399i);
        sbD.append(", thermalStatus=");
        sbD.append(this.f400j);
        sbD.append(", dontKeepActivities=");
        sbD.append(this.f401k);
        sbD.append(", animatorScale=");
        sbD.append(this.l);
        sbD.append(", fontScale=");
        sbD.append(this.f402m);
        sbD.append(", fontWeightAdjustment=");
        sbD.append(this.f403n);
        sbD.append(", densityDpi=");
        sbD.append(this.f404o);
        sbD.append(", screenDp=");
        sbD.append(this.f405p);
        sbD.append(", nightMode=");
        sbD.append(this.q);
        sbD.append(", userLine=");
        sbD.append(this.r);
        sbD.append(", accessibilityServices=");
        sbD.append(this.f406s);
        sbD.append(", locale=");
        sbD.append(this.f407t);
        sbD.append(", timeZone=");
        sbD.append(this.f408u);
        sbD.append(")");
        return sbD.toString();
    }
}
