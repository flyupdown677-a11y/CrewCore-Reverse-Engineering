package a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import dalvik.system.DexClassLoader;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.DiagnosticFileProvider;
import dev.crewcore.v3.DiscordKeysSession$Store;
import dev.crewcore.v3.GameHostActivity;
import dev.crewcore.v3.InteropGenService;
import dev.crewcore.v3.LauncherActivity;
import dev.crewcore.v3.NativeBootstrap;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f374c;

    public /* synthetic */ q1(Object obj, Object obj2, int i2) {
        this.f372a = i2;
        this.f373b = obj;
        this.f374c = obj2;
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object, java.util.List] */
    private final void a() {
        String strF;
        h.c cVar = (h.c) this.f373b;
        v6 v6Var = (v6) this.f374c;
        int i2 = 0;
        cVar.f981n = false;
        if (v6Var == null) {
            cVar.i(cVar.f(R.string.account_keys_sign_in));
            return;
        }
        if (!(v6Var instanceof s6)) {
            if (v6Var instanceof u6) {
                i.f fVar = j1.f235a;
                LauncherActivity launcherActivity = cVar.f969a;
                try {
                    DiscordKeysSession$Store discordKeysSession$Store = (DiscordKeysSession$Store) j1.f235a.a();
                    if (discordKeysSession$Store != null) {
                        discordKeysSession$Store.clear(launcherActivity);
                    }
                } catch (Throwable unused) {
                }
                cVar.i(cVar.f(R.string.account_keys_sign_in));
                return;
            }
            if (v6Var instanceof t6) {
                cVar.i(cVar.f(R.string.account_keys_busy));
                return;
            } else {
                if (!(v6Var instanceof r6)) {
                    throw new i.b();
                }
                cVar.i(cVar.f(R.string.account_keys_failed));
                cVar.f982o = false;
                return;
            }
        }
        ?? r1 = ((s6) v6Var).f443a;
        LinearLayout linearLayout = cVar.l;
        if (r1.isEmpty()) {
            cVar.i(cVar.f(R.string.account_keys_empty));
            return;
        }
        linearLayout.removeAllViews();
        cVar.f979k.setVisibility(8);
        for (q6 q6Var : r1) {
            boolean z = q6Var.f385c;
            long j2 = q6Var.f386d;
            if (z) {
                String string = y.i.L(q6Var.f384b).toString();
                strF = (string.length() == 0 || string.equalsIgnoreCase("PREMIUM")) ? cVar.f(R.string.account_key_premium) : cVar.f(R.string.account_key_premium) + " · " + y.r.g(string, '_', ' ');
            } else {
                strF = cVar.f(R.string.account_key_free);
            }
            String str = strF;
            String strG = j2 > 0 ? cVar.g(R.string.account_key_expires, DateFormat.getDateTimeInstance(3, 3).format(new Date(j2))) : cVar.f(R.string.account_key_no_expiry);
            i.c cVar2 = q6Var.f389g ? new i.c(cVar.f(R.string.account_key_revoked), "#F7C531") : (q6Var.f388f || !q6Var.f387e) ? new i.c(cVar.f(R.string.account_key_expired), "#9C95D4") : new i.c(cVar.f(R.string.account_key_active), "#3FD07A");
            String str2 = (String) cVar2.f1454a;
            String str3 = (String) cVar2.f1455b;
            boolean z2 = q6Var.f385c;
            linearLayout.addView(h.t.r(cVar.f970b, str, q6Var.f383a + "\n" + strG + (!z2 ? "  ·  ".concat(cVar.f(R.string.account_keys_copy)) : ""), str2, str3, !z2 ? new h.b(cVar, q6Var, i2) : null, 16));
        }
    }

    /* JADX WARN: Code duplicated, block: B:170:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:171:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:173:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:174:0x04db  */
    /* JADX WARN: Code duplicated, block: B:235:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:272:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:275:0x0711  */
    /* JADX WARN: Code duplicated, block: B:277:0x0718 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:278:0x071a  */
    /* JADX WARN: Code duplicated, block: B:280:0x0734  */
    /* JADX WARN: Code duplicated, block: B:285:0x074e  */
    /* JADX WARN: Code duplicated, block: B:295:0x0794  */
    /* JADX WARN: Code duplicated, block: B:296:0x0797  */
    /* JADX WARN: Code duplicated, block: B:298:0x079e  */
    /* JADX WARN: Code duplicated, block: B:311:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:312:0x07be  */
    /* JADX WARN: Code duplicated, block: B:314:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:317:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:318:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:321:0x07d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:356:0x090a  */
    /* JADX WARN: Code duplicated, block: B:357:0x090c  */
    /* JADX WARN: Code duplicated, block: B:360:0x091a  */
    /* JADX WARN: Code duplicated, block: B:361:0x091c  */
    /* JADX WARN: Code duplicated, block: B:364:0x092a  */
    /* JADX WARN: Code duplicated, block: B:365:0x092c  */
    /* JADX WARN: Code duplicated, block: B:368:0x093a  */
    /* JADX WARN: Code duplicated, block: B:369:0x093c  */
    /* JADX WARN: Code duplicated, block: B:373:0x095f  */
    /* JADX WARN: Code duplicated, block: B:409:0x07a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:0x0970 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:0x0959 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:431:0x0744 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:0x0732 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x05e4 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        i2 i2Var;
        String str;
        File fileG;
        String str2;
        String str3;
        String str4;
        String str5;
        ClassLoader classLoader;
        Context context;
        ArrayList arrayListV;
        ArrayList arrayList;
        int size;
        int i2;
        File fileG2;
        ClassLoader dexClassLoader;
        String str6;
        Object obj;
        boolean z;
        Object dVar;
        Object obj2;
        Resources resources;
        String str7;
        File file;
        Resources resources2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ArrayList arrayList2;
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        String str8;
        String str9;
        ArrayList arrayList3;
        boolean z6;
        Throwable th;
        Iterator it;
        Object objValueOf4;
        Object objValueOf5;
        Object dVar2;
        Object objValueOf6;
        Object objValueOf7;
        String str10 = "plugins";
        switch (this.f372a) {
            case 0:
                ((z) this.f373b).c((w1) this.f374c);
                return;
            case 1:
                n0.f305a.a(((k2) this.f373b).f255a, (String) this.f374c);
                return;
            case 2:
                final GameHostActivity gameHostActivity = (GameHostActivity) this.f373b;
                File file2 = (File) this.f374c;
                int i3 = GameHostActivity.D;
                m2 m2Var = new m2(gameHostActivity);
                String str11 = gameHostActivity.f769c;
                t.e.e(str11, "packageName");
                PackageManager packageManager = gameHostActivity.getPackageManager();
                try {
                    ApplicationInfo applicationInfo = Build.VERSION.SDK_INT >= 33 ? packageManager.getApplicationInfo(str11, PackageManager.ApplicationInfoFlags.of(128)) : packageManager.getApplicationInfo(str11, 128);
                    t.e.b(applicationInfo);
                    File file3 = new File(applicationInfo.sourceDir);
                    String[] strArr = applicationInfo.splitSourceDirs;
                    if (strArr == null) {
                        strArr = new String[0];
                    }
                    ArrayList arrayList4 = new ArrayList(strArr.length);
                    int length = strArr.length;
                    int i4 = 0;
                    while (i4 < length) {
                        String[] strArr2 = strArr;
                        arrayList4.add(new File(strArr2[i4]));
                        i4++;
                        strArr = strArr2;
                    }
                    i2Var = new i2(file3, arrayList4, new File(applicationInfo.nativeLibraryDir), applicationInfo);
                } catch (Exception e2) {
                    Log.w("CrewCore.GameEnv", "inspecting the installed game failed", e2);
                    i2Var = null;
                }
                n0 n0Var = n0.f305a;
                n0Var.b(file2, "inspect:".concat(i2Var != null ? "ok" : "failed"));
                ApplicationInfo applicationInfo2 = i2Var != null ? i2Var.f212d : null;
                if (applicationInfo2 == null) {
                    str = "unity-safearea=no-package-info";
                } else {
                    Bundle bundle = applicationInfo2.metaData;
                    if (bundle != null) {
                        if (bundle.containsKey("unity.render-outside-safearea")) {
                            str = "unity-safearea=" + bundle.getBoolean("unity.render-outside-safearea", false);
                        } else {
                            str = "unity-safearea=absent";
                        }
                        n0Var.b(file2, "window:" + str);
                        if (i2Var != null) {
                            fileG = m2Var.g(i2Var);
                        } else {
                            fileG = null;
                        }
                        if (fileG != null) {
                            str2 = "ok";
                        } else {
                            str2 = r8;
                        }
                        n0Var.b(file2, "stageLibs:".concat(str2));
                        if (i2Var == null && fileG != null) {
                            ArrayList arrayListV2 = j.k.V(b.b.q(i2Var.f209a), i2Var.f210b);
                            ArrayList arrayList5 = new ArrayList();
                            int size2 = arrayListV2.size();
                            str4 = "ok";
                            int i5 = 0;
                            while (i5 < size2) {
                                int i6 = size2;
                                Object obj3 = arrayListV2.get(i5);
                                i5++;
                                if (((File) obj3).isFile()) {
                                    arrayList5.add(obj3);
                                }
                                size2 = i6;
                            }
                            if (arrayList5.isEmpty()) {
                                str5 = "classLoader:no-apks";
                                str3 = "plugins";
                            } else {
                                ClassLoader classLoader2 = m2Var.f296a.getClassLoader();
                                ArrayList arrayList6 = new ArrayList();
                                int size3 = arrayList5.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    int i8 = size3;
                                    Object obj4 = arrayList5.get(i7);
                                    int i9 = i7 + 1;
                                    ArrayList arrayList7 = arrayList5;
                                    try {
                                        ZipFile zipFile = new ZipFile((File) obj4);
                                        try {
                                            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                                            t.e.d(enumerationEntries, "entries(...)");
                                            try {
                                                try {
                                                    str9 = str10;
                                                    try {
                                                        try {
                                                            Iterator it2 = new x.a(new j.j(3, new j.n(enumerationEntries))).iterator();
                                                            while (true) {
                                                                if (it2.hasNext()) {
                                                                    ZipEntry zipEntry = (ZipEntry) it2.next();
                                                                    if (zipEntry.isDirectory()) {
                                                                        it = it2;
                                                                        arrayList3 = arrayList6;
                                                                    } else {
                                                                        String name = zipEntry.getName();
                                                                        t.e.d(name, "getName(...)");
                                                                        it = it2;
                                                                        arrayList3 = arrayList6;
                                                                        if (y.r.i(name, "classes", false)) {
                                                                            try {
                                                                                String name2 = zipEntry.getName();
                                                                                t.e.d(name2, "getName(...)");
                                                                                if (y.r.d(name2, ".dex")) {
                                                                                    z6 = true;
                                                                                }
                                                                            } catch (Throwable th2) {
                                                                                th = th2;
                                                                                th = th;
                                                                                try {
                                                                                    throw th;
                                                                                } catch (Throwable th3) {
                                                                                    b.b.f(zipFile, th);
                                                                                    throw th3;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            continue;
                                                                        }
                                                                    }
                                                                    arrayList6 = arrayList3;
                                                                    it2 = it;
                                                                } else {
                                                                    arrayList3 = arrayList6;
                                                                    z6 = false;
                                                                }
                                                            }
                                                            try {
                                                                zipFile.close();
                                                            } catch (Exception e3) {
                                                                e = e3;
                                                                Log.w("CrewCore.GameEnv", "could not read a split while checking it for code", e);
                                                                z6 = true;
                                                                if (z6) {
                                                                    arrayList3.add(obj4);
                                                                }
                                                                arrayList6 = arrayList3;
                                                                size3 = i8;
                                                                i7 = i9;
                                                                arrayList5 = arrayList7;
                                                                str10 = str9;
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            arrayList3 = arrayList6;
                                                            th = th;
                                                            throw th;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    str9 = str10;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                str9 = str10;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            str9 = str10;
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        str9 = str10;
                                        arrayList3 = arrayList6;
                                    }
                                    if (z6) {
                                        arrayList3.add(obj4);
                                    }
                                    arrayList6 = arrayList3;
                                    size3 = i8;
                                    i7 = i9;
                                    arrayList5 = arrayList7;
                                    str10 = str9;
                                }
                                str3 = str10;
                                ArrayList arrayList8 = arrayList6;
                                if (arrayList8.isEmpty()) {
                                    str5 = "classLoader:no-dex-in-apks";
                                } else {
                                    t.e.b(classLoader2);
                                    String strA = m2.a(classLoader2, arrayList8);
                                    if (strA == null) {
                                        str5 = "classLoader:app-namespace-failed:dex";
                                    } else {
                                        String str12 = "addNativePath";
                                        Object objE = m2.e(classLoader2);
                                        if (objE == null) {
                                            str12 = null;
                                        } else {
                                            try {
                                                Method declaredMethod = objE.getClass().getDeclaredMethod("addNativePath", Collection.class);
                                                declaredMethod.setAccessible(true);
                                                declaredMethod.invoke(objE, b.b.q(fileG.getAbsolutePath()));
                                            } catch (Throwable th9) {
                                                Log.w("CrewCore.GameEnv", "DexPathList.addNativePath is not reachable", th9);
                                                try {
                                                    Field declaredField = objE.getClass().getDeclaredField("nativeLibraryDirectories");
                                                    declaredField.setAccessible(true);
                                                    Object obj5 = declaredField.get(objE);
                                                    t.e.c(obj5, "null cannot be cast to non-null type kotlin.collections.MutableList<java.io.File>");
                                                    List listA = t.m.a(obj5);
                                                    if (listA.isEmpty()) {
                                                        listA.add(0, fileG);
                                                    } else {
                                                        Iterator it3 = listA.iterator();
                                                        while (true) {
                                                            if (!it3.hasNext()) {
                                                                listA.add(0, fileG);
                                                            } else if (t.e.a(((File) it3.next()).getAbsolutePath(), fileG.getAbsolutePath())) {
                                                            }
                                                        }
                                                    }
                                                    Field declaredField2 = objE.getClass().getDeclaredField("systemNativeLibraryDirectories");
                                                    declaredField2.setAccessible(true);
                                                    Object obj6 = declaredField2.get(objE);
                                                    t.e.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<java.io.File>");
                                                    Method declaredMethod2 = objE.getClass().getDeclaredMethod("makePathElements", List.class);
                                                    declaredMethod2.setAccessible(true);
                                                    Field declaredField3 = objE.getClass().getDeclaredField("nativeLibraryPathElements");
                                                    declaredField3.setAccessible(true);
                                                    Object[] objArr = {j.k.V(listA, (List) obj6)};
                                                    str8 = null;
                                                    try {
                                                        declaredField3.set(objE, declaredMethod2.invoke(null, objArr));
                                                        str12 = "fields";
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                        Log.w("CrewCore.GameEnv", "the native library directory fields are not reachable", th);
                                                        str12 = str8;
                                                    }
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    str8 = null;
                                                }
                                            }
                                        }
                                        str5 = str12 == null ? "classLoader:app-namespace-failed:libs" : "classLoader:app-namespace:dex=" + strA + ":libs=" + str12;
                                    }
                                }
                            }
                            break;
                        } else {
                            str3 = "plugins";
                            str4 = "ok";
                            str5 = "classLoader:not-attempted";
                        }
                        n0.f305a.b(file2, str5);
                        if (y.r.i(str5, "classLoader:app-namespace:", false)) {
                            if (i2Var != null) {
                                context = m2Var.f296a;
                                arrayListV = j.k.V(b.b.q(i2Var.f209a), i2Var.f210b);
                                arrayList = new ArrayList();
                                size = arrayListV.size();
                                i2 = 0;
                                while (i2 < size) {
                                    obj = arrayListV.get(i2);
                                    i2++;
                                    if (((File) obj).isFile()) {
                                        arrayList.add(obj);
                                    }
                                }
                                if (arrayList.isEmpty() && (fileG2 = m2Var.g(i2Var)) != null) {
                                    try {
                                        String str13 = File.pathSeparator;
                                        t.e.d(str13, "pathSeparator");
                                        String strS = j.k.S(arrayList, str13, new o(1), 30);
                                        File file4 = new File(context.getCacheDir(), "game-dex");
                                        file4.mkdirs();
                                        dexClassLoader = new DexClassLoader(strS, file4.getAbsolutePath(), fileG2.getAbsolutePath(), context.getClassLoader());
                                    } catch (Exception e5) {
                                        Log.w("CrewCore.GameEnv", "building the game class loader failed", e5);
                                        dexClassLoader = null;
                                    }
                                } else {
                                    dexClassLoader = null;
                                }
                                n0 n0Var2 = n0.f305a;
                                if (dexClassLoader != null) {
                                    str6 = "classLoader:own-namespace-fallback:mods-will-not-load";
                                } else {
                                    str6 = "classLoader:failed";
                                }
                                n0Var2.b(file2, str6);
                            } else {
                                classLoader = null;
                            }
                            if (i2Var != null) {
                                try {
                                    z = false;
                                    try {
                                        dVar = gameHostActivity.createPackageContext(gameHostActivity.f769c, 0).getResources();
                                    } catch (Throwable th12) {
                                        th = th12;
                                        dVar = new i.d(th);
                                    }
                                } catch (Throwable th13) {
                                    th = th13;
                                    z = false;
                                }
                                if (dVar instanceof i.d) {
                                    obj2 = null;
                                } else {
                                    obj2 = dVar;
                                }
                                resources = (Resources) obj2;
                                break;
                            } else {
                                z = false;
                                resources = null;
                            }
                            n0 n0Var3 = n0.f305a;
                            if (resources != null) {
                                str7 = str4;
                            } else {
                                str7 = "failed";
                            }
                            n0Var3.b(file2, "gameResources:".concat(str7));
                            if (i2Var != null || fileG == null || classLoader == null || resources == null) {
                                file = fileG;
                                resources2 = resources;
                                if (i2Var != null) {
                                    z2 = true;
                                } else {
                                    z2 = z;
                                }
                                i.c cVar = new i.c("package", Boolean.valueOf(z2));
                                if (file != null) {
                                    z3 = true;
                                } else {
                                    z3 = z;
                                }
                                i.c cVar2 = new i.c("libraries", Boolean.valueOf(z3));
                                if (classLoader != null) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                i.c cVar3 = new i.c("dex", Boolean.valueOf(z4));
                                if (resources2 != null) {
                                    z5 = true;
                                } else {
                                    z5 = z;
                                }
                                List listF = j.l.F(cVar, cVar2, cVar3, new i.c("resources", Boolean.valueOf(z5)));
                                arrayList2 = new ArrayList();
                                for (Object obj7 : listF) {
                                    if (!((Boolean) ((i.c) obj7).f1455b).booleanValue()) {
                                        arrayList2.add(obj7);
                                    }
                                }
                                String strS2 = j.k.S(arrayList2, ", ", new o(2), 30);
                                n0.f305a.b(file2, "host:prepare-failed:".concat(strS2));
                                final String strConcat = "prepare failed: ".concat(strS2);
                                final int i10 = R.string.fatal_prepare_title;
                                final int i11 = R.string.fatal_advice_reinstall_game;
                                gameHostActivity.runOnUiThread(new Runnable() { // from class: a.w2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i12 = GameHostActivity.D;
                                        GameHostActivity gameHostActivity2 = gameHostActivity;
                                        if (gameHostActivity2.isFinishing() || gameHostActivity2.isDestroyed()) {
                                            return;
                                        }
                                        gameHostActivity2.n(i10, i11, strConcat);
                                    }
                                });
                                return;
                            }
                            if (gameHostActivity.f780o || gameHostActivity.isFinishing() || gameHostActivity.isDestroyed()) {
                                n0Var3.b(file2, "host:abandoned-before-arming");
                                return;
                            }
                            n0Var3.b(file2, m2Var.b(new File(file2, "runtime")));
                            NativeBootstrap.Report reportBootGame = NativeBootstrap.INSTANCE.bootGame(file2, new File(file2, "runtime"), new File(file2, "managed"), new File(new File(file2, "BepInEx"), str3), new File(file2, "logs"), gameHostActivity.f769c, fileG, 4, true);
                            n0Var3.b(file2, "boot:libdir:staged");
                            f.b status = reportBootGame.getStatus();
                            if (status == null || (objValueOf = status.name()) == null) {
                                objValueOf = Integer.valueOf(reportBootGame.statusCode);
                            }
                            f.a error = reportBootGame.getError();
                            if (error == null || (objValueOf2 = error.name()) == null) {
                                objValueOf2 = Integer.valueOf(reportBootGame.errorCode);
                            }
                            n0Var3.b(file2, "boot:" + objValueOf + "/" + objValueOf2);
                            if (reportBootGame.getOk()) {
                                gameHostActivity.runOnUiThread(new v2(gameHostActivity, file2, m2Var, i2Var, classLoader, resources, 1));
                                return;
                            }
                            if (reportBootGame.getError() == f.a.f841c) {
                                n0Var3.b(file2, "boot:already-armed:mods-will-not-load");
                                gameHostActivity.runOnUiThread(new v2(gameHostActivity, file2, m2Var, i2Var, classLoader, resources, 0));
                                return;
                            }
                            Log.e("CrewCore.GameHost", "game boot refused: " + reportBootGame);
                            f.a error2 = reportBootGame.getError();
                            if (error2 == null || (objValueOf3 = error2.name()) == null) {
                                objValueOf3 = Integer.valueOf(reportBootGame.errorCode);
                            }
                            n0Var3.b(file2, "boot:refused:" + objValueOf3);
                            final String string = reportBootGame.toString();
                            final int i12 = R.string.fatal_engine_title;
                            final int i13 = R.string.fatal_advice_reopen;
                            gameHostActivity.runOnUiThread(new Runnable() { // from class: a.w2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i14 = GameHostActivity.D;
                                    GameHostActivity gameHostActivity2 = gameHostActivity;
                                    if (gameHostActivity2.isFinishing() || gameHostActivity2.isDestroyed()) {
                                        return;
                                    }
                                    gameHostActivity2.n(i12, i13, string);
                                }
                            });
                            return;
                        }
                        dexClassLoader = gameHostActivity.getClassLoader();
                        classLoader = dexClassLoader;
                        if (i2Var != null) {
                            z = false;
                            dVar = gameHostActivity.createPackageContext(gameHostActivity.f769c, 0).getResources();
                            if (dVar instanceof i.d) {
                                obj2 = null;
                            } else {
                                obj2 = dVar;
                            }
                            resources = (Resources) obj2;
                        } else {
                            z = false;
                            resources = null;
                        }
                        n0 n0Var4 = n0.f305a;
                        if (resources != null) {
                            str7 = str4;
                        } else {
                            str7 = "failed";
                        }
                        n0Var4.b(file2, "gameResources:".concat(str7));
                        if (i2Var != null) {
                        }
                        file = fileG;
                        resources2 = resources;
                        if (i2Var != null) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        i.c cVar4 = new i.c("package", Boolean.valueOf(z2));
                        if (file != null) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        i.c cVar5 = new i.c("libraries", Boolean.valueOf(z3));
                        if (classLoader != null) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        i.c cVar6 = new i.c("dex", Boolean.valueOf(z4));
                        if (resources2 != null) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        List listF2 = j.l.F(cVar4, cVar5, cVar6, new i.c("resources", Boolean.valueOf(z5)));
                        arrayList2 = new ArrayList();
                        while (r0.hasNext()) {
                            if (!((Boolean) ((i.c) obj7).f1455b).booleanValue()) {
                                arrayList2.add(obj7);
                            }
                        }
                        String strS3 = j.k.S(arrayList2, ", ", new o(2), 30);
                        n0.f305a.b(file2, "host:prepare-failed:".concat(strS3));
                        final String strConcat2 = "prepare failed: ".concat(strS3);
                        final int i14 = R.string.fatal_prepare_title;
                        final int i15 = R.string.fatal_advice_reinstall_game;
                        gameHostActivity.runOnUiThread(new Runnable() { // from class: a.w2
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i16 = GameHostActivity.D;
                                GameHostActivity gameHostActivity2 = gameHostActivity;
                                if (gameHostActivity2.isFinishing() || gameHostActivity2.isDestroyed()) {
                                    return;
                                }
                                gameHostActivity2.n(i14, i15, strConcat2);
                            }
                        });
                        return;
                    }
                    str = "unity-safearea=no-metadata";
                }
                n0Var.b(file2, "window:" + str);
                if (i2Var != null) {
                    fileG = m2Var.g(i2Var);
                } else {
                    fileG = null;
                }
                if (fileG != null) {
                    str2 = "ok";
                } else {
                    str2 = r8;
                }
                n0Var.b(file2, "stageLibs:".concat(str2));
                if (i2Var == null) {
                    str3 = "plugins";
                    str4 = "ok";
                    str5 = "classLoader:not-attempted";
                } else {
                    str3 = "plugins";
                    str4 = "ok";
                    str5 = "classLoader:not-attempted";
                }
                n0.f305a.b(file2, str5);
                if (y.r.i(str5, "classLoader:app-namespace:", false)) {
                    if (i2Var != null) {
                        context = m2Var.f296a;
                        arrayListV = j.k.V(b.b.q(i2Var.f209a), i2Var.f210b);
                        arrayList = new ArrayList();
                        size = arrayListV.size();
                        i2 = 0;
                        while (i2 < size) {
                            obj = arrayListV.get(i2);
                            i2++;
                            if (((File) obj).isFile()) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            dexClassLoader = null;
                        } else {
                            String str14 = File.pathSeparator;
                            t.e.d(str14, "pathSeparator");
                            String strS4 = j.k.S(arrayList, str14, new o(1), 30);
                            File file5 = new File(context.getCacheDir(), "game-dex");
                            file5.mkdirs();
                            dexClassLoader = new DexClassLoader(strS4, file5.getAbsolutePath(), fileG2.getAbsolutePath(), context.getClassLoader());
                        }
                        n0 n0Var5 = n0.f305a;
                        if (dexClassLoader != null) {
                            str6 = "classLoader:own-namespace-fallback:mods-will-not-load";
                        } else {
                            str6 = "classLoader:failed";
                        }
                        n0Var5.b(file2, str6);
                    } else {
                        classLoader = null;
                    }
                    if (i2Var != null) {
                        z = false;
                        dVar = gameHostActivity.createPackageContext(gameHostActivity.f769c, 0).getResources();
                        if (dVar instanceof i.d) {
                            obj2 = null;
                        } else {
                            obj2 = dVar;
                        }
                        resources = (Resources) obj2;
                    } else {
                        z = false;
                        resources = null;
                    }
                    n0 n0Var6 = n0.f305a;
                    if (resources != null) {
                        str7 = str4;
                    } else {
                        str7 = "failed";
                    }
                    n0Var6.b(file2, "gameResources:".concat(str7));
                    if (i2Var != null) {
                    }
                    file = fileG;
                    resources2 = resources;
                    if (i2Var != null) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    i.c cVar7 = new i.c("package", Boolean.valueOf(z2));
                    if (file != null) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    i.c cVar8 = new i.c("libraries", Boolean.valueOf(z3));
                    if (classLoader != null) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    i.c cVar9 = new i.c("dex", Boolean.valueOf(z4));
                    if (resources2 != null) {
                        z5 = true;
                    } else {
                        z5 = z;
                    }
                    List listF3 = j.l.F(cVar7, cVar8, cVar9, new i.c("resources", Boolean.valueOf(z5)));
                    arrayList2 = new ArrayList();
                    while (r0.hasNext()) {
                        if (!((Boolean) ((i.c) obj7).f1455b).booleanValue()) {
                            arrayList2.add(obj7);
                        }
                    }
                    String strS5 = j.k.S(arrayList2, ", ", new o(2), 30);
                    n0.f305a.b(file2, "host:prepare-failed:".concat(strS5));
                    final String strConcat3 = "prepare failed: ".concat(strS5);
                    final int i16 = R.string.fatal_prepare_title;
                    final int i17 = R.string.fatal_advice_reinstall_game;
                    gameHostActivity.runOnUiThread(new Runnable() { // from class: a.w2
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i18 = GameHostActivity.D;
                            GameHostActivity gameHostActivity2 = gameHostActivity;
                            if (gameHostActivity2.isFinishing() || gameHostActivity2.isDestroyed()) {
                                return;
                            }
                            gameHostActivity2.n(i16, i17, strConcat3);
                        }
                    });
                    return;
                }
                dexClassLoader = gameHostActivity.getClassLoader();
                classLoader = dexClassLoader;
                if (i2Var != null) {
                    z = false;
                    dVar = gameHostActivity.createPackageContext(gameHostActivity.f769c, 0).getResources();
                    if (dVar instanceof i.d) {
                        obj2 = null;
                    } else {
                        obj2 = dVar;
                    }
                    resources = (Resources) obj2;
                } else {
                    z = false;
                    resources = null;
                }
                n0 n0Var7 = n0.f305a;
                if (resources != null) {
                    str7 = str4;
                } else {
                    str7 = "failed";
                }
                n0Var7.b(file2, "gameResources:".concat(str7));
                if (i2Var != null) {
                }
                file = fileG;
                resources2 = resources;
                if (i2Var != null) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                i.c cVar10 = new i.c("package", Boolean.valueOf(z2));
                if (file != null) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                i.c cVar11 = new i.c("libraries", Boolean.valueOf(z3));
                if (classLoader != null) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                i.c cVar12 = new i.c("dex", Boolean.valueOf(z4));
                if (resources2 != null) {
                    z5 = true;
                } else {
                    z5 = z;
                }
                List listF4 = j.l.F(cVar10, cVar11, cVar12, new i.c("resources", Boolean.valueOf(z5)));
                arrayList2 = new ArrayList();
                while (r0.hasNext()) {
                    if (!((Boolean) ((i.c) obj7).f1455b).booleanValue()) {
                        arrayList2.add(obj7);
                    }
                }
                String strS6 = j.k.S(arrayList2, ", ", new o(2), 30);
                n0.f305a.b(file2, "host:prepare-failed:".concat(strS6));
                final String strConcat4 = "prepare failed: ".concat(strS6);
                final int i18 = R.string.fatal_prepare_title;
                final int i19 = R.string.fatal_advice_reinstall_game;
                gameHostActivity.runOnUiThread(new Runnable() { // from class: a.w2
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i110 = GameHostActivity.D;
                        GameHostActivity gameHostActivity2 = gameHostActivity;
                        if (gameHostActivity2.isFinishing() || gameHostActivity2.isDestroyed()) {
                            return;
                        }
                        gameHostActivity2.n(i18, i19, strConcat4);
                    }
                });
                return;
            case 3:
                InteropGenService interopGenService = (InteropGenService) this.f373b;
                String str15 = (String) this.f374c;
                AtomicBoolean atomicBoolean = InteropGenService.f790a;
                File file6 = new File(str15);
                try {
                    File file7 = new File(file6, "started");
                    if (!file7.exists()) {
                        p.j.J(file7, "1", y.a.f1571a);
                        File fileB = new x6(interopGenService).b();
                        n0.f305a.a(interopGenService, "interop:service:" + new m2(interopGenService).b(new File(fileB, "runtime")));
                        NativeBootstrap.Report reportBoot = NativeBootstrap.INSTANCE.boot(fileB, new File(fileB, "runtime"), new File(fileB, "managed"), new File(new File(fileB, "BepInEx"), "plugins"), file6, "com.innersloth.spacemafia", null, 0, false);
                        try {
                            File file8 = new File(file6, "boot-report.txt");
                            f.b status2 = reportBoot.getStatus();
                            if (status2 == null || (objValueOf4 = status2.name()) == null) {
                                objValueOf4 = Integer.valueOf(reportBoot.statusCode);
                            }
                            f.a error3 = reportBoot.getError();
                            if (error3 == null || (objValueOf5 = error3.name()) == null) {
                                objValueOf5 = Integer.valueOf(reportBoot.errorCode);
                            }
                            p.j.J(file8, "status=" + objValueOf4 + "\nerror=" + objValueOf5 + "\nelapsedMs=" + reportBoot.elapsedMs + "\n", y.a.f1571a);
                            break;
                        } catch (Throwable unused) {
                        }
                    }
                    return;
                } finally {
                    Process.killProcess(Process.myPid());
                }
            case 4:
                LauncherActivity launcherActivity = (LauncherActivity) this.f373b;
                e4 e4Var = (e4) this.f374c;
                boolean z7 = LauncherActivity.f791w;
                if (launcherActivity.isFinishing() || launcherActivity.isDestroyed()) {
                    return;
                }
                boolean z8 = e4Var instanceof d4;
                Window window = launcherActivity.getWindow();
                if (z8) {
                    window.addFlags(128);
                } else {
                    window.clearFlags(128);
                }
                s3 s3Var = launcherActivity.q;
                o3 o3Var = s3Var instanceof o3 ? (o3) s3Var : null;
                if (z8) {
                    d4 d4Var = (d4) e4Var;
                    if (t.e.a(o3Var != null ? o3Var.f340a : null, d4Var.f87a)) {
                        launcherActivity.j(h.t1.a(launcherActivity.f806n, false, null, null, null, false, null, false, false, false, null, null, false, null, null, null, new h.d1(d4Var.f88b.ordinal(), d4Var.f89c), 65535));
                        return;
                    }
                    return;
                }
                if (e4Var instanceof a4) {
                    launcherActivity.q = new q3(((a4) e4Var).f30b);
                    launcherActivity.j(h.t1.a(launcherActivity.f806n, false, null, null, null, false, null, false, false, false, null, null, false, null, null, null, h.c1.f999b, 65535));
                    String string2 = launcherActivity.getString(R.string.interop_snack_adapted);
                    t.e.d(string2, "getString(...)");
                    launcherActivity.n(string2);
                    return;
                }
                if (!(e4Var instanceof b4)) {
                    if (!t.e.a(e4Var, c4.f74a)) {
                        throw new i.b();
                    }
                    return;
                }
                b4 b4Var = (b4) e4Var;
                String str16 = b4Var.f49a;
                t.e.e(str16, "key");
                if (launcherActivity.getSharedPreferences("crewcore.v3.interop", 0).getBoolean("failed:".concat(str16), false)) {
                    launcherActivity.q = new p3(t3.f455d, b4Var.f49a);
                    launcherActivity.j(h.t1.a(launcherActivity.f806n, false, null, null, null, false, null, false, false, false, null, null, false, null, null, null, new h.e1("FAILED"), 65535));
                    return;
                }
                g4 g4Var = g4.f151a;
                if (g4.f153c) {
                    launcherActivity.k(false);
                    return;
                } else {
                    launcherActivity.f810t = true;
                    return;
                }
            case 5:
                LauncherActivity launcherActivity2 = (LauncherActivity) this.f373b;
                s0 s0Var = (s0) this.f374c;
                boolean z9 = LauncherActivity.f791w;
                if (launcherActivity2.isFinishing() || launcherActivity2.isDestroyed()) {
                    return;
                }
                boolean z10 = s0Var.f424a;
                File file9 = s0Var.f425b;
                if (!z10 || file9 == null) {
                    h.t0 t0Var = launcherActivity2.f798e;
                    if (t0Var == null) {
                        t.e.g("help");
                        throw null;
                    }
                    String str17 = s0Var.f427d;
                    TextView textView = t0Var.l;
                    if (str17 == null) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(t0Var.i(R.string.help_export_failed, str17));
                        textView.setVisibility(0);
                    }
                    h.c0 c0Var = launcherActivity2.f796c;
                    if (c0Var != null) {
                        c0Var.b(h.a0.HELP, true);
                        return;
                    } else {
                        t.e.g("shell");
                        throw null;
                    }
                }
                h.t0 t0Var2 = launcherActivity2.f798e;
                if (t0Var2 == null) {
                    t.e.g("help");
                    throw null;
                }
                t0Var2.l.setVisibility(8);
                String name3 = file9.getName();
                t.e.d(name3, "getName(...)");
                String string3 = launcherActivity2.getString(R.string.logs_file_label, y.i.z(y.i.y(name3, "CrewCore-")));
                t.e.d(string3, "getString(...)");
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                DiagnosticFileProvider.Companion.getClass();
                Uri uriBuild = new Uri.Builder().scheme("content").authority(DiagnosticFileProvider.AUTHORITY).path(file9.getName()).build();
                t.e.d(uriBuild, "build(...)");
                intent.putExtra("android.intent.extra.STREAM", uriBuild);
                intent.putExtra("android.intent.extra.TITLE", string3);
                intent.putExtra("android.intent.extra.SUBJECT", string3);
                intent.addFlags(1);
                try {
                    launcherActivity2.startActivity(Intent.createChooser(intent, launcherActivity2.getString(R.string.action_share_logs)));
                    dVar2 = i.h.f1461a;
                    break;
                } catch (Throwable th14) {
                    dVar2 = new i.d(th14);
                }
                if (i.e.a(dVar2) != null) {
                    Toast.makeText(launcherActivity2, launcherActivity2.getString(R.string.logs_no_share_target), 1).show();
                    return;
                }
                return;
            case 6:
                LauncherActivity launcherActivity3 = (LauncherActivity) this.f373b;
                NativeBootstrap.Report report = (NativeBootstrap.Report) this.f374c;
                boolean z11 = LauncherActivity.f791w;
                if (launcherActivity3.isFinishing() || launcherActivity3.isDestroyed()) {
                    return;
                }
                f.b status3 = report.getStatus();
                if (status3 == null || (objValueOf6 = status3.name()) == null) {
                    objValueOf6 = Integer.valueOf(report.statusCode);
                }
                f.a error4 = report.getError();
                if (error4 == null || (objValueOf7 = error4.name()) == null) {
                    objValueOf7 = Integer.valueOf(report.errorCode);
                }
                String str18 = objValueOf6 + " / " + objValueOf7 + " (" + report.elapsedMs + " ms)";
                launcherActivity3.j(h.t1.a(launcherActivity3.f806n, false, null, null, null, false, null, NativeBootstrap.INSTANCE.isBooted(), false, false, report.getOk() ? new h.i1(str18) : new h.j1(str18), null, false, null, null, null, null, 129983));
                String string4 = launcherActivity3.getString(report.getOk() ? R.string.tools_runtime_snack_active : R.string.tools_runtime_snack_failed);
                t.e.d(string4, "getString(...)");
                launcherActivity3.n(string4);
                return;
            case 7:
                a();
                return;
            case 8:
                ((FrameLayout) this.f373b).removeView((TextView) this.f374c);
                return;
            case 9:
                ((View) this.f373b).setLayoutParams((FrameLayout.LayoutParams) this.f374c);
                return;
            case 10:
                ((h.c0) ((a2) this.f373b).f14c).f994h.removeView((FrameLayout) this.f374c);
                return;
            default:
                h.y2 y2Var = (h.y2) this.f373b;
                h.u2 u2Var = (h.u2) this.f374c;
                if (y2Var.c()) {
                    y2Var.d(u2Var);
                    return;
                }
                return;
        }
    }
}
