package a;

/* JADX INFO: loaded from: classes.dex */
public final class a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f35c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f36d;

    public a6(int i2, int i3, float f2, float f3) {
        this.f33a = i2;
        this.f34b = i3;
        this.f35c = f2;
        this.f36d = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a6)) {
            return false;
        }
        a6 a6Var = (a6) obj;
        return this.f33a == a6Var.f33a && this.f34b == a6Var.f34b && Float.compare(this.f35c, a6Var.f35c) == 0 && Float.compare(this.f36d, a6Var.f36d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f36d) + ((Float.hashCode(this.f35c) + ((Integer.hashCode(this.f34b) + (Integer.hashCode(this.f33a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Panel(width=" + this.f33a + ", height=" + this.f34b + ", refreshHz=" + this.f35c + ", maxRefreshHz=" + this.f36d + ")";
    }
}
