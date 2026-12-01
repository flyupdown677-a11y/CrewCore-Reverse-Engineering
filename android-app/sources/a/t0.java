package a;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import dev.crewcore.modloader.v3.R;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f445b = j.l.F("logs/crash.log", "logs/vault-selftest.log", "logs/host.log", "logs/launcher.log", "logs/native.log", "logs/androidfix.log", "logs/accountbridge.log", "logs/game-account.log", "evidence/game-integrity.json", "BepInEx/LogOutput.log", "BepInEx/LogOutput/preinit.log", "BepInEx/LogOutput/debug.log", "BepInEx/LogOutput/debug.previous.log", "logs/launcher.previous.log", "logs/native.previous.log", "logs/host.previous.log", "logs/androidfix.previous.log", "logs/accountbridge.previous.log", "logs/game-account.previous.log", "logs/vault-selftest.previous.log");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f446a;

    public t0(Context context) {
        t.e.e(context, "context");
        this.f446a = context;
    }

    public static final String b(boolean z, LinkedHashMap linkedHashMap, String str) {
        if (z) {
            List list = k5.f269a;
            String str2 = (String) linkedHashMap.get(y.i.z(str).concat(".previous.log"));
            if (str2 != null) {
                return str2;
            }
        }
        return (String) linkedHashMap.get(str);
    }

    public static String c(File file) throws IllegalAccessException, IOException, InvocationTargetException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            long length = randomAccessFile.length();
            long j2 = length - 2097152;
            if (j2 < 0) {
                j2 = 0;
            }
            randomAccessFile.seek(j2);
            byte[] bArr = new byte[(int) (length - j2)];
            randomAccessFile.readFully(bArr);
            String str = new String(bArr, y.a.f1571a);
            if (j2 == 0) {
                randomAccessFile.close();
                return str;
            }
            int iO = y.i.o(str, '\n', 0, 6);
            if (iO >= 0) {
                str = str.substring(iO + 1);
                t.e.d(str, "substring(...)");
            }
            randomAccessFile.close();
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.b.f(randomAccessFile, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:308:0x081a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final s0 a(g6 g6Var, w6 w6Var) throws JSONException {
        Object dVar;
        Object dVar2;
        Object dVar3;
        Object objValueOf;
        Object dVar4;
        String str;
        Signature[] apkContentsSigners;
        Signature signature;
        Object dVar5;
        File file;
        char c2;
        String str2;
        String str3;
        char c3;
        String str4;
        Object dVar6;
        Object dVar7;
        String str5;
        String strB;
        String str6;
        char c4;
        String str7 = "BepInEx/LogOutput.log";
        String str8 = "logs/launcher.log";
        Context context = this.f446a;
        t.e.e(g6Var, "target");
        t.e.e(w6Var, "payload");
        f.d dVar8 = w6Var.f525a;
        try {
            dVar = n1.K(context);
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = null;
        }
        r0 r0Var = (r0) dVar;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("bundleVersion", 2);
        jSONObject2.put("bundleOrigin", "98a81ba0-a8aa-47c5-9c71-2eec8190c13a");
        jSONObject2.put("loaderVersion", "3.15-google-game-auth");
        t.e.e(context, "context");
        PackageManager packageManager = context.getPackageManager();
        try {
            dVar2 = context.getPackageName();
        } catch (Throwable th2) {
            dVar2 = new i.d(th2);
        }
        if (dVar2 instanceof i.d) {
            dVar2 = null;
        }
        String str9 = (String) dVar2;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                t.e.b(str9);
                dVar3 = packageManager.getPackageInfo(str9, 134217728);
            } else {
                t.e.b(str9);
                dVar3 = packageManager.getPackageInfo(str9, 64);
            }
        } catch (Throwable th3) {
            dVar3 = new i.d(th3);
        }
        if (dVar3 instanceof i.d) {
            dVar3 = null;
        }
        PackageInfo packageInfo = (PackageInfo) dVar3;
        String str10 = packageInfo != null ? packageInfo.versionName : null;
        if (packageInfo != null) {
            objValueOf = Long.valueOf(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode);
        } else {
            str8 = "logs/launcher.log";
            str7 = "BepInEx/LogOutput.log";
            objValueOf = null;
        }
        if (packageInfo != null) {
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    SigningInfo signingInfo = packageInfo.signingInfo;
                    if (signingInfo != null) {
                        apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
                    } else {
                        apkContentsSigners = null;
                    }
                } else {
                    apkContentsSigners = packageInfo.signatures;
                }
                if (apkContentsSigners == null || (signature = (Signature) j.i.H(apkContentsSigners)) == null) {
                    dVar4 = null;
                } else {
                    byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(signature.toByteArray());
                    t.e.d(bArrDigest, "digest(...)");
                    dVar4 = j.i.I(bArrDigest, new o(17));
                }
            } catch (Throwable th4) {
                dVar4 = new i.d(th4);
            }
            if (dVar4 instanceof i.d) {
                dVar4 = null;
            }
            str = (String) dVar4;
        } else {
            str = null;
        }
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                t.e.b(str9);
                dVar5 = packageManager.getInstallSourceInfo(str9).getInstallingPackageName();
            } else {
                t.e.b(str9);
                dVar5 = packageManager.getInstallerPackageName(str9);
            }
        } catch (Throwable th5) {
            dVar5 = new i.d(th5);
        }
        if (dVar5 instanceof i.d) {
            dVar5 = null;
        }
        Object obj = (String) dVar5;
        Object obj2 = str9;
        if (str9 == null) {
            obj2 = JSONObject.NULL;
        }
        jSONObject2.put("selfPackage", obj2);
        jSONObject2.put("selfVersion", str10 == 0 ? JSONObject.NULL : str10);
        if (objValueOf == null) {
            objValueOf = JSONObject.NULL;
        }
        jSONObject2.put("selfVersionCode", objValueOf);
        jSONObject2.put("selfCertSha256", str != null ? n1.p(str) : JSONObject.NULL);
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        jSONObject2.put("selfInstaller", obj);
        jSONObject2.put("loaderFlavor", "googleGameAuthInternal");
        jSONObject2.put("loaderBuildType", "release");
        jSONObject2.put("loaderVersionCode", 141);
        jSONObject2.put("featureMask", 4);
        jSONObject2.put("androidSdkInt", Build.VERSION.SDK_INT);
        jSONObject2.put("deviceManufacturer", Build.MANUFACTURER);
        jSONObject2.put("deviceModel", Build.MODEL);
        String[] strArr = Build.SUPPORTED_ABIS;
        t.e.d(strArr, "SUPPORTED_ABIS");
        jSONObject2.put("supportedAbis", new JSONArray((Collection) j.i.K(strArr)));
        i.f fVar = x6.f589b;
        jSONObject2.put("processAbi", (String) fVar.a());
        y.g gVar = i6.f223a;
        String str11 = (String) fVar.a();
        List listK = j.i.K(strArr);
        t.e.e(str11, "processAbi");
        String str12 = (String) j.k.R(listK);
        int i2 = 1;
        jSONObject2.put("abiTranslated", str12 == null ? false : !str12.equals(str11));
        if (r0Var != null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("androidRelease", r0Var.f391a);
            Object obj3 = Build.VERSION.SECURITY_PATCH;
            if (obj3 == null) {
                obj3 = JSONObject.NULL;
            }
            jSONObject3.put("securityPatch", obj3);
            Object obj4 = r0Var.f393c;
            if (obj4 == null) {
                obj4 = JSONObject.NULL;
            }
            jSONObject3.put("socModel", obj4);
            Object obj5 = r0Var.f394d;
            if (obj5 == null) {
                obj5 = JSONObject.NULL;
            }
            jSONObject3.put("ramTotalMb", obj5);
            Object obj6 = r0Var.f395e;
            if (obj6 == null) {
                obj6 = JSONObject.NULL;
            }
            jSONObject3.put("ramAvailMb", obj6);
            Object obj7 = r0Var.f396f;
            if (obj7 == null) {
                obj7 = JSONObject.NULL;
            }
            jSONObject3.put("lowRamDevice", obj7);
            Object obj8 = r0Var.f397g;
            if (obj8 == null) {
                obj8 = JSONObject.NULL;
            }
            jSONObject3.put("storageFreeMb", obj8);
            Object obj9 = r0Var.f398h;
            if (obj9 == null) {
                obj9 = JSONObject.NULL;
            }
            jSONObject3.put("pageSizeKb", obj9);
            Object obj10 = r0Var.f399i;
            if (obj10 == null) {
                obj10 = JSONObject.NULL;
            }
            jSONObject3.put("powerSave", obj10);
            Object obj11 = r0Var.f400j;
            if (obj11 == null) {
                obj11 = JSONObject.NULL;
            }
            jSONObject3.put("thermalStatus", obj11);
            Object obj12 = r0Var.f401k;
            if (obj12 == null) {
                obj12 = JSONObject.NULL;
            }
            jSONObject3.put("dontKeepActivities", obj12);
            Float f2 = r0Var.l;
            jSONObject3.put("animatorScale", f2 != null ? Double.valueOf(f2.floatValue()) : JSONObject.NULL);
            Float f3 = r0Var.f402m;
            jSONObject3.put("fontScale", f3 != null ? Double.valueOf(f3.floatValue()) : JSONObject.NULL);
            Object obj13 = r0Var.f403n;
            if (obj13 == null) {
                obj13 = JSONObject.NULL;
            }
            jSONObject3.put("fontWeightAdjustment", obj13);
            Object obj14 = r0Var.f404o;
            if (obj14 == null) {
                obj14 = JSONObject.NULL;
            }
            jSONObject3.put("densityDpi", obj14);
            Object obj15 = r0Var.f405p;
            if (obj15 == null) {
                obj15 = JSONObject.NULL;
            }
            jSONObject3.put("screenDp", obj15);
            Object obj16 = r0Var.q;
            if (obj16 == null) {
                obj16 = JSONObject.NULL;
            }
            jSONObject3.put("nightMode", obj16);
            jSONObject3.put("user", r0Var.r);
            Object obj17 = r0Var.f406s;
            if (obj17 == null) {
                obj17 = JSONObject.NULL;
            }
            jSONObject3.put("accessibilityServices", obj17);
            Object obj18 = r0Var.f407t;
            if (obj18 == null) {
                obj18 = JSONObject.NULL;
            }
            jSONObject3.put("locale", obj18);
            Object obj19 = r0Var.f408u;
            if (obj19 == null) {
                obj19 = JSONObject.NULL;
            }
            jSONObject3.put("timeZone", obj19);
            jSONObject2.put("device", jSONObject3);
        } else {
            i2 = 1;
            context = context;
        }
        jSONObject.put("environment", jSONObject2);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("preflightCode", g6Var.f167a.name());
        jSONObject4.put("preflightMessage", g6Var.f167a.f866a);
        List list = d6.f92a;
        String str13 = g6Var.f168b;
        f.e eVar = f.e.f867a;
        jSONObject4.put("package", d6.a(str13, eVar));
        jSONObject4.put("installed", g6Var.f169c);
        String str14 = g6Var.f170d;
        jSONObject4.put("versionName", d6.a(str14, eVar));
        long j2 = g6Var.f171e;
        jSONObject4.put("versionCode", j2);
        jSONObject4.put("measuredVersionName", "2026.11.3");
        jSONObject4.put("measuredVersionCode", 7616L);
        jSONObject4.put("versionMatch", (t.e.a(str14, "2026.11.3") && j2 == 7616) ? i2 : 0);
        jSONObject4.put("apkSizeBytes", g6Var.f173g);
        jSONObject4.put("baseApkSizeBytes", g6Var.f174h);
        jSONObject4.put("splitApkCount", g6Var.f175i);
        String str15 = g6Var.f172f;
        f.e eVar2 = f.e.f868b;
        jSONObject4.put("apkPath", d6.a(str15, eVar2));
        jSONObject4.put("nativeLibraryDir", d6.a(g6Var.f176j, eVar2));
        jSONObject4.put("supportedAbis", new JSONArray((Collection) g6Var.f177k));
        jSONObject4.put("signingCertSha256", d6.a(g6Var.l, eVar2));
        jSONObject4.put("unityVersion", d6.a(g6Var.f178m, eVar));
        jSONObject4.put("detail", d6.a(g6Var.f179n, eVar));
        jSONObject.put("target", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("code", dVar8.name());
        jSONObject5.put("message", dVar8.f866a);
        jSONObject5.put("installedFiles", w6Var.f526b);
        List list2 = d6.f92a;
        jSONObject5.put("detail", d6.a(w6Var.f528d, eVar));
        jSONObject.put("payload", jSONObject5);
        String strB2 = d6.b(jSONObject.toString(2));
        if (strB2 == null) {
            return new s0(false, null, 0, context.getString(R.string.logs_error_summary), 6);
        }
        File file2 = new File(context.getCacheDir(), "diagnostics");
        if (!file2.isDirectory() && !file2.mkdirs()) {
            return new s0(false, null, 0, context.getString(R.string.logs_error_folder), 6);
        }
        File file3 = new File(file2, k.c("CrewCore-", new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss", Locale.US).format(new Date()), ".log"));
        if (file3.exists()) {
            file3.delete();
        }
        StringBuilder sb = new StringBuilder();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        File fileB = new x6(context).b();
        try {
            Iterator it = f445b.iterator();
            int i3 = i2;
            while (it.hasNext()) {
                String str16 = (String) it.next();
                File file4 = new File(fileB, str16);
                if (file4.isFile()) {
                    Iterator it2 = it;
                    int i4 = i3;
                    int i5 = file4.length() > 2097152 ? i2 : 0;
                    String strC = i5 != 0 ? c(file4) : p.j.H(file4, y.a.f1571a);
                    m mVarA = y.r.i(str16, "BepInEx/", false) ? n.a(strC) : new m(0, strC);
                    List list3 = d6.f92a;
                    String strB3 = d6.b(mVarA.f288a);
                    if (strB3 == null) {
                        return new s0(false, null, 0, context.getString(R.string.logs_error_file, str16), 6);
                    }
                    String str17 = str7;
                    File file5 = fileB;
                    file = file3;
                    try {
                        String str18 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(file4.lastModified()));
                        int i6 = mVarA.f289b;
                        if (i6 > 0) {
                            str6 = "; " + i6 + " repeated lines collapsed";
                        } else {
                            str6 = "";
                        }
                        if (i5 != 0) {
                            sb.append("===== " + str16 + " ===== (written ");
                            sb.append(str18);
                            sb.append("; truncated: last ");
                            sb.append(2097152L);
                            sb.append(" of ");
                            sb.append(file4.length());
                            sb.append(" bytes; the head was dropped, not the tail");
                            sb.append(str6);
                            sb.append(")\n");
                        } else {
                            sb.append("===== " + str16 + " ===== (written ");
                            sb.append(str18);
                            sb.append(str6);
                            sb.append(")\n");
                        }
                        sb.append(strB3);
                        if (y.r.d(strB3, "\n")) {
                            c4 = '\n';
                        } else {
                            c4 = '\n';
                            sb.append('\n');
                        }
                        sb.append(c4);
                        linkedHashMap.put(str16, strB3);
                        i3 = i4 + 1;
                        it = it2;
                        file3 = file;
                        str7 = str17;
                        fileB = file5;
                    } catch (Exception e2) {
                        e = e2;
                    }
                    file.delete();
                    return new s0(false, null, 0, context.getString(R.string.logs_error_write, e.getClass().getSimpleName()), 6);
                }
                arrayList.add(str16);
            }
            File file6 = fileB;
            int i7 = i3;
            String str19 = str7;
            file = file3;
            List list4 = d6.f92a;
            String strB4 = d6.b(n1.f(context));
            if (strB4 == null) {
                return new s0(false, null, 0, context.getString(R.string.logs_error_exits), 6);
            }
            sb.append("===== previous process exits =====\n");
            sb.append(strB4);
            if (y.r.d(strB4, "\n")) {
                c2 = '\n';
            } else {
                c2 = '\n';
                sb.append('\n');
            }
            sb.append(c2);
            int i8 = i7 + 1;
            String strB5 = d6.b(k3.a(context));
            if (strB5 != null) {
                sb.append("===== the game's ads =====\n");
                sb.append(strB5);
                sb.append('\n');
                i8 = i7 + 2;
            }
            y.g gVar2 = x5.f588a;
            w5 w5VarB = x5.b(n1.O(context));
            if (w5VarB.f523c != null) {
                sb.append("===== this process's log ===== (nothing collected: ");
                sb.append(w5VarB.f523c);
                sb.append(")\n\n");
                str2 = null;
            } else {
                List list5 = n.f302a;
                m mVarB = n.b(w5VarB.f521a);
                i.c cVarC = d6.c(mVarB.f288a);
                str2 = (String) cVarC.f1454a;
                String str20 = (String) cVarC.f1455b;
                if (str2 == null) {
                    return new s0(false, null, 0, context.getString(R.string.logs_error_process_log), 6);
                }
                sb.append("===== this package's recent processes ===== (");
                sb.append(w5VarB.f522b);
                sb.append(" lines total");
                int i9 = mVarB.f289b;
                if (i9 > 0) {
                    str3 = "; " + i9 + " repeated lines collapsed";
                } else {
                    str3 = "";
                }
                sb.append(str3);
                sb.append("; per-process detail below)\n");
                if (str20.length() > 0) {
                    sb.append("redaction: ");
                    sb.append(str20);
                    sb.append('\n');
                }
                sb.append(str2);
                if (y.r.d(str2, "\n")) {
                    c3 = '\n';
                } else {
                    c3 = '\n';
                    sb.append('\n');
                }
                sb.append(c3);
                i8++;
            }
            int i10 = i8;
            sb.append("===== not present =====\n");
            if (arrayList.isEmpty()) {
                sb.append("(every collectable file existed)\n");
            } else {
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj20 = arrayList.get(i11);
                    i11++;
                    sb.append((String) obj20);
                    sb.append('\n');
                }
            }
            sb.append('\n');
            File file7 = new File(file6, "logs");
            boolean z = (new File(file7, "session-played").isFile() || !new File(file7, "session-played.previous").isFile()) ? 0 : i2;
            List list6 = d6.f92a;
            y.g gVar3 = w.f515a;
            boolean zIsDirectory = file6.isDirectory();
            String str21 = str8;
            String strB6 = b(z, linkedHashMap, str21);
            String strB7 = b(z, linkedHashMap, "logs/native.log");
            String strB8 = b(z, linkedHashMap, "logs/host.log");
            String[] strArr2 = new String[2];
            strArr2[0] = linkedHashMap.get(str19);
            strArr2[i2] = linkedHashMap.get("BepInEx/LogOutput/preinit.log");
            String strS = j.k.S(j.l.G(strArr2), "\n", null, 62);
            String strB9 = d6.b(w.g(new q(zIsDirectory, strB6, strB7, strB8, y.i.r(strS) ? null : strS, strB4)));
            if (strB9 == null) {
                return new s0(false, null, 0, context.getString(R.string.logs_error_verdict), 6);
            }
            try {
                List list7 = f3.f121a;
                e3 e3Var = new e3(b(z, linkedHashMap, str21), b(z, linkedHashMap, "logs/accountbridge.log"), b(z, linkedHashMap, "logs/game-account.log"), strB4, (String) linkedHashMap.get(str19));
                str4 = strB4;
                try {
                    dVar6 = d6.b(f3.d(e3Var));
                } catch (Throwable th6) {
                    th = th6;
                    dVar6 = new i.d(th);
                }
            } catch (Throwable th7) {
                th = th7;
                str4 = strB4;
            }
            if (dVar6 instanceof i.d) {
                dVar6 = null;
            }
            String str22 = (String) dVar6;
            if (str22 == null) {
                str22 = "last game      : (the summary could not be built; the sections below are complete)\n";
            }
            String str23 = str22;
            try {
                List list8 = d6.f92a;
                Set set = j0.f228a;
                dVar7 = d6.b(j0.d(str4, (String) linkedHashMap.get("logs/crash.log"), str2));
            } catch (Throwable th8) {
                dVar7 = new i.d(th8);
            }
            if (dVar7 instanceof i.d) {
                dVar7 = null;
            }
            String str24 = (String) dVar7;
            if (str24 == null) {
                str5 = "===== CRASHES ===== (the summary could not be built; the sections below are complete)\n\n";
            } else {
                str5 = "===== CRASHES ===== (newest first: the exit list, logs/crash.log and the phone's log)\n" + str24 + (y.r.d(str24, "\n") ? "" : "\n") + "\n";
                if (str5 == null) {
                    str5 = "===== CRASHES ===== (the summary could not be built; the sections below are complete)\n\n";
                }
            }
            if (r0Var != null) {
                List list9 = d6.f92a;
                strB = d6.b(n1.r(r0Var));
            } else {
                strB = null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("===== CrewCore V3 diagnostic =====\n");
            sb2.append(strB9);
            if (strB != null) {
                sb2.append("device         : ");
                sb2.append(strB);
                sb2.append('\n');
            }
            sb2.append("session judged : ");
            sb2.append(z != 0 ? "the last one that played (the .previous logs; the app was opened since without playing)" : "the current one (its live logs)");
            sb2.append('\n');
            sb2.append(str23);
            sb2.append('\n');
            sb2.append(strB2);
            sb2.append("\n\n");
            p.j.J(file, ((Object) sb2) + str5 + ((Object) sb), y.a.f1571a);
            return new s0(true, file, i10, null, 8);
        } catch (Exception e3) {
            e = e3;
            file = file3;
        }
    }
}
