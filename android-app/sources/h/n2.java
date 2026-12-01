package h;

import a.v5;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n2 implements s.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y2 f1205b;

    public /* synthetic */ n2(y2 y2Var, int i2) {
        this.f1204a = i2;
        this.f1205b = y2Var;
    }

    @Override // s.a
    public final Object a() {
        int i2 = this.f1204a;
        u2 u2Var = u2.f1339e;
        i.h hVar = i.h.f1461a;
        y2 y2Var = this.f1205b;
        switch (i2) {
            case 0:
                y2Var.a(true);
                return hVar;
            case 1:
                w1 w1Var = y2Var.f1422e;
                return j.l.G(w1Var.i(v5.f511b), w1Var.i(v5.f512c));
            case 2:
                w1 w1Var2 = y2Var.f1422e;
                return j.l.G(w1Var2.j(v5.f511b), w1Var2.j(v5.f512c));
            case 3:
                y2Var.d(u2.f1340f);
                return hVar;
            case 4:
                if (y2Var.f1429m) {
                    y2Var.a(false);
                } else {
                    y2Var.d(u2.f1341g);
                }
                return hVar;
            case 5:
                y2Var.f1420c.b(a0.HOME, true);
                y2Var.d(u2.f1343i);
                return hVar;
            case 6:
                return b.b.q(y2Var.f1421d.F.f942i);
            case 7:
                return y2Var.f1421d.F.f942i;
            case 8:
                y2Var.d(u2.f1336b);
                return hVar;
            case 9:
                return b.b.q(y2Var.f1421d.E);
            case 10:
                y2Var.d(u2.f1337c);
                return hVar;
            case 11:
                return j.l.H(y2Var.f1422e.i(v5.f510a));
            case 12:
                y2Var.d(u2Var);
                return hVar;
            case 13:
                return j.l.H(y2Var.f1422e.i(v5.f510a));
            case 14:
                return y2Var.f1422e.j(v5.f510a);
            case 15:
                return b.b.q(y2Var.f1421d.z.f1112g);
            case 16:
                y2Var.a(false);
                return hVar;
            case 17:
                return j.l.H(y2Var.f1422e.i(v5.f510a));
            case 18:
                if (y2Var.c() && y2Var.f1426i == u2.f1338d) {
                    y2Var.d(u2Var);
                }
                return hVar;
            default:
                return j.l.H(y2Var.f1422e.j(v5.f510a));
        }
    }
}
