package a;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;
import dev.crewcore.v3.NativeBootstrap;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LauncherActivity f53b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f54c;

    public /* synthetic */ b5(LauncherActivity launcherActivity, boolean z, int i2) {
        this.f52a = i2;
        this.f53b = launcherActivity;
        this.f54c = z;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0239  */
    /* JADX WARN: Code duplicated, block: B:165:0x0382  */
    /* JADX WARN: Code duplicated, block: B:236:0x057e  */
    /* JADX WARN: Code duplicated, block: B:242:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:243:0x05d0 A[Catch: all -> 0x0601, TryCatch #0 {all -> 0x0601, blocks: (B:240:0x05b1, B:243:0x05d0, B:245:0x05d4, B:247:0x05ee), top: B:324:0x05b1 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x05d4 A[Catch: all -> 0x0601, TryCatch #0 {all -> 0x0601, blocks: (B:240:0x05b1, B:243:0x05d0, B:245:0x05d4, B:247:0x05ee), top: B:324:0x05b1 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x05ee A[Catch: all -> 0x0601, TryCatch #0 {all -> 0x0601, blocks: (B:240:0x05b1, B:243:0x05d0, B:245:0x05d4, B:247:0x05ee), top: B:324:0x05b1 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x0604  */
    /* JADX WARN: Code duplicated, block: B:265:0x061c  */
    /* JADX WARN: Code duplicated, block: B:268:0x0629  */
    /* JADX WARN: Code duplicated, block: B:271:0x0633  */
    /* JADX WARN: Code duplicated, block: B:273:0x0637  */
    /* JADX WARN: Code duplicated, block: B:274:0x0639  */
    /* JADX WARN: Code duplicated, block: B:276:0x063c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:286:0x065c  */
    /* JADX WARN: Code duplicated, block: B:292:0x06a0 A[Catch: all -> 0x06b7, TryCatch #11 {, blocks: (B:290:0x068f, B:292:0x06a0, B:294:0x06a4, B:296:0x06b1), top: B:344:0x068f }] */
    /* JADX WARN: Code duplicated, block: B:294:0x06a4 A[Catch: all -> 0x06b7, TryCatch #11 {, blocks: (B:290:0x068f, B:292:0x06a0, B:294:0x06a4, B:296:0x06b1), top: B:344:0x068f }] */
    /* JADX WARN: Code duplicated, block: B:296:0x06b1 A[Catch: all -> 0x06b7, TRY_LEAVE, TryCatch #11 {, blocks: (B:290:0x068f, B:292:0x06a0, B:294:0x06a4, B:296:0x06b1), top: B:344:0x068f }] */
    /* JADX WARN: Code duplicated, block: B:304:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:312:0x070e  */
    /* JADX WARN: Code duplicated, block: B:344:0x068f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x036f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x06b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x0608 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7, types: [a.s3, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, NoSuchAlgorithmException, IOException, InvocationTargetException {
        LauncherActivity launcherActivity;
        i.f fVar;
        String str;
        final g6 g6Var;
        w6 w6Var;
        f.d dVar;
        w6 w6Var2;
        w6 w6Var3;
        w6 w6Var4;
        int i2;
        Object dVar2;
        Object obj;
        w6 w6Var5;
        f.d dVar3;
        f.d dVar4;
        final ?? r7;
        File[] fileArrListFiles;
        int length;
        int i3;
        File file;
        Object dVar5;
        Object dVar6;
        Object dVar7;
        File[] fileArrListFiles2;
        int length2;
        int i4;
        boolean z;
        File file2;
        g6 g6Var2;
        f.d dVar8;
        String str2;
        y.d dVarB;
        File[] fileArrListFiles3;
        g6 g6VarA;
        Object dVar9;
        switch (this.f52a) {
            case 0:
                LauncherActivity launcherActivity2 = this.f53b;
                h.y2 y2Var = launcherActivity2.f803j;
                if (y2Var != null) {
                    y2Var.e(launcherActivity2.f802i, this.f54c);
                    return;
                } else {
                    t.e.g("tutorial");
                    throw null;
                }
            default:
                f.d dVar10 = f.d.f853b;
                LauncherActivity launcherActivity3 = this.f53b;
                i.f fVar2 = launcherActivity3.f807o;
                boolean z2 = LauncherActivity.f791w;
                Object obj2 = r3.f414b;
                PackageManager packageManager = launcherActivity3.getPackageManager();
                try {
                    int i5 = Build.VERSION.SDK_INT;
                    PackageInfo packageInfo = i5 >= 28 ? packageManager.getPackageInfo("com.innersloth.spacemafia", 134217728) : packageManager.getPackageInfo("com.innersloth.spacemafia", 64);
                    ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                    f.d dVar11 = f.d.f857f;
                    if (applicationInfo == null) {
                        launcherActivity = launcherActivity3;
                        fVar = fVar2;
                        str = "getName(...)";
                        g6Var = new g6(dVar11, null, 0L, null, 0L, 0L, 0, null, null, "no application info", 8184);
                    } else {
                        File file3 = new File(applicationInfo.sourceDir);
                        if (file3.isFile() && file3.canRead()) {
                            String str3 = packageInfo.versionName;
                            long longVersionCode = i5 >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
                            long length3 = file3.length();
                            String[] strArr = applicationInfo.splitSourceDirs;
                            List listK = strArr != null ? j.i.K(strArr) : null;
                            if (listK == null) {
                                listK = j.t.f1483a;
                            }
                            List list = listK;
                            long length4 = file3.length();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                try {
                                    dVar9 = Long.valueOf(new File((String) it.next()).length());
                                } catch (Throwable th) {
                                    dVar9 = new i.d(th);
                                }
                                if (dVar9 instanceof i.d) {
                                    dVar9 = 0L;
                                }
                                length4 = ((Number) dVar9).longValue() + length4;
                                break;
                            }
                            long j2 = length4;
                            launcherActivity = launcherActivity3;
                            fVar = fVar2;
                            g6 g6Var3 = new g6(dVar10, str3, longVersionCode, applicationInfo.sourceDir, j2, length3, list.size(), applicationInfo.nativeLibraryDir, i6.b(packageInfo), null, 13312);
                            f.d dVar12 = f.d.f859h;
                            if (j2 < 20971520) {
                                g6VarA = g6.a(g6Var3, dVar12, null, null, "package is " + j2 + " bytes across " + (list.size() + 1) + " file(s) (base " + length3 + "), below the plausible minimum of 20971520", 8190);
                            } else if (str3 != null && i6.f224b.a(str3)) {
                                g6VarA = g6.a(g6Var3, dVar12, null, null, "versionName marks this as a test build", 8190);
                            } else if (str3 == null || y.i.r(str3)) {
                                str = "getName(...)";
                                g6Var2 = g6.a(g6Var3, f.d.f858g, null, null, "no versionName", 8190);
                            } else {
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                ArrayList arrayList = new ArrayList(new j.g(new File[]{file3}, true));
                                String[] strArr2 = applicationInfo.splitSourceDirs;
                                if (strArr2 != null) {
                                    for (String str4 : strArr2) {
                                        arrayList.add(new File(str4));
                                    }
                                }
                                int size = arrayList.size();
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj3 = arrayList.get(i6);
                                    i6++;
                                    try {
                                        ZipFile zipFile = new ZipFile((File) obj3);
                                        try {
                                            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                                            while (enumerationEntries.hasMoreElements()) {
                                                String name = enumerationEntries.nextElement().getName();
                                                t.e.b(name);
                                                if (y.r.i(name, "lib/", false) && y.r.d(name, ".so")) {
                                                    String strF = y.i.F(name, "lib/", name);
                                                    String strI = y.i.I(strF, '/', strF);
                                                    if (strI.length() > 0) {
                                                        linkedHashSet.add(i6.a(strI));
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                            zipFile.close();
                                        } catch (Throwable th2) {
                                            try {
                                                throw th2;
                                            } catch (Throwable th3) {
                                                b.b.f(zipFile, th2);
                                                throw th3;
                                            }
                                        }
                                    } catch (Exception unused) {
                                    }
                                }
                                if (linkedHashSet.isEmpty()) {
                                    String str5 = applicationInfo.nativeLibraryDir;
                                    File file4 = str5 != null ? new File(str5) : null;
                                    if (file4 == null || !file4.isDirectory() || (fileArrListFiles3 = file4.listFiles()) == null) {
                                        str = "getName(...)";
                                    } else if (!(fileArrListFiles3.length == 0)) {
                                        String name2 = file4.getName();
                                        str = "getName(...)";
                                        t.e.d(name2, str);
                                        linkedHashSet.add(i6.a(name2));
                                    } else {
                                        str = "getName(...)";
                                    }
                                } else {
                                    str = "getName(...)";
                                }
                                List listA0 = j.k.a0(linkedHashSet);
                                g6 g6VarA2 = g6.a(g6Var3, null, listA0, null, null, 15359);
                                String[] strArr3 = Build.SUPPORTED_ABIS;
                                t.e.d(strArr3, "SUPPORTED_ABIS");
                                List listK2 = j.i.K(strArr3);
                                boolean zContains = listK2.contains("arm64-v8a");
                                f.d dVar13 = f.d.f856e;
                                f.d dVar14 = f.d.f855d;
                                f.d dVar15 = f.d.f864n;
                                if (!zContains) {
                                    dVar8 = dVar15;
                                } else if (listA0.isEmpty()) {
                                    dVar8 = dVar14;
                                } else {
                                    dVar8 = !listA0.contains("arm64-v8a") ? dVar13 : null;
                                }
                                int i7 = dVar8 == null ? -1 : h6.f204a[dVar8.ordinal()];
                                if (i7 == -1) {
                                    List listQ = b.b.q(file3);
                                    ArrayList arrayList2 = new ArrayList(j.m.K(list));
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(new File((String) it2.next()));
                                    }
                                    ArrayList arrayListV = j.k.V(listQ, arrayList2);
                                    List listF = j.l.F("assets/bin/Data/globalgamemanagers", "assets/bin/Data/data.unity3d");
                                    int size2 = arrayListV.size();
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < size2) {
                                            Object obj4 = arrayListV.get(i8);
                                            i8++;
                                            File file5 = (File) obj4;
                                            if (file5.isFile()) {
                                                try {
                                                    ZipFile zipFile2 = new ZipFile(file5);
                                                    try {
                                                        Iterator it3 = listF.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                ZipEntry entry = zipFile2.getEntry((String) it3.next());
                                                                if (entry != null) {
                                                                    InputStream inputStream = zipFile2.getInputStream(entry);
                                                                    try {
                                                                        byte[] bArr = new byte[4096];
                                                                        int i9 = 0;
                                                                        while (i9 < 4096) {
                                                                            int i10 = inputStream.read(bArr, i9, 4096 - i9);
                                                                            if (i10 > 0) {
                                                                                i9 += i10;
                                                                            } else {
                                                                                dVarB = i6.f223a.b(new String(bArr, 0, i9, y.a.f1573c));
                                                                                if (dVarB != null) {
                                                                                    try {
                                                                                        String strB = dVarB.b();
                                                                                        b.b.f(inputStream, null);
                                                                                        zipFile2.close();
                                                                                        str2 = strB;
                                                                                    } catch (Throwable th4) {
                                                                                        th = th4;
                                                                                        Throwable th5 = th;
                                                                                        try {
                                                                                            throw th5;
                                                                                        } catch (Throwable th6) {
                                                                                            b.b.f(inputStream, th5);
                                                                                            throw th6;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    b.b.f(inputStream, null);
                                                                                }
                                                                            }
                                                                        }
                                                                        dVarB = i6.f223a.b(new String(bArr, 0, i9, y.a.f1573c));
                                                                        if (dVarB != null) {
                                                                            String strB2 = dVarB.b();
                                                                            b.b.f(inputStream, null);
                                                                            zipFile2.close();
                                                                            str2 = strB2;
                                                                        } else {
                                                                            b.b.f(inputStream, null);
                                                                        }
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                    }
                                                                }
                                                            } else {
                                                                zipFile2.close();
                                                            }
                                                            continue;
                                                        }
                                                    } catch (Throwable th8) {
                                                        try {
                                                            throw th8;
                                                        } catch (Throwable th9) {
                                                            b.b.f(zipFile2, th8);
                                                            throw th9;
                                                        }
                                                    }
                                                } catch (Exception unused2) {
                                                    continue;
                                                }
                                            }
                                        } else {
                                            str2 = null;
                                        }
                                    }
                                    g6Var2 = g6.a(g6VarA2, null, null, str2, null, 12287);
                                    if (str2 == null) {
                                        g6Var2 = g6.a(g6Var2, f.d.f860i, null, null, "engine version not found in the target's own data files", 8190);
                                    }
                                } else if (i7 == 1) {
                                    g6Var2 = g6.a(g6VarA2, dVar15, null, null, "device provides ".concat(j.k.S(listK2, ", ", null, 62)), 8190);
                                } else if (i7 != 2) {
                                    g6Var2 = i7 != 3 ? g6.a(g6VarA2, dVar11, null, null, "abiVerdict returned an unexpected code", 8190) : g6.a(g6VarA2, dVar13, null, null, k.c("target provides ", j.k.S(listA0, ", ", null, 62), ", this loader requires arm64-v8a"), 8190);
                                } else {
                                    g6Var2 = g6.a(g6VarA2, dVar14, null, null, "no native libraries found", 8190);
                                }
                            }
                            g6Var = g6VarA;
                            str = "getName(...)";
                        } else {
                            launcherActivity = launcherActivity3;
                            fVar = fVar2;
                            str = "getName(...)";
                            g6Var2 = new g6(dVar11, null, 0L, applicationInfo.sourceDir, 0L, 0L, 0, null, null, "base APK is not readable", 8152);
                        }
                        g6Var = g6Var2;
                    }
                } catch (PackageManager.NameNotFoundException unused3) {
                    launcherActivity = launcherActivity3;
                    fVar = fVar2;
                    str = "getName(...)";
                    g6Var = new g6(f.d.f854c, null, 0L, null, 0L, 0L, 0, null, null, "not installed", 8188);
                }
                f.d dVar16 = g6Var.f167a;
                final LauncherActivity launcherActivity4 = launcherActivity;
                final x6 x6Var = new x6(launcherActivity4);
                final t.j jVar = new t.j();
                ArrayList arrayListD = x6Var.d();
                f.d dVar17 = f.d.f861j;
                try {
                    try {
                        try {
                            if (arrayListD != null) {
                                boolean zIsEmpty = arrayListD.isEmpty();
                                f.d dVar18 = f.d.l;
                                if (!zIsEmpty) {
                                    File fileB = x6Var.b();
                                    if (fileB.isDirectory()) {
                                        List list2 = x6.f590c;
                                        ArrayList arrayList3 = new ArrayList();
                                        for (Object obj5 : list2) {
                                            if (!new File(fileB, (String) obj5).isDirectory()) {
                                                arrayList3.add(obj5);
                                            }
                                        }
                                        w6Var = arrayList3.isEmpty() ? null : new w6(dVar18, 0, null, "missing directory: " + j.k.Q(arrayList3) + "/", 6);
                                        if (w6Var == null) {
                                            int size3 = arrayListD.size();
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < size3) {
                                                    Object obj6 = arrayListD.get(i11);
                                                    i11++;
                                                    f.c cVar = (f.c) obj6;
                                                    String str6 = cVar.f849a;
                                                    File file6 = new File(fileB, str6);
                                                    if (file6.isFile()) {
                                                        long length5 = file6.length();
                                                        dVar = dVar16;
                                                        long j3 = cVar.f851c;
                                                        f.d dVar19 = f.d.f862k;
                                                        if (length5 != j3) {
                                                            w6Var3 = new w6(dVar19, 0, null, "size differs: ".concat(str6), 6);
                                                        } else {
                                                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                                            FileInputStream fileInputStream = new FileInputStream(file6);
                                                            try {
                                                                byte[] bArr2 = new byte[65536];
                                                                ArrayList arrayList4 = arrayListD;
                                                                while (true) {
                                                                    int i12 = fileInputStream.read(bArr2);
                                                                    if (i12 > 0) {
                                                                        File file7 = fileB;
                                                                        messageDigest.update(bArr2, 0, i12);
                                                                        fileB = file7;
                                                                    } else {
                                                                        File file8 = fileB;
                                                                        fileInputStream.close();
                                                                        byte[] bArrDigest = messageDigest.digest();
                                                                        t.e.d(bArrDigest, "digest(...)");
                                                                        if (j.i.I(bArrDigest, new o(22)).equals(cVar.f850b)) {
                                                                            dVar16 = dVar;
                                                                            arrayListD = arrayList4;
                                                                            fileB = file8;
                                                                        } else {
                                                                            w6Var3 = new w6(dVar19, 0, null, "hash differs: ".concat(str6), 6);
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th10) {
                                                                try {
                                                                    throw th10;
                                                                } catch (Throwable th11) {
                                                                    b.b.f(fileInputStream, th10);
                                                                    throw th11;
                                                                }
                                                            }
                                                        }
                                                        w6Var2 = w6Var3;
                                                    } else {
                                                        w6Var = new w6(dVar18, 0, null, "missing: ".concat(str6), 6);
                                                    }
                                                } else {
                                                    dVar = dVar16;
                                                    w6Var2 = new w6(dVar10, arrayListD.size(), fileB.getAbsolutePath(), null, 8);
                                                }
                                            }
                                        }
                                    } else {
                                        w6Var4 = new w6(dVar17, 0, null, "payload is not installed yet", 6);
                                    }
                                    jVar.f1547a = w6Var2;
                                    if (x6Var.d() != null && LauncherActivity.f793y.contains(((w6) jVar.f1547a).f525a)) {
                                        t.i iVar = new t.i();
                                        iVar.f1546a = -1;
                                        jVar.f1547a = x6Var.c(new f5(iVar, launcherActivity4));
                                    }
                                    ((s1) fVar.a()).c();
                                    s1 s1Var = (s1) fVar.a();
                                    s1Var.getClass();
                                    File fileB2 = s1Var.b();
                                    t.e.d(s1Var.f430a.getFilesDir(), "getFilesDir(...)");
                                    fileArrListFiles2 = new File(fileB2, "BepInEx/plugins").listFiles();
                                    if (fileArrListFiles2 == null) {
                                        i2 = 0;
                                        z = false;
                                    } else {
                                        length2 = fileArrListFiles2.length;
                                        i4 = 0;
                                        while (true) {
                                            if (i4 < length2) {
                                                file2 = fileArrListFiles2[i4];
                                                String name3 = file2.getName();
                                                t.e.d(name3, str);
                                                String lowerCase = name3.toLowerCase(Locale.ROOT);
                                                t.e.d(lowerCase, "toLowerCase(...)");
                                                if (!file2.isFile() && y.r.d(lowerCase, ".dll")) {
                                                    i2 = 0;
                                                    try {
                                                        if (y.i.j(lowerCase, "modmenucrew", false)) {
                                                            z = true;
                                                        }
                                                    } catch (Throwable th12) {
                                                        th = th12;
                                                        dVar2 = new i.d(th);
                                                    }
                                                }
                                                i4++;
                                            } else {
                                                i2 = 0;
                                                z = false;
                                            }
                                        }
                                    }
                                    dVar2 = Boolean.valueOf(z);
                                    obj = Boolean.FALSE;
                                    if (dVar2 instanceof i.d) {
                                        dVar2 = obj;
                                    }
                                    final boolean zBooleanValue = ((Boolean) dVar2).booleanValue();
                                    w6Var5 = (w6) jVar.f1547a;
                                    if (dVar != dVar10 || LauncherActivity.z.contains(dVar)) {
                                        dVar3 = w6Var5.f525a;
                                        if (dVar3 != dVar10) {
                                            dVar4 = dVar3;
                                        } else {
                                            dVar4 = null;
                                        }
                                    } else {
                                        dVar4 = dVar;
                                    }
                                    if (dVar4 == null && dVar == dVar10 && ((w6) jVar.f1547a).f525a == dVar10) {
                                        try {
                                            dVar7 = n1.G(launcherActivity4, g6Var, x6Var.b());
                                        } catch (Throwable th13) {
                                            dVar7 = new i.d(th13);
                                        }
                                        if (!(dVar7 instanceof i.d)) {
                                            obj2 = dVar7;
                                        }
                                        obj2 = (s3) obj2;
                                        break;
                                    }
                                    r7 = obj2;
                                    n0.f305a.b(x6Var.b(), "interop:plan=" + LauncherActivity.b(r7) + ":installed=" + g6Var.f171e);
                                    if (r7.equals(r3.f413a)) {
                                        fileArrListFiles = new File(launcherActivity4.getFilesDir(), "interop-generated").listFiles();
                                        if (fileArrListFiles != null) {
                                            length = fileArrListFiles.length;
                                            for (i3 = i2; i3 < length; i3++) {
                                                file = fileArrListFiles[i3];
                                                if (!t.e.a(file.getName(), null)) {
                                                    p.j.D(file);
                                                }
                                            }
                                        }
                                    }
                                    y.g gVar = w.f515a;
                                    q qVarH = w.h(x6Var.b());
                                    dVar5 = w.a(new q(qVarH.f366a, qVarH.f367b, qVarH.f368c, qVarH.f369d, qVarH.f370e, n1.f(launcherActivity4)));
                                    if (dVar5 instanceof i.d) {
                                        dVar5 = null;
                                    }
                                    final v vVar = (v) dVar5;
                                    dVar6 = new q5(new r1(launcherActivity4)).c();
                                    if (dVar6 instanceof i.d) {
                                        dVar6 = null;
                                    }
                                    final p5 p5Var = (p5) dVar6;
                                    final boolean z3 = this.f54c;
                                    final f.d dVar20 = dVar4;
                                    launcherActivity4.runOnUiThread(new Runnable() { // from class: a.g5
                                        /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
                                        /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
                                        /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
                                        /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
                                        /* JADX WARN: Code duplicated, block: B:38:0x00ce  */
                                        /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
                                        /* JADX WARN: Code duplicated, block: B:43:0x00f2 A[DONT_INVERT] */
                                        /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
                                        /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
                                        /* JADX WARN: Code duplicated, block: B:47:0x00fe  */
                                        /* JADX WARN: Code duplicated, block: B:48:0x0102  */
                                        /* JADX WARN: Code duplicated, block: B:57:0x0117  */
                                        /* JADX WARN: Code duplicated, block: B:61:0x012c  */
                                        /* JADX WARN: Code duplicated, block: B:63:0x0131  */
                                        /* JADX WARN: Code duplicated, block: B:64:0x0134  */
                                        /* JADX WARN: Code duplicated, block: B:72:0x0166  */
                                        /* JADX WARN: Code duplicated, block: B:79:0x0180  */
                                        /* JADX WARN: Code duplicated, block: B:89:0x01a1  */
                                        /* JADX WARN: Code duplicated, block: B:90:0x01a4  */
                                        /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            b.b e1Var;
                                            b.b d1Var;
                                            boolean z4;
                                            n5 n5Var;
                                            boolean z5;
                                            final o3 o3Var;
                                            final File fileB3;
                                            u3 u3VarM;
                                            String strB3;
                                            b.b bVarB;
                                            int i13;
                                            n5 n5Var2;
                                            final LauncherActivity launcherActivity5 = launcherActivity4;
                                            s3 s3Var = r7;
                                            t.j jVar2 = jVar;
                                            p5 p5Var2 = p5Var;
                                            final g6 g6Var4 = g6Var;
                                            f.d dVar21 = dVar20;
                                            boolean z6 = zBooleanValue;
                                            v vVar2 = vVar;
                                            boolean z7 = z3;
                                            x6 x6Var2 = x6Var;
                                            r3 r3Var = r3.f413a;
                                            boolean z8 = false;
                                            launcherActivity5.f808p = false;
                                            if (launcherActivity5.isFinishing() || launcherActivity5.isDestroyed()) {
                                                return;
                                            }
                                            launcherActivity5.q = s3Var;
                                            h.t1 t1Var = launcherActivity5.f806n;
                                            if (s3Var.equals(r3.f414b)) {
                                                e1Var = h.g1.f1058b;
                                            } else {
                                                if (!s3Var.equals(r3Var)) {
                                                    if (s3Var instanceof q3) {
                                                        e1Var = h.c1.f999b;
                                                    } else {
                                                        if (s3Var instanceof o3) {
                                                            g4 g4Var = g4.f151a;
                                                            e4 e4Var = g4.f152b;
                                                            if (e4Var instanceof d4) {
                                                                d4 d4Var = (d4) e4Var;
                                                                if (t.e.a(d4Var.f87a, ((o3) s3Var).f340a)) {
                                                                    z6 = z6;
                                                                    vVar2 = vVar2;
                                                                    d1Var = new h.d1(d4Var.f88b.ordinal(), d4Var.f89c);
                                                                    z8 = false;
                                                                }
                                                            }
                                                            z8 = false;
                                                            e1Var = new h.d1(0, System.currentTimeMillis());
                                                        } else {
                                                            if (!(s3Var instanceof p3)) {
                                                                throw new i.b();
                                                            }
                                                            e1Var = new h.e1(((p3) s3Var).f356a.name());
                                                        }
                                                        d1Var = e1Var;
                                                    }
                                                    w6 w6Var6 = (w6) jVar2.f1547a;
                                                    NativeBootstrap nativeBootstrap = NativeBootstrap.INSTANCE;
                                                    boolean zIsAvailable = nativeBootstrap.isAvailable();
                                                    String loadFailure = nativeBootstrap.getLoadFailure();
                                                    boolean zIsBooted = nativeBootstrap.isBooted();
                                                    if (p5Var2 != null) {
                                                        z4 = p5Var2.f360a;
                                                    } else {
                                                        z4 = z8;
                                                    }
                                                    if (p5Var2 != null) {
                                                        List list3 = q5.f379c;
                                                        if (p5Var2.f360a) {
                                                            n5Var2 = n5.f329b;
                                                        } else {
                                                            n5Var2 = n5.f328a;
                                                        }
                                                        n5Var = n5Var2;
                                                    } else {
                                                        n5Var = null;
                                                    }
                                                    z5 = z8;
                                                    launcherActivity5.j(h.t1.a(t1Var, false, g6Var4, w6Var6, dVar21, zIsAvailable, loadFailure, zIsBooted, false, z6, null, vVar2, z4, n5Var, null, LauncherActivity.i(), d1Var, 1664));
                                                    if (z7) {
                                                        if (dVar21 != null) {
                                                            bVarB = null;
                                                        } else {
                                                            bVarB = launcherActivity5.f806n.b();
                                                        }
                                                        if (bVarB == null) {
                                                            i13 = R.string.checks_action_required;
                                                        } else if (!(bVarB instanceof h.s1) || (bVarB instanceof h.o1)) {
                                                            i13 = R.string.checks_passed_untested;
                                                        } else {
                                                            i13 = bVarB instanceof h.n1 ? R.string.interop_snack_adapting : R.string.checks_passed;
                                                        }
                                                        String string = launcherActivity5.getString(i13);
                                                        t.e.d(string, "getString(...)");
                                                        launcherActivity5.n(string);
                                                    }
                                                    s3 s3Var2 = launcherActivity5.q;
                                                    o3Var = s3Var2 instanceof o3 ? (o3) s3Var2 : null;
                                                    if (o3Var == null) {
                                                        g4 g4Var2 = g4.f151a;
                                                        if (!(g4.f152b instanceof d4) && (u3VarM = n1.M((fileB3 = new x6(launcherActivity5).b()))) != null) {
                                                            final String str7 = u3VarM.f482c;
                                                            new Thread(new Runnable() { // from class: a.i5
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    Object dVar22;
                                                                    LauncherActivity launcherActivity6 = launcherActivity5;
                                                                    boolean z9 = LauncherActivity.f791w;
                                                                    try {
                                                                        dVar22 = n1.n(launcherActivity6);
                                                                    } catch (Throwable th14) {
                                                                        dVar22 = new i.d(th14);
                                                                    }
                                                                    if (dVar22 instanceof i.d) {
                                                                        dVar22 = null;
                                                                    }
                                                                    launcherActivity6.runOnUiThread(new v2((n3) dVar22, launcherActivity6, fileB3, o3Var, str7, g6Var4));
                                                                }
                                                            }, "crewcore-interop-fingerprint").start();
                                                        }
                                                    }
                                                    if (launcherActivity5.r) {
                                                        launcherActivity5.r = z5;
                                                        if (dVar21 == null && (s3Var instanceof q3)) {
                                                            n0.f305a.b(x6Var2.b(), "interop:restart:play");
                                                            launcherActivity5.f();
                                                        }
                                                    }
                                                    if (launcherActivity5.f809s) {
                                                        launcherActivity5.f809s = z5;
                                                        if (dVar21 != null && (s3Var.equals(r3Var) || (s3Var instanceof q3))) {
                                                            launcherActivity5.l(SystemClock.elapsedRealtime() + 15000);
                                                            return;
                                                        }
                                                        n0 n0Var = n0.f305a;
                                                        File fileB4 = x6Var2.b();
                                                        if (dVar21 != null) {
                                                            strB3 = "blocked";
                                                        } else {
                                                            strB3 = LauncherActivity.b(s3Var);
                                                        }
                                                        n0Var.b(fileB4, "resume:stay:" + strB3);
                                                    }
                                                }
                                                e1Var = h.f1.f1040b;
                                            }
                                            d1Var = e1Var;
                                            w6 w6Var7 = (w6) jVar2.f1547a;
                                            NativeBootstrap nativeBootstrap2 = NativeBootstrap.INSTANCE;
                                            boolean zIsAvailable2 = nativeBootstrap2.isAvailable();
                                            String loadFailure2 = nativeBootstrap2.getLoadFailure();
                                            boolean zIsBooted2 = nativeBootstrap2.isBooted();
                                            if (p5Var2 != null) {
                                                z4 = p5Var2.f360a;
                                            } else {
                                                z4 = z8;
                                            }
                                            if (p5Var2 != null) {
                                                List list4 = q5.f379c;
                                                if (p5Var2.f360a) {
                                                    n5Var2 = n5.f329b;
                                                } else {
                                                    n5Var2 = n5.f328a;
                                                }
                                                n5Var = n5Var2;
                                            } else {
                                                n5Var = null;
                                            }
                                            z5 = z8;
                                            launcherActivity5.j(h.t1.a(t1Var, false, g6Var4, w6Var7, dVar21, zIsAvailable2, loadFailure2, zIsBooted2, false, z6, null, vVar2, z4, n5Var, null, LauncherActivity.i(), d1Var, 1664));
                                            if (z7) {
                                                if (dVar21 != null) {
                                                    bVarB = null;
                                                } else {
                                                    bVarB = launcherActivity5.f806n.b();
                                                }
                                                if (bVarB == null) {
                                                    i13 = R.string.checks_action_required;
                                                } else if (bVarB instanceof h.s1) {
                                                    i13 = R.string.checks_passed_untested;
                                                } else {
                                                    i13 = R.string.checks_passed_untested;
                                                }
                                                String string2 = launcherActivity5.getString(i13);
                                                t.e.d(string2, "getString(...)");
                                                launcherActivity5.n(string2);
                                            }
                                            s3 s3Var3 = launcherActivity5.q;
                                            if (s3Var3 instanceof o3) {
                                            }
                                            if (o3Var == null) {
                                                g4 g4Var3 = g4.f151a;
                                                if (!(g4.f152b instanceof d4)) {
                                                    final String str8 = u3VarM.f482c;
                                                    new Thread(new Runnable() { // from class: a.i5
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            Object dVar22;
                                                            LauncherActivity launcherActivity6 = launcherActivity5;
                                                            boolean z9 = LauncherActivity.f791w;
                                                            try {
                                                                dVar22 = n1.n(launcherActivity6);
                                                            } catch (Throwable th14) {
                                                                dVar22 = new i.d(th14);
                                                            }
                                                            if (dVar22 instanceof i.d) {
                                                                dVar22 = null;
                                                            }
                                                            launcherActivity6.runOnUiThread(new v2((n3) dVar22, launcherActivity6, fileB3, o3Var, str8, g6Var4));
                                                        }
                                                    }, "crewcore-interop-fingerprint").start();
                                                }
                                            }
                                            if (launcherActivity5.r) {
                                                launcherActivity5.r = z5;
                                                if (dVar21 == null) {
                                                    n0.f305a.b(x6Var2.b(), "interop:restart:play");
                                                    launcherActivity5.f();
                                                }
                                            }
                                            if (launcherActivity5.f809s) {
                                                launcherActivity5.f809s = z5;
                                                if (dVar21 != null) {
                                                }
                                                n0 n0Var2 = n0.f305a;
                                                File fileB5 = x6Var2.b();
                                                if (dVar21 != null) {
                                                    strB3 = "blocked";
                                                } else {
                                                    strB3 = LauncherActivity.b(s3Var);
                                                }
                                                n0Var2.b(fileB5, "resume:stay:" + strB3);
                                            }
                                        }
                                    });
                                    return;
                                }
                                w6Var = new w6(dVar18, 0, null, "manifest lists zero files", 6);
                                dVar = dVar16;
                                w6Var2 = w6Var;
                                jVar.f1547a = w6Var2;
                                if (x6Var.d() != null) {
                                    t.i iVar2 = new t.i();
                                    iVar2.f1546a = -1;
                                    jVar.f1547a = x6Var.c(new f5(iVar2, launcherActivity4));
                                }
                                ((s1) fVar.a()).c();
                                s1 s1Var2 = (s1) fVar.a();
                                s1Var2.getClass();
                                File fileB3 = s1Var2.b();
                                t.e.d(s1Var2.f430a.getFilesDir(), "getFilesDir(...)");
                                fileArrListFiles2 = new File(fileB3, "BepInEx/plugins").listFiles();
                                if (fileArrListFiles2 == null) {
                                    i2 = 0;
                                    z = false;
                                } else {
                                    length2 = fileArrListFiles2.length;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < length2) {
                                            file2 = fileArrListFiles2[i4];
                                            String name4 = file2.getName();
                                            t.e.d(name4, str);
                                            String lowerCase2 = name4.toLowerCase(Locale.ROOT);
                                            t.e.d(lowerCase2, "toLowerCase(...)");
                                            if (!file2.isFile()) {
                                            }
                                            i4++;
                                        } else {
                                            i2 = 0;
                                            z = false;
                                        }
                                    }
                                }
                                dVar2 = Boolean.valueOf(z);
                                obj = Boolean.FALSE;
                                if (dVar2 instanceof i.d) {
                                    dVar2 = obj;
                                }
                                final boolean zBooleanValue2 = ((Boolean) dVar2).booleanValue();
                                w6Var5 = (w6) jVar.f1547a;
                                if (dVar != dVar10) {
                                    dVar3 = w6Var5.f525a;
                                    if (dVar3 != dVar10) {
                                        dVar4 = dVar3;
                                    } else {
                                        dVar4 = null;
                                    }
                                } else {
                                    dVar3 = w6Var5.f525a;
                                    if (dVar3 != dVar10) {
                                        dVar4 = dVar3;
                                    } else {
                                        dVar4 = null;
                                    }
                                }
                                if (dVar4 == null) {
                                    dVar7 = n1.G(launcherActivity4, g6Var, x6Var.b());
                                    if (!(dVar7 instanceof i.d)) {
                                        obj2 = dVar7;
                                    }
                                    obj2 = (s3) obj2;
                                }
                                r7 = obj2;
                                n0.f305a.b(x6Var.b(), "interop:plan=" + LauncherActivity.b(r7) + ":installed=" + g6Var.f171e);
                                if (r7.equals(r3.f413a)) {
                                    fileArrListFiles = new File(launcherActivity4.getFilesDir(), "interop-generated").listFiles();
                                    if (fileArrListFiles != null) {
                                        length = fileArrListFiles.length;
                                        while (i3 < length) {
                                            file = fileArrListFiles[i3];
                                            if (!t.e.a(file.getName(), null)) {
                                                p.j.D(file);
                                            }
                                        }
                                    }
                                }
                                y.g gVar2 = w.f515a;
                                q qVarH2 = w.h(x6Var.b());
                                dVar5 = w.a(new q(qVarH2.f366a, qVarH2.f367b, qVarH2.f368c, qVarH2.f369d, qVarH2.f370e, n1.f(launcherActivity4)));
                                if (dVar5 instanceof i.d) {
                                    dVar5 = null;
                                }
                                final v vVar2 = (v) dVar5;
                                dVar6 = new q5(new r1(launcherActivity4)).c();
                                if (dVar6 instanceof i.d) {
                                    dVar6 = null;
                                }
                                final p5 p5Var2 = (p5) dVar6;
                                final boolean z4 = this.f54c;
                                final f.d dVar21 = dVar4;
                                launcherActivity4.runOnUiThread(new Runnable() { // from class: a.g5
                                    /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
                                    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
                                    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
                                    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
                                    /* JADX WARN: Code duplicated, block: B:38:0x00ce  */
                                    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
                                    /* JADX WARN: Code duplicated, block: B:43:0x00f2 A[DONT_INVERT] */
                                    /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
                                    /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
                                    /* JADX WARN: Code duplicated, block: B:47:0x00fe  */
                                    /* JADX WARN: Code duplicated, block: B:48:0x0102  */
                                    /* JADX WARN: Code duplicated, block: B:57:0x0117  */
                                    /* JADX WARN: Code duplicated, block: B:61:0x012c  */
                                    /* JADX WARN: Code duplicated, block: B:63:0x0131  */
                                    /* JADX WARN: Code duplicated, block: B:64:0x0134  */
                                    /* JADX WARN: Code duplicated, block: B:72:0x0166  */
                                    /* JADX WARN: Code duplicated, block: B:79:0x0180  */
                                    /* JADX WARN: Code duplicated, block: B:89:0x01a1  */
                                    /* JADX WARN: Code duplicated, block: B:90:0x01a4  */
                                    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        b.b e1Var;
                                        b.b d1Var;
                                        boolean z5;
                                        n5 n5Var;
                                        boolean z6;
                                        final o3 o3Var;
                                        final File fileB4;
                                        u3 u3VarM;
                                        String strB3;
                                        b.b bVarB;
                                        int i13;
                                        n5 n5Var2;
                                        final LauncherActivity launcherActivity5 = launcherActivity4;
                                        s3 s3Var = r7;
                                        t.j jVar2 = jVar;
                                        p5 p5Var3 = p5Var2;
                                        final g6 g6Var4 = g6Var;
                                        f.d dVar22 = dVar21;
                                        boolean z7 = zBooleanValue2;
                                        v vVar3 = vVar2;
                                        boolean z8 = z4;
                                        x6 x6Var2 = x6Var;
                                        r3 r3Var = r3.f413a;
                                        boolean z9 = false;
                                        launcherActivity5.f808p = false;
                                        if (launcherActivity5.isFinishing() || launcherActivity5.isDestroyed()) {
                                            return;
                                        }
                                        launcherActivity5.q = s3Var;
                                        h.t1 t1Var = launcherActivity5.f806n;
                                        if (s3Var.equals(r3.f414b)) {
                                            e1Var = h.g1.f1058b;
                                        } else {
                                            if (!s3Var.equals(r3Var)) {
                                                if (s3Var instanceof q3) {
                                                    e1Var = h.c1.f999b;
                                                } else {
                                                    if (s3Var instanceof o3) {
                                                        g4 g4Var = g4.f151a;
                                                        e4 e4Var = g4.f152b;
                                                        if (e4Var instanceof d4) {
                                                            d4 d4Var = (d4) e4Var;
                                                            if (t.e.a(d4Var.f87a, ((o3) s3Var).f340a)) {
                                                                z7 = z7;
                                                                vVar3 = vVar3;
                                                                d1Var = new h.d1(d4Var.f88b.ordinal(), d4Var.f89c);
                                                                z9 = false;
                                                            }
                                                        }
                                                        z9 = false;
                                                        e1Var = new h.d1(0, System.currentTimeMillis());
                                                    } else {
                                                        if (!(s3Var instanceof p3)) {
                                                            throw new i.b();
                                                        }
                                                        e1Var = new h.e1(((p3) s3Var).f356a.name());
                                                    }
                                                    d1Var = e1Var;
                                                }
                                                w6 w6Var7 = (w6) jVar2.f1547a;
                                                NativeBootstrap nativeBootstrap2 = NativeBootstrap.INSTANCE;
                                                boolean zIsAvailable2 = nativeBootstrap2.isAvailable();
                                                String loadFailure2 = nativeBootstrap2.getLoadFailure();
                                                boolean zIsBooted2 = nativeBootstrap2.isBooted();
                                                if (p5Var3 != null) {
                                                    z5 = p5Var3.f360a;
                                                } else {
                                                    z5 = z9;
                                                }
                                                if (p5Var3 != null) {
                                                    List list4 = q5.f379c;
                                                    if (p5Var3.f360a) {
                                                        n5Var2 = n5.f329b;
                                                    } else {
                                                        n5Var2 = n5.f328a;
                                                    }
                                                    n5Var = n5Var2;
                                                } else {
                                                    n5Var = null;
                                                }
                                                z6 = z9;
                                                launcherActivity5.j(h.t1.a(t1Var, false, g6Var4, w6Var7, dVar22, zIsAvailable2, loadFailure2, zIsBooted2, false, z7, null, vVar3, z5, n5Var, null, LauncherActivity.i(), d1Var, 1664));
                                                if (z8) {
                                                    if (dVar22 != null) {
                                                        bVarB = null;
                                                    } else {
                                                        bVarB = launcherActivity5.f806n.b();
                                                    }
                                                    if (bVarB == null) {
                                                        i13 = R.string.checks_action_required;
                                                    } else if (!(bVarB instanceof h.s1) || (bVarB instanceof h.o1)) {
                                                        i13 = R.string.checks_passed_untested;
                                                    } else {
                                                        i13 = bVarB instanceof h.n1 ? R.string.interop_snack_adapting : R.string.checks_passed;
                                                    }
                                                    String string2 = launcherActivity5.getString(i13);
                                                    t.e.d(string2, "getString(...)");
                                                    launcherActivity5.n(string2);
                                                }
                                                s3 s3Var3 = launcherActivity5.q;
                                                o3Var = s3Var3 instanceof o3 ? (o3) s3Var3 : null;
                                                if (o3Var == null) {
                                                    g4 g4Var3 = g4.f151a;
                                                    if (!(g4.f152b instanceof d4) && (u3VarM = n1.M((fileB4 = new x6(launcherActivity5).b()))) != null) {
                                                        final String str8 = u3VarM.f482c;
                                                        new Thread(new Runnable() { // from class: a.i5
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                Object dVar23;
                                                                LauncherActivity launcherActivity6 = launcherActivity5;
                                                                boolean z10 = LauncherActivity.f791w;
                                                                try {
                                                                    dVar23 = n1.n(launcherActivity6);
                                                                } catch (Throwable th14) {
                                                                    dVar23 = new i.d(th14);
                                                                }
                                                                if (dVar23 instanceof i.d) {
                                                                    dVar23 = null;
                                                                }
                                                                launcherActivity6.runOnUiThread(new v2((n3) dVar23, launcherActivity6, fileB4, o3Var, str8, g6Var4));
                                                            }
                                                        }, "crewcore-interop-fingerprint").start();
                                                    }
                                                }
                                                if (launcherActivity5.r) {
                                                    launcherActivity5.r = z6;
                                                    if (dVar22 == null && (s3Var instanceof q3)) {
                                                        n0.f305a.b(x6Var2.b(), "interop:restart:play");
                                                        launcherActivity5.f();
                                                    }
                                                }
                                                if (launcherActivity5.f809s) {
                                                    launcherActivity5.f809s = z6;
                                                    if (dVar22 != null && (s3Var.equals(r3Var) || (s3Var instanceof q3))) {
                                                        launcherActivity5.l(SystemClock.elapsedRealtime() + 15000);
                                                        return;
                                                    }
                                                    n0 n0Var2 = n0.f305a;
                                                    File fileB5 = x6Var2.b();
                                                    if (dVar22 != null) {
                                                        strB3 = "blocked";
                                                    } else {
                                                        strB3 = LauncherActivity.b(s3Var);
                                                    }
                                                    n0Var2.b(fileB5, "resume:stay:" + strB3);
                                                }
                                            }
                                            e1Var = h.f1.f1040b;
                                        }
                                        d1Var = e1Var;
                                        w6 w6Var8 = (w6) jVar2.f1547a;
                                        NativeBootstrap nativeBootstrap3 = NativeBootstrap.INSTANCE;
                                        boolean zIsAvailable3 = nativeBootstrap3.isAvailable();
                                        String loadFailure3 = nativeBootstrap3.getLoadFailure();
                                        boolean zIsBooted3 = nativeBootstrap3.isBooted();
                                        if (p5Var3 != null) {
                                            z5 = p5Var3.f360a;
                                        } else {
                                            z5 = z9;
                                        }
                                        if (p5Var3 != null) {
                                            List list5 = q5.f379c;
                                            if (p5Var3.f360a) {
                                                n5Var2 = n5.f329b;
                                            } else {
                                                n5Var2 = n5.f328a;
                                            }
                                            n5Var = n5Var2;
                                        } else {
                                            n5Var = null;
                                        }
                                        z6 = z9;
                                        launcherActivity5.j(h.t1.a(t1Var, false, g6Var4, w6Var8, dVar22, zIsAvailable3, loadFailure3, zIsBooted3, false, z7, null, vVar3, z5, n5Var, null, LauncherActivity.i(), d1Var, 1664));
                                        if (z8) {
                                            if (dVar22 != null) {
                                                bVarB = null;
                                            } else {
                                                bVarB = launcherActivity5.f806n.b();
                                            }
                                            if (bVarB == null) {
                                                i13 = R.string.checks_action_required;
                                            } else if (bVarB instanceof h.s1) {
                                                i13 = R.string.checks_passed_untested;
                                            } else {
                                                i13 = R.string.checks_passed_untested;
                                            }
                                            String string3 = launcherActivity5.getString(i13);
                                            t.e.d(string3, "getString(...)");
                                            launcherActivity5.n(string3);
                                        }
                                        s3 s3Var4 = launcherActivity5.q;
                                        if (s3Var4 instanceof o3) {
                                        }
                                        if (o3Var == null) {
                                            g4 g4Var4 = g4.f151a;
                                            if (!(g4.f152b instanceof d4)) {
                                                final String str9 = u3VarM.f482c;
                                                new Thread(new Runnable() { // from class: a.i5
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        Object dVar23;
                                                        LauncherActivity launcherActivity6 = launcherActivity5;
                                                        boolean z10 = LauncherActivity.f791w;
                                                        try {
                                                            dVar23 = n1.n(launcherActivity6);
                                                        } catch (Throwable th14) {
                                                            dVar23 = new i.d(th14);
                                                        }
                                                        if (dVar23 instanceof i.d) {
                                                            dVar23 = null;
                                                        }
                                                        launcherActivity6.runOnUiThread(new v2((n3) dVar23, launcherActivity6, fileB4, o3Var, str9, g6Var4));
                                                    }
                                                }, "crewcore-interop-fingerprint").start();
                                            }
                                        }
                                        if (launcherActivity5.r) {
                                            launcherActivity5.r = z6;
                                            if (dVar22 == null) {
                                                n0.f305a.b(x6Var2.b(), "interop:restart:play");
                                                launcherActivity5.f();
                                            }
                                        }
                                        if (launcherActivity5.f809s) {
                                            launcherActivity5.f809s = z6;
                                            if (dVar22 != null) {
                                            }
                                            n0 n0Var3 = n0.f305a;
                                            File fileB6 = x6Var2.b();
                                            if (dVar22 != null) {
                                                strB3 = "blocked";
                                            } else {
                                                strB3 = LauncherActivity.b(s3Var);
                                            }
                                            n0Var3.b(fileB6, "resume:stay:" + strB3);
                                        }
                                    }
                                });
                                return;
                            }
                            w6Var4 = new w6(dVar17, 0, null, "no payload manifest in this build", 6);
                            y.g gVar3 = w.f515a;
                            q qVarH3 = w.h(x6Var.b());
                            dVar5 = w.a(new q(qVarH3.f366a, qVarH3.f367b, qVarH3.f368c, qVarH3.f369d, qVarH3.f370e, n1.f(launcherActivity4)));
                        } catch (Throwable th14) {
                            dVar5 = new i.d(th14);
                        }
                        dVar6 = new q5(new r1(launcherActivity4)).c();
                    } catch (Throwable th15) {
                        dVar6 = new i.d(th15);
                    }
                    File fileB4 = s1Var2.b();
                    t.e.d(s1Var2.f430a.getFilesDir(), "getFilesDir(...)");
                    fileArrListFiles2 = new File(fileB4, "BepInEx/plugins").listFiles();
                    if (fileArrListFiles2 == null) {
                        i2 = 0;
                        z = false;
                    } else {
                        length2 = fileArrListFiles2.length;
                        i4 = 0;
                        while (true) {
                            if (i4 < length2) {
                                file2 = fileArrListFiles2[i4];
                                String name5 = file2.getName();
                                t.e.d(name5, str);
                                String lowerCase3 = name5.toLowerCase(Locale.ROOT);
                                t.e.d(lowerCase3, "toLowerCase(...)");
                                if (!file2.isFile()) {
                                }
                                i4++;
                            } else {
                                i2 = 0;
                                z = false;
                            }
                        }
                    }
                    dVar2 = Boolean.valueOf(z);
                    break;
                } catch (Throwable th16) {
                    th = th16;
                    i2 = 0;
                }
                dVar = dVar16;
                w6Var2 = w6Var4;
                jVar.f1547a = w6Var2;
                if (x6Var.d() != null) {
                    t.i iVar3 = new t.i();
                    iVar3.f1546a = -1;
                    jVar.f1547a = x6Var.c(new f5(iVar3, launcherActivity4));
                }
                ((s1) fVar.a()).c();
                s1 s1Var3 = (s1) fVar.a();
                s1Var3.getClass();
                obj = Boolean.FALSE;
                if (dVar2 instanceof i.d) {
                    dVar2 = obj;
                }
                final boolean zBooleanValue3 = ((Boolean) dVar2).booleanValue();
                w6Var5 = (w6) jVar.f1547a;
                if (dVar != dVar10) {
                    dVar3 = w6Var5.f525a;
                    if (dVar3 != dVar10) {
                        dVar4 = dVar3;
                    } else {
                        dVar4 = null;
                    }
                } else {
                    dVar3 = w6Var5.f525a;
                    if (dVar3 != dVar10) {
                        dVar4 = dVar3;
                    } else {
                        dVar4 = null;
                    }
                }
                if (dVar4 == null) {
                    dVar7 = n1.G(launcherActivity4, g6Var, x6Var.b());
                    if (!(dVar7 instanceof i.d)) {
                        obj2 = dVar7;
                    }
                    obj2 = (s3) obj2;
                }
                r7 = obj2;
                n0.f305a.b(x6Var.b(), "interop:plan=" + LauncherActivity.b(r7) + ":installed=" + g6Var.f171e);
                if (r7.equals(r3.f413a)) {
                    fileArrListFiles = new File(launcherActivity4.getFilesDir(), "interop-generated").listFiles();
                    if (fileArrListFiles != null) {
                        length = fileArrListFiles.length;
                        while (i3 < length) {
                            file = fileArrListFiles[i3];
                            if (!t.e.a(file.getName(), null)) {
                                p.j.D(file);
                            }
                        }
                    }
                }
                if (dVar5 instanceof i.d) {
                    dVar5 = null;
                }
                final v vVar3 = (v) dVar5;
                if (dVar6 instanceof i.d) {
                    dVar6 = null;
                }
                final p5 p5Var3 = (p5) dVar6;
                final boolean z5 = this.f54c;
                final f.d dVar22 = dVar4;
                launcherActivity4.runOnUiThread(new Runnable() { // from class: a.g5
                    /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
                    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
                    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
                    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
                    /* JADX WARN: Code duplicated, block: B:38:0x00ce  */
                    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
                    /* JADX WARN: Code duplicated, block: B:43:0x00f2 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
                    /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
                    /* JADX WARN: Code duplicated, block: B:47:0x00fe  */
                    /* JADX WARN: Code duplicated, block: B:48:0x0102  */
                    /* JADX WARN: Code duplicated, block: B:57:0x0117  */
                    /* JADX WARN: Code duplicated, block: B:61:0x012c  */
                    /* JADX WARN: Code duplicated, block: B:63:0x0131  */
                    /* JADX WARN: Code duplicated, block: B:64:0x0134  */
                    /* JADX WARN: Code duplicated, block: B:72:0x0166  */
                    /* JADX WARN: Code duplicated, block: B:79:0x0180  */
                    /* JADX WARN: Code duplicated, block: B:89:0x01a1  */
                    /* JADX WARN: Code duplicated, block: B:90:0x01a4  */
                    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.b e1Var;
                        b.b d1Var;
                        boolean z6;
                        n5 n5Var;
                        boolean z7;
                        final o3 o3Var;
                        final File fileB5;
                        u3 u3VarM;
                        String strB3;
                        b.b bVarB;
                        int i13;
                        n5 n5Var2;
                        final LauncherActivity launcherActivity5 = launcherActivity4;
                        s3 s3Var = r7;
                        t.j jVar2 = jVar;
                        p5 p5Var4 = p5Var3;
                        final g6 g6Var4 = g6Var;
                        f.d dVar23 = dVar22;
                        boolean z8 = zBooleanValue3;
                        v vVar4 = vVar3;
                        boolean z9 = z5;
                        x6 x6Var2 = x6Var;
                        r3 r3Var = r3.f413a;
                        boolean z10 = false;
                        launcherActivity5.f808p = false;
                        if (launcherActivity5.isFinishing() || launcherActivity5.isDestroyed()) {
                            return;
                        }
                        launcherActivity5.q = s3Var;
                        h.t1 t1Var = launcherActivity5.f806n;
                        if (s3Var.equals(r3.f414b)) {
                            e1Var = h.g1.f1058b;
                        } else {
                            if (!s3Var.equals(r3Var)) {
                                if (s3Var instanceof q3) {
                                    e1Var = h.c1.f999b;
                                } else {
                                    if (s3Var instanceof o3) {
                                        g4 g4Var = g4.f151a;
                                        e4 e4Var = g4.f152b;
                                        if (e4Var instanceof d4) {
                                            d4 d4Var = (d4) e4Var;
                                            if (t.e.a(d4Var.f87a, ((o3) s3Var).f340a)) {
                                                z8 = z8;
                                                vVar4 = vVar4;
                                                d1Var = new h.d1(d4Var.f88b.ordinal(), d4Var.f89c);
                                                z10 = false;
                                            }
                                        }
                                        z10 = false;
                                        e1Var = new h.d1(0, System.currentTimeMillis());
                                    } else {
                                        if (!(s3Var instanceof p3)) {
                                            throw new i.b();
                                        }
                                        e1Var = new h.e1(((p3) s3Var).f356a.name());
                                    }
                                    d1Var = e1Var;
                                }
                                w6 w6Var8 = (w6) jVar2.f1547a;
                                NativeBootstrap nativeBootstrap3 = NativeBootstrap.INSTANCE;
                                boolean zIsAvailable3 = nativeBootstrap3.isAvailable();
                                String loadFailure3 = nativeBootstrap3.getLoadFailure();
                                boolean zIsBooted3 = nativeBootstrap3.isBooted();
                                if (p5Var4 != null) {
                                    z6 = p5Var4.f360a;
                                } else {
                                    z6 = z10;
                                }
                                if (p5Var4 != null) {
                                    List list5 = q5.f379c;
                                    if (p5Var4.f360a) {
                                        n5Var2 = n5.f329b;
                                    } else {
                                        n5Var2 = n5.f328a;
                                    }
                                    n5Var = n5Var2;
                                } else {
                                    n5Var = null;
                                }
                                z7 = z10;
                                launcherActivity5.j(h.t1.a(t1Var, false, g6Var4, w6Var8, dVar23, zIsAvailable3, loadFailure3, zIsBooted3, false, z8, null, vVar4, z6, n5Var, null, LauncherActivity.i(), d1Var, 1664));
                                if (z9) {
                                    if (dVar23 != null) {
                                        bVarB = null;
                                    } else {
                                        bVarB = launcherActivity5.f806n.b();
                                    }
                                    if (bVarB == null) {
                                        i13 = R.string.checks_action_required;
                                    } else if (!(bVarB instanceof h.s1) || (bVarB instanceof h.o1)) {
                                        i13 = R.string.checks_passed_untested;
                                    } else {
                                        i13 = bVarB instanceof h.n1 ? R.string.interop_snack_adapting : R.string.checks_passed;
                                    }
                                    String string3 = launcherActivity5.getString(i13);
                                    t.e.d(string3, "getString(...)");
                                    launcherActivity5.n(string3);
                                }
                                s3 s3Var4 = launcherActivity5.q;
                                o3Var = s3Var4 instanceof o3 ? (o3) s3Var4 : null;
                                if (o3Var == null) {
                                    g4 g4Var4 = g4.f151a;
                                    if (!(g4.f152b instanceof d4) && (u3VarM = n1.M((fileB5 = new x6(launcherActivity5).b()))) != null) {
                                        final String str9 = u3VarM.f482c;
                                        new Thread(new Runnable() { // from class: a.i5
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                Object dVar24;
                                                LauncherActivity launcherActivity6 = launcherActivity5;
                                                boolean z11 = LauncherActivity.f791w;
                                                try {
                                                    dVar24 = n1.n(launcherActivity6);
                                                } catch (Throwable th17) {
                                                    dVar24 = new i.d(th17);
                                                }
                                                if (dVar24 instanceof i.d) {
                                                    dVar24 = null;
                                                }
                                                launcherActivity6.runOnUiThread(new v2((n3) dVar24, launcherActivity6, fileB5, o3Var, str9, g6Var4));
                                            }
                                        }, "crewcore-interop-fingerprint").start();
                                    }
                                }
                                if (launcherActivity5.r) {
                                    launcherActivity5.r = z7;
                                    if (dVar23 == null && (s3Var instanceof q3)) {
                                        n0.f305a.b(x6Var2.b(), "interop:restart:play");
                                        launcherActivity5.f();
                                    }
                                }
                                if (launcherActivity5.f809s) {
                                    launcherActivity5.f809s = z7;
                                    if (dVar23 != null && (s3Var.equals(r3Var) || (s3Var instanceof q3))) {
                                        launcherActivity5.l(SystemClock.elapsedRealtime() + 15000);
                                        return;
                                    }
                                    n0 n0Var3 = n0.f305a;
                                    File fileB6 = x6Var2.b();
                                    if (dVar23 != null) {
                                        strB3 = "blocked";
                                    } else {
                                        strB3 = LauncherActivity.b(s3Var);
                                    }
                                    n0Var3.b(fileB6, "resume:stay:" + strB3);
                                }
                            }
                            e1Var = h.f1.f1040b;
                        }
                        d1Var = e1Var;
                        w6 w6Var9 = (w6) jVar2.f1547a;
                        NativeBootstrap nativeBootstrap4 = NativeBootstrap.INSTANCE;
                        boolean zIsAvailable4 = nativeBootstrap4.isAvailable();
                        String loadFailure4 = nativeBootstrap4.getLoadFailure();
                        boolean zIsBooted4 = nativeBootstrap4.isBooted();
                        if (p5Var4 != null) {
                            z6 = p5Var4.f360a;
                        } else {
                            z6 = z10;
                        }
                        if (p5Var4 != null) {
                            List list6 = q5.f379c;
                            if (p5Var4.f360a) {
                                n5Var2 = n5.f329b;
                            } else {
                                n5Var2 = n5.f328a;
                            }
                            n5Var = n5Var2;
                        } else {
                            n5Var = null;
                        }
                        z7 = z10;
                        launcherActivity5.j(h.t1.a(t1Var, false, g6Var4, w6Var9, dVar23, zIsAvailable4, loadFailure4, zIsBooted4, false, z8, null, vVar4, z6, n5Var, null, LauncherActivity.i(), d1Var, 1664));
                        if (z9) {
                            if (dVar23 != null) {
                                bVarB = null;
                            } else {
                                bVarB = launcherActivity5.f806n.b();
                            }
                            if (bVarB == null) {
                                i13 = R.string.checks_action_required;
                            } else if (bVarB instanceof h.s1) {
                                i13 = R.string.checks_passed_untested;
                            } else {
                                i13 = R.string.checks_passed_untested;
                            }
                            String string4 = launcherActivity5.getString(i13);
                            t.e.d(string4, "getString(...)");
                            launcherActivity5.n(string4);
                        }
                        s3 s3Var5 = launcherActivity5.q;
                        if (s3Var5 instanceof o3) {
                        }
                        if (o3Var == null) {
                            g4 g4Var5 = g4.f151a;
                            if (!(g4.f152b instanceof d4)) {
                                final String str10 = u3VarM.f482c;
                                new Thread(new Runnable() { // from class: a.i5
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Object dVar24;
                                        LauncherActivity launcherActivity6 = launcherActivity5;
                                        boolean z11 = LauncherActivity.f791w;
                                        try {
                                            dVar24 = n1.n(launcherActivity6);
                                        } catch (Throwable th17) {
                                            dVar24 = new i.d(th17);
                                        }
                                        if (dVar24 instanceof i.d) {
                                            dVar24 = null;
                                        }
                                        launcherActivity6.runOnUiThread(new v2((n3) dVar24, launcherActivity6, fileB5, o3Var, str10, g6Var4));
                                    }
                                }, "crewcore-interop-fingerprint").start();
                            }
                        }
                        if (launcherActivity5.r) {
                            launcherActivity5.r = z7;
                            if (dVar23 == null) {
                                n0.f305a.b(x6Var2.b(), "interop:restart:play");
                                launcherActivity5.f();
                            }
                        }
                        if (launcherActivity5.f809s) {
                            launcherActivity5.f809s = z7;
                            if (dVar23 != null) {
                            }
                            n0 n0Var4 = n0.f305a;
                            File fileB7 = x6Var2.b();
                            if (dVar23 != null) {
                                strB3 = "blocked";
                            } else {
                                strB3 = LauncherActivity.b(s3Var);
                            }
                            n0Var4.b(fileB7, "resume:stay:" + strB3);
                        }
                    }
                });
                return;
        }
    }
}
