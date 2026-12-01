package a;

import android.app.Application;
import dev.crewcore.v3.GameHostActivity;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements s.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f331a;

    public /* synthetic */ o(int i2) {
        this.f331a = i2;
    }

    @Override // s.l
    public final Object c(Object obj) {
        Object dVar;
        switch (this.f331a) {
            case 0:
                String str = (String) obj;
                t.e.e(str, "it");
                return Boolean.valueOf(y.i.r(str));
            case 1:
                File file = (File) obj;
                t.e.e(file, "it");
                String absolutePath = file.getAbsolutePath();
                t.e.d(absolutePath, "getAbsolutePath(...)");
                return absolutePath;
            case 2:
                i.c cVar = (i.c) obj;
                int i2 = GameHostActivity.D;
                t.e.e(cVar, "it");
                return (CharSequence) cVar.f1454a;
            case 3:
                Class cls = (Class) obj;
                int i3 = GameHostActivity.D;
                t.e.e(cls, "it");
                return cls.getSuperclass();
            case 4:
                Class cls2 = (Class) obj;
                int i4 = GameHostActivity.D;
                t.e.e(cls2, "it");
                try {
                    dVar = cls2.getDeclaredField("mContentParentExplicitlySet");
                    break;
                } catch (Throwable th) {
                    dVar = new i.d(th);
                }
                if (dVar instanceof i.d) {
                    dVar = null;
                }
                return (Field) dVar;
            case 5:
                Application application = (Application) obj;
                int i5 = GameHostActivity.D;
                t.e.e(application, "it");
                application.onLowMemory();
                return i.h.f1461a;
            case 6:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case 7:
                y.d dVar2 = (y.d) obj;
                t.e.e(dVar2, "it");
                return dVar2.b();
            case 8:
                String str2 = (String) obj;
                t.e.e(str2, "it");
                return f3.f125e.b(str2);
            case 9:
                y.d dVar3 = (y.d) obj;
                t.e.e(dVar3, "it");
                return Boolean.valueOf(!y.i.k((CharSequence) ((j.a0) dVar3.a()).get(4), ':'));
            case 10:
                y.d dVar4 = (y.d) obj;
                t.e.e(dVar4, "it");
                return new d3((String) ((j.a0) dVar4.a()).get(1), (String) ((j.a0) dVar4.a()).get(2), (String) ((j.a0) dVar4.a()).get(3));
            case 11:
                Throwable th2 = (Throwable) obj;
                t.e.e(th2, "it");
                StackTraceElement[] stackTrace = th2.getStackTrace();
                t.e.d(stackTrace, "getStackTrace(...)");
                return stackTrace.length == 0 ? x.b.f1558a : new j.j(0, stackTrace);
            case 12:
                f.c cVar2 = (f.c) obj;
                t.e.e(cVar2, "it");
                return cVar2.f849a + ":" + cVar2.f850b;
            case 13:
                return String.valueOf(new File((String) obj).length());
            case 14:
                Byte b3 = (Byte) obj;
                b3.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b3}, 1));
            case 15:
                Byte b4 = (Byte) obj;
                b4.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b4}, 1));
            case 16:
                Map.Entry entry = (Map.Entry) obj;
                t.e.e(entry, "it");
                return entry.getKey() + " x" + entry.getValue();
            case 17:
                Byte b5 = (Byte) obj;
                b5.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b5}, 1));
            case 18:
                Byte b6 = (Byte) obj;
                b6.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b6}, 1));
            case 19:
                y.d dVar5 = (y.d) obj;
                t.e.e(dVar5, "match");
                String strB = dVar5.b();
                int iT = y.i.t(strB, '/');
                if (iT < 0 || iT >= strB.length() - 1) {
                    return "<path>";
                }
                String strSubstring = strB.substring(iT + 1);
                t.e.d(strSubstring, "substring(...)");
                return "<path>/".concat(strSubstring);
            case 20:
                y.d dVar6 = (y.d) obj;
                t.e.e(dVar6, "match");
                String strB2 = dVar6.b();
                int iT2 = y.i.t(strB2, '/');
                if (iT2 < 0 || iT2 >= strB2.length() - 1) {
                    return "<path>";
                }
                String strSubstring2 = strB2.substring(iT2 + 1);
                t.e.d(strSubstring2, "substring(...)");
                return "<path>/".concat(strSubstring2);
            case 21:
                Byte b7 = (Byte) obj;
                b7.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b7}, 1));
            case 22:
                Byte b8 = (Byte) obj;
                b8.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b8}, 1));
            default:
                Byte b9 = (Byte) obj;
                b9.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b9}, 1));
        }
    }
}
