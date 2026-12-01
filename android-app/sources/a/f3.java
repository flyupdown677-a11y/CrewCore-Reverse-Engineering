package a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f121a = j.l.F("auth:armed", "auth:reuse:lapsed", "auth:reuse:rejected:", "auth:reuse:offline", "auth:arm-rejected:", "auth:confirm-refused");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y.g f122b = new y.g("merge-login:login-flow:finished:t=(\\d+)s:account=([\\w-]+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y.g f123c = new y.g("merge-login:login-flow:waiting:t=(\\d+)s");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y.g f124d = new y.g("\\[HB\\] t=(\\d+)s scene='([^']*)' loaded=\\w+ activated=(\\w+) ws=(\\w+)");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y.g f125e = new y.g("^(\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2})\\s+(\\S+).*?importance=(\\S+).*?process=(\\S+)");

    public static String a(String str) {
        if (str.length() < 19) {
            return str;
        }
        String strSubstring = str.substring(11, 19);
        t.e.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String b(String str, String str2) {
        p.h hVarU = y.i.u(str);
        Iterator it = ((x.e) hVarU.f1524b).iterator();
        Object obj = null;
        while (it.hasNext()) {
            Object objC = ((s.l) hVarU.f1525c).c(it.next());
            if (y.i.j((String) objC, str2, false)) {
                obj = objC;
            }
        }
        return (String) obj;
    }

    public static String c(String str, String str2) {
        String strB = b(str, str2);
        if (strB != null) {
            String strSubstring = strB.substring(str2.length() + y.i.s(6, strB, str2));
            t.e.d(strSubstring, "substring(...)");
            String string = y.i.L(strSubstring).toString();
            if (string.length() != 0) {
                return string;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0298  */
    /* JADX WARN: Code duplicated, block: B:148:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:157:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:185:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:200:0x0553  */
    /* JADX WARN: Code duplicated, block: B:203:0x058a  */
    /* JADX WARN: Code duplicated, block: B:207:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:218:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:219:0x0604  */
    /* JADX WARN: Code duplicated, block: B:222:0x0614  */
    /* JADX WARN: Code duplicated, block: B:225:0x061d  */
    /* JADX WARN: Code duplicated, block: B:226:0x0620  */
    /* JADX WARN: Code duplicated, block: B:229:0x0627  */
    /* JADX WARN: Code duplicated, block: B:230:0x062a  */
    /* JADX WARN: Code duplicated, block: B:233:0x0633  */
    /* JADX WARN: Code duplicated, block: B:236:0x063a  */
    /* JADX WARN: Code duplicated, block: B:237:0x063d  */
    /* JADX WARN: Code duplicated, block: B:240:0x0644  */
    /* JADX WARN: Code duplicated, block: B:241:0x0647  */
    /* JADX WARN: Code duplicated, block: B:244:0x0650  */
    /* JADX WARN: Code duplicated, block: B:245:0x0653  */
    /* JADX WARN: Code duplicated, block: B:248:0x065c  */
    /* JADX WARN: Code duplicated, block: B:249:0x065f  */
    /* JADX WARN: Code duplicated, block: B:252:0x0666  */
    /* JADX WARN: Code duplicated, block: B:256:0x0694  */
    /* JADX WARN: Code duplicated, block: B:257:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:259:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:260:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:262:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:263:0x06af  */
    /* JADX WARN: Code duplicated, block: B:266:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:267:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:280:0x06f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:281:0x06fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:289:0x0727 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:290:0x0729 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:295:0x073c  */
    /* JADX WARN: Code duplicated, block: B:297:0x0742  */
    /* JADX WARN: Code duplicated, block: B:329:0x07be  */
    /* JADX WARN: Code duplicated, block: B:342:0x05c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x05a8 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:329:0x07be, please report this as an issue */
    public static String d(e3 e3Var) {
        c3 c3Var;
        Object next;
        String str;
        boolean z;
        String str2;
        String str3;
        c3 c3Var2;
        String strConcat;
        String str4;
        String str5;
        String str6;
        String strS;
        List listF;
        ArrayList arrayList;
        String strB;
        p.h hVarU;
        Iterator it;
        Object obj;
        String str7;
        String str8;
        String string;
        String str9;
        boolean z2;
        String str10;
        String str11;
        c3 c3Var3;
        String strConcat2;
        int i2;
        Object objC;
        String str12;
        String str13 = e3Var.f100a;
        if (str13 == null) {
            str13 = "";
        }
        String strB2 = b(str13, "host:start");
        if (strB2 == null) {
            return "last game      : none in this session (the app was opened; the game was not)\n";
        }
        String strE = e(strB2);
        String strSubstring = str13.substring(y.i.s(6, str13, strB2));
        t.e.d(strSubstring, "substring(...)");
        String strSubstring2 = e3Var.f101b;
        if (strSubstring2 == null) {
            strSubstring2 = "";
        }
        String strB3 = b(strSubstring2, "merge-login:patched");
        if (strB3 != null) {
            strSubstring2 = strSubstring2.substring(y.i.s(6, strSubstring2, strB3));
            t.e.d(strSubstring2, "substring(...)");
        }
        String strSubstring3 = e3Var.f102c;
        if (strSubstring3 == null) {
            strSubstring3 = "";
        }
        String strB4 = b(strSubstring3, "App Start");
        if (strB4 != null) {
            strSubstring3 = strSubstring3.substring(y.i.s(6, strSubstring3, strB4));
            t.e.d(strSubstring3, "substring(...)");
        }
        p.h hVarU2 = y.i.u(str13);
        Iterator it2 = ((x.e) hVarU2.f1524b).iterator();
        Object obj2 = null;
        while (it2.hasNext()) {
            Object objC2 = ((s.l) hVarU2.f1525c).c(it2.next());
            String str14 = (String) objC2;
            List list = f121a;
            if (list == null || !list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    if (y.i.j(str14, (String) it3.next(), false)) {
                        obj2 = objC2;
                        break;
                    }
                }
            }
        }
        String str15 = (String) obj2;
        c3 c3Var4 = c3.REFUSED;
        c3 c3Var5 = c3.LAPSED;
        if (str15 == null) {
            c3Var = c3.NONE;
        } else if (y.i.j(str15, "auth:armed:reused", false)) {
            c3Var = c3.REUSED;
        } else if (y.i.j(str15, "auth:armed", false)) {
            c3Var = c3.ARMED;
        } else if (y.i.j(str15, "auth:reuse:lapsed", false)) {
            c3Var = c3Var5;
        } else if (y.i.j(str15, "auth:reuse:rejected:", false)) {
            c3Var = c3Var4;
        } else {
            c3Var = y.i.j(str15, "auth:reuse:offline", false) ? c3.OFFLINE : c3.ARM_FAILED;
        }
        boolean z3 = c3Var.f73b;
        String str16 = c3Var.f72a;
        y.d dVar = (y.d) x.f.E(y.g.c(new y.g("nativeAuthState=(\\d+)"), strSubstring2));
        Integer numB = (dVar == null || (str12 = (String) ((j.a0) dVar.a()).get(1)) == null) ? null : y.q.b(str12);
        y.d dVar2 = (y.d) x.f.E(y.g.c(f122b, strSubstring2));
        p.f fVar = new p.f(new x.c(new p.h(new x.c(new x.c(new p.h(y.i.u(e3Var.f103d), new o(8), 4), false, x.j.f1567a), true, new o(9)), new o(10), 4), true, new z(3, y.i.K(19, strE))));
        if (fVar.hasNext()) {
            next = fVar.next();
            if (fVar.hasNext()) {
                String str17 = ((d3) next).f84a;
                while (true) {
                    Object next2 = fVar.next();
                    String str18 = ((d3) next2).f84a;
                    if (str17.compareTo(str18) > 0) {
                        next = next2;
                        str17 = str18;
                    }
                    if (!fVar.hasNext()) {
                        break;
                    }
                    c3Var4 = c3Var4;
                    z3 = z3;
                }
            }
        } else {
            next = null;
        }
        d3 d3Var = (d3) next;
        StringBuilder sb = new StringBuilder("last game      : started ");
        sb.append(a(strE));
        int iD = x.f.D(y.g.c(new y.g("host:handback"), str13));
        if (iD > 0) {
            sb.append("; Android had reopened the game without the app ");
            sb.append(iD);
            sb.append(" time(s) and the app took over");
        }
        String strC = c(str13, "account:guest-fallback=");
        if (strC != null) {
            sb.append("; guest fallback ");
            sb.append(strC);
        }
        sb.append("\ngoogle sign-in : app: ");
        sb.append(str16);
        sb.append("; game: ");
        if (numB != null) {
            int iIntValue = numB.intValue();
            switch (iIntValue) {
                case 0:
                    str = "state 0 - no sign-in was handed to this game";
                    break;
                case 1:
                    str = "state 1 - armed, the game's login library was not hooked yet";
                    break;
                case 2:
                    str = "state 2 - waiting for the game's login call";
                    break;
                case 3:
                    str = "state 3 - handed to the game, no answer yet";
                    break;
                case 4:
                    str = "state 4 - DELIVERED, the game's login accepted it";
                    break;
                case 5:
                    str = "state 5 - the game's login refused it";
                    break;
                case 6:
                    str = "state 6 - expired before the game asked";
                    break;
                case 7:
                    str = "state 7 - cancelled";
                    break;
                case 8:
                    str = "state 8 - incompatible with this game build";
                    break;
                default:
                    str = "state " + iIntValue;
                    break;
            }
        } else {
            str = "no bridge state recorded";
        }
        sb.append(str);
        String strC2 = c(strSubstring2, "merge-login:outcome:");
        if (strC2 != null) {
            sb.append(" (");
            sb.append(strC2);
            sb.append(')');
        }
        sb.append("\ngame account   : ");
        if (dVar2 != null) {
            z = z3;
            str2 = "login finished after " + ((j.a0) dVar2.a()).get(1) + " s, account=" + ((j.a0) dVar2.a()).get(2);
        } else {
            z = z3;
            y.d dVar3 = (y.d) x.f.E(y.g.c(f123c, strSubstring2));
            if (dVar3 != null) {
                str2 = "login NOT finished (still waiting after " + ((j.a0) dVar3.a()).get(1) + " s)";
                if (str2 == null) {
                    str2 = "no login line from the game";
                }
            } else {
                str2 = "no login line from the game";
            }
        }
        sb.append(str2);
        if (y.i.j(strSubstring3, "Logged into Platform Account Google", false)) {
            sb.append("; Google account linked by the game");
        }
        if (y.i.j(strSubstring3, "0 external accounts", false)) {
            sb.append("; the game reports 0 linked external accounts");
        }
        String strC3 = c(strSubstring2, "merge-login:guest-rescue:");
        if (strC3 != null) {
            sb.append("; guest rescue ");
            sb.append(strC3);
        }
        sb.append("\nmod menu       : ");
        String str19 = e3Var.f104e;
        if (str19 == null) {
            str19 = "";
        }
        Pattern patternCompile = Pattern.compile("mods:off=[^\n]*CrewCore\\.online");
        t.e.d(patternCompile, "compile(...)");
        if (!patternCompile.matcher(strSubstring).find()) {
            if (y.i.r(str19)) {
                strS = "no mod log in this bundle";
            } else {
                ArrayList arrayList2 = new ArrayList();
                p.h hVarU3 = y.i.u(str19);
                Iterator it4 = ((x.e) hVarU3.f1524b).iterator();
                Object obj3 = null;
                while (it4.hasNext()) {
                    it4 = it4;
                    hVarU3 = hVarU3;
                    Object objC3 = ((s.l) hVarU3.f1525c).c(it4.next());
                    String str20 = (String) objC3;
                    String str21 = str16;
                    if (y.i.j(str20, "[DiscordAuth] Token accepted", false) || y.i.j(str20, "[DiscordAuth] Logged out", false) || y.i.j(str20, "[DiscordAuth] No active session", false)) {
                        obj3 = objC3;
                    }
                    str16 = str21;
                }
                str3 = str16;
                String str22 = (String) obj3;
                if (str22 == null) {
                    strConcat = "Discord: no sign-in seen";
                    c3Var2 = c3Var4;
                } else {
                    c3Var2 = c3Var4;
                    if (y.i.j(str22, "Token accepted", false)) {
                        Pattern patternCompile2 = Pattern.compile("proof=(\\w+)");
                        t.e.d(patternCompile2, "compile(...)");
                        Matcher matcher = patternCompile2.matcher(str22);
                        t.e.d(matcher, "matcher(...)");
                        y.d dVarA = y.j.a(matcher, 0, str22);
                        if (dVarA != null) {
                            str5 = " (proof=" + ((j.a0) dVarA.a()).get(1) + ")";
                            if (str5 == null) {
                                str5 = "";
                            }
                        } else {
                            str5 = "";
                        }
                        strConcat = "Discord: signed in".concat(str5);
                    } else if (y.i.j(str22, "Logged out", false)) {
                        Pattern patternCompile3 = Pattern.compile("Logged out \\(([^)]*)\\)");
                        t.e.d(patternCompile3, "compile(...)");
                        Matcher matcher2 = patternCompile3.matcher(str22);
                        t.e.d(matcher2, "matcher(...)");
                        y.d dVarA2 = y.j.a(matcher2, 0, str22);
                        if (dVarA2 != null) {
                            str4 = " (" + ((j.a0) dVarA2.a()).get(1) + ")";
                            if (str4 == null) {
                                str4 = " (this build does not say why)";
                            }
                        } else {
                            str4 = " (this build does not say why)";
                        }
                        strConcat = "Discord: LOGGED OUT after signing in".concat(str4);
                    } else {
                        strConcat = "Discord: not signed in";
                    }
                }
                arrayList2.add(strConcat);
                if (y.i.j(str19, "Loopback callback timed out", false)) {
                    arrayList2.add("the browser never came back to the game; the slower polling sign-in was used");
                }
                p.h hVarU4 = y.i.u(str19);
                Iterator it5 = ((x.e) hVarU4.f1524b).iterator();
                Object obj4 = null;
                while (it5.hasNext()) {
                    it5 = it5;
                    hVarU4 = hVarU4;
                    Object objC4 = ((s.l) hVarU4.f1525c).c(it5.next());
                    String str23 = (String) objC4;
                    obj4 = (y.i.j(str23, "[Validate] SUCCESS", false) || y.i.j(str23, "[Validate] Server returned HTTP", false) || y.i.j(str23, "[Validate] Server rejected", false)) ? objC4 : obj4;
                }
                String str24 = (String) obj4;
                if (str24 == null) {
                    str6 = "key: no activation tried";
                } else if (y.i.j(str24, "SUCCESS", false)) {
                    str6 = "key: activated";
                } else {
                    Pattern patternCompile4 = Pattern.compile("HTTP (\\d+)");
                    t.e.d(patternCompile4, "compile(...)");
                    Matcher matcher3 = patternCompile4.matcher(str24);
                    t.e.d(matcher3, "matcher(...)");
                    y.d dVarA3 = y.j.a(matcher3, 0, str24);
                    if (dVarA3 != null) {
                        str6 = "key: activation REFUSED (HTTP " + ((j.a0) dVarA3.a()).get(1) + ")";
                        if (str6 == null) {
                            str6 = "key: activation REFUSED";
                        }
                    } else {
                        str6 = "key: activation REFUSED";
                    }
                }
                arrayList2.add(str6);
                y.d dVar4 = (y.d) x.f.E(y.g.c(f124d, str19));
                if (dVar4 != null) {
                    arrayList2.add("last state at " + ((j.a0) dVar4.a()).get(1) + " s in " + ((j.a0) dVar4.a()).get(2) + ": menu " + (t.e.a(((j.a0) dVar4.a()).get(3), "True") ? "ACTIVE" : "not active") + ", server link " + (t.e.a(((j.a0) dVar4.a()).get(4), "True") ? "up" : "down"));
                }
                strS = j.k.S(arrayList2, "; ", null, 62);
            }
            sb.append(strS);
            sb.append('\n');
            listF = x.f.F(new p.h(y.g.c(new y.g("ad-sdk:thread-survived:\\S*"), strSubstring), new o(7), 4));
            if (!listF.isEmpty()) {
                sb.append("ad sdk         : ");
                sb.append(listF.size());
                sb.append(" background thread(s) of the game's ad SDK died and the game kept running; any FATAL EXCEPTION for them below is not what ended the game (");
                sb.append(y.i.y((String) j.k.T(listF), "ad-sdk:thread-survived:"));
                sb.append(")\n");
            }
            sb.append("ended          : ");
            arrayList = new ArrayList();
            strB = b(strSubstring, "game:destroy");
            if (strB != null) {
                arrayList.add("the game screen was closed at ".concat(a(e(strB))));
            }
            hVarU = y.i.u(strSubstring);
            it = ((x.e) hVarU.f1524b).iterator();
            obj = null;
            while (it.hasNext()) {
                objC = ((s.l) hVarU.f1525c).c(it.next());
                if (!y.i.r((String) objC)) {
                    obj = objC;
                }
            }
            str7 = (String) obj;
            if (str7 != null && y.i.j(str7, "session:background", false)) {
                arrayList.add("the player left the game at " + a(e(str7)) + " and the log ends there");
            }
            if (d3Var == null) {
                string = "no process exit recorded after the start (still running at export, or not recorded)";
            } else {
                String strA = a(d3Var.f84a);
                str8 = d3Var.f85b;
                switch (str8.hashCode()) {
                    case -2120761479:
                        if (str8.equals("crash-managed")) {
                            str8 = "CRASH (Java) - see CRASHES below";
                        }
                        break;
                    case -1599838773:
                        if (str8.equals("user-stopped")) {
                            str8 = "stopped by the user";
                        }
                        break;
                    case -1415759205:
                        if (str8.equals("exit-self")) {
                            str8 = "the app closed itself";
                        }
                        break;
                    case -1366368870:
                        if (str8.equals("low-memory")) {
                            str8 = "Android closed it to free memory";
                        }
                        break;
                    case -1286521603:
                        if (str8.equals("crash-native")) {
                            str8 = "NATIVE CRASH - see CRASHES below (the full tombstone is under previous process exits)";
                        }
                        break;
                    case -798202900:
                        if (str8.equals("user-requested")) {
                            str8 = "stopped by the user";
                        }
                        break;
                    case 96741:
                        if (str8.equals("anr")) {
                            str8 = "FROZE (not responding) - see CRASHES below";
                        }
                        break;
                    case 1073336931:
                        if (str8.equals("signalled")) {
                            str8 = "killed by a signal (the system, the app's own restart, or the task swiped away)";
                        }
                        break;
                }
                String str25 = d3Var.f86c;
                StringBuilder sbD = k.d("process ended at ", strA, ": ", str8, " (");
                sbD.append(str25);
                sbD.append(")");
                string = sbD.toString();
            }
            arrayList.add(string);
            sb.append(j.k.S(arrayList, "; ", null, 62));
            sb.append("\noutcome        : ");
            if (dVar2 != null) {
                str9 = (String) ((j.a0) dVar2.a()).get(2);
            } else {
                str9 = null;
            }
            if (dVar2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (d3Var != null) {
                str10 = d3Var.f85b;
            } else {
                str10 = null;
            }
            if (t.e.a(str10, "low-memory")) {
                str11 = ", then Android closed it to free memory";
            } else {
                str11 = "";
            }
            if (d3Var == null && (t.e.a(str10, "crash-native") || t.e.a(str10, "crash-managed") || t.e.a(str10, "anr"))) {
                String str26 = t.e.a(str10, "anr") ? "froze" : "crashed";
                strConcat2 = "PROBLEM - the game " + str26 + " at " + a(d3Var.f84a);
            } else if (!z && numB != null && numB.intValue() != 4 && numB.intValue() != 2 && numB.intValue() != 3) {
                strConcat2 = "PROBLEM - the app armed the Google sign-in and the game did not take it (state " + numB + ")" + str11;
            } else if (z || numB == null || numB.intValue() == 4 || !z2) {
                c3Var3 = c3Var;
                if (c3Var3 != c3Var5 || c3Var3 == c3Var2) {
                    strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
                } else {
                    if (z2) {
                        i2 = 4;
                    } else {
                        if (numB != null) {
                            i2 = 4;
                            if (numB.intValue() != 4) {
                            }
                        }
                        strConcat2 = "UNFINISHED - the game's login had not finished when this was recorded".concat(str11);
                    }
                    if (numB != null && numB.intValue() == i2 && t.e.a(str9, "linked")) {
                        strConcat2 = "OK - Google sign-in delivered and the game signed in".concat(str11);
                    } else if (numB != null && numB.intValue() == 4) {
                        if (str9 == null) {
                            str9 = "?";
                        }
                        strConcat2 = "OK - Google sign-in delivered (account=" + str9 + ")" + str11;
                    } else if (t.e.a(str9, "linked")) {
                        strConcat2 = "OK - the game signed in to its own account (no Google sign-in needed)".concat(str11);
                    } else {
                        if (str9 == null) {
                            str9 = "?";
                        }
                        strConcat2 = "OK - played as a guest; no Google sign-in was armed, so no free chat (account=" + str9 + ")" + str11;
                    }
                }
            } else {
                strConcat2 = "PROBLEM - the app armed the Google sign-in and the game finished its login without it".concat(str11);
            }
            sb.append(strConcat2);
            sb.append('\n');
            String string2 = sb.toString();
            t.e.d(string2, "toString(...)");
            return string2;
        }
        strS = "switched off in the Mods tab";
        c3Var2 = c3Var4;
        str3 = str16;
        sb.append(strS);
        sb.append('\n');
        listF = x.f.F(new p.h(y.g.c(new y.g("ad-sdk:thread-survived:\\S*"), strSubstring), new o(7), 4));
        if (!listF.isEmpty()) {
            sb.append("ad sdk         : ");
            sb.append(listF.size());
            sb.append(" background thread(s) of the game's ad SDK died and the game kept running; any FATAL EXCEPTION for them below is not what ended the game (");
            sb.append(y.i.y((String) j.k.T(listF), "ad-sdk:thread-survived:"));
            sb.append(")\n");
        }
        sb.append("ended          : ");
        arrayList = new ArrayList();
        strB = b(strSubstring, "game:destroy");
        if (strB != null) {
            arrayList.add("the game screen was closed at ".concat(a(e(strB))));
        }
        hVarU = y.i.u(strSubstring);
        it = ((x.e) hVarU.f1524b).iterator();
        obj = null;
        while (it.hasNext()) {
            objC = ((s.l) hVarU.f1525c).c(it.next());
            if (!y.i.r((String) objC)) {
                obj = objC;
            }
        }
        str7 = (String) obj;
        if (str7 != null) {
            arrayList.add("the player left the game at " + a(e(str7)) + " and the log ends there");
        }
        if (d3Var == null) {
            string = "no process exit recorded after the start (still running at export, or not recorded)";
        } else {
            String strA2 = a(d3Var.f84a);
            str8 = d3Var.f85b;
            switch (str8.hashCode()) {
                case -2120761479:
                    if (str8.equals("crash-managed")) {
                        str8 = "CRASH (Java) - see CRASHES below";
                    }
                    break;
                case -1599838773:
                    if (str8.equals("user-stopped")) {
                        str8 = "stopped by the user";
                    }
                    break;
                case -1415759205:
                    if (str8.equals("exit-self")) {
                        str8 = "the app closed itself";
                    }
                    break;
                case -1366368870:
                    if (str8.equals("low-memory")) {
                        str8 = "Android closed it to free memory";
                    }
                    break;
                case -1286521603:
                    if (str8.equals("crash-native")) {
                        str8 = "NATIVE CRASH - see CRASHES below (the full tombstone is under previous process exits)";
                    }
                    break;
                case -798202900:
                    if (str8.equals("user-requested")) {
                        str8 = "stopped by the user";
                    }
                    break;
                case 96741:
                    if (str8.equals("anr")) {
                        str8 = "FROZE (not responding) - see CRASHES below";
                    }
                    break;
                case 1073336931:
                    if (str8.equals("signalled")) {
                        str8 = "killed by a signal (the system, the app's own restart, or the task swiped away)";
                    }
                    break;
            }
            String str27 = d3Var.f86c;
            StringBuilder sbD2 = k.d("process ended at ", strA2, ": ", str8, " (");
            sbD2.append(str27);
            sbD2.append(")");
            string = sbD2.toString();
        }
        arrayList.add(string);
        sb.append(j.k.S(arrayList, "; ", null, 62));
        sb.append("\noutcome        : ");
        if (dVar2 != null) {
            str9 = (String) ((j.a0) dVar2.a()).get(2);
        } else {
            str9 = null;
        }
        if (dVar2 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (d3Var != null) {
            str10 = d3Var.f85b;
        } else {
            str10 = null;
        }
        if (t.e.a(str10, "low-memory")) {
            str11 = ", then Android closed it to free memory";
        } else {
            str11 = "";
        }
        if (d3Var == null) {
            if (!z) {
                if (z) {
                    c3Var3 = c3Var;
                    if (c3Var3 != c3Var5) {
                        strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
                    } else {
                        strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
                    }
                } else {
                    c3Var3 = c3Var;
                    if (c3Var3 != c3Var5) {
                        strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
                    } else {
                        strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
                    }
                }
            } else if (z) {
                c3Var3 = c3Var;
                if (c3Var3 != c3Var5) {
                    strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
                } else {
                    strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
                }
            } else {
                c3Var3 = c3Var;
                if (c3Var3 != c3Var5) {
                    strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
                } else {
                    strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
                }
            }
        } else if (!z) {
            if (z) {
                c3Var3 = c3Var;
                if (c3Var3 != c3Var5) {
                    strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
                } else {
                    strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
                }
            } else {
                c3Var3 = c3Var;
                if (c3Var3 != c3Var5) {
                    strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
                } else {
                    strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
                }
            }
        } else if (z) {
            c3Var3 = c3Var;
            if (c3Var3 != c3Var5) {
                strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
            } else {
                strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
            }
        } else {
            c3Var3 = c3Var;
            if (c3Var3 != c3Var5) {
                strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
            } else {
                strConcat2 = "PROBLEM - the kept Google sign-in could not be used (" + str3 + "); the player has to sign in with Google again" + str11;
            }
        }
        sb.append(strConcat2);
        sb.append('\n');
        String string3 = sb.toString();
        t.e.d(string3, "toString(...)");
        return string3;
    }

    public static String e(String str) {
        Pattern patternCompile = Pattern.compile("^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}(\\.\\d{3})?");
        t.e.d(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(str);
        t.e.d(matcher, "matcher(...)");
        y.d dVarA = y.j.a(matcher, 0, str);
        return dVarA != null ? dVarA.b() : y.i.L(str).toString();
    }
}
