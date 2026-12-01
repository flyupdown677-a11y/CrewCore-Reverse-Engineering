package f;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 f.a[], still in use, count: 1, list:
  (r0v1 f.a[]) from 0x006e: CONSTRUCTOR (r0v1 f.a[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m.a.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class a {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("None"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("ConfigSchemaMismatch"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("ConfigPathNotAbsolute"),
    /* JADX INFO: Fake field, exist only in values array */
    EF3("ConfigPathMissing"),
    /* JADX INFO: Fake field, exist only in values array */
    EF4("RuntimeLibraryNotFound"),
    /* JADX INFO: Fake field, exist only in values array */
    EF5("RuntimeSymbolNotFound"),
    /* JADX INFO: Fake field, exist only in values array */
    EF6("RuntimeInitFailed"),
    /* JADX INFO: Fake field, exist only in values array */
    EF7("ManagedEntryPointNotFound"),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("ManagedEntryPointFailed"),
    /* JADX INFO: Fake field, exist only in values array */
    EF9("EngineBoundaryNotObserved"),
    /* JADX INFO: Fake field, exist only in values array */
    EF10("HookRefused"),
    f841c("AlreadyBooted");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e.d f840b = new e.d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ m.a f843e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f844a;

    static {
        f843e = new m.a(new a[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11});
    }

    public a(String str) {
        super(str, i);
        this.f844a = i;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f842d.clone();
    }
}
