package d;

import a.r1;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f719d = b.b.z("alg", "kid", "typ");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y.g f720e = new y.g("[A-Za-z0-9._-]{1,128}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r1 f722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f723c;

    public i(h hVar, r1 r1Var, e eVar) {
        t.e.e(eVar, "replayGuard");
        this.f721a = hVar;
        this.f722b = r1Var;
        this.f723c = eVar;
    }

    public static byte[] a(byte[] bArr, int i2, int i3) {
        if (i2 >= 0 && i3 > i2 && i3 <= bArr.length) {
            Charset charset = StandardCharsets.US_ASCII;
            t.e.d(charset, "US_ASCII");
            String str = new String(bArr, i2, i3 - i2, charset);
            if (y.i.o(str, '=', 0, 6) < 0) {
                try {
                    byte[] bArrDecode = Base64.getUrlDecoder().decode(str);
                    if (t.e.a(Base64.getUrlEncoder().withoutPadding().encodeToString(bArrDecode), str)) {
                        return bArrDecode;
                    }
                    t.e.b(bArrDecode);
                    j.i.F(bArrDecode);
                    return null;
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        return null;
    }

    public final s b(byte[] bArr) {
        int i2;
        PublicKey publicKey;
        boolean zVerify;
        String str;
        boolean z;
        i.c cVar;
        p pVar = p.r;
        if (bArr.length == 0 || bArr.length > 12288) {
            return new r(p.f742o);
        }
        int[] iArr = new int[2];
        int length = bArr.length;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            p pVar2 = p.f743p;
            p pVar3 = p.q;
            if (i3 >= length) {
                if (i4 == 2 && (i2 = iArr[0]) != 0) {
                    int i5 = iArr[1];
                    if (i5 > i2 + 1 && i5 != bArr.length - 1) {
                        byte[] bArrA = a(bArr, 0, i2);
                        if (bArrA == null) {
                            return new r(pVar3);
                        }
                        try {
                            CharsetDecoder charsetDecoderNewDecoder = StandardCharsets.UTF_8.newDecoder();
                            CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
                            try {
                                String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArrA)).toString();
                                t.e.b(string);
                                b0 b0Var = new b0(string);
                                b0Var.h();
                                LinkedHashMap linkedHashMap = b0Var.d(0).f764a;
                                b0Var.h();
                                String str2 = null;
                                if (b0Var.f684b != string.length()) {
                                    b0.g();
                                    throw null;
                                }
                                j.i.F(bArrA);
                                Set<String> setKeySet = linkedHashMap.keySet();
                                if (setKeySet == null || !setKeySet.isEmpty()) {
                                    for (String str3 : setKeySet) {
                                        if (t.e.a(str3, "jku") || t.e.a(str3, "x5u")) {
                                            return new r(p.f746u);
                                        }
                                    }
                                }
                                p pVar4 = p.f744s;
                                if (setKeySet == null || !setKeySet.isEmpty()) {
                                    Iterator it = setKeySet.iterator();
                                    while (it.hasNext()) {
                                        if (!f719d.contains((String) it.next())) {
                                            return new r(pVar4);
                                        }
                                    }
                                }
                                Object obj = linkedHashMap.get("alg");
                                z zVar = obj instanceof z ? (z) obj : null;
                                p pVar5 = p.f745t;
                                if (zVar == null) {
                                    return new r(pVar5);
                                }
                                String str4 = zVar.f765a;
                                if (!e.c.f831b.contains(str4) || !str4.equals("RS256")) {
                                    return new r(pVar5);
                                }
                                Object obj2 = linkedHashMap.get("typ");
                                z zVar2 = obj2 instanceof z ? (z) obj2 : null;
                                String str5 = zVar2 != null ? zVar2.f765a : null;
                                if (str5 != null && !str5.equals("JWT")) {
                                    return new r(pVar4);
                                }
                                Object obj3 = linkedHashMap.get("kid");
                                z zVar3 = obj3 instanceof z ? (z) obj3 : null;
                                p pVar6 = p.f747v;
                                if (zVar3 == null) {
                                    return new r(pVar6);
                                }
                                String str6 = zVar3.f765a;
                                if (!f720e.d(str6)) {
                                    return new r(pVar6);
                                }
                                h hVar = this.f721a;
                                try {
                                    publicKey = (PublicKey) hVar.c(false).get(str6);
                                    if (publicKey == null && (publicKey = (PublicKey) hVar.c(true).get(str6)) == null) {
                                        publicKey = null;
                                    }
                                } catch (Exception unused) {
                                }
                                if (publicKey == null) {
                                    return new r(pVar6);
                                }
                                if (!(publicKey instanceof RSAPublicKey) || ((RSAPublicKey) publicKey).getModulus().bitLength() < 2048) {
                                    return new r(p.f748w);
                                }
                                byte[] bArrA2 = a(bArr, iArr[1] + 1, bArr.length);
                                if (bArrA2 == null) {
                                    return new r(pVar3);
                                }
                                try {
                                    Signature signature = Signature.getInstance("SHA256withRSA");
                                    signature.initVerify(publicKey);
                                    signature.update(bArr, 0, iArr[1]);
                                    zVerify = signature.verify(bArrA2);
                                    j.i.F(bArrA2);
                                } catch (Exception unused2) {
                                    j.i.F(bArrA2);
                                    zVerify = false;
                                } catch (Throwable th) {
                                    j.i.F(bArrA2);
                                    throw th;
                                }
                                if (!zVerify) {
                                    return new r(p.f749x);
                                }
                                byte[] bArrA3 = a(bArr, iArr[0] + 1, iArr[1]);
                                if (bArrA3 == null) {
                                    return new r(pVar3);
                                }
                                try {
                                    CharsetDecoder charsetDecoderNewDecoder2 = StandardCharsets.UTF_8.newDecoder();
                                    CodingErrorAction codingErrorAction2 = CodingErrorAction.REPORT;
                                    try {
                                        String string2 = charsetDecoderNewDecoder2.onMalformedInput(codingErrorAction2).onUnmappableCharacter(codingErrorAction2).decode(ByteBuffer.wrap(bArrA3)).toString();
                                        t.e.b(string2);
                                        b0 b0Var2 = new b0(string2);
                                        b0Var2.h();
                                        y yVarD = b0Var2.d(0);
                                        b0Var2.h();
                                        if (b0Var2.f684b != string2.length()) {
                                            b0.g();
                                            throw null;
                                        }
                                        j.i.F(bArrA3);
                                        boolean zContainsAll = yVarD.f764a.keySet().containsAll(e.c.f833d);
                                        p pVar7 = p.f750y;
                                        if (!zContainsAll) {
                                            return new r(pVar7);
                                        }
                                        Object obj4 = yVarD.f764a.get("iss");
                                        z zVar4 = obj4 instanceof z ? (z) obj4 : null;
                                        p pVar8 = p.z;
                                        if (zVar4 == null) {
                                            return new r(pVar8);
                                        }
                                        if (!e.c.f832c.contains(zVar4.f765a)) {
                                            return new r(pVar8);
                                        }
                                        Object obj5 = yVarD.f764a.get("aud");
                                        z zVar5 = obj5 instanceof z ? (z) obj5 : null;
                                        p pVar9 = p.A;
                                        if (zVar5 == null) {
                                            return new r(pVar9);
                                        }
                                        String str7 = zVar5.f765a;
                                        a0 a0Var = (a0) yVarD.f764a.get("azp");
                                        p pVar10 = p.B;
                                        if (a0Var == null) {
                                            str = null;
                                        } else {
                                            if (!(a0Var instanceof z)) {
                                                return new r(pVar10);
                                            }
                                            str = ((z) a0Var).f765a;
                                        }
                                        Map map = (Map) this.f722b.f410b;
                                        Integer num = (Integer) map.get(str7);
                                        if (num == null || (str != null && map.get(str) == null)) {
                                            num = null;
                                        }
                                        if (num == null) {
                                            if (str != null) {
                                                pVar9 = pVar10;
                                            }
                                            return new r(pVar9);
                                        }
                                        int iIntValue = num.intValue();
                                        Object obj6 = yVarD.f764a.get("sub");
                                        z zVar6 = obj6 instanceof z ? (z) obj6 : null;
                                        if (zVar6 == null) {
                                            return new r(pVar7);
                                        }
                                        String str8 = zVar6.f765a;
                                        if (!(str8.length() == 0) && str8.length() <= 255) {
                                            int i6 = 0;
                                            while (true) {
                                                if (i6 >= str8.length()) {
                                                    z = false;
                                                    break;
                                                }
                                                char cCharAt = str8.charAt(i6);
                                                if (!('!' <= cCharAt && cCharAt < 127)) {
                                                    z = true;
                                                    break;
                                                }
                                                i6++;
                                            }
                                            if (!z) {
                                                Object obj7 = yVarD.f764a.get("iat");
                                                x xVar = obj7 instanceof x ? (x) obj7 : null;
                                                p pVar11 = p.C;
                                                if (xVar != null) {
                                                    y.g gVar = x.f762b;
                                                    String str9 = xVar.f763a;
                                                    Long lC = !gVar.d(str9) ? null : y.q.c(str9);
                                                    if (lC != null) {
                                                        long jLongValue = lC.longValue();
                                                        Object obj8 = yVarD.f764a.get("exp");
                                                        x xVar2 = obj8 instanceof x ? (x) obj8 : null;
                                                        if (xVar2 != null) {
                                                            String str10 = xVar2.f763a;
                                                            Long lC2 = !gVar.d(str10) ? null : y.q.c(str10);
                                                            if (lC2 != null) {
                                                                long jLongValue2 = lC2.longValue();
                                                                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                                                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                                                if (!(0 <= jCurrentTimeMillis && jCurrentTimeMillis < 253402300800L) || jElapsedRealtime < 0) {
                                                                    cVar = new i.c(null, p.F);
                                                                } else if (!(0 <= jLongValue && jLongValue < 253402300800L)) {
                                                                    cVar = new i.c(null, pVar11);
                                                                } else if (!(0 <= jLongValue2 && jLongValue2 < 253402300800L) || jLongValue2 <= jLongValue) {
                                                                    cVar = new i.c(null, pVar11);
                                                                } else if (jLongValue2 - jLongValue > 3600) {
                                                                    cVar = new i.c(null, p.D);
                                                                } else if (jLongValue > jCurrentTimeMillis + 60) {
                                                                    cVar = new i.c(null, pVar11);
                                                                } else {
                                                                    cVar = jLongValue2 - jCurrentTimeMillis < 300 ? new i.c(null, p.E) : new i.c(new e0(jLongValue2, jCurrentTimeMillis, jElapsedRealtime), null);
                                                                }
                                                                e0 e0Var = (e0) cVar.f1454a;
                                                                p pVar12 = (p) cVar.f1455b;
                                                                if (e0Var == null) {
                                                                    if (pVar12 != null) {
                                                                        pVar11 = pVar12;
                                                                    }
                                                                    return new r(pVar11);
                                                                }
                                                                Object obj9 = yVarD.f764a.get("name");
                                                                z zVar7 = obj9 instanceof z ? (z) obj9 : null;
                                                                String str11 = zVar7 != null ? zVar7.f765a : null;
                                                                String str12 = "Google account";
                                                                if (str11 != null) {
                                                                    StringBuilder sb = new StringBuilder(Math.min(str11.length(), 64));
                                                                    for (int i7 = 0; i7 < str11.length(); i7++) {
                                                                        char cCharAt2 = str11.charAt(i7);
                                                                        if (sb.length() >= 64) {
                                                                            break;
                                                                        }
                                                                        if (!Character.isISOControl(cCharAt2) && (55296 > cCharAt2 || cCharAt2 >= 57344)) {
                                                                            sb.append(cCharAt2);
                                                                        }
                                                                    }
                                                                    String string3 = sb.toString();
                                                                    t.e.d(string3, "toString(...)");
                                                                    String string4 = y.i.L(string3).toString();
                                                                    if (string4.length() != 0) {
                                                                        str12 = string4;
                                                                    }
                                                                }
                                                                Object obj10 = yVarD.f764a.get("picture");
                                                                z zVar8 = obj10 instanceof z ? (z) obj10 : null;
                                                                String str13 = zVar8 != null ? zVar8.f765a : null;
                                                                String string5 = str13 != null ? y.i.L(str13).toString() : null;
                                                                if (string5 == null) {
                                                                    string5 = "";
                                                                }
                                                                if (string5.length() != 0 && string5.length() <= 512 && y.r.i(string5, "https://", false)) {
                                                                    String strY = y.i.y(string5, "https://");
                                                                    char[] cArr = {'/', '?', '#'};
                                                                    for (int i8 = 0; i8 < 3; i8++) {
                                                                        strY = y.i.I(strY, cArr[i8], strY);
                                                                    }
                                                                    String lowerCase = strY.toLowerCase(Locale.ROOT);
                                                                    t.e.d(lowerCase, "toLowerCase(...)");
                                                                    if (lowerCase.length() != 0 && !y.i.k(lowerCase, '@') && y.r.d(lowerCase, ".googleusercontent.com")) {
                                                                        for (int i9 = 0; i9 < string5.length(); i9++) {
                                                                            char cCharAt3 = string5.charAt(i9);
                                                                            if (cCharAt3 > ' ' && cCharAt3 != 127) {
                                                                            }
                                                                        }
                                                                        str2 = string5;
                                                                    }
                                                                }
                                                                return new q(new c(bArr, str12, str2, iIntValue, e0Var, this.f723c));
                                                            }
                                                        }
                                                        return new r(pVar11);
                                                    }
                                                }
                                                return new r(pVar11);
                                            }
                                        }
                                        return new r(pVar7);
                                    } catch (Exception unused3) {
                                        throw new c0();
                                    }
                                } catch (c0 unused4) {
                                    j.i.F(bArrA3);
                                    return new r(pVar);
                                }
                            } catch (Exception unused5) {
                                throw new c0();
                            }
                        } catch (c0 unused6) {
                            j.i.F(bArrA);
                            return new r(pVar);
                        }
                    }
                }
                return new r(pVar2);
            }
            byte b2 = bArr[i3];
            if (b2 != 46) {
                int i10 = b2 & 255;
                if ((65 > i10 || i10 >= 91) && ((97 > i10 || i10 >= 123) && ((48 > i10 || i10 >= 58) && i10 != 45 && i10 != 95))) {
                    return new r(pVar3);
                }
            } else {
                if (i4 >= 2) {
                    return new r(pVar2);
                }
                iArr[i4] = i3;
                i4++;
            }
            i3++;
        }
    }
}
