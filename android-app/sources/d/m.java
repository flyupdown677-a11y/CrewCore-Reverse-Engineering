package d;

/* JADX INFO: loaded from: classes.dex */
public final class m implements o, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f727a;

    @Override // java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            byte[] bArr = this.f727a;
            if (bArr != null) {
                j.i.F(bArr);
            }
            this.f727a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String toString() {
        return "GoogleMergeParsing.Parsed(<redacted>)";
    }
}
