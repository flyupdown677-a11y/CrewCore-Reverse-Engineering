package b;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.a f641b;

    public c(c.a aVar, c.a aVar2) {
        t.e.e(aVar, "from");
        this.f640a = aVar;
        this.f641b = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f640a == cVar.f640a && this.f641b == cVar.f641b;
    }

    public final int hashCode() {
        return this.f641b.hashCode() + (this.f640a.hashCode() * 31);
    }

    public final String toString() {
        return "Moved(from=" + this.f640a + ", to=" + this.f641b + ")";
    }
}
