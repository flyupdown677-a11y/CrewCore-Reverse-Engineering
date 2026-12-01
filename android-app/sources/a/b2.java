package a;

import java.util.Base64;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b2 implements s.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f46a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d1 f47b;

    public /* synthetic */ b2(long j2, d1 d1Var) {
        this.f46a = j2;
        this.f47b = d1Var;
    }

    @Override // s.l
    public final Object c(Object obj) {
        String str = (String) obj;
        t.e.e(str, "raw");
        int iO = y.i.o(str, '.', 0, 6);
        x1 x1Var = x1.f544n;
        if (iO <= 0 || iO != y.i.t(str, '.') || iO == str.length() - 1) {
            return new d2(x1Var);
        }
        String strSubstring = str.substring(0, iO);
        t.e.d(strSubstring, "substring(...)");
        try {
            byte[] bArrDecode = Base64.getUrlDecoder().decode(y.i.N(y.r.g(y.r.g(strSubstring, '+', '-'), '/', '_'), '='));
            t.e.b(bArrDecode);
            r1 r1VarL = n1.L(bArrDecode);
            if (r1VarL == null) {
                return new d2(x1Var);
            }
            Object obj2 = ((LinkedHashMap) r1VarL.f410b).get("exp");
            Long l = obj2 instanceof Long ? (Long) obj2 : null;
            x1 x1Var2 = x1.f545o;
            if (l == null) {
                return new d2(x1Var2);
            }
            long jLongValue = l.longValue();
            if (jLongValue <= this.f46a) {
                return new d2(x1Var2);
            }
            String strC = r1VarL.c("dev_proof");
            String str2 = strC == null ? "" : strC;
            if (!str2.equalsIgnoreCase("loopback")) {
                return new d2(x1.f546p);
            }
            String strC2 = r1VarL.c("hwid");
            String str3 = strC2 == null ? "" : strC2;
            if (str3.length() > 0 && !n1.a(str3, this.f47b.f82a)) {
                return new d2(x1.q);
            }
            String strC3 = r1VarL.c("discord_id");
            if (strC3 == null) {
                strC3 = "";
            }
            String strC4 = r1VarL.c("username");
            if (strC4 == null) {
                strC4 = "";
            }
            String strC5 = r1VarL.c("avatar");
            return new c2(new g1(strC3, strC4, strC5 == null ? "" : strC5, jLongValue, str2, str3));
        } catch (IllegalArgumentException unused) {
            return new d2(x1Var);
        }
    }
}
