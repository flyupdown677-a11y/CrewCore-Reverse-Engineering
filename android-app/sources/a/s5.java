package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class s5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s5 f439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s5 f440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s5 f441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ s5[] f442d;

    static {
        s5 s5Var = new s5("Full", 0);
        f439a = s5Var;
        s5 s5Var2 = new s5("Narrowed", 1);
        f440b = s5Var2;
        s5 s5Var3 = new s5("Refused", 2);
        f441c = s5Var3;
        f442d = new s5[]{s5Var, s5Var2, s5Var3};
    }

    public static s5 valueOf(String str) {
        return (s5) Enum.valueOf(s5.class, str);
    }

    public static s5[] values() {
        return (s5[]) f442d.clone();
    }
}
