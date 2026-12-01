package d;

import java.security.SecureRandom;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class e implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f703b;

    public e() {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        this.f702a = bArr;
        this.f703b = new HashSet();
    }

    @Override // java.lang.AutoCloseable
    public final synchronized void close() {
        this.f703b.clear();
        j.i.F(this.f702a);
    }
}
