package h;

import android.content.Context;
import android.media.SoundPool;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j0 implements SoundPool.OnLoadCompleteListener {
    @Override // android.media.SoundPool.OnLoadCompleteListener
    public final void onLoadComplete(SoundPool soundPool, int i2, int i3) {
        boolean[] zArr = l0.f1169c;
        if (i3 == 0) {
            int[] iArr = l0.f1168b;
            t.e.e(iArr, "<this>");
            int length = iArr.length;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    i5 = -1;
                    break;
                } else if (i2 == iArr[i5]) {
                    break;
                } else {
                    i5++;
                }
            }
            if (i5 >= 0) {
                zArr[i5] = true;
                int length2 = zArr.length;
                while (true) {
                    if (i4 >= length2) {
                        a.n0 n0Var = a.n0.f305a;
                        Context context = l0.f1176j;
                        if (context == null) {
                            t.e.g("appContext");
                            throw null;
                        }
                        n0Var.a(context, "tutorial:sounds:loaded=" + zArr.length);
                        break;
                    }
                    if (!zArr[i4]) {
                        break;
                    } else {
                        i4++;
                    }
                }
                k0 k0Var = l0.f1173g;
                if (k0Var == null || k0Var.ordinal() != i5 || SystemClock.uptimeMillis() - l0.f1174h >= 600) {
                    return;
                }
                l0.f1173g = null;
                try {
                    float f2 = k0Var.f1159b;
                    soundPool.play(i2, f2, f2, 1, 0, l0.f1175i);
                } catch (Throwable unused) {
                }
            }
        }
    }
}
