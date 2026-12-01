package h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f1036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f0 f1037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f0 f1038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f0[] f1039d;

    static {
        f0 f0Var = new f0("NONE", 0);
        f1036a = f0Var;
        f0 f0Var2 = new f0("ESSENTIAL", 1);
        f1037b = f0Var2;
        f0 f0Var3 = new f0("FULL", 2);
        f1038c = f0Var3;
        f1039d = new f0[]{f0Var, f0Var2, f0Var3};
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) f1039d.clone();
    }
}
