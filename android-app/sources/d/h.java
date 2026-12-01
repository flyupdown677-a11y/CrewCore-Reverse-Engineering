package d;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y.g f715b = new y.g("[A-Za-z0-9._-]{1,128}");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f716c = b.b.z("kty", "use", "kid", "alg", "n", "e");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile Long f717d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f718a;

    public static byte[] a(String str) {
        if (str.length() == 0 || y.i.o(str, '=', 0, 6) >= 0) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.getUrlDecoder().decode(str);
            if (t.e.a(Base64.getUrlEncoder().withoutPadding().encodeToString(bArrDecode), str)) {
                return bArrDecode;
            }
            return null;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x0086  */
    public static LinkedHashMap d(y yVar) {
        i.c cVar;
        Object obj;
        z zVar;
        byte[] bArrA;
        byte[] bArrA2;
        LinkedHashMap linkedHashMap = yVar.f764a;
        if (t.e.a(linkedHashMap.keySet(), b.b.y("keys"))) {
            Object obj2 = linkedHashMap.get("keys");
            v vVar = obj2 instanceof v ? (v) obj2 : null;
            if (vVar != null) {
                ArrayList arrayList = vVar.f757a;
                if (!arrayList.isEmpty()) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        a0 a0Var = (a0) obj3;
                        y yVar2 = a0Var instanceof y ? (y) a0Var : null;
                        if (yVar2 != null) {
                            LinkedHashMap linkedHashMap3 = yVar2.f764a;
                            Set setKeySet = linkedHashMap3.keySet();
                            if (setKeySet == null || !setKeySet.isEmpty()) {
                                Iterator it = setKeySet.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        obj = linkedHashMap3.get("kty");
                                        if (obj instanceof z) {
                                            zVar = (z) obj;
                                        } else {
                                            zVar = null;
                                        }
                                        if (zVar == null && zVar.f765a.equals("RSA")) {
                                            Object obj4 = linkedHashMap3.get("use");
                                            z zVar2 = obj4 instanceof z ? (z) obj4 : null;
                                            if (zVar2 != null && zVar2.f765a.equals("sig")) {
                                                Object obj5 = linkedHashMap3.get("alg");
                                                z zVar3 = obj5 instanceof z ? (z) obj5 : null;
                                                if (zVar3 == null || zVar3.f765a.equals("RS256")) {
                                                    Object obj6 = linkedHashMap3.get("kid");
                                                    z zVar4 = obj6 instanceof z ? (z) obj6 : null;
                                                    if (zVar4 != null) {
                                                        String str = zVar4.f765a;
                                                        if (f715b.d(str)) {
                                                            Object obj7 = linkedHashMap3.get("n");
                                                            z zVar5 = obj7 instanceof z ? (z) obj7 : null;
                                                            if (zVar5 != null && (bArrA = a(zVar5.f765a)) != null) {
                                                                Object obj8 = linkedHashMap3.get("e");
                                                                z zVar6 = obj8 instanceof z ? (z) obj8 : null;
                                                                if (zVar6 != null && (bArrA2 = a(zVar6.f765a)) != null) {
                                                                    try {
                                                                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(new BigInteger(1, bArrA), new BigInteger(1, bArrA2)));
                                                                        if ((publicKeyGeneratePublic instanceof RSAPublicKey) && ((RSAPublicKey) publicKeyGeneratePublic).getModulus().bitLength() >= 2048) {
                                                                            cVar = new i.c(str, publicKeyGeneratePublic);
                                                                        }
                                                                    } catch (Exception unused) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (!f716c.contains((String) it.next())) {
                                    }
                                }
                            } else {
                                obj = linkedHashMap3.get("kty");
                                if (obj instanceof z) {
                                    zVar = (z) obj;
                                } else {
                                    zVar = null;
                                }
                                cVar = zVar == null ? null : null;
                            }
                            if (cVar != null && linkedHashMap2.put(cVar.f1454a, cVar.f1455b) == null) {
                            }
                        }
                    }
                    return linkedHashMap2;
                }
            }
        }
        return null;
    }

    public final LinkedHashMap b() {
        byte[] byteArray;
        String lowerCase;
        try {
            URI uri = new URI("https://www.googleapis.com/oauth2/v3/certs");
            if (!t.e.a(uri.getScheme(), "https")) {
                String host = uri.getHost();
                if (host != null) {
                    lowerCase = host.toLowerCase(Locale.ROOT);
                    t.e.d(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (!t.e.a(lowerCase, "127.0.0.1") && !t.e.a(lowerCase, "::1")) {
                    t.e.a(lowerCase, "localhost");
                }
                return null;
            }
            if (uri.getRawQuery() == null && uri.getFragment() == null && uri.getUserInfo() == null) {
                URLConnection uRLConnectionOpenConnection = new URL(uri.toString()).openConnection();
                HttpURLConnection httpURLConnection = uRLConnectionOpenConnection instanceof HttpURLConnection ? (HttpURLConnection) uRLConnectionOpenConnection : null;
                if (httpURLConnection != null) {
                    try {
                        try {
                            httpURLConnection.setInstanceFollowRedirects(false);
                            httpURLConnection.setConnectTimeout(5000);
                            httpURLConnection.setReadTimeout(10000);
                            httpURLConnection.setRequestMethod("GET");
                            httpURLConnection.setRequestProperty("Accept", "application/json");
                            if (httpURLConnection.getResponseCode() != 200) {
                                httpURLConnection.disconnect();
                                return null;
                            }
                            try {
                                long headerFieldDate = httpURLConnection.getHeaderFieldDate("Date", 0L);
                                if (headerFieldDate > 0) {
                                    f717d = Long.valueOf(System.currentTimeMillis() - headerFieldDate);
                                }
                            } catch (Exception unused) {
                            }
                            InputStream inputStream = httpURLConnection.getInputStream();
                            if (inputStream == null) {
                                httpURLConnection.disconnect();
                                return null;
                            }
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr = new byte[8192];
                            int i2 = 0;
                            while (true) {
                                try {
                                    int i3 = inputStream.read(bArr);
                                    if (i3 < 0) {
                                        byteArray = byteArrayOutputStream.toByteArray();
                                        break;
                                    }
                                    i2 += i3;
                                    if (i2 <= 524288) {
                                        byteArrayOutputStream.write(bArr, 0, i3);
                                    }
                                    byteArray = null;
                                    break;
                                } catch (IOException unused2) {
                                }
                            }
                            if (byteArray == null) {
                                httpURLConnection.disconnect();
                                return null;
                            }
                            try {
                                CharsetDecoder charsetDecoderNewDecoder = StandardCharsets.UTF_8.newDecoder();
                                CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
                                try {
                                    String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(byteArray)).toString();
                                    t.e.b(string);
                                    b0 b0Var = new b0(string);
                                    b0Var.h();
                                    y yVarD = b0Var.d(0);
                                    b0Var.h();
                                    if (b0Var.f684b != string.length()) {
                                        b0.g();
                                        throw null;
                                    }
                                    LinkedHashMap linkedHashMapD = d(yVarD);
                                    httpURLConnection.disconnect();
                                    return linkedHashMapD;
                                } catch (Exception unused3) {
                                    throw new c0();
                                }
                            } catch (c0 unused4) {
                                httpURLConnection.disconnect();
                                return null;
                            }
                        } catch (IOException unused5) {
                            httpURLConnection.disconnect();
                        }
                    } catch (Throwable th) {
                        httpURLConnection.disconnect();
                        throw th;
                    }
                }
            }
        } catch (Exception unused6) {
        }
        return null;
    }

    public final synchronized Map c(boolean z) {
        LinkedHashMap linkedHashMap = this.f718a;
        if (!z && linkedHashMap != null) {
            return linkedHashMap;
        }
        LinkedHashMap linkedHashMapB = b();
        if (linkedHashMapB == null) {
            return j.u.f1484a;
        }
        this.f718a = linkedHashMapB;
        return linkedHashMapB;
    }

    public final String toString() {
        return "GoogleJwksKeyProvider(<redacted>)";
    }
}
