package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s4 f434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s4 f435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s4 f436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s4 f437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ s4[] f438e;

    static {
        s4 s4Var = new s4("FULL", 0);
        f434a = s4Var;
        s4 s4Var2 = new s4("STRIP", 1);
        f435b = s4Var2;
        s4 s4Var3 = new s4("FAILED", 2);
        f436c = s4Var3;
        s4 s4Var4 = new s4("GONE", 3);
        f437d = s4Var4;
        f438e = new s4[]{s4Var, s4Var2, s4Var3, s4Var4};
    }

    public static s4 valueOf(String str) {
        return (s4) Enum.valueOf(s4.class, str);
    }

    public static s4[] values() {
        return (s4[]) f438e.clone();
    }
}
