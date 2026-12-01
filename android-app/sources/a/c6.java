package a;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f78b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f79c;

    public c6(String str, List list, Map map) {
        t.e.e(map, "counts");
        this.f77a = str;
        this.f78b = list;
        this.f79c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c6)) {
            return false;
        }
        c6 c6Var = (c6) obj;
        return this.f77a.equals(c6Var.f77a) && this.f78b.equals(c6Var.f78b) && t.e.a(this.f79c, c6Var.f79c);
    }

    public final int hashCode() {
        return this.f79c.hashCode() + ((this.f78b.hashCode() + (this.f77a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SweepResult(text=" + this.f77a + ", hits=" + this.f78b + ", counts=" + this.f79c + ")";
    }
}
