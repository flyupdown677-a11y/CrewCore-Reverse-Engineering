package t;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient d f1535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f1537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f1538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1542h;

    public d(int i2, Class cls, String str, String str2) {
        this(i2, a.f1531a, cls, str, str2);
    }

    public final b b() {
        boolean z = this.f1540f;
        Class cls = this.f1537c;
        if (z) {
            k.f1548a.getClass();
            return new g(cls);
        }
        k.f1548a.getClass();
        return new c(cls);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return this.f1538d.equals(dVar.f1538d) && this.f1539e.equals(dVar.f1539e) && this.f1542h == dVar.f1542h && this.f1541g == dVar.f1541g && this.f1536b.equals(dVar.f1536b) && b().equals(dVar.b());
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar2 = this.f1535a;
        if (dVar2 == null) {
            k.f1548a.getClass();
            this.f1535a = this;
            dVar2 = this;
        }
        return obj.equals(dVar2);
    }

    public final int hashCode() {
        b();
        return this.f1539e.hashCode() + a.k.a(b().hashCode() * 31, 31, this.f1538d);
    }

    public final String toString() {
        d dVar = this.f1535a;
        if (dVar == null) {
            k.f1548a.getClass();
            this.f1535a = this;
            dVar = this;
        }
        if (dVar != this) {
            return dVar.toString();
        }
        String str = this.f1538d;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : a.k.c("function ", str, " (Kotlin reflection is not available)");
    }

    public d(int i2, Object obj, Class cls, String str, String str2) {
        this.f1536b = obj;
        this.f1537c = cls;
        this.f1538d = str;
        this.f1539e = str2;
        this.f1540f = false;
        this.f1541g = i2;
        this.f1542h = 0;
    }
}
