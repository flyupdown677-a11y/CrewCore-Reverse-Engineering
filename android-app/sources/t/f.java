package t;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements Serializable {
    public final String toString() {
        k.f1548a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        e.d(string, "renderLambdaToString(...)");
        return string;
    }
}
