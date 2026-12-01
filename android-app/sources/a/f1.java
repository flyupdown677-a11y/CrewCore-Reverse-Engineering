package a;

import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f119b;

    public f1(File file, File file2) {
        this.f118a = file;
        this.f119b = file2;
    }

    public static String b(File file) {
        Object dVar;
        try {
            if (!file.isFile()) {
                file = null;
            }
            dVar = file != null ? p.j.H(file, y.a.f1571a) : null;
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        return (String) (dVar instanceof i.d ? null : dVar);
    }

    public static boolean e(File file, d1 d1Var) {
        Object dVar;
        try {
            File parentFile = file.getParentFile();
            if (parentFile == null || !parentFile.isDirectory()) {
                return false;
            }
            p.j.J(file, d1Var.f82a, y.a.f1571a);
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

    public final d1 a(String str, SecureRandom secureRandom) throws NoSuchAlgorithmException {
        d1 d1Var;
        y.g gVar = d1.f81b;
        File file = this.f118a;
        d1 d1VarE = n1.E(b(new File(file, "crewcore_device.id")));
        File file2 = this.f119b;
        if (d1VarE != null) {
            File file3 = new File(file2, "crewcore_device.id");
            if (!t.e.a(n1.E(b(file3)), d1VarE)) {
                e(file3, d1VarE);
            }
            return d1VarE;
        }
        d1 d1VarE2 = n1.E(b(new File(file2, "crewcore_device.id")));
        if (d1VarE2 != null) {
            e(new File(file, "crewcore_device.id"), d1VarE2);
            return d1VarE2;
        }
        String string = str != null ? y.i.L(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            d1Var = null;
        } else {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            Charset charset = StandardCharsets.UTF_8;
            t.e.d(charset, "UTF_8");
            byte[] bytes = string.getBytes(charset);
            t.e.d(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            t.e.b(bArrDigest);
            d1Var = new d1(n1.t(bArrDigest));
        }
        if (d1Var == null) {
            t.e.e(secureRandom, "random");
            byte[] bArr = new byte[16];
            secureRandom.nextBytes(bArr);
            d1Var = new d1(n1.t(bArr));
        }
        boolean zE = e(new File(file, "crewcore_device.id"), d1Var);
        boolean zE2 = e(new File(file2, "crewcore_device.id"), d1Var);
        if (zE || zE2) {
            return d1Var;
        }
        return null;
    }

    public final boolean c(long j2) {
        Object dVar;
        Object dVar2;
        r1 r1VarL;
        File file = new File(this.f118a, "crewcore_auth.handoff");
        if (!file.isFile()) {
            return false;
        }
        try {
            boolean z = true;
            if (file.length() <= 16384 && (r1VarL = n1.L(p.j.F(file))) != null) {
                String strC = r1VarL.c("token");
                if (strC == null) {
                    strC = null;
                    break;
                }
                if (strC.length() != 0 && strC.length() <= 4096) {
                    for (int i2 = 0; i2 < strC.length(); i2++) {
                        char cCharAt = strC.charAt(i2);
                        if ('!' <= cCharAt && cCharAt < 127) {
                        }
                    }
                }
                strC = null;
                break;
                if (strC != null) {
                    y.g gVar = d1.f81b;
                    d1 d1VarE = n1.E(r1VarL.c("hwid"));
                    if (d1VarE != null) {
                        z = true ^ (((e2) new b2(j2, d1VarE).c(strC)) instanceof c2);
                    }
                }
            }
            dVar = Boolean.valueOf(z);
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        Object obj = Boolean.TRUE;
        if (dVar instanceof i.d) {
            dVar = obj;
        }
        if (!((Boolean) dVar).booleanValue()) {
            return false;
        }
        try {
            dVar2 = Boolean.valueOf(file.delete());
        } catch (Throwable th2) {
            dVar2 = new i.d(th2);
        }
        Object obj2 = Boolean.FALSE;
        if (dVar2 instanceof i.d) {
            dVar2 = obj2;
        }
        return ((Boolean) dVar2).booleanValue();
    }

    public final boolean d(String str, g1 g1Var, d1 d1Var) {
        Object dVar;
        File file = this.f118a;
        try {
            if (!file.isDirectory()) {
                return false;
            }
            File file2 = new File(file, "crewcore_auth.handoff");
            new File(file, "crewcore_auth.signout").delete();
            String str2 = (String) new e1(g1Var, d1Var, 0).c(str);
            Charset charset = StandardCharsets.UTF_8;
            t.e.d(charset, "UTF_8");
            p.j.J(file2, str2, charset);
            file2.setReadable(false, false);
            file2.setWritable(false, false);
            file2.setReadable(true, true);
            file2.setWritable(true, true);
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
}
