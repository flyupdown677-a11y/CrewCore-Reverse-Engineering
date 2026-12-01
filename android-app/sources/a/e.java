package a;

import android.app.Activity;
import android.content.ClipboardManager;
import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import java.io.File;
import java.security.KeyStore;
import java.util.regex.Pattern;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f93a;

    public e(Context context) {
        t.e.e(context, "context");
        this.f93a = context;
    }

    public static SecretKey c() {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("crewcore.v3.vault.k1", null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        SecretKey secretKey = secretKeyEntry != null ? secretKeyEntry.getSecretKey() : null;
        if (secretKey != null) {
            return secretKey;
        }
        KeyGenParameterSpec.Builder randomizedEncryptionRequired = new KeyGenParameterSpec.Builder("crewcore.v3.vault.k1", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).setRandomizedEncryptionRequired(true);
        randomizedEncryptionRequired.setInvalidatedByBiometricEnrollment(false);
        KeyGenParameterSpec keyGenParameterSpecBuild = randomizedEncryptionRequired.build();
        t.e.d(keyGenParameterSpecBuild, "build(...)");
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(keyGenParameterSpecBuild);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        t.e.d(secretKeyGenerateKey, "generateKey(...)");
        return secretKeyGenerateKey;
    }

    public b.l a(String str) {
        int i2;
        b.h hVar = b.h.f656a;
        File fileE = e(str);
        if (!fileE.isFile()) {
            return b.i.f657a;
        }
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("crewcore.v3.vault.k1", null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        SecretKey secretKey = secretKeyEntry != null ? secretKeyEntry.getSecretKey() : null;
        if (secretKey == null) {
            fileE.delete();
            return new b.k();
        }
        try {
            byte[] bArrF = p.j.F(fileE);
            if (bArrF.length < 2) {
                fileE.delete();
                return hVar;
            }
            if (bArrF[0] != 1) {
                fileE.delete();
                return hVar;
            }
            byte b2 = bArrF[1];
            if (b2 == 12 && bArrF.length > (i2 = b2 + 2)) {
                byte[] bArrE = j.i.E(bArrF, 2, i2);
                byte[] bArrE2 = j.i.E(bArrF, i2, bArrF.length);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, secretKey, new GCMParameterSpec(128, bArrE));
                byte[] bArrDoFinal = cipher.doFinal(bArrE2);
                t.e.d(bArrDoFinal, "doFinal(...)");
                return new b.j(new String(bArrDoFinal, y.a.f1571a));
            }
            fileE.delete();
            return hVar;
        } catch (AEADBadTagException unused) {
            fileE.delete();
            return hVar;
        } catch (Exception unused2) {
            fileE.delete();
            return hVar;
        }
    }

    public ClipboardManager b() {
        Object dVar;
        try {
            Object systemService = this.f93a.getSystemService("clipboard");
            dVar = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        return (ClipboardManager) (dVar instanceof i.d ? null : dVar);
    }

    public boolean d(String str, String str2) {
        t.e.e(str2, "plaintext");
        try {
            File file = new File(this.f93a.getNoBackupFilesDir(), "vault");
            if (!file.isDirectory() && !file.mkdirs()) {
                throw new IllegalStateException("vault dir");
            }
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, c());
            byte[] iv = cipher.getIV();
            if (iv.length != 12) {
                throw new IllegalStateException(("unexpected IV length " + iv.length).toString());
            }
            byte[] bytes = str2.getBytes(y.a.f1571a);
            t.e.d(bytes, "getBytes(...)");
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            byte[] bArr = new byte[iv.length + 2 + bArrDoFinal.length];
            bArr[0] = 1;
            bArr[1] = (byte) iv.length;
            System.arraycopy(iv, 0, bArr, 2, iv.length);
            System.arraycopy(bArrDoFinal, 0, bArr, iv.length + 2, bArrDoFinal.length);
            File fileE = e(str);
            File file2 = new File(file, fileE.getName() + ".tmp");
            p.j.I(file2, bArr);
            if (file2.renameTo(fileE)) {
                return true;
            }
            file2.delete();
            throw new IllegalStateException("rename");
        } catch (Exception unused) {
            return false;
        }
    }

    public File e(String str) {
        Pattern patternCompile = Pattern.compile("[a-z0-9_-]{1,32}");
        t.e.d(patternCompile, "compile(...)");
        if (patternCompile.matcher(str).matches()) {
            return new File(new File(this.f93a.getNoBackupFilesDir(), "vault"), str.concat(".bin"));
        }
        throw new IllegalArgumentException("invalid record name");
    }

    public boolean f(String str) {
        File fileE = e(str);
        if (!fileE.isFile()) {
            return true;
        }
        try {
            long length = fileE.length();
            if (1 <= length && length < 1048577) {
                p.j.I(fileE, new byte[(int) length]);
            }
            return fileE.delete();
        } catch (Exception unused) {
            return false;
        }
    }

    public e(Activity activity) {
        t.e.e(activity, "context");
        Context applicationContext = activity.getApplicationContext();
        t.e.d(applicationContext, "getApplicationContext(...)");
        this.f93a = applicationContext;
    }
}
