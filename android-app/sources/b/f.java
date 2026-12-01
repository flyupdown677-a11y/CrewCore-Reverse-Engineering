package b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f[] f649f;

    /* JADX INFO: Fake field, exist only in values array */
    f EF0;

    static {
        f fVar = new f("ProviderUnavailable", 0);
        f fVar2 = new f("AlreadyInFlight", 1);
        f644a = fVar2;
        f fVar3 = new f("NoAttemptPending", 2);
        f645b = fVar3;
        f fVar4 = new f("AttemptMismatch", 3);
        f646c = fVar4;
        f fVar5 = new f("NonceMismatch", 4);
        f fVar6 = new f("Expired", 5);
        f647d = fVar6;
        f fVar7 = new f("IllegalTransition", 6);
        f648e = fVar7;
        f649f = new f[]{fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f649f.clone();
    }
}
