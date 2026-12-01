package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f0a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f1b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f2c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f3d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a[] f4e;

    static {
        a aVar = new a("Applied", 0);
        f0a = aVar;
        a aVar2 = new a("Declined", 1);
        f1b = aVar2;
        a aVar3 = new a("Failed", 2);
        f2c = aVar3;
        a aVar4 = new a("None", 3);
        f3d = aVar4;
        f4e = new a[]{aVar, aVar2, aVar3, aVar4};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f4e.clone();
    }
}
