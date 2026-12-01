package h;

import java.time.LocalDate;
import java.time.MonthDay;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f1025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile c2 f1026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i.f f1027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i.f f1028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i.f f1029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i.f f1030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i.f f1031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i.f f1032h;

    static {
        c2 c2Var = c2.f1001b;
        MonthDay monthDayOf = MonthDay.of(10, 15);
        t.e.d(monthDayOf, "of(...)");
        MonthDay monthDayOf2 = MonthDay.of(11, 9);
        t.e.d(monthDayOf2, "of(...)");
        d2 d2Var = new d2(c2Var, monthDayOf, monthDayOf2);
        c2 c2Var2 = c2.f1002c;
        MonthDay monthDayOf3 = MonthDay.of(12, 1);
        t.e.d(monthDayOf3, "of(...)");
        MonthDay monthDayOf4 = MonthDay.of(12, 26);
        t.e.d(monthDayOf4, "of(...)");
        d2 d2Var2 = new d2(c2Var2, monthDayOf3, monthDayOf4);
        c2 c2Var3 = c2.f1003d;
        MonthDay monthDayOf5 = MonthDay.of(12, 26);
        t.e.d(monthDayOf5, "of(...)");
        MonthDay monthDayOf6 = MonthDay.of(1, 3);
        t.e.d(monthDayOf6, "of(...)");
        f1025a = j.l.F(d2Var, d2Var2, new d2(c2Var3, monthDayOf5, monthDayOf6));
        f1026b = c2.f1000a;
        f1027c = new i.f(new a.i1(10));
        f1028d = new i.f(new a.i1(11));
        f1029e = new i.f(new a.i1(12));
        f1030f = new i.f(new a.i1(13));
        f1031g = new i.f(new a.i1(14));
        f1032h = new i.f(new a.i1(15));
    }

    public static int a(int i2) {
        Map map;
        int iOrdinal = f1026b.ordinal();
        if (iOrdinal == 0) {
            map = j.u.f1484a;
        } else if (iOrdinal == 1) {
            map = (Map) f1027c.a();
        } else if (iOrdinal == 2) {
            map = (Map) f1028d.a();
        } else {
            if (iOrdinal != 3) {
                throw new i.b();
            }
            map = (Map) f1029e.a();
        }
        Integer num = (Integer) map.get(Integer.valueOf(i2));
        return num != null ? num.intValue() : i2;
    }

    public static boolean b(LocalDate localDate) {
        Object next;
        MonthDay monthDayFrom = MonthDay.from(localDate);
        Iterator it = f1025a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            d2 d2Var = (d2) next;
            t.e.b(monthDayFrom);
            MonthDay monthDay = d2Var.f1017b;
            MonthDay monthDay2 = d2Var.f1018c;
            int iCompareTo = monthDay.compareTo(monthDay2);
            int iCompareTo2 = monthDayFrom.compareTo(monthDay);
            if (iCompareTo < 0) {
                if (iCompareTo2 >= 0 && monthDayFrom.compareTo(monthDay2) < 0) {
                    break;
                }
            } else if (iCompareTo2 >= 0 || monthDayFrom.compareTo(monthDay2) < 0) {
                break;
            }
        }
        d2 d2Var2 = (d2) next;
        c2 c2Var = d2Var2 != null ? d2Var2.f1016a : c2.f1000a;
        if (c2Var == f1026b) {
            return false;
        }
        f1026b = c2Var;
        return true;
    }

    public static int c(int i2) {
        Map map;
        int iOrdinal = f1026b.ordinal();
        if (iOrdinal == 0) {
            map = j.u.f1484a;
        } else if (iOrdinal == 1) {
            map = (Map) f1030f.a();
        } else if (iOrdinal == 2) {
            map = (Map) f1031g.a();
        } else {
            if (iOrdinal != 3) {
                throw new i.b();
            }
            map = (Map) f1032h.a();
        }
        Integer num = (Integer) map.get(Integer.valueOf(i2));
        return num != null ? num.intValue() : i2;
    }
}
