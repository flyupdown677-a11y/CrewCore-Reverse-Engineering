package a;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class a4 extends e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f30b;

    public a4(File file, String str) {
        t.e.e(str, "key");
        this.f29a = str;
        this.f30b = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a4)) {
            return false;
        }
        a4 a4Var = (a4) obj;
        return t.e.a(this.f29a, a4Var.f29a) && t.e.a(this.f30b, a4Var.f30b);
    }

    public final int hashCode() {
        return this.f30b.hashCode() + (this.f29a.hashCode() * 31);
    }

    public final String toString() {
        return "Done(key=" + this.f29a + ", dir=" + this.f30b + ")";
    }
}
