package a;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class d6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f92a = j.l.F(new i.c("jwt", new y.g("\\beyJ[A-Za-z0-9_-]{8,}\\.[A-Za-z0-9_-]{8,}\\.[A-Za-z0-9_-]{8,}")), new i.c("bearer", new y.g("(?i)\\bbearer\\s+[A-Za-z0-9._~+/=-]{16,}")), new i.c("google-oauth-token", new y.g("\\bya29\\.[A-Za-z0-9._-]{20,}")), new i.c("google-api-key", new y.g("\\bAIza[0-9A-Za-z_-]{35}\\b")), new i.c("google-client-secret", new y.g("\\bGOCSPX-[A-Za-z0-9_-]{20,}")), new i.c("pem-private-key", new y.g("-----BEGIN (?:RSA |EC |OPENSSH |PGP )?PRIVATE KEY-----")), new i.c("url-with-fragment", new y.g("\\bhttps?://[^\\s\"']+#[^\\s\"']+")), new i.c("long-opaque-token", new y.g("\\b[A-Za-z0-9_-]{40,}\\b")), new i.c("eos-product-user-id", new y.g("(?<=PUID )[0-9a-fA-F]{16,}")), new i.c("ad-sdk-user-id", new y.g("(?<=[uU]serId(?::| =) )[0-9a-fA-F]{16,}")), new i.c("lobby-code", new y.g("Connecting to:\\s*[0-9.]+\\s+for\\s+[A-Z0-9]{4,10}\\b")));

    public static String a(String str, f.e eVar) {
        if (str == null) {
            return "[REMOVED]";
        }
        if (eVar == f.e.f867a) {
            return str;
        }
        return eVar == f.e.f868b ? "id:".concat(e(str, "")) : "[REDACTED]";
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    public static String b(String str) {
        c6 c6VarD = d(d(str).f77a);
        if (c6VarD.f78b.isEmpty()) {
            return c6VarD.f77a;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, java.util.List] */
    public static i.c c(String str) {
        c6 c6VarD = d(str);
        c6 c6VarD2 = d(c6VarD.f77a);
        LinkedHashMap linkedHashMap = new LinkedHashMap(c6VarD.f79c);
        for (Map.Entry entry : c6VarD2.f79c.entrySet()) {
            String str2 = (String) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            Integer num = (Integer) linkedHashMap.get(str2);
            linkedHashMap.put(str2, Integer.valueOf((num != null ? num.intValue() : 0) + iIntValue));
        }
        return new i.c(c6VarD2.f78b.isEmpty() ? c6VarD2.f77a : null, j.k.S(j.k.W(linkedHashMap.entrySet(), new l2(4)), ", ", new o(16), 30));
    }

    public static c6 d(String str) {
        if (str == null) {
            return new c6("", j.t.f1483a, j.u.f1484a);
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (i.c cVar : f92a) {
            String str2 = (String) cVar.f1454a;
            y.g gVar = (y.g) cVar.f1455b;
            int iD = x.f.D(y.g.c(gVar, str));
            if (iD > 0) {
                arrayList.add(str2);
                Integer num = (Integer) linkedHashMap.get(str2);
                linkedHashMap.put(str2, Integer.valueOf((num != null ? num.intValue() : 0) + iD));
                str = gVar.e(str, "[REDACTED]");
            }
        }
        return new c6(str, arrayList, linkedHashMap);
    }

    public static String e(String str, String str2) {
        t.e.e(str, "value");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset charset = y.a.f1571a;
        byte[] bytes = str2.getBytes(charset);
        t.e.d(bytes, "getBytes(...)");
        messageDigest.update(bytes);
        byte[] bytes2 = str.getBytes(charset);
        t.e.d(bytes2, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes2);
        StringBuilder sb = new StringBuilder(12);
        for (int i2 = 0; i2 < 6; i2++) {
            sb.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(bArrDigest[i2])}, 1)));
        }
        String string = sb.toString();
        t.e.d(string, "toString(...)");
        return string;
    }
}
