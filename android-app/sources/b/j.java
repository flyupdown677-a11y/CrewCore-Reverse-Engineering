package b;

/* JADX INFO: loaded from: classes.dex */
public final class j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f658a;

    public j(String str) {
        this.f658a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && t.e.a(this.f658a, ((j) obj).f658a);
    }

    public final int hashCode() {
        return this.f658a.hashCode();
    }

    public final String toString() {
        return a.k.c("Ok(plaintext=", this.f658a, ")");
    }
}
