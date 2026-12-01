package a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j3 f236a = new j3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f240e;

    static {
        String[] strArr = {"ads_mobile_sdk.", "com.google.android.libraries.ads."};
        f237b = strArr;
        int length = strArr.length;
        Object[] objArrCopyOf = Arrays.copyOf(strArr, length + 5);
        System.arraycopy(new String[]{"com.google.android.gms.ads.", "com.ironsource.", "com.unity3d.ads.", "com.unity3d.services.", "com.unity3d.mediation."}, 0, objArrCopyOf, length, 5);
        t.e.b(objArrCopyOf);
        f238c = (String[]) objArrCopyOf;
        f239d = new String[]{"android.", "com.android.", "java.", "javax.", "dalvik.", "kotlin.", "kotlinx.", "libcore.", "sun."};
    }

    public static ArrayList a(Throwable th) {
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        ArrayList arrayList = new ArrayList();
        while (th != null && arrayList.size() < 32 && setNewSetFromMap.add(th)) {
            arrayList.add(th);
            th = th.getCause();
        }
        return arrayList;
    }

    public static String b(Thread thread, Throwable th) {
        Object obj;
        Object obj2;
        Object next;
        StackTraceElement stackTraceElement;
        String str;
        ArrayList arrayListA = a(th);
        int size = arrayListA.size();
        int i2 = 0;
        do {
            obj = null;
            if (i2 >= size) {
                obj2 = null;
                break;
            }
            obj2 = arrayListA.get(i2);
            i2++;
        } while (!(((Throwable) obj2) instanceof SecurityException));
        Throwable th2 = (Throwable) obj2;
        if (th2 == null) {
            int size2 = arrayListA.size();
            int i3 = 0;
            do {
                if (i3 >= size2) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                Object obj3 = arrayListA.get(i3);
                i3++;
                th2 = (Throwable) obj3;
            } while (!(th2 instanceof Exception));
        }
        j.j jVar = new j.j(1, arrayListA);
        o oVar = new o(11);
        x.k kVar = x.k.f1568i;
        p.h hVar = new p.h(jVar, oVar);
        p.f fVar = new p.f(hVar, (char) 0);
        do {
            if (!fVar.hasNext()) {
                next = null;
                break;
            }
            next = fVar.next();
        } while (!c((StackTraceElement) next));
        StackTraceElement stackTraceElement2 = (StackTraceElement) next;
        if (stackTraceElement2 == null) {
            p.f fVar2 = new p.f(hVar, (char) 0);
            loop3: while (fVar2.hasNext()) {
                Object next2 = fVar2.next();
                StackTraceElement stackTraceElement3 = (StackTraceElement) next2;
                String[] strArr = f239d;
                int length = strArr.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        obj = next2;
                        break loop3;
                    }
                    String str2 = strArr[i4];
                    String className = stackTraceElement3.getClassName();
                    t.e.d(className, "getClassName(...)");
                    if (y.r.i(className, str2, false)) {
                        break;
                    }
                    i4++;
                }
            }
            stackTraceElement = (StackTraceElement) obj;
        } else {
            stackTraceElement = stackTraceElement2;
        }
        String str3 = stackTraceElement2 != null ? "ad-sdk" : "hosted-identity";
        if (stackTraceElement == null) {
            str = "unknown";
        } else {
            str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        }
        return str3 + ":thread-survived:thread=" + thread.getName() + ":cause=" + th2.getClass().getSimpleName() + ":at=" + str;
    }

    public static boolean c(StackTraceElement stackTraceElement) {
        for (String str : f238c) {
            String className = stackTraceElement.getClassName();
            t.e.d(className, "getClassName(...)");
            if (y.r.i(className, str, false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(Throwable th, boolean z, String str) {
        boolean z2;
        boolean z3;
        boolean z4;
        String message;
        if (!z) {
            ArrayList arrayListA = a(th);
            ArrayList arrayList = new ArrayList();
            int size = arrayListA.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListA.get(i2);
                i2++;
                StackTraceElement[] stackTrace = ((Throwable) obj).getStackTrace();
                t.e.d(stackTrace, "getStackTrace(...)");
                List listAsList = Arrays.asList(stackTrace);
                t.e.d(listAsList, "asList(...)");
                j.r.L(arrayList, listAsList);
            }
            if (!arrayListA.isEmpty()) {
                int size2 = arrayListA.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size2) {
                        Object obj2 = arrayListA.get(i3);
                        i3++;
                        if (((Throwable) obj2) instanceof SecurityException) {
                            if (arrayList.isEmpty()) {
                                break;
                            }
                            int size3 = arrayList.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 < size3) {
                                    Object obj3 = arrayList.get(i4);
                                    i4++;
                                    if (c((StackTraceElement) obj3)) {
                                        z2 = true;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    z2 = false;
                    break;
                }
            } else {
                z2 = false;
                break;
            }
            if (!arrayListA.isEmpty()) {
                int size4 = arrayListA.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size4) {
                        Object obj4 = arrayListA.get(i5);
                        i5++;
                        if (((Throwable) obj4) instanceof Exception) {
                            if (arrayList.isEmpty()) {
                                break;
                            }
                            int size5 = arrayList.size();
                            int i6 = 0;
                            loop4: while (true) {
                                if (i6 < size5) {
                                    Object obj5 = arrayList.get(i6);
                                    i6++;
                                    StackTraceElement stackTraceElement = (StackTraceElement) obj5;
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 < 2) {
                                            String str2 = f237b[i7];
                                            String className = stackTraceElement.getClassName();
                                            t.e.d(className, "getClassName(...)");
                                            if (y.r.i(className, str2, false)) {
                                                z3 = true;
                                                break;
                                            }
                                            i7++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    z3 = false;
                    break;
                }
            } else {
                z3 = false;
                break;
            }
            if (t.e.a(str, "UnityMain") || arrayListA.isEmpty()) {
                z4 = false;
            } else {
                int size6 = arrayListA.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size6) {
                        Object obj6 = arrayListA.get(i8);
                        i8++;
                        Throwable th2 = (Throwable) obj6;
                        if ((th2 instanceof SecurityException) && (message = th2.getMessage()) != null && (y.i.j(message, "com.innersloth.spacemafia", false) || (y.i.j(message, "getPackagesForUid", false) && y.i.j(message, "to access user", false)))) {
                            z4 = true;
                        }
                    } else {
                        z4 = false;
                    }
                }
            }
            if (z2 || z3 || z4) {
                return true;
            }
        }
        return false;
    }
}
