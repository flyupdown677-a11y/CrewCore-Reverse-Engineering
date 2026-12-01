package a;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f289b;

    public m(int i2, String str) {
        this.f288a = str;
        this.f289b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return t.e.a(this.f288a, mVar.f288a) && this.f289b == mVar.f289b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f289b) + (this.f288a.hashCode() * 31);
    }

    public final String toString() {
        return "Result(text=" + this.f288a + ", collapsed=" + this.f289b + ")";
    }
}
