package a;

/* JADX INFO: loaded from: classes.dex */
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f484e;

    public u3(String str, String str2, String str3, String str4, String str5) {
        this.f480a = str;
        this.f481b = str2;
        this.f482c = str3;
        this.f483d = str4;
        this.f484e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u3)) {
            return false;
        }
        u3 u3Var = (u3) obj;
        return t.e.a(this.f480a, u3Var.f480a) && t.e.a(this.f481b, u3Var.f481b) && t.e.a(this.f482c, u3Var.f482c) && t.e.a(this.f483d, u3Var.f483d) && t.e.a(this.f484e, u3Var.f484e);
    }

    public final int hashCode() {
        return this.f484e.hashCode() + k.a(k.a(k.a(this.f480a.hashCode() * 31, 31, this.f481b), 31, this.f482c), 31, this.f483d);
    }

    public final String toString() {
        StringBuilder sbD = k.d("ShippedInputs(versionName=", this.f480a, ", versionCode=", this.f481b, ", unityVersion=");
        sbD.append(this.f482c);
        sbD.append(", libil2cpp=");
        sbD.append(this.f483d);
        sbD.append(", globalMetadata=");
        sbD.append(this.f484e);
        sbD.append(")");
        return sbD.toString();
    }
}
