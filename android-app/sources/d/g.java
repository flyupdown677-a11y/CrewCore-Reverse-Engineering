package d;

import a.i1;
import dev.crewcore.v3.accounts.googlemerge.gen.AuthBridgeAbi;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y.g f708g = new y.g("[0-9a-f]{8}-[0-9a-f]{4}-[1-5][0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s.a f710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b.g f711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public UUID f714f;

    public g(b bVar, e eVar) {
        i1 i1Var = new i1(7);
        t.e.e(eVar, "replayGuard");
        this.f709a = eVar;
        this.f710b = i1Var;
        b.g gVar = new b.g(new f(0, a.f680a, a.class, "monotonicMillis", "monotonicMillis()J", 1));
        this.f711c = gVar;
        gVar.f655e = new f(0, this, g.class, "destroyTransient", "destroyTransient()V", 0);
    }

    public final void a() {
        b();
        b.g gVar = this.f711c;
        gVar.getClass();
        gVar.e(c.a.f678o);
    }

    public final void b() {
        Object dVar;
        UUID uuid = this.f714f;
        if (uuid == null) {
            return;
        }
        try {
            dVar = AuthBridgeAbi.INSTANCE.disarm(uuid.getMostSignificantBits(), uuid.getLeastSignificantBits());
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            return;
        }
        this.f714f = null;
    }
}
