package a;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f117i;

    public f0(String str, long j2, String str2, String str3, boolean z, ArrayList arrayList, List list, int i2, ArrayList arrayList2) {
        t.e.e(str3, "thread");
        t.e.e(list, "frames");
        this.f109a = str;
        this.f110b = j2;
        this.f111c = str2;
        this.f112d = str3;
        this.f113e = z;
        this.f114f = arrayList;
        this.f115g = list;
        this.f116h = i2;
        this.f117i = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f109a.equals(f0Var.f109a) && this.f110b == f0Var.f110b && t.e.a(this.f111c, f0Var.f111c) && t.e.a(this.f112d, f0Var.f112d) && this.f113e == f0Var.f113e && this.f114f.equals(f0Var.f114f) && t.e.a(this.f115g, f0Var.f115g) && this.f116h == f0Var.f116h && this.f117i.equals(f0Var.f117i);
    }

    public final int hashCode() {
        int iHashCode = (Long.hashCode(this.f110b) + (this.f109a.hashCode() * 31)) * 31;
        String str = this.f111c;
        return this.f117i.hashCode() + ((Integer.hashCode(this.f116h) + ((this.f115g.hashCode() + ((this.f114f.hashCode() + ((Boolean.hashCode(this.f113e) + k.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f112d)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CrashRecord(header=" + this.f109a + ", time=" + this.f110b + ", process=" + this.f111c + ", thread=" + this.f112d + ", wrapped=" + this.f113e + ", exception=" + this.f114f + ", frames=" + this.f115g + ", framesOf=" + this.f116h + ", events=" + this.f117i + ")";
    }
}
