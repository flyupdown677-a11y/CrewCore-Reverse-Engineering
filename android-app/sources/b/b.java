package b;

import a.r1;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.security.keystore.KeyInfo;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;
import h.e2;
import h.g0;
import h.t;
import h.v1;
import j.u;
import j.v;
import j.x;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.KeyStore;
import java.security.spec.KeySpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import y.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Boolean f639a;

    public static final void A(AlertDialog.Builder builder) {
        String str;
        AlertDialog alertDialogCreate = builder.create();
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            Context context = alertDialogCreate.getContext();
            t.e.d(context, "getContext(...)");
            window.setBackgroundDrawable(new InsetDrawable((Drawable) new t(context).y(20, "#262058", "#7068C4"), g0.c(context, 24)));
        }
        alertDialogCreate.show();
        i.f fVar = g0.f1054a;
        List list = e2.f1025a;
        int iOrdinal = e2.f1026b.ordinal();
        if (iOrdinal == 0) {
            str = "#FF8A8A";
        } else if (iOrdinal == 1) {
            str = "#FDBA74";
        } else if (iOrdinal == 2) {
            str = "#86EFAC";
        } else {
            if (iOrdinal != 3) {
                throw new i.b();
            }
            str = "#FDE68A";
        }
        int color = Color.parseColor(str);
        int[] iArr = {-1, -2, -3};
        for (int i2 = 0; i2 < 3; i2++) {
            Button button = alertDialogCreate.getButton(iArr[i2]);
            if (button != null) {
                button.setTextColor(color);
            }
        }
    }

    public static v.c B(int i2, int i3) {
        if (i3 > Integer.MIN_VALUE) {
            return new v.c(i2, i3 - 1, 1);
        }
        v.c cVar = v.c.f1556d;
        return v.c.f1556d;
    }

    public static float C(float f2, float f3, float f4) {
        float fSin;
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        float fSqrt = (float) Math.sqrt(f3);
        if (f4 >= 1.0f) {
            fSin = ((fSqrt * f2) + 1.0f) * ((float) Math.exp((-fSqrt) * f2));
        } else {
            float fSqrt2 = ((float) Math.sqrt(1.0f - (f4 * f4))) * fSqrt;
            double d2 = f2 * fSqrt2;
            fSin = ((((f4 * fSqrt) / fSqrt2) * ((float) Math.sin(d2))) + ((float) Math.cos(d2))) * ((float) Math.exp((-f4) * fSqrt * f2));
        }
        return 1.0f - fSin;
    }

    public static final String a(Object[] objArr, int i2, int i3, j.f fVar) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2 + i4];
            if (obj == fVar) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        t.e.d(string, "toString(...)");
        return string;
    }

    public static void b(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        t.e.e(th, "<this>");
        if (th != th2) {
            Integer num = o.a.f1508a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = n.a.f1507a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static k.c c(k.c cVar) {
        cVar.f();
        cVar.f1505c = true;
        return cVar.f1504b > 0 ? cVar : k.c.f1502d;
    }

    public static final void d(int i2) {
        if (2 > i2 || i2 >= 37) {
            throw new IllegalArgumentException("radix " + i2 + " was not in valid range " + new v.c(2, 36, 1));
        }
    }

    public static void e(int i2, int i3, int i4) {
        if (i2 >= 0 && i3 <= i4) {
            if (i2 > i3) {
                throw new IllegalArgumentException(a.k.b("fromIndex: ", i2, " > toIndex: ", i3));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
    }

    public static final void f(Closeable closeable, Throwable th) throws IllegalAccessException, IOException, InvocationTargetException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                b(th, th2);
            }
        }
    }

    public static final void g(AutoCloseable autoCloseable, Throwable th) {
        boolean zIsTerminated;
        if (th != null) {
            try {
                a.k.e(autoCloseable);
                return;
            } catch (Throwable th2) {
                b(th, th2);
                return;
            }
        }
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else {
                if (!(autoCloseable instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) autoCloseable).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static float h(float f2, float f3, float f4) {
        if (f3 <= f4) {
            if (f2 < f3) {
                return f3;
            }
            return f2 > f4 ? f4 : f2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f4 + " is less than minimum " + f3 + '.');
    }

    public static int i(int i2, int i3, int i4) {
        if (i3 <= i4) {
            if (i2 < i3) {
                return i3;
            }
            return i2 > i4 ? i4 : i2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i4 + " is less than minimum " + i3 + '.');
    }

    public static int j(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static boolean k(String str, String str2) {
        t.e.e(str2, "b");
        if (str.length() == str2.length()) {
            int length = str.length();
            int iCharAt = 0;
            for (int i2 = 0; i2 < length; i2++) {
                iCharAt |= str.charAt(i2) ^ str2.charAt(i2);
            }
            if (iCharAt == 0) {
                return true;
            }
        }
        return false;
    }

    public static final void l(int i2, int i3) {
        if (i2 <= i3) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is greater than size (" + i3 + ").");
    }

    public static void m(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i2 = inputStream.read(bArr);
        while (i2 >= 0) {
            outputStream.write(bArr, 0, i2);
            i2 = inputStream.read(bArr);
        }
    }

    public static final boolean n(char c2, char c3, boolean z) {
        if (c2 == c3) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class o(w.a aVar) {
        t.e.e(aVar, "<this>");
        Class clsA = ((t.b) aVar).a();
        if (clsA.isPrimitive()) {
            String name = clsA.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsA;
    }

    public static boolean p(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static List q(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        t.e.d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static r1 r(Map map) {
        Object objSingletonMap;
        t.e.e(map, "entries");
        if (map.isEmpty()) {
            throw new IllegalArgumentException("audience allowlist cannot be empty");
        }
        Set<String> setKeySet = map.keySet();
        if (setKeySet == null || !setKeySet.isEmpty()) {
            for (String str : setKeySet) {
                if (y.i.r(str) || str.length() > 512) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
        }
        Collection collectionValues = map.values();
        if (collectionValues == null || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
        }
        int size = map.size();
        if (size == 0) {
            objSingletonMap = u.f1484a;
        } else if (size != 1) {
            objSingletonMap = new LinkedHashMap(map);
        } else {
            t.e.e(map, "<this>");
            Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
            objSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
            t.e.d(objSingletonMap, "with(...)");
        }
        return new r1(3, objSingletonMap);
    }

    public static boolean s(LauncherActivity launcherActivity, String str) {
        Object dVar;
        t.e.e(str, "url");
        try {
            launcherActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)).addFlags(268435456));
            dVar = Boolean.TRUE;
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        Object obj = Boolean.FALSE;
        if (dVar instanceof i.d) {
            dVar = obj;
        }
        return ((Boolean) dVar).booleanValue();
    }

    public static final String t(LauncherActivity launcherActivity, f.d dVar) {
        int i2;
        t.e.e(dVar, "code");
        switch (dVar) {
            case f853b:
                i2 = R.string.problem_ok;
                break;
            case f854c:
                i2 = R.string.problem_game_not_installed;
                break;
            case f855d:
                i2 = R.string.problem_game_no_64_bit;
                break;
            case f856e:
                i2 = R.string.problem_game_wrong_build;
                break;
            case f857f:
                i2 = R.string.problem_game_unreadable;
                break;
            case f858g:
                i2 = R.string.problem_game_version_unknown;
                break;
            case f859h:
                i2 = R.string.problem_game_looks_like_stub;
                break;
            case f860i:
                i2 = R.string.problem_unity_unknown;
                break;
            case f861j:
                i2 = R.string.problem_mod_files_missing;
                break;
            case f862k:
                i2 = R.string.problem_mod_files_changed;
                break;
            case l:
                i2 = R.string.problem_mod_files_incomplete;
                break;
            case f863m:
                i2 = R.string.problem_storage_unwritable;
                break;
            case f864n:
                i2 = R.string.problem_device_no_64_bit;
                break;
            default:
                throw new i.b();
        }
        String string = launcherActivity.getString(i2);
        t.e.d(string, "getString(...)");
        return string;
    }

    public static final byte[] u(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        m(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        t.e.d(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static final String v(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i2 = reader.read(cArr);
        while (i2 >= 0) {
            stringWriter.write(cArr, 0, i2);
            i2 = reader.read(cArr);
        }
        String string = stringWriter.toString();
        t.e.d(string, "toString(...)");
        return string;
    }

    public static void w(Context context, File file) throws IllegalAccessException, IOException, InvocationTargetException {
        boolean zIsInsideSecureHardware;
        boolean z;
        ArrayList arrayList;
        int size;
        int i2;
        String str;
        Object obj;
        a.e eVar = new a.e(context);
        ArrayList arrayList2 = new ArrayList();
        eVar.f("selftest");
        arrayList2.add(new o("starts-absent", "no record before the test", !eVar.e("selftest").isFile()));
        boolean zD = eVar.d("selftest", "synthetic-probe-value-not-a-credential");
        arrayList2.add(new o("write-succeeds", "put() returned " + zD, zD));
        File file2 = new File(new File(context.getNoBackupFilesDir(), "vault"), "selftest.bin");
        byte[] bArrF = file2.isFile() ? p.j.F(file2) : new byte[0];
        arrayList2.add(new o("no-plaintext-on-disk", "record is " + bArrF.length + " bytes and does not contain the value", (bArrF.length == 0 || y.i.j(new String(bArrF, y.a.f1573c), "synthetic-probe-value-not-a-credential", false)) ? false : true));
        l lVarA = eVar.a("selftest");
        boolean z2 = (lVarA instanceof j) && ((j) lVarA).f658a.equals("synthetic-probe-value-not-a-credential");
        Class<?> cls = lVarA.getClass();
        t.k.f1548a.getClass();
        arrayList2.add(new o("round-trip", "get() returned " + new t.c(cls).b(), z2));
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < 10; i3++) {
            eVar.d("selftest", "synthetic-probe-value-not-a-credential-" + i3);
            byte[] bArrF2 = p.j.F(file2);
            if (bArrF2.length > 14) {
                hashSet.add(j.i.I(j.i.E(bArrF2, 2, 14), new a.o(23)));
            }
        }
        arrayList2.add(new o("iv-never-repeats", hashSet.size() + " distinct IVs in 10 writes", hashSet.size() == 10));
        eVar.d("selftest", "synthetic-probe-value-not-a-credential");
        byte[] bArrF3 = p.j.F(file2);
        if (bArrF3.length > 20) {
            bArrF3[bArrF3.length - 1] = (byte) (bArrF3[bArrF3.length - 1] ^ 1);
            p.j.I(file2, bArrF3);
        }
        l lVarA2 = eVar.a("selftest");
        boolean z3 = lVarA2 instanceof h;
        Class<?> cls2 = lVarA2.getClass();
        t.k.f1548a.getClass();
        arrayList2.add(new o("tamper-detected", "get() returned " + new t.c(cls2).b(), z3));
        arrayList2.add(new o("tampered-record-destroyed", "a record that fails authentication is evidence, not data", file2.isFile() ^ true));
        eVar.d("selftest", "synthetic-probe-value-not-a-credential");
        boolean zF = eVar.f("selftest");
        arrayList2.add(new o("remove-clears", "remove() returned " + zF, zF && !eVar.e("selftest").isFile()));
        try {
            SecretKey secretKeyC = a.e.c();
            KeySpec keySpec = SecretKeyFactory.getInstance(secretKeyC.getAlgorithm(), "AndroidKeyStore").getKeySpec(secretKeyC, KeyInfo.class);
            t.e.c(keySpec, "null cannot be cast to non-null type android.security.keystore.KeyInfo");
            KeyInfo keyInfo = (KeyInfo) keySpec;
            zIsInsideSecureHardware = Build.VERSION.SDK_INT >= 31 ? keyInfo.getSecurityLevel() == 1 || keyInfo.getSecurityLevel() == 2 : keyInfo.isInsideSecureHardware();
        } catch (Exception unused) {
        }
        arrayList2.add(new o("hardware-backing-known", "isHardwareBacked() = " + zIsInsideSecureHardware, true));
        eVar.d("selftest", "synthetic-probe-value-not-a-credential");
        File[] fileArrListFiles = new File(eVar.f93a.getNoBackupFilesDir(), "vault").listFiles();
        if (fileArrListFiles != null) {
            z = true;
            for (File file3 : fileArrListFiles) {
                try {
                    long length = file3.length();
                    if (1 <= length && length < 1048577) {
                        p.j.I(file3, new byte[(int) length]);
                    }
                    if (!file3.delete()) {
                        z = false;
                    }
                } catch (Exception unused2) {
                }
            }
        } else {
            z = true;
        }
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            keyStore.deleteEntry("crewcore.v3.vault.k1");
            while (true) {
                str = "FAIL";
                if (i2 >= size) {
                    break;
                }
                Object obj2 = arrayList2.get(i2);
                i2++;
                o oVar = (o) obj2;
                if (oVar.f663b) {
                    str = "PASS";
                }
                arrayList.add(str + " " + oVar.f662a + " :: " + oVar.f664c);
            }
        } catch (Exception unused3) {
            z = false;
        }
        l lVarA3 = eVar.a("selftest");
        arrayList2.add(new o("purge-removes-everything", "purge() returned " + z, z));
        boolean z4 = (lVarA3 instanceof j) ^ true;
        Class<?> cls3 = lVarA3.getClass();
        t.k.f1548a.getClass();
        arrayList2.add(new o("unreadable-after-purge", "get() after purge returned " + new t.c(cls3).b(), z4));
        String absolutePath = file2.getAbsolutePath();
        t.e.d(absolutePath, "getAbsolutePath(...)");
        String absolutePath2 = context.getNoBackupFilesDir().getAbsolutePath();
        t.e.d(absolutePath2, "getAbsolutePath(...)");
        arrayList2.add(new o("stored-under-noBackup", "backup and device transfer cannot carry the vault", r.i(absolutePath, absolutePath2, false)));
        if (!file.isDirectory()) {
            file.mkdirs();
        }
        arrayList = new ArrayList();
        arrayList.add("crewcore-v3 vault self-test");
        size = arrayList2.size();
        i2 = 0;
        if (arrayList2.isEmpty()) {
            str = "PASS";
            break;
        }
        int size2 = arrayList2.size();
        int i4 = 0;
        do {
            if (i4 >= size2) {
                str = "PASS";
                break;
            } else {
                obj = arrayList2.get(i4);
                i4++;
            }
        } while (((o) obj).f663b);
        arrayList.add("result=".concat(str));
        p.j.J(new File(file, "vault-selftest.log"), j.k.S(arrayList, "\n", null, 62), y.a.f1571a);
        if (arrayList2.isEmpty()) {
            return;
        }
        int size3 = arrayList2.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            if (!((o) obj3).f663b) {
                return;
            }
        }
    }

    public static final LinearLayout x(t tVar, LauncherActivity launcherActivity, v1 v1Var, String str, String str2) {
        t.e.e(tVar, "components");
        ViewGroup.LayoutParams layoutParams = v1Var.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.rightMargin = g0.c(launcherActivity, 12);
        }
        TextView textViewA = tVar.A(str, true);
        TextView textViewS = tVar.s(str2, "#C2BDE8");
        textViewS.setPadding(0, g0.c(launcherActivity, 4), 0, 0);
        LinearLayout linearLayoutH = tVar.h(textViewA, textViewS);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2);
        layoutParams3.weight = 1.0f;
        linearLayoutH.setLayoutParams(layoutParams3);
        LinearLayout linearLayoutZ = tVar.z(v1Var, linearLayoutH);
        linearLayoutZ.setGravity(16);
        return linearLayoutZ;
    }

    public static Set y(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        t.e.d(setSingleton, "singleton(...)");
        return setSingleton;
    }

    public static Set z(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return v.f1485a;
        }
        if (length == 1) {
            return y(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(x.D(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }
}
