package a;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import dev.crewcore.v3.InteropGenService;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final class g4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile long f154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f155e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g4 f151a = new g4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile e4 f152b = c4.f74a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f153c = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CopyOnWriteArrayList f156f = new CopyOnWriteArrayList();

    public static String a(String str, String str2, File file) throws IllegalAccessException, NoSuchAlgorithmException, IOException, InvocationTargetException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        ZipFile zipFile = new ZipFile(str);
        try {
            ZipEntry entry = zipFile.getEntry(str2);
            if (entry == null) {
                throw new z3("entry-missing");
            }
            InputStream inputStream = zipFile.getInputStream(entry);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 < 0) {
                            fileOutputStream.close();
                            inputStream.close();
                            zipFile.close();
                            byte[] bArrDigest = messageDigest.digest();
                            t.e.d(bArrDigest, "digest(...)");
                            return j.i.I(bArrDigest, new o(15));
                        }
                        messageDigest.update(bArr, 0, i2);
                        fileOutputStream.write(bArr, 0, i2);
                        try {
                            throw th;
                        } catch (Throwable th) {
                            b.b.f(inputStream, th);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        b.b.f(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                b.b.f(zipFile, th5);
                throw th6;
            }
        }
    }

    public static void b(Context context) {
        Object systemService = context.getSystemService("activity");
        t.e.c(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : runningAppProcesses) {
                if (t.e.a(((ActivityManager.RunningAppProcessInfo) obj).processName, context.getPackageName() + ":interopgen")) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                Process.killProcess(((ActivityManager.RunningAppProcessInfo) obj2).pid);
            }
        }
    }

    public static String c(Context context, long j2) {
        Object next;
        String str;
        String str2 = null;
        for (int i2 = 0; i2 < 10; i2++) {
            String str3 = context.getPackageName() + ":interopgen";
            t.e.e(str3, "processName");
            if (Build.VERSION.SDK_INT < 30) {
                str = null;
            } else {
                try {
                    ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
                    if (activityManager != null) {
                        List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 5);
                        t.e.d(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
                        Iterator it = historicalProcessExitReasons.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            ApplicationExitInfo applicationExitInfoD = n2.d(next);
                            if (t.e.a(applicationExitInfoD.getProcessName(), str3) && applicationExitInfoD.getTimestamp() >= j2) {
                                break;
                            }
                        }
                        ApplicationExitInfo applicationExitInfoD2 = n2.d(next);
                        if (applicationExitInfoD2 != null) {
                            long j3 = 1024;
                            str = n1.N(applicationExitInfoD2.getReason()) + ":status=" + applicationExitInfoD2.getStatus() + ":importance=" + n1.u(applicationExitInfoD2.getImportance()) + ":pssMb=" + (applicationExitInfoD2.getPss() / j3) + ":rssMb=" + (applicationExitInfoD2.getRss() / j3);
                        }
                    }
                } catch (Throwable unused) {
                }
                str = null;
            }
            if (str != null) {
                str2 = str;
            }
            if (str2 != null && !y.r.i(str2, "unknown:", false)) {
                return str2;
            }
            SystemClock.sleep(200L);
        }
        return str2;
    }

    public static void d(e4 e4Var) {
        f152b = e4Var;
        Iterator it = f156f.iterator();
        while (it.hasNext()) {
            try {
                ((s.l) it.next()).c(e4Var);
            } catch (Throwable unused) {
            }
        }
    }

    public static void e(Context context, String str, File file, File file2) throws z3 {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        f4 f4Var = new f4(countDownLatch);
        Intent intent = new Intent(context, (Class<?>) InteropGenService.class);
        String name = file.getName();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        StringBuilder sbD = k.d("crewcore-interopgen://", str, "/", name, "/");
        sbD.append(jElapsedRealtime);
        Intent intentPutExtra = intent.setData(Uri.parse(sbD.toString())).putExtra("dev.crewcore.v3.interopgen.LOG_DIR", file.getAbsolutePath());
        t.e.d(intentPutExtra, "putExtra(...)");
        if (!context.bindService(intentPutExtra, f4Var, 65)) {
            throw new z3(file.getName() + ":bind-refused");
        }
        long j2 = 0;
        while (j2 < 1200000) {
            try {
                if (countDownLatch.await(1L, TimeUnit.SECONDS)) {
                    break;
                } else if (f153c) {
                    j2 += (long) 1000;
                }
            } catch (Throwable th) {
                try {
                    context.unbindService(f4Var);
                } catch (Throwable unused) {
                }
                throw th;
            }
        }
        try {
            context.unbindService(f4Var);
        } catch (Throwable unused2) {
        }
        if (countDownLatch.getCount() <= 0 || file2.isFile()) {
            return;
        }
        throw new z3(file.getName() + ":timeout");
    }
}
