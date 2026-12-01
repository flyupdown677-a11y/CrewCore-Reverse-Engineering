package h;

/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1082c;

    public h1(int i2, int i3, int i4) {
        this.f1080a = i2;
        this.f1081b = i3;
        this.f1082c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return this.f1080a == h1Var.f1080a && this.f1081b == h1Var.f1081b && this.f1082c == h1Var.f1082c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1082c) + ((Integer.hashCode(this.f1081b) + (Integer.hashCode(this.f1080a) * 31)) * 31);
    }

    public final String toString() {
        return "Progress(done=" + this.f1080a + ", total=" + this.f1081b + ", percent=" + this.f1082c + ")";
    }
}
