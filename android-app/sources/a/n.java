package a;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f302a = j.l.F("[PatchAll] Patching ", "Registered mono type ", "Assembly loaded: ");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y.g f303b = new y.g("^(\\d\\d-\\d\\d \\d\\d:\\d\\d:\\d\\d\\.\\d{3})\\s+(\\d+)\\s+(\\d+)\\s+([VDIWEF])\\s+(.+?)\\s*: ?(.*)$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y.g f304c = new y.g("^[\\w.<>`$+\\[\\],]+:[\\w.<>`$|+\\[\\],]+\\(.*\\)\\s*$");

    public static m a(String str) {
        int i2 = 0;
        List listC = y.i.C(str, new char[]{'\n'}, 6);
        ArrayList arrayList = new ArrayList(listC.size());
        int i3 = 0;
        while (i2 < listC.size()) {
            String strD = d((String) listC.get(i2));
            if (strD == null) {
                arrayList.add(listC.get(i2));
                i2++;
            } else {
                int i4 = i2;
                while (i4 < listC.size() && t.e.a(d((String) listC.get(i4)), strD)) {
                    i4++;
                }
                int i5 = i4 - i2;
                if (i5 >= 4) {
                    arrayList.add(listC.get(i2));
                    String string = y.i.L(strD).toString();
                    int i6 = i5 - 2;
                    arrayList.add("[... " + i5 + " lines of '" + string + " ...' in a row; middle " + i6 + " collapsed by the bundle ...]");
                    arrayList.add(listC.get(i4 + (-1)));
                    i3 += i6;
                } else {
                    while (i2 < i4) {
                        arrayList.add(listC.get(i2));
                        i2++;
                    }
                }
                i2 = i4;
            }
        }
        return new m(i3, j.k.S(arrayList, "\n", null, 62));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:27:0x0103  */
    /* JADX WARN: Code duplicated, block: B:28:0x0105  */
    /* JADX WARN: Code duplicated, block: B:31:0x010d  */
    public static m b(String str) {
        t.e.e(str, "text");
        int i2 = 1;
        List<String> listC = y.i.C(str, new char[]{'\n'}, 6);
        ArrayList arrayList = new ArrayList(listC.size());
        t.i iVar = new t.i();
        ArrayList arrayList2 = new ArrayList();
        String str2 = null;
        for (String str3 : listC) {
            if (y.i.j(str3, "avc:  granted", false) || y.i.j(str3, "avc: granted", false)) {
                i2 = i2;
                iVar.f1546a++;
            } else {
                y.d dVarB = f303b.b(str3);
                l lVar = dVarB == null ? null : new l((String) ((j.a0) dVarB.a()).get(i2), (String) ((j.a0) dVarB.a()).get(3), ((String) ((j.a0) dVarB.a()).get(4)).charAt(0), y.i.L((String) ((j.a0) dVarB.a()).get(5)).toString(), (String) ((j.a0) dVarB.a()).get(6));
                if (lVar != null) {
                    char c2 = lVar.f274c;
                    if (t.e.a(lVar.f275d, "Unity")) {
                        String str4 = lVar.f272a + " " + lVar.f273b;
                        if (t.e.a(str2, str4) && c2 == 'I') {
                            String str5 = lVar.f276e;
                            t.e.e(str5, "message");
                            if (y.i.r(str5) || f304c.d(y.i.L(str5).toString())) {
                                arrayList2.add(str3);
                            } else {
                                c(arrayList2, arrayList, iVar);
                                if (c2 == 'I') {
                                    str2 = str4;
                                } else {
                                    str2 = null;
                                }
                                arrayList.add(str3);
                            }
                        } else {
                            c(arrayList2, arrayList, iVar);
                            if (c2 == 'I') {
                                str2 = str4;
                            } else {
                                str2 = null;
                            }
                            arrayList.add(str3);
                        }
                    } else {
                        c(arrayList2, arrayList, iVar);
                        arrayList.add(str3);
                        str2 = null;
                    }
                } else {
                    c(arrayList2, arrayList, iVar);
                    arrayList.add(str3);
                    str2 = null;
                }
            }
            i2 = i2;
        }
        c(arrayList2, arrayList, iVar);
        return new m(iVar.f1546a, j.k.S(arrayList, "\n", null, 62));
    }

    public static final void c(ArrayList arrayList, ArrayList arrayList2, t.i iVar) {
        if (arrayList.size() >= 2) {
            arrayList2.add("    [... " + arrayList.size() + " lines of Unity's stack under the line above, collapsed by the bundle ...]");
            iVar.f1546a = arrayList.size() + (-1) + iVar.f1546a;
        } else {
            arrayList2.addAll(arrayList);
        }
        arrayList.clear();
    }

    public static String d(String str) {
        Object obj = null;
        if (y.r.i(str, "[Warning", false) || y.r.i(str, "[Error", false) || y.r.i(str, "[Fatal", false)) {
            return null;
        }
        for (Object obj2 : f302a) {
            if (y.i.j(str, (String) obj2, false)) {
                obj = obj2;
                break;
            }
        }
        return (String) obj;
    }
}
