package x;

import j.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends g {
    public static int D(p.h hVar) {
        d dVar = new d(hVar);
        int i2 = 0;
        while (dVar.hasNext()) {
            dVar.next();
            i2++;
            if (i2 < 0) {
                throw new ArithmeticException("Count overflow has happened.");
            }
        }
        return i2;
    }

    public static Object E(p.h hVar) {
        d dVar = new d(hVar);
        if (!dVar.hasNext()) {
            return null;
        }
        Object next = dVar.next();
        while (dVar.hasNext()) {
            next = dVar.next();
        }
        return next;
    }

    public static List F(e eVar) {
        Iterator it = eVar.iterator();
        if (!it.hasNext()) {
            return t.f1483a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return b.b.q(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
