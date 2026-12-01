package f;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ e[] f869c;

    static {
        e eVar = new e("Safe", 0);
        f867a = eVar;
        e eVar2 = new e("Identifier", 1);
        f868b = eVar2;
        f869c = new e[]{eVar, eVar2, new e("Personal", 2), new e("Secret", 3)};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f869c.clone();
    }
}
