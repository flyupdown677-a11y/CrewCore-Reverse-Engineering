package n;

import java.lang.reflect.Method;
import t.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f1507a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        e.b(methods);
        int length = methods.length;
        int i2 = 0;
        while (true) {
            method = null;
            if (i2 >= length) {
                break;
            }
            Method method2 = methods[i2];
            if (e.a(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                e.d(parameterTypes, "getParameterTypes(...)");
                if (e.a(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i2++;
        }
        f1507a = method;
        int length2 = methods.length;
        for (int i3 = 0; i3 < length2 && !e.a(methods[i3].getName(), "getSuppressed"); i3++) {
        }
    }
}
