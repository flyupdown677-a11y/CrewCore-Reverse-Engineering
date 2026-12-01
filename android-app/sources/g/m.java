package g;

/* JADX INFO: loaded from: classes.dex */
public final class m implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d.p f904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.g f905b;

    public m(d.p pVar, d.g gVar) {
        this.f904a = pVar;
        this.f905b = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f904a == mVar.f904a && t.e.a(this.f905b, mVar.f905b);
    }

    public final int hashCode() {
        int iHashCode = this.f904a.hashCode() * 31;
        d.g gVar = this.f905b;
        return iHashCode + (gVar == null ? 0 : gVar.hashCode());
    }

    public final String toString() {
        return "Rejected(reason=" + this.f904a + ", operation=" + this.f905b + ")";
    }
}
