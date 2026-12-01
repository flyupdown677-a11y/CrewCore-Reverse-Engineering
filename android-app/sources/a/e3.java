package a;

/* JADX INFO: loaded from: classes.dex */
public final class e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f104e;

    public e3(String str, String str2, String str3, String str4, String str5) {
        this.f100a = str;
        this.f101b = str2;
        this.f102c = str3;
        this.f103d = str4;
        this.f104e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e3)) {
            return false;
        }
        e3 e3Var = (e3) obj;
        return t.e.a(this.f100a, e3Var.f100a) && t.e.a(this.f101b, e3Var.f101b) && t.e.a(this.f102c, e3Var.f102c) && t.e.a(this.f103d, e3Var.f103d) && t.e.a(this.f104e, e3Var.f104e);
    }

    public final int hashCode() {
        String str = this.f100a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f101b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f102c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f103d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f104e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbD = k.d("Inputs(launcherLog=", this.f100a, ", accountBridgeLog=", this.f101b, ", gameAccountLog=");
        sbD.append(this.f102c);
        sbD.append(", exitHistory=");
        sbD.append(this.f103d);
        sbD.append(", modLog=");
        sbD.append(this.f104e);
        sbD.append(")");
        return sbD.toString();
    }
}
