package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f94a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e0 f95b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ e0[] f96c;

    static {
        e0 e0Var = new e0("ScreenShown", 0);
        f94a = e0Var;
        e0 e0Var2 = new e0("PasteAction", 1);
        f95b = e0Var2;
        f96c = new e0[]{e0Var, e0Var2};
    }

    public static e0 valueOf(String str) {
        return (e0) Enum.valueOf(e0.class, str);
    }

    public static e0[] values() {
        return (e0[]) f96c.clone();
    }
}
