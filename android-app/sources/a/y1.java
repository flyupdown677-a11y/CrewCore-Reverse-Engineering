package a;

/* JADX INFO: loaded from: classes.dex */
public final class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d1 f596d;

    public y1(int i2, String str, String str2, d1 d1Var) {
        this.f593a = i2;
        this.f594b = str;
        this.f595c = str2;
        this.f596d = d1Var;
    }

    public final String a() {
        return "https://android.crewcore.online/api/auth/handoff?port=" + this.f593a + "&state=" + this.f594b + "&client_nonce=" + this.f595c + "&hwid=" + this.f596d.f82a;
    }

    public final String toString() {
        return "DiscordLinkRequest(port=" + this.f593a + ")";
    }
}
