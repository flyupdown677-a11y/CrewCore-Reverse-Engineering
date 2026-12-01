package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z2 f627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z2 f628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z2 f629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z2 f630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ z2[] f631e;

    static {
        z2 z2Var = new z2("NONE", 0);
        f627a = z2Var;
        z2 z2Var2 = new z2("CREATED", 1);
        f628b = z2Var2;
        z2 z2Var3 = new z2("STARTED", 2);
        f629c = z2Var3;
        z2 z2Var4 = new z2("RESUMED", 3);
        f630d = z2Var4;
        f631e = new z2[]{z2Var, z2Var2, z2Var3, z2Var4};
    }

    public static z2 valueOf(String str) {
        return (z2) Enum.valueOf(z2.class, str);
    }

    public static z2[] values() {
        return (z2[]) f631e.clone();
    }
}
