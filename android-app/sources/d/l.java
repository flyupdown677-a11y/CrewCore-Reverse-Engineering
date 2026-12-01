package d;

import android.net.Uri;
import dev.crewcore.v3.panels.LauncherUiSectionImpl;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y.g f726a = new y.g("[0-9a-f]{8}-[0-9a-f]{4}-[1-5][0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}");

    public static p a(d0 d0Var) {
        if (!d0Var.f693a) {
            return p.f731c;
        }
        if (!t.e.a(d0Var.f694b, "https")) {
            return p.f732d;
        }
        if (d0Var.f696d != null) {
            return p.f734f;
        }
        if (d0Var.f698f != -1) {
            return p.f735g;
        }
        if (d0Var.f701i != null) {
            return p.f736h;
        }
        if (!t.e.a(d0Var.f695c, "accounts.innersloth.com") || !t.e.a(d0Var.f697e, "accounts.innersloth.com")) {
            return p.f733e;
        }
        if (t.e.a(d0Var.f699g, "/account-management")) {
            return null;
        }
        return p.f737i;
    }

    public final o b(CharSequence charSequence) {
        d0 d0Var;
        int iO;
        int i2;
        int iO2;
        t.e.e(charSequence, "input");
        if (charSequence.length() > 16384) {
            return new n(p.f729a);
        }
        int i3 = 0;
        for (int i4 = 0; i4 < charSequence.length(); i4++) {
            char cCharAt = charSequence.charAt(i4);
            if ('!' > cCharAt || cCharAt >= 127 || cCharAt == '%') {
                return new n(p.f730b);
            }
        }
        String string = charSequence.toString();
        int iO3 = y.i.o(string, '?', 0, 6);
        p pVar = p.f738j;
        if (iO3 <= 0 || iO3 != y.i.t(string, '?')) {
            return new n(pVar);
        }
        if (y.i.o(string, '#', 0, 6) >= 0) {
            return new n(p.f736h);
        }
        String strSubstring = string.substring(0, iO3);
        t.e.d(strSubstring, "substring(...)");
        boolean zEquals = strSubstring.equals(LauncherUiSectionImpl.SIGN_IN_PAGE_URL);
        p pVar2 = p.f731c;
        d0 d0Var2 = null;
        linkedHashMap = null;
        linkedHashMap = null;
        linkedHashMap = null;
        linkedHashMap = null;
        linkedHashMap = null;
        linkedHashMap = null;
        linkedHashMap = null;
        linkedHashMap = null;
        LinkedHashMap linkedHashMap = null;
        if (!zEquals) {
            try {
                Uri uri = Uri.parse(string);
                d0Var2 = new d0(uri.isHierarchical(), uri.getScheme(), uri.getEncodedAuthority(), uri.getEncodedUserInfo(), uri.getHost(), uri.getPort(), uri.getEncodedPath(), uri.getEncodedQuery(), uri.getEncodedFragment());
            } catch (Exception unused) {
            }
            if (d0Var2 == null) {
                return new n(pVar2);
            }
            p pVarA = a(d0Var2);
            if (pVarA != null) {
                pVar2 = pVarA;
            }
            return new n(pVar2);
        }
        try {
            Uri uri2 = Uri.parse(string);
            d0Var = new d0(uri2.isHierarchical(), uri2.getScheme(), uri2.getEncodedAuthority(), uri2.getEncodedUserInfo(), uri2.getHost(), uri2.getPort(), uri2.getEncodedPath(), uri2.getEncodedQuery(), uri2.getEncodedFragment());
        } catch (Exception unused2) {
            d0Var = null;
        }
        if (d0Var == null) {
            return new n(pVar2);
        }
        p pVarA2 = a(d0Var);
        if (pVarA2 != null) {
            return new n(pVarA2);
        }
        String str = d0Var.f700h;
        if (str == null) {
            return new n(pVar);
        }
        String strSubstring2 = string.substring(iO3 + 1);
        t.e.d(strSubstring2, "substring(...)");
        if (!str.equals(strSubstring2)) {
            return new n(pVar);
        }
        if (str.length() != 0) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            while (true) {
                if (i3 <= str.length()) {
                    int iO4 = y.i.o(str, '&', i3, 4);
                    if (iO4 < 0) {
                        iO4 = str.length();
                    }
                    if (iO4 == i3 || (iO = y.i.o(str, '=', i3, 4)) < i3 || iO >= iO4 || (i2 <= (iO2 = y.i.o(str, '=', (i2 = iO + 1), 4)) && iO2 < iO4)) {
                        break;
                    }
                    String strSubstring3 = str.substring(i3, iO);
                    t.e.d(strSubstring3, "substring(...)");
                    String strSubstring4 = str.substring(i2, iO4);
                    t.e.d(strSubstring4, "substring(...)");
                    if (strSubstring3.length() == 0 || strSubstring4.length() == 0 || strSubstring4.length() > 12288 || linkedHashMap2.put(strSubstring3, strSubstring4) != null) {
                        break;
                    }
                    if (iO4 != str.length()) {
                        i3 = iO4 + 1;
                    }
                }
                linkedHashMap = linkedHashMap2;
                break;
            }
        }
        p pVar3 = p.f739k;
        if (linkedHashMap == null) {
            return new n(pVar3);
        }
        if (!t.e.a(linkedHashMap.keySet(), e.c.f830a)) {
            Set setKeySet = linkedHashMap.keySet();
            if (setKeySet == null || !setKeySet.isEmpty()) {
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    if (!e.c.f830a.contains((String) it.next())) {
                        pVar3 = p.l;
                        break;
                    }
                }
            }
            return new n(pVar3);
        }
        if (!t.e.a(linkedHashMap.get("store"), "google")) {
            return new n(p.f740m);
        }
        String str2 = (String) linkedHashMap.get("mergeId");
        p pVar4 = p.f741n;
        if (str2 != null && f726a.d(str2)) {
            String str3 = (String) linkedHashMap.get("token");
            if (str3 == null) {
                return new n(p.f743p);
            }
            if (str3.length() > 12288) {
                return new n(p.f742o);
            }
            Charset charset = StandardCharsets.US_ASCII;
            t.e.d(charset, "US_ASCII");
            byte[] bytes = str3.getBytes(charset);
            t.e.d(bytes, "getBytes(...)");
            m mVar = new m();
            mVar.f727a = bytes;
            return mVar;
        }
        return new n(pVar4);
    }
}
