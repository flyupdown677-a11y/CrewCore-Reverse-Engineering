package dev.crewcore.v3;

import a.f2;
import a.h3;
import a.i1;
import a.i2;
import a.i4;
import a.i6;
import a.j;
import a.j2;
import a.j3;
import a.j4;
import a.k2;
import a.l1;
import a.l2;
import a.m2;
import a.n0;
import a.n1;
import a.n4;
import a.o;
import a.o1;
import a.o2;
import a.o4;
import a.p4;
import a.r2;
import a.s2;
import a.s4;
import a.t2;
import a.t4;
import a.u4;
import a.v0;
import a.w4;
import a.x4;
import a.x6;
import a.y4;
import a.z;
import a.z2;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.app.Instrumentation;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.GameHostActivity;
import h.a1;
import h.b1;
import h.e2;
import h.g0;
import h.v1;
import h.z0;
import i.c;
import i.d;
import i.f;
import i.h;
import j.i;
import j.k;
import j.m;
import j.t;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import s.l;
import t.e;
import y.g;

/* JADX INFO: loaded from: classes.dex */
public final class GameHostActivity extends Activity {
    public static final /* synthetic */ int D = 0;
    public long A;
    public int B;
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f768b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h3 f774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n4 f775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public x4 f776j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f778m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public j2 f779n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile boolean f780o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f781p;
    public View q;
    public int r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f782s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Configuration f783t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f784u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f786w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public z2 f787x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public z2 f788y;
    public boolean z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f769c = "com.innersloth.spacemafia";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f770d = new f(new i1(this));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f771e = new f(new s2(this, 0));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f772f = new f(new s2(this, 1));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Set f777k = Collections.synchronizedSet(new LinkedHashSet());
    public final ConcurrentHashMap l = new ConcurrentHashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f785v = -1;

    public GameHostActivity() {
        z2 z2Var = z2.f627a;
        this.f787x = z2Var;
        this.f788y = z2Var;
    }

    public static void a(GameHostActivity gameHostActivity, GameHostActivity gameHostActivity2) {
        if (gameHostActivity.e()) {
            return;
        }
        super.onBackPressed();
    }

