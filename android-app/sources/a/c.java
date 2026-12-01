package a;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y.g f59a = new y.g("login-flow:finished[^\\r\\n]*?:account=([a-z-]+)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y.g f60b = new y.g("merge-login:chat-restore:([a-z-]+)");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r3.equals("already-free") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        if (r3.equals("applied") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        return a.a.f0a;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static a.a a(java.io.File r3) {
        /*
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "logs/accountbridge.previous.log"
            r0.<init>(r3, r1)
            java.lang.String r0 = c(r0)
            a.a r1 = a.a.f3d
            if (r0 != 0) goto L1d
            java.io.File r0 = new java.io.File
            java.lang.String r2 = "logs/accountbridge.log"
            r0.<init>(r3, r2)
            java.lang.String r0 = c(r0)
            if (r0 != 0) goto L1d
            return r1
        L1d:
            y.g r3 = a.c.f60b
            p.h r3 = y.g.c(r3, r0)
            java.lang.Object r3 = x.f.E(r3)
            y.d r3 = (y.d) r3
            if (r3 != 0) goto L2c
            return r1
        L2c:
            java.util.List r3 = r3.a()
            r0 = 1
            j.a0 r3 = (j.a0) r3
            java.lang.Object r3 = r3.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            int r0 = r3.hashCode()
            switch(r0) {
                case -1281977283: goto L62;
                case -793235331: goto L56;
                case -639303999: goto L4d;
                case 1246384393: goto L41;
                default: goto L40;
            }
        L40:
            goto L6a
        L41:
            java.lang.String r0 = "declined-by-game"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L4a
            goto L6a
        L4a:
            a.a r3 = a.a.f1b
            return r3
        L4d:
            java.lang.String r0 = "already-free"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L5f
            goto L6a
        L56:
            java.lang.String r0 = "applied"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L5f
            goto L6a
        L5f:
            a.a r3 = a.a.f0a
            return r3
        L62:
            java.lang.String r0 = "failed"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L6b
        L6a:
            return r1
        L6b:
            a.a r3 = a.a.f2c
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: a.c.a(java.io.File):a.a");
    }

    public static b b(File file) {
        y.d dVar;
        String strC = c(new File(file, "logs/accountbridge.previous.log"));
        if ((strC == null && (strC = c(new File(file, "logs/accountbridge.log"))) == null) || (dVar = (y.d) x.f.E(y.g.c(f59a, strC))) == null) {
            return null;
        }
        String str = (String) ((j.a0) dVar.a()).get(1);
        if (t.e.a(str, "linked")) {
            return b.f37a;
        }
        return t.e.a(str, "guest-no-friendcode") ? b.f38b : b.f39c;
    }

    public static String c(File file) {
        try {
            if (!file.isFile() || file.length() <= 0) {
                return null;
            }
            return p.j.H(file, y.a.f1571a);
        } catch (Exception unused) {
            return null;
        }
    }
}
