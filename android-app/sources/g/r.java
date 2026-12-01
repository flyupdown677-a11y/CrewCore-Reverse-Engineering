package g;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static q a(Context context) {
        Long lC;
        int i2;
        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        t.e.e(context, "context");
        try {
            a.e eVar = new a.e(context);
            if (eVar.e("googlemerge").isFile()) {
                b.l lVarA = eVar.a("googlemerge");
                if (lVarA instanceof b.j) {
                    String str = ((b.j) lVarA).f658a;
                    int iO = y.i.o(str, '\n', 0, 6);
                    if (iO > 0) {
                        String strSubstring = str.substring(0, iO);
                        t.e.d(strSubstring, "substring(...)");
                        lC = y.q.c(strSubstring);
                    } else {
                        lC = null;
                    }
                    if (lC != null && (i2 = iO + 1) < str.length()) {
                        if (lC.longValue() - jCurrentTimeMillis < 300) {
                            new a.e(context).f("googlemerge");
                            return null;
                        }
                        String strSubstring2 = str.substring(i2);
                        t.e.d(strSubstring2, "substring(...)");
                        return new q(strSubstring2, lC.longValue());
                    }
                    new a.e(context).f("googlemerge");
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
