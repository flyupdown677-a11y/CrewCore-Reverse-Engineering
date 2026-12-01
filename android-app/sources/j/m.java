package j;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends l {
    public static int K(Iterable iterable) {
        t.e.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
