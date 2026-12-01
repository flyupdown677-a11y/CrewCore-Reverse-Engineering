package a;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import java.io.File;
import java.util.TreeSet;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y.g f262a = new y.g("<int name=\"sessionNumber\" value=\"(\\d+)\"");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y.g f263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y.g f264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y.g f265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y.g f266e;

    static {
        Pattern patternCompile = Pattern.compile("<string name=\"last_response\">(.*?)</string>", 32);
        t.e.d(patternCompile, "compile(...)");
        f263b = new y.g(patternCompile);
        f264c = new y.g("\"country\":\\s*\"([A-Z]{2})\"");
        f265d = new y.g("\"abt\":\\s*\"([A-Za-z0-9]{1,8})\"");
        f266e = new y.g("\"([A-Za-z]{2,24})_\\d+\"");
    }

    public static String a(Context context) {
        Object dVar;
        String str;
        String strC;
        String str2;
        String str3;
        String str4;
        String strConcat;
        t.e.e(context, "context");
        File file = new File(context.getApplicationInfo().dataDir, "shared_prefs/Mediation_Shared_Preferences.xml");
        try {
            dVar = file.isFile() ? p.j.H(file, y.a.f1571a) : null;
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = null;
        }
        String str5 = (String) dVar;
        if (str5 == null) {
            strC = "ironSource: never started in this install\n";
        } else {
            y.d dVarB = f262a.b(str5);
            String str6 = "?";
            if (dVarB == null || (str = (String) ((j.a0) dVarB.a()).get(1)) == null) {
                str = "?";
            }
            y.d dVarB2 = f263b.b(str5);
            if (dVarB2 == null || (str2 = (String) ((j.a0) dVarB2.a()).get(1)) == null) {
                strC = k.c("ironSource: started ", str, " time(s), no answer from its server saved\n");
            } else {
                String strH = y.r.h(y.r.h(y.r.h(y.r.h(y.r.h(str2, "&quot;", "\""), "&apos;", "'"), "&lt;", "<"), "&gt;", ">"), "&amp;", "&");
                y.d dVarB3 = f264c.b(strH);
                if (dVarB3 == null || (str3 = (String) ((j.a0) dVarB3.a()).get(1)) == null) {
                    str3 = "?";
                }
                y.d dVarB4 = f265d.b(strH);
                if (dVarB4 != null && (str4 = (String) ((j.a0) dVarB4.a()).get(1)) != null) {
                    str6 = str4;
                }
                p.h<y.d> hVarC = y.g.c(f266e, y.i.J(y.i.F(strH, "\"providerOrder\"", ""), "\"providerSettings\""));
                TreeSet treeSet = new TreeSet();
                for (y.d dVar2 : hVarC) {
                    t.e.e(dVar2, "it");
                    treeSet.add((String) ((j.a0) dVar2.a()).get(1));
                }
                String strS = j.k.S(treeSet, ",", null, 62);
                if (strS.length() == 0) {
                    strS = "none";
                }
                StringBuilder sbD = k.d("ironSource: started ", str, " time(s), last answer country=", str3, " group=");
                sbD.append(str6);
                sbD.append(" networks=");
                sbD.append((Object) strS);
                sbD.append("\n");
                strC = sbD.toString();
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            strConcat = "not asked below Android 11";
        } else {
            try {
                ((ActivityManager) context.getSystemService(ActivityManager.class)).getHistoricalProcessExitReasons("com.innersloth.spacemafia", 0, 1);
                strConcat = "allowed";
            } catch (SecurityException unused) {
                strConcat = "denied";
            } catch (Exception e2) {
                strConcat = "error:".concat(e2.getClass().getSimpleName());
            }
        }
        return strC + "android and the game's exit history: " + strConcat + "\n";
    }
}
