package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t3 f452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t3 f453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t3 f454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t3 f455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ t3[] f456e;

    static {
        t3 t3Var = new t3("UNITY_VERSION", 0);
        f452a = t3Var;
        t3 t3Var2 = new t3("MEMORY", 1);
        f453b = t3Var2;
        t3 t3Var3 = new t3("STORAGE", 2);
        f454c = t3Var3;
        t3 t3Var4 = new t3("FAILED", 3);
        f455d = t3Var4;
        f456e = new t3[]{t3Var, t3Var2, t3Var3, t3Var4};
    }

    public static t3 valueOf(String str) {
        return (t3) Enum.valueOf(t3.class, str);
    }

    public static t3[] values() {
        return (t3[]) f456e.clone();
    }
}
