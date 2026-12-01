package a;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y.g f515a = new y.g("images:libil2cpp=(\\d+):libunity=(\\d+):libGameAssembly=(\\d+):at=([a-z-]+)");

    public static v a(q qVar) {
        if (!qVar.f366a) {
            return null;
        }
        String str = qVar.f371f;
        if (str == null) {
            str = "";
        }
        if (f(str)) {
            return r.f390a;
        }
        String str2 = qVar.f369d;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = qVar.f368c;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = qVar.f370e;
        String str5 = str4 != null ? str4 : "";
        if (y.i.r(str2) && y.i.r(str3) && y.i.r(str5)) {
            return null;
        }
        Integer numE = e(str2);
        if (numE == null || numE.intValue() <= 0) {
            return c(str3) ? t.f444a : s.f423a;
        }
        return new u(numE.intValue());
    }

    public static String b(String str, String str2) {
        Object objC;
        p.h hVarU = y.i.u(str);
        Iterator it = ((x.e) hVarU.f1524b).iterator();
        do {
            if (!it.hasNext()) {
                objC = null;
                break;
            }
            objC = ((s.l) hVarU.f1525c).c(it.next());
        } while (!y.i.j((String) objC, str2, false));
        String str3 = (String) objC;
        if (str3 == null) {
            return null;
        }
        String strSubstring = str3.substring(str2.length() + y.i.p(str3, str2, 0, false, 6));
        t.e.d(strSubstring, "substring(...)");
        String string = y.i.L(strSubstring).toString();
        return string.length() == 0 ? y.i.N(str2, ':') : string;
    }

    public static boolean c(String str) {
        p.h hVarU = y.i.u(str);
        Iterator it = ((x.e) hVarU.f1524b).iterator();
        while (it.hasNext()) {
            String str2 = (String) ((s.l) hVarU.f1525c).c(it.next());
            if (y.i.j(str2, "boot-error:", false) && (y.i.j(str2, "hr=0x8007000e", false) || y.i.j(str2, "hr=0x80070008", false))) {
                return true;
            }
        }
        return false;
    }

    public static String d(String str, String str2) {
        p.h hVarU = y.i.u(str);
        Iterator it = ((x.e) hVarU.f1524b).iterator();
        Object obj = null;
        while (it.hasNext()) {
            Object objC = ((s.l) hVarU.f1525c).c(it.next());
            if (y.i.j((String) objC, str2, false)) {
                obj = objC;
            }
        }
        String str3 = (String) obj;
        if (str3 == null) {
            return null;
        }
        String strSubstring = str3.substring(str2.length() + y.i.s(6, str3, str2));
        t.e.d(strSubstring, "substring(...)");
        String string = y.i.L(strSubstring).toString();
        return string.length() == 0 ? y.i.N(str2, ':') : string;
    }

    public static Integer e(String str) {
        String str2;
        y.d dVar = (y.d) x.f.E(y.g.c(new y.g("pluginsLoaded=(\\d+)\\s*[\\r\\n]+pluginsLoadedEvidence=chainloader-finished"), str));
        if (dVar == null || (str2 = (String) ((j.a0) dVar.a()).get(1)) == null) {
            return null;
        }
        return y.q.b(str2);
    }

    public static boolean f(String str) {
        List listF = x.f.F(new p.h(y.i.u(str), new o(0), 1));
        if (listF.isEmpty()) {
            return false;
        }
        StringBuilder sb = new StringBuilder((String) j.k.Q(listF));
        for (String str2 : j.k.O(listF, 1)) {
            if (str2.length() > 0 && !b.b.p(str2.charAt(0))) {
                break;
            }
            sb.append('\n');
            sb.append(str2);
        }
        return y.i.j(sb, "crash-native", false);
    }

    /* JADX WARN: Code duplicated, block: B:172:0x040b  */
    public static String g(q qVar) {
        p pVar;
        String strConcat;
        String str;
        String str2;
        String strC;
        p pVar2;
        String strC2;
        String strC3;
        String strC4;
        Integer numB;
        String str3;
        boolean z = qVar.f366a;
        String str4 = qVar.f371f;
        if (z) {
            String str5 = qVar.f367b;
            String str6 = "";
            if (str5 == null) {
                str5 = "";
            }
            String str7 = qVar.f368c;
            if (str7 == null) {
                str7 = "";
            }
            if (y.i.r(str5)) {
                pVar = new p("no", "the loader wrote no stage line at all", "the launcher did not reach the point where it records stages. The section below for this process's own log is the only evidence in this bundle.");
            } else {
                String strB = b(str5, "host:prepare-failed:");
                if (strB != null) {
                    pVar = new p("no", "hosting preparation failed", k.c("the loader could not assemble what the game needs (", strB, "). Nothing after this point was attempted."));
                } else {
                    String strB2 = b(str5, "classLoader:app-namespace-failed:");
                    if (strB2 != null) {
                        pVar = new p("no", k.c("the game could not be put on the loader's own class loader (", strB2, ")"), "the engine library then gets mapped twice - once for the game, once for the boundary - and the hook sits in the copy nobody calls. The game may still run; mods cannot.");
                    } else {
                        if (y.i.j(str5, "classLoader:own-namespace-fallback", false)) {
                            pVar = new p("no", "the game was started through the separate-namespace fallback", "this path runs the game and cannot load mods, and the loader recorded it as such rather than reporting a success.");
                        } else {
                            String strB3 = b(str5, "attach:failed");
                            if (strB3 != null) {
                                pVar = new p("no", k.c("the game activity could not be attached (", strB3, ")"), "hosting never began. This is a loader/platform problem, not a game problem.");
                            } else {
                                String strB4 = b(str5, "game:create:failed");
                                if (strB4 != null) {
                                    pVar = new p("no", k.c("the game's own onCreate threw (", strB4, ")"), "the game was attached but could not start inside the host process.");
                                } else if (y.i.r(str7)) {
                                    pVar = new p("no", "the native engine adapter wrote nothing", "FEngine never armed the boundary. Either the runtime library did not load or the game's engine library could not be opened.");
                                } else {
                                    boolean zJ = y.i.j(str7, "chainloader:initialised", false);
                                    y.g gVar = f515a;
                                    Object obj = null;
                                    numB = null;
                                    Integer numB2 = null;
                                    if (zJ) {
                                        String str8 = qVar.f369d;
                                        if (str8 == null) {
                                            str8 = "";
                                        }
                                        Integer numE = e(str8);
                                        List listF = x.f.F(y.g.c(gVar, str7));
                                        ListIterator listIterator = listF.listIterator(listF.size());
                                        while (listIterator.hasPrevious()) {
                                            Object objPrevious = listIterator.previous();
                                            if (t.e.a(((j.a0) ((y.d) objPrevious).a()).get(4), "post-chainloader")) {
                                                obj = objPrevious;
                                                break;
                                            }
                                        }
                                        y.d dVar = (y.d) obj;
                                        if ((dVar == null && (dVar = (y.d) j.k.U(listF)) == null) || (numB = y.q.b((String) ((j.a0) dVar.a()).get(1))) == null) {
                                            str3 = "";
                                        } else {
                                            int iIntValue = numB.intValue();
                                            Integer numB3 = y.q.b((String) ((j.a0) dVar.a()).get(3));
                                            int iIntValue2 = numB3 != null ? numB3.intValue() : 0;
                                            if (iIntValue >= 2) {
                                                str3 = ", but the engine library is mapped " + iIntValue + " times - the boundary and the framework are not looking at the same image";
                                            } else if (iIntValue2 >= 1) {
                                                str3 = ", but the game-assembly link was mapped as an image of its own (" + iIntValue2 + ") instead of being followed - that is a second engine mapping under another name";
                                            } else {
                                                str3 = ", one engine image";
                                            }
                                        }
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        if (f(str4)) {
                                            String strD = d(str7, "dobby-patch:");
                                            pVar = new p("no", "the chainloader initialised and then the process was killed" + str3, k.c("the framework got all the way in and the game died anyway. A native crash after a clean initialise points at what the hooks WROTE rather than at whether they were installed", strD != null ? k.c(" (", strD, ")") : "", ". The tombstone under `previous process exits` names the faulting library and offset; compare that offset against the hooked symbol's neighbours before blaming anything else."));
                                        } else if (numE != null && numE.intValue() > 0) {
                                            pVar2 = new p("yes (" + numE + ")", "the runtime booted, the chainloader ran and " + numE + " plugin(s) loaded" + str3, "this is the working path; the framework log below lists what loaded.");
                                            pVar = pVar2;
                                        } else if (numE != null) {
                                            pVar = new p("no", "the chainloader finished and loaded nothing" + str3, "the framework initialised and ran to completion with zero plugins. Look for `Runtime invoke patched` in the framework log: without it the chainloader never installed the detour that loads plugins, and gave up in silence.");
                                        } else {
                                            pVar = new p("framework yes, plugins not yet reported", "the runtime booted and the chainloader was initialised" + str3, "host.log carries no completed plugin count yet. The chainloader loads plugins from its own detour on a scene change; if the game reached its menu and this still says nothing, the detour was never installed.");
                                        }
                                    } else {
                                        String strB5 = b(str7, "chainloader:failed:");
                                        if (strB5 != null) {
                                            String strD2 = d(str7, "dobby-rollback:");
                                            if (str4 == null) {
                                                str4 = "";
                                            }
                                            boolean zF = f(str4);
                                            if (strD2 == null) {
                                                strC = " (this build does not report the hook rollback)";
                                            } else {
                                                strC = y.r.i(strD2, "none", false) ? " and the engine was left untouched" : k.c(" and a hook nobody committed was rolled back (", strD2, ")");
                                            }
                                            if (zF) {
                                                pVar2 = new p("no", "the runtime boot failed (" + strB5 + ") AND the process was killed" + strC, "two separate events, and the second is the serious one: the boot failure was reported and handled, then the process died anyway. Read the exit record below - a native crash after a handled failure means something was left armed in the game.");
                                            } else if (y.r.i(strB5, "6:", false)) {
                                                String strB6 = b(str7, "boot-error:");
                                                String strB7 = b(str7, "address-space:");
                                                String strB8 = b(str7, "thread-start:");
                                                String str9 = "the boundary was reached and the .NET runtime refused to start (" + strB5 + ")" + strC;
                                                if (strB6 == null || (strC2 = k.c("The runtime said: ", strB6, ". ")) == null) {
                                                    strC2 = "This build does not record the runtime's reason. ";
                                                }
                                                if (strB7 == null || (strC3 = k.c("Address space: ", strB7, ".")) == null) {
                                                    strC3 = "";
                                                }
                                                if (strB8 != null && (strC4 = k.c(" Thread start: ", strB8, ".")) != null) {
                                                    str6 = strC4;
                                                }
                                                pVar2 = new p("no", str9, "the hook worked and the game kept running without mods. " + strC2 + strC3 + str6);
                                            } else {
                                                pVar2 = new p("no", "the boundary was reached and the runtime boot failed (" + strB5 + ")" + strC, "the hook worked and the game kept running. The failure is in the managed host or the framework, and host.log below is where it is described.");
                                            }
                                            pVar = pVar2;
                                        } else if (y.i.j(str7, "chainloader:no-domain", false) || y.i.j(str7, "chainloader:domain-null", false)) {
                                            pVar = new p("no", "the boundary was reached but the engine reported no domain", "the hook worked and the engine was not ready when the runtime was asked to boot.");
                                        } else if (y.i.j(str7, "domain-appeared-without-boundary", false)) {
                                            pVar = new p("no", "the engine initialised in the hooked mapping WITHOUT passing through the boundary", "the detour did not take. The engine used the very image FEngine hooked and still ran past it, so this is a hooking failure rather than a library-identity one.");
                                        } else if (y.i.j(str7, "domain-probe:timeout", false)) {
                                            y.d dVar2 = (y.d) x.f.E(y.g.c(gVar, str7));
                                            Integer numB4 = (dVar2 == null || (str2 = (String) ((j.a0) dVar2.a()).get(1)) == null) ? null : y.q.b(str2);
                                            if (dVar2 != null && (str = (String) ((j.a0) dVar2.a()).get(2)) != null) {
                                                numB2 = y.q.b(str);
                                            }
                                            if (numB4 != null && numB4.intValue() >= 2) {
                                                pVar = new p("no", "the engine library is mapped " + numB4 + " times in this process", "the game and the boundary are in different linker namespaces, so the hook sits in a copy the engine never calls. The loader's stage lines above say which part of the class-loader unification failed.");
                                            } else if (numB2 == null || numB2.intValue() != 0) {
                                                pVar = numB4 != null ? new p("no", "one engine image, Unity loaded, and no domain within three minutes", "the library identity is right and the engine still did not initialise. This is a game-side or platform-side failure; this process's log below is where it is described.") : new p("no", "the boundary was armed and no domain appeared within three minutes", "either the engine never started or it started in a second copy of the library. This build wrote no images census, so the two are not separated here.");
                                            } else {
                                                pVar = new p("no", "Unity's own native library never loaded", "the game did not get as far as starting its engine at all, so the boundary had nothing to catch. The reason belongs to the game or the platform and will be in this process's log below.");
                                            }
                                        } else if (y.i.j(str7, "il2cpp-init-entered", false)) {
                                            if (str4 == null) {
                                                str4 = "";
                                            }
                                            if (y.i.j(str4, "crash-native", false)) {
                                                Pattern patternCompile = Pattern.compile("crash-native\\s+status=(\\d+)");
                                                t.e.d(patternCompile, "compile(...)");
                                                Matcher matcher = patternCompile.matcher(str4);
                                                t.e.d(matcher, "matcher(...)");
                                                y.d dVarA = y.j.a(matcher, 0, str4);
                                                String str10 = dVarA != null ? (String) ((j.a0) dVarA.a()).get(1) : null;
                                                if (str10 != null) {
                                                    int iHashCode = str10.hashCode();
                                                    if (iHashCode != 52) {
                                                        if (iHashCode != 1568) {
                                                            if (iHashCode != 54) {
                                                                if (iHashCode == 55 && str10.equals("7")) {
                                                                    strConcat = "SIGBUS";
                                                                } else {
                                                                    strConcat = "signal ".concat(str10);
                                                                }
                                                            } else if (str10.equals("6")) {
                                                                strConcat = "SIGABRT - the process aborted itself, which is what a failed assertion or a fatal engine error does";
                                                            } else {
                                                                strConcat = "signal ".concat(str10);
                                                            }
                                                        } else if (str10.equals("11")) {
                                                            strConcat = "SIGSEGV - an invalid memory access";
                                                        } else {
                                                            strConcat = "signal ".concat(str10);
                                                        }
                                                    } else if (str10.equals("4")) {
                                                        strConcat = "SIGILL - an illegal instruction";
                                                    } else {
                                                        strConcat = "signal ".concat(str10);
                                                    }
                                                } else {
                                                    strConcat = "a native crash";
                                                }
                                                pVar = new p("no", k.c("the boundary was entered and the process crashed inside it (", strConcat, ")"), "the hook is working: the engine reached it and the runtime boot began. The crash is what to fix now, and the tombstone under `previous process exits` names the library and the function it died in.");
                                            } else {
                                                pVar = new p("no", "the boundary was entered and did not complete", "the engine reached the hook. Whatever stopped it is between there and the chainloader; native.log below is ordered and its last line is the furthest point.");
                                            }
                                        } else {
                                            pVar = y.i.j(str7, "hook-installed", false) ? new p("not yet", "the boundary is armed and has not been reached", "this is also what an export taken before the game was started looks like. If the game did run for more than three minutes, the probe line that decides between the two cases will be in native.log below.") : new p("unknown", "the native log has no recognised marker", "read native.log below directly; this bundle was produced by a build that writes something this summary does not know.");
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            pVar = new p("no", "the loader workspace does not exist", "the payload was never installed, so nothing could load. Open the loader and let preflight finish; if it keeps failing, the install step is the bug, not the game.");
        }
        String str11 = "mods loaded    : " + pVar.f350a + "\nfurthest stage : " + pVar.f351b + "\nwhat this means: " + pVar.f352c + '\n';
        t.e.d(str11, "toString(...)");
        return str11;
    }

    public static q h(File file) {
        boolean zIsDirectory = file.isDirectory();
        String strJ = j(file, "logs/launcher.log");
        String strJ2 = j(file, "logs/native.log");
        String strJ3 = j(file, "logs/host.log");
        String strS = j.k.S(j.l.G(i(file, "BepInEx/LogOutput.log"), i(file, "BepInEx/LogOutput/preinit.log")), "\n", null, 62);
        return new q(zIsDirectory, strJ, strJ2, strJ3, y.i.r(strS) ? null : strS, null);
    }

    public static final String i(File file, String str) {
        Object dVar;
        try {
            File file2 = new File(file, str);
            dVar = file2.isFile() ? p.j.H(file2, y.a.f1571a) : null;
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        return (String) (dVar instanceof i.d ? null : dVar);
    }

    public static final String j(File file, String str) {
        String strI = i(file, y.i.z(str).concat(".previous.log"));
        return strI == null ? i(file, str) : strI;
    }
}
