package a;

import android.content.Context;
import dev.crewcore.v3.LauncherActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class x6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i.f f589b = new i.f(new i1(5));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f590c = j.l.F("plugins", "logs", "BepInEx/plugins");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f591a;

    public x6(Context context) {
        t.e.e(context, "context");
        this.f591a = context;
    }

    public static String a(ZipInputStream zipInputStream, File file) throws IllegalAccessException, NoSuchAlgorithmException, IOException, InvocationTargetException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i2 = zipInputStream.read(bArr);
                if (i2 <= 0) {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    t.e.d(bArrDigest, "digest(...)");
                    return j.i.I(bArrDigest, new o(21));
                }
                messageDigest.update(bArr, 0, i2);
                fileOutputStream.write(bArr, 0, i2);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.b.f(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public final File b() {
        return new File(new File(this.f591a.getFilesDir(), "workspace"), "current");
    }

    public final w6 c(f5 f5Var) {
        String str;
        f.d dVar;
        Throwable th;
        Throwable th2;
        Set setB0;
        ArrayList arrayListD = d();
        f.d dVar2 = f.d.f861j;
        if (arrayListD == null) {
            return new w6(dVar2, 0, null, "no payload manifest in this build", 6);
        }
        boolean zIsEmpty = arrayListD.isEmpty();
        f.d dVar3 = f.d.l;
        if (zIsEmpty) {
            return new w6(dVar3, 0, null, "manifest lists zero files", 6);
        }
        Context context = this.f591a;
        File file = new File(context.getFilesDir(), "workspace");
        boolean zIsDirectory = file.isDirectory();
        f.d dVar4 = f.d.f863m;
        if (!zIsDirectory && !file.mkdirs()) {
            return new w6(dVar4, 0, null, "cannot create " + file.getAbsolutePath(), 6);
        }
        File file2 = new File(file, "staging");
        File file3 = new File(file, "current");
        File file4 = new File(file, "previous");
        if (file2.exists() && !p.j.D(file2)) {
            return new w6(dVar4, 0, null, "cannot clear the staging directory", 6);
        }
        if (!file2.mkdirs()) {
            return new w6(dVar4, 0, null, "cannot create the staging directory", 6);
        }
        Iterator it = f590c.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            str = (String) it.next();
            File file5 = new File(file2, str);
            if (!file5.isDirectory() && !file5.mkdirs()) {
                break;
            }
        }
        if (str != null) {
            p.j.D(file2);
            return new w6(dVar4, 0, null, k.c("cannot create ", str, "/"), 6);
        }
        int iD = j.x.D(j.m.K(arrayListD));
        if (iD < 16) {
            iD = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
        int size = arrayListD.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListD.get(i2);
            i2++;
            linkedHashMap.put(((f.c) obj).f849a, obj);
        }
        HashSet hashSet = new HashSet();
        int size2 = arrayListD.size();
        long j2 = 0;
        for (int i3 = 0; i3 < size2; i3++) {
            j2 += ((f.c) arrayListD.get(i3)).f851c;
        }
        try {
            try {
                InputStream inputStreamOpen = context.getAssets().open("payload/payload-" + ((String) f589b.a()) + ".zip");
                try {
                    ZipInputStream zipInputStream = new ZipInputStream(inputStreamOpen);
                    long j3 = 0;
                    while (true) {
                        try {
                            try {
                                ZipEntry nextEntry = zipInputStream.getNextEntry();
                                try {
                                    if (nextEntry == null) {
                                        zipInputStream.close();
                                        b.b.f(inputStreamOpen, null);
                                        Set setKeySet = linkedHashMap.keySet();
                                        t.e.e(setKeySet, "<this>");
                                        if (hashSet.isEmpty()) {
                                            setB0 = j.k.b0(setKeySet);
                                        } else {
                                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                                            for (Object obj2 : setKeySet) {
                                                if (!hashSet.contains(obj2)) {
                                                    linkedHashSet.add(obj2);
                                                }
                                            }
                                            setB0 = linkedHashSet;
                                        }
                                        if (!setB0.isEmpty()) {
                                            p.j.D(file2);
                                            return new w6(dVar3, 0, null, "manifest lists " + setB0.size() + " file(s) the archive does not contain, first: " + j.k.P(setB0), 6);
                                        }
                                        if (file4.exists() && !p.j.D(file4)) {
                                            p.j.D(file2);
                                            return new w6(dVar4, 0, null, "cannot clear the previous payload", 6);
                                        }
                                        boolean zIsDirectory2 = file3.isDirectory();
                                        if (zIsDirectory2 && !file3.renameTo(file4)) {
                                            p.j.D(file2);
                                            return new w6(dVar4, 0, null, "cannot move the current payload aside", 6);
                                        }
                                        if (!file2.renameTo(file3)) {
                                            if (zIsDirectory2) {
                                                file4.renameTo(file3);
                                            }
                                            p.j.D(file2);
                                            return new w6(dVar4, 0, null, "cannot promote the staged payload", 6);
                                        }
                                        File file6 = new File(file4, "logs");
                                        File file7 = new File(file3, "logs");
                                        try {
                                            if (file6.isDirectory() && (file7.isDirectory() || file7.mkdirs())) {
                                                File[] fileArrListFiles = file6.listFiles();
                                                if (fileArrListFiles == null) {
                                                    fileArrListFiles = new File[0];
                                                }
                                                for (File file8 : fileArrListFiles) {
                                                    if (file8.isFile()) {
                                                        File file9 = new File(file7, file8.getName());
                                                        byte[] bArrF = file9.isFile() ? p.j.F(file9) : new byte[0];
                                                        FileOutputStream fileOutputStream = new FileOutputStream(file9);
                                                        try {
                                                            fileOutputStream.write(p.j.F(file8));
                                                            fileOutputStream.write(bArrF);
                                                            fileOutputStream.close();
                                                        } catch (Throwable th3) {
                                                            try {
                                                                throw th3;
                                                            } catch (Throwable th4) {
                                                                b.b.f(fileOutputStream, th3);
                                                                throw th4;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable unused) {
                                        }
                                        return new w6(f.d.f853b, hashSet.size(), file3.getAbsolutePath(), null, 8);
                                    }
                                    if (nextEntry.isDirectory()) {
                                        try {
                                            zipInputStream.closeEntry();
                                        } catch (Throwable th5) {
                                            th2 = th5;
                                            dVar = dVar2;
                                        }
                                    } else {
                                        String name = nextEntry.getName();
                                        t.e.b(name);
                                        if (!n1.x(name)) {
                                            p.j.D(file2);
                                            w6 w6Var = new w6(dVar3, 0, null, "archive entry escapes the workspace: " + name, 6);
                                            zipInputStream.close();
                                            b.b.f(inputStreamOpen, null);
                                            return w6Var;
                                        }
                                        f.c cVar = (f.c) linkedHashMap.get(name);
                                        if (cVar == null) {
                                            p.j.D(file2);
                                            w6 w6Var2 = new w6(dVar3, 0, null, "archive contains a file the manifest does not list: " + name, 6);
                                            zipInputStream.close();
                                            b.b.f(inputStreamOpen, null);
                                            return w6Var2;
                                        }
                                        long j4 = cVar.f851c;
                                        ArrayList arrayList = arrayListD;
                                        File file10 = new File(file2, name);
                                        File parentFile = file10.getParentFile();
                                        if (parentFile != null) {
                                            parentFile.mkdirs();
                                        }
                                        dVar = dVar2;
                                        try {
                                            String strA = a(zipInputStream, file10);
                                            zipInputStream.closeEntry();
                                            long length = file10.length();
                                            f.d dVar5 = f.d.f862k;
                                            if (length != j4) {
                                                p.j.D(file2);
                                                w6 w6Var3 = new w6(dVar5, 0, null, "size differs: " + name, 6);
                                                zipInputStream.close();
                                                b.b.f(inputStreamOpen, null);
                                                return w6Var3;
                                            }
                                            f.d dVar6 = dVar3;
                                            if (!strA.equals(cVar.f850b)) {
                                                p.j.D(file2);
                                                w6 w6Var4 = new w6(dVar5, 0, null, "hash differs: " + name, 6);
                                                zipInputStream.close();
                                                b.b.f(inputStreamOpen, null);
                                                return w6Var4;
                                            }
                                            if (cVar.f852d) {
                                                file10.setExecutable(true, true);
                                            }
                                            hashSet.add(name);
                                            j3 += j4;
                                            Integer numValueOf = Integer.valueOf(hashSet.size());
                                            Integer numValueOf2 = Integer.valueOf(arrayList.size());
                                            Long lValueOf = Long.valueOf(j3);
                                            Long lValueOf2 = Long.valueOf(j2);
                                            t.i iVar = (t.i) f5Var.f127a;
                                            final LauncherActivity launcherActivity = (LauncherActivity) f5Var.f128b;
                                            final int iIntValue = numValueOf.intValue();
                                            final int iIntValue2 = numValueOf2.intValue();
                                            long jLongValue = lValueOf.longValue();
                                            long jLongValue2 = lValueOf2.longValue();
                                            boolean z = LauncherActivity.f791w;
                                            final int i4 = jLongValue2 <= 0 ? iIntValue2 <= 0 ? 0 : (iIntValue * 100) / iIntValue2 : (int) ((jLongValue * 100) / jLongValue2);
                                            if (i4 != iVar.f1546a) {
                                                iVar.f1546a = i4;
                                                launcherActivity.runOnUiThread(new Runnable() { // from class: a.h5
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        boolean z2 = LauncherActivity.f791w;
                                                        LauncherActivity launcherActivity2 = launcherActivity;
                                                        if (launcherActivity2.isFinishing() || launcherActivity2.isDestroyed()) {
                                                            return;
                                                        }
                                                        launcherActivity2.j(h.t1.a(launcherActivity2.f806n, false, null, null, null, false, null, false, false, false, null, null, false, null, new h.h1(iIntValue, iIntValue2, i4), null, null, 114687));
                                                    }
                                                });
                                            }
                                            arrayListD = arrayList;
                                            dVar2 = dVar;
                                            dVar3 = dVar6;
                                        } catch (Throwable th6) {
                                            th = th6;
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    dVar = dVar2;
                                    try {
                                        throw th;
                                    } catch (Throwable th8) {
                                        b.b.f(inputStreamOpen, th);
                                        throw th8;
                                    }
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            dVar = dVar2;
                        }
                        th2 = th;
                        try {
                            throw th2;
                        } catch (Throwable th11) {
                            b.b.f(zipInputStream, th2);
                            throw th11;
                        }
                    }
                } catch (Throwable th12) {
                    th = th12;
                    dVar = dVar2;
                }
            } catch (Exception unused2) {
                p.j.D(file2);
                return new w6(dVar, 0, null, "payload archive could not be read", 6);
            }
        } catch (Exception unused3) {
            dVar = dVar2;
            p.j.D(file2);
            return new w6(dVar, 0, null, "payload archive could not be read", 6);
        }
    }

    public final ArrayList d() {
        try {
            InputStream inputStreamOpen = this.f591a.getAssets().open("payload/manifest-" + ((String) f589b.a()) + ".json");
            try {
                t.e.b(inputStreamOpen);
                String str = new String(b.b.u(inputStreamOpen), y.a.f1571a);
                inputStreamOpen.close();
                JSONArray jSONArray = new JSONObject(str).getJSONArray("files");
                ArrayList arrayList = new ArrayList(jSONArray.length());
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String string = jSONObject.getString("relativePath");
                    t.e.d(string, "getString(...)");
                    String string2 = jSONObject.getString("sha256");
                    t.e.d(string2, "getString(...)");
                    String lowerCase = string2.toLowerCase(Locale.ROOT);
                    t.e.d(lowerCase, "toLowerCase(...)");
                    arrayList.add(new f.c(string, lowerCase, jSONObject.getLong("sizeBytes"), jSONObject.optBoolean("executable", false)));
                }
                return arrayList;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.b.f(inputStreamOpen, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
