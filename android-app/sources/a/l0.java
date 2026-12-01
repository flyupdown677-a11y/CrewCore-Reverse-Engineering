package a;

import android.app.Application;
import android.content.ContextWrapper;
import android.os.Build;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f278b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0 f277a = new l0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y.g f279c = new y.g("(?i)(fingerprint\\s*[:=]\\s*)\\S+");

    public static String a(long j2, String str, String str2, Throwable th, List list) {
        String message;
        Throwable cause = th.getCause();
        i.c cVar = (!(th instanceof Error) || cause == null || cause == th || (message = th.getMessage()) == null || !y.r.i(message, "FATAL EXCEPTION [", false)) ? new i.c(th, Boolean.FALSE) : new i.c(cause, Boolean.TRUE);
        Throwable cause2 = (Throwable) cVar.f1454a;
        boolean zBooleanValue = ((Boolean) cVar.f1455b).booleanValue();
        StringBuilder sb = new StringBuilder("=== crash at ");
        String str3 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(new Date(j2));
        t.e.d(str3, "format(...)");
        sb.append(str3);
        sb.append(" vc=141 process=");
        sb.append(str);
        if (zBooleanValue) {
            sb.append(" via=unity-handler");
        }
        sb.append(" thread=");
        sb.append(str2);
        sb.append('\n');
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        for (int i2 = 0; cause2 != null && i2 < 8 && setNewSetFromMap.add(cause2); i2++) {
            if (i2 > 0) {
                sb.append("Caused by: ");
            }
            sb.append(cause2.getClass().getName());
            String message2 = cause2.getMessage();
            if (message2 != null) {
                sb.append(": ");
                String strE = f279c.e(y.r.g(y.r.g(message2, '\n', ' '), '\r', ' '), "$1(left out)");
                if (strE.length() > 600) {
                    strE = y.i.K(600, strE).concat(" ...");
                }
                sb.append(strE);
            }
            sb.append('\n');
            StackTraceElement[] stackTrace = cause2.getStackTrace();
            t.e.b(stackTrace);
            for (StackTraceElement stackTraceElement : j.i.J(48, stackTrace)) {
                sb.append("    at ");
                sb.append(stackTraceElement);
                sb.append('\n');
            }
            if (stackTrace.length > 48) {
                sb.append("    ... ");
                sb.append(stackTrace.length - 48);
                sb.append(" more\n");
            }
            cause2 = cause2.getCause();
        }
        if (!list.isEmpty()) {
            sb.append("--- last events of this process (oldest first)\n");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append('\n');
            }
        }
        sb.append("=== end\n");
        String string = sb.toString();
        t.e.d(string, "toString(...)");
        return string;
    }

    public static String c(String str, String str2) {
        if (str2.length() + str.length() <= 196608) {
            return str.concat(str2);
        }
        List listD = y.i.D(str, new String[]{"=== crash at "});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            if (!y.i.r((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(j.m.K(arrayList));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add("=== crash at " + ((String) obj2));
        }
        j.h hVar = new j.h();
        int length = str2.length();
        Iterator it = new j.a0(0, arrayList2).iterator();
        while (true) {
            ListIterator listIterator = ((j.y) it).f1489b;
            if (!listIterator.hasPrevious()) {
                break;
            }
            String str3 = (String) listIterator.previous();
            if (str3.length() + length > 196608) {
                break;
            }
            hVar.addFirst(str3);
            length += str3.length();
        }
        return j.k.S(hVar, "", null, 62).concat(str2);
    }

    public final synchronized void b(ContextWrapper contextWrapper, File file) {
        Object dVar;
        t.e.e(file, "workspace");
        if (f278b) {
            return;
        }
        try {
            dVar = Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : null;
            if (dVar == null && (dVar = contextWrapper.getApplicationInfo().processName) == null) {
                dVar = contextWrapper.getPackageName();
            }
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = "?";
        }
        String str = (String) dVar;
        File file2 = new File(file, "logs");
        t.e.b(str);
        Thread.setDefaultUncaughtExceptionHandler(new k0(file2, str, Thread.getDefaultUncaughtExceptionHandler()));
        f278b = true;
    }
}
