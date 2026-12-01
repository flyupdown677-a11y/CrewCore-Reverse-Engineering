package a;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f62a = b.b.z("token", "state", "client_nonce", "username", "avatar");

    public static b1 a(String str) {
        String strSubstring;
        Map map;
        int iO;
        String strSubstring2;
        String strSubstring3;
        String strB = b(str);
        x1 x1Var = x1.f541j;
        if (strB == null) {
            return new a1(x1Var);
        }
        int iO2 = y.i.o(strB, '?', 0, 6);
        if (iO2 < 0) {
            strSubstring = strB;
        } else {
            strSubstring = strB.substring(0, iO2);
            t.e.d(strSubstring, "substring(...)");
        }
        if (!y.r.i(strSubstring, "/callback", true)) {
            return new a1(x1Var);
        }
        x1 x1Var2 = x1.f543m;
        if (iO2 < 0) {
            return new a1(x1Var2);
        }
        String strSubstring4 = strB.substring(iO2 + 1);
        t.e.d(strSubstring4, "substring(...)");
        if (strSubstring4.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = y.i.C(strSubstring4, new char[]{'&'}, 6).iterator();
            while (true) {
                if (!it.hasNext()) {
                    map = linkedHashMap;
                    break;
                }
                String str2 = (String) it.next();
                if (str2.length() != 0 && (iO = y.i.o(str2, '=', 0, 6)) != 0) {
                    if (iO < 0) {
                        strSubstring2 = str2;
                    } else {
                        strSubstring2 = str2.substring(0, iO);
                        t.e.d(strSubstring2, "substring(...)");
                    }
                    if (iO < 0) {
                        strSubstring3 = "";
                    } else {
                        strSubstring3 = str2.substring(iO + 1);
                        t.e.d(strSubstring3, "substring(...)");
                    }
                    String strB2 = n1.b(strSubstring2);
                    if (strB2 == null) {
                        continue;
                    } else {
                        Locale locale = Locale.ROOT;
                        t.e.d(locale, "ROOT");
                        String lowerCase = strB2.toLowerCase(locale);
                        t.e.d(lowerCase, "toLowerCase(...)");
                        String strB3 = n1.b(strSubstring3);
                        if (strB3 == null) {
                            if (f62a.contains(lowerCase)) {
                                map = null;
                                break;
                            }
                        } else if (linkedHashMap.put(lowerCase, strB3) != null) {
                            map = null;
                            break;
                        }
                    }
                }
            }
        } else {
            map = j.u.f1484a;
        }
        if (map == null) {
            return new a1(x1Var);
        }
        String str3 = (String) map.get("token");
        if (str3 == null || str3.length() == 0) {
            return new a1(x1Var2);
        }
        String str4 = (String) map.get("state");
        String str5 = (String) map.get("client_nonce");
        String str6 = (String) map.get("username");
        String str7 = str6 == null ? "" : str6;
        String str8 = (String) map.get("avatar");
        return new z0(str3, str4, str5, str7, str8 == null ? "" : str8);
    }

    public static String b(String str) {
        if (str == null || str.length() == 0 || str.length() > 8192) {
            return null;
        }
        int length = str.length();
        int length2 = 0;
        while (true) {
            if (length2 >= length) {
                length2 = -1;
                break;
            }
            char cCharAt = str.charAt(length2);
            if (cCharAt == '\r' || cCharAt == '\n') {
                break;
            }
            length2++;
        }
        if (length2 < 0) {
            length2 = str.length();
        }
        String strSubstring = str.substring(0, length2);
        t.e.d(strSubstring, "substring(...)");
        List listC = y.i.C(strSubstring, new char[]{' '}, 6);
        if (listC.size() < 2 || !y.r.e((String) listC.get(0), "GET")) {
            return null;
        }
        return (String) listC.get(1);
    }
}
