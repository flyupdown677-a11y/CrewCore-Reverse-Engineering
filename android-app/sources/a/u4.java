package a;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class u4 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x4 f485a;

    public u4(x4 x4Var) {
        this.f485a = x4Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        t.e.e(view, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        t.e.e(view, "v");
        x4 x4Var = this.f485a;
        x4Var.q.b();
        x4Var.f580p.removeCallbacksAndMessages(null);
    }
}
