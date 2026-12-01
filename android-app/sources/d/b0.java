package d;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f685c;

    public b0(String str) {
        this.f683a = str;
    }

    public static void g() throws c0 {
        throw new c0();
    }

    public final void a(char c2) throws c0 {
        if (i(c2)) {
            return;
        }
        g();
        throw null;
    }

    public final void b(String str) throws c0 {
        if (!y.r.f(this.f684b, 0, str.length(), this.f683a, str, false)) {
            g();
            throw null;
        }
        this.f684b = str.length() + this.f684b;
    }

    public final char c() throws c0 {
        int i2 = this.f684b + 4;
        String str = this.f683a;
        if (i2 > str.length()) {
            g();
            throw null;
        }
        int iIntValue = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = this.f684b;
            this.f684b = i4 + 1;
            char cCharAt = str.charAt(i4);
            b.b.d(16);
            int iDigit = Character.digit((int) cCharAt, 16);
            Integer numValueOf = Integer.valueOf(iDigit);
            if (iDigit < 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                g();
                throw null;
            }
            iIntValue = (iIntValue << 4) | numValueOf.intValue();
        }
        return (char) iIntValue;
    }

    public final y d(int i2) throws c0 {
        a('{');
        h();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i('}')) {
            return new y(linkedHashMap);
        }
        while (true) {
            int i3 = this.f684b;
            String str = this.f683a;
            if (i3 >= str.length() || str.charAt(this.f684b) != '\"') {
                break;
            }
            String strE = e();
            if (linkedHashMap.containsKey(strE)) {
                g();
                throw null;
            }
            h();
            a(':');
            h();
            linkedHashMap.put(strE, f(i2 + 1));
            h();
            if (i('}')) {
                return new y(linkedHashMap);
            }
            a(',');
            h();
        }
        g();
        throw null;
    }

    public final String e() throws c0 {
        a('\"');
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i2 = this.f684b;
            String str = this.f683a;
            if (i2 >= str.length()) {
                g();
                throw null;
            }
            int i3 = this.f684b;
            this.f684b = i3 + 1;
            char cCharAt = str.charAt(i3);
            if (cCharAt == '\"') {
                String string = sb.toString();
                t.e.d(string, "toString(...)");
                return string;
            }
            if (cCharAt == '\\') {
                if (this.f684b >= str.length()) {
                    g();
                    throw null;
                }
                int i4 = this.f684b;
                this.f684b = i4 + 1;
                char cCharAt2 = str.charAt(i4);
                if (cCharAt2 == '\"' || cCharAt2 == '/' || cCharAt2 == '\\') {
                    sb.append(cCharAt2);
                } else if (cCharAt2 == 'b') {
                    sb.append('\b');
                } else if (cCharAt2 == 'f') {
                    sb.append('\f');
                } else if (cCharAt2 == 'n') {
                    sb.append('\n');
                } else if (cCharAt2 == 'r') {
                    sb.append('\r');
                } else if (cCharAt2 == 't') {
                    sb.append('\t');
                } else {
                    if (cCharAt2 != 'u') {
                        g();
                        throw null;
                    }
                    char c2 = c();
                    if (Character.isHighSurrogate(c2)) {
                        if (this.f684b + 1 >= str.length() || str.charAt(this.f684b) != '\\' || str.charAt(this.f684b + 1) != 'u') {
                            g();
                            throw null;
                        }
                        this.f684b += 2;
                        char c3 = c();
                        if (!Character.isLowSurrogate(c3)) {
                            g();
                            throw null;
                        }
                        sb.append(c2);
                        sb.append(c3);
                    } else {
                        if (Character.isLowSurrogate(c2)) {
                            g();
                            throw null;
                        }
                        sb.append(c2);
                    }
                }
            } else {
                if (cCharAt < ' ') {
                    g();
                    throw null;
                }
                if (Character.isHighSurrogate(cCharAt)) {
                    if (this.f684b >= str.length() || !Character.isLowSurrogate(str.charAt(this.f684b))) {
                        g();
                        throw null;
                    }
                    sb.append(cCharAt);
                    int i5 = this.f684b;
                    this.f684b = i5 + 1;
                    sb.append(str.charAt(i5));
                } else {
                    if (Character.isLowSurrogate(cCharAt)) {
                        g();
                        throw null;
                    }
                    sb.append(cCharAt);
                }
            }
        }
    }

    public final a0 f(int i2) throws c0 {
        char cCharAt;
        if (i2 <= 8) {
            int i3 = this.f685c + 1;
            this.f685c = i3;
            if (i3 <= 192) {
                int i4 = this.f684b;
                String str = this.f683a;
                if (i4 >= str.length()) {
                    g();
                    throw null;
                }
                char cCharAt2 = str.charAt(this.f684b);
                if (cCharAt2 == '{') {
                    return d(i2);
                }
                if (cCharAt2 != '[') {
                    if (cCharAt2 == '\"') {
                        return new z(e());
                    }
                    if (cCharAt2 == 't') {
                        b("true");
                        return w.f760d;
                    }
                    if (cCharAt2 == 'f') {
                        b("false");
                        return w.f758b;
                    }
                    if (cCharAt2 == 'n') {
                        b("null");
                        return w.f759c;
                    }
                    if (cCharAt2 != '-' && ('0' > cCharAt2 || cCharAt2 >= ':')) {
                        g();
                        throw null;
                    }
                    int i5 = this.f684b;
                    i('-');
                    if (i('0')) {
                        if (this.f684b < str.length() && Character.isDigit(str.charAt(this.f684b))) {
                            g();
                            throw null;
                        }
                    } else {
                        if (this.f684b >= str.length() || '1' > (cCharAt = str.charAt(this.f684b)) || cCharAt >= ':') {
                            g();
                            throw null;
                        }
                        while (this.f684b < str.length() && Character.isDigit(str.charAt(this.f684b))) {
                            this.f684b++;
                        }
                    }
                    if (i('.')) {
                        int i6 = this.f684b;
                        while (this.f684b < str.length() && Character.isDigit(str.charAt(this.f684b))) {
                            this.f684b++;
                        }
                        if (i6 == this.f684b) {
                            g();
                            throw null;
                        }
                    }
                    if (this.f684b < str.length() && (str.charAt(this.f684b) == 'e' || str.charAt(this.f684b) == 'E')) {
                        int i7 = this.f684b + 1;
                        this.f684b = i7;
                        if (i7 < str.length() && (str.charAt(this.f684b) == '+' || str.charAt(this.f684b) == '-')) {
                            this.f684b++;
                        }
                        int i8 = this.f684b;
                        while (this.f684b < str.length() && Character.isDigit(str.charAt(this.f684b))) {
                            this.f684b++;
                        }
                        if (i8 == this.f684b) {
                            g();
                            throw null;
                        }
                    }
                    String strSubstring = str.substring(i5, this.f684b);
                    t.e.d(strSubstring, "substring(...)");
                    return new x(strSubstring);
                }
                a('[');
                h();
                ArrayList arrayList = new ArrayList();
                if (i(']')) {
                    return new v(arrayList);
                }
                while (true) {
                    arrayList.add(f(i2 + 1));
                    h();
                    if (i(']')) {
                        return new v(arrayList);
                    }
                    a(',');
                    h();
                }
            }
        }
        g();
        throw null;
    }

    public final void h() {
        while (true) {
            int i2 = this.f684b;
            String str = this.f683a;
            if (i2 >= str.length()) {
                return;
            }
            char[] cArr = {' ', '\t', '\r', '\n'};
            char cCharAt = str.charAt(this.f684b);
            int i3 = 0;
            while (true) {
                if (i3 >= 4) {
                    i3 = -1;
                    break;
                } else if (cCharAt == cArr[i3]) {
                    break;
                } else {
                    i3++;
                }
            }
            if (!(i3 >= 0)) {
                return;
            } else {
                this.f684b++;
            }
        }
    }

    public final boolean i(char c2) {
        int i2 = this.f684b;
        String str = this.f683a;
        if (i2 >= str.length() || str.charAt(this.f684b) != c2) {
            return false;
        }
        this.f684b++;
        return true;
    }
}
