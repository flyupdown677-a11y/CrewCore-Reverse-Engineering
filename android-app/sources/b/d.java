package b;

/* JADX INFO: loaded from: classes.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.a f643b;

    public d(f fVar, c.a aVar) {
        t.e.e(aVar, "at");
        this.f642a = fVar;
        this.f643b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f642a == dVar.f642a && this.f643b == dVar.f643b;
    }

    public final int hashCode() {
        return this.f643b.hashCode() + (this.f642a.hashCode() * 31);
    }

    public final String toString() {
        return "Refused(reason=" + this.f642a + ", at=" + this.f643b + ")";
    }
}
