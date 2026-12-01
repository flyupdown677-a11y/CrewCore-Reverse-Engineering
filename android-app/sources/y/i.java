package y;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends r {
    public static final void A(int i2) {
        if (i2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i2).toString());
    }

    public static final List B(CharSequence charSequence, String str, int i2) {
        A(i2);
        int iM = m(charSequence, str, 0, false);
        if (iM == -1 || i2 == 1) {
            return b.b.q(charSequence.toString());
        }
        boolean z = i2 > 0;
        int i3 = 10;
        if (z && i2 <= 10) {
            i3 = i2;
        }
        ArrayList arrayList = new ArrayList(i3);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iM).toString());
            length = str.length() + iM;
            if (z && arrayList.size() == i2 - 1) {
                break;
            }
            iM = m(charSequence, str, length, false);
        } while (iM != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List C(CharSequence charSequence, char[] cArr, int i2) {
        int i3 = (i2 & 4) != 0 ? 0 : 2;
        t.e.e(charSequence, "<this>");
        if (cArr.length == 1) {
            return B(charSequence, String.valueOf(cArr[0]), i3);
        }
        A(i3);
        x.i iVar = new x.i(new c(charSequence, i3, new s(0, cArr)));
        ArrayList arrayList = new ArrayList(j.m.K(iVar));
        Iterator it = iVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            arrayList.add(E(charSequence, (v.c) bVar.next()));
        }
    }

    public static List D(String str, String[] strArr) {
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() != 0) {
                return B(str, str2, 0);
            }
        }
        x.i iVar = new x.i(w(str, strArr));
        ArrayList arrayList = new ArrayList(j.m.K(iVar));
        Iterator it = iVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            arrayList.add(E(str, (v.c) bVar.next()));
        }
    }

    public static final String E(CharSequence charSequence, v.c cVar) {
        t.e.e(charSequence, "<this>");
        t.e.e(cVar, "range");
        return charSequence.subSequence(cVar.f1549a, cVar.f1550b + 1).toString();
    }

    public static String F(String str, String str2, String str3) {
        t.e.e(str, "<this>");
        t.e.e(str2, "delimiter");
        t.e.e(str3, "missingDelimiterValue");
        int iP = p(str, str2, 0, false, 6);
        if (iP == -1) {
            return str3;
        }
        String strSubstring = str.substring(str2.length() + iP, str.length());
        t.e.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String G(String str, char c2) {
        int iO = o(str, c2, 0, 6);
        if (iO == -1) {
            return str;
        }
        String strSubstring = str.substring(iO + 1, str.length());
        t.e.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String H(String str) {
        t.e.e(str, "<this>");
        t.e.e(str, "missingDelimiterValue");
        int iT = t(str, '.');
        if (iT == -1) {
            return str;
        }
        String strSubstring = str.substring(iT + 1, str.length());
        t.e.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String I(String str, char c2, String str2) {
        t.e.e(str, "<this>");
        t.e.e(str2, "missingDelimiterValue");
        int iO = o(str, c2, 0, 6);
        if (iO == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iO);
        t.e.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String J(String str, String str2) {
        int iP = p(str, str2, 0, false, 6);
        if (iP == -1) {
            return str;
        }
        String strSubstring = str.substring(0, iP);
        t.e.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String K(int i2, String str) {
        t.e.e(str, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested character count " + i2 + " is less than zero.").toString());
        }
        int length = str.length();
        if (i2 > length) {
            i2 = length;
        }
        String strSubstring = str.substring(0, i2);
        t.e.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static CharSequence L(CharSequence charSequence) {
        t.e.e(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean zP = b.b.p(charSequence.charAt(!z ? i2 : length));
            if (z) {
                if (!zP) {
                    break;
                }
                length--;
            } else if (zP) {
                i2++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i2, length + 1);
    }

    public static CharSequence M(String str) {
        int length = str.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i2 = length - 1;
            if (!b.b.p(str.charAt(length))) {
                return str.subSequence(0, length + 1);
            }
            if (i2 < 0) {
                return "";
            }
            length = i2;
        }
    }

    public static String N(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i2 = length - 1;
            char cCharAt = str.charAt(length);
            int length2 = cArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    i3 = -1;
                    break;
                }
                if (cCharAt == cArr[i3]) {
                    break;
                }
                i3++;
            }
            if (!(i3 >= 0)) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i2 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i2;
        }
        return charSequenceSubSequence.toString();
    }

    public static CharSequence O(String str) {
        t.e.e(str, "<this>");
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!b.b.p(str.charAt(i2))) {
                return str.subSequence(i2, str.length());
            }
        }
        return "";
    }

    public static boolean j(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        t.e.e(charSequence, "<this>");
        t.e.e(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (p(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (n(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean k(CharSequence charSequence, char c2) {
        t.e.e(charSequence, "<this>");
        return o(charSequence, c2, 0, 2) >= 0;
    }

    public static final int l(CharSequence charSequence) {
        t.e.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int m(CharSequence charSequence, String str, int i2, boolean z) {
        t.e.e(charSequence, "<this>");
        t.e.e(str, "string");
        return (z || !(charSequence instanceof String)) ? n(charSequence, str, i2, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i2);
    }

    public static final int n(CharSequence charSequence, CharSequence charSequence2, int i2, int i3, boolean z, boolean z2) {
        v.a aVar;
        if (z2) {
            int iL = l(charSequence);
            if (i2 > iL) {
                i2 = iL;
            }
            if (i3 < 0) {
                i3 = 0;
            }
            aVar = new v.a(i2, i3, -1);
        } else {
            if (i2 < 0) {
                i2 = 0;
            }
            int length = charSequence.length();
            if (i3 > length) {
                i3 = length;
            }
            aVar = new v.c(i2, i3, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i4 = aVar.f1551c;
        int i5 = aVar.f1550b;
        int i6 = aVar.f1549a;
        if (!z3 || !(charSequence2 instanceof String)) {
            boolean z4 = z;
            if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z5 = z4;
                    z4 = z5;
                    if (x(charSequence4, 0, charSequence3, i6, charSequence2.length(), z5)) {
                        return i6;
                    }
                    if (i6 != i5) {
                        i6 += i4;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    }
                }
            }
        } else if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
            int i7 = i6;
            while (true) {
                String str = (String) charSequence2;
                boolean z6 = z;
                if (r.f(0, i7, str.length(), str, (String) charSequence, z6)) {
                    return i7;
                }
                if (i7 != i5) {
                    i7 += i4;
                    z = z6;
                }
            }
        }
        return -1;
    }

    public static int o(CharSequence charSequence, char c2, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        t.e.e(charSequence, "<this>");
        return !(charSequence instanceof String) ? q(charSequence, new char[]{c2}, i2, false) : ((String) charSequence).indexOf(c2, i2);
    }

    public static /* synthetic */ int p(CharSequence charSequence, String str, int i2, boolean z, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return m(charSequence, str, i2, z);
    }

    public static final int q(CharSequence charSequence, char[] cArr, int i2, boolean z) {
        t.e.e(charSequence, "<this>");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i2);
        }
        if (i2 < 0) {
            i2 = 0;
        }
        int iL = l(charSequence);
        if (i2 > iL) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i2);
            for (char c2 : cArr) {
                if (b.b.n(c2, cCharAt, z)) {
                    return i2;
                }
            }
            if (i2 == iL) {
                return -1;
            }
            i2++;
        }
    }

    public static boolean r(CharSequence charSequence) {
        t.e.e(charSequence, "<this>");
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (!b.b.p(charSequence.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public static int s(int i2, String str, String str2) {
        int iL = (i2 & 2) != 0 ? l(str) : 0;
        t.e.e(str2, "string");
        return str.lastIndexOf(str2, iL);
    }

    public static int t(String str, char c2) {
        int iL = l(str);
        t.e.e(str, "<this>");
        return str.lastIndexOf(c2, iL);
    }

    public static p.h u(String str) {
        return new p.h(w(str, new String[]{"\r\n", "\n", "\r"}), new j.a(2, str), 4);
    }

    public static String v(int i2, String str) {
        CharSequence charSequenceSubSequence;
        t.e.e(str, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException("Desired length " + i2 + " is less than zero.");
        }
        if (i2 <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i2);
            int length = i2 - str.length();
            int i3 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i3 == length) {
                        break;
                    }
                    i3++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static c w(String str, String[] strArr) {
        A(0);
        List listAsList = Arrays.asList(strArr);
        t.e.d(listAsList, "asList(...)");
        return new c(str, 0, new s(1, listAsList));
    }

    public static final boolean x(CharSequence charSequence, int i2, CharSequence charSequence2, int i3, int i4, boolean z) {
        t.e.e(charSequence, "<this>");
        t.e.e(charSequence2, "other");
        if (i3 < 0 || i2 < 0 || i2 > charSequence.length() - i4 || i3 > charSequence2.length() - i4) {
            return false;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            if (!b.b.n(charSequence.charAt(i2 + i5), charSequence2.charAt(i3 + i5), z)) {
                return false;
            }
        }
        return true;
    }

    public static String y(String str, String str2) {
        t.e.e(str, "<this>");
        if (!r.i(str, str2, false)) {
            return str;
        }
        String strSubstring = str.substring(str2.length());
        t.e.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String z(String str) {
        t.e.e(str, "<this>");
        if (!r.d(str, ".log")) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - 4);
        t.e.d(strSubstring, "substring(...)");
        return strSubstring;
    }
}
