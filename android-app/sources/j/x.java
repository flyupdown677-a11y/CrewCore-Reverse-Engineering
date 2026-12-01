package j;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class x extends b.b {
    public static int D(int i2) {
        if (i2 < 0) {
            return i2;
        }
        if (i2 < 3) {
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) ((i2 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map E(i.c... cVarArr) {
        if (cVarArr.length <= 0) {
            return u.f1484a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(D(cVarArr.length));
        for (i.c cVar : cVarArr) {
            linkedHashMap.put(cVar.f1454a, cVar.f1455b);
        }
        return linkedHashMap;
    }

    public static Map F(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return u.f1484a;
        }
        if (size == 1) {
            i.c cVar = (i.c) arrayList.get(0);
            t.e.e(cVar, "pair");
            Map mapSingletonMap = Collections.singletonMap(cVar.f1454a, cVar.f1455b);
            t.e.d(mapSingletonMap, "singletonMap(...)");
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(D(arrayList.size()));
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            i.c cVar2 = (i.c) obj;
            linkedHashMap.put(cVar2.f1454a, cVar2.f1455b);
        }
        return linkedHashMap;
    }
}
