package g;

import android.content.DialogInterface;
import android.widget.EditText;
import h.y0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f899b;

    public /* synthetic */ i(int i2, Object obj) {
        this.f898a = i2;
        this.f899b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        switch (this.f898a) {
            case 0:
                ((EditText) this.f899b).setText("");
                break;
            default:
                ((y0) this.f899b).f1404m.a();
                break;
        }
    }
}
