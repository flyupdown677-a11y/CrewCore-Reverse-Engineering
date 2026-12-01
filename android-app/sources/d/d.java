package d;

import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f692a;

    public d(byte[] bArr) {
        this.f692a = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return MessageDigest.isEqual(this.f692a, ((d) obj).f692a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f692a);
    }

    public final String toString() {
        return "Fingerprint(<ephemeral-redacted>)";
    }
}
