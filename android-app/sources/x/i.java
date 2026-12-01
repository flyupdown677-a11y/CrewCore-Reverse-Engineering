package x;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Iterable, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y.c f1566a;

    public i(y.c cVar) {
        this.f1566a = cVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new y.b(this.f1566a);
    }
}
