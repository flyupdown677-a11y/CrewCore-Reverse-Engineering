package h;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class q extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f1258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1259b;

    public q(View view, boolean z) {
        this.f1258a = view;
        this.f1259b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        t.e.e(animator, "animation");
        WeakHashMap weakHashMap = t.f1292c;
        View view = this.f1258a;
        if (weakHashMap.get(view) != animator) {
            return;
        }
        weakHashMap.remove(view);
        if (!this.f1259b) {
            view.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = -2;
        view.setLayoutParams(layoutParams);
        view.setAlpha(1.0f);
    }
}
