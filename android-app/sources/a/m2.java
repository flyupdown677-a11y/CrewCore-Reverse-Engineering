package a;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final class m2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f293b = j.l.F("net.dot.android.crypto.DotnetProxyTrustManager", "net.dot.android.crypto.DotnetX509KeyManager", "net.dot.android.crypto.PalPbkdf2");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f294c = j.l.F("libmain.so", "libunity.so", "libil2cpp.so", "libEOSSDK.so", "libc++_shared.so");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f295d = j.l.F("libsentry.so", "libsentry-android.so", "lib_burst_generated.so");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f296a;

    public m2(Context context) {
        this.f296a = context;
    }

    public static String a(ClassLoader classLoader, List list) {
        try {
            Method declaredMethod = Class.forName("dalvik.system.BaseDexClassLoader").getDeclaredMethod("addDexPath", String.class);
            declaredMethod.setAccessible(true);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                declaredMethod.invoke(classLoader, ((File) it.next()).getAbsolutePath());
            }
            return "addDexPath";
        } catch (Throwable th) {
            Log.w("CrewCore.GameEnv", "BaseDexClassLoader.addDexPath(String) is not reachable", th);
            try {
                Object objE = e(classLoader);
                if (objE == null) {
                    return null;
                }
                Method declaredMethod2 = objE.getClass().getDeclaredMethod("addDexPath", String.class, File.class);
                declaredMethod2.setAccessible(true);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    declaredMethod2.invoke(objE, ((File) it2.next()).getAbsolutePath(), null);
                }
                return "pathList.addDexPath";
            } catch (Throwable th2) {
                Log.w("CrewCore.GameEnv", "DexPathList.addDexPath is not reachable", th2);
                return null;
            }
        }
    }

    public static LinkedHashMap c(i2 i2Var) throws IllegalAccessException, IOException, InvocationTargetException {
        ArrayList arrayListV = j.k.V(f294c, f295d);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayListV2 = j.k.V(b.b.q(i2Var.f209a), i2Var.f210b);
        ArrayList arrayList = new ArrayList();
        int size = arrayListV2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListV2.get(i2);
            i2++;
            if (((File) obj).isFile()) {
                arrayList.add(obj);
            }
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            ZipFile zipFile = new ZipFile((File) obj2);
            try {
                int size3 = arrayListV.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj3 = arrayListV.get(i4);
                    i4++;
                    String str = (String) obj3;
                    if (!linkedHashMap.containsKey(str)) {
                        ZipEntry entry = zipFile.getEntry("lib/arm64-v8a/" + str);
                        if (entry != null && entry.getSize() >= 0) {
                            linkedHashMap.put(str, Long.valueOf(entry.getSize()));
                        }
                    }
                }
                zipFile.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.b.f(zipFile, th);
                    throw th2;
                }
            }
        }
        return linkedHashMap;
    }

    public static boolean d(File file, LinkedHashMap linkedHashMap) {
        if (!file.isDirectory()) {
            return false;
        }
        if (linkedHashMap.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            long jLongValue = ((Number) entry.getValue()).longValue();
            File file2 = new File(file, str);
            if (!file2.isFile() || file2.length() != jLongValue) {
                return false;
            }
        }
        return true;
    }

    public static Object e(ClassLoader classLoader) {
        try {
            Field declaredField = Class.forName("dalvik.system.BaseDexClassLoader").getDeclaredField("pathList");
            declaredField.setAccessible(true);
            return declaredField.get(classLoader);
        } catch (Throwable th) {
            Log.w("CrewCore.GameEnv", "BaseDexClassLoader.pathList is not reachable", th);
            return null;
        }
    }

    public static void f(File file, LinkedHashMap linkedHashMap) {
        Object dVar;
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            File file2 = new File(file, (String) it.next());
            if (file2.isFile()) {
                try {
                    dVar = Boolean.valueOf(file2.setWritable(false, false));
                } catch (Throwable th) {
                    dVar = new i.d(th);
                }
                Throwable thA = i.e.a(dVar);
                if (thA != null) {
                    Log.w("CrewCore.GameEnv", "could not clear the write bit on a staged library", thA);
                }
            }
        }
    }

    public final String b(File file) {
        File file2 = new File(file, "libSystem.Security.Cryptography.Native.Android.dex");
        File file3 = new File(file, "libSystem.Security.Cryptography.Native.Android.so");
        if (!file2.isFile()) {
            return "crypto:no-dex";
        }
        if (!file3.isFile()) {
            return "crypto:no-so";
        }
        if (file2.canWrite() && !file2.setWritable(false, false)) {
            return "crypto:dex-readonly-failed";
        }
        if (file2.canWrite()) {
            return "crypto:dex-writable";
        }
        ClassLoader classLoader = this.f296a.getClassLoader();
        t.e.b(classLoader);
        String strA = a(classLoader, b.b.q(file2));
        if (strA == null) {
            return "crypto:app-namespace-failed:dex";
        }
        for (String str : f293b) {
            try {
                Class.forName(str, false, classLoader);
            } catch (Throwable th) {
                Log.w("CrewCore.GameEnv", "crypto support class is not loadable: " + str, th);
                return "crypto:class-missing";
            }
        }
        try {
            System.load(file3.getAbsolutePath());
            return "crypto:ready:dex=" + strA;
        } catch (Throwable th2) {
            Log.w("CrewCore.GameEnv", "System.load of the runtime crypto library failed", th2);
            return "crypto:load-failed";
        }
    }

    public final File g(i2 i2Var) {
        File file = new File(this.f296a.getFilesDir(), "game-libs");
        try {
            LinkedHashMap linkedHashMapC = c(i2Var);
            if (!linkedHashMapC.keySet().containsAll(f294c)) {
                Log.w("CrewCore.GameEnv", "the installed game does not ship every required arm64 library");
                return null;
            }
            if (d(file, linkedHashMapC)) {
                f(file, linkedHashMapC);
                return file;
            }
            p.j.D(file);
            if (!file.mkdirs()) {
                return null;
            }
            ArrayList arrayListV = j.k.V(b.b.q(i2Var.f209a), i2Var.f210b);
            ArrayList arrayList = new ArrayList();
            int size = arrayListV.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayListV.get(i3);
                i3++;
                if (((File) obj).isFile()) {
                    arrayList.add(obj);
                }
            }
            int size2 = arrayList.size();
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                ZipFile zipFile = new ZipFile((File) obj2);
                try {
                    for (Map.Entry entry : linkedHashMapC.entrySet()) {
                        String str = (String) entry.getKey();
                        long jLongValue = ((Number) entry.getValue()).longValue();
                        File file2 = new File(file, str);
                        if (!file2.isFile() || file2.length() != jLongValue) {
                            ZipEntry entry2 = zipFile.getEntry("lib/arm64-v8a/" + str);
                            if (entry2 != null) {
                                InputStream inputStream = zipFile.getInputStream(entry2);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    try {
                                        t.e.b(inputStream);
                                        b.b.m(inputStream, fileOutputStream);
                                        fileOutputStream.close();
                                        inputStream.close();
                                        if (file2.length() != jLongValue) {
                                            file2.delete();
                                            zipFile.close();
                                            return null;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            b.b.f(fileOutputStream, th);
                                            throw th2;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        b.b.f(inputStream, th3);
                                        throw th4;
                                    }
                                }
                            }
                        }
                    }
                    zipFile.close();
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        b.b.f(zipFile, th5);
                        throw th6;
                    }
                }
            }
            if (d(file, linkedHashMapC)) {
                f(file, linkedHashMapC);
                return file;
            }
            p.j.D(file);
            return null;
        } catch (Exception e2) {
            Log.w("CrewCore.GameEnv", "staging game libraries failed", e2);
            return null;
        }
    }
}
