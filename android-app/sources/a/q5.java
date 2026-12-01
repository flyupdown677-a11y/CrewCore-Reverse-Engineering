package a;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class q5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f379c = j.l.F("merge.schema", "merge.lastEventAtMs", "merge.lastOutcome", "merge.applyCount");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p5 f380d = new p5(false, null, null, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r1 f381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s.a f382b;

    public q5(r1 r1Var) {
        l5 l5Var = l5.f286i;
        this.f381a = r1Var;
        this.f382b = l5Var;
    }

    public final void a() {
        try {
            r1 r1Var = this.f381a;
            List list = f379c;
            int iD = j.x.D(j.m.K(list));
            if (iD < 16) {
                iD = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
            for (Object obj : list) {
                linkedHashMap.put(obj, null);
            }
            r1Var.d(linkedHashMap);
        } catch (Throwable unused) {
        }
    }

    public final void b(p5 p5Var) {
        try {
            r1 r1Var = this.f381a;
            i.c cVar = new i.c("merge.schema", "1");
            Long l = p5Var.f362c;
            i.c cVar2 = new i.c("merge.lastEventAtMs", l != null ? l.toString() : null);
            o5 o5Var = p5Var.f361b;
            r1Var.d(j.x.E(cVar, cVar2, new i.c("merge.lastOutcome", o5Var != null ? o5Var.name() : null), new i.c("merge.applyCount", String.valueOf(p5Var.f363d))));
        } catch (Throwable unused) {
        }
    }

    public final p5 c() {
        Object dVar;
        Integer numB;
        String str;
        Long lC;
        String str2;
        Integer numB2;
        int iIntValue;
        try {
            dVar = this.f381a.a();
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (i.e.a(dVar) == null) {
            Map map = (Map) dVar;
            String str3 = (String) map.get("merge.schema");
            if (str3 != null && (numB = y.q.b(str3)) != null && numB.intValue() == 1 && (str = (String) map.get("merge.lastEventAtMs")) != null && (lC = y.q.c(str)) != null && (str2 = (String) map.get("merge.applyCount")) != null && (numB2 = y.q.b(str2)) != null && (iIntValue = numB2.intValue()) > 0) {
                String str4 = (String) map.get("merge.lastOutcome");
                o5 o5Var = null;
                Object obj = null;
                if (str4 != null) {
                    m.a aVar = o5.f348f;
                    aVar.getClass();
                    j.b bVar = new j.b(aVar);
                    while (bVar.hasNext()) {
                        Object next = bVar.next();
                        if (t.e.a(((o5) next).name(), str4)) {
                            obj = next;
                            break;
                        }
                    }
                    o5Var = (o5) obj;
                }
                return new p5(true, o5Var, lC, iIntValue);
            }
        }
        return f380d;
    }

    public final void d(o5 o5Var) {
        p5 p5VarC = c();
        if (p5VarC.f360a) {
            b(new p5(p5VarC.f360a, o5Var, (Long) this.f382b.a(), p5VarC.f363d));
        }
    }
}
