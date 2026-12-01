package a;

import android.app.Activity;
import android.content.Intent;
import android.media.SoundPool;
import android.net.Uri;
import android.os.SystemClock;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p1 implements s.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f354b;

    public /* synthetic */ p1(int i2, Object obj) {
        this.f353a = i2;
        this.f354b = obj;
    }

    public x1 a(String str) {
        Object dVar;
        s1 s1Var = (s1) this.f354b;
        s1Var.getClass();
        try {
            Activity activity = (Activity) s1Var.f431b.get();
            if (activity != null) {
                dVar = null;
                if (activity.isFinishing() || activity.isDestroyed()) {
                    activity = null;
                }
                if (activity == null) {
                    dVar = x1.f539h;
                } else {
                    Intent intentAddFlags = new Intent("android.intent.action.VIEW", Uri.parse(str)).addFlags(268435456);
                    t.e.d(intentAddFlags, "addFlags(...)");
                    activity.startActivity(intentAddFlags);
                }
            } else {
                dVar = x1.f539h;
            }
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = x1.f538g;
        }
        return (x1) dVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:123:0x0278  */
    /* JADX WARN: Code duplicated, block: B:125:0x0280  */
    /* JADX WARN: Code duplicated, block: B:95:0x020e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // s.p
    public Object b(Object obj, Object obj2) {
        r4 r4Var;
        r4 r4Var2;
        int i2 = this.f353a;
        i.h hVar = i.h.f1461a;
        Object obj3 = this.f354b;
        switch (i2) {
            case 1:
                x4 x4Var = (x4) obj3;
                String str = (String) obj;
                Integer num = (Integer) obj2;
                t.e.e(str, "name");
                HashSet hashSet = x4Var.f579o;
                s4 s4Var = x4Var.f573h;
                if (s4Var != s4.f437d && s4Var != s4.f436c) {
                    hashSet.add(str);
                    int iHashCode = str.hashCode();
                    r4 r4Var3 = r4.f416b;
                    r4 r4Var4 = r4.f415a;
                    r4 r4Var5 = r4.f419e;
                    t4 t4Var = t4.f459d;
                    s4 s4Var2 = s4.f434a;
                    r4 r4Var6 = r4.f418d;
                    switch (iHashCode) {
                        case -2100643762:
                            if (str.equals("account-flow-waiting")) {
                                SystemClock.elapsedRealtime();
                                x4Var.a();
                            }
                            break;
                        case -1974460115:
                            if (str.equals("account-alive") && x4Var.f572g == r4Var4) {
                                x4Var.f572g = r4Var3;
                                x4Var.a();
                            }
                            break;
                        case -1968654792:
                            if (str.equals("account-guest")) {
                                x4Var.f572g = r4Var5;
                                x4Var.a();
                                x4Var.n();
                            }
                            break;
                        case -1570679440:
                            if (str.equals("first-launch") && x4Var.f570e <= 1) {
                                x4Var.I.setVisibility(0);
                            }
                            break;
                        case -1087674663:
                            if (str.equals("account-absent") && ((r4Var = x4Var.f572g) == r4Var4 || r4Var == r4Var3)) {
                                x4Var.f572g = r4.f420f;
                                x4Var.a();
                                x4Var.n();
                            }
                            break;
                        case -923033352:
                            if (str.equals("mods-framework-ready")) {
                                x4Var.c(t4.f463h);
                            }
                            break;
                        case -649282565:
                            if (str.equals("resources-ready")) {
                                if (hashSet.containsAll(x4.T)) {
                                    x4Var.c(t4Var);
                                }
                            }
                            break;
                        case -568852676:
                            if (str.equals("account-in-play") && (r4Var2 = x4Var.f572g) != r4Var6 && r4Var2 != r4Var5) {
                                x4Var.f572g = r4.f417c;
                                x4Var.a();
                            }
                            break;
                        case -473187865:
                            if (str.equals("game-found")) {
                                x4Var.c(t4.f457b);
                            }
                            break;
                        case -433476647:
                            if (str.equals("mods-failed")) {
                                x4Var.h(x4Var.l(x4Var.f574i ? R.string.launch_mods_failed_memory : R.string.launch_mods_failed));
                                if (x4Var.f573h == s4Var2) {
                                    x4Var.f("mods-failed");
                                }
                            }
                            break;
                        case -246576745:
                            if (str.equals("crypto-ready")) {
                                if (hashSet.containsAll(x4.T)) {
                                    x4Var.c(t4Var);
                                }
                            }
                            break;
                        case -238047656:
                            if (str.equals("engine-ready")) {
                                x4Var.c(t4.f461f);
                            }
                            break;
                        case 214574453:
                            if (str.equals("mods-failed-memory")) {
                                x4Var.f574i = true;
                            }
                            break;
                        case 608145999:
                            if (str.equals("game-menu-found")) {
                                x4Var.c(t4.f466k);
                                if (!x4Var.f575j) {
                                    x4Var.f575j = true;
                                    x4Var.f580p.postDelayed(new o4(x4Var, 4), 4000L);
                                }
                            }
                            break;
                        case 614511309:
                            if (str.equals("files-ready")) {
                                x4Var.c(t4.f458c);
                            }
                            break;
                        case 870366496:
                            if (str.equals("mods-loading")) {
                                x4Var.c(t4.f461f);
                            }
                            break;
                        case 933824237:
                            if (str.equals("engine-hooked")) {
                                x4Var.c(t4Var);
                            }
                            break;
                        case 954835781:
                            if (str.equals("game-open")) {
                                x4Var.c(t4.f460e);
                            }
                            break;
                        case 1317279522:
                            if (str.equals("game-startup-waiting")) {
                                SystemClock.elapsedRealtime();
                                x4Var.a();
                            }
                            break;
                        case 1761493891:
                            if (str.equals("account-minor-gate") && !x4Var.f578n) {
                                x4Var.f578n = true;
                                n0.f305a.b(x4Var.f567b, "launch-screen:minor-gate");
                                if (x4Var.f573h == s4Var2) {
                                    x4Var.f("minor-gate");
                                }
                                x4Var.a();
                            }
                            break;
                        case 1941502422:
                            if (str.equals("account-signed-in")) {
                                x4Var.f572g = r4Var6;
                                x4Var.a();
                                x4Var.n();
                            }
                            break;
                        case 2022126783:
                            if (str.equals("surface-gave-up")) {
                                x4Var.f("surface-gave-up");
                            }
                            break;
                        case 2034192082:
                            if (str.equals("plugins-loaded")) {
                                x4Var.f571f = num;
                                x4Var.c(t4.f464i);
                            }
                            break;
                    }
                }
                break;
            default:
                h.y2 y2Var = (h.y2) obj3;
                LauncherActivity launcherActivity = y2Var.f1418a;
                u5 u5Var = (u5) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                t.e.e(u5Var, "mod");
                h.j3 j3Var = y2Var.f1425h;
                if (j3Var != null) {
                    h.u2 u2Var = y2Var.f1426i;
                    h.u2 u2Var2 = h.u2.f1338d;
                    h.o0 o0Var = h.o0.CHEER;
                    if (u2Var == u2Var2 && u5Var.equals(v5.f510a) && zBooleanValue) {
                        j3Var.b();
                        j3Var.q(new h.g3(new h.n2(y2Var, 17), null, false, o0Var, b.b.q(y2Var.h(R.string.tut_mod_menu_done)), null, null, new i1(17), 192));
                        j3Var.z = new h.n2(y2Var, 18);
                        j3Var.B = 1100L;
                        j3Var.C = 0L;
                        j3Var.invalidate();
                    } else {
                        h.u2 u2Var3 = y2Var.f1426i;
                        h.u2 u2Var4 = h.u2.f1340f;
                        h.k0 k0Var = h.k0.SUCCESS;
                        if (u2Var3 == u2Var4 && u5Var.equals(v5.f513d)) {
                            if (!zBooleanValue) {
                                j3Var.p(y2Var.h(R.string.tut_react_pet_off), 1500L, h.o0.OOPS);
                            } else {
                                j3Var.p(y2Var.h(R.string.tut_react_pet), 1500L, o0Var);
                                SoundPool soundPool = h.l0.f1167a;
                                h.l0.c(launcherActivity, k0Var, 1.0f);
                            }
                        } else if (y2Var.f1426i == h.u2.f1339e) {
                            if (!zBooleanValue) {
                                j3Var.p(y2Var.h(R.string.tut_react_off), 1500L, h.o0.THUMBS);
                            } else if (u5Var.equals(v5.f511b)) {
                                j3Var.p(y2Var.h(R.string.tut_react_vivid), 1500L, h.o0.EXCITED);
                            } else if (u5Var.equals(v5.f512c)) {
                                j3Var.p(y2Var.h(R.string.tut_react_uga), 1500L, o0Var);
                            }
                            if (zBooleanValue) {
                                SoundPool soundPool2 = h.l0.f1167a;
                                h.l0.c(launcherActivity, k0Var, 1.0f);
                            }
                        }
                    }
                }
                break;
        }
        return hVar;
    }
}
