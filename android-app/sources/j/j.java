package j;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class j implements x.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1480b;

    public /* synthetic */ j(int i2, Object obj) {
        this.f1479a = i2;
        this.f1480b = obj;
    }

    @Override // x.e
    public final Iterator iterator() {
        switch (this.f1479a) {
            case 0:
                return new b((Object[]) this.f1480b);
            case 1:
                return ((ArrayList) this.f1480b).iterator();
            case 2:
                return new p.k(this);
            default:
                return (n) this.f1480b;
        }
    }
}
