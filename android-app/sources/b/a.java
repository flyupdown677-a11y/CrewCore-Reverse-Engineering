package b;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f638b;

    public a(String str, long j2) {
        this.f637a = str;
        this.f638b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f637a.equals(aVar.f637a) && this.f638b == aVar.f638b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f638b) + (this.f637a.hashCode() * 961);
    }

    public final String toString() {
        StringBuilder sbD = a.k.d("Attempt(id=", this.f637a, ", nonce=", "null", ", startedAtMs=");
        sbD.append(this.f638b);
        sbD.append(")");
        return sbD.toString();
    }
}
