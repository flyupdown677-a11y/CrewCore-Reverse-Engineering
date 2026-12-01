package a;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.view.accessibility.AccessibilityManager;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f283a = b.b.z("java.lang.Throwable", "dalvik.system.VMStack", "java.lang.Thread");

    public static String a(Context context) {
        Object dVar;
        Boolean bool;
        Object dVar2;
        t.e.e(context, "context");
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
                dVar = userManager != null ? Boolean.valueOf(userManager.isProfile()) : null;
            } catch (Throwable th) {
                dVar = new i.d(th);
            }
            if (dVar instanceof i.d) {
                dVar = null;
            }
            bool = (Boolean) dVar;
        } else {
            bool = null;
        }
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
            dVar2 = accessibilityManager != null ? Boolean.valueOf(accessibilityManager.isEnabled()) : null;
        } catch (Throwable th2) {
            dVar2 = new i.d(th2);
        }
        Boolean bool2 = (Boolean) (dVar2 instanceof i.d ? null : dVar2);
        String str = b() ? "other" : "main";
        String strC = c(bool);
        String strC2 = c(bool2);
        StringBuilder sbD = k.d("user:", str, ":profile=", strC, ":a11y=");
        sbD.append(strC2);
        return sbD.toString();
    }

    public static boolean b() {
        Object dVar;
        try {
            dVar = Boolean.valueOf(!t.e.a(Process.myUserHandle(), UserHandle.getUserHandleForUid(0)));
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        Object obj = Boolean.FALSE;
        if (dVar instanceof i.d) {
            dVar = obj;
        }
        return ((Boolean) dVar).booleanValue();
    }

    public static String c(Boolean bool) {
        if (t.e.a(bool, Boolean.TRUE)) {
            return "yes";
        }
        if (t.e.a(bool, Boolean.FALSE)) {
            return "no";
        }
        if (bool == null) {
            return "?";
        }
        throw new i.b();
    }
}
