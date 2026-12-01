package f;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 f.b[], still in use, count: 1, list:
  (r0v1 f.b[]) from 0x0063: CONSTRUCTOR (r0v1 f.b[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m.a.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class b {
    /* JADX INFO: Fake field, exist only in values array */
    EF5("Idle"),
    /* JADX INFO: Fake field, exist only in values array */
    EF13("ConfigValidated"),
    /* JADX INFO: Fake field, exist only in values array */
    EF21("RuntimeLibrariesResolved"),
    /* JADX INFO: Fake field, exist only in values array */
    EF29("RuntimeInitialised"),
    /* JADX INFO: Fake field, exist only in values array */
    EF37("ManagedHostEntered"),
    /* JADX INFO: Fake field, exist only in values array */
    EF45("FrameworkPrepared"),
    /* JADX INFO: Fake field, exist only in values array */
    EF53("WaitingForEngineBoundary"),
    /* JADX INFO: Fake field, exist only in values array */
    EF61("PluginsLoaded"),
    /* JADX INFO: Fake field, exist only in values array */
    EF70("Running"),
    /* JADX INFO: Fake field, exist only in values array */
    EF79("Failed"),
    /* JADX INFO: Fake field, exist only in values array */
    EF88("ShutDown");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e.d f845b = new e.d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ m.a f847d = new m.a(new b[]{new b("Idle"), new b("ConfigValidated"), new b("RuntimeLibrariesResolved"), new b("RuntimeInitialised"), new b("ManagedHostEntered"), new b("FrameworkPrepared"), new b("WaitingForEngineBoundary"), new b("PluginsLoaded"), new b("Running"), new b("Failed"), new b("ShutDown")});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f848a;

    static {
    }

    public b(String str) {
        super(str, i);
        this.f848a = i;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f846c.clone();
    }
}
