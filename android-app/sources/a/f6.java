package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class f6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f6 f129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f6 f130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f6 f131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f6[] f132d;

    static {
        f6 f6Var = new f6("WAIT", 0);
        f129a = f6Var;
        f6 f6Var2 = new f6("STAY", 1);
        f130b = f6Var2;
        f6 f6Var3 = new f6("PLAY", 2);
        f131c = f6Var3;
        f132d = new f6[]{f6Var, f6Var2, f6Var3};
    }

    public static f6 valueOf(String str) {
        return (f6) Enum.valueOf(f6.class, str);
    }

    public static f6[] values() {
        return (f6[]) f132d.clone();
    }
}
