package a;

import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y4 f245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Thread f247g;

    public j4(File file, File file2, p1 p1Var) {
        t.e.e(file, "workspaceDir");
        this.f241a = file2;
        this.f242b = new Handler(Looper.getMainLooper());
        this.f243c = new File(file, "logs");
        this.f244d = new LinkedHashMap();
        this.f245e = new y4(new f5(this, p1Var));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(String str, i4 i4Var) throws IllegalAccessException, IOException, InvocationTargetException {
        File file = i4Var.f215a;
        StringBuilder sb = i4Var.f217c;
        if (file.isFile()) {
            long length = file.length();
            if (length < i4Var.f216b) {
                i4Var.f216b = 0L;
                sb.setLength(0);
            }
            long j2 = i4Var.f216b;
            if (length == j2) {
                return;
            }
            long jMin = Math.min(length - j2, 131072L);
            byte[] bArr = new byte[(int) jMin];
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                randomAccessFile.seek(i4Var.f216b);
                randomAccessFile.readFully(bArr);
                randomAccessFile.close();
                i4Var.f216b += jMin;
                sb.append(new String(bArr, y.a.f1571a));
                for (int iIndexOf = sb.indexOf("\n"); iIndexOf >= 0; iIndexOf = sb.indexOf("\n")) {
                    String strSubstring = sb.substring(0, iIndexOf);
                    sb.delete(0, iIndexOf + 1);
                    t.e.b(strSubstring);
                    y4 y4Var = this.f245e;
                    y4Var.getClass();
                    t.e.e(str, "logName");
                    switch (str.hashCode()) {
                        case -1191905043:
                            if (str.equals("native.log")) {
                                if (y.i.j(strSubstring, "hook-installed", false)) {
                                    y4Var.a("engine-hooked", null);
                                }
                                if (y.i.j(strSubstring, "hook-removed", false) || y.i.j(strSubstring, "chainloader-started", false)) {
                                    y4Var.a("engine-ready", null);
                                }
                                if (y.i.j(strSubstring, "chainloader-started", false)) {
                                    y4Var.a("mods-loading", null);
                                }
                                if (y.i.j(strSubstring, "chainloader:initialised", false)) {
                                    y4Var.a("mods-framework-ready", null);
                                }
                                if (y.i.j(strSubstring, "boot-error:", false) && w.c(strSubstring)) {
                                    y4Var.a("mods-failed-memory", null);
                                }
                                if (y.i.j(strSubstring, "chainloader-failed", false) || y.i.j(strSubstring, "chainloader:failed:", false)) {
                                    y4Var.a("mods-failed", null);
                                }
                            }
                            break;
                        case -940787380:
                            if (!str.equals("accountbridge.log")) {
                                break;
                            } else {
                                y4Var.a("account-alive", null);
                                if (y.i.j(strSubstring, "login-flow:waiting", false)) {
                                    y4Var.a("account-flow-waiting", y4.b(strSubstring));
                                    if (y.i.j(strSubstring, "minorGate=yes", false)) {
                                        y4Var.a("account-minor-gate", null);
                                    }
                                }
                                int iP = y.i.p(strSubstring, "nativeAuthState=", 0, false, 6);
                                if (iP < 0) {
                                    if (y.i.j(strSubstring, "merge-login:outcome:platform-login-completed", false)) {
                                        y4Var.f614d = true;
                                        y4Var.a("account-in-play", null);
                                        y4Var.a("account-signed-in", null);
                                    } else if (y4Var.f614d && (y.i.j(strSubstring, "merge-login:outcome:game-went-offline", false) || y.i.j(strSubstring, "merge-login:failed:", false) || y.i.j(strSubstring, "merge-login:skipped:", false))) {
                                        y4Var.a("account-guest", null);
                                    }
                                    break;
                                } else {
                                    String strSubstring2 = strSubstring.substring(iP + 16);
                                    t.e.d(strSubstring2, "substring(...)");
                                    Integer numB = y.q.b(y.i.L(strSubstring2).toString());
                                    if (numB != null) {
                                        int iIntValue = numB.intValue();
                                        if (iIntValue == 0) {
                                            y4Var.a("account-absent", null);
                                            break;
                                        } else {
                                            switch (iIntValue) {
                                                case 4:
                                                    y4Var.f614d = true;
                                                    y4Var.a("account-in-play", null);
                                                    y4Var.a("account-signed-in", null);
                                                    break;
                                                case 5:
                                                case 6:
                                                case 7:
                                                case 8:
                                                    y4Var.f614d = true;
                                                    y4Var.a("account-in-play", null);
                                                    y4Var.a("account-guest", null);
                                                    break;
                                                default:
                                                    if (iIntValue >= 1) {
                                                        y4Var.f614d = true;
                                                        y4Var.a("account-in-play", null);
                                                    }
                                                    break;
                                            }
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                            break;
                        case -301699586:
                            if (str.equals("host.log")) {
                                if (y.r.i(strSubstring, "pluginsLoaded=", false)) {
                                    y4Var.f613c = y.q.b(y.i.L(y.i.y(strSubstring, "pluginsLoaded=")).toString());
                                } else if (y.r.i(strSubstring, "pluginsLoadedEvidence=chainloader-finished", false)) {
                                    y4Var.a("plugins-loaded", y4Var.f613c);
                                }
                            }
                            break;
                        case 1625607158:
                            if (str.equals("launcher.log")) {
                                if (y.i.j(strSubstring, "inspect:ok", false)) {
                                    y4Var.a("game-found", null);
                                }
                                if (y.i.j(strSubstring, "stageLibs:ok", false)) {
                                    y4Var.a("files-ready", null);
                                }
                                if (y.i.j(strSubstring, "gameResources:ok", false)) {
                                    y4Var.a("resources-ready", null);
                                }
                                if (y.i.j(strSubstring, "crypto:ready", false)) {
                                    y4Var.a("crypto-ready", null);
                                }
                                if (y.i.j(strSubstring, "game:create:ok", false)) {
                                    y4Var.a("game-open", null);
                                }
                                if (y.i.j(strSubstring, "launch:game-surface-gave-up", false)) {
                                    y4Var.a("surface-gave-up", null);
                                }
                            }
                            break;
                        case 2114684060:
                            if (str.equals("androidfix.log")) {
                                if (t.e.a(y.i.L(strSubstring).toString(), "game-ready:menu-found")) {
                                    y4Var.a("game-menu-found", null);
                                }
                                if (y.i.j(strSubstring, "game-ready:waiting:startup-unfinished", false)) {
                                    y4Var.a("game-startup-waiting", y4.b(strSubstring));
                                }
                            }
                            break;
                    }
                }
                if (sb.length() > 4096) {
                    sb.setLength(0);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.b.f(randomAccessFile, th);
                    throw th2;
                }
            }
        }
    }

    public final void b() {
        this.f246f = false;
        try {
            Thread thread = this.f247g;
            if (thread != null) {
                thread.interrupt();
            }
        } catch (Throwable unused) {
        }
        this.f247g = null;
    }
}
