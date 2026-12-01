package dev.crewcore.v3.accounts;

import android.content.Context;
import b.j;
import b.l;
import b.m;
import dev.crewcore.v3.DiscordKeysSession$Store;
import t.e;
import y.i;
import y.q;

/* JADX INFO: loaded from: classes.dex */
public final class DiscordSessionVault implements DiscordKeysSession$Store {
    private static final m Companion = new m();

    @Deprecated
    public static final long MIN_REMAINING_SECONDS = 60;

    @Deprecated
    public static final String RECORD = "discordsession";

    @Override // dev.crewcore.v3.DiscordKeysSession$Store
    public void clear(Context context) {
        e.e(context, "context");
        new a.e(context).f(RECORD);
    }

    @Override // dev.crewcore.v3.DiscordKeysSession$Store
    public String load(Context context, long j2) {
        Long lC;
        int i2;
        e.e(context, "context");
        a.e eVar = new a.e(context);
        if (eVar.e(RECORD).isFile()) {
            l lVarA = eVar.a(RECORD);
            if (lVarA instanceof j) {
                String str = ((j) lVarA).f658a;
                int iO = i.o(str, '\n', 0, 6);
                if (iO > 0) {
                    String strSubstring = str.substring(0, iO);
                    e.d(strSubstring, "substring(...)");
                    lC = q.c(strSubstring);
                } else {
                    lC = null;
                }
                if (lC != null && (i2 = iO + 1) < str.length() && lC.longValue() - j2 >= 60) {
                    String strSubstring2 = str.substring(i2);
                    e.d(strSubstring2, "substring(...)");
                    return strSubstring2;
                }
                eVar.f(RECORD);
            }
        }
        return null;
    }

    @Override // dev.crewcore.v3.DiscordKeysSession$Store
    public boolean present(Context context) {
        e.e(context, "context");
        return new a.e(context).e(RECORD).isFile();
    }

    @Override // dev.crewcore.v3.DiscordKeysSession$Store
    public boolean save(Context context, String str, long j2) {
        e.e(context, "context");
        e.e(str, "token");
        return new a.e(context).d(RECORD, j2 + "\n" + str);
    }
}
