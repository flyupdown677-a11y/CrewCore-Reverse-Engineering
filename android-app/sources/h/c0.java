package h;

import a.p4;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import dev.crewcore.v3.LauncherActivity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LauncherActivity f987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f989c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f990d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a0 f991e = a0.HOME;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FrameLayout f994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final FrameLayout f995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinearLayout f996j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinearLayout f997k;
    public final FrameLayout l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a.z f998m;

    public c0(LauncherActivity launcherActivity, t tVar) {
        this.f987a = launcherActivity;
        this.f988b = tVar;
        FrameLayout frameLayout = new FrameLayout(launcherActivity);
        i.f fVar = g0.f1054a;
        frameLayout.setBackgroundColor(Color.parseColor("#120E2E"));
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f994h = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(launcherActivity);
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f995i = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(launcherActivity);
        linearLayout.setOrientation(0);
        int i2 = 1;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(launcherActivity.getResources().getConfiguration().screenWidthDp > 560 ? g0.c(launcherActivity, 560) : -1, -2);
        layoutParams.gravity = 1;
        linearLayout.setLayoutParams(layoutParams);
        this.f996j = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(launcherActivity);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackgroundColor(Color.parseColor("#0F0B28"));
        linearLayout2.setClickable(true);
        linearLayout2.setSoundEffectsEnabled(false);
        linearLayout2.setImportantForAccessibility(2);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 80;
        linearLayout2.setLayoutParams(layoutParams2);
        View view = new View(launcherActivity);
        view.setBackgroundColor(Color.parseColor("#0B0920"));
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, g0.c(launcherActivity, 1)));
        linearLayout2.addView(view);
        linearLayout2.addView(linearLayout);
        this.f997k = linearLayout2;
        FrameLayout frameLayout3 = new FrameLayout(launcherActivity);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 80;
        frameLayout3.setLayoutParams(layoutParams3);
        frameLayout3.addView(linearLayout2);
        this.l = frameLayout3;
        frameLayout.addView(frameLayout2);
        frameLayout.addView(frameLayout3);
        Window window = launcherActivity.getWindow();
        window.clearFlags(201326592);
        window.addFlags(Integer.MIN_VALUE);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            window.setDecorFitsSystemWindows(false);
        } else {
            window.getDecorView().setSystemUiVisibility(1280);
        }
        if (i3 >= 30) {
            frameLayout.addOnAttachStateChangeListener(new b0());
        }
        frameLayout.setOnApplyWindowInsetsListener(new p4(i2, this));
    }

    public final void a(a0 a0Var, b2 b2Var) {
        t.e.e(b2Var, "screen");
        this.f989c.put(a0Var, b2Var);
        b2Var.c().setVisibility(a0Var == this.f991e ? 0 : 8);
        this.f995i.addView(b2Var.c(), new FrameLayout.LayoutParams(-1, -1));
        z zVar = new z(this, a0Var);
        this.f990d.put(a0Var, zVar);
        this.f996j.addView(zVar.f1435e);
    }

    public final void b(a0 a0Var, boolean z) {
        b2 b2Var;
        a0 a0Var2 = this.f991e;
        LinkedHashMap linkedHashMap = this.f990d;
        if (a0Var == a0Var2) {
            z zVar = (z) linkedHashMap.get(a0Var);
            if (zVar != null) {
                zVar.a(true, z);
                return;
            }
            return;
        }
        if (this.f992f) {
            return;
        }
        LinkedHashMap linkedHashMap2 = this.f989c;
        b2 b2Var2 = (b2) linkedHashMap2.get(a0Var2);
        if (b2Var2 == null || (b2Var = (b2) linkedHashMap2.get(a0Var)) == null) {
            return;
        }
        int i2 = a0Var.f921a;
        a0 a0Var3 = this.f991e;
        boolean z2 = i2 > a0Var3.f921a;
        z zVar2 = (z) linkedHashMap.get(a0Var3);
        if (zVar2 != null) {
            zVar2.a(false, z);
        }
        z zVar3 = (z) linkedHashMap.get(a0Var);
        if (zVar3 != null) {
            zVar3.a(true, z);
        }
        a0 a0Var4 = this.f991e;
        this.f991e = a0Var;
        b2Var.b();
        a.z zVar4 = this.f998m;
        if (zVar4 != null) {
            zVar4.c(a0Var);
        }
        LauncherActivity launcherActivity = this.f987a;
        long jE = z ? g0.e(launcherActivity, 230L) : 0L;
        if (jE == 0) {
            b2Var2.c().setVisibility(8);
            View viewC = b2Var.c();
            viewC.setAlpha(1.0f);
            viewC.setTranslationX(0.0f);
            viewC.setVisibility(0);
            return;
        }
        float fD = g0.d(launcherActivity, 16);
        this.f992f = true;
        View viewC2 = b2Var.c();
        viewC2.setAlpha(0.0f);
        viewC2.setTranslationX(z2 ? fD : -fD);
        viewC2.setVisibility(0);
        b2Var.c().animate().alpha(1.0f).translationX(0.0f).setDuration(jE).setInterpolator(e0.f1021a).start();
        b2Var.c().postDelayed(new a.l1(7, this), jE);
        ViewPropertyAnimator viewPropertyAnimatorAlpha = b2Var2.c().animate().alpha(0.0f);
        if (z2) {
            fD = -fD;
        }
        viewPropertyAnimatorAlpha.translationX(fD).setDuration(jE).setInterpolator(e0.f1022b).withEndAction(new a.o1(this, a0Var4, b2Var2, 7)).start();
    }
}
