package h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z2 f1448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z2 f1449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z2 f1450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z2 f1451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z2 f1452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ z2[] f1453f;

    static {
        z2 z2Var = new z2("TOP", 0);
        f1448a = z2Var;
        z2 z2Var2 = new z2("BOTTOM", 1);
        f1449b = z2Var2;
        z2 z2Var3 = new z2("LEFT", 2);
        f1450c = z2Var3;
        z2 z2Var4 = new z2("RIGHT", 3);
        f1451d = z2Var4;
        z2 z2Var5 = new z2("NONE", 4);
        f1452e = z2Var5;
        f1453f = new z2[]{z2Var, z2Var2, z2Var3, z2Var4, z2Var5};
    }

    public static z2 valueOf(String str) {
        return (z2) Enum.valueOf(z2.class, str);
    }

    public static z2[] values() {
        return (z2[]) f1453f.clone();
    }
}
