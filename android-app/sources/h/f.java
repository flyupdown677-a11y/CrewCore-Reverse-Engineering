package h;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f1035a = new e(12582912);

    public static Bitmap a(Context context, int i2, boolean z) {
        Object dVar;
        t.e.e(context, "context");
        int iA = e2.a(i2);
        Integer numValueOf = Integer.valueOf(iA);
        e eVar = f1035a;
        Bitmap bitmap = (Bitmap) eVar.get(numValueOf);
        if (bitmap != null) {
            return bitmap;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (z) {
            options.inPreferredConfig = Bitmap.Config.RGB_565;
        }
        try {
            dVar = BitmapFactory.decodeResource(context.getResources(), iA, options);
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = null;
        }
        Bitmap bitmap2 = (Bitmap) dVar;
        if (bitmap2 == null) {
            return null;
        }
        eVar.put(Integer.valueOf(iA), bitmap2);
        return bitmap2;
    }
}
