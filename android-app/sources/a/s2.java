package a;

import android.app.Instrumentation;
import android.os.Process;
import dev.crewcore.v3.GameHostActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s2 implements s.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GameHostActivity f433b;

    public /* synthetic */ s2(GameHostActivity gameHostActivity, int i2) {
        this.f432a = i2;
        this.f433b = gameHostActivity;
    }

    @Override // s.a
    public final Object a() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        int i2 = this.f432a;
        GameHostActivity gameHostActivity = this.f433b;
        switch (i2) {
            case 0:
                int i3 = GameHostActivity.D;
                Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("getInstrumentation", null);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                Object objInvoke = declaredMethod.invoke(gameHostActivity.f770d.a(), null);
                Instrumentation instrumentation = objInvoke instanceof Instrumentation ? (Instrumentation) objInvoke : null;
                if (instrumentation != null) {
                    return instrumentation;
                }
                throw new IllegalStateException("the platform instrumentation was unavailable");
            case 1:
                int i4 = GameHostActivity.D;
                return new x6(gameHostActivity).b();
            default:
                int i5 = GameHostActivity.D;
                n0.f305a.b(gameHostActivity.j(), "launch-screen:exit=user");
                gameHostActivity.finishAffinity();
                Process.killProcess(Process.myPid());
                return i.h.f1461a;
        }
    }
}
