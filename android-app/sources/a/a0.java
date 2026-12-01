package a;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.os.PersistableBundle;
import dev.crewcore.v3.panels.LauncherUiSectionImpl;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f5a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r5 f6b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f7c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y f10f;

    public a0(e eVar, r5 r5Var, z zVar) {
        t.e.e(r5Var, "gate");
        this.f5a = eVar;
        this.f6b = r5Var;
        this.f7c = zVar;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0089  */
    public final y a(e0 e0Var) {
        Object dVar;
        x xVar;
        Object d0Var;
        Object dVar2;
        CharSequence charSequence;
        ClipData primaryClip;
        ClipDescription primaryClipDescription;
        e eVar = this.f5a;
        y yVar = this.f10f;
        if (yVar != null) {
            yVar.a();
        }
        this.f10f = null;
        try {
            ClipboardManager clipboardManagerB = eVar.b();
            if (clipboardManagerB == null || (primaryClipDescription = clipboardManagerB.getPrimaryClipDescription()) == null) {
                xVar = null;
            } else {
                boolean zHasMimeType = primaryClipDescription.hasMimeType("text/plain");
                PersistableBundle extras = primaryClipDescription.getExtras();
                dVar = new x(zHasMimeType, extras != null && extras.getBoolean("android.content.extra.IS_SENSITIVE", false), primaryClipDescription.getTimestamp());
                if (dVar instanceof i.d) {
                    dVar = null;
                }
                xVar = (x) dVar;
            }
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        long j2 = this.f9e;
        if (xVar == null) {
            d0Var = new d0(b0.f41a);
        } else if (!xVar.f529a) {
            d0Var = new d0(b0.f42b);
        } else if (xVar.f530b) {
            d0Var = new d0(b0.f43c);
        } else if (e0Var == e0.f94a) {
            long j3 = xVar.f531c;
            if (j3 <= 0 || j3 != j2) {
                d0Var = c0.f61a;
            } else {
                d0Var = new d0(b0.f44d);
            }
        } else {
            d0Var = c0.f61a;
        }
        boolean z = d0Var instanceof d0;
        z zVar = this.f7c;
        if (z) {
            zVar.c("clipboard:offer=no");
            return null;
        }
        try {
            ClipboardManager clipboardManagerB2 = eVar.b();
            if (clipboardManagerB2 == null || (primaryClip = clipboardManagerB2.getPrimaryClip()) == null || primaryClip.getItemCount() < 1) {
                charSequence = null;
            } else {
                ClipData.Item itemAt = primaryClip.getItemAt(0);
                dVar2 = itemAt != null ? itemAt.getText() : null;
                if (dVar2 instanceof i.d) {
                    dVar2 = null;
                }
                charSequence = (CharSequence) dVar2;
            }
        } catch (Throwable th2) {
            dVar2 = new i.d(th2);
        }
        if (charSequence == null || charSequence.length() <= 0 || charSequence.length() > 65536) {
            long j4 = xVar != null ? xVar.f531c : 0L;
            if (j4 > 0) {
                this.f9e = j4;
            }
            zVar.c("clipboard:offer=no");
            return null;
        }
        ((o2) this.f6b).getClass();
        if (!LauncherUiSectionImpl.mergeGate$lambda$4(charSequence)) {
            long j5 = xVar != null ? xVar.f531c : 0L;
            if (j5 > 0) {
                this.f9e = j5;
            }
            zVar.c("clipboard:offer=invalid");
            return null;
        }
        long j6 = xVar != null ? xVar.f531c : 0L;
        if (j6 > 0) {
            this.f9e = j6;
        }
        zVar.c("clipboard:offer=yes");
        y yVar2 = new y();
        StringBuilder sb = new StringBuilder(charSequence.length());
        sb.append(charSequence);
        yVar2.f592a = sb;
        this.f10f = yVar2;
        return yVar2;
    }
}
