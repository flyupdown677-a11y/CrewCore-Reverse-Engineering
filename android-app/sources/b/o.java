package b;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f664c;

    public o(String str, String str2, boolean z) {
        t.e.e(str2, "detail");
        this.f662a = str;
        this.f663b = z;
        this.f664c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return t.e.a(this.f662a, oVar.f662a) && this.f663b == oVar.f663b && t.e.a(this.f664c, oVar.f664c);
    }

    public final int hashCode() {
        return this.f664c.hashCode() + ((Boolean.hashCode(this.f663b) + (this.f662a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Check(name=" + this.f662a + ", passed=" + this.f663b + ", detail=" + this.f664c + ")";
    }
}
