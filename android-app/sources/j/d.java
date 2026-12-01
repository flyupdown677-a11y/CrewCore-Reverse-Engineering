package j;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f1470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1472c;

    public d(e eVar, int i2, int i3) {
        this.f1470a = eVar;
        this.f1471b = i2;
        b.b.e(i2, i3, eVar.a());
        this.f1472c = i3 - i2;
    }

    @Override // j.e
    public final int a() {
        return this.f1472c;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        int i3 = this.f1472c;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(a.k.b("index: ", i2, ", size: ", i3));
        }
        return this.f1470a.get(this.f1471b + i2);
    }
}
