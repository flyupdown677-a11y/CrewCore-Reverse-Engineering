package h;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;

/* JADX INFO: loaded from: classes.dex */
public final class g extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1053b;

    public g(LauncherActivity launcherActivity) {
        super(launcherActivity);
        this.f1052a = R.drawable.bg_home;
        this.f1053b = true;
        setImportantForAccessibility(2);
        Bitmap bitmapA = f.a(launcherActivity, R.drawable.bg_home, true);
        if (bitmapA != null) {
            setImageBitmap(bitmapA);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        if (i2 != 0) {
            setImageDrawable(null);
            return;
        }
        if (getDrawable() == null) {
            e eVar = f.f1035a;
            Context context = getContext();
            t.e.d(context, "getContext(...)");
            Bitmap bitmapA = f.a(context, this.f1052a, this.f1053b);
            if (bitmapA != null) {
                setImageBitmap(bitmapA);
            }
        }
    }
}
