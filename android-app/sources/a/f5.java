package a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f5 implements s.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f128b;

    public /* synthetic */ f5(Object obj, Object obj2) {
        this.f127a = obj;
        this.f128b = obj2;
    }

    @Override // s.p
    public Object b(Object obj, Object obj2) {
        j4 j4Var = (j4) this.f127a;
        String str = (String) obj;
        t.e.e(str, "name");
        j4Var.f242b.post(new o1((p1) this.f128b, str, (Integer) obj2, 2));
        return i.h.f1461a;
    }
}
