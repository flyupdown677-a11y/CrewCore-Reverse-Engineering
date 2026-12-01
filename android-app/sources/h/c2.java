package h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c2 f1000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c2 f1001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c2 f1002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c2 f1003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ c2[] f1004e;

    static {
        c2 c2Var = new c2("NONE", 0);
        f1000a = c2Var;
        c2 c2Var2 = new c2("HALLOWEEN", 1);
        f1001b = c2Var2;
        c2 c2Var3 = new c2("CHRISTMAS", 2);
        f1002c = c2Var3;
        c2 c2Var4 = new c2("NEW_YEAR", 3);
        f1003d = c2Var4;
        f1004e = new c2[]{c2Var, c2Var2, c2Var3, c2Var4};
    }

    public static c2 valueOf(String str) {
        return (c2) Enum.valueOf(c2.class, str);
    }

    public static c2[] values() {
        return (c2[]) f1004e.clone();
    }
}
