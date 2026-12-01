package j;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends b.b {
    public static v.c D(Collection collection) {
        return new v.c(0, collection.size() - 1, 1);
    }

    public static final int E(List list) {
        t.e.e(list, "<this>");
        return list.size() - 1;
    }

    public static List F(Object... objArr) {
        if (objArr.length <= 0) {
            return t.f1483a;
        }
        List listAsList = Arrays.asList(objArr);
        t.e.d(listAsList, "asList(...)");
        return listAsList;
    }

    public static ArrayList G(Object... objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static List H(Object obj) {
        return obj != null ? b.b.q(obj) : t.f1483a;
    }

    public static final List I(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : b.b.q(list.get(0));
        }
        return t.f1483a;
    }

    public static void J() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
