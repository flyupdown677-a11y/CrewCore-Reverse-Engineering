package y;

import j.a0;
import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matcher f1583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f1584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a0 f1585c;

    public d(Matcher matcher, CharSequence charSequence) {
        t.e.e(charSequence, "input");
        this.f1583a = matcher;
        this.f1584b = charSequence;
    }

    public final List a() {
        if (this.f1585c == null) {
            this.f1585c = new a0(1, this);
        }
        a0 a0Var = this.f1585c;
        t.e.b(a0Var);
        return a0Var;
    }

    public final String b() {
        String strGroup = this.f1583a.group();
        t.e.d(strGroup, "group(...)");
        return strGroup;
    }

    public final d c() {
        Matcher matcher = this.f1583a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f1584b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        t.e.d(matcher2, "matcher(...)");
        return j.a(matcher2, iEnd, charSequence);
    }
}
