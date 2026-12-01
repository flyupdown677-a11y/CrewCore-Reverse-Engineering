package y;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements x.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f1580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t.f f1582c;

    /* JADX WARN: Multi-variable type inference failed */
    public c(CharSequence charSequence, int i2, s.p pVar) {
        t.e.e(charSequence, "input");
        this.f1580a = charSequence;
        this.f1581b = i2;
        this.f1582c = (t.f) pVar;
    }

    @Override // x.e
    public final Iterator iterator() {
        return new b(this);
    }
}
