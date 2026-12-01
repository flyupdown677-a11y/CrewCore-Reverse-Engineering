package t;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static List a(Object obj) {
        if ((obj instanceof u.a) && !(obj instanceof u.b)) {
            ClassCastException classCastException = new ClassCastException(obj.getClass().getName().concat(" cannot be cast to kotlin.collections.MutableList"));
            e.f(classCastException, m.class.getName());
            throw classCastException;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e2) {
            e.f(e2, m.class.getName());
            throw e2;
        }
    }
}
