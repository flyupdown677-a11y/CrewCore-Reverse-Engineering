package dev.crewcore.v3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f817d;

    static {
        a aVar = new a("NotOffered", 0);
        f814a = aVar;
        a aVar2 = new a("NoneHeld", 1);
        f815b = aVar2;
        a aVar3 = new a("Held", 2);
        f816c = aVar3;
        f817d = new a[]{aVar, aVar2, aVar3};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f817d.clone();
    }
}
