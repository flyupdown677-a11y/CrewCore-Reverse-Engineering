package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f37a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f38b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f39c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b[] f40d;

    static {
        b bVar = new b("Linked", 0);
        f37a = bVar;
        b bVar2 = new b("Guest", 1);
        f38b = bVar2;
        b bVar3 = new b("Unknown", 2);
        f39c = bVar3;
        f40d = new b[]{bVar, bVar2, bVar3};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f40d.clone();
    }
}
