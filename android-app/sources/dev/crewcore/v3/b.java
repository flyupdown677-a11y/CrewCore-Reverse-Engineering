package dev.crewcore.v3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ b[] f822e;

    static {
        b bVar = new b("None", 0);
        f818a = bVar;
        b bVar2 = new b("Running", 1);
        f819b = bVar2;
        b bVar3 = new b("Armed", 2);
        f820c = bVar3;
        b bVar4 = new b("Lapsed", 3);
        f821d = bVar4;
        f822e = new b[]{bVar, bVar2, bVar3, bVar4};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f822e.clone();
    }
}
