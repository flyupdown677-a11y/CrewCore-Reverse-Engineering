package e;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 e.e[], still in use, count: 1, list:
  (r0v1 e.e[]) from 0x0055: CONSTRUCTOR (r0v1 e.e[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m.a.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("Disabled"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Armed"),
    f835c("WaitingEligibleCall"),
    /* JADX INFO: Fake field, exist only in values array */
    EF3("Applying"),
    /* JADX INFO: Fake field, exist only in values array */
    EF4("Succeeded"),
    /* JADX INFO: Fake field, exist only in values array */
    EF5("Rejected"),
    /* JADX INFO: Fake field, exist only in values array */
    EF6("Expired"),
    /* JADX INFO: Fake field, exist only in values array */
    EF7("Cancelled"),
    f836d("Incompatible");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f834b = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ m.a f838f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f839a;

    static {
        f838f = new m.a(new e[]{r0, r1, r2, r3, r4, r5, r6, r7, r8});
    }

    public e(String str) {
        super(str, i);
        this.f839a = i;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f837e.clone();
    }
}
