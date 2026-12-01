package a;

import android.os.Process;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y.g f588a = new y.g("^\\d\\d-\\d\\d \\d\\d:\\d\\d:\\d\\d\\.\\d{3}\\s+(\\d+)\\s+\\d+\\s+[VDIWEFS]\\s");

    public static String a(ArrayList arrayList, List list) {
        StringBuilder sb;
        String strSubstring;
        String strSubstring2;
        int size = arrayList.size() - list.size();
        String str = (String) j.k.R(list);
        String str2 = null;
        if (str != null) {
            y.g gVar = f588a;
            if (!gVar.a(str) || str.length() < 18) {
                strSubstring = null;
            } else {
                strSubstring = str.substring(6, 18);
                t.e.d(strSubstring, "substring(...)");
            }
            String str3 = (String) j.k.U(list);
            if (str3 == null || !gVar.a(str3) || str3.length() < 18) {
                strSubstring2 = null;
            } else {
                strSubstring2 = str3.substring(6, 18);
                t.e.d(strSubstring2, "substring(...)");
            }
            if (strSubstring != null && strSubstring2 != null) {
                str2 = strSubstring + ".." + strSubstring2;
            }
        }
        if (size > 0) {
            int size2 = arrayList.size();
            sb = new StringBuilder();
            sb.append(size);
            sb.append(" dropped of ");
            sb.append(size2);
        } else {
            int size3 = list.size();
            sb = new StringBuilder();
            sb.append(size3);
            sb.append(" lines, complete");
        }
        String string = sb.toString();
        if (str2 == null) {
            return k.c("(", string, ")");
        }
        return "(" + string + "; " + str2 + ")";
    }

    public static w5 b(List list) {
        w5 w5Var;
        List listX = j.k.X(j.k.a0(new LinkedHashSet(j.k.V(b.b.q(Integer.valueOf(Process.myPid())), list))), 3);
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        Iterator it = listX.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            try {
                Process processStart = new ProcessBuilder((List<String>) j.l.F("logcat", "-d", "-b", "main,crash", "-v", "threadtime", "-t", "8000", "--pid=" + iIntValue)).redirectErrorStream(true).start();
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream(), y.a.f1571a));
                    try {
                        j.h hVar = new j.h(0);
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            hVar.addLast(line);
                            if (hVar.f1478c > 40000) {
                                hVar.removeFirst();
                            }
                        }
                        List listA0 = j.k.a0(hVar);
                        bufferedReader.close();
                        if (!processStart.waitFor(10L, TimeUnit.SECONDS)) {
                            processStart.destroy();
                        }
                        ArrayList arrayListC = c(listA0, iIntValue);
                        List listD = d(arrayListC);
                        if (listD.isEmpty() && listA0.isEmpty()) {
                            w5Var = new w5(0, "", "the platform returned no lines for this process", "");
                        } else if (listD.isEmpty()) {
                            w5Var = new w5(0, "", "every returned line belonged to another process and was dropped", "");
                        } else {
                            w5Var = new w5(listD.size(), j.k.S(listD, "\n", null, 62), null, a(arrayListC, listD));
                        }
                        String str = w5Var.f523c;
                        if (str != null) {
                            arrayList.add("pid " + iIntValue + ": " + str);
                        } else {
                            sb.append("----- pid ");
                            sb.append(iIntValue);
                            sb.append(" ----- ");
                            sb.append(w5Var.f524d);
                            sb.append('\n');
                            sb.append(w5Var.f521a);
                            sb.append('\n');
                            i2 += w5Var.f522b;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            b.b.f(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    if (!processStart.waitFor(10L, TimeUnit.SECONDS)) {
                        processStart.destroy();
                    }
                    throw th3;
                }
            } catch (Throwable th4) {
                w5Var = new w5(0, "", "could not be read: ".concat(th4.getClass().getSimpleName()), "");
            }
        }
        if (i2 <= 0) {
            return arrayList.isEmpty() ? new w5(0, "", "no process produced any line", "") : new w5(0, "", j.k.S(arrayList, "; ", null, 62), "");
        }
        String string = sb.toString();
        t.e.d(string, "toString(...)");
        return new w5(i2, y.i.M(string).toString(), null, "");
    }

    public static ArrayList c(List list, int i2) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                String str = (String) it.next();
                y.d dVarB = f588a.b(str);
                if (dVarB != null) {
                    Integer numB = y.q.b((String) ((j.a0) dVarB.a()).get(1));
                    z = numB != null && numB.intValue() == i2;
                    if (z) {
                        arrayList.add(str);
                    }
                } else if (y.r.i(str, "---------", false)) {
                    arrayList.add(str);
                } else if (z) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        }
    }

    public static List d(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int iMax = Math.max(0, arrayList.size() - 8000);
            int size = arrayList.size() - 1;
            if (iMax <= size) {
                int length = 0;
                while (true) {
                    length += ((String) arrayList.get(size)).length() + 1;
                    if (length <= 524288) {
                        if (size == iMax) {
                            break;
                        }
                        size--;
                    } else {
                        iMax = size + 1;
                        break;
                    }
                }
            }
            if (iMax > arrayList.size() - 1) {
                iMax = arrayList.size() - 1;
            }
            if (iMax != 0) {
                while (iMax < arrayList.size() - 1 && y.r.i((String) arrayList.get(iMax), "---------", false)) {
                    iMax++;
                }
                return arrayList.subList(iMax, arrayList.size());
            }
        }
        return arrayList;
    }
}
