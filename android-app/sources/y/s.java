package y;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class s extends t.f implements s.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1592b;

    public /* synthetic */ s(int i2, Object obj) {
        this.f1591a = i2;
        this.f1592b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2 A[LOOP:0: B:25:0x0070->B:36:0x00a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:62:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e3 A[SYNTHETIC] */
    @Override // s.p
    public final Object b(Object obj, Object obj2) {
        int i2;
        Object next;
        i.c cVar;
        Object next2;
        String str;
        String str2;
        switch (this.f1591a) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue = ((Number) obj2).intValue();
                t.e.e(charSequence, "$this$$receiver");
                int iQ = i.q(charSequence, (char[]) this.f1592b, iIntValue, false);
                if (iQ < 0) {
                    return null;
                }
                return new i.c(Integer.valueOf(iQ), 1);
            default:
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                t.e.e(charSequence2, "$this$$receiver");
                List list = (List) this.f1592b;
                if (list.size() == 1) {
                    int size = list.size();
                    if (size == 0) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    if (size != 1) {
                        throw new IllegalArgumentException("List has more than one element.");
                    }
                    String str3 = (String) list.get(0);
                    int iP = i.p(charSequence2, str3, iIntValue2, false, 4);
                    if (iP < 0) {
                        cVar = null;
                    } else {
                        cVar = new i.c(Integer.valueOf(iP), str3);
                    }
                } else {
                    if (iIntValue2 < 0) {
                        iIntValue2 = 0;
                    }
                    boolean z = charSequence2 instanceof String;
                    int i3 = new v.c(iIntValue2, charSequence2.length(), 1).f1550b;
                    if (z) {
                        if (iIntValue2 > i3) {
                            cVar = null;
                        } else {
                            int i4 = iIntValue2;
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str2 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str = (String) next2;
                                    if (str != null) {
                                        cVar = new i.c(Integer.valueOf(i4), str);
                                    } else if (i4 != i3) {
                                        i4++;
                                    } else {
                                        cVar = null;
                                    }
                                } while (!r.f(0, i4, str2.length(), str2, (String) charSequence2, false));
                                str = (String) next2;
                                if (str != null) {
                                    cVar = new i.c(Integer.valueOf(i4), str);
                                } else if (i4 != i3) {
                                    i4++;
                                } else {
                                    cVar = null;
                                }
                            }
                        }
                    } else if (iIntValue2 > i3) {
                        cVar = null;
                    } else {
                        int i5 = iIntValue2;
                        while (true) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    int i6 = i3;
                                    String str4 = (String) next;
                                    i2 = i6;
                                    if (!i.x(str4, 0, charSequence2, i5, str4.length(), false)) {
                                        i3 = i2;
                                    }
                                } else {
                                    i2 = i3;
                                    next = null;
                                }
                            }
                            String str5 = (String) next;
                            if (str5 != null) {
                                cVar = new i.c(Integer.valueOf(i5), str5);
                            } else if (i5 != i2) {
                                i5++;
                                i3 = i2;
                            } else {
                                cVar = null;
                            }
                        }
                    }
                }
                if (cVar != null) {
                    return new i.c(cVar.f1454a, Integer.valueOf(((String) cVar.f1455b).length()));
                }
                return null;
        }
    }
}
