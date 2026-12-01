package y;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends q {
    public static boolean d(String str, String str2) {
        t.e.e(str, "<this>");
        t.e.e(str2, "suffix");
        return str.endsWith(str2);
    }

    public static boolean e(String str, String str2) {
        if (str == null) {
            return false;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static final boolean f(int i2, int i3, int i4, String str, String str2, boolean z) {
        t.e.e(str, "<this>");
        t.e.e(str2, "other");
        return !z ? str.regionMatches(i2, str2, i3, i4) : str.regionMatches(z, i2, str2, i3, i4);
    }

    public static String g(String str, char c2, char c3) {
        t.e.e(str, "<this>");
        String strReplace = str.replace(c2, c3);
        t.e.d(strReplace, "replace(...)");
        return strReplace;
    }

    public static String h(String str, String str2, String str3) {
        t.e.e(str, "<this>");
        int iM = i.m(str, str2, 0, false);
        if (iM < 0) {
            return str;
        }
        int length = str2.length();
        int i2 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i3 = 0;
        do {
            sb.append((CharSequence) str, i3, iM);
            sb.append(str3);
            i3 = iM + length;
            if (iM >= str.length()) {
                break;
            }
            iM = i.m(str, str2, iM + i2, false);
        } while (iM > 0);
        sb.append((CharSequence) str, i3, str.length());
        String string = sb.toString();
        t.e.d(string, "toString(...)");
        return string;
    }

    public static boolean i(String str, String str2, boolean z) {
        t.e.e(str, "<this>");
        t.e.e(str2, "prefix");
        return !z ? str.startsWith(str2) : f(0, 0, str2.length(), str, str2, z);
    }
}
