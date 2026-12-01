package a;

/* JADX INFO: loaded from: classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y.g f81b = new y.g("[0-9A-F]{32}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82a;

    public d1(String str) {
        this.f82a = str;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d1) && t.e.a(((d1) obj).f82a, this.f82a);
    }

    public final int hashCode() {
        return this.f82a.hashCode();
    }

    public final String toString() {
        return k.c("DiscordDeviceId(", y.i.K(8, this.f82a), "...)");
    }
}
