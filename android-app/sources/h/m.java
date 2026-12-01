package h;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s.a f1181b;

    public /* synthetic */ m(s.a aVar, int i2) {
        this.f1180a = i2;
        this.f1181b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1180a) {
            case 0:
                this.f1181b.a();
                break;
            case 1:
                this.f1181b.a();
                break;
            default:
                this.f1181b.a();
                break;
        }
    }
}
