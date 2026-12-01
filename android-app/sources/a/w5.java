package a;

/* JADX INFO: loaded from: classes.dex */
public final class w5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f524d;

    public w5(int i2, String str, String str2, String str3) {
        t.e.e(str, "text");
        t.e.e(str3, "note");
        this.f521a = str;
        this.f522b = i2;
        this.f523c = str2;
        this.f524d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w5)) {
            return false;
        }
        w5 w5Var = (w5) obj;
        return t.e.a(this.f521a, w5Var.f521a) && this.f522b == w5Var.f522b && t.e.a(this.f523c, w5Var.f523c) && t.e.a(this.f524d, w5Var.f524d);
    }

    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.f522b) + (this.f521a.hashCode() * 31)) * 31;
        String str = this.f523c;
        return this.f524d.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "Snapshot(text=" + this.f521a + ", lines=" + this.f522b + ", reason=" + this.f523c + ", note=" + this.f524d + ")";
    }
}
