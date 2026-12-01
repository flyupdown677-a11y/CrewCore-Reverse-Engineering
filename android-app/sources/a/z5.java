package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class z5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z5 f634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z5 f635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ z5[] f636c;

    static {
        z5 z5Var = new z5("GAME", 0);
        f634a = z5Var;
        z5 z5Var2 = new z5("SCREEN", 1);
        f635b = z5Var2;
        f636c = new z5[]{z5Var, z5Var2};
    }

    public static z5 valueOf(String str) {
        return (z5) Enum.valueOf(z5.class, str);
    }

    public static z5[] values() {
        return (z5[]) f636c.clone();
    }
}
