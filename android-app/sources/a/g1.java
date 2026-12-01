package a;

/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f146f;

    public g1(String str, String str2, String str3, long j2, String str4, String str5) {
        t.e.e(str2, "username");
        t.e.e(str3, "avatar");
        this.f141a = str;
        this.f142b = str2;
        this.f143c = str3;
        this.f144d = j2;
        this.f145e = str4;
        this.f146f = str5;
    }

    public final String a() {
        String str = this.f142b;
        return str.length() == 0 ? "Discord user" : y.r.g(y.r.g(str, '<', (char) 8249), '>', (char) 8250);
    }

    public final String toString() {
        return "DiscordIdentityClaims(<redacted>)";
    }
}
