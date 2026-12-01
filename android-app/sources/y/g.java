package y;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f1589a;

    public g(Pattern pattern) {
        this.f1589a = pattern;
    }

    public static p.h c(g gVar, String str) {
        gVar.getClass();
        if (str.length() >= 0) {
            return new p.h(new e(gVar, str), f.f1588i);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: 0, input length: " + str.length());
    }

    public final boolean a(String str) {
        t.e.e(str, "input");
        return this.f1589a.matcher(str).find();
    }

    public final d b(CharSequence charSequence) {
        t.e.e(charSequence, "input");
        Matcher matcher = this.f1589a.matcher(charSequence);
        t.e.d(matcher, "matcher(...)");
        return j.a(matcher, 0, charSequence);
    }

    public final boolean d(CharSequence charSequence) {
        t.e.e(charSequence, "input");
        return this.f1589a.matcher(charSequence).matches();
    }

    public final String e(String str, String str2) {
        String strReplaceAll = this.f1589a.matcher(str).replaceAll(str2);
        t.e.d(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final String f(String str, s.l lVar) {
        t.e.e(str, "input");
        d dVarB = b(str);
        if (dVarB == null) {
            return str.toString();
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        do {
            Matcher matcher = dVarB.f1583a;
            sb.append((CharSequence) str, i2, b.b.B(matcher.start(), matcher.end()).f1549a);
            sb.append((CharSequence) lVar.c(dVarB));
            i2 = b.b.B(matcher.start(), matcher.end()).f1550b + 1;
            dVarB = dVarB.c();
            if (i2 >= length) {
                break;
            }
        } while (dVarB != null);
        if (i2 < length) {
            sb.append((CharSequence) str, i2, length);
        }
        String string = sb.toString();
        t.e.d(string, "toString(...)");
        return string;
    }

    public final String toString() {
        String string = this.f1589a.toString();
        t.e.d(string, "toString(...)");
        return string;
    }

    public g(String str) {
        Pattern patternCompile = Pattern.compile(str);
        t.e.d(patternCompile, "compile(...)");
        this.f1589a = patternCompile;
    }
}
