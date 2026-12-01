package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class n5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n5 f328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n5 f329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ n5[] f330c;

    static {
        n5 n5Var = new n5("NeverSignedIn", 0);
        f328a = n5Var;
        n5 n5Var2 = new n5("StateUnknown", 1);
        f329b = n5Var2;
        f330c = new n5[]{n5Var, n5Var2};
    }

    public static n5 valueOf(String str) {
        return (n5) Enum.valueOf(n5.class, str);
    }

    public static n5[] values() {
        return (n5[]) f330c.clone();
    }
}
