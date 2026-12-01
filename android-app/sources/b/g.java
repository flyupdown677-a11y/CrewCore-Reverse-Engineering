package b;

import a.i1;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set f650f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d.f f651a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f654d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c.a f652b = c.a.f666b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s.a f655e = new i1(6);

    static {
        c.a aVar = c.a.f666b;
        c.a aVar2 = c.a.f667c;
        i.c cVar = new i.c(aVar, aVar2);
        c.a aVar3 = c.a.f668d;
        i.c cVar2 = new i.c(aVar2, aVar3);
        c.a aVar4 = c.a.f669e;
        i.c cVar3 = new i.c(aVar2, aVar4);
        i.c cVar4 = new i.c(aVar3, aVar4);
        c.a aVar5 = c.a.f670f;
        i.c cVar5 = new i.c(aVar4, aVar5);
        c.a aVar6 = c.a.f671g;
        i.c cVar6 = new i.c(aVar5, aVar6);
        c.a aVar7 = c.a.f674j;
        i.c cVar7 = new i.c(aVar6, aVar7);
        c.a aVar8 = c.a.f672h;
        i.c cVar8 = new i.c(aVar6, aVar8);
        c.a aVar9 = c.a.l;
        i.c cVar9 = new i.c(aVar6, aVar9);
        c.a aVar10 = c.a.f673i;
        i.c cVar10 = new i.c(aVar8, aVar10);
        i.c cVar11 = new i.c(aVar10, aVar7);
        c.a aVar11 = c.a.f675k;
        i.c cVar12 = new i.c(aVar7, aVar11);
        i.c cVar13 = new i.c(aVar7, aVar9);
        c.a aVar12 = c.a.f676m;
        i.c cVar14 = new i.c(aVar11, aVar12);
        c.a aVar13 = c.a.f677n;
        i.c cVar15 = new i.c(aVar11, aVar13);
        i.c cVar16 = new i.c(aVar11, aVar);
        c.a aVar14 = c.a.f678o;
        i.c cVar17 = new i.c(aVar2, aVar14);
        i.c cVar18 = new i.c(aVar3, aVar14);
        i.c cVar19 = new i.c(aVar4, aVar14);
        i.c cVar20 = new i.c(aVar5, aVar14);
        i.c cVar21 = new i.c(aVar6, aVar14);
        i.c cVar22 = new i.c(aVar8, aVar14);
        i.c cVar23 = new i.c(aVar10, aVar14);
        i.c cVar24 = new i.c(aVar7, aVar14);
        c.a aVar15 = c.a.f679p;
        f650f = b.z(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12, cVar13, cVar14, cVar15, cVar16, cVar17, cVar18, cVar19, cVar20, cVar21, cVar22, cVar23, cVar24, new i.c(aVar2, aVar15), new i.c(aVar3, aVar15), new i.c(aVar4, aVar15), new i.c(aVar5, aVar15), new i.c(aVar6, aVar15), new i.c(aVar7, aVar15), new i.c(aVar8, aVar15), new i.c(aVar10, aVar15), new i.c(aVar2, aVar12), new i.c(aVar3, aVar12), new i.c(aVar4, aVar12), new i.c(aVar5, aVar12), new i.c(aVar6, aVar12), new i.c(aVar8, aVar12), new i.c(aVar10, aVar12), new i.c(aVar7, aVar12), new i.c(aVar14, aVar), new i.c(aVar15, aVar), new i.c(aVar9, aVar), new i.c(aVar12, aVar), new i.c(aVar13, aVar));
        b.z(aVar14, aVar15, aVar12, aVar9, aVar13, c.a.f665a);
    }

    public g(d.f fVar) {
        this.f651a = fVar;
    }

    public final void a() {
        e(c.a.f676m);
    }

    public final e b(c.a aVar) {
        if (f()) {
            a();
            return new d(f.f647d, this.f652b);
        }
        c cVarC = c(aVar);
        return cVarC != null ? cVarC : new d(f.f648e, this.f652b);
    }

    public final c c(c.a aVar) {
        c.a aVar2 = this.f652b;
        if (aVar2 == aVar) {
            return null;
        }
        if (!f650f.contains(new i.c(aVar2, aVar))) {
            return null;
        }
        this.f652b = aVar;
        return new c(aVar2, aVar);
    }

    public final e d(String str) {
        t.e.e(str, "attemptId");
        a aVar = this.f654d;
        if (aVar == null) {
            return new d(f.f645b, this.f652b);
        }
        if (!b.k(aVar.f637a, str)) {
            return new d(f.f646c, this.f652b);
        }
        if (!f()) {
            return e(c.a.l);
        }
        a();
        return new d(f.f647d, this.f652b);
    }

    public final e e(c.a aVar) {
        c cVarC = c(aVar);
        if (cVarC == null) {
            return new d(f.f648e, this.f652b);
        }
        this.f655e.a();
        this.f654d = null;
        this.f653c = null;
        return cVarC;
    }

    public final boolean f() {
        a aVar = this.f654d;
        return aVar != null && ((Number) this.f651a.a()).longValue() - aVar.f638b > 300000;
    }
}
