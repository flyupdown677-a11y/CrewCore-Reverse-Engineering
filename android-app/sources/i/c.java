package i;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1455b;

    public c(Object obj, Object obj2) {
        this.f1454a = obj;
        this.f1455b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return t.e.a(this.f1454a, cVar.f1454a) && t.e.a(this.f1455b, cVar.f1455b);
    }

    public final int hashCode() {
        Object obj = this.f1454a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f1455b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f1454a + ", " + this.f1455b + ')';
    }
}
