package a;

/* JADX INFO: loaded from: classes.dex */
public final class o3 extends s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f340a;

    public o3(String str) {
        t.e.e(str, "key");
        this.f340a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o3) && t.e.a(this.f340a, ((o3) obj).f340a);
    }

    public final int hashCode() {
        return this.f340a.hashCode();
    }

    public final String toString() {
        return k.c("Generate(key=", this.f340a, ")");
    }
}
