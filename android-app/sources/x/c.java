package x;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f1559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s.l f1561c;

    public c(e eVar, boolean z, s.l lVar) {
        this.f1559a = eVar;
        this.f1560b = z;
        this.f1561c = lVar;
    }

    @Override // x.e
    public final Iterator iterator() {
        return new p.f(this);
    }
}
