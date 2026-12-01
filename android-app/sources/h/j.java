package h;

import android.view.View;
import android.widget.Switch;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1119b;

    public /* synthetic */ j(int i2, Object obj) {
        this.f1118a = i2;
        this.f1119b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1118a) {
            case 0:
                Switch r2 = (Switch) this.f1119b;
                r2.setChecked(!r2.isChecked());
                break;
            default:
                s.a aVar = ((i2) this.f1119b).f1110e;
                if (aVar != null) {
                    aVar.a();
                }
                break;
        }
    }
}
