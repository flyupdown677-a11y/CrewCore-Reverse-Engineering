package h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t2 f1324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t2 f1325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t2 f1326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t2 f1327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ t2[] f1328e;

    static {
        t2 t2Var = new t2("CHECKING", 0);
        f1324a = t2Var;
        t2 t2Var2 = new t2("READY", 1);
        f1325b = t2Var2;
        t2 t2Var3 = new t2("MISSING", 2);
        f1326c = t2Var3;
        t2 t2Var4 = new t2("PROBLEM", 3);
        f1327d = t2Var4;
        f1328e = new t2[]{t2Var, t2Var2, t2Var3, t2Var4};
    }

    public static t2 valueOf(String str) {
        return (t2) Enum.valueOf(t2.class, str);
    }

    public static t2[] values() {
        return (t2[]) f1328e.clone();
    }
}
