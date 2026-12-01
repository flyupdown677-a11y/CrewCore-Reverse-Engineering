package d;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class c implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f691f;

    public c(byte[] bArr, String str, String str2, int i2, e0 e0Var, e eVar) {
        d dVar;
        t.e.e(e0Var, "expiry");
        t.e.e(eVar, "replayGuard");
        this.f686a = str;
        this.f687b = str2;
        this.f688c = i2;
        this.f689d = e0Var;
        this.f690e = bArr;
        synchronized (eVar) {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(eVar.f702a);
            byte[] bArrDigest = messageDigest.digest(bArr);
            t.e.d(bArrDigest, "digest(...)");
            dVar = new d(bArrDigest);
        }
        this.f691f = dVar;
    }

    @Override // java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            byte[] bArr = this.f690e;
            if (bArr != null) {
                j.i.F(bArr);
            }
            this.f690e = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String toString() {
        return "EphemeralGoogleMergeCredential(<redacted>)";
    }
}
