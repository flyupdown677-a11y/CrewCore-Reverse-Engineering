package y;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f1571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f1572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f1573c;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        t.e.d(charsetForName, "forName(...)");
        f1571a = charsetForName;
        t.e.d(Charset.forName("UTF-16"), "forName(...)");
        t.e.d(Charset.forName("UTF-16BE"), "forName(...)");
        t.e.d(Charset.forName("UTF-16LE"), "forName(...)");
        Charset charsetForName2 = Charset.forName("US-ASCII");
        t.e.d(charsetForName2, "forName(...)");
        f1572b = charsetForName2;
        Charset charsetForName3 = Charset.forName("ISO-8859-1");
        t.e.d(charsetForName3, "forName(...)");
        f1573c = charsetForName3;
    }
}
