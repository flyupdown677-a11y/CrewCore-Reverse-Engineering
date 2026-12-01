package h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s.a f1183b;

    public /* synthetic */ m0(s.a aVar, int i2) {
        this.f1182a = i2;
        this.f1183b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1182a) {
            case 0:
                s.a aVar = this.f1183b;
                if (aVar != null) {
                    aVar.a();
                }
                break;
            default:
                this.f1183b.a();
                break;
        }
    }
}
