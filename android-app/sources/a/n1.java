package a;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.StatFs;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.inputmethod.InputMethodManager;
import dev.crewcore.v3.GameHostActivity;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f309a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f310b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Boolean f311c;

    public static boolean A(String str) {
        List list = t5.f470b;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((y.g) it.next()).a(str)) {
                return true;
            }
        }
        return false;
    }

    public static a3 B(Context context, String str) {
        Object dVar;
        Object dVar2;
        t.e.e(str, "packageName");
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 134217728);
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo == null) {
                dVar = null;
            } else {
                k.c cVar = new k.c(10);
                cVar.add(new File(applicationInfo.sourceDir));
                String[] strArr = applicationInfo.splitSourceDirs;
                boolean z = false;
                if (strArr != null) {
                    for (String str2 : strArr) {
                        cVar.add(new File(str2));
                    }
                }
                k.c cVarC = b.b.c(cVar);
                ArrayList arrayList = new ArrayList();
                ListIterator listIterator = cVarC.listIterator(0);
                while (true) {
                    k.a aVar = (k.a) listIterator;
                    if (!aVar.hasNext()) {
                        break;
                    }
                    Object next = aVar.next();
                    if (((File) next).isFile()) {
                        arrayList.add(next);
                    }
                }
                List<File> listW = j.k.W(arrayList, new l2(2));
                if (!listW.isEmpty()) {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    int i2 = 0;
                    int i3 = 0;
                    long j2 = 0;
                    for (File file : listW) {
                        if (file.length() > 67108864) {
                            i2++;
                            long length = j2 + file.length();
                            byte[] bytes = ("skipped:" + file.getName() + ":" + file.length() + "\n").getBytes(y.a.f1571a);
                            t.e.d(bytes, "getBytes(...)");
                            messageDigest.update(bytes);
                            j2 = length;
                            z = false;
                        } else {
                            String name = file.getName();
                            StringBuilder sb = new StringBuilder();
                            PackageInfo packageInfo2 = packageInfo;
                            sb.append("file:");
                            sb.append(name);
                            sb.append("\n");
                            byte[] bytes2 = sb.toString().getBytes(y.a.f1571a);
                            t.e.d(bytes2, "getBytes(...)");
                            messageDigest.update(bytes2);
                            FileInputStream fileInputStream = new FileInputStream(file);
                            try {
                                byte[] bArr = new byte[65536];
                                while (true) {
                                    int i4 = fileInputStream.read(bArr);
                                    if (i4 <= 0) {
                                        break;
                                    }
                                    messageDigest.update(bArr, 0, i4);
                                    dVar = new i.d(th);
                                }
                                fileInputStream.close();
                                i3++;
                                z = false;
                                packageInfo = packageInfo2;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    b.b.f(fileInputStream, th);
                                    throw th2;
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    String strB = i6.b(packageInfo);
                    if (strB != null) {
                        Iterator it = listW.iterator();
                        long length2 = 0;
                        while (it.hasNext()) {
                            length2 += ((File) it.next()).length();
                        }
                        List list = d6.f92a;
                        String strA = d6.a(applicationInfo.sourceDir, f.e.f868b);
                        byte[] bArrDigest = messageDigest.digest();
                        t.e.d(bArrDigest, "digest(...)");
                        String strP = p(j.i.I(bArrDigest, new o(6)));
                        String strP2 = p(strB);
                        try {
                            dVar2 = packageManager.getInstallerPackageName(str);
                        } catch (Throwable th3) {
                            dVar2 = new i.d(th3);
                        }
                        if (dVar2 instanceof i.d) {
                            dVar2 = null;
                        }
                        String str3 = (String) dVar2;
                        if (str3 == null) {
                            str3 = "unknown";
                        }
                        dVar = new a3(str, strA, strP, strP2, i3, i2, j2, length2, str3, length2 >= 20971520 ? true : z2);
                    }
                }
                dVar = null;
            }
        } catch (Throwable th4) {
            dVar = new i.d(th4);
        }
        return (a3) (dVar instanceof i.d ? null : dVar);
    }

    public static void C(StringBuilder sb, String str, String str2) {
        sb.append('\"');
        sb.append(str);
        sb.append("\":");
        sb.append('\"');
        int length = str2.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str2.charAt(i2);
            if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt == '\\') {
                sb.append("\\\\");
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\t') {
                sb.append("\\t");
            } else if (cCharAt < ' ' || cCharAt >= 127) {
                sb.append("\\u");
                sb.append(String.format("%04x", Arrays.copyOf(new Object[]{Integer.valueOf(cCharAt)}, 1)));
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    public static a6 D(Activity activity) {
        int i2;
        int iHeight;
        int iWidth;
        float refreshRate;
        float refreshRate2;
        WindowMetrics maximumWindowMetrics;
        int i3 = 0;
        if (Build.VERSION.SDK_INT >= 30) {
            Float fValueOf = null;
            try {
                WindowManager windowManager = (WindowManager) activity.getSystemService(WindowManager.class);
                Rect bounds = (windowManager == null || (maximumWindowMetrics = windowManager.getMaximumWindowMetrics()) == null) ? null : maximumWindowMetrics.getBounds();
                if (bounds != null) {
                    iWidth = bounds.width();
                    try {
                        iHeight = bounds.height();
                    } catch (Throwable unused) {
                        iHeight = 0;
                    }
                } else {
                    iHeight = 0;
                    iWidth = 0;
                }
            } catch (Throwable unused2) {
                iWidth = 0;
            }
            try {
                Display display = activity.getDisplay();
                if (display != null) {
                    refreshRate2 = display.getRefreshRate();
                    try {
                        Display.Mode[] supportedModes = display.getSupportedModes();
                        if (supportedModes == null) {
                            refreshRate = refreshRate2;
                        } else {
                            if (supportedModes.length != 0) {
                                float refreshRate3 = supportedModes[0].getRefreshRate();
                                int i4 = 1;
                                int length = supportedModes.length - 1;
                                if (1 <= length) {
                                    while (true) {
                                        refreshRate3 = Math.max(refreshRate3, supportedModes[i4].getRefreshRate());
                                        if (i4 == length) {
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                                fValueOf = Float.valueOf(refreshRate3);
                            }
                            if (fValueOf != null) {
                                refreshRate = fValueOf.floatValue();
                            } else {
                                refreshRate = refreshRate2;
                            }
                        }
                    } catch (Throwable unused3) {
                        refreshRate = 0.0f;
                    }
                } else {
                    refreshRate = 0.0f;
                    refreshRate2 = 0.0f;
                }
            } catch (Throwable unused4) {
                refreshRate2 = 0.0f;
            }
        } else {
            try {
                Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                iWidth = point.x;
                try {
                    i3 = point.y;
                    refreshRate = defaultDisplay.getRefreshRate();
                    refreshRate2 = refreshRate;
                    iHeight = i3;
                } catch (Throwable unused5) {
                    i2 = i3;
                    i3 = iWidth;
                    iHeight = i2;
                    iWidth = i3;
                    refreshRate = 0.0f;
                    refreshRate2 = 0.0f;
                }
            } catch (Throwable unused6) {
                i2 = 0;
            }
        }
        if (iHeight <= iWidth) {
            int i5 = iWidth;
            iWidth = iHeight;
            iHeight = i5;
        }
        if (refreshRate <= 0.0f) {
            refreshRate = refreshRate2;
        }
        return new a6(iHeight, iWidth, refreshRate2, refreshRate);
    }

    public static d1 E(String str) {
        String string;
        if (str == null || (string = y.i.L(str).toString()) == null || !d1.f81b.d(string)) {
            return null;
        }
        return new d1(string);
    }

    public static v6 F(String str) {
        Object dVar;
        try {
            dVar = new JSONObject(str);
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = null;
        }
        JSONObject jSONObject = (JSONObject) dVar;
        if (jSONObject == null) {
            return new r6("json");
        }
        if (!t.e.a(jSONObject.optString("status"), "success")) {
            return new r6("status");
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("keys");
        if (jSONArrayOptJSONArray == null) {
            return new s6(j.t.f1483a);
        }
        ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
        int length = jSONArrayOptJSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("key");
                t.e.b(strOptString);
                if (strOptString.length() != 0) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("keyType", "");
                    t.e.d(strOptString2, "optString(...)");
                    arrayList.add(new q6(strOptString, strOptString2, jSONObjectOptJSONObject.optBoolean("isPremium", false), jSONObjectOptJSONObject.optLong("expiresAt", 0L), jSONObjectOptJSONObject.optBoolean("isActive", false), jSONObjectOptJSONObject.optBoolean("isExpired", false), jSONObjectOptJSONObject.optBoolean("isRevoked", false)));
                }
            }
        }
        return new s6(arrayList);
    }

    public static s3 G(final Context context, g6 g6Var, File file) {
        Object dVar;
        Object dVar2;
        u3 u3VarM = M(file);
        try {
            dVar = n(context);
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        File file2 = null;
        if (dVar instanceof i.d) {
            dVar = null;
        }
        n3 n3Var = (n3) dVar;
        File file3 = new File(context.getFilesDir(), "interop-generated");
        String str = g6Var.f178m;
        final int i2 = 0;
        s.a aVar = new s.a() { // from class: a.m3
            @Override // s.a
            public final Object a() throws IllegalAccessException, NoSuchAlgorithmException, IOException, InvocationTargetException {
                Object dVar3;
                switch (i2) {
                    case 0:
                        ArrayList arrayListD = new x6(context).d();
                        if (arrayListD != null) {
                            ArrayList arrayList = new ArrayList();
                            int size = arrayListD.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayListD.get(i3);
                                i3++;
                                f.c cVar = (f.c) obj;
                                if (y.r.i(cVar.f849a, "interopgen/", false) || y.r.i(cVar.f849a, "BepInEx/unity-libs/", false)) {
                                    arrayList.add(obj);
                                }
                            }
                            String strS = j.k.S(j.k.W(arrayList, new l2(3)), "\n", new o(12), 30);
                            if (strS.length() != 0) {
                                byte[] bytes = strS.getBytes(y.a.f1571a);
                                t.e.d(bytes, "getBytes(...)");
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                try {
                                    byte[] bArr = new byte[65536];
                                    while (true) {
                                        int i4 = byteArrayInputStream.read(bArr);
                                        if (i4 < 0) {
                                            byteArrayInputStream.close();
                                            byte[] bArrDigest = messageDigest.digest();
                                            t.e.d(bArrDigest, "digest(...)");
                                            return j.i.I(bArrDigest, new o(14));
                                        }
                                        messageDigest.update(bArr, 0, i4);
                                    }
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        b.b.f(byteArrayInputStream, th2);
                                        throw th3;
                                    }
                                }
                            }
                        }
                        return null;
                    default:
                        try {
                            Object systemService = context.getSystemService("activity");
                            t.e.c(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                            dVar3 = Long.valueOf(memoryInfo.totalMem);
                            break;
                        } catch (Throwable th4) {
                            dVar3 = new i.d(th4);
                        }
                        if (dVar3 instanceof i.d) {
                            dVar3 = -1L;
                        }
                        return Long.valueOf(((Number) dVar3).longValue());
                }
            }
        };
        final int i3 = 1;
        s.a aVar2 = new s.a() { // from class: a.m3
            @Override // s.a
            public final Object a() throws IllegalAccessException, NoSuchAlgorithmException, IOException, InvocationTargetException {
                Object dVar3;
                switch (i3) {
                    case 0:
                        ArrayList arrayListD = new x6(context).d();
                        if (arrayListD != null) {
                            ArrayList arrayList = new ArrayList();
                            int size = arrayListD.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayListD.get(i4);
                                i4++;
                                f.c cVar = (f.c) obj;
                                if (y.r.i(cVar.f849a, "interopgen/", false) || y.r.i(cVar.f849a, "BepInEx/unity-libs/", false)) {
                                    arrayList.add(obj);
                                }
                            }
                            String strS = j.k.S(j.k.W(arrayList, new l2(3)), "\n", new o(12), 30);
                            if (strS.length() != 0) {
                                byte[] bytes = strS.getBytes(y.a.f1571a);
                                t.e.d(bytes, "getBytes(...)");
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                try {
                                    byte[] bArr = new byte[65536];
                                    while (true) {
                                        int i5 = byteArrayInputStream.read(bArr);
                                        if (i5 < 0) {
                                            byteArrayInputStream.close();
                                            byte[] bArrDigest = messageDigest.digest();
                                            t.e.d(bArrDigest, "digest(...)");
                                            return j.i.I(bArrDigest, new o(14));
                                        }
                                        messageDigest.update(bArr, 0, i5);
                                    }
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        b.b.f(byteArrayInputStream, th2);
                                        throw th3;
                                    }
                                }
                            }
                        }
                        return null;
                    default:
                        try {
                            Object systemService = context.getSystemService("activity");
                            t.e.c(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                            dVar3 = Long.valueOf(memoryInfo.totalMem);
                            break;
                        } catch (Throwable th4) {
                            dVar3 = new i.d(th4);
                        }
                        if (dVar3 instanceof i.d) {
                            dVar3 = -1L;
                        }
                        return Long.valueOf(((Number) dVar3).longValue());
                }
            }
        };
        r3 r3Var = r3.f414b;
        if (u3VarM == null || n3Var == null) {
            return r3Var;
        }
        String str2 = n3Var.f313b;
        String str3 = n3Var.f312a;
        if (t.e.a(str3, u3VarM.f483d) && t.e.a(str2, u3VarM.f484e)) {
            return r3.f413a;
        }
        if (str != null && !str.equals(u3VarM.f482c)) {
            return new p3(t3.f452a, null);
        }
        String str4 = (String) aVar.a();
        if (str4 == null) {
            return r3Var;
        }
        String str5 = y.i.K(16, str3) + "-" + y.i.K(16, str2) + "-" + y.i.K(12, str4);
        t.e.e(str5, "key");
        File file4 = new File(file3, str5);
        if (new File(file4, "interop-complete.json").isFile() && new File(file4, "Assembly-CSharp.dll").isFile()) {
            file2 = file4;
        }
        if (file2 != null) {
            return new q3(file2);
        }
        if (context.getSharedPreferences("crewcore.v3.interop", 0).getBoolean("failed:".concat(str5), false)) {
            return new p3(t3.f455d, str5);
        }
        long jLongValue = ((Number) aVar2.a()).longValue();
        if (1 <= jLongValue && jLongValue < 1677721600) {
            return new p3(t3.f453b, str5);
        }
        try {
            dVar2 = Long.valueOf(new StatFs(context.getFilesDir().getPath()).getAvailableBytes());
        } catch (Throwable th2) {
            dVar2 = new i.d(th2);
        }
        if (dVar2 instanceof i.d) {
            dVar2 = -1L;
        }
        long jLongValue2 = ((Number) dVar2).longValue();
        return (0 > jLongValue2 || jLongValue2 >= 419430400) ? new o3(str5) : new p3(t3.f454c, str5);
    }

    public static void H(File file, File file2, String str) {
        Object dVar;
        Object dVar2;
        SecureRandom secureRandom = new SecureRandom();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        synchronized (f309a) {
            try {
                f1 f1Var = new f1(file, file2);
                try {
                    dVar = Boolean.valueOf(new File(file, "crewcore_device.id").isFile());
                } catch (Throwable th) {
                    dVar = new i.d(th);
                }
                Object obj = Boolean.FALSE;
                if (dVar instanceof i.d) {
                    dVar = obj;
                }
                boolean zBooleanValue = ((Boolean) dVar).booleanValue();
                synchronized (f309a) {
                    f1Var.a(str, secureRandom);
                }
                if (!zBooleanValue) {
                    try {
                        dVar2 = Boolean.valueOf(new File(f1Var.f118a, "crewcore_device.id").isFile());
                    } catch (Throwable th2) {
                        dVar2 = new i.d(th2);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (dVar2 instanceof i.d) {
                        dVar2 = obj2;
                    }
                    if (((Boolean) dVar2).booleanValue()) {
                        n0.f305a.b(file, "discord-link:device-id-restored");
                    }
                }
                if (f1Var.c(jCurrentTimeMillis)) {
                    n0.f305a.b(file, "discord-link:swept-expired-handoff");
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public static String I(Object obj) {
        return obj != null ? "present" : "absent";
    }

    public static String J(int i2, SecureRandom secureRandom) {
        byte[] bArr = new byte[i2];
        secureRandom.nextBytes(bArr);
        StringBuilder sb = new StringBuilder(i2 * 2);
        for (int i3 = 0; i3 < i2; i3++) {
            byte b2 = bArr[i3];
            sb.append("0123456789abcdef".charAt((b2 & 255) >>> 4));
            sb.append("0123456789abcdef".charAt(b2 & 15));
        }
        String string = sb.toString();
        t.e.d(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Failed to calculate best type for var: r14v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v2 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v2 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v3 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v2 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static a.r0 K(android.content.Context r29) {
        /*
            Method dump skipped, instruction units count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a.n1.K(android.content.Context):a.r0");
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    public static r1 L(byte[] bArr) {
        r1 r1Var;
        Object objC;
        boolean z;
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        try {
            Charset charset = StandardCharsets.UTF_8;
            t.e.d(charset, "UTF_8");
            String str = new String(bArr, charset);
            g2 g2Var = new g2(str);
            g2Var.b();
            if (g2Var.d('{')) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                g2Var.b();
                if (!g2Var.d('}')) {
                    do {
                        g2Var.b();
                        String strC = g2Var.c();
                        if (strC != null) {
                            g2Var.b();
                            if (g2Var.d(':')) {
                                g2Var.b();
                                if (g2Var.f148b < str.length()) {
                                    char cCharAt4 = str.charAt(g2Var.f148b);
                                    if (cCharAt4 == '\"') {
                                        objC = g2Var.c();
                                    } else {
                                        Object obj = i.h.f1461a;
                                        if (cCharAt4 == 't') {
                                            if (g2Var.a("true")) {
                                                objC = obj;
                                            } else {
                                                objC = null;
                                            }
                                        } else if (cCharAt4 == 'f') {
                                            if (g2Var.a("false")) {
                                                objC = obj;
                                            } else {
                                                objC = null;
                                            }
                                        } else if (cCharAt4 == 'n') {
                                            if (g2Var.a("null")) {
                                                objC = obj;
                                            } else {
                                                objC = null;
                                            }
                                        } else if (cCharAt4 == '-' || ('0' <= cCharAt4 && cCharAt4 < ':')) {
                                            int i2 = g2Var.f148b;
                                            if (i2 < str.length() && str.charAt(g2Var.f148b) == '-') {
                                                g2Var.f148b++;
                                            }
                                            int i3 = g2Var.f148b;
                                            while (true) {
                                                r1Var = null;
                                                if (g2Var.f148b >= str.length() || '0' > (cCharAt3 = str.charAt(g2Var.f148b)) || cCharAt3 >= ':') {
                                                    break;
                                                }
                                                g2Var.f148b++;
                                            }
                                            int i4 = g2Var.f148b;
                                            if (i4 != i3) {
                                                if (i4 >= str.length() || str.charAt(g2Var.f148b) != '.') {
                                                    z = true;
                                                } else {
                                                    int i5 = g2Var.f148b + 1;
                                                    g2Var.f148b = i5;
                                                    while (g2Var.f148b < str.length() && '0' <= (cCharAt2 = str.charAt(g2Var.f148b)) && cCharAt2 < ':') {
                                                        g2Var.f148b++;
                                                    }
                                                    if (g2Var.f148b == i5) {
                                                        objC = null;
                                                    } else {
                                                        z = false;
                                                    }
                                                }
                                                if (g2Var.f148b < str.length() && (str.charAt(g2Var.f148b) == 'e' || str.charAt(g2Var.f148b) == 'E')) {
                                                    int i6 = g2Var.f148b + 1;
                                                    g2Var.f148b = i6;
                                                    if (i6 < str.length() && (str.charAt(g2Var.f148b) == '+' || str.charAt(g2Var.f148b) == '-')) {
                                                        g2Var.f148b++;
                                                    }
                                                    int i7 = g2Var.f148b;
                                                    while (g2Var.f148b < str.length() && '0' <= (cCharAt = str.charAt(g2Var.f148b)) && cCharAt < ':') {
                                                        g2Var.f148b++;
                                                    }
                                                    if (g2Var.f148b == i7) {
                                                        objC = null;
                                                    } else {
                                                        z = false;
                                                    }
                                                }
                                                if (z) {
                                                    String strSubstring = str.substring(i2, g2Var.f148b);
                                                    t.e.d(strSubstring, "substring(...)");
                                                    objC = y.q.c(strSubstring);
                                                    if (objC == null) {
                                                        objC = obj;
                                                    }
                                                } else {
                                                    objC = obj;
                                                }
                                            } else {
                                                objC = null;
                                            }
                                        } else {
                                            if (cCharAt4 == '{' || cCharAt4 == '[') {
                                                int i8 = 0;
                                                while (true) {
                                                    if (g2Var.f148b < str.length()) {
                                                        char cCharAt5 = str.charAt(g2Var.f148b);
                                                        if (cCharAt5 != '\"') {
                                                            if (cCharAt5 != '[') {
                                                                if (cCharAt5 != ']') {
                                                                    if (cCharAt5 != '{') {
                                                                        if (cCharAt5 != '}') {
                                                                            g2Var.f148b++;
                                                                        }
                                                                    }
                                                                }
                                                                i8--;
                                                                g2Var.f148b++;
                                                                if (i8 == 0) {
                                                                    objC = obj;
                                                                } else if (i8 < 0) {
                                                                }
                                                            }
                                                            i8++;
                                                            g2Var.f148b++;
                                                        } else if (g2Var.c() == null) {
                                                        }
                                                    }
                                                }
                                            }
                                            objC = null;
                                        }
                                    }
                                    r1Var = null;
                                } else {
                                    objC = null;
                                    r1Var = null;
                                }
                                if (objC == null || linkedHashMap.size() >= 64 || linkedHashMap.put(strC, objC) != null) {
                                    return r1Var;
                                }
                                g2Var.b();
                                if (!g2Var.d('}')) {
                                }
                            }
                        }
                    } while (g2Var.d(','));
                    return r1Var;
                }
                r1Var = null;
                g2Var.b();
                return g2Var.f148b >= str.length() ? new r1(1, linkedHashMap) : r1Var;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static u3 M(File file) {
        Object dVar;
        try {
            JSONObject jSONObject = new JSONObject(p.j.H(new File(file, "BepInEx/interop/interop-inputs.json"), y.a.f1571a));
            String string = jSONObject.getString("versionName");
            t.e.d(string, "getString(...)");
            String string2 = jSONObject.getString("versionCode");
            t.e.d(string2, "getString(...)");
            String string3 = jSONObject.getString("unityVersion");
            t.e.d(string3, "getString(...)");
            String string4 = jSONObject.getString("libil2cpp");
            t.e.d(string4, "getString(...)");
            Locale locale = Locale.ROOT;
            String lowerCase = string4.toLowerCase(locale);
            t.e.d(lowerCase, "toLowerCase(...)");
            String string5 = jSONObject.getString("globalMetadata");
            t.e.d(string5, "getString(...)");
            String lowerCase2 = string5.toLowerCase(locale);
            t.e.d(lowerCase2, "toLowerCase(...)");
            dVar = new u3(string, string2, string3, lowerCase, lowerCase2);
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = null;
        }
        return (u3) dVar;
    }

    public static String N(int i2) {
        switch (i2) {
            case 0:
                return "unknown";
            case 1:
                return "exit-self";
            case 2:
                return "signalled";
            case 3:
                return "low-memory";
            case 4:
                return "crash-managed";
            case 5:
                return "crash-native";
            case 6:
                return "anr";
            case 7:
                return "initialisation-failure";
            case 8:
                return "permission-change";
            case 9:
                return "excessive-resource-usage";
            case 10:
                return "user-requested";
            case 11:
                return "user-stopped";
            case 12:
                return "dependency-died";
            case 13:
                return "other";
            default:
                return "reason-" + i2;
        }
    }

    public static List O(Context context) {
        t.e.e(context, "context");
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
                if (activityManager != null) {
                    List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 5);
                    t.e.d(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
                    ArrayList arrayList = new ArrayList(j.m.K(historicalProcessExitReasons));
                    Iterator it = historicalProcessExitReasons.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(n2.d(it.next()).getPid()));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (((Number) obj).intValue() > 0) {
                            arrayList2.add(obj);
                        }
                    }
                    return arrayList2;
                }
            } catch (Throwable unused) {
            }
        }
        return j.t.f1483a;
    }

    public static void P(Context context, File file, String str, String str2) {
        Object dVar;
        t.e.e(file, "workspaceDir");
        t.e.e(str, "packageName");
        try {
            a3 a3VarB = B(context, str);
            synchronized (f310b) {
                X(file, str2, a3VarB);
            }
            dVar = i.h.f1461a;
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        Throwable thA = i.e.a(dVar);
        if (thA != null) {
            n0.f305a.b(file, "game-integrity:" + str2 + ":failed:" + thA.getClass().getSimpleName());
        }
    }

    public static b6 Q(Activity activity) {
        Object dVar;
        Object obj = b6.f55a;
        try {
            String string = activity.getSharedPreferences("crewcore.v3.prefs", 0).getString("quality.render", null);
            if (string != null) {
                int iHashCode = string.hashCode();
                if (iHashCode != -1924829944) {
                    dVar = (iHashCode == -1052618729 && string.equals("native")) ? b6.f57c : obj;
                } else if (string.equals("balanced")) {
                    dVar = b6.f56b;
                }
            }
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (!(dVar instanceof i.d)) {
            obj = dVar;
        }
        return (b6) obj;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0114  */
    /* JADX WARN: Code duplicated, block: B:63:0x011b  */
    /* JADX WARN: Code duplicated, block: B:64:0x012c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0150  */
    /* JADX WARN: Code duplicated, block: B:71:0x015d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0163  */
    /* JADX WARN: Code duplicated, block: B:78:0x0176  */
    /* JADX WARN: Code duplicated, block: B:81:0x0186  */
    /* JADX WARN: Code duplicated, block: B:84:0x0198  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d9  */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x012c, please report this as an issue */
    public static String R(ApplicationExitInfo applicationExitInfo) {
        Object dVar;
        Object dVar2;
        String str;
        StringBuilder sb;
        ArrayList arrayList;
        StringBuilder sb2;
        int i2;
        int size;
        String str2;
        int i3;
        String string;
        String str3;
        String strF;
        int i4;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(applicationExitInfo.getTimestamp())));
        sb3.append("  ");
        sb3.append(N(applicationExitInfo.getReason()));
        sb3.append("  status=");
        sb3.append(applicationExitInfo.getStatus());
        sb3.append("  importance=");
        sb3.append(u(applicationExitInfo.getImportance()));
        sb3.append("  pss=");
        sb3.append(applicationExitInfo.getPss());
        sb3.append("kB  process=");
        sb3.append(applicationExitInfo.getProcessName());
        sb3.append('\n');
        String description = applicationExitInfo.getDescription();
        if (description != null) {
            sb3.append("    description: ");
            sb3.append(description);
            sb3.append('\n');
        }
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                try {
                    byte[] bArrU = b.b.u(traceInputStream);
                    int length = bArrU.length;
                    byte[] bArr = bArrU;
                    if (length > 1048576) {
                        byte[] bArrCopyOf = Arrays.copyOf(bArrU, 1048576);
                        t.e.d(bArrCopyOf, "copyOf(...)");
                        bArr = bArrCopyOf;
                    }
                    traceInputStream.close();
                    dVar = bArr;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        b.b.f(traceInputStream, th);
                        throw th2;
                    }
                }
            } else {
                dVar = null;
            }
        } catch (Throwable th3) {
            dVar = new i.d(th3);
        }
        boolean z = dVar instanceof i.d;
        Object obj = dVar;
        if (z) {
            obj = null;
        }
        byte[] bArr2 = (byte[]) obj;
        if (bArr2 != null && bArr2.length != 0) {
            int length2 = bArr2.length;
            if (length2 > 512) {
                length2 = 512;
            }
            int i5 = 0;
            if (length2 == 0) {
                try {
                    dVar2 = o6.h(bArr2);
                } catch (Throwable th4) {
                    dVar2 = new i.d(th4);
                }
                str = (String) (dVar2 instanceof i.d ? null : dVar2);
                if (str != null) {
                    sb3.append("    ----- tombstone (");
                    sb3.append(bArr2.length);
                    sb3.append(" bytes, decoded) -----\n");
                    sb3.append(str);
                } else {
                    sb3.append("    ----- tombstone (");
                    sb3.append(bArr2.length);
                    sb3.append(" bytes; the structured decoder could not vouch for these bytes, so this is readable text in file order) -----\n");
                    y.g gVar = p6.f364a;
                    sb = new StringBuilder();
                    arrayList = new ArrayList(256);
                    sb2 = new StringBuilder();
                    for (byte b2 : bArr2) {
                        i4 = b2 & 255;
                        if (32 <= i4 || i4 >= 127) {
                            if (sb2.length() >= 6) {
                                arrayList.add(sb2.toString());
                            }
                            sb2.setLength(0);
                        } else {
                            sb2.append((char) i4);
                        }
                    }
                    if (sb2.length() >= 6) {
                        arrayList.add(sb2.toString());
                    }
                    size = arrayList.size();
                    str2 = "";
                    i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        str3 = (String) obj2;
                        if (i5 >= 220) {
                            sb.append("    ... truncated at 220 entries\n");
                            break;
                        }
                        if (p6.f364a.a(str3)) {
                            strF = p6.f365b.f(str3, new o(20));
                            if (strF.length() > 200) {
                                strF = y.i.K(200, strF).concat("...");
                            }
                            if (!t.e.a(strF, str2)) {
                                sb.append("    ");
                                sb.append(strF);
                                sb.append('\n');
                                i5++;
                                str2 = strF;
                            }
                        }
                    }
                    if (i5 == 0) {
                        string = "    (no readable text in the tombstone)\n";
                    } else {
                        string = sb.toString();
                        t.e.d(string, "toString(...)");
                    }
                    sb3.append(string);
                }
                sb3.append("    ----- end tombstone -----\n");
            } else {
                int i6 = 0;
                for (int i7 = 0; i7 < length2; i7++) {
                    int i8 = bArr2[i7] & 255;
                    if (i8 == 9 || i8 == 10 || i8 == 13 || (32 <= i8 && i8 < 127)) {
                        i6++;
                    }
                }
                if (i6 * 10 >= length2 * 9) {
                    sb3.append("    ----- trace -----\n");
                    sb3.append(y.i.M(new String(bArr2, y.a.f1571a)).toString());
                    sb3.append("\n    ----- end trace -----\n");
                } else {
                    dVar2 = o6.h(bArr2);
                    str = (String) (dVar2 instanceof i.d ? null : dVar2);
                    if (str != null) {
                        sb3.append("    ----- tombstone (");
                        sb3.append(bArr2.length);
                        sb3.append(" bytes, decoded) -----\n");
                        sb3.append(str);
                    } else {
                        sb3.append("    ----- tombstone (");
                        sb3.append(bArr2.length);
                        sb3.append(" bytes; the structured decoder could not vouch for these bytes, so this is readable text in file order) -----\n");
                        y.g gVar2 = p6.f364a;
                        sb = new StringBuilder();
                        arrayList = new ArrayList(256);
                        sb2 = new StringBuilder();
                        while (i2 < r9) {
                            i4 = b2 & 255;
                            if (32 <= i4) {
                                if (sb2.length() >= 6) {
                                    arrayList.add(sb2.toString());
                                }
                                sb2.setLength(0);
                            } else {
                                if (sb2.length() >= 6) {
                                    arrayList.add(sb2.toString());
                                }
                                sb2.setLength(0);
                            }
                        }
                        if (sb2.length() >= 6) {
                            arrayList.add(sb2.toString());
                        }
                        size = arrayList.size();
                        str2 = "";
                        i3 = 0;
                        while (i3 < size) {
                            Object obj3 = arrayList.get(i3);
                            i3++;
                            str3 = (String) obj3;
                            if (i5 >= 220) {
                                sb.append("    ... truncated at 220 entries\n");
                                break;
                            }
                            if (p6.f364a.a(str3)) {
                                strF = p6.f365b.f(str3, new o(20));
                                if (strF.length() > 200) {
                                    strF = y.i.K(200, strF).concat("...");
                                }
                                if (!t.e.a(strF, str2)) {
                                    sb.append("    ");
                                    sb.append(strF);
                                    sb.append('\n');
                                    i5++;
                                    str2 = strF;
                                }
                            }
                        }
                        if (i5 == 0) {
                            string = "    (no readable text in the tombstone)\n";
                        } else {
                            string = sb.toString();
                            t.e.d(string, "toString(...)");
                        }
                        sb3.append(string);
                    }
                    sb3.append("    ----- end tombstone -----\n");
                }
            }
        }
        String string2 = sb3.toString();
        t.e.d(string2, "toString(...)");
        return string2;
    }

    public static WindowInsets S(View view) {
        Object dVar;
        try {
            dVar = view.getRootWindowInsets();
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = null;
        }
        return (WindowInsets) dVar;
    }

    public static void T(File file, File file2) {
        File file3 = new File(new File(file, "BepInEx"), "interop-select.txt");
        if (file2 == null || !new File(file2, "interop-complete.json").isFile() || !new File(file2, "Assembly-CSharp.dll").isFile()) {
            file3.delete();
            return;
        }
        File parentFile = file3.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file4 = new File(file3.getParentFile(), "interop-select.txt.tmp");
        p.j.J(file4, file2.getAbsolutePath() + "\n", y.a.f1571a);
        if (file4.renameTo(file3)) {
            return;
        }
        file3.delete();
        file4.renameTo(file3);
    }

    public static String U(InputStream inputStream) throws IllegalAccessException, NoSuchAlgorithmException, IOException, InvocationTargetException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 < 0) {
                    inputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    t.e.d(bArrDigest, "digest(...)");
                    return j.i.I(bArrDigest, new o(14));
                }
                messageDigest.update(bArr, 0, i2);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.b.f(inputStream, th);
                throw th2;
            }
        }
    }

    public static String V(String str) {
        String str2 = null;
        if (str != null) {
            StringBuilder sb = new StringBuilder(str.length());
            int i2 = 0;
            int i3 = 0;
            while (i2 < str.length() && i3 < 64) {
                int iCodePointAt = str.codePointAt(i2);
                int iCharCount = Character.charCount(iCodePointAt);
                if ((8234 > iCodePointAt || iCodePointAt >= 8239) && ((8294 > iCodePointAt || iCodePointAt >= 8298) && iCodePointAt != 8207 && iCodePointAt != 8206 && iCodePointAt != 8232 && iCodePointAt != 8233)) {
                    sb.appendCodePoint(iCodePointAt);
                    i3++;
                }
                i2 += iCharCount;
            }
            String string = sb.toString();
            t.e.d(string, "toString(...)");
            String strJ = j(y.i.L(string).toString());
            if (strJ.length() > 0) {
                str2 = strJ;
            }
        }
        return k.c("<!doctype html><html lang=\"en\"><head><meta charset=\"utf-8\"><meta name=\"viewport\" content=\"width=device-width,initial-scale=1,viewport-fit=cover\"><meta name=\"color-scheme\" content=\"dark\"><meta name=\"theme-color\" content=\"#080B12\"><meta name=\"referrer\" content=\"no-referrer\"><title>Signed in - CrewCore</title><script>try{history.replaceState(null,'','/callback/complete');}catch(e){}</script><style>:root{--bg:#080B12;--card:#111821;--line:#253140;--ink:#F4F6FA;--dim:#AAB2C0;--mute:#798392;--ok:#4DCE72;--pri:#4D8CFF;--warn:#F2B84B;--pri-ink:#8FB4FF;color-scheme:only dark}*{box-sizing:border-box}html{font-size:100%}body{margin:0;background:var(--bg);color:var(--ink);font:1rem/1.5 system-ui,-apple-system,Roboto,'Segoe UI',sans-serif;min-height:100vh;min-height:100dvh;display:flex;align-items:center;justify-content:center;padding:calc(20px + env(safe-area-inset-top)) calc(16px + env(safe-area-inset-right)) calc(20px + env(safe-area-inset-bottom)) calc(16px + env(safe-area-inset-left))}.card{width:100%;max-width:26rem;background:var(--card);border:1px solid var(--line);border-radius:22px;padding:1rem;animation:rise .22s cubic-bezier(.2,0,0,1)}.brand{display:flex;align-items:center;gap:.6rem;color:var(--mute);font-size:.8rem;letter-spacing:.10em;text-transform:uppercase;font-weight:500}.mark{width:2.3em;height:2.3em;border-radius:.7em;display:grid;place-items:center;background:#4D8CFF29;color:var(--pri-ink);font-weight:600;font-size:.8rem;letter-spacing:0}.seal{width:3.6rem;height:3.6rem;border-radius:50%;display:grid;place-items:center;margin:1.25rem auto 0;background:#4DCE720F;border:1px solid #4DCE7257}.seal svg{width:1.75rem;height:1.75rem;stroke:var(--ok);stroke-width:2.6;fill:none;stroke-linecap:round;stroke-linejoin:round;stroke-dasharray:32;stroke-dashoffset:0;animation:draw .4s .1s backwards ease-out}.bad .seal{background:#F2B84B0F;border-color:#F2B84B57}.bad .seal svg{stroke:var(--warn);animation:none}h1{margin:.9rem 0 0;font-size:1.35rem;font-weight:600;text-align:center;letter-spacing:-.01em}.who{margin:.35rem 0 0;text-align:center;font-size:1.05rem;font-weight:600;color:var(--ink);overflow-wrap:anywhere}.next{margin:1.1rem 0 0;text-align:center;font-size:.95rem;color:var(--dim)}.next strong{color:var(--ink);font-weight:600}.foot{margin:1rem 0 0;text-align:center;font-size:.82rem;color:var(--dim)}.sr{position:absolute;width:1px;height:1px;margin:-1px;padding:0;overflow:hidden;clip-path:inset(50%);white-space:nowrap}@keyframes rise{from{opacity:0;transform:translateY(10px)}to{opacity:1;transform:none}}@keyframes draw{from{stroke-dashoffset:32}}@media(max-height:26rem){.card{padding:1rem 1.15rem}.seal{width:2.6rem;height:2.6rem;margin-top:.7rem}.seal svg{width:1.3rem;height:1.3rem}h1{margin-top:.55rem;font-size:1.2rem}.next{margin-top:.7rem}.foot{margin-top:.55rem}}@media(prefers-reduced-motion:reduce){*{animation:none!important}}</style></head><body><main class=\"card\"><div class=\"brand\"><span class=\"mark\" aria-hidden=\"true\">CC</span><span>CrewCore sign-in</span></div><div class=\"seal\"><svg viewBox=\"0 0 24 24\" aria-hidden=\"true\"><path d=\"M4 12.5l5.2 5.2L20 7\"/></svg></div><h1>You're signed in</h1>", str2 == null ? "" : k.c("<p class=\"who\"><span class=\"sr\">Signed in as </span><span dir=\"auto\">", str2, "</span></p>"), "<p class=\"next\">Now switch back to <strong>CrewCore</strong> and tap <strong>PLAY</strong>.</p><p class=\"foot\">This tab is finished - you can close it.</p></main></body></html>");
    }

    public static i.c W(b6 b6Var, a6 a6Var) {
        float f2;
        t.e.e(a6Var, "panel");
        int i2 = a6Var.f34b;
        int i3 = a6Var.f33a;
        if (b6Var != b6.f55a && i3 > 0 && i2 > 0) {
            int iOrdinal = b6Var.ordinal();
            if (iOrdinal == 0) {
                f2 = 0.0f;
            } else if (iOrdinal == 1) {
                f2 = 0.7f;
            } else {
                if (iOrdinal != 2) {
                    throw new i.b();
                }
                f2 = 1.0f;
            }
            int i4 = (((int) (i3 * f2)) / 2) * 2;
            int i5 = (((int) (i2 * f2)) / 2) * 2;
            if (i4 >= 320 && i5 >= 240) {
                return new i.c(Integer.valueOf(i4), Integer.valueOf(i5));
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    public static void X(File file, String str, a3 a3Var) {
        Object dVar;
        Object dVar2;
        int iO;
        int iO2;
        String strSubstring;
        String str2;
        try {
            File file2 = new File(file, "evidence/game-integrity.json");
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            String str3 = str.equals("before") ? "after" : "before";
            try {
                dVar2 = p.j.H(file2, y.a.f1571a);
            } catch (Throwable th) {
                dVar2 = new i.d(th);
            }
            if (dVar2 instanceof i.d) {
                dVar2 = null;
            }
            String str4 = (String) dVar2;
            if (str4 == null) {
                str4 = "";
            }
            boolean z = false;
            int iP = y.i.p(str4, "\"" + str3 + "\": {", 0, false, 6);
            if (iP >= 0 && (iO = y.i.o(str4, '{', iP, 4)) >= 0 && (iO2 = y.i.o(str4, '}', iO, 4)) >= 0) {
                strSubstring = str4.substring(iO, iO2 + 1);
                t.e.d(strSubstring, "substring(...)");
            } else {
                strSubstring = null;
            }
            boolean zJ = y.i.j(str4, "\"genuineGameConfirmed\": false", false);
            if (a3Var != null && a3Var.f28j && !zJ) {
                z = true;
            }
            StringBuilder sb = new StringBuilder("{\n  \"measuredBy\": \"CrewCore V3 loader\",\n  \"loaderGeneratedGameApk\": false,\n  \"loaderInstalledGameApk\": false,\n  \"genuineGameConfirmed\": ");
            sb.append(z);
            sb.append(",\n  \"note\": \"base plus every split under 64 MB, folded in name order; larger splits enter by name and size\",\n  \"");
            sb.append(str);
            sb.append("\": ");
            sb.append(y(a3Var));
            sb.append(strSubstring != null ? ",\n" : "\n");
            if (strSubstring != null) {
                sb.append("  \"");
                sb.append(str3);
                sb.append("\": ");
                sb.append(strSubstring);
                sb.append('\n');
            }
            sb.append("}\n");
            String string = sb.toString();
            t.e.d(string, "toString(...)");
            p.j.J(file2, string, y.a.f1571a);
            n0 n0Var = n0.f305a;
            if (a3Var != null) {
                str2 = "hashed=" + a3Var.f23e + ":skipped=" + a3Var.f24f;
                if (str2 == null) {
                    str2 = "unavailable";
                }
            } else {
                str2 = "unavailable";
            }
            n0Var.b(file, "game-integrity:" + str + ":" + str2);
            dVar = i.h.f1461a;
        } catch (Throwable th2) {
            dVar = new i.d(th2);
        }
        Throwable thA = i.e.a(dVar);
        if (thA != null) {
            n0.f305a.b(file, "game-integrity:" + str + ":failed:" + thA.getClass().getSimpleName());
        }
    }

    public static final boolean a(String str, String str2) {
        Charset charset = StandardCharsets.UTF_8;
        t.e.d(charset, "UTF_8");
        byte[] bytes = str.getBytes(charset);
        t.e.d(bytes, "getBytes(...)");
        byte[] bytes2 = str2.getBytes(charset);
        t.e.d(bytes2, "getBytes(...)");
        return MessageDigest.isEqual(bytes, bytes2);
    }

    public static final String b(String str) {
        int i2 = 0;
        if (y.i.o(str, '%', 0, 6) < 0) {
            return str;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '%') {
                if (cCharAt == '+') {
                    byteArrayOutputStream.write(43);
                } else {
                    if (cCharAt > 127) {
                        return null;
                    }
                    byteArrayOutputStream.write(cCharAt);
                }
                i2++;
            } else {
                int i3 = i2 + 2;
                if (i3 >= str.length()) {
                    return null;
                }
                int iDigit = Character.digit(str.charAt(i2 + 1), 16);
                int iDigit2 = Character.digit(str.charAt(i3), 16);
                if (iDigit < 0 || iDigit2 < 0) {
                    return null;
                }
                byteArrayOutputStream.write(iDigit2 | (iDigit << 4));
                i2 += 3;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        t.e.d(byteArray, "toByteArray(...)");
        Charset charset = StandardCharsets.UTF_8;
        t.e.d(charset, "UTF_8");
        return new String(byteArray, charset);
    }

    public static String c(Boolean bool) {
        if (t.e.a(bool, Boolean.TRUE)) {
            return "y";
        }
        if (t.e.a(bool, Boolean.FALSE)) {
            return "n";
        }
        if (bool == null) {
            return "?";
        }
        throw new i.b();
    }

    public static y0 d(String str) {
        String string;
        String strH = (str == null || (string = y.i.L(str).toString()) == null) ? null : y.r.h(string, " ", "%20");
        if (strH == null) {
            strH = "";
        }
        if (strH.length() == 0 || strH.length() > 2048) {
            return new x0();
        }
        int length = strH.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = strH.charAt(i2);
            if ('!' > cCharAt || cCharAt >= 127) {
                return new x0();
            }
        }
        if (!y.r.i(strH, "https://", false)) {
            return new x0();
        }
        String strSubstring = strH.substring(8);
        t.e.d(strSubstring, "substring(...)");
        int length2 = strSubstring.length();
        int length3 = 0;
        while (true) {
            if (length3 >= length2) {
                length3 = -1;
                break;
            }
            char cCharAt2 = strSubstring.charAt(length3);
            if (cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '#') {
                break;
            }
            length3++;
        }
        if (length3 < 0) {
            length3 = strSubstring.length();
        }
        String strSubstring2 = strSubstring.substring(0, length3);
        t.e.d(strSubstring2, "substring(...)");
        if (strSubstring2.length() == 0) {
            return new x0();
        }
        if (y.i.k(strSubstring2, '@') || y.i.k(strSubstring2, ':')) {
            return new x0();
        }
        Locale locale = Locale.ROOT;
        t.e.d(locale, "ROOT");
        String lowerCase = strSubstring2.toLowerCase(locale);
        t.e.d(lowerCase, "toLowerCase(...)");
        Set set = k1.f254a;
        if (!set.contains(lowerCase)) {
            if (!set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (y.r.d(lowerCase, "." + ((String) it.next()))) {
                    }
                }
            }
            return new x0();
        }
        return new w0(strH);
    }

    public static String e(Activity activity, Activity activity2, View view) {
        Object dVar;
        Object dVar2;
        Object obj;
        Object dVar3;
        Object dVar4;
        Boolean bool;
        Object dVar5;
        Boolean bool2;
        WindowInsets rootWindowInsets;
        Object dVar6;
        WindowManager.LayoutParams attributes;
        WindowManager.LayoutParams attributes2;
        ArrayList arrayList = new ArrayList(22);
        Window window = activity.getWindow();
        View viewPeekDecorView = window != null ? window.peekDecorView() : null;
        arrayList.add("hostDecor=".concat(I(viewPeekDecorView)));
        arrayList.add("hostAttached=".concat(c(viewPeekDecorView != null ? Boolean.valueOf(viewPeekDecorView.isAttachedToWindow()) : null)));
        arrayList.add("hostInsets=".concat(I(viewPeekDecorView != null ? S(viewPeekDecorView) : null)));
        int i2 = -1;
        arrayList.add("hostSoftInput=" + ((window == null || (attributes2 = window.getAttributes()) == null) ? -1 : attributes2.softInputMode));
        arrayList.add("hostNotFocusable=".concat(c(q(activity, 8))));
        arrayList.add("hostAltFocusIm=".concat(c(q(activity, 131072))));
        try {
            dVar = activity.getCurrentFocus();
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = null;
        }
        arrayList.add("hostFocus=".concat(I(dVar)));
        if (activity2 == null) {
            arrayList.add("game=absent");
            return j.k.S(arrayList, ":", null, 62);
        }
        Window window2 = activity2.getWindow();
        arrayList.add("sameWindow=".concat(c(Boolean.valueOf(window2 != null && window2 == window))));
        View viewPeekDecorView2 = window2 != null ? window2.peekDecorView() : null;
        arrayList.add("gameDecor=".concat(I(viewPeekDecorView2)));
        arrayList.add("gameAttached=".concat(c(viewPeekDecorView2 != null ? Boolean.valueOf(viewPeekDecorView2.isAttachedToWindow()) : null)));
        arrayList.add("gameToken=".concat(c(Boolean.valueOf((viewPeekDecorView2 != null ? viewPeekDecorView2.getWindowToken() : null) != null))));
        arrayList.add("gameInsets=".concat(I(viewPeekDecorView2 != null ? S(viewPeekDecorView2) : null)));
        if (window2 != null && (attributes = window2.getAttributes()) != null) {
            i2 = attributes.softInputMode;
        }
        arrayList.add("gameSoftInput=" + i2);
        try {
            dVar2 = activity2.getCurrentFocus();
        } catch (Throwable th2) {
            dVar2 = new i.d(th2);
        }
        if (dVar2 instanceof i.d) {
            dVar2 = null;
        }
        arrayList.add("gameFocus=".concat(I(dVar2)));
        arrayList.add("child=".concat(I(view)));
        arrayList.add("childAttached=".concat(c(view != null ? Boolean.valueOf(view.isAttachedToWindow()) : null)));
        arrayList.add("childInsets=".concat(I(view != null ? S(view) : null)));
        if (view != null && viewPeekDecorView != null) {
            View view2 = view;
            while (true) {
                if (view2 == null) {
                    obj = Boolean.FALSE;
                    break;
                }
                if (view2 == viewPeekDecorView) {
                    obj = Boolean.TRUE;
                    break;
                }
                try {
                    Object parent = view2.getParent();
                    view2 = parent instanceof View ? (View) parent : null;
                } catch (Throwable th3) {
                    dVar3 = new i.d(th3);
                }
            }
        } else {
            obj = null;
        }
        dVar3 = obj;
        if (dVar3 instanceof i.d) {
            dVar3 = null;
        }
        arrayList.add("childUnderHost=".concat(c((Boolean) dVar3)));
        if (view != null) {
            try {
                WindowInsets rootWindowInsets2 = view.getRootWindowInsets();
                dVar4 = Boolean.valueOf((rootWindowInsets2 != null ? rootWindowInsets2.getDisplayCutout() : null) != null);
            } catch (Throwable th4) {
                dVar4 = new i.d(th4);
            }
            if (dVar4 instanceof i.d) {
                dVar4 = null;
            }
            bool = (Boolean) dVar4;
        } else {
            bool = null;
        }
        arrayList.add("childCutout=".concat(c(bool)));
        if (viewPeekDecorView != null) {
            try {
                dVar5 = (Build.VERSION.SDK_INT >= 30 && (rootWindowInsets = viewPeekDecorView.getRootWindowInsets()) != null) ? Boolean.valueOf(rootWindowInsets.isVisible(WindowInsets.Type.ime())) : null;
            } catch (Throwable th5) {
                dVar5 = new i.d(th5);
            }
            if (dVar5 instanceof i.d) {
                dVar5 = null;
            }
            bool2 = (Boolean) dVar5;
        } else {
            bool2 = null;
        }
        arrayList.add("imeVisible=".concat(c(bool2)));
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService(InputMethodManager.class);
            dVar6 = inputMethodManager != null ? Boolean.valueOf(inputMethodManager.isAcceptingText()) : null;
        } catch (Throwable th6) {
            dVar6 = new i.d(th6);
        }
        if (dVar6 instanceof i.d) {
            dVar6 = null;
        }
        arrayList.add("imeAccepting=".concat(c((Boolean) dVar6)));
        return j.k.S(arrayList, ":", null, 62);
    }

    public static String f(Context context) {
        t.e.e(context, "context");
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30) {
            return "not available below Android 11 (this device is API " + i2 + ")\n";
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
            if (activityManager == null) {
                return "the activity manager was not available\n";
            }
            List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 5);
            t.e.d(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
            if (historicalProcessExitReasons.isEmpty()) {
                return "no previous exit has been recorded for this package\n";
            }
            StringBuilder sb = new StringBuilder();
            Iterator it = historicalProcessExitReasons.iterator();
            while (it.hasNext()) {
                ApplicationExitInfo applicationExitInfoD = n2.d(it.next());
                t.e.b(applicationExitInfoD);
                sb.append(R(applicationExitInfoD));
            }
            return sb.toString();
        } catch (Throwable th) {
            return k.c("could not be read: ", th.getClass().getSimpleName(), "\n");
        }
    }

    public static String g(GameHostActivity gameHostActivity) {
        View decorView;
        StringBuilder sb = new StringBuilder();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            try {
                WindowManager windowManager = (WindowManager) gameHostActivity.getSystemService(WindowManager.class);
                if (windowManager == null) {
                    sb.append("panel=unavailable:no-window-manager");
                } else {
                    Rect bounds = windowManager.getMaximumWindowMetrics().getBounds();
                    t.e.d(bounds, "getBounds(...)");
                    Rect bounds2 = windowManager.getCurrentWindowMetrics().getBounds();
                    t.e.d(bounds2, "getBounds(...)");
                    sb.append("panel=");
                    sb.append(bounds.width());
                    sb.append('x');
                    sb.append(bounds.height());
                    sb.append(":window=");
                    sb.append(bounds2.width());
                    sb.append('x');
                    sb.append(bounds2.height());
                    sb.append(":agree=");
                    sb.append((bounds.width() == bounds2.width() && bounds.height() == bounds2.height()) ? "yes" : "NO");
                }
            } catch (Throwable th) {
                sb.append("panel=unreadable:");
                sb.append(th.getClass().getSimpleName());
            }
        } else {
            sb.append("panel=unavailable:api=");
            sb.append(i2);
        }
        try {
            DisplayMetrics displayMetrics = gameHostActivity.getResources().getDisplayMetrics();
            sb.append(":densityDpi=");
            sb.append(displayMetrics.densityDpi);
            sb.append(":density=");
            sb.append(String.format(Locale.US, "%.4f", Arrays.copyOf(new Object[]{Float.valueOf(displayMetrics.density)}, 1)));
        } catch (Throwable th2) {
            sb.append(":density=unreadable:");
            sb.append(th2.getClass().getSimpleName());
        }
        try {
            Window window = gameHostActivity.getWindow();
            WindowInsets rootWindowInsets = (window == null || (decorView = window.getDecorView()) == null) ? null : decorView.getRootWindowInsets();
            DisplayCutout displayCutout = rootWindowInsets != null ? rootWindowInsets.getDisplayCutout() : null;
            if (displayCutout == null) {
                sb.append(":cutout=none");
            } else {
                sb.append(":cutout=");
                sb.append(displayCutout.getSafeInsetLeft());
                sb.append(',');
                sb.append(displayCutout.getSafeInsetTop());
                sb.append(',');
                sb.append(displayCutout.getSafeInsetRight());
                sb.append(',');
                sb.append(displayCutout.getSafeInsetBottom());
            }
        } catch (Throwable th3) {
            sb.append(":cutout=unreadable:");
            sb.append(th3.getClass().getSimpleName());
        }
        String string = sb.toString();
        t.e.d(string, "toString(...)");
        return string;
    }

    public static String h(String str, String str2) {
        t.e.e(str2, "avatarHash");
        if (str.length() == 0 || str2.length() == 0) {
            return null;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (!Character.isDigit(str.charAt(i2))) {
                return null;
            }
        }
        for (int i3 = 0; i3 < str2.length(); i3++) {
            char cCharAt = str2.charAt(i3);
            if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '_') {
                return null;
            }
        }
        return "https://cdn.discordapp.com/avatars/" + str + "/" + str2 + ".png?size=128";
    }

    public static boolean i(Activity activity) {
        Object dVar;
        try {
            dVar = Boolean.valueOf(activity.getSharedPreferences("crewcore.account", 0).getBoolean("guestFallback", true));
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        Object obj = Boolean.TRUE;
        if (dVar instanceof i.d) {
            dVar = obj;
        }
        return ((Boolean) dVar).booleanValue();
    }

    public static String j(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 16);
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\"') {
                sb.append("&quot;");
            } else if (cCharAt == '<') {
                sb.append("&lt;");
            } else if (cCharAt == '>') {
                sb.append("&gt;");
            } else if (cCharAt == '&') {
                sb.append("&amp;");
            } else if (cCharAt == '\'') {
                sb.append("&#39;");
            } else if (cCharAt >= ' ') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        t.e.d(string, "toString(...)");
        return string;
    }

    public static String k(x1 x1Var) {
        String str;
        String strH = y.r.h("<!doctype html><html lang=\"en\"><head><meta charset=\"utf-8\"><meta name=\"viewport\" content=\"width=device-width,initial-scale=1,viewport-fit=cover\"><meta name=\"color-scheme\" content=\"dark\"><meta name=\"theme-color\" content=\"#080B12\"><meta name=\"referrer\" content=\"no-referrer\"><title>Sign-in not completed - CrewCore</title><script>try{history.replaceState(null,'','/callback/complete');}catch(e){}</script><style>:root{--bg:#080B12;--card:#111821;--line:#253140;--ink:#F4F6FA;--dim:#AAB2C0;--mute:#798392;--ok:#4DCE72;--pri:#4D8CFF;--warn:#F2B84B;--pri-ink:#8FB4FF;color-scheme:only dark}*{box-sizing:border-box}html{font-size:100%}body{margin:0;background:var(--bg);color:var(--ink);font:1rem/1.5 system-ui,-apple-system,Roboto,'Segoe UI',sans-serif;min-height:100vh;min-height:100dvh;display:flex;align-items:center;justify-content:center;padding:calc(20px + env(safe-area-inset-top)) calc(16px + env(safe-area-inset-right)) calc(20px + env(safe-area-inset-bottom)) calc(16px + env(safe-area-inset-left))}.card{width:100%;max-width:26rem;background:var(--card);border:1px solid var(--line);border-radius:22px;padding:1rem;animation:rise .22s cubic-bezier(.2,0,0,1)}.brand{display:flex;align-items:center;gap:.6rem;color:var(--mute);font-size:.8rem;letter-spacing:.10em;text-transform:uppercase;font-weight:500}.mark{width:2.3em;height:2.3em;border-radius:.7em;display:grid;place-items:center;background:#4D8CFF29;color:var(--pri-ink);font-weight:600;font-size:.8rem;letter-spacing:0}.seal{width:3.6rem;height:3.6rem;border-radius:50%;display:grid;place-items:center;margin:1.25rem auto 0;background:#4DCE720F;border:1px solid #4DCE7257}.seal svg{width:1.75rem;height:1.75rem;stroke:var(--ok);stroke-width:2.6;fill:none;stroke-linecap:round;stroke-linejoin:round;stroke-dasharray:32;stroke-dashoffset:0;animation:draw .4s .1s backwards ease-out}.bad .seal{background:#F2B84B0F;border-color:#F2B84B57}.bad .seal svg{stroke:var(--warn);animation:none}h1{margin:.9rem 0 0;font-size:1.35rem;font-weight:600;text-align:center;letter-spacing:-.01em}.who{margin:.35rem 0 0;text-align:center;font-size:1.05rem;font-weight:600;color:var(--ink);overflow-wrap:anywhere}.next{margin:1.1rem 0 0;text-align:center;font-size:.95rem;color:var(--dim)}.next strong{color:var(--ink);font-weight:600}.foot{margin:1rem 0 0;text-align:center;font-size:.82rem;color:var(--dim)}.sr{position:absolute;width:1px;height:1px;margin:-1px;padding:0;overflow:hidden;clip-path:inset(50%);white-space:nowrap}@keyframes rise{from{opacity:0;transform:translateY(10px)}to{opacity:1;transform:none}}@keyframes draw{from{stroke-dashoffset:32}}@media(max-height:26rem){.card{padding:1rem 1.15rem}.seal{width:2.6rem;height:2.6rem;margin-top:.7rem}.seal svg{width:1.3rem;height:1.3rem}h1{margin-top:.55rem;font-size:1.2rem}.next{margin-top:.7rem}.foot{margin-top:.55rem}}@media(prefers-reduced-motion:reduce){*{animation:none!important}}</style></head><body><main class=\"card\"><div class=\"brand\"><span class=\"mark\" aria-hidden=\"true\">CC</span><span>CrewCore sign-in</span></div>", "class=\"card\"", "class=\"card bad\"");
        switch (x1Var.ordinal()) {
            case 12:
            case 13:
            case 15:
            case 17:
                str = "Something on our side did not come through - this one is not you. Go back to <strong>CrewCore</strong>, use <strong>Share logs</strong>, and send the file on the server.";
                break;
            case 14:
                str = "That sign-in had already expired. This is almost always the phone's clock: turn on automatic date &amp; time in Settings, then sign in again.";
                break;
            case 16:
            default:
                str = "That did not match the sign-in this phone started. Go back to <strong>CrewCore</strong> and tap <strong>Sign in with Discord</strong> again.";
                break;
        }
        return strH + "<div class=\"seal\"><svg viewBox=\"0 0 24 24\" aria-hidden=\"true\"><path d=\"M12 7v6\"/><path d=\"M12 17h.01\"/></svg></div><h1>Sign-in not completed</h1><p class=\"next\">" + str + "</p><p class=\"foot\">You are not signed in. Support code: " + j(x1Var.name()) + "</p></main></body></html>";
    }

    /* JADX WARN: Code duplicated, block: B:141:0x00ac A[EXC_TOP_SPLITTER, PHI: r5
      0x00ac: PHI (r5v7 javax.net.ssl.HttpsURLConnection) = 
      (r5v6 javax.net.ssl.HttpsURLConnection)
      (r5v9 javax.net.ssl.HttpsURLConnection)
      (r5v9 javax.net.ssl.HttpsURLConnection)
     binds: [B:88:0x012e, B:58:0x00db, B:39:0x00aa] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cb  */
    public static boolean l(Context context, String str, String str2) throws Throwable {
        byte[] bArr;
        Object dVar;
        Object dVar2;
        HttpsURLConnection httpsURLConnection;
        Object fVar;
        Object dVar3;
        t.e.e(str, "url");
        t.e.e(str2, "handle");
        File fileM = m(context, str2);
        boolean z = true;
        if (fileM.isFile() && fileM.length() > 0) {
            return true;
        }
        int i2 = 0;
        while (true) {
            bArr = null;
            bArr = null;
            HttpsURLConnection httpsURLConnection2 = null;
            if (i2 >= 3) {
                break;
            }
            try {
                dVar2 = new URL(str);
            } catch (Throwable th) {
                dVar2 = new i.d(th);
            }
            boolean z2 = dVar2 instanceof i.d;
            Object obj = dVar2;
            if (z2) {
                obj = null;
            }
            URL url = (URL) obj;
            h hVar = h.f180d;
            if (url != null && y.r.e(url.getProtocol(), "https")) {
                String host = url.getHost();
                t.e.d(host, "getHost(...)");
                String lowerCase = host.toLowerCase(Locale.ROOT);
                t.e.d(lowerCase, "toLowerCase(...)");
                if (lowerCase.equals("cdn.discordapp.com") || y.r.d(lowerCase, ".googleusercontent.com")) {
                    try {
                        URLConnection uRLConnectionOpenConnection = url.openConnection();
                        t.e.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                        httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                        httpsURLConnection.setRequestMethod("GET");
                        httpsURLConnection.setInstanceFollowRedirects(false);
                        httpsURLConnection.setConnectTimeout(8000);
                        httpsURLConnection.setReadTimeout(8000);
                        try {
                            int responseCode = httpsURLConnection.getResponseCode();
                            if (301 > responseCode || responseCode >= 309 || responseCode == 304 || responseCode == 305 || responseCode == 306) {
                                if (responseCode != 200) {
                                    try {
                                        httpsURLConnection.disconnect();
                                    } catch (Throwable unused) {
                                    }
                                } else {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    byte[] bArr2 = new byte[8192];
                                    InputStream inputStream = httpsURLConnection.getInputStream();
                                    while (true) {
                                        try {
                                            int i3 = inputStream.read(bArr2);
                                            if (i3 < 0) {
                                                inputStream.close();
                                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                t.e.b(byteArray);
                                                if (byteArray.length == 0) {
                                                    byteArray = null;
                                                }
                                                if (byteArray != null) {
                                                    fVar = new f(byteArray);
                                                } else {
                                                    fVar = hVar;
                                                }
                                                try {
                                                    httpsURLConnection.disconnect();
                                                } catch (Throwable unused2) {
                                                }
                                            } else if (byteArrayOutputStream.size() + i3 > 524288) {
                                                inputStream.close();
                                                httpsURLConnection.disconnect();
                                            } else {
                                                byteArrayOutputStream.write(bArr2, 0, i3);
                                            }
                                        } catch (Throwable th2) {
                                            try {
                                                throw th2;
                                            } catch (Throwable th3) {
                                                b.b.f(inputStream, th2);
                                                throw th3;
                                            }
                                        }
                                    }
                                }
                                fVar = hVar;
                            } else {
                                String headerField = httpsURLConnection.getHeaderField("Location");
                                if (headerField != null) {
                                    try {
                                        dVar3 = new URL(url, headerField).toString();
                                    } catch (Throwable th4) {
                                        dVar3 = new i.d(th4);
                                    }
                                    boolean z3 = dVar3 instanceof i.d;
                                    Object obj2 = dVar3;
                                    if (z3) {
                                        obj2 = null;
                                    }
                                    String str3 = (String) obj2;
                                    if (str3 == null) {
                                        fVar = hVar;
                                    } else {
                                        fVar = new g(str3);
                                    }
                                    httpsURLConnection.disconnect();
                                }
                                httpsURLConnection.disconnect();
                                fVar = hVar;
                            }
                        } catch (Exception unused3) {
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            httpsURLConnection2 = httpsURLConnection;
                            if (httpsURLConnection2 != null) {
                                try {
                                    httpsURLConnection2.disconnect();
                                } catch (Throwable unused4) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception unused5) {
                        httpsURLConnection = null;
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } else {
                    fVar = hVar;
                }
            } else {
                fVar = hVar;
            }
            if (!(fVar instanceof f)) {
                if (!(fVar instanceof g)) {
                    if (fVar.equals(hVar)) {
                        break;
                    }
                    throw new i.b();
                }
                str = ((g) fVar).f133d;
                i2++;
            } else {
                bArr = ((f) fVar).f108d;
                break;
            }
        }
        if (bArr == null) {
            return false;
        }
        if (BitmapFactory.decodeByteArray(bArr, 0, bArr.length) == null) {
            n0.f305a.a(context, "avatar:rejected:not-an-image");
            return false;
        }
        try {
            File parentFile = fileM.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File file = new File(fileM.getParentFile(), fileM.getName() + ".part");
            p.j.I(file, bArr);
            if (file.renameTo(fileM)) {
                n0.f305a.a(context, "avatar:stored:bytes=" + bArr.length);
            } else {
                file.delete();
                z = false;
            }
            dVar = Boolean.valueOf(z);
        } catch (Throwable th7) {
            dVar = new i.d(th7);
        }
        Throwable thA = i.e.a(dVar);
        Object obj3 = dVar;
        if (thA != null) {
            n0.f305a.a(context, "avatar:store-failed:".concat(thA.getClass().getSimpleName()));
            obj3 = Boolean.FALSE;
        }
        return ((Boolean) obj3).booleanValue();
    }

    public static File m(Context context, String str) {
        return new File(new File(context.getCacheDir(), "avatars"), str + ".img");
    }

    public static n3 n(Context context) throws IllegalAccessException, PackageManager.NameNotFoundException, IOException, InvocationTargetException {
        n3 n3Var;
        int i2 = 0;
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.innersloth.spacemafia", 0);
        t.e.d(applicationInfo, "getApplicationInfo(...)");
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.innersloth.spacemafia", 0);
        long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
        List listH = j.l.H(applicationInfo.sourceDir);
        String[] strArr = applicationInfo.splitSourceDirs;
        ArrayList arrayListV = j.k.V(listH, strArr != null ? j.i.K(strArr) : j.t.f1483a);
        String str = longVersionCode + "|" + packageInfo.lastUpdateTime + "|" + j.k.S(arrayListV, ",", new o(13), 30);
        SharedPreferences sharedPreferences = context.getSharedPreferences("crewcore.v3.interop", 0);
        n3 n3Var2 = null;
        if (t.e.a(sharedPreferences.getString("fp:key", null), str)) {
            String string = sharedPreferences.getString("fp:lib", null);
            String string2 = sharedPreferences.getString("fp:meta", null);
            String string3 = sharedPreferences.getString("fp:libApk", null);
            String string4 = sharedPreferences.getString("fp:metaApk", null);
            if (string != null && string2 != null && string3 != null && string4 != null && new File(string3).isFile() && new File(string4).isFile()) {
                return new n3(string, string2, string3, string4);
            }
        }
        int size = arrayListV.size();
        i.c cVar = null;
        i.c cVar2 = null;
        while (true) {
            if (i2 >= size) {
                n3Var = n3Var2;
                break;
            }
            Object obj = arrayListV.get(i2);
            i2++;
            String str2 = (String) obj;
            ZipFile zipFile = new ZipFile(str2);
            try {
                ZipEntry entry = zipFile.getEntry("lib/arm64-v8a/libil2cpp.so");
                n3Var = n3Var2;
                if (entry != null && cVar == null) {
                    InputStream inputStream = zipFile.getInputStream(entry);
                    t.e.d(inputStream, "getInputStream(...)");
                    cVar = new i.c(U(inputStream), str2);
                }
                ZipEntry entry2 = zipFile.getEntry("assets/bin/Data/Managed/Metadata/global-metadata.dat");
                if (entry2 != null && cVar2 == null) {
                    InputStream inputStream2 = zipFile.getInputStream(entry2);
                    t.e.d(inputStream2, "getInputStream(...)");
                    cVar2 = new i.c(U(inputStream2), str2);
                }
                zipFile.close();
                if (cVar != null && cVar2 != null) {
                    break;
                }
                n3Var2 = n3Var;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.b.f(zipFile, th);
                    throw th2;
                }
            }
        }
        if (cVar != null) {
            Object obj2 = cVar.f1455b;
            Object obj3 = cVar.f1454a;
            if (cVar2 != null) {
                Object obj4 = cVar2.f1455b;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) cVar2.f1454a;
                String str6 = (String) obj4;
                sharedPreferences.edit().putString("fp:key", str).putString("fp:lib", str3).putString("fp:libApk", str4).putString("fp:meta", str5).putString("fp:metaApk", str6).apply();
                return new n3(str3, str5, str4, str6);
            }
        }
        return n3Var;
    }

    public static z5 o(GameHostActivity gameHostActivity) {
        Object dVar;
        Object obj = z5.f634a;
        try {
            dVar = t.e.a(gameHostActivity.getSharedPreferences("crewcore.v3.prefs", 0).getString("quality.frameRate", null), "screen") ? z5.f635b : obj;
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (!(dVar instanceof i.d)) {
            obj = dVar;
        }
        return (z5) obj;
    }

    public static String p(String str) {
        int length = str.length();
        int i2 = 0;
        ArrayList arrayList = new ArrayList((length / 8) + (length % 8 == 0 ? 0 : 1));
        while (i2 >= 0 && i2 < length) {
            int i3 = i2 + 8;
            CharSequence charSequenceSubSequence = str.subSequence(i2, (i3 < 0 || i3 > length) ? length : i3);
            t.e.e(charSequenceSubSequence, "it");
            arrayList.add(charSequenceSubSequence.toString());
            i2 = i3;
        }
        return j.k.S(arrayList, ":", null, 62);
    }

    public static Boolean q(Activity activity, int i2) {
        Object dVar;
        WindowManager.LayoutParams attributes;
        try {
            Window window = activity.getWindow();
            dVar = Boolean.valueOf((((window == null || (attributes = window.getAttributes()) == null) ? 0 : attributes.flags) & i2) != 0);
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = null;
        }
        return (Boolean) dVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00f5  */
    public static String r(r0 r0Var) {
        String strConcat;
        String str;
        String strC;
        int iIntValue;
        Integer num = r0Var.f400j;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Build.MANUFACTURER + " " + Build.MODEL);
        String str2 = r0Var.f391a;
        int i2 = r0Var.f392b;
        String str3 = Build.VERSION.SECURITY_PATCH;
        String str4 = "";
        if (str3 == null || (strConcat = ", patch ".concat(str3)) == null) {
            strConcat = "";
        }
        arrayList.add("Android " + str2 + " (API " + i2 + strConcat + ")");
        String str5 = r0Var.f393c;
        if (str5 != null) {
            arrayList.add("SoC ".concat(str5));
        }
        Long l = r0Var.f394d;
        if (l != null) {
            Object obj = r0Var.f395e;
            if (obj == null) {
                obj = "?";
            }
            arrayList.add("RAM " + obj + "/" + l + " MB free" + (t.e.a(r0Var.f396f, Boolean.TRUE) ? " (low-RAM device)" : ""));
        }
        Long l2 = r0Var.f397g;
        if (l2 != null) {
            arrayList.add("storage " + l2.longValue() + " MB free");
        }
        Long l3 = r0Var.f398h;
        if (l3 != null) {
            arrayList.add("page " + l3.longValue() + "K");
        }
        String str6 = r0Var.r;
        Integer num2 = r0Var.f406s;
        if (num2 != null) {
            str = " (" + num2.intValue() + " a11y services)";
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        arrayList.add(str6 + str);
        arrayList.add("power-save=".concat(s(r0Var.f399i)));
        if (num != null && num.intValue() > 0) {
            arrayList.add("thermal=" + num);
        }
        arrayList.add("dont-keep-activities=".concat(s(r0Var.f401k)));
        Float f2 = r0Var.l;
        if (f2 != null) {
            arrayList.add("animator=" + f2.floatValue());
        }
        StringBuilder sb = new StringBuilder();
        Float f3 = r0Var.f402m;
        if (f3 != null) {
            float fFloatValue = f3.floatValue();
            sb.append("font ");
            sb.append(fFloatValue);
        }
        Integer num3 = r0Var.f403n;
        if (num3 != null && (iIntValue = num3.intValue()) != 0) {
            sb.append(" bold+");
            sb.append(iIntValue);
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        Integer num4 = r0Var.f404o;
        if (num4 != null) {
            int iIntValue2 = num4.intValue();
            String str7 = r0Var.f405p;
            if (str7 != null && (strC = k.c(" ", str7, "dp")) != null) {
                str4 = strC;
            }
            arrayList.add(iIntValue2 + "dpi" + str4);
        }
        Boolean bool = r0Var.q;
        if (bool != null) {
            arrayList.add(bool.booleanValue() ? "dark" : "light");
        }
        ArrayList arrayListG = j.l.G(r0Var.f407t, r0Var.f408u);
        if (arrayListG.isEmpty()) {
            arrayListG = null;
        }
        if (arrayListG != null) {
            arrayList.add(j.k.S(arrayListG, " ", null, 62));
        }
        return y.r.g(y.r.g(j.k.S(arrayList, " | ", null, 62), '{', '('), '}', ')');
    }

    public static final String s(Boolean bool) {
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

    public static String t(byte[] bArr) {
        StringBuilder sb = new StringBuilder(32);
        for (int i2 = 0; i2 < 16; i2++) {
            byte b2 = bArr[i2];
            sb.append("0123456789ABCDEF".charAt((b2 & 255) >>> 4));
            sb.append("0123456789ABCDEF".charAt(b2 & 15));
        }
        String string = sb.toString();
        t.e.d(string, "toString(...)");
        return string;
    }

    public static String u(int i2) {
        if (i2 == 100) {
            return "foreground";
        }
        if (i2 == 125) {
            return "foreground-service";
        }
        if (i2 == 200) {
            return "visible";
        }
        if (i2 == 230) {
            return "perceptible";
        }
        if (i2 == 300) {
            return "service";
        }
        if (i2 == 400) {
            return "cached";
        }
        if (i2 == 1000) {
            return "gone";
        }
        return "importance-" + i2;
    }

    public static boolean v(Activity activity) {
        Object dVar;
        Boolean bool = f311c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            PackageManager packageManager = activity.getPackageManager();
            dVar = Build.VERSION.SDK_INT >= 30 ? packageManager.getInstallSourceInfo(activity.getPackageName()).getInstallingPackageName() : packageManager.getInstallerPackageName(activity.getPackageName());
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = null;
        }
        boolean zA = t.e.a((String) dVar, "com.android.vending");
        f311c = Boolean.valueOf(zA);
        return zA;
    }

    public static boolean w(Activity activity) {
        Object dVar;
        t.e.e(activity, "context");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) activity.getSystemService(ConnectivityManager.class);
            boolean z = true;
            if (connectivityManager != null) {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                if (activeNetwork == null) {
                    return false;
                }
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities != null) {
                    if (!networkCapabilities.hasCapability(12) || !networkCapabilities.hasCapability(16)) {
                        z = false;
                    }
                    dVar = Boolean.valueOf(z);
                }
                Object obj = Boolean.TRUE;
                if (dVar instanceof i.d) {
                    dVar = obj;
                }
                return ((Boolean) dVar).booleanValue();
            }
            return true;
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
    }

    public static boolean x(String str) {
        if (str.length() != 0 && str.length() <= 512 && !y.r.i(str, "/", false) && !y.r.i(str, "\\", false) && !y.i.k(str, '\\') && !y.i.k(str, ':')) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (!b.b.p(str.charAt(i2))) {
                }
            }
            for (String str2 : y.i.C(str, new char[]{'/'}, 6)) {
                if (str2.length() != 0 && !str2.equals(".") && !str2.equals("..")) {
                }
            }
            return true;
        }
        return false;
    }

    public static String y(a3 a3Var) {
        if (a3Var == null) {
            return "null";
        }
        String str = a3Var.f19a;
        String str2 = a3Var.f20b;
        String str3 = a3Var.f21c;
        String str4 = a3Var.f22d;
        int i2 = a3Var.f23e;
        int i3 = a3Var.f24f;
        long j2 = a3Var.f25g;
        long j3 = a3Var.f26h;
        String str5 = a3Var.f27i;
        boolean z = a3Var.f28j;
        StringBuilder sbD = k.d("{\"package\": \"", str, "\", \"path\": \"", str2, "\", \"apkSha256\": \"");
        sbD.append(str3);
        sbD.append("\", \"certificateSha256\": \"");
        sbD.append(str4);
        sbD.append("\", \"hashedFiles\": ");
        sbD.append(i2);
        sbD.append(", \"skippedFiles\": ");
        sbD.append(i3);
        sbD.append(", \"skippedBytes\": ");
        sbD.append(j2);
        sbD.append(", \"totalBytes\": ");
        sbD.append(j3);
        sbD.append(", \"installer\": \"");
        sbD.append(str5);
        sbD.append("\", \"genuine\": ");
        sbD.append(z);
        sbD.append("}");
        return sbD.toString();
    }

    public static Bitmap z(Context context, String str) {
        Object dVar;
        File fileM = m(context, str);
        if (!fileM.isFile() || fileM.length() <= 0) {
            return null;
        }
        try {
            dVar = BitmapFactory.decodeFile(fileM.getAbsolutePath());
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        return (Bitmap) (dVar instanceof i.d ? null : dVar);
    }
}
