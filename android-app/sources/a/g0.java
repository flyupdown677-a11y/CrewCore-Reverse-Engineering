package a;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f140g;

    public g0(String str, long j2, int i2, String str2, String str3, String str4, ArrayList arrayList) {
        t.e.e(str, "stamp");
        t.e.e(str2, "reason");
        t.e.e(str3, "importance");
        t.e.e(str4, "process");
        this.f134a = str;
        this.f135b = j2;
        this.f136c = i2;
        this.f137d = str2;
        this.f138e = str3;
        this.f139f = str4;
        this.f140g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return t.e.a(this.f134a, g0Var.f134a) && this.f135b == g0Var.f135b && this.f136c == g0Var.f136c && t.e.a(this.f137d, g0Var.f137d) && t.e.a(this.f138e, g0Var.f138e) && t.e.a(this.f139f, g0Var.f139f) && this.f140g.equals(g0Var.f140g);
    }

    public final int hashCode() {
        return this.f140g.hashCode() + k.a(k.a(k.a((Integer.hashCode(this.f136c) + ((Long.hashCode(this.f135b) + (this.f134a.hashCode() * 31)) * 31)) * 31, 31, this.f137d), 31, this.f138e), 31, this.f139f);
    }

    public final String toString() {
        return "Exit(stamp=" + this.f134a + ", time=" + this.f135b + ", year=" + this.f136c + ", reason=" + this.f137d + ", importance=" + this.f138e + ", process=" + this.f139f + ", body=" + this.f140g + ")";
    }
}
