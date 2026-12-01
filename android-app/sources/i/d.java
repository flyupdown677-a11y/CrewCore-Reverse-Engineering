package i;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f1456a;

    public d(Throwable th) {
        this.f1456a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return t.e.a(this.f1456a, ((d) obj).f1456a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1456a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f1456a + ')';
    }
}
