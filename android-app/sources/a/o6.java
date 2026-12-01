package a;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class o6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y.g f349a = new y.g("(?:/[A-Za-z0-9._~%@+=-]+){2,}");

    public static String a(String str) {
        return str.length() > 220 ? y.i.K(220, str).concat("...") : str;
    }

    public static ArrayList b(l6 l6Var, int i2) {
        ArrayList arrayList = l6Var.f287a;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            if (((Number) ((i.c) obj).f1454a).intValue() == i2) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(j.m.K(arrayList2));
        int size2 = arrayList2.size();
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            arrayList3.add((n6) ((i.c) obj2).f1455b);
        }
        return arrayList3;
    }

    public static l6 c(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        return new l6(arrayList);
    }

    public static n6 d(l6 l6Var, int i2) {
        Object obj;
        ArrayList arrayList = l6Var.f287a;
        int size = arrayList.size();
        int i3 = 0;
        do {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i3);
            i3++;
        } while (((Number) ((i.c) obj).f1454a).intValue() != i2);
        i.c cVar = (i.c) obj;
        if (cVar != null) {
            return (n6) cVar.f1455b;
        }
        return null;
    }

    public static String e(long j2) {
        String hexString = Long.toHexString(j2);
        t.e.d(hexString, "toHexString(...)");
        return y.i.v(16, hexString);
    }

    public static Long f(l6 l6Var, int i2) {
        n6 n6VarD = d(l6Var, i2);
        k6 k6Var = n6VarD instanceof k6 ? (k6) n6VarD : null;
        if (k6Var != null) {
            return Long.valueOf(k6Var.f271a);
        }
        return null;
    }

    public static l6 g(byte[] bArr, int i2, int i3, int i4) {
        long j2;
        boolean z;
        boolean z2;
        int i5;
        boolean z3;
        String string;
        Object m6Var;
        if (i4 > 12) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i6 = i2;
        while (i6 < i3) {
            long j3 = 0;
            int i7 = 0;
            while (true) {
                if (i6 >= i3) {
                    j2 = 0;
                    z = false;
                    break;
                }
                int i8 = i6 + 1;
                byte b2 = bArr[i6];
                j2 = 0;
                j3 |= ((long) (b2 & 127)) << i7;
                if ((b2 & 255) < 128) {
                    z = true;
                    i6 = i8;
                    break;
                }
                i7 += 7;
                if (i7 > 35) {
                    return c(arrayList);
                }
                i6 = i8;
            }
            if (!z) {
                return c(arrayList);
            }
            int i9 = (int) (j3 >>> 3);
            int i10 = (int) (7 & j3);
            if (i9 == 0) {
                return c(arrayList);
            }
            if (i10 != 0) {
                if (i10 == 1) {
                    i5 = i6 + 8;
                    if (i5 > i3) {
                        return c(arrayList);
                    }
                    long j4 = j2;
                    for (int i11 = 0; i11 < 8; i11++) {
                        j4 |= (((long) bArr[i6 + i11]) & 255) << (i11 * 8);
                    }
                    arrayList.add(new i.c(Integer.valueOf(i9), new k6(j4)));
                } else {
                    if (i10 != 2) {
                        if (i10 == 5 && (i5 = i6 + 4) <= i3) {
                            long j5 = j2;
                            for (int i12 = 0; i12 < 4; i12++) {
                                j5 |= (((long) bArr[i6 + i12]) & 255) << (i12 * 8);
                            }
                            arrayList.add(new i.c(Integer.valueOf(i9), new k6(j5)));
                        }
                        return c(arrayList);
                    }
                    long j6 = j2;
                    int i13 = 0;
                    while (true) {
                        if (i6 >= i3) {
                            z3 = false;
                            break;
                        }
                        int i14 = i6 + 1;
                        byte b3 = bArr[i6];
                        int i15 = i13;
                        j6 |= ((long) (b3 & 127)) << i15;
                        if ((b3 & 255) < 128) {
                            i6 = i14;
                            z3 = true;
                            break;
                        }
                        i13 = i15 + 7;
                        if (i13 > 35) {
                            return c(arrayList);
                        }
                        i6 = i14;
                    }
                    if (!z3 || j6 < j2 || ((long) i6) + j6 > i3) {
                        return c(arrayList);
                    }
                    i5 = ((int) j6) + i6;
                    if (i6 != i5) {
                        StringBuilder sb = new StringBuilder(i5 - i6);
                        int i16 = i6;
                        while (true) {
                            if (i16 >= i5) {
                                string = sb.toString();
                                break;
                            }
                            int i17 = bArr[i16] & 255;
                            if (i17 != 9 && i17 != 10 && (32 > i17 || i17 >= 127)) {
                                string = null;
                                break;
                            }
                            sb.append((char) i17);
                            i16++;
                        }
                    } else {
                        string = "";
                    }
                    Integer numValueOf = Integer.valueOf(i9);
                    if (string != null) {
                        m6Var = new m6(string);
                    } else {
                        Object objG = g(bArr, i6, i5, i4 + 1);
                        if (objG == null) {
                            objG = new j6(i5 - i6);
                        }
                        m6Var = objG;
                    }
                    arrayList.add(new i.c(numValueOf, m6Var));
                }
                i6 = i5;
            } else {
                long j7 = j2;
                int i18 = 0;
                while (true) {
                    if (i6 >= i3) {
                        z2 = false;
                        break;
                    }
                    int i19 = i6 + 1;
                    byte b4 = bArr[i6];
                    j7 |= ((long) (b4 & 127)) << i18;
                    if ((b4 & 255) < 128) {
                        i6 = i19;
                        z2 = true;
                        break;
                    }
                    i18 += 7;
                    if (i18 > 63) {
                        return c(arrayList);
                    }
                    i6 = i19;
                }
                if (!z2) {
                    return c(arrayList);
                }
                arrayList.add(new i.c(Integer.valueOf(i9), new k6(j7)));
            }
        }
        return new l6(arrayList);
    }

    public static String h(byte[] bArr) {
        l6 l6VarG;
        String strK;
        Object obj;
        int i2;
        Long lF;
        char c2;
        CharSequence charSequenceSubSequence;
        String strK2;
        int i3 = 0;
        try {
            l6VarG = g(bArr, 0, bArr.length, 0);
        } catch (Throwable unused) {
            l6VarG = null;
        }
        if (l6VarG == null) {
            return null;
        }
        char c3 = '\n';
        n6 n6VarD = d(l6VarG, 10);
        l6 l6Var = n6VarD instanceof l6 ? (l6) n6VarD : null;
        if (l6Var == null || (strK = k(l6Var, 2)) == null || !y.r.i(strK, "SIG", false)) {
            return null;
        }
        int i4 = 6;
        if (f(l6VarG, 6) == null) {
            return null;
        }
        ArrayList arrayListL = l(l6VarG);
        if (arrayListL.isEmpty() || arrayListL.isEmpty()) {
            return null;
        }
        int size = arrayListL.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj2 = arrayListL.get(i5);
            i5++;
            l6 l6Var2 = (l6) obj2;
            int i6 = 1;
            if (f(l6Var2, 1) != null && k(l6Var2, 2) != null) {
                ArrayList arrayListB = b(l6Var2, 4);
                if (arrayListB.isEmpty()) {
                    continue;
                } else {
                    int size2 = arrayListB.size();
                    int i7 = i3;
                    while (i7 < size2) {
                        Object obj3 = arrayListB.get(i7);
                        i7++;
                        n6 n6Var = (n6) obj3;
                        l6 l6Var3 = n6Var instanceof l6 ? (l6) n6Var : null;
                        if ((l6Var3 != null ? f(l6Var3, 2) : null) != null) {
                            StringBuilder sb = new StringBuilder();
                            Long lF2 = f(l6VarG, i4);
                            n6 n6VarD2 = d(l6VarG, c3);
                            l6 l6Var4 = n6VarD2 instanceof l6 ? (l6) n6VarD2 : null;
                            sb.append("    pid=");
                            Long lF3 = f(l6VarG, 5);
                            sb.append(lF3 != null ? lF3.longValue() : -1L);
                            sb.append(" tid=");
                            sb.append(lF2 != null ? lF2.longValue() : -1L);
                            sb.append(c3);
                            if (l6Var4 != null) {
                                sb.append("    signal ");
                                String strK3 = k(l6Var4, 2);
                                if (strK3 == null) {
                                    strK3 = "?";
                                }
                                sb.append(strK3);
                                sb.append(" (");
                                String strK4 = k(l6Var4, 4);
                                if (strK4 == null) {
                                    strK4 = "?";
                                }
                                sb.append(strK4);
                                sb.append(')');
                                Long lF4 = f(l6Var4, 8);
                                if ((lF4 != null ? lF4.longValue() : 0L) != 0) {
                                    sb.append(" fault addr 0x");
                                    Long lF5 = f(l6Var4, 9);
                                    sb.append(e(lF5 != null ? lF5.longValue() : 0L));
                                }
                                sb.append(c3);
                            }
                            String strK5 = k(l6VarG, 14);
                            if (strK5 != null) {
                                if (y.i.r(strK5)) {
                                    strK5 = null;
                                }
                                if (strK5 != null) {
                                    sb.append("    abort message: ");
                                    sb.append(a(j(strK5)));
                                    sb.append(c3);
                                }
                            }
                            ArrayList arrayListB2 = b(l6VarG, 15);
                            int size3 = arrayListB2.size();
                            int i8 = i3;
                            while (i8 < size3) {
                                Object obj4 = arrayListB2.get(i8);
                                i8++;
                                n6 n6Var2 = (n6) obj4;
                                l6 l6Var5 = n6Var2 instanceof l6 ? (l6) n6Var2 : null;
                                if (l6Var5 != null && (strK2 = k(l6Var5, 1)) != null) {
                                    sb.append("    cause: ");
                                    sb.append(a(j(strK2)));
                                    sb.append(c3);
                                }
                            }
                            ArrayList arrayListL2 = l(l6VarG);
                            int size4 = arrayListL2.size();
                            int i9 = i3;
                            do {
                                if (i9 >= size4) {
                                    obj = null;
                                    break;
                                }
                                obj = arrayListL2.get(i9);
                                i9++;
                            } while (!t.e.a(f((l6) obj, 1), lF2));
                            l6 l6Var6 = (l6) obj;
                            ArrayList arrayListB3 = b(l6VarG, 17);
                            ArrayList arrayList = new ArrayList();
                            int size5 = arrayListB3.size();
                            int i10 = i3;
                            while (i10 < size5) {
                                Object obj5 = arrayListB3.get(i10);
                                i10++;
                                n6 n6Var3 = (n6) obj5;
                                l6 l6Var7 = n6Var3 instanceof l6 ? (l6) n6Var3 : null;
                                if (l6Var7 != null) {
                                    arrayList.add(l6Var7);
                                }
                            }
                            if (l6Var6 != null) {
                                sb.append("\n    ----- crashing thread ");
                                sb.append(f(l6Var6, 1));
                                sb.append(" (");
                                String strK6 = k(l6Var6, 2);
                                if (strK6 == null) {
                                    strK6 = "?";
                                }
                                sb.append(strK6);
                                sb.append(") -----\n");
                                ArrayList arrayListB4 = b(l6Var6, 3);
                                ArrayList arrayList2 = new ArrayList();
                                int size6 = arrayListB4.size();
                                int i11 = i3;
                                while (i11 < size6) {
                                    Object obj6 = arrayListB4.get(i11);
                                    i11++;
                                    n6 n6Var4 = (n6) obj6;
                                    l6 l6Var8 = n6Var4 instanceof l6 ? (l6) n6Var4 : null;
                                    if (l6Var8 != null) {
                                        arrayList2.add(l6Var8);
                                    }
                                }
                                if (arrayList2.isEmpty()) {
                                    i2 = 0;
                                } else {
                                    sb.append("    registers:\n");
                                    StringBuilder sb2 = new StringBuilder("      ");
                                    int size7 = arrayList2.size();
                                    int i12 = 0;
                                    int i13 = 0;
                                    while (i12 < size7) {
                                        Object obj7 = arrayList2.get(i12);
                                        i12++;
                                        l6 l6Var9 = (l6) obj7;
                                        ArrayList arrayList3 = arrayList2;
                                        String strK7 = k(l6Var9, i6);
                                        if (strK7 == null || (lF = f(l6Var9, 2)) == null) {
                                            size7 = size7;
                                        } else {
                                            long jLongValue = lF.longValue();
                                            if (4 <= strK7.length()) {
                                                charSequenceSubSequence = strK7.subSequence(0, strK7.length());
                                                c2 = ' ';
                                            } else {
                                                StringBuilder sb3 = new StringBuilder(4);
                                                sb3.append((CharSequence) strK7);
                                                int length = 4 - strK7.length();
                                                c2 = ' ';
                                                if (1 <= length) {
                                                    int i14 = 1;
                                                    while (true) {
                                                        sb3.append(' ');
                                                        if (i14 == length) {
                                                            break;
                                                        }
                                                        i14++;
                                                    }
                                                }
                                                charSequenceSubSequence = sb3;
                                            }
                                            sb2.append(charSequenceSubSequence.toString());
                                            sb2.append(c2);
                                            sb2.append(e(jLongValue));
                                            sb2.append("  ");
                                            i13++;
                                            if (i13 % 4 == 0) {
                                                String string = sb2.toString();
                                                t.e.d(string, "toString(...)");
                                                sb.append(y.i.M(string).toString());
                                                sb.append('\n');
                                                sb2.setLength(0);
                                                sb2.append("      ");
                                            }
                                            arrayList2 = arrayList3;
                                            size7 = size7;
                                            i6 = 1;
                                        }
                                        arrayList2 = arrayList3;
                                        size7 = size7;
                                        i6 = 1;
                                    }
                                    i2 = 0;
                                    if (!y.i.r(sb2)) {
                                        String string2 = sb2.toString();
                                        t.e.d(string2, "toString(...)");
                                        sb.append(y.i.M(string2).toString());
                                        sb.append('\n');
                                    }
                                }
                                sb.append("    backtrace:\n");
                                i(l6Var6, sb, Integer.MAX_VALUE, arrayList);
                            } else {
                                i2 = i3;
                                sb.append("\n    (the crashing thread was not in the record)\n");
                            }
                            ArrayList arrayList4 = new ArrayList();
                            int size8 = arrayListL2.size();
                            int i15 = i2;
                            while (i15 < size8) {
                                Object obj8 = arrayListL2.get(i15);
                                i15++;
                                if (((l6) obj8) != l6Var6) {
                                    arrayList4.add(obj8);
                                }
                            }
                            if (!arrayList4.isEmpty()) {
                                sb.append("\n    ----- other threads (name and top of stack) -----\n");
                                for (l6 l6Var10 : j.k.X(arrayList4, 14)) {
                                    sb.append("    thread ");
                                    Long lF6 = f(l6Var10, 1);
                                    sb.append(lF6 != null ? lF6.longValue() : -1L);
                                    sb.append(" (");
                                    String strK8 = k(l6Var10, 2);
                                    if (strK8 == null) {
                                        strK8 = "?";
                                    }
                                    sb.append(strK8);
                                    sb.append(")\n");
                                    i(l6Var10, sb, 6, null);
                                }
                                if (arrayList4.size() > 14) {
                                    sb.append("    ... ");
                                    sb.append(arrayList4.size() - 14);
                                    sb.append(" further threads not printed\n");
                                }
                            }
                            sb.append("\n    ----- fields this decoder does not map -----\n");
                            Set setZ = b.b.z(5, 6, 10, 14, 15, 16, 17);
                            ArrayList arrayList5 = l6VarG.f287a;
                            int size9 = arrayList5.size();
                            int i16 = i2;
                            while (i16 < size9) {
                                Object obj9 = arrayList5.get(i16);
                                i16++;
                                i.c cVar = (i.c) obj9;
                                int iIntValue = ((Number) cVar.f1454a).intValue();
                                n6 n6Var5 = (n6) cVar.f1455b;
                                if (!setZ.contains(Integer.valueOf(iIntValue))) {
                                    if (i2 >= 400) {
                                        sb.append("      ... truncated\n");
                                        break;
                                    }
                                    sb.append("      field ");
                                    sb.append(iIntValue);
                                    sb.append(" = ");
                                    if (n6Var5 instanceof k6) {
                                        long j2 = ((k6) n6Var5).f271a;
                                        sb.append(j2);
                                        sb.append(" (0x");
                                        sb.append(e(j2));
                                        sb.append(')');
                                    } else if (n6Var5 instanceof m6) {
                                        sb.append(a(j(((m6) n6Var5).f301a)));
                                    } else if (n6Var5 instanceof j6) {
                                        sb.append('<');
                                        sb.append(((j6) n6Var5).f250a);
                                        sb.append(" bytes>");
                                    } else {
                                        if (!(n6Var5 instanceof l6)) {
                                            throw new i.b();
                                        }
                                        sb.append("{");
                                        sb.append(((l6) n6Var5).f287a.size());
                                        sb.append(" fields}");
                                    }
                                    sb.append('\n');
                                    i2++;
                                }
                            }
                            if (i2 == 0) {
                                sb.append("      (none)\n");
                            }
                            return sb.toString();
                        }
                    }
                }
            }
            i3 = i3;
            c3 = c3;
            i4 = i4;
        }
        return null;
    }

    public static void i(l6 l6Var, StringBuilder sb, int i2, ArrayList arrayList) {
        String strJ;
        long j2;
        long jLongValue;
        Object obj;
        int i3 = 4;
        ArrayList arrayListB = b(l6Var, 4);
        ArrayList<l6> arrayList2 = new ArrayList();
        int size = arrayListB.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayListB.get(i4);
            i4++;
            n6 n6Var = (n6) obj2;
            l6 l6Var2 = n6Var instanceof l6 ? (l6) n6Var : null;
            if (l6Var2 != null) {
                arrayList2.add(l6Var2);
            }
        }
        if (arrayList2.isEmpty()) {
            sb.append("      (no frames)\n");
            return;
        }
        int i5 = 0;
        for (l6 l6Var3 : arrayList2) {
            int i6 = i5 + 1;
            if (i5 >= i2) {
                sb.append("      ... ");
                sb.append(arrayList2.size() - i2);
                sb.append(" more frames\n");
                return;
            }
            Long lF = f(l6Var3, 1);
            long jLongValue2 = lF != null ? lF.longValue() : 0L;
            String strK = k(l6Var3, 6);
            if (strK == null || (strJ = j(strK)) == null) {
                strJ = "<unknown>";
            }
            String str = strJ;
            sb.append("      #");
            sb.append(y.i.v(2, String.valueOf(i5)));
            sb.append(" pc ");
            sb.append(e(jLongValue2));
            sb.append("  ");
            sb.append(str);
            String strK2 = k(l6Var3, i3);
            if (strK2 == null || y.i.r(strK2)) {
                j2 = 0;
            } else {
                sb.append(" (");
                sb.append(a(strK2));
                Long lF2 = f(l6Var3, 5);
                long jLongValue3 = lF2 != null ? lF2.longValue() : 0L;
                j2 = 0;
                if (jLongValue3 != 0) {
                    sb.append('+');
                    sb.append(jLongValue3);
                }
                sb.append(')');
            }
            String strK3 = k(l6Var3, 8);
            if (strK3 != null) {
                if (y.i.r(strK3)) {
                    strK3 = null;
                }
                if (strK3 != null) {
                    sb.append(" [buildid ");
                    sb.append(strK3);
                    sb.append(']');
                }
            }
            sb.append('\n');
            if (arrayList != null) {
                Long lF3 = f(l6Var3, 2);
                long jLongValue4 = lF3 != null ? lF3.longValue() : j2;
                int size2 = arrayList.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        jLongValue = j2;
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i7);
                    i7++;
                    jLongValue = j2;
                    l6 l6Var4 = (l6) obj;
                    Long lF4 = f(l6Var4, 1);
                    if (lF4 != null) {
                        long jLongValue5 = lF4.longValue();
                        Long lF5 = f(l6Var4, 2);
                        if (lF5 != null) {
                            long jLongValue6 = lF5.longValue();
                            if (jLongValue4 >= jLongValue5 && jLongValue4 < jLongValue6) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    j2 = jLongValue;
                }
                l6 l6Var5 = (l6) obj;
                if (l6Var5 != null) {
                    String strK4 = k(l6Var5, 7);
                    String strJ2 = strK4 != null ? j(strK4) : null;
                    if (strJ2 == null) {
                        strJ2 = "";
                    }
                    StringBuilder sb2 = new StringBuilder();
                    Long lF6 = f(l6Var5, i3);
                    sb2.append((lF6 != null ? lF6.longValue() : jLongValue) != jLongValue ? 'r' : '-');
                    Long lF7 = f(l6Var5, 5);
                    sb2.append((lF7 != null ? lF7.longValue() : jLongValue) != jLongValue ? 'w' : '-');
                    Long lF8 = f(l6Var5, 6);
                    sb2.append((lF8 != null ? lF8.longValue() : jLongValue) != jLongValue ? 'x' : '-');
                    Long lF9 = f(l6Var5, 1);
                    long jLongValue7 = lF9 != null ? lF9.longValue() : jLongValue;
                    Long lF10 = f(l6Var5, 2);
                    long jLongValue8 = lF10 != null ? lF10.longValue() : jLongValue;
                    sb.append("           vma ");
                    sb.append(e(jLongValue7));
                    sb.append('-');
                    sb.append(e(jLongValue8));
                    sb.append(' ');
                    sb.append((CharSequence) sb2);
                    sb.append(' ');
                    if (y.i.r(strJ2)) {
                        strJ2 = "<anonymous>";
                    }
                    sb.append(strJ2);
                    sb.append("  fileOffset=0x");
                    Long lF11 = f(l6Var5, 3);
                    if (lF11 != null) {
                        jLongValue = lF11.longValue();
                    }
                    sb.append(Long.toHexString(jLongValue));
                    sb.append("  vmaLen=");
                    sb.append((jLongValue8 - jLongValue7) / ((long) 1024));
                    sb.append("kB");
                    sb.append("  absPc=");
                    sb.append(e(jLongValue4));
                    sb.append("  (one VMA fragment, not the module)\n");
                }
            }
            i5 = i6;
            i3 = 4;
        }
    }

    public static String j(String str) {
        return f349a.f(str, new o(19));
    }

    public static String k(l6 l6Var, int i2) {
        n6 n6VarD = d(l6Var, i2);
        m6 m6Var = n6VarD instanceof m6 ? (m6) n6VarD : null;
        if (m6Var != null) {
            return m6Var.f301a;
        }
        return null;
    }

    public static ArrayList l(l6 l6Var) {
        ArrayList arrayListB = b(l6Var, 16);
        ArrayList arrayList = new ArrayList();
        int size = arrayListB.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListB.get(i2);
            i2++;
            n6 n6Var = (n6) obj;
            l6 l6Var2 = null;
            l6 l6Var3 = n6Var instanceof l6 ? (l6) n6Var : null;
            if (l6Var3 != null) {
                if (d(l6Var3, 2) instanceof l6) {
                    n6 n6VarD = d(l6Var3, 2);
                    if (n6VarD instanceof l6) {
                        l6Var2 = (l6) n6VarD;
                    }
                } else if (k(l6Var3, 2) != null) {
                    l6Var2 = l6Var3;
                }
            }
            if (l6Var2 != null) {
                arrayList.add(l6Var2);
            }
        }
        return arrayList;
    }
}
