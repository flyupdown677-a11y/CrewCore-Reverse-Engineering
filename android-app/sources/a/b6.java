package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b6 f55a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b6 f56b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b6 f57c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b6[] f58d;

    static {
        b6 b6Var = new b6("GAME", 0);
        f55a = b6Var;
        b6 b6Var2 = new b6("BALANCED", 1);
        f56b = b6Var2;
        b6 b6Var3 = new b6("NATIVE", 2);
        f57c = b6Var3;
        f58d = new b6[]{b6Var, b6Var2, b6Var3};
    }

    public static b6 valueOf(String str) {
        return (b6) Enum.valueOf(b6.class, str);
    }

    public static b6[] values() {
        return (b6[]) f58d.clone();
    }
}
