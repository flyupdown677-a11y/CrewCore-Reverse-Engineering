package e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f827e;

    public a(long j2, long j3, long j4, int i2, String str) {
        this.f823a = j2;
        this.f824b = j3;
        this.f825c = j4;
        this.f826d = i2;
        this.f827e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f823a == aVar.f823a && this.f824b == aVar.f824b && this.f825c == aVar.f825c && this.f826d == aVar.f826d && this.f827e.equals(aVar.f827e);
    }

    public final int hashCode() {
        return this.f827e.hashCode() + ((Integer.hashCode(this.f826d) + ((Long.hashCode(this.f825c) + ((b.f828a.hashCode() + ((Long.hashCode(this.f824b) + (Long.hashCode(this.f823a) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AuthArmMetadata(operationIdMostSignificantBits=" + this.f823a + ", operationIdLeastSignificantBits=" + this.f824b + ", provider=" + b.f828a + ", expiresAtEpochSeconds=" + this.f825c + ", audienceAllowlistId=" + this.f826d + ", sanitizedDisplayName=" + this.f827e + ")";
    }
}
