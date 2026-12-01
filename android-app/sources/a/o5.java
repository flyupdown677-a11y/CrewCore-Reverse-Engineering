package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o5 f343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o5 f344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o5 f345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o5 f346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ o5[] f347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ m.a f348f;

    static {
        o5 o5Var = new o5("Applied", 0);
        f343a = o5Var;
        o5 o5Var2 = new o5("AcceptedByGame", 1);
        f344b = o5Var2;
        o5 o5Var3 = new o5("RejectedByGame", 2);
        f345c = o5Var3;
        o5 o5Var4 = new o5("Expired", 3);
        f346d = o5Var4;
        o5[] o5VarArr = {o5Var, o5Var2, o5Var3, o5Var4};
        f347e = o5VarArr;
        f348f = new m.a(o5VarArr);
    }

    public static o5 valueOf(String str) {
        return (o5) Enum.valueOf(o5.class, str);
    }

    public static o5[] values() {
        return (o5[]) f347e.clone();
    }
}
