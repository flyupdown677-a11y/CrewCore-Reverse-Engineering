package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f41a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b0 f42b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b0 f43c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b0 f44d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ b0[] f45e;

    static {
        b0 b0Var = new b0("NoClip", 0);
        f41a = b0Var;
        b0 b0Var2 = new b0("NotPlainText", 1);
        f42b = b0Var2;
        b0 b0Var3 = new b0("MarkedSensitive", 2);
        f43c = b0Var3;
        b0 b0Var4 = new b0("AlreadyDecided", 3);
        f44d = b0Var4;
        f45e = new b0[]{b0Var, b0Var2, b0Var3, b0Var4};
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) f45e.clone();
    }
}