    public static Object g(GameHostActivity gameHostActivity) {
        for (Class<?> superclass = gameHostActivity.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField("mToken");
                e.d(declaredField, "getDeclaredField(...)");
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField.get(gameHostActivity);
            } catch (NoSuchFieldException unused) {
            }
        }
        throw new IllegalStateException("field mToken was not found");
    }

    public final void b(Activity activity, ActivityInfo activityInfo) {
        Object dVar;
        int themeResource = activityInfo.getThemeResource();
        if (themeResource == 0) {
            return;
        }
        try {
            activity.setTheme(themeResource);
            dVar = h.f1461a;
        } catch (Throwable th) {
            dVar = new d(th);
        }
        Throwable thA = i.e.a(dVar);
        if (thA != null) {
            n0.f305a.b(j(), "attach:theme:failed:".concat(thA.getClass().getSimpleName()));
        }
    }

    public final void c(Activity activity) {
        Object dVar;
        WindowManager.LayoutParams attributes;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                getWindow().setDecorFitsSystemWindows(false);
                WindowInsetsController insetsController = getWindow().getInsetsController();
                if (insetsController != null) {
                    insetsController.hide(WindowInsets.Type.systemBars());
                    insetsController.setSystemBarsBehavior(2);
                }
            } else {
                getWindow().getDecorView().setSystemUiVisibility(5894);
            }
            Window window = activity.getWindow();
            int i2 = ((window == null || (attributes = window.getAttributes()) == null) ? 0 : attributes.flags) & 2098304;
            if (i2 != 0) {
                getWindow().addFlags(i2);
            }
            dVar = h.f1461a;
        } catch (Throwable th) {
            dVar = new d(th);
        }
        Throwable thA = i.e.a(dVar);
        if (thA != null) {
            n0.f305a.b(j(), "window:decoration:failed:".concat(thA.getClass().getSimpleName()));
        }
    }

    public final void d(Activity activity, k2 k2Var, ActivityInfo activityInfo, Intent intent) throws IllegalAccessException, InvocationTargetException {
        Method[] declaredMethods = Activity.class.getDeclaredMethods();
        e.d(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList();
        for (Method method : declaredMethods) {
            if (e.a(method.getName(), "attach")) {
                arrayList.add(method);
            }
        }
        List listW = k.W(arrayList, new l2(1));
        if (listW.isEmpty()) {
            throw new IllegalStateException("Activity.attach is not visible to reflection");
        }
        Method method2 = (Method) k.Q(listW);
        e.b(method2);
        Class<?>[] parameterTypes = method2.getParameterTypes();
        e.d(parameterTypes, "getParameterTypes(...)");
        ArrayList arrayList2 = new ArrayList(parameterTypes.length);
        boolean z = false;
        for (Class<?> cls : parameterTypes) {
            String name = cls.getName();
            Object objG = null;
            switch (name.hashCode()) {
                case -2019115480:
                    if (name.equals("android.os.IBinder") && !z) {
                        objG = g(this);
                        z = true;
                    }
                    break;
                case -1503993957:
                    if (name.equals("android.content.Context")) {
                        objG = k2Var;
                    }
                    break;
                case -1165789339:
                    if (name.equals("android.app.ActivityThread")) {
                        objG = this.f770d.a();
                    }
                    break;
                case -1124425936:
                    if (name.equals("android.content.Intent")) {
                        objG = intent;
                    }
                    break;
                case -1062240117:
                    if (name.equals("java.lang.CharSequence")) {
                        objG = "Among Us";
                    }
                    break;
                case -880360069:
                    name.equals("android.app.Activity");
                    break;
                case -798756076:
                    if (name.equals("android.content.res.Configuration")) {
                        objG = getResources().getConfiguration();
                    }
                    break;
                case -423031934:
                    if (name.equals("android.app.Instrumentation")) {
                        objG = i();
                    }
                    break;
                case -196950310:
                    if (name.equals("android.content.pm.ActivityInfo")) {
                        objG = activityInfo;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        objG = 0;
                    }
                    break;
                case 735120228:
                    if (name.equals("android.app.Application") && (objG = this.f779n) == null) {
                        objG = getApplication();
                    }
                    break;
                case 952606330:
                    if (name.equals("android.view.Window")) {
                        objG = getWindow();
                    }
                    break;
            }
            arrayList2.add(objG);
        }
        Object[] array = arrayList2.toArray(new Object[0]);
        if (!method2.isAccessible()) {
            method2.setAccessible(true);
        }
        method2.invoke(activity, Arrays.copyOf(array, array.length));
        b(activity, activityInfo);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        Object dVar;
        e.e(motionEvent, "ev");
        if (super.dispatchGenericMotionEvent(motionEvent)) {
            return true;
        }
        Activity activity = this.f767a;
        if (activity == null) {
            return false;
        }
        try {
            r("game:motion:first:source=" + motionEvent.getSource());
            dVar = Boolean.valueOf(activity.onGenericMotionEvent(motionEvent));
        } catch (Throwable th) {
            dVar = new d(th);
        }
        Throwable thA = i.e.a(dVar);
        if (thA != null) {
            Log.w("CrewCore.GameHost", "game generic motion forwarding failed", thA);
            p("game:motion:failed:".concat(thA.getClass().getSimpleName()));
            dVar = Boolean.FALSE;
        }
        return ((Boolean) dVar).booleanValue();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Object dVar;
        e.e(keyEvent, "event");
        Activity activity = this.f767a;
        if (activity != null) {
            try {
                if (activity.dispatchKeyEvent(keyEvent)) {
                    return true;
                }
                dVar = h.f1461a;
            } catch (Throwable th) {
                dVar = new d(th);
            }
            Throwable thA = i.e.a(dVar);
            if (thA != null) {
                Log.w("CrewCore.GameHost", "game key forwarding failed", thA);
                p("game:key:failed:".concat(thA.getClass().getSimpleName()));
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object dVar;
        Activity activity;
        int i2;
        e.e(motionEvent, "ev");
        if (motionEvent.getActionMasked() == 1 && (activity = this.f767a) != null && (i2 = this.C) < 8) {
            this.C = i2 + 1;
            r("window:at=tap:".concat(n1.e(this, activity, this.q)));
            try {
                getWindow().getDecorView().postDelayed(new r2(this, 1), 250L);
            } catch (Throwable unused) {
            }
        }
        Activity activity2 = this.f767a;
        if (activity2 != null) {
            try {
                if (activity2.dispatchTouchEvent(motionEvent)) {
                    return true;
                }
                dVar = h.f1461a;
            } catch (Throwable th) {
                dVar = new d(th);
            }
            Throwable thA = i.e.a(dVar);
            if (thA != null) {
                Log.w("CrewCore.GameHost", "game touch forwarding failed", thA);
                p("game:touch:failed:".concat(thA.getClass().getSimpleName()));
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final boolean e() {
        Object dVar;
        Activity activity = this.f767a;
        if (activity == null) {
            return false;
        }
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            KeyEvent keyEvent = new KeyEvent(jUptimeMillis, jUptimeMillis, 0, 4, 0);
            boolean zDispatchKeyEvent = activity.dispatchKeyEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 1, 4, 0)) | activity.dispatchKeyEvent(keyEvent);
            r("game:back:route=".concat(zDispatchKeyEvent ? "key" : "unhandled"));
            dVar = Boolean.valueOf(zDispatchKeyEvent);
        } catch (Throwable th) {
            dVar = new d(th);
        }
        Throwable thA = i.e.a(dVar);
        if (thA != null) {
            Log.w("CrewCore.GameHost", "game back forwarding failed", thA);
            p("game:back:failed:".concat(thA.getClass().getSimpleName()));
            dVar = Boolean.FALSE;
        }
        return ((Boolean) dVar).booleanValue();
    }

    public final int f(int i2) {
        return (int) TypedValue.applyDimension(1, i2, getResources().getDisplayMetrics());
    }

    public final void h(String str, l lVar) {
        Object dVar;
        j2 j2Var = this.f779n;
        if (j2Var == null) {
            return;
        }
        try {
            lVar.c(j2Var);
            dVar = h.f1461a;
        } catch (Throwable th) {
            dVar = new d(th);
        }
        Throwable thA = i.e.a(dVar);
        if (thA != null) {
            Log.e("CrewCore.GameHost", "game Application " + str + " forwarding failed", thA);
            p("game:app:" + str + ":failed:" + thA.getClass().getSimpleName());
        }
    }

    public final Instrumentation i() {
        return (Instrumentation) this.f771e.a();
    }

    public final File j() {
        return (File) this.f772f.a();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:112:0x0314  */
    /* JADX WARN: Code duplicated, block: B:114:0x0326  */
    /* JADX WARN: Code duplicated, block: B:115:0x032a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0330  */
    /* JADX WARN: Code duplicated, block: B:120:0x0365  */
    /* JADX WARN: Code duplicated, block: B:121:0x0367 A[Catch: all -> 0x037e, TryCatch #19 {all -> 0x037e, blocks: (B:118:0x0334, B:122:0x036b, B:125:0x0371, B:121:0x0367), top: B:268:0x0334 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x036f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0371 A[Catch: all -> 0x037e, TRY_LEAVE, TryCatch #19 {all -> 0x037e, blocks: (B:118:0x0334, B:122:0x036b, B:125:0x0371, B:121:0x0367), top: B:268:0x0334 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0388  */
    /* JADX WARN: Code duplicated, block: B:134:0x0393  */
    /* JADX WARN: Code duplicated, block: B:141:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:148:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:163:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:166:0x0404 A[Catch: all -> 0x0402, TRY_LEAVE, TryCatch #2 {all -> 0x0402, blocks: (B:161:0x03ef, B:166:0x0404), top: B:237:0x03ef }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0431  */
    /* JADX WARN: Code duplicated, block: B:176:0x0440  */
    /* JADX WARN: Code duplicated, block: B:177:0x044d  */
    /* JADX WARN: Code duplicated, block: B:178:0x045c  */
    /* JADX WARN: Code duplicated, block: B:186:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:189:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:192:0x04b9 A[Catch: all -> 0x04b7, TRY_LEAVE, TryCatch #16 {all -> 0x04b7, blocks: (B:187:0x04ae, B:192:0x04b9, B:195:0x04c7, B:201:0x04eb, B:202:0x04ee, B:194:0x04c4, B:199:0x04e9), top: B:263:0x04ae, inners: #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:211:0x0524  */
    /* JADX WARN: Code duplicated, block: B:214:0x055c  */
    /* JADX WARN: Code duplicated, block: B:235:0x041a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x03ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x03da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0397 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0334 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0272  */
    /* JADX WARN: Code duplicated, block: B:86:0x0273  */
    /* JADX WARN: Code duplicated, block: B:88:0x0276 A[Catch: Exception -> 0x0280, TryCatch #10 {Exception -> 0x0280, blocks: (B:83:0x0266, B:88:0x0276, B:92:0x0282), top: B:253:0x0266 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0282 A[Catch: Exception -> 0x0280, TRY_LEAVE, TryCatch #10 {Exception -> 0x0280, blocks: (B:83:0x0266, B:88:0x0276, B:92:0x0282), top: B:253:0x0266 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x02e7  */
    /* JADX WARN: Instruction removed from duplicated block: B:211:0x0524, please report this as an issue */
    public final void k(File file, m2 m2Var, i2 i2Var, ClassLoader classLoader, Resources resources) throws IllegalAccessException {
        List listQ;
        h hVar;
        boolean z;
        c cVar;
        c cVar2;
        Activity activity;
        String str;
        String str2;
        Window window;
        int i2;
        Object dVar;
        Object dVar2;
        Throwable thA;
        String strConcat;
        Field field;
        Object dVar3;
        Throwable thA2;
        Field field2;
        Object dVar4;
        Throwable thA3;
        Object dVar5;
        Throwable thA4;
        Object dVar6;
        Throwable thA5;
        p.f fVar;
        Object next;
        Field field3;
        Object objValueOf;
        Object dVar7;
        Throwable thA6;
        Object dVar8;
        Object dVar9;
        Throwable thA7;
        FragmentManager fragmentManager;
        PrintWriter printWriter;
        String strConcat2;
        String strConcat3;
        ActivityInfo activityInfo;
        n0 n0Var;
        Activity activityNewActivity;
        String strConcat4;
        String str3;
        h hVar2 = h.f1461a;
        if (isFinishing() || isDestroyed()) {
            n0.f305a.b(file, "host:abandoned-before-attach");
            return;
        }
        if (this.f767a != null) {
            n0.f305a.b(file, "host:already-hosted-in-this-activity");
            return;
        }
        k2 k2Var = new k2(this, i2Var, classLoader, resources);
        j2 j2Var = new j2(k2Var);
        k2Var.f259e = j2Var;
        this.f779n = j2Var;
        j3 j3Var = j3.f236a;
        g gVar = i6.f223a;
        String str4 = (String) x6.f589b.a();
        String[] strArr = Build.SUPPORTED_ABIS;
        e.d(strArr, "SUPPORTED_ABIS");
        List listK = i.K(strArr);
        e.e(str4, "processAbi");
        String str5 = (String) k.R(listK);
        int i3 = 0;
        int i4 = 1;
        if ((str5 == null ? false : !str5.equals(str4)) && new File(getFilesDir(), "debug-force-ad-init").exists()) {
            new Thread(new o1(file, classLoader, j2Var, i4), "crewcore-ad-test").start();
        }
        ApplicationInfo applicationInfo = i2Var.f212d;
        Class<?>[] clsArr = null;
        try {
            PackageManager packageManager = m2Var.f296a.getPackageManager();
            ProviderInfo[] providerInfoArr = (Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(applicationInfo.packageName, PackageManager.PackageInfoFlags.of(136)) : packageManager.getPackageInfo(applicationInfo.packageName, 136)).providers;
            List listK2 = providerInfoArr != null ? i.K(providerInfoArr) : null;
            if (listK2 == null) {
                listK2 = t.f1483a;
            }
            if (listK2.isEmpty()) {
                listQ = b.b.q("providers:none-declared");
            } else {
                List<ProviderInfo> listW = k.W(listK2, new l2(i3));
                ArrayList arrayList = new ArrayList(m.K(listW));
                for (ProviderInfo providerInfo : listW) {
                    try {
                        Object objNewInstance = classLoader.loadClass(providerInfo.name).getDeclaredConstructor(clsArr).newInstance(clsArr);
                        e.c(objNewInstance, "null cannot be cast to non-null type android.content.ContentProvider");
                        ((ContentProvider) objNewInstance).attachInfo(k2Var, providerInfo);
                        str3 = "provider:ok:" + providerInfo.name;
                    } catch (Throwable th) {
                        str3 = "provider:failed:" + providerInfo.name + ":" + th.getClass().getSimpleName() + f2.a(th);
                    }
                    arrayList.add(str3);
                    clsArr = null;
                }
                listQ = arrayList;
            }
        } catch (Exception e2) {
            listQ = b.b.q("providers:query-failed:".concat(e2.getClass().getSimpleName()));
        }
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            n0.f305a.b(file, (String) it.next());
        }
        String str6 = this.f769c;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str6, "com.innersloth.spacemafia.EosUnityPlayerActivity"));
        intent.addFlags(268435456);
        try {
            ComponentName componentName = new ComponentName(this.f769c, "com.innersloth.spacemafia.EosUnityPlayerActivity");
            if (Build.VERSION.SDK_INT >= 33) {
                activityInfo = getPackageManager().getActivityInfo(componentName, PackageManager.ComponentInfoFlags.of(128L));
                e.b(activityInfo);
            } else {
                activityInfo = getPackageManager().getActivityInfo(componentName, 128);
                e.b(activityInfo);
            }
            ActivityInfo activityInfo2 = activityInfo;
            try {
                Class<?> clsLoadClass = classLoader.loadClass("com.innersloth.spacemafia.EosUnityPlayerActivity");
                Instrumentation instrumentationI = i();
                Object objG = g(this);
                hVar = hVar2;
                try {
                    IBinder iBinder = objG instanceof IBinder ? (IBinder) objG : null;
                    Application application = this.f779n;
                    if (application == null) {
                        application = getApplication();
                    }
                    z = true;
                    try {
                        Activity activityNewActivity2 = instrumentationI.newActivity(clsLoadClass, k2Var, iBinder, application, intent, activityInfo2, "Among Us", null, null, null);
                        n0 n0Var2 = n0.f305a;
                        File fileJ = j();
                        e.b(activityNewActivity2);
                        try {
                            Field declaredField = Activity.class.getDeclaredField("mMainThread");
                            declaredField.setAccessible(true);
                            declaredField.set(activityNewActivity2, this.f770d.a());
                            strConcat4 = "mainthread-ok";
                        } catch (Throwable th2) {
                            Log.w("CrewCore.GameHost", "the hosted activity has no ActivityThread; startActivity will not work", th2);
                            strConcat4 = "mainthread-failed:".concat(th2.getClass().getSimpleName());
                        }
                        n0Var2.b(fileJ, "attach:public:" + strConcat4);
                        b(activityNewActivity2, activityInfo2);
                        cVar2 = new c(activityNewActivity2, null);
                    } catch (Throwable th3) {
                        th = th3;
                        Log.w("CrewCore.GameHost", "the public newActivity overload did not attach the game", th);
                        n0Var = n0.f305a;
                        n0Var.b(j(), "attach:public-failed:".concat(th.getClass().getSimpleName()));
                        try {
                            activityNewActivity = i().newActivity(classLoader, "com.innersloth.spacemafia.EosUnityPlayerActivity", intent);
                            if (activityNewActivity != null) {
                                activityNewActivity = null;
                            }
                            if (activityNewActivity == null) {
                                cVar = new c(null, "the activity class was not found in the game dex");
                                cVar2 = cVar;
                            } else {
                                d(activityNewActivity, k2Var, activityInfo2, intent);
                                n0Var.b(j(), "attach:reflective");
                                cVar2 = new c(activityNewActivity, null);
                            }
                        } catch (Exception e3) {
                            Log.e("CrewCore.GameHost", "attaching the game activity failed", e3);
                            cVar = new c(null, e3.getClass().getSimpleName() + ": " + e3.getMessage());
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    z = true;
                    Log.w("CrewCore.GameHost", "the public newActivity overload did not attach the game", th);
                    n0Var = n0.f305a;
                    n0Var.b(j(), "attach:public-failed:".concat(th.getClass().getSimpleName()));
                    activityNewActivity = i().newActivity(classLoader, "com.innersloth.spacemafia.EosUnityPlayerActivity", intent);
                    if (activityNewActivity != null) {
                        activityNewActivity = null;
                    }
                    if (activityNewActivity == null) {
                        cVar = new c(null, "the activity class was not found in the game dex");
                        cVar2 = cVar;
                    } else {
                        d(activityNewActivity, k2Var, activityInfo2, intent);
                        n0Var.b(j(), "attach:reflective");
                        cVar2 = new c(activityNewActivity, null);
                    }
                    activity = (Activity) cVar2.f1454a;
                    str = (String) cVar2.f1455b;
                    str2 = "";
                    if (activity == null) {
                        n0 n0Var3 = n0.f305a;
                        if (str != null) {
                            strConcat2 = "";
                        } else {
                            strConcat2 = "";
                        }
                        n0Var3.b(file, "attach:failed".concat(strConcat2));
                        if (str != null) {
                            str2 = strConcat3;
                        }
                        n(R.string.fatal_attach_title, R.string.fatal_advice_reopen, "attach failed".concat(str2));
                        return;
                    }
                    n0 n0Var4 = n0.f305a;
                    n0Var4.b(file, "attach:ok");
                    window = getWindow();
                    i2 = 3;
                    if (window == null) {
                        strConcat = "no-host-window";
                    } else if (activity.getWindow() == window) {
                        strConcat = "already-shared";
                    } else {
                        try {
                            fVar = new p.f(new x.c(new p.h(new p.h(new x.h(window.getClass()), new o(i2)), new o(4), 4), false, x.j.f1567a));
                            if (fVar.hasNext()) {
                                next = fVar.next();
                            } else {
                                next = null;
                            }
                            field3 = (Field) next;
                            if (field3 == null) {
                                objValueOf = null;
                            } else {
                                field3.setAccessible(z);
                                objValueOf = Boolean.valueOf(field3.getBoolean(window));
                            }
                            dVar = objValueOf;
                        } catch (Throwable th5) {
                            dVar = new d(th5);
                        }
                        if (dVar instanceof d) {
                            dVar = null;
                        }
                        if (e.a((Boolean) dVar, Boolean.TRUE)) {
                            strConcat = "refused:content-already-set";
                        } else {
                            try {
                                dVar2 = Activity.class.getDeclaredField("mWindow");
                            } catch (Throwable th6) {
                                dVar2 = new d(th6);
                            }
                            thA = i.e.a(dVar2);
                            if (thA == null) {
                                field = (Field) dVar2;
                                try {
                                    dVar3 = Activity.class.getDeclaredField("mWindowManager");
                                } catch (Throwable th7) {
                                    dVar3 = new d(th7);
                                }
                                thA2 = i.e.a(dVar3);
                                if (thA2 == null) {
                                    field2 = (Field) dVar3;
                                    try {
                                        field.setAccessible(z);
                                        dVar4 = field.get(activity);
                                    } catch (Throwable th8) {
                                        dVar4 = new d(th8);
                                    }
                                    thA3 = i.e.a(dVar4);
                                    if (thA3 == null) {
                                        try {
                                            field2.setAccessible(z);
                                            dVar5 = field2.get(activity);
                                        } catch (Throwable th9) {
                                            dVar5 = new d(th9);
                                        }
                                        thA4 = i.e.a(dVar5);
                                        if (thA4 == null) {
                                            try {
                                                field.set(activity, window);
                                                field2.set(activity, getWindowManager());
                                                if (activity.getWindow() == window) {
                                                    dVar6 = "applied";
                                                } else {
                                                    field.set(activity, dVar4);
                                                    field2.set(activity, dVar5);
                                                    dVar6 = "refused:getter-disagrees";
                                                }
                                            } catch (Throwable th10) {
                                                dVar6 = new d(th10);
                                            }
                                            thA5 = i.e.a(dVar6);
                                            if (thA5 != null) {
                                                try {
                                                    field.set(activity, dVar4);
                                                    field2.set(activity, dVar5);
                                                } catch (Throwable unused) {
                                                }
                                                dVar6 = "refused:".concat(thA5.getClass().getSimpleName());
                                            }
                                            strConcat = (String) dVar6;
                                        } else {
                                            strConcat = "unreadable:manager:".concat(thA4.getClass().getSimpleName());
                                        }
                                    } else {
                                        strConcat = "unreadable:".concat(thA3.getClass().getSimpleName());
                                    }
                                } else {
                                    strConcat = "unavailable:mWindowManager:".concat(thA2.getClass().getSimpleName());
                                }
                            } else {
                                strConcat = "unavailable:mWindow:".concat(thA.getClass().getSimpleName());
                            }
                        }
                    }
                    n0Var4.b(file, "window:unify=" + strConcat);
                    n0.f305a.b(file, "forwards:create,postcreate,start,restart,resume,pause,stop,destroy,newintent,config,trim,lowmem,appcallbacks,focus,back,touch,key,motion,result,perms");
                    this.f767a = activity;
                    try {
                        i().callActivityOnCreate(activity, null);
                        i().callActivityOnPostCreate(activity, null);
                        dVar7 = hVar;
                    } catch (Throwable th11) {
                        dVar7 = new d(th11);
                    }
                    if (!(dVar7 instanceof d)) {
                        this.f788y = z2.f628b;
                        r("game:create:ok");
                        try {
                            fragmentManager = activity.getFragmentManager();
                            if (fragmentManager == null) {
                                dVar9 = "none";
                            } else {
                                StringWriter stringWriter = new StringWriter();
                                printWriter = new PrintWriter(stringWriter);
                                try {
                                    fragmentManager.dump("", null, printWriter, null);
                                    printWriter.close();
                                    g gVar2 = new g("(?m)^\\s*#\\d+:");
                                    String string = stringWriter.toString();
                                    e.d(string, "toString(...)");
                                    dVar9 = String.valueOf(x.f.D(g.c(gVar2, string)));
                                } catch (Throwable th12) {
                                    try {
                                        throw th12;
                                    } catch (Throwable th13) {
                                        b.b.f(printWriter, th12);
                                        throw th13;
                                    }
                                }
                            }
                        } catch (Throwable th14) {
                            dVar9 = new d(th14);
                        }
                        thA7 = i.e.a(dVar9);
                        if (thA7 != null) {
                            dVar9 = "unreadable:".concat(thA7.getClass().getSimpleName());
                        }
                        r("game:fragments=" + ((String) dVar9));
                        t("game:create");
                    }
                    thA6 = i.e.a(dVar7);
                    if (thA6 != null) {
                        Log.e("CrewCore.GameHost", "game onCreate forwarding failed", thA6);
                        q("game:create", thA6);
                        this.f767a = null;
                        n(R.string.fatal_game_start_title, R.string.fatal_advice_reopen, thA6.getClass().getSimpleName() + ": " + thA6.getMessage());
                    }
                    if (this.f787x.ordinal() < 3) {
                        m("prepared-while-backgrounded");
                    }
                    s("host:prepared");
                    if (hasWindowFocus()) {
                        return;
                    } else {
                        return;
                    }
                }
            } catch (Throwable th15) {
                th = th15;
                hVar = hVar2;
            }
        } catch (Exception e4) {
            hVar = hVar2;
            z = true;
            cVar = new c(null, "the game activity info could not be read: ".concat(e4.getClass().getSimpleName()));
        }
        activity = (Activity) cVar2.f1454a;
        str = (String) cVar2.f1455b;
        str2 = "";
        if (activity == null) {
            n0 n0Var5 = n0.f305a;
            if (str != null || (strConcat2 = ":".concat(str)) == null) {
                strConcat2 = "";
            }
            n0Var5.b(file, "attach:failed".concat(strConcat2));
            if (str != null && (strConcat3 = ": ".concat(str)) != null) {
                str2 = strConcat3;
            }
            n(R.string.fatal_attach_title, R.string.fatal_advice_reopen, "attach failed".concat(str2));
            return;
        }
        n0 n0Var6 = n0.f305a;
        n0Var6.b(file, "attach:ok");
        window = getWindow();
        i2 = 3;
        if (window == null) {
            strConcat = "no-host-window";
        } else if (activity.getWindow() == window) {
            strConcat = "already-shared";
        } else {
            fVar = new p.f(new x.c(new p.h(new p.h(new x.h(window.getClass()), new o(i2)), new o(4), 4), false, x.j.f1567a));
            if (fVar.hasNext()) {
                next = null;
            } else {
                next = fVar.next();
            }
            field3 = (Field) next;
            if (field3 == null) {
                objValueOf = null;
            } else {
                field3.setAccessible(z);
                objValueOf = Boolean.valueOf(field3.getBoolean(window));
            }
            dVar = objValueOf;
            if (dVar instanceof d) {
                dVar = null;
            }
            if (e.a((Boolean) dVar, Boolean.TRUE)) {
                strConcat = "refused:content-already-set";
            } else {
                dVar2 = Activity.class.getDeclaredField("mWindow");
                thA = i.e.a(dVar2);
                if (thA == null) {
                    field = (Field) dVar2;
                    dVar3 = Activity.class.getDeclaredField("mWindowManager");
                    thA2 = i.e.a(dVar3);
                    if (thA2 == null) {
                        field2 = (Field) dVar3;
                        field.setAccessible(z);
                        dVar4 = field.get(activity);
                        thA3 = i.e.a(dVar4);
                        if (thA3 == null) {
                            field2.setAccessible(z);
                            dVar5 = field2.get(activity);
                            thA4 = i.e.a(dVar5);
                            if (thA4 == null) {
                                field.set(activity, window);
                                field2.set(activity, getWindowManager());
                                if (activity.getWindow() == window) {
                                    dVar6 = "applied";
                                } else {
                                    field.set(activity, dVar4);
                                    field2.set(activity, dVar5);
                                    dVar6 = "refused:getter-disagrees";
                                }
                                thA5 = i.e.a(dVar6);
                                if (thA5 != null) {
                                    field.set(activity, dVar4);
                                    field2.set(activity, dVar5);
                                    dVar6 = "refused:".concat(thA5.getClass().getSimpleName());
                                }
                                strConcat = (String) dVar6;
                            } else {
                                strConcat = "unreadable:manager:".concat(thA4.getClass().getSimpleName());
                            }
                        } else {
                            strConcat = "unreadable:".concat(thA3.getClass().getSimpleName());
                        }
                    } else {
                        strConcat = "unavailable:mWindowManager:".concat(thA2.getClass().getSimpleName());
                    }
                } else {
                    strConcat = "unavailable:mWindow:".concat(thA.getClass().getSimpleName());
                }
            }
        }
        n0Var6.b(file, "window:unify=" + strConcat);
        n0.f305a.b(file, "forwards:create,postcreate,start,restart,resume,pause,stop,destroy,newintent,config,trim,lowmem,appcallbacks,focus,back,touch,key,motion,result,perms");
        this.f767a = activity;
        i().callActivityOnCreate(activity, null);
        i().callActivityOnPostCreate(activity, null);
        dVar7 = hVar;
        if (!(dVar7 instanceof d)) {
            this.f788y = z2.f628b;
            r("game:create:ok");
            fragmentManager = activity.getFragmentManager();
            if (fragmentManager == null) {
                dVar9 = "none";
            } else {
                StringWriter stringWriter2 = new StringWriter();
                printWriter = new PrintWriter(stringWriter2);
                fragmentManager.dump("", null, printWriter, null);
                printWriter.close();
                g gVar3 = new g("(?m)^\\s*#\\d+:");
                String string2 = stringWriter2.toString();
                e.d(string2, "toString(...)");
                dVar9 = String.valueOf(x.f.D(g.c(gVar3, string2)));
            }
            thA7 = i.e.a(dVar9);
            if (thA7 != null) {
                dVar9 = "unreadable:".concat(thA7.getClass().getSimpleName());
            }
            r("game:fragments=" + ((String) dVar9));
            t("game:create");
        }
        thA6 = i.e.a(dVar7);
        if (thA6 != null) {
            Log.e("CrewCore.GameHost", "game onCreate forwarding failed", thA6);
            q("game:create", thA6);
            this.f767a = null;
            n(R.string.fatal_game_start_title, R.string.fatal_advice_reopen, thA6.getClass().getSimpleName() + ": " + thA6.getMessage());
        }
        if (this.f787x.ordinal() < 3) {
            m("prepared-while-backgrounded");
        }
        s("host:prepared");
        if (hasWindowFocus() || this.f788y != z2.f630d) {
            return;
        }
        try {
            activity.onWindowFocusChanged(z);
            dVar8 = hVar;
        } catch (Throwable th16) {
            dVar8 = new d(th16);
        }
        if (!(dVar8 instanceof d)) {
            r("game:focus:ok");
        }
        Throwable thA8 = i.e.a(dVar8);
        if (thA8 != null) {
            q("game:focus", thA8);
        }
    }

    public final String l(Activity activity) {
        Object obj;
        if (this.f778m) {
            return "view:already-installed";
        }
        Window window = activity.getWindow();
        if (window == null) {
            return "view:no-window";
        }
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView == null) {
            return "view:no-decor-yet";
        }
        int i2 = 0;
        if (viewPeekDecorView != getWindow().peekDecorView()) {
            ViewGroup viewGroup = (ViewGroup) viewPeekDecorView.findViewById(android.R.id.content);
            if (viewGroup == null) {
                return "view:no-content-frame";
            }
            if (viewGroup.getChildCount() == 0) {
                return "view:content-empty-yet";
            }
            View childAt = viewGroup.getChildAt(0);
            viewGroup.removeView(childAt);
            setContentView(childAt, new ViewGroup.LayoutParams(-1, -1));
            childAt.setFocusableInTouchMode(true);
            childAt.requestFocus();
            this.q = childAt;
            this.f778m = true;
            return "view:adopted";
        }
        ViewGroup viewGroup2 = (ViewGroup) findViewById(android.R.id.content);
        if (viewGroup2 == null) {
            return "view:shared-decor:no-content-frame";
        }
        v.c cVarB = b.b.B(0, viewGroup2.getChildCount());
        ArrayList arrayList = new ArrayList(m.K(cVarB));
        Iterator it = cVarB.iterator();
        while (true) {
            v.b bVar = (v.b) it;
            if (!bVar.f1554c) {
                break;
            }
            arrayList.add(viewGroup2.getChildAt(bVar.nextInt()));
        }
        int size = arrayList.size();
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
        } while (((View) obj) == this.f781p);
        View view = (View) obj;
        if (view == null) {
            return "view:shared-decor:game-content-not-added-yet";
        }
        View view2 = this.f781p;
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            ViewGroup viewGroup3 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup3 != null) {
                viewGroup3.removeView(view2);
            }
        }
        this.f781p = null;
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        this.f778m = true;
        return "view:shared-decor:installed";
    }

    public final void m(String str) {
        n0.f305a.b(j(), "game:lifecycle:" + str + ":host=" + this.f787x + ":game=" + this.f788y);
    }

    public final void n(int i2, int i3, String str) {
        String string = getString(i2);
        e.d(string, "getString(...)");
        String string2 = getString(i3, getString(R.string.action_play), LauncherActivity.f792x);
        e.d(string2, "getString(...)");
        Log.e("CrewCore.GameHost", string + " / " + str);
        try {
            getWindow().clearFlags(128);
        } catch (Throwable unused) {
        }
        x4 x4Var = this.f776j;
        if (x4Var != null) {
            TextView textView = x4Var.K;
            TextView textView2 = x4Var.L;
            TextView textView3 = x4Var.J;
            TextView textView4 = x4Var.f586x;
            FrameLayout frameLayout = x4Var.f583u;
            LinearLayout linearLayout = x4Var.O;
            t4[] t4VarArr = x4Var.f569d;
            w4 w4Var = x4Var.f584v;
            e.e(str, "detail");
            if (x4Var.f573h != s4.f437d) {
                x4Var.f573h = s4.f436c;
                x4Var.q.b();
                x4Var.f580p.removeCallbacksAndMessages(null);
                try {
                    w4Var.animate().cancel();
                    linearLayout.animate().cancel();
                    frameLayout.animate().cancel();
                } catch (Throwable unused2) {
                }
                frameLayout.setAlpha(1.0f);
                w4Var.setAlpha(1.0f);
                w4Var.setVisibility(0);
                linearLayout.setVisibility(8);
                t4 t4Var = t4VarArr[Math.min(x4Var.f570e, t4VarArr.length - 1)];
                textView4.setText(string);
                f fVar = g0.f1054a;
                textView4.setTextColor(Color.parseColor("#FF6B73"));
                x4Var.f587y.setText(x4Var.m(R.string.launch_stopped_counter, Integer.valueOf(Math.min(x4Var.f570e + 1, t4VarArr.length)), Integer.valueOf(t4VarArr.length), x4Var.g(t4Var)));
                x4Var.E.setFailed(true);
                b1 b1Var = x4Var.D;
                b1Var.f959e = false;
                b1Var.removeCallbacks(b1Var.f960f);
                x4Var.P.a();
                x4Var.I.setVisibility(8);
                x4Var.N.setVisibility(8);
                x4Var.C.setVisibility(8);
                textView3.setText(string2);
                textView3.setVisibility(0);
                x4Var.H.setVisibility(8);
                if (!y.i.r(str)) {
                    textView2.setText(y.i.L(str).toString());
                    textView2.setVisibility(8);
                    textView.setText(x4Var.l(R.string.technical_details));
                    textView.setVisibility(0);
                }
                x4Var.M.setVisibility(0);
                return;
            }
        }
        ScrollView scrollView = new ScrollView(this);
        f fVar2 = g0.f1054a;
        scrollView.setBackgroundColor(Color.parseColor("#120E2E"));
        TextView textView5 = new TextView(this);
        textView5.setText(string + "\n\n" + string2 + "\n\n" + str);
        textView5.setTextColor(Color.parseColor("#FF6B73"));
        textView5.setTextSize(14.0f);
        textView5.setPadding(f(20), f(24), f(20), f(24));
        scrollView.addView(textView5);
        setContentView(scrollView);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void o() {
        String str;
        String str2;
        int i2;
        Object dVar;
        Object dVar2;
        boolean zBooleanValue;
        Object dVar3;
        Object dVar4;
        int i3 = 2;
        final x4 x4Var = new x4(this, j(), new File(getFilesDir(), "game-libs"), new s2(this, i3));
        this.f776j = x4Var;
        n4 n4Var = this.f775i;
        int i4 = 0;
        if (n4Var != null) {
            n4Var.f326k = new t2(x4Var, i4);
        }
        if (n4Var != null) {
            n4Var.l = new z(i3, x4Var);
        }
        int i5 = 1;
        if (n4Var != null) {
            n4Var.f327m = new t2(x4Var, i5);
        }
        x4Var.f583u.setClickable(false);
        x4Var.f583u.setFocusable(false);
        x4Var.f584v.setClickable(true);
        x4Var.f584v.addView(x4Var.G, new FrameLayout.LayoutParams(-1, -1));
        x4Var.f585w.setOrientation(1);
        x4Var.f585w.setGravity(17);
        x4Var.f585w.setPadding(x4Var.e(20), x4Var.e(24), x4Var.e(20), x4Var.e(24));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        v1 v1Var = x4Var.F;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(x4Var.e(310), x4Var.e(170));
        layoutParams.gravity = 1;
        linearLayout.addView(v1Var, layoutParams);
        TextView textView = x4Var.f586x;
        f fVar = g0.f1054a;
        textView.setTextColor(Color.parseColor("#F4F2FF"));
        x4Var.f586x.setTypeface(g0.b());
        x4Var.f586x.setIncludeFontPadding(false);
        x4Var.f586x.setTextSize(28.0f);
        x4Var.f586x.setGravity(17);
        LinearLayout linearLayout2 = x4Var.f585w;
        a1 a1Var = x4Var.E;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(x4Var.e(310), x4Var.e(6));
        layoutParams2.gravity = 1;
        layoutParams2.bottomMargin = x4Var.e(20);
        linearLayout2.addView(a1Var, layoutParams2);
        x4Var.f585w.addView(x4Var.f586x, x4.b());
        x4Var.f587y.setTextColor(Color.parseColor("#9C95D4"));
        x4Var.f587y.setTypeface(g0.h());
        x4Var.f587y.setTextSize(13.0f);
        x4Var.f587y.setGravity(17);
        x4Var.z.setOrientation(0);
        x4Var.z.setGravity(17);
        ArrayList arrayList = x4Var.A;
        int size = arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            int i8 = i7 + 1;
            if (i7 < 0) {
                j.l.J();
                throw null;
            }
            TextView textView2 = (TextView) obj;
            textView2.setTypeface(g0.f());
            textView2.setTextSize(13.0f);
            textView2.setCompoundDrawablePadding(x4Var.e(6));
            textView2.setCompoundDrawablesRelative(x4Var.i("#9C95D4"), null, null, null);
            textView2.setTextColor(Color.parseColor("#9C95D4"));
            LinearLayout linearLayout3 = x4Var.z;
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            if (i7 > 0) {
                layoutParams3.leftMargin = x4Var.e(16);
            }
            linearLayout3.addView(textView2, layoutParams3);
            i7 = i8;
        }
        LinearLayout linearLayout4 = x4Var.f585w;
        LinearLayout linearLayout5 = x4Var.z;
        LinearLayout.LayoutParams layoutParamsB = x4.b();
        layoutParamsB.topMargin = x4Var.e(12);
        linearLayout4.addView(linearLayout5, layoutParamsB);
        LinearLayout linearLayout6 = x4Var.f585w;
        TextView textView3 = x4Var.f587y;
        LinearLayout.LayoutParams layoutParamsB2 = x4.b();
        layoutParamsB2.topMargin = x4Var.e(8);
        linearLayout6.addView(textView3, layoutParamsB2);
        TextView textView4 = x4Var.C;
        f fVar2 = g0.f1054a;
        textView4.setTextColor(Color.parseColor("#C2BDE8"));
        x4Var.C.setTypeface(g0.f());
        x4Var.C.setTextSize(15.0f);
        x4Var.C.setGravity(17);
        x4Var.C.setVisibility(8);
        LinearLayout linearLayout7 = x4Var.f585w;
        TextView textView5 = x4Var.C;
        LinearLayout.LayoutParams layoutParamsB3 = x4.b();
        layoutParamsB3.topMargin = x4Var.e(12);
        linearLayout7.addView(textView5, layoutParamsB3);
        TextView textView6 = x4Var.H;
        int[] iArr = x4.U;
        textView6.setText(x4Var.l(iArr[(int) ((System.currentTimeMillis() / 1000) % ((long) iArr.length))]));
        x4Var.H.setTextColor(Color.parseColor("#C2BDE8"));
        x4Var.H.setTypeface(g0.h());
        x4Var.H.setTextSize(15.0f);
        x4Var.H.setGravity(17);
        LinearLayout linearLayout8 = x4Var.f585w;
        TextView textView7 = x4Var.H;
        LinearLayout.LayoutParams layoutParamsB4 = x4.b();
        layoutParamsB4.topMargin = x4Var.e(16);
        linearLayout8.addView(textView7, layoutParamsB4);
        x4Var.I.setText(x4Var.l(R.string.launch_first_launch));
        x4Var.I.setTextColor(Color.parseColor("#9C95D4"));
        x4Var.I.setTypeface(g0.h());
        x4Var.I.setTextSize(13.0f);
        x4Var.I.setGravity(17);
        x4Var.I.setVisibility(8);
        LinearLayout linearLayout9 = x4Var.f585w;
        TextView textView8 = x4Var.I;
        LinearLayout.LayoutParams layoutParamsB5 = x4.b();
        layoutParamsB5.topMargin = x4Var.e(16);
        linearLayout9.addView(textView8, layoutParamsB5);
        x4Var.J.setTextColor(Color.parseColor("#C2BDE8"));
        x4Var.J.setTypeface(g0.h());
        x4Var.J.setTextSize(16.0f);
        x4Var.J.setGravity(17);
        x4Var.J.setVisibility(8);
        LinearLayout linearLayout10 = x4Var.f585w;
        TextView textView9 = x4Var.J;
        LinearLayout.LayoutParams layoutParamsB6 = x4.b();
        layoutParamsB6.topMargin = x4Var.e(20);
        linearLayout10.addView(textView9, layoutParamsB6);
        x4Var.K.setTextColor(Color.parseColor("#C2BDE8"));
        x4Var.K.setTypeface(g0.f());
        x4Var.K.setTextSize(15.0f);
        x4Var.K.setGravity(17);
        x4Var.K.setClickable(true);
        x4Var.K.setFocusable(true);
        TextView textView10 = x4Var.K;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, x4.j(x4Var, "#2E2766"));
        stateListDrawable.addState(new int[0], x4.j(x4Var, "#1D1848"));
        textView10.setBackground(stateListDrawable);
        x4Var.K.setPadding(x4Var.e(20), x4Var.e(12), x4Var.e(20), x4Var.e(12));
        x4Var.K.setMinimumHeight(x4Var.e(48));
        x4Var.K.setGravity(17);
        x4Var.K.setVisibility(8);
        final int i9 = 0;
        x4Var.K.setOnClickListener(new View.OnClickListener() { // from class: a.q4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
                switch (i9) {
                    case 0:
                        x4 x4Var2 = x4Var;
                        boolean z = x4Var2.L.getVisibility() == 0;
                        x4Var2.L.setVisibility(z ? 8 : 0);
                        x4Var2.K.setText(x4Var2.l(z ? R.string.technical_details : R.string.technical_details_hide));
                        break;
                    case 1:
                        x4Var.f568c.a();
                        break;
                    default:
                        x4Var.d("tapped");
                        break;
                }
            }
        });
        LinearLayout linearLayout11 = x4Var.f585w;
        TextView textView11 = x4Var.K;
        LinearLayout.LayoutParams layoutParamsB7 = x4.b();
        layoutParamsB7.topMargin = x4Var.e(12);
        linearLayout11.addView(textView11, layoutParamsB7);
        x4Var.L.setTextColor(Color.parseColor("#9C95D4"));
        TextView textView12 = x4Var.L;
        Typeface typeface = Typeface.MONOSPACE;
        e.d(typeface, "MONOSPACE");
        textView12.setTypeface(typeface);
        x4Var.L.setTextSize(13.0f);
        x4Var.L.setGravity(8388611);
        x4Var.L.setVisibility(8);
        LinearLayout linearLayout12 = x4Var.f585w;
        TextView textView13 = x4Var.L;
        LinearLayout.LayoutParams layoutParamsB8 = x4.b();
        layoutParamsB8.topMargin = x4Var.e(16);
        linearLayout12.addView(textView13, layoutParamsB8);
        x4Var.M.setText(x4Var.l(R.string.action_close));
        x4Var.M.setAllCaps(false);
        x4Var.M.setGravity(17);
        TextView textView14 = x4Var.M;
        Typeface typefaceCreate = g0.f1057d;
        if (typefaceCreate == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                Typeface typeface2 = Typeface.SANS_SERIF;
                typefaceCreate = Typeface.create(Typeface.SANS_SERIF, 600, false);
                e.b(typefaceCreate);
            } else {
                Object objA = g0.f1054a.a();
                e.d(objA, "getValue(...)");
                typefaceCreate = (Typeface) objA;
            }
        }
        textView14.setTypeface(typefaceCreate);
        x4Var.M.setTextSize(21.0f);
        x4Var.M.setTextColor(Color.parseColor("#FFFFFFFF"));
        TextView textView15 = x4Var.M;
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        int[] iArr2 = {android.R.attr.state_pressed};
        List list = e2.f1025a;
        int iOrdinal = e2.f1026b.ordinal();
        int i10 = 3;
        if (iOrdinal == 0) {
            str = "#A82222";
        } else if (iOrdinal == 1) {
            str = "#9A3412";
        } else if (iOrdinal == 2) {
            str = "#166534";
        } else {
            if (iOrdinal != 3) {
                throw new i.b();
            }
            str = "#854D0E";
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(x4Var.e(18));
        gradientDrawable.setColor(Color.parseColor(str));
        stateListDrawable2.addState(iArr2, gradientDrawable);
        int[] iArr3 = new int[0];
        int iOrdinal2 = e2.f1026b.ordinal();
        if (iOrdinal2 == 0) {
            str2 = "#D12E2E";
        } else if (iOrdinal2 == 1) {
            str2 = "#C2410C";
        } else if (iOrdinal2 == 2) {
            str2 = "#15803D";
        } else {
            if (iOrdinal2 != 3) {
                throw new i.b();
            }
            str2 = "#A16207";
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(x4Var.e(18));
        gradientDrawable2.setColor(Color.parseColor(str2));
        stateListDrawable2.addState(iArr3, gradientDrawable2);
        textView15.setBackground(stateListDrawable2);
        final int i11 = 1;
        x4Var.M.setClickable(true);
        x4Var.M.setFocusable(true);
        x4Var.M.setPadding(x4Var.e(32), 0, x4Var.e(32), 0);
        x4Var.M.setVisibility(8);
        x4Var.M.setOnClickListener(new View.OnClickListener() { // from class: a.q4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
                switch (i11) {
                    case 0:
                        x4 x4Var2 = x4Var;
                        boolean z = x4Var2.L.getVisibility() == 0;
                        x4Var2.L.setVisibility(z ? 8 : 0);
                        x4Var2.K.setText(x4Var2.l(z ? R.string.technical_details : R.string.technical_details_hide));
                        break;
                    case 1:
                        x4Var.f568c.a();
                        break;
                    default:
                        x4Var.d("tapped");
                        break;
                }
            }
        });
        LinearLayout linearLayout13 = x4Var.f585w;
        TextView textView16 = x4Var.M;
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, x4Var.e(56));
        layoutParams4.gravity = 1;
        layoutParams4.topMargin = x4Var.e(24);
        linearLayout13.addView(textView16, layoutParams4);
        Iterator it = j.l.F(x4Var.C, x4Var.H, x4Var.I, x4Var.J, x4Var.L).iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setMaxWidth(x4Var.e(420));
        }
        x4Var.N.setText(x4Var.l(R.string.launch_keep_open));
        TextView textView17 = x4Var.N;
        f fVar3 = g0.f1054a;
        textView17.setTextColor(Color.parseColor("#9C95D4"));
        x4Var.N.setTypeface(g0.h());
        x4Var.N.setTextSize(13.0f);
        x4Var.N.setGravity(17);
        ScrollView scrollView = new ScrollView(x4Var.f566a);
        scrollView.setFillViewport(true);
        scrollView.addView(x4Var.f585w, new FrameLayout.LayoutParams(-1, -2));
        int i12 = x4Var.f566a.getResources().getConfiguration().screenWidthDp > x4Var.f566a.getResources().getConfiguration().screenHeightDp ? 1 : 0;
        LinearLayout linearLayout14 = new LinearLayout(x4Var.f566a);
        linearLayout14.setOrientation(i12 ^ 1);
        linearLayout14.setGravity(17);
        if (i12 != 0) {
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2, 0.42f);
            layoutParams5.gravity = 16;
            linearLayout14.addView(linearLayout, layoutParams5);
            i2 = -1;
            linearLayout14.addView(scrollView, new LinearLayout.LayoutParams(0, -1, 0.58f));
        } else {
            i2 = -1;
            linearLayout14.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
            linearLayout14.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
        x4Var.f577m = linearLayout14;
        w4 w4Var = x4Var.f584v;
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(i2, i2);
        layoutParams6.bottomMargin = x4Var.e(48);
        w4Var.addView(linearLayout14, layoutParams6);
        w4 w4Var2 = x4Var.f584v;
        TextView textView18 = x4Var.N;
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams7.gravity = 81;
        layoutParams7.bottomMargin = x4Var.e(20);
        layoutParams7.leftMargin = x4Var.e(20);
        layoutParams7.rightMargin = x4Var.e(20);
        w4Var2.addView(textView18, layoutParams7);
        LinearLayout linearLayout15 = x4Var.O;
        linearLayout15.setOrientation(0);
        linearLayout15.setGravity(16);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(0);
        gradientDrawable3.setCornerRadius(x4Var.e(16));
        gradientDrawable3.setColor(g0.a("#1D1848", 0.92f));
        gradientDrawable3.setStroke(x4Var.e(1), Color.parseColor("#0B0920"));
        linearLayout15.setBackground(gradientDrawable3);
        linearLayout15.setPadding(x4Var.e(12), x4Var.e(8), x4Var.e(16), x4Var.e(8));
        linearLayout15.setMinimumHeight(x4Var.e(40));
        linearLayout15.setClickable(true);
        final int i13 = 2;
        linearLayout15.setOnClickListener(new View.OnClickListener() { // from class: a.q4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
                switch (i13) {
                    case 0:
                        x4 x4Var2 = x4Var;
                        boolean z = x4Var2.L.getVisibility() == 0;
                        x4Var2.L.setVisibility(z ? 8 : 0);
                        x4Var2.K.setText(x4Var2.l(z ? R.string.technical_details : R.string.technical_details_hide));
                        break;
                    case 1:
                        x4Var.f568c.a();
                        break;
                    default:
                        x4Var.d("tapped");
                        break;
                }
            }
        });
        z0 z0Var = x4Var.P;
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(x4Var.e(24), x4Var.e(8));
        layoutParams8.rightMargin = x4Var.e(12);
        linearLayout15.addView(z0Var, layoutParams8);
        TextView textView19 = x4Var.Q;
        textView19.setTextColor(Color.parseColor("#F4F2FF"));
        textView19.setTypeface(g0.f());
        textView19.setTextSize(13.0f);
        linearLayout15.addView(textView19, new LinearLayout.LayoutParams(-2, -2));
        x4Var.f583u.addView(x4Var.f584v, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout = x4Var.f583u;
        LinearLayout linearLayout16 = x4Var.O;
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams9.gravity = 8388659;
        layoutParams9.leftMargin = x4Var.e(20);
        layoutParams9.topMargin = x4Var.e(20);
        frameLayout.addView(linearLayout16, layoutParams9);
        x4Var.O.setVisibility(8);
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                x4Var.f583u.setOnApplyWindowInsetsListener(new p4(0, x4Var));
            } catch (Throwable unused) {
            }
        }
        try {
            Window window = x4Var.f566a.getWindow();
            Object decorView = window != null ? window.getDecorView() : null;
            dVar = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        } catch (Throwable th) {
            dVar = new d(th);
        }
        ViewGroup viewGroup = (ViewGroup) (dVar instanceof d ? null : dVar);
        if (viewGroup != null) {
            try {
                viewGroup.addView(x4Var.f583u, new FrameLayout.LayoutParams(-1, -1));
                dVar2 = Boolean.TRUE;
            } catch (Throwable th2) {
                dVar2 = new d(th2);
            }
            Object obj2 = Boolean.FALSE;
            if (dVar2 instanceof d) {
                dVar2 = obj2;
            }
            zBooleanValue = ((Boolean) dVar2).booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            n0.f305a.b(x4Var.f567b, "launch-screen:fallback=content-frame");
            try {
                FrameLayout frameLayout2 = x4Var.f583u;
                e.e(frameLayout2, "view");
                ViewGroup viewGroup2 = (ViewGroup) findViewById(android.R.id.content);
                if (viewGroup2 == null) {
                    setContentView(frameLayout2);
                    r("preparing:fallback=setContentView");
                } else {
                    viewGroup2.addView(frameLayout2, new ViewGroup.LayoutParams(-1, -1));
                }
                this.f781p = frameLayout2;
            } catch (Throwable unused2) {
            }
        }
        x4Var.f583u.addOnAttachStateChangeListener(new u4(x4Var));
        x4Var.a();
        j4 j4Var = x4Var.q;
        if (!j4Var.f246f) {
            j4Var.f246f = true;
            for (String str3 : y4.f610f) {
                File file = new File(j4Var.f243c, str3);
                LinkedHashMap linkedHashMap = j4Var.f244d;
                i4 i4Var = new i4(file);
                try {
                    dVar4 = Long.valueOf(file.isFile() ? file.length() : 0L);
                } catch (Throwable th3) {
                    dVar4 = new d(th3);
                }
                if (dVar4 instanceof d) {
                    dVar4 = 0L;
                }
                i4Var.f216b = ((Number) dVar4).longValue();
                linkedHashMap.put(str3, i4Var);
            }
            Thread thread = new Thread(new l1(i10, j4Var), "crewcore-launch-signals");
            thread.setDaemon(true);
            j4Var.f247g = thread;
            try {
                thread.start();
                dVar3 = h.f1461a;
            } catch (Throwable th4) {
                dVar3 = new d(th4);
            }
            if (i.e.a(dVar3) != null) {
                j4Var.f246f = false;
            }
        }
        Handler handler = x4Var.f580p;
        o4 o4Var = x4Var.R;
        if (o4Var != null) {
            handler.removeCallbacks(o4Var);
        }
        o4 o4Var2 = new o4(x4Var, 6);
        x4Var.R = o4Var2;
        handler.postDelayed(o4Var2, 150000L);
        x4Var.f581s = SystemClock.elapsedRealtime();
        x4Var.f580p.post(x4Var.f582t);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        Object dVar;
        super.onActivityResult(i2, i3, intent);
        Activity activity = this.f767a;
        if (activity == null) {
            return;
        }
        try {
            Class cls = Integer.TYPE;
            Method declaredMethod = Activity.class.getDeclaredMethod("onActivityResult", cls, cls, Intent.class);
            if (!declaredMethod.isAccessible()) {
                declaredMethod.setAccessible(true);
            }
            dVar = declaredMethod.invoke(activity, Integer.valueOf(i2), Integer.valueOf(i3), intent);
        } catch (Throwable th) {
            dVar = new d(th);
        }
        Throwable thA = i.e.a(dVar);
        if (thA != null) {
            Log.e("CrewCore.GameHost", "game onActivityResult forwarding failed", thA);
            q("game:activity-result", thA);
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (e()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Object dVar;
        String strS;
        e.e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Configuration configuration2 = this.f783t;
        int iDiff = configuration2 != null ? configuration2.diff(configuration) : 0;
        this.f783t = new Configuration(configuration);
        int i2 = this.f784u;
        int i3 = 1;
        if (i2 < 40) {
            this.f784u = i2 + 1;
            n0 n0Var = n0.f305a;
            File fileJ = j();
            List list = v0.f493a;
            if (iDiff == 0) {
                strS = "none";
            } else {
                ArrayList arrayList = new ArrayList();
                int i4 = iDiff;
                for (c cVar : v0.f493a) {
                    int iIntValue = ((Number) cVar.f1454a).intValue();
                    String str = (String) cVar.f1455b;
                    if ((iDiff & iIntValue) != 0) {
                        arrayList.add(str);
                        i4 &= ~iIntValue;
                    }
                }
                if (i4 != 0) {
                    arrayList.add("0x" + Integer.toHexString(i4));
                }
                strS = k.S(arrayList, "|", null, 62);
            }
            n0Var.b(fileJ, "config:changed:".concat(strS));
        }
        int i5 = this.f782s;
        if (i5 < 10) {
            this.f782s = i5 + 1;
            n0.f305a.b(j(), "panel:" + this.f782s + ":at=config:" + n1.g(this));
        }
        h("config", new z(i3, configuration));
        Activity activity = this.f767a;
        if (activity == null) {
            return;
        }
        try {
            activity.onConfigurationChanged(configuration);
            dVar = h.f1461a;
        } catch (Throwable th) {
            dVar = new d(th);
        }
        Throwable thA = i.e.a(dVar);
        if (thA != null) {
            Log.e("CrewCore.GameHost", "game onConfigurationChanged forwarding failed", thA);
            p("game:config:failed:".concat(thA.getClass().getSimpleName()));
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0644 */
    /* JADX WARN: Code duplicated, block: B:158:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:227:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:230:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:232:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:239:0x0607  */
    /* JADX WARN: Code duplicated, block: B:242:0x061b  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dev.crewcore.v3.GameHostActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        Object dVar;
        super.onDestroy();
        if (this.f768b) {
            return;
        }
        n0.f305a.b(j(), "host:destroy:finishing=" + (isFinishing() ? "yes" : "no") + ":changingConfig=" + (isChangingConfigurations() ? "yes" : "no"));
        this.f780o = true;
        int i2 = GameSessionService.f789a;
        try {
            stopService(new Intent(this, (Class<?>) GameSessionService.class));
        } catch (Throwable unused) {
        }
        n1.P(this, j(), this.f769c, "after");
        h3 h3Var = this.f774h;
        if (h3Var != null) {
            h3Var.f191c.f226b.remove("open-url");
            h3Var.f193e = false;
        }
        this.f774h = null;
        n4 n4Var = this.f775i;
        if (n4Var != null) {
            j jVar = n4Var.f318c;
            jVar.f226b.remove("mods-ready");
            jVar.f226b.remove("game-ready");
            n4Var.f320e = false;
            n4Var.f322g = false;
        }
        this.f775i = null;
        j jVar2 = this.f773g;
        if (jVar2 != null) {
            try {
                a.i iVar = jVar2.f227c;
                if (iVar != null) {
                    iVar.stopWatching();
                }
            } catch (Throwable unused2) {
            }
            jVar2.f227c = null;
            jVar2.f226b.clear();
        }
        this.f773g = null;
        Activity activity = this.f767a;
        if (activity != null) {
            this.f787x = z2.f628b;
            s("host:destroy");
            n0.f305a.b(j(), "game:destroy");
            try {
                i().callActivityOnDestroy(activity);
                dVar = h.f1461a;
            } catch (Throwable th) {
                dVar = new d(th);
            }
            Throwable thA = i.e.a(dVar);
            if (thA != null) {
                Log.e("CrewCore.GameHost", "game onDestroy forwarding failed", thA);
                q("game:destroy", thA);
            }
            z2 z2Var = z2.f627a;
            this.f788y = z2Var;
            this.f787x = z2Var;
            this.f767a = null;
        } else {
            n0.f305a.b(j(), "host:destroy-before-attach");
        }
        NativeBootstrap.INSTANCE.shutdown();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        Object dVar;
        super.onLowMemory();
        int i2 = this.f786w;
        if (i2 < 20) {
            this.f786w = i2 + 1;
            n0.f305a.b(j(), "memory:low");
        }
        h("lowmem", new o(5));
        Activity activity = this.f767a;
        if (activity == null) {
            return;
        }
        try {
            activity.onLowMemory();
            dVar = h.f1461a;
        } catch (Throwable th) {
            dVar = new d(th);
        }
        Throwable thA = i.e.a(dVar);
        if (thA != null) {
            Log.e("CrewCore.GameHost", "game onLowMemory forwarding failed", thA);
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        Object dVar;
        e.e(intent, "intent");
        super.onNewIntent(intent);
        Activity activity = this.f767a;
        if (activity == null) {
            return;
        }
        try {
            i().callActivityOnNewIntent(activity, intent);
            dVar = h.f1461a;
        } catch (Throwable th) {
            dVar = new d(th);
        }
        Throwable thA = i.e.a(dVar);
        if (thA != null) {
            Log.e("CrewCore.GameHost", "game onNewIntent forwarding failed", thA);
            q("game:new-intent", thA);
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.f787x == z2.f630d) {
            this.f787x = z2.f629c;
        }
        s("host:pause");
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        Object dVar;
        e.e(strArr, "permissions");
        e.e(iArr, "grantResults");
        super.onRequestPermissionsResult(i2, strArr, iArr);
        Activity activity = this.f767a;
        if (activity == null) {
            return;
        }
        try {
            activity.onRequestPermissionsResult(i2, strArr, iArr);
            dVar = h.f1461a;
        } catch (Throwable th) {
            dVar = new d(th);
        }
        Throwable thA = i.e.a(dVar);
        if (thA != null) {
            Log.e("CrewCore.GameHost", "game permission forwarding failed", thA);
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        if (this.f767a == null || this.z) {
            return;
        }
        m("restart-without-stop");
    }

    @Override // android.app.Activity
    public final void onResume() {
        Object dVar;
        Object dVar2;
        String str;
        int i2;
        super.onResume();
        int i3 = GameSessionService.f789a;
        try {
            startForegroundService(new Intent(this, (Class<?>) GameSessionService.class));
            dVar = Boolean.TRUE;
        } catch (Throwable th) {
            dVar = new d(th);
        }
        Object obj = Boolean.FALSE;
        if (dVar instanceof d) {
            dVar = obj;
        }
        boolean zBooleanValue = ((Boolean) dVar).booleanValue();
        try {
            PowerManager powerManager = (PowerManager) getSystemService(PowerManager.class);
            dVar2 = powerManager != null ? Boolean.valueOf(powerManager.isPowerSaveMode()) : null;
        } catch (Throwable th2) {
            dVar2 = new d(th2);
        }
        Boolean bool = (Boolean) (dVar2 instanceof d ? null : dVar2);
        String str2 = zBooleanValue ? "asked" : "refused";
        if (e.a(bool, Boolean.TRUE)) {
            str = "yes";
        } else {
            str = e.a(bool, Boolean.FALSE) ? "no" : "unknown";
        }
        r("session:guard=" + str2 + ":powerSave=" + str);
        long j2 = this.A;
        if (j2 != 0) {
            this.A = 0L;
            long jElapsedRealtime = (SystemClock.elapsedRealtime() - j2) / ((long) 1000);
            if (jElapsedRealtime >= 3 && (i2 = this.B) < 20) {
                this.B = i2 + 1;
                n0.f305a.b(j(), "session:foreground:away=" + jElapsedRealtime + "s");
            }
        }
        this.f787x = z2.f630d;
        s("host:resume");
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        if (this.f787x.ordinal() < 2) {
            this.f787x = z2.f629c;
        }
        s("host:start");
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        this.A = SystemClock.elapsedRealtime();
        p("session:background");
        this.f787x = z2.f628b;
        s("host:stop");
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(final int i2) {
        Object dVar;
        int i3;
        String str;
        super.onTrimMemory(i2);
        if (i2 != this.f785v && (i3 = this.f786w) < 20) {
            this.f785v = i2;
            this.f786w = i3 + 1;
            n0 n0Var = n0.f305a;
            File fileJ = j();
            List list = v0.f493a;
            if (i2 == 5) {
                str = "running-moderate";
            } else if (i2 == 10) {
                str = "running-low";
            } else if (i2 == 15) {
                str = "running-critical";
            } else if (i2 == 20) {
                str = "ui-hidden";
            } else if (i2 == 40) {
                str = "background";
            } else if (i2 == 60) {
                str = "moderate";
            } else if (i2 != 80) {
                str = "level-" + i2;
            } else {
                str = "complete";
            }
            n0Var.b(fileJ, "memory:trim:" + str);
        }
        h("trim", new l() { // from class: a.q2
            @Override // s.l
            public final Object c(Object obj) {
                Application application = (Application) obj;
                int i4 = GameHostActivity.D;
                t.e.e(application, "it");
                application.onTrimMemory(i2);
                return i.h.f1461a;
            }
        });
        Activity activity = this.f767a;
        if (activity == null) {
            return;
        }
        try {
            activity.onTrimMemory(i2);
            dVar = h.f1461a;
        } catch (Throwable th) {
            dVar = new d(th);
        }
        Throwable thA = i.e.a(dVar);
        if (thA != null) {
            Log.e("CrewCore.GameHost", "game onTrimMemory forwarding failed", thA);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        Object dVar;
        super.onWindowFocusChanged(z);
        int i2 = this.r;
        if (i2 < 24) {
            this.r = i2 + 1;
            n0 n0Var = n0.f305a;
            File fileJ = j();
            String str = z ? "gained" : "lost";
            n0Var.b(fileJ, "game:focus:" + str + ":" + this.r);
        }
        Activity activity = this.f767a;
        if (activity == null) {
            return;
        }
        if (z) {
            c(activity);
            r("window:at=focus:".concat(n1.e(this, activity, this.q)));
            int i3 = this.f782s;
            if (i3 < 10) {
                this.f782s = i3 + 1;
                n0.f305a.b(j(), "panel:" + this.f782s + ":at=focus:" + n1.g(this));
            }
        }
        try {
            activity.onWindowFocusChanged(z);
            dVar = h.f1461a;
        } catch (Throwable th) {
            dVar = new d(th);
        }
        if (!(dVar instanceof d)) {
            if (z) {
                r("game:focus:ok");
            }
        }
        Throwable thA = i.e.a(dVar);
        if (thA != null) {
            Log.e("CrewCore.GameHost", "game onWindowFocusChanged forwarding failed", thA);
            q("game:focus", thA);
        }
    }

    public final void p(String str) {
        final o2 o2Var = new o2();
        Integer num = (Integer) this.l.merge(str, 1, new BiFunction() { // from class: a.p2
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                int i2 = GameHostActivity.D;
                return (Integer) o2Var.b(obj, obj2);
            }
        });
        int iIntValue = num != null ? num.intValue() : 1;
        if (iIntValue == 1) {
            n0.f305a.b(j(), str);
            return;
        }
        if (iIntValue == 20) {
            n0.f305a.b(j(), str + " x" + iIntValue + " (capped; no more of these)");
            return;
        }
        if (iIntValue >= 20 || iIntValue % 5 != 0) {
            return;
        }
        n0.f305a.b(j(), str + " x" + iIntValue);
    }

    public final void q(String str, Throwable th) {
        n0.f305a.b(j(), str + ":failed:" + th.getClass().getSimpleName() + f2.a(th));
    }

    public final void r(String str) {
        if (this.f777k.add(str)) {
            n0.f305a.b(j(), str);
        }
    }

    public final void s(String str) {
        Object dVar;
        Activity activity = this.f767a;
        if (activity == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            z2 z2Var = this.f788y;
            if (z2Var == this.f787x) {
                break;
            }
            int i3 = i2 + 1;
            if (i2 >= 8) {
                i2 = i3;
                break;
            }
            int iOrdinal = z2Var.ordinal();
            int iOrdinal2 = this.f787x.ordinal();
            z2 z2Var2 = z2.f629c;
            Object dVar2 = h.f1461a;
            if (iOrdinal < iOrdinal2) {
                int iOrdinal3 = this.f788y.ordinal();
                if (iOrdinal3 == 1) {
                    if (this.z) {
                        try {
                            i().callActivityOnRestart(activity);
                            dVar = dVar2;
                        } catch (Throwable th) {
                            dVar = new d(th);
                        }
                        Throwable thA = i.e.a(dVar);
                        if (thA != null) {
                            q("game:restart", thA);
                            return;
                        }
                        this.z = false;
                    }
                    try {
                        i().callActivityOnStart(activity);
                    } catch (Throwable th2) {
                        dVar2 = new d(th2);
                    }
                    if (!(dVar2 instanceof d)) {
                        this.f788y = z2Var2;
                        r("game:start:ok");
                    }
                    Throwable thA2 = i.e.a(dVar2);
                    if (thA2 != null) {
                        q("game:start", thA2);
                        return;
                    }
                    t("game:start");
                } else {
                    if (iOrdinal3 != 2) {
                        return;
                    }
                    try {
                        i().callActivityOnResume(activity);
                    } catch (Throwable th3) {
                        dVar2 = new d(th3);
                    }
                    if (!(dVar2 instanceof d)) {
                        this.f788y = z2.f630d;
                        r("game:resume:ok");
                    }
                    Throwable thA3 = i.e.a(dVar2);
                    if (thA3 != null) {
                        q("game:resume", thA3);
                        return;
                    }
                    t("game:resume");
                }
            } else {
                int iOrdinal4 = this.f788y.ordinal();
                if (iOrdinal4 == 2) {
                    try {
                        i().callActivityOnStop(activity);
                    } catch (Throwable th4) {
                        dVar2 = new d(th4);
                    }
                    if (!(dVar2 instanceof d)) {
                        this.f788y = z2.f628b;
                        this.z = true;
                    }
                    Throwable thA4 = i.e.a(dVar2);
                    if (thA4 != null) {
                        q("game:stop", thA4);
                        return;
                    }
                } else {
                    if (iOrdinal4 != 3) {
                        return;
                    }
                    try {
                        i().callActivityOnPause(activity);
                    } catch (Throwable th5) {
                        dVar2 = new d(th5);
                    }
                    if (!(dVar2 instanceof d)) {
                        this.f788y = z2Var2;
                    }
                    Throwable thA5 = i.e.a(dVar2);
                    if (thA5 != null) {
                        q("game:pause", thA5);
                        return;
                    }
                }
            }
            i2 = i3;
        }
        if (i2 >= 8) {
            n0.f305a.b(j(), "game:lifecycle:stuck:" + str + ":" + this.f788y + ":" + this.f787x);
        }
    }

    public final void t(String str) {
        Object dVar;
        Activity activity = this.f767a;
        if (activity == null) {
            return;
        }
        try {
            dVar = l(activity);
        } catch (Throwable th) {
            dVar = new d(th);
        }
        Throwable thA = i.e.a(dVar);
        if (thA != null) {
            dVar = "view:failed:".concat(thA.getClass().getSimpleName());
        }
        r(str + ":" + ((String) dVar));
        if (this.f778m) {
            c(activity);
            r("window:at=install:".concat(n1.e(this, activity, this.q)));
            n4 n4Var = this.f775i;
            if (n4Var == null || n4Var.f322g || n4Var.f323h) {
                return;
            }
            n4Var.f322g = true;
            n4Var.b();
        }
    }
}
