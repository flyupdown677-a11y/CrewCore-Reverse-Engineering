package a;

import java.io.File;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class k5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f269a = j.l.F("launcher.log", "native.log", "host.log", "androidfix.log", "accountbridge.log", "game-account.log", "vault-selftest.log");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f270b = new AtomicBoolean(false);

    public static void a(File file) {
        try {
            File file2 = new File(file, "logs");
            if (file2.isDirectory()) {
                File file3 = new File(file2, "session-played");
                if (file3.exists()) {
                    return;
                }
                file3.createNewFile();
            }
        } catch (Throwable unused) {
        }
    }

    public static String b(String str) {
        ArrayList arrayList = new ArrayList();
        int iP = y.i.p(str, "### Started from ", 0, false, 6);
        while (iP >= 0) {
            if (iP == 0 || str.charAt(iP - 1) == '\n') {
                arrayList.add(Integer.valueOf(iP));
            }
            iP = y.i.p(str, "### Started from ", iP + 1, false, 4);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        int iIntValue = ((Number) j.k.T(arrayList)).intValue();
        Iterator it = j.k.O(new v.a(j.l.D(arrayList).f1550b, 0, -1), 1).iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            if (arrayList.size() - iIntValue2 > 10) {
                break;
            }
            int length = str.length();
            Object obj = arrayList.get(iIntValue2);
            t.e.d(obj, "get(...)");
            if (length - ((Number) obj).intValue() > 524288) {
                break;
            }
            iIntValue = ((Number) arrayList.get(iIntValue2)).intValue();
        }
        if (iIntValue == 0) {
            return null;
        }
        String strSubstring = str.substring(iIntValue);
        t.e.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static void c(File file) {
        Object dVar;
        t.e.e(file, "workspace");
        if (f270b.compareAndSet(false, true)) {
            File file2 = new File(file, "logs");
            if (!file2.isDirectory()) {
                return;
            }
            File file3 = new File(file2, "session-played");
            File file4 = new File(file2, "session-played.previous");
            boolean zIsFile = file3.isFile();
            boolean z = zIsFile || !file4.isFile();
            for (String str : f269a) {
                File file5 = new File(file2, str);
                if (z) {
                    t.e.e(str, "name");
                    File file6 = new File(file2, y.i.z(str).concat(".previous.log"));
                    try {
                        file6.delete();
                    } catch (Throwable unused) {
                    }
                    if (file5.isFile()) {
                        try {
                            file5.renameTo(file6);
                        } catch (Throwable unused2) {
                        }
                    }
                } else if (file5.isFile()) {
                    file5.delete();
                }
            }
            if (z) {
                try {
                    file4.delete();
                } catch (Throwable unused3) {
                }
                if (zIsFile) {
                    try {
                        file4.createNewFile();
                    } catch (Throwable unused4) {
                    }
                }
            }
            file3.delete();
            try {
                File file7 = new File(file, "BepInEx/LogOutput/preinit.log");
                if (file7.isFile() && file7.length() > 1048576) {
                    Charset charset = y.a.f1571a;
                    String strB = b(p.j.H(file7, charset));
                    if (strB == null) {
                        return;
                    }
                    File file8 = new File(file7.getParentFile(), file7.getName() + ".tmp");
                    p.j.J(file8, strB, charset);
                    try {
                        dVar = Files.move(file8.toPath(), file7.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                    } catch (Throwable th) {
                        dVar = new i.d(th);
                    }
                    if (i.e.a(dVar) != null) {
                        file8.delete();
                    }
                }
            } catch (Throwable unused5) {
            }
        }
    }
}
