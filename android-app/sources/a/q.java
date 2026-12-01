package a;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f371f;

    public q(boolean z, String str, String str2, String str3, String str4, String str5) {
        this.f366a = z;
        this.f367b = str;
        this.f368c = str2;
        this.f369d = str3;
        this.f370e = str4;
        this.f371f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f366a == qVar.f366a && t.e.a(this.f367b, qVar.f367b) && t.e.a(this.f368c, qVar.f368c) && t.e.a(this.f369d, qVar.f369d) && t.e.a(this.f370e, qVar.f370e) && t.e.a(this.f371f, qVar.f371f);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f366a) * 31;
        String str = this.f367b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f368c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f369d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f370e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f371f;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        return "Inputs(workspacePresent=" + this.f366a + ", launcherLog=" + this.f367b + ", nativeLog=" + this.f368c + ", hostLog=" + this.f369d + ", frameworkLog=" + this.f370e + ", exitHistory=" + this.f371f + ")";
    }
}
