package a;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f427d;

    public s0(boolean z, File file, int i2, String str, int i3) {
        file = (i3 & 2) != 0 ? null : file;
        i2 = (i3 & 4) != 0 ? 0 : i2;
        str = (i3 & 8) != 0 ? null : str;
        this.f424a = z;
        this.f425b = file;
        this.f426c = i2;
        this.f427d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f424a == s0Var.f424a && t.e.a(this.f425b, s0Var.f425b) && this.f426c == s0Var.f426c && t.e.a(this.f427d, s0Var.f427d);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f424a) * 31;
        File file = this.f425b;
        int iHashCode2 = (Integer.hashCode(this.f426c) + ((iHashCode + (file == null ? 0 : file.hashCode())) * 31)) * 31;
        String str = this.f427d;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "Result(ok=" + this.f424a + ", file=" + this.f425b + ", includedFiles=" + this.f426c + ", reason=" + this.f427d + ")";
    }
}
