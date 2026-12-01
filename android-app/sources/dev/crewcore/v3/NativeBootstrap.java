package dev.crewcore.v3;

import a.i1;
import i.f;
import java.io.File;
import java.util.Iterator;
import t.e;

/* JADX INFO: loaded from: classes.dex */
public final class NativeBootstrap {
    public static final String LIBRARY_NAME = "crewcore_fengine_v3";
    private static volatile String loadFailure;
    public static final NativeBootstrap INSTANCE = new NativeBootstrap();
    private static final i.a loaded$delegate = new f(new i1(4));

    public static final class Report {
        public final String detail;
        public final long elapsedMs;
        public final int errorCode;
        public final int statusCode;

        public Report(int i2, int i3, String str, long j2) {
            e.e(str, "detail");
            this.statusCode = i2;
            this.errorCode = i3;
            this.detail = str;
            this.elapsedMs = j2;
        }

        public final f.a getError() {
            Object next;
            int i2 = this.errorCode;
            f.a.f840b.getClass();
            Iterator it = f.a.f843e.iterator();
            do {
                j.b bVar = (j.b) it;
                if (!bVar.hasNext()) {
                    next = null;
                    break;
                }
                next = bVar.next();
            } while (((f.a) next).f844a != i2);
            return (f.a) next;
        }

        public final boolean getOk() {
            return this.errorCode == 0;
        }

        public final f.b getStatus() {
            Object next;
            int i2 = this.statusCode;
            f.b.f845b.getClass();
            Iterator it = f.b.f847d.iterator();
            do {
                j.b bVar = (j.b) it;
                if (!bVar.hasNext()) {
                    next = null;
                    break;
                }
                next = bVar.next();
            } while (((f.b) next).f848a != i2);
            return (f.b) next;
        }

        public String toString() {
            Object objValueOf;
            Object objValueOf2;
            f.b status = getStatus();
            if (status == null || (objValueOf = status.name()) == null) {
                objValueOf = Integer.valueOf(this.statusCode);
            }
            f.a error = getError();
            if (error == null || (objValueOf2 = error.name()) == null) {
                objValueOf2 = Integer.valueOf(this.errorCode);
            }
            return "Report(status=" + objValueOf + ", error=" + objValueOf2 + ", detail='" + this.detail + "', elapsedMs=" + this.elapsedMs + ")";
        }
    }

    private NativeBootstrap() {
    }

    private final boolean getLoaded() {
        return ((Boolean) ((f) loaded$delegate).a()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean loaded_delegate$lambda$0() {
        try {
            System.loadLibrary(LIBRARY_NAME);
            return true;
        } catch (UnsatisfiedLinkError e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "native library could not be loaded";
            }
            loadFailure = message;
            return false;
        }
    }

    private static final native int nativeAbiVersion();

    private static final native Report nativeBoot(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i3, boolean z);

    private static final native Report nativeBootGame(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i3, boolean z);

    private static final native boolean nativeIsBooted();

    private static final native void nativeShutdown();

    public final Report boot(File file, File file2, File file3, File file4, File file5, String str, String str2, int i2, boolean z) {
        e.e(file, "workspaceDir");
        e.e(file2, "runtimeDir");
        e.e(file3, "managedDir");
        e.e(file4, "pluginDir");
        e.e(file5, "logDir");
        e.e(str, "targetPackage");
        if (!getLoaded()) {
            String str3 = loadFailure;
            if (str3 == null) {
                str3 = "native library unavailable";
            }
            return new Report(9, 4, str3, 0L);
        }
        int iNativeAbiVersion = nativeAbiVersion();
        if (iNativeAbiVersion != 2) {
            return new Report(9, 1, "native ABI " + iNativeAbiVersion + ", loader ABI 2", 0L);
        }
        String absolutePath = file.getAbsolutePath();
        e.d(absolutePath, "getAbsolutePath(...)");
        String absolutePath2 = file2.getAbsolutePath();
        e.d(absolutePath2, "getAbsolutePath(...)");
        String absolutePath3 = file3.getAbsolutePath();
        e.d(absolutePath3, "getAbsolutePath(...)");
        String absolutePath4 = file4.getAbsolutePath();
        e.d(absolutePath4, "getAbsolutePath(...)");
        String absolutePath5 = file5.getAbsolutePath();
        e.d(absolutePath5, "getAbsolutePath(...)");
        return nativeBoot(2, absolutePath, absolutePath2, absolutePath3, absolutePath4, absolutePath5, str, str2, i2, z);
    }

    public final Report bootGame(File file, File file2, File file3, File file4, File file5, String str, File file6, int i2, boolean z) {
        e.e(file, "workspaceDir");
        e.e(file2, "runtimeDir");
        e.e(file3, "managedDir");
        e.e(file4, "pluginDir");
        e.e(file5, "logDir");
        e.e(str, "targetPackage");
        e.e(file6, "gameLibDir");
        if (!getLoaded()) {
            String str2 = loadFailure;
            if (str2 == null) {
                str2 = "native library unavailable";
            }
            return new Report(9, 4, str2, 0L);
        }
        int iNativeAbiVersion = nativeAbiVersion();
        if (iNativeAbiVersion != 2) {
            return new Report(9, 1, "native ABI " + iNativeAbiVersion + ", loader ABI 2", 0L);
        }
        String absolutePath = file.getAbsolutePath();
        e.d(absolutePath, "getAbsolutePath(...)");
        String absolutePath2 = file2.getAbsolutePath();
        e.d(absolutePath2, "getAbsolutePath(...)");
        String absolutePath3 = file3.getAbsolutePath();
        e.d(absolutePath3, "getAbsolutePath(...)");
        String absolutePath4 = file4.getAbsolutePath();
        e.d(absolutePath4, "getAbsolutePath(...)");
        String absolutePath5 = file5.getAbsolutePath();
        e.d(absolutePath5, "getAbsolutePath(...)");
        String absolutePath6 = file6.getAbsolutePath();
        e.d(absolutePath6, "getAbsolutePath(...)");
        return nativeBootGame(2, absolutePath, absolutePath2, absolutePath3, absolutePath4, absolutePath5, str, absolutePath6, i2, z);
    }

    public final String getLoadFailure() {
        return loadFailure;
    }

    public final boolean isAvailable() {
        return getLoaded();
    }

    public final boolean isBooted() {
        return getLoaded() && nativeIsBooted();
    }

    public final void shutdown() {
        if (getLoaded()) {
            nativeShutdown();
        }
    }
}
