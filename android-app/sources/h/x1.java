package h;

import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x1 implements s.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a2 f1385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1387c;

    public /* synthetic */ x1(a2 a2Var, String str, boolean z) {
        this.f1385a = a2Var;
        this.f1386b = str;
        this.f1387c = z;
    }

    @Override // s.a
    public final Object a() {
        a2 a2Var = this.f1385a;
        a2Var.f938e.setText(this.f1386b);
        d0 d0Var = a2Var.f941h;
        boolean z = this.f1387c;
        d0Var.setVisibility(z ? 0 : 8);
        ImageView imageView = a2Var.f940g;
        if (imageView != null) {
            imageView.setVisibility(z ? 8 : 0);
        }
        return i.h.f1461a;
    }
}
