package c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f673i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f674j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f675k;
    public static final a l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f676m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f677n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f678o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f679p;
    public static final /* synthetic */ a[] q;

    static {
        a aVar = new a("Unavailable", 0);
        f665a = aVar;
        a aVar2 = new a("Idle", 1);
        f666b = aVar2;
        a aVar3 = new a("AwaitingUser", 2);
        f667c = aVar3;
        a aVar4 = new a("ReceivingCallback", 3);
        f668d = aVar4;
        a aVar5 = new a("Validating", 4);
        f669e = aVar5;
        a aVar6 = new a("AwaitingConfirmation", 5);
        f670f = aVar6;
        a aVar7 = new a("Ready", 6);
        f671g = aVar7;
        a aVar8 = new a("Armed", 7);
        f672h = aVar8;
        a aVar9 = new a("WaitingForBoundary", 8);
        f673i = aVar9;
        a aVar10 = new a("Applying", 9);
        f674j = aVar10;
        a aVar11 = new a("Active", 10);
        f675k = aVar11;
        a aVar12 = new a("Rejected", 11);
        l = aVar12;
        a aVar13 = new a("Expired", 12);
        f676m = aVar13;
        a aVar14 = new a("Revoked", 13);
        f677n = aVar14;
        a aVar15 = new a("Cancelled", 14);
        f678o = aVar15;
        a aVar16 = new a("Error", 15);
        f679p = aVar16;
        q = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) q.clone();
    }
}
