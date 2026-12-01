package a;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f188h;

    public h0(String str, String str2, String str3, String str4, int i2, ArrayList arrayList, List list, int i3) {
        t.e.e(str, "stamp");
        t.e.e(str2, "pid");
        t.e.e(str4, "thread");
        t.e.e(list, "frames");
        this.f181a = str;
        this.f182b = str2;
        this.f183c = str3;
        this.f184d = str4;
        this.f185e = i2;
        this.f186f = arrayList;
        this.f187g = list;
        this.f188h = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return t.e.a(this.f181a, h0Var.f181a) && t.e.a(this.f182b, h0Var.f182b) && t.e.a(this.f183c, h0Var.f183c) && t.e.a(this.f184d, h0Var.f184d) && this.f185e == h0Var.f185e && this.f186f.equals(h0Var.f186f) && t.e.a(this.f187g, h0Var.f187g) && this.f188h == h0Var.f188h;
    }

    public final int hashCode() {
        int iA = k.a(this.f181a.hashCode() * 31, 31, this.f182b);
        String str = this.f183c;
        return Integer.hashCode(this.f188h) + ((this.f187g.hashCode() + ((this.f186f.hashCode() + ((Integer.hashCode(this.f185e) + k.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.f184d)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbD = k.d("FatalBlock(stamp=", this.f181a, ", pid=", this.f182b, ", process=");
        sbD.append(this.f183c);
        sbD.append(", thread=");
        sbD.append(this.f184d);
        sbD.append(", lineIndex=");
        sbD.append(this.f185e);
        sbD.append(", exception=");
        sbD.append(this.f186f);
        sbD.append(", frames=");
        sbD.append(this.f187g);
        sbD.append(", framesOf=");
        sbD.append(this.f188h);
        sbD.append(")");
        return sbD.toString();
    }
}
