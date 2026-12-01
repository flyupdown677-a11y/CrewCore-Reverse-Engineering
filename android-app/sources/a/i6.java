package a;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class i6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y.g f223a = new y.g("\\d{4}\\.\\d+\\.\\d+[fpab]\\d+");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y.g f224b = new y.g("(?i)stub|harness|fake|mock|placeholder");

    public static String a(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 96860) {
            if (iHashCode != 117110) {
                if (iHashCode == 93084186 && str.equals("arm64")) {
                    return "arm64-v8a";
                }
            } else if (str.equals("x86")) {
                return "x86";
            }
        } else if (str.equals("arm")) {
            return "armeabi-v7a";
        }
        return str;
    }

    public static String b(PackageInfo packageInfo) {
        Signature[] apkContentsSigners;
        Signature signature;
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
            return null;
        }
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(signature.toByteArray());
        t.e.b(bArrDigest);
        return j.i.I(bArrDigest, new o(18));
    }
}
