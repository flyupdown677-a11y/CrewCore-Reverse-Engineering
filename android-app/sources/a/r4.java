package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r4 f415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r4 f416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r4 f417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r4 f418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r4 f419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r4 f420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ r4[] f421g;

    static {
        r4 r4Var = new r4("NONE", 0);
        f415a = r4Var;
        r4 r4Var2 = new r4("WAITING", 1);
        f416b = r4Var2;
        r4 r4Var3 = new r4("SIGNING_IN", 2);
        f417c = r4Var3;
        r4 r4Var4 = new r4("SIGNED_IN", 3);
        f418d = r4Var4;
        r4 r4Var5 = new r4("GUEST", 4);
        f419e = r4Var5;
        r4 r4Var6 = new r4("ABSENT", 5);
        f420f = r4Var6;
        f421g = new r4[]{r4Var, r4Var2, r4Var3, r4Var4, r4Var5, r4Var6};
    }

    public static r4 valueOf(String str) {
        return (r4) Enum.valueOf(r4.class, str);
    }

    public static r4[] values() {
        return (r4[]) f421g.clone();
    }
}
