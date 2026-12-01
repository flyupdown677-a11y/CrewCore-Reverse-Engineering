package a;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class y4 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set f609e = b.b.z("game-startup-waiting", "account-flow-waiting");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List f610f = j.l.F("launcher.log", "native.log", "host.log", "accountbridge.log", "androidfix.log");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f5 f611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f612b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f614d;

    public y4(f5 f5Var) {
        this.f611a = f5Var;
    }

    public static Integer b(String str) {
        int iCharAt = 0;
        int iP = y.i.p(str, "t=", 0, false, 6);
        if (iP < 0) {
            return null;
        }
        int i2 = iP + 2;
        boolean z = false;
        while (i2 < str.length() && Character.isDigit(str.charAt(i2))) {
            iCharAt = (iCharAt * 10) + (str.charAt(i2) - '0');
            i2++;
            if (iCharAt > 86400) {
                return null;
            }
            z = true;
        }
        if (z) {
            return Integer.valueOf(iCharAt);
        }
        return null;
    }

    public final void a(String str, Integer num) {
        if (f609e.contains(str) || this.f612b.add(str)) {
            this.f611a.b(str, num);
        }
    }
}
