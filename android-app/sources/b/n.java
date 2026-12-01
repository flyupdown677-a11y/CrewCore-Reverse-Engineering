package b;

import j.t;
import y.r;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f661c;

    public n(String str, Long l, String str2) {
        this.f659a = str;
        this.f660b = l;
        this.f661c = str2;
        if (str2 != null && !r.i(str2, "https://", false)) {
            throw new IllegalArgumentException("avatarUrl must be https, so a downgraded address cannot be built here and trusted later");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (!this.f659a.equals(nVar.f659a)) {
            return false;
        }
        t tVar = t.f1483a;
        return tVar.equals(tVar) && this.f660b.equals(nVar.f660b) && t.e.a(this.f661c, nVar.f661c);
    }

    public final int hashCode() {
        int iHashCode = (this.f660b.hashCode() + (((this.f659a.hashCode() * 961) + 1) * 31)) * 31;
        String str = this.f661c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "PublicIdentity(displayName=" + this.f659a + ", truncatedId=, scopes=" + t.f1483a + ", expiresAtEpochSeconds=" + this.f660b + ", avatarUrl=" + this.f661c + ")";
    }
}
