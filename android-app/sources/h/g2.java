package h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g2 f1059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g2 f1060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g2 f1061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g2 f1062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ g2[] f1063e;

    static {
        g2 g2Var = new g2("NUMBER", 0);
        f1059a = g2Var;
        g2 g2Var2 = new g2("DONE", 1);
        f1060b = g2Var2;
        g2 g2Var3 = new g2("WARN", 2);
        f1061c = g2Var3;
        g2 g2Var4 = new g2("SPIN", 3);
        f1062d = g2Var4;
        f1063e = new g2[]{g2Var, g2Var2, g2Var3, g2Var4};
    }

    public static g2 valueOf(String str) {
        return (g2) Enum.valueOf(g2.class, str);
    }

    public static g2[] values() {
        return (g2[]) f1063e.clone();
    }
}
