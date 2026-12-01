package a;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x3 extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile File f556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile String f557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long[] f559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long[] f560i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f561j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f562k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f563m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ActivityManager f564n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final PowerManager f565o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(Context context, z zVar) {
        super("crewcore-interopgen-sampler");
        t.e.e(context, "context");
        this.f552a = context;
        this.f553b = zVar;
        this.f555d = true;
        this.f557f = "-";
        this.f558g = SystemClock.elapsedRealtime();
        this.f559h = new long[3];
        this.f560i = new long[3];
        this.f561j = Long.MAX_VALUE;
        this.f562k = Long.MAX_VALUE;
        this.f563m = -1;
        Object systemService = context.getSystemService("activity");
        t.e.c(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        this.f564n = (ActivityManager) systemService;
        Object systemService2 = context.getSystemService("power");
        t.e.c(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
        this.f565o = (PowerManager) systemService2;
    }

    public static Map b(File file) {
        Object dVar;
        try {
            ArrayList arrayListG = p.j.G(file);
            ArrayList arrayList = new ArrayList();
            int size = arrayListG.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListG.get(i2);
                i2++;
                String str = (String) obj;
                String strI = y.i.I(str, ':', "");
                String string = y.i.L(y.i.G(str, ':')).toString();
                Long lC = y.q.c(y.i.I(string, ' ', string));
                i.c cVar = lC != null ? new i.c(strI, Long.valueOf(lC.longValue())) : null;
                if (cVar != null) {
                    arrayList.add(cVar);
                }
            }
            dVar = j.x.F(arrayList);
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = j.u.f1484a;
        }
        return (Map) dVar;
    }

    public final void a() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = this.f564n;
        activityManager.getMemoryInfo(memoryInfo);
        Map mapB = b(new File("/proc/meminfo"));
        int i2 = Build.VERSION.SDK_INT;
        String[] strArr = Build.SUPPORTED_ABIS;
        t.e.d(strArr, "SUPPORTED_ABIS");
        String str = (String) j.i.H(strArr);
        if (str == null) {
            str = "?";
        }
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long j2 = memoryInfo.totalMem / 1048576;
        long j3 = memoryInfo.availMem / 1048576;
        long j4 = memoryInfo.threshold / 1048576;
        boolean zIsLowRamDevice = activityManager.isLowRamDevice();
        Long l = (Long) mapB.get("SwapTotal");
        long j5 = 1024;
        long jLongValue = (l != null ? l.longValue() : -1L) / j5;
        Long l2 = (Long) mapB.get("SwapFree");
        long jLongValue2 = (l2 != null ? l2.longValue() : -1L) / j5;
        Long l3 = (Long) mapB.get("MemAvailable");
        long jLongValue3 = (l3 != null ? l3.longValue() : -1L) / j5;
        PowerManager powerManager = this.f565o;
        boolean zIsPowerSaveMode = powerManager.isPowerSaveMode();
        int currentThermalStatus = i2 >= 29 ? powerManager.getCurrentThermalStatus() : -1;
        Long l4 = (Long) b(new File("/proc/" + Process.myPid() + "/status")).get("VmRSS");
        this.f553b.c("measure:device:sdk=" + i2 + ":abi=" + str + ":cores=" + iAvailableProcessors + ":totalMb=" + j2 + ":availMb=" + j3 + ":thresholdMb=" + j4 + ":lowRam=" + zIsLowRamDevice + ":swapTotalMb=" + jLongValue + ":swapFreeMb=" + jLongValue2 + ":memAvailableMb=" + jLongValue3 + ":powerSave=" + zIsPowerSaveMode + ":thermal=" + currentThermalStatus + ":launcherRssMb=" + ((l4 != null ? l4.longValue() : -1L) / j5));
    }

    public final void c(long[] jArr) {
        long j2;
        boolean z;
        String str;
        z zVar;
        long j3;
        boolean z2;
        int i2;
        String str2;
        this.f555d = false;
        interrupt();
        z zVar2 = this.f553b;
        long[] jArr2 = this.f559h;
        long j4 = 1024;
        long j5 = jArr2[1] / j4;
        long[] jArr3 = this.f560i;
        long j6 = jArr3[1] / j4;
        long j7 = jArr2[2] / j4;
        long j8 = jArr3[2] / j4;
        long j9 = this.f561j;
        if (j9 == Long.MAX_VALUE) {
            j9 = -1;
        }
        long j10 = this.f562k;
        if (j10 == Long.MAX_VALUE) {
            j10 = -1;
        }
        boolean z3 = this.l;
        int i3 = this.f563m;
        boolean zIsPowerSaveMode = this.f565o.isPowerSaveMode();
        String str3 = this.f557f;
        if (jArr != null) {
            str = str3;
            zVar = zVar2;
            z2 = z3;
            i2 = i3;
            j3 = j10;
            j2 = j9;
            z = zIsPowerSaveMode;
            str2 = ":phase1Ms=" + jArr[0] + ":phase1HwmMb=" + (jArr[1] / j4) + ":phase2Ms=" + jArr[2] + ":phase2HwmMb=" + (jArr[3] / j4);
            if (str2 == null) {
            }
            zVar.c("measure:summary:phase1RssMaxMb=" + j5 + ":phase1SwapMaxMb=" + j6 + ":phase2RssMaxMb=" + j7 + ":phase2SwapMaxMb=" + j8 + ":minAvailMb=" + j2 + ":minSwapFreeMb=" + j3 + ":lowMemorySeen=" + z2 + ":maxThermal=" + i2 + ":powerSave=" + z + ":lastStage=" + str + str2);
        }
        j2 = j9;
        z = zIsPowerSaveMode;
        str = str3;
        zVar = zVar2;
        j3 = j10;
        z2 = z3;
        i2 = i3;
        str2 = "";
        zVar.c("measure:summary:phase1RssMaxMb=" + j5 + ":phase1SwapMaxMb=" + j6 + ":phase2RssMaxMb=" + j7 + ":phase2SwapMaxMb=" + j8 + ":minAvailMb=" + j2 + ":minSwapFreeMb=" + j3 + ":lowMemorySeen=" + z2 + ":maxThermal=" + i2 + ":powerSave=" + z + ":lastStage=" + str + str2);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00eb A[PHI: r9
      0x00eb: PHI (r9v10 long) = (r9v6 long), (r9v20 long), (r9v20 long), (r9v20 long) binds: [B:75:0x016a, B:48:0x00db, B:50:0x00e1, B:52:0x00e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0131  */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Map map;
        int i2;
        long jLongValue;
        long jLongValue2;
        j.u uVar;
        Long lC;
        Long lC2;
        Object dVar;
        j.u uVar2 = j.u.f1484a;
        int i3 = 0;
        int i4 = 0;
        while (this.f555d) {
            try {
                Thread.sleep(1000L);
                int i5 = i4 + 1;
                int i6 = this.f554c;
                File file = this.f556e;
                Object obj = null;
                if (file != null) {
                    try {
                        ArrayList arrayListG = p.j.G(new File(file, "progress.txt"));
                        ArrayList arrayList = new ArrayList();
                        int size = arrayListG.size();
                        int i7 = i3;
                        while (i7 < size) {
                            Object obj2 = arrayListG.get(i7);
                            i7++;
                            char[] cArr = new char[1];
                            cArr[i3] = '=';
                            List listC = y.i.C((String) obj2, cArr, 2);
                            if (listC.size() != 2) {
                                listC = null;
                            }
                            i.c cVar = listC != null ? new i.c(listC.get(i3), listC.get(1)) : null;
                            if (cVar != null) {
                                arrayList.add(cVar);
                            }
                        }
                        dVar = j.x.F(arrayList);
                    } catch (Throwable th) {
                        dVar = new i.d(th);
                    }
                    if (dVar instanceof i.d) {
                        dVar = uVar2;
                    }
                    map = (Map) dVar;
                } else {
                    map = null;
                }
                if (map == null) {
                    map = uVar2;
                }
                String str = (String) map.get("stage");
                if (str == null) {
                    str = "-";
                }
                if (!str.equals("-")) {
                    this.f557f = "p" + this.f554c + ":" + str;
                }
                String str2 = (String) map.get("rssKb");
                if (((str2 == null || (lC2 = y.q.c(str2)) == null) ? -1L : lC2.longValue()) >= 0) {
                    Object obj3 = map.get("rssKb");
                    t.e.b(obj3);
                    jLongValue = Long.parseLong((String) obj3);
                    String str3 = (String) map.get("swapKb");
                    if (str3 == null || (lC = y.q.c(str3)) == null) {
                        jLongValue2 = 0;
                    } else {
                        jLongValue2 = lC.longValue();
                        if (jLongValue2 < 0) {
                            jLongValue2 = 0;
                        }
                    }
                } else {
                    List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = this.f564n.getRunningAppProcesses();
                    if (runningAppProcesses != null) {
                        for (Object obj4 : runningAppProcesses) {
                            if (t.e.a(((ActivityManager.RunningAppProcessInfo) obj4).processName, this.f552a.getPackageName() + ":interopgen")) {
                                obj = obj4;
                                break;
                            }
                        }
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj;
                        if (runningAppProcessInfo != null) {
                            i2 = runningAppProcessInfo.pid;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = 0;
                    }
                    Map mapB = i2 > 0 ? b(new File("/proc/" + i2 + "/status")) : uVar2;
                    Long l = (Long) mapB.get("VmRSS");
                    jLongValue = l != null ? l.longValue() : 0L;
                    Long l2 = (Long) mapB.get("VmSwap");
                    if (l2 != null) {
                        jLongValue2 = l2.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                }
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                this.f564n.getMemoryInfo(memoryInfo);
                Long l3 = (Long) b(new File("/proc/meminfo")).get("SwapFree");
                long j2 = 1024;
                long jLongValue3 = (l3 != null ? l3.longValue() : -1L) / j2;
                if (1 <= i6 && i6 < 3) {
                    long[] jArr = this.f559h;
                    jArr[i6] = Math.max(jArr[i6], jLongValue);
                    long[] jArr2 = this.f560i;
                    jArr2[i6] = Math.max(jArr2[i6], jLongValue2);
                }
                this.f561j = Math.min(this.f561j, memoryInfo.availMem / 1048576);
                if (jLongValue3 >= 0) {
                    this.f562k = Math.min(this.f562k, jLongValue3);
                }
                if (memoryInfo.lowMemory) {
                    this.l = true;
                }
                int currentThermalStatus = Build.VERSION.SDK_INT >= 29 ? this.f565o.getCurrentThermalStatus() : -1;
                this.f563m = Math.max(this.f563m, currentThermalStatus);
                if (i5 % 10 == 0) {
                    z zVar = this.f553b;
                    j.u uVar3 = uVar2;
                    long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.f558g) / ((long) 1000);
                    long j3 = jLongValue / j2;
                    long j4 = jLongValue2 / j2;
                    String str4 = (String) map.get("gcHeapMb");
                    if (str4 == null) {
                        str4 = "?";
                    }
                    uVar = uVar3;
                    String str5 = (String) map.get("cpuMs");
                    if (str5 == null) {
                        str5 = "?";
                    }
                    String str6 = (String) map.get("threads");
                    if (str6 == null) {
                        str6 = "?";
                    }
                    int i8 = currentThermalStatus;
                    long j5 = memoryInfo.availMem / 1048576;
                    boolean z = memoryInfo.lowMemory;
                    g4 g4Var = g4.f151a;
                    zVar.c("measure:sample:phase=" + i6 + ":t=" + jElapsedRealtime + "s:stage=" + str + ":genRssMb=" + j3 + ":genSwapMb=" + j4 + ":gcHeapMb=" + str4 + ":cpuMs=" + str5 + ":threads=" + str6 + ":availMb=" + j5 + ":low=" + z + ":swapFreeMb=" + jLongValue3 + ":thermal=" + i8 + ":fg=" + g4.f153c);
                } else {
                    uVar = uVar2;
                }
                i3 = 0;
                uVar2 = uVar;
                i4 = i5;
            } catch (InterruptedException unused) {
                return;
            }
        }
    }
}
