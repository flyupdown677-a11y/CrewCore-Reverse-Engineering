package p;

import a.o;
import java.io.File;
import java.util.Iterator;
import s.l;

/* JADX INFO: loaded from: classes.dex */
public final class h implements x.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1525c;

    public /* synthetic */ h(x.e eVar, l lVar, int i2) {
        this.f1523a = i2;
        this.f1524b = eVar;
        this.f1525c = lVar;
    }

    @Override // x.e
    public final Iterator iterator() {
        switch (this.f1523a) {
            case 0:
                return new f(this);
            case 1:
                return new f(this, (byte) 0);
            case 2:
                return new f(this, (char) 0);
            case 3:
                return new x.d(this);
            default:
                return new x.l(this);
        }
    }

    public h(File file) {
        this.f1523a = 0;
        this.f1524b = file;
        this.f1525c = i.f1526a;
    }

    public h(j.j jVar, o oVar) {
        this.f1523a = 2;
        x.k kVar = x.k.f1568i;
        this.f1524b = jVar;
        this.f1525c = oVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(s.a aVar, l lVar) {
        this.f1523a = 3;
        this.f1524b = (t.f) aVar;
        this.f1525c = lVar;
    }
}
