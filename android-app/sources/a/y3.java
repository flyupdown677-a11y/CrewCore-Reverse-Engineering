package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y3 f604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y3 f605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y3 f606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y3 f607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y3[] f608e;

    static {
        y3 y3Var = new y3("EXTRACT", 0);
        f604a = y3Var;
        y3 y3Var2 = new y3("PHASE1", 1);
        f605b = y3Var2;
        y3 y3Var3 = new y3("PHASE2", 2);
        f606c = y3Var3;
        y3 y3Var4 = new y3("FINISH", 3);
        f607d = y3Var4;
        f608e = new y3[]{y3Var, y3Var2, y3Var3, y3Var4};
    }

    public static y3 valueOf(String str) {
        return (y3) Enum.valueOf(y3.class, str);
    }

    public static y3[] values() {
        return (y3[]) f608e.clone();
    }
}
