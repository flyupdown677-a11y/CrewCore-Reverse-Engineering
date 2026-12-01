package a;

/* JADX INFO: loaded from: classes.dex */
public abstract class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y.g f120a = new y.g("(?:/[A-Za-z0-9._~%@+=-]+){2,}/?");

    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    public static String a(Throwable th) {
        String strE;
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (th != null && i2 <= 4) {
            sb.append(i2 == 0 ? "\n    type     : " : "\n    caused-by: ");
            sb.append(th.getClass().getName());
            String message = th.getMessage();
            if (message == null || (string = y.i.L(message).toString()) == null) {
                strE = null;
            } else {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string == null) {
                    strE = null;
                } else {
                    strE = f120a.e(string, "<path>");
                    if (strE.length() > 300) {
                        strE = y.i.K(300, strE).concat("...(truncated)");
                    }
                }
            }
            if (strE != null) {
                sb.append("\n    message  : ");
                sb.append(strE);
            }
            StackTraceElement[] stackTrace = th.getStackTrace();
            t.e.d(stackTrace, "getStackTrace(...)");
            for (StackTraceElement stackTraceElement : j.i.J(8, stackTrace)) {
                sb.append("\n    at       : ");
                sb.append(stackTraceElement.getClassName());
                sb.append('.');
                sb.append(stackTraceElement.getMethodName());
                if (stackTraceElement.getLineNumber() > 0) {
                    sb.append(':');
                    sb.append(stackTraceElement.getLineNumber());
                }
            }
            Throwable cause = th.getCause();
            th = cause == th ? null : cause;
            i2++;
        }
        String string2 = sb.toString();
        t.e.d(string2, "toString(...)");
        return string2;
    }
}
