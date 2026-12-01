package g;

import android.app.Activity;
import android.content.DialogInterface;
import android.widget.EditText;
import dev.crewcore.v3.panels.LauncherUiSectionImpl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f891a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LauncherUiSectionImpl f892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f894d;

    public /* synthetic */ g(EditText editText, LauncherUiSectionImpl launcherUiSectionImpl, Activity activity) {
        this.f894d = editText;
        this.f892b = launcherUiSectionImpl;
        this.f893c = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        switch (this.f891a) {
            case 0:
                LauncherUiSectionImpl.showConfirmDialog$lambda$63(this.f892b, (d.g) this.f894d, this.f893c, dialogInterface, i2);
                break;
            default:
                LauncherUiSectionImpl.showPasteDialog$lambda$47((EditText) this.f894d, this.f892b, this.f893c, dialogInterface, i2);
                break;
        }
    }

    public /* synthetic */ g(LauncherUiSectionImpl launcherUiSectionImpl, d.g gVar, Activity activity) {
        this.f892b = launcherUiSectionImpl;
        this.f894d = gVar;
        this.f893c = activity;
    }
}
