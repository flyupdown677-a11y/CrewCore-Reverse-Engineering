package a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.GameHostActivity;
import dev.crewcore.v3.LauncherActivity;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ File f497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f501g;

    public /* synthetic */ v2(n3 n3Var, LauncherActivity launcherActivity, File file, o3 o3Var, String str, g6 g6Var) {
        this.f495a = 2;
        this.f496b = n3Var;
        this.f498d = launcherActivity;
        this.f497c = file;
        this.f499e = o3Var;
        this.f500f = str;
        this.f501g = g6Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException {
        switch (this.f495a) {
            case 0:
                final GameHostActivity gameHostActivity = (GameHostActivity) this.f496b;
                final File file = this.f497c;
                final m2 m2Var = (m2) this.f498d;
                final i2 i2Var = (i2) this.f499e;
                final ClassLoader classLoader = (ClassLoader) this.f500f;
                final Resources resources = (Resources) this.f501g;
                int i2 = GameHostActivity.D;
                if (gameHostActivity.isFinishing() || gameHostActivity.isDestroyed()) {
                    return;
                }
                try {
                    gameHostActivity.getWindow().clearFlags(128);
                    break;
                } catch (Throwable unused) {
                }
                x4 x4Var = gameHostActivity.f776j;
                if (x4Var != null) {
                    s4 s4Var = x4Var.f573h;
                    s4 s4Var2 = s4.f437d;
                    if (s4Var != s4Var2) {
                        x4Var.f573h = s4Var2;
                        x4Var.q.b();
                        x4Var.f580p.removeCallbacksAndMessages(null);
                        try {
                            x4Var.f583u.animate().cancel();
                            break;
                        } catch (Throwable unused2) {
                        }
                        x4Var.k();
                    }
                }
                gameHostActivity.f776j = null;
                ScrollView scrollView = new ScrollView(gameHostActivity);
                i.f fVar = h.g0.f1054a;
                scrollView.setBackgroundColor(Color.parseColor("#120E2E"));
                scrollView.setFillViewport(true);
                LinearLayout linearLayout = new LinearLayout(gameHostActivity);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                linearLayout.setPadding(gameHostActivity.f(28), gameHostActivity.f(28), gameHostActivity.f(28), gameHostActivity.f(28));
                linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                TextView textView = new TextView(gameHostActivity);
                textView.setText(gameHostActivity.getString(R.string.restart_title));
                textView.setTextColor(Color.parseColor("#F4F2FF"));
                textView.setTypeface(Typeface.DEFAULT_BOLD);
                textView.setTextSize(20.0f);
                textView.setGravity(17);
                linearLayout.addView(textView);
                TextView textView2 = new TextView(gameHostActivity);
                textView2.setText(gameHostActivity.getString(R.string.restart_body));
                textView2.setTextColor(Color.parseColor("#C2BDE8"));
                textView2.setTextSize(14.0f);
                textView2.setGravity(17);
                textView2.setPadding(0, gameHostActivity.f(14), 0, gameHostActivity.f(26));
                linearLayout.addView(textView2);
                Button button = new Button(gameHostActivity);
                button.setText(gameHostActivity.getString(R.string.restart_close));
                button.setAllCaps(false);
                button.setOnClickListener(new x2(file, gameHostActivity, 0));
                button.setMinimumHeight(gameHostActivity.f(52));
                button.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                linearLayout.addView(button);
                final Button button2 = new Button(gameHostActivity);
                button2.setText(gameHostActivity.getString(R.string.restart_play_unmodded));
                button2.setAllCaps(false);
                button2.setOnClickListener(new View.OnClickListener() { // from class: a.y2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws IllegalAccessException {
                        int i3 = GameHostActivity.D;
                        button2.setEnabled(false);
                        n0 n0Var = n0.f305a;
                        File file2 = file;
                        n0Var.b(file2, "already-armed:user-chose-unmodded");
                        gameHostActivity.k(file2, m2Var, i2Var, classLoader, resources);
                    }
                });
                button2.setMinimumHeight(gameHostActivity.f(48));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = gameHostActivity.f(10);
                button2.setLayoutParams(layoutParams);
                linearLayout.addView(button2);
                scrollView.addView(linearLayout);
                gameHostActivity.setContentView(scrollView);
                return;
            case 1:
                GameHostActivity gameHostActivity2 = (GameHostActivity) this.f496b;
                File file2 = this.f497c;
                m2 m2Var2 = (m2) this.f498d;
                i2 i2Var2 = (i2) this.f499e;
                ClassLoader classLoader2 = (ClassLoader) this.f500f;
                Resources resources2 = (Resources) this.f501g;
                int i3 = GameHostActivity.D;
                gameHostActivity2.k(file2, m2Var2, i2Var2, classLoader2, resources2);
                return;
            default:
                final n3 n3Var = (n3) this.f496b;
                LauncherActivity launcherActivity = (LauncherActivity) this.f498d;
                final File file3 = this.f497c;
                o3 o3Var = (o3) this.f499e;
                final String str = (String) this.f500f;
                g6 g6Var = (g6) this.f501g;
                boolean z = LauncherActivity.f791w;
                if (n3Var == null || launcherActivity.isFinishing() || launcherActivity.isDestroyed()) {
                    return;
                }
                g4 g4Var = g4.f151a;
                final String str2 = o3Var.f340a;
                synchronized (g4Var) {
                    t.e.e(str2, "key");
                    if (g4.f152b instanceof d4) {
                        return;
                    }
                    g4.f155e = true;
                    final Context applicationContext = launcherActivity.getApplicationContext();
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    g4.d(new d4(str2, y3.f604a, jCurrentTimeMillis));
                    new Thread(new Runnable() { // from class: a.v3
                        /* JADX WARN: Code duplicated, block: B:117:0x038c A[Catch: all -> 0x0370, TRY_LEAVE, TryCatch #3 {all -> 0x0370, blocks: (B:108:0x0367, B:117:0x038c), top: B:289:0x0367 }] */
                        /* JADX WARN: Code duplicated, block: B:120:0x03a2  */
                        /* JADX WARN: Code duplicated, block: B:128:0x03f7 A[Catch: all -> 0x0414, TryCatch #23 {all -> 0x0414, blocks: (B:126:0x03f2, B:128:0x03f7, B:130:0x0410, B:133:0x0421, B:134:0x0446, B:135:0x0472), top: B:329:0x03f2 }] */
                        /* JADX WARN: Code duplicated, block: B:130:0x0410 A[Catch: all -> 0x0414, TryCatch #23 {all -> 0x0414, blocks: (B:126:0x03f2, B:128:0x03f7, B:130:0x0410, B:133:0x0421, B:134:0x0446, B:135:0x0472), top: B:329:0x03f2 }] */
                        /* JADX WARN: Code duplicated, block: B:239:0x06b8  */
                        /* JADX WARN: Code duplicated, block: B:250:0x06ef A[Catch: all -> 0x06f3, TryCatch #6 {all -> 0x06f3, blocks: (B:248:0x06eb, B:250:0x06ef, B:255:0x06f9, B:258:0x0707, B:260:0x0723, B:261:0x0727, B:263:0x072b, B:265:0x0733, B:271:0x0746, B:273:0x074f, B:276:0x078f, B:274:0x0755, B:257:0x06ff), top: B:295:0x06eb }] */
                        /* JADX WARN: Code duplicated, block: B:253:0x06f6  */
                        /* JADX WARN: Code duplicated, block: B:255:0x06f9 A[Catch: all -> 0x06f3, TryCatch #6 {all -> 0x06f3, blocks: (B:248:0x06eb, B:250:0x06ef, B:255:0x06f9, B:258:0x0707, B:260:0x0723, B:261:0x0727, B:263:0x072b, B:265:0x0733, B:271:0x0746, B:273:0x074f, B:276:0x078f, B:274:0x0755, B:257:0x06ff), top: B:295:0x06eb }] */
                        /* JADX WARN: Code duplicated, block: B:257:0x06ff A[Catch: all -> 0x06f3, TryCatch #6 {all -> 0x06f3, blocks: (B:248:0x06eb, B:250:0x06ef, B:255:0x06f9, B:258:0x0707, B:260:0x0723, B:261:0x0727, B:263:0x072b, B:265:0x0733, B:271:0x0746, B:273:0x074f, B:276:0x078f, B:274:0x0755, B:257:0x06ff), top: B:295:0x06eb }] */
                        /* JADX WARN: Code duplicated, block: B:260:0x0723 A[Catch: all -> 0x06f3, TryCatch #6 {all -> 0x06f3, blocks: (B:248:0x06eb, B:250:0x06ef, B:255:0x06f9, B:258:0x0707, B:260:0x0723, B:261:0x0727, B:263:0x072b, B:265:0x0733, B:271:0x0746, B:273:0x074f, B:276:0x078f, B:274:0x0755, B:257:0x06ff), top: B:295:0x06eb }] */
                        /* JADX WARN: Code duplicated, block: B:263:0x072b A[Catch: all -> 0x06f3, TryCatch #6 {all -> 0x06f3, blocks: (B:248:0x06eb, B:250:0x06ef, B:255:0x06f9, B:258:0x0707, B:260:0x0723, B:261:0x0727, B:263:0x072b, B:265:0x0733, B:271:0x0746, B:273:0x074f, B:276:0x078f, B:274:0x0755, B:257:0x06ff), top: B:295:0x06eb }] */
                        /* JADX WARN: Code duplicated, block: B:269:0x0743  */
                        /* JADX WARN: Code duplicated, block: B:271:0x0746 A[Catch: all -> 0x06f3, TryCatch #6 {all -> 0x06f3, blocks: (B:248:0x06eb, B:250:0x06ef, B:255:0x06f9, B:258:0x0707, B:260:0x0723, B:261:0x0727, B:263:0x072b, B:265:0x0733, B:271:0x0746, B:273:0x074f, B:276:0x078f, B:274:0x0755, B:257:0x06ff), top: B:295:0x06eb }] */
                        /* JADX WARN: Code duplicated, block: B:274:0x0755 A[Catch: all -> 0x06f3, TRY_LEAVE, TryCatch #6 {all -> 0x06f3, blocks: (B:248:0x06eb, B:250:0x06ef, B:255:0x06f9, B:258:0x0707, B:260:0x0723, B:261:0x0727, B:263:0x072b, B:265:0x0733, B:271:0x0746, B:273:0x074f, B:276:0x078f, B:274:0x0755, B:257:0x06ff), top: B:295:0x06eb }] */
                        /* JADX WARN: Code duplicated, block: B:352:0x0446 A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:353:0x0421 A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:362:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:91:0x02d2  */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.StringBuilder] */
                        /* JADX WARN: Type inference failed for: r11v2 */
                        /* JADX WARN: Type inference failed for: r11v20 */
                        /* JADX WARN: Type inference failed for: r11v21 */
                        /* JADX WARN: Type inference failed for: r11v22 */
                        /* JADX WARN: Type inference failed for: r11v29 */
                        /* JADX WARN: Type inference failed for: r11v3, types: [a.y3, java.lang.Object] */
                        /* JADX WARN: Type inference failed for: r11v36 */
                        /* JADX WARN: Type inference failed for: r11v37 */
                        /* JADX WARN: Type inference failed for: r11v51 */
                        /* JADX WARN: Type inference failed for: r11v60 */
                        /* JADX WARN: Type inference failed for: r11v61 */
                        /* JADX WARN: Type inference failed for: r11v62 */
                        /* JADX WARN: Type inference failed for: r11v63 */
                        /* JADX WARN: Type inference failed for: r11v64 */
                        /* JADX WARN: Type inference failed for: r11v7 */
                        /* JADX WARN: Type inference failed for: r11v8 */
                        /* JADX WARN: Type inference failed for: r13v15, types: [long] */
                        /* JADX WARN: Type inference failed for: r14v6, types: [org.json.JSONObject] */
                        /* JADX WARN: Type inference failed for: r17v0 */
                        /* JADX WARN: Type inference failed for: r17v1 */
                        /* JADX WARN: Type inference failed for: r17v2 */
                        /* JADX WARN: Type inference failed for: r17v3 */
                        /* JADX WARN: Type inference failed for: r17v4 */
                        /* JADX WARN: Type inference failed for: r18v1 */
                        /* JADX WARN: Type inference failed for: r18v2 */
                        /* JADX WARN: Type inference failed for: r18v3 */
                        /* JADX WARN: Type inference failed for: r19v0 */
                        /* JADX WARN: Type inference failed for: r19v1 */
                        /* JADX WARN: Type inference failed for: r19v13 */
                        /* JADX WARN: Type inference failed for: r19v14 */
                        /* JADX WARN: Type inference failed for: r19v15 */
                        /* JADX WARN: Type inference failed for: r19v16 */
                        /* JADX WARN: Type inference failed for: r19v2 */
                        /* JADX WARN: Type inference failed for: r19v3 */
                        /* JADX WARN: Type inference failed for: r19v4 */
                        /* JADX WARN: Type inference failed for: r19v5 */
                        /* JADX WARN: Type inference failed for: r19v6 */
                        /* JADX WARN: Type inference failed for: r19v8 */
                        /* JADX WARN: Type inference failed for: r1v10 */
                        /* JADX WARN: Type inference failed for: r1v11 */
                        /* JADX WARN: Type inference failed for: r1v15, types: [a.y3] */
                        /* JADX WARN: Type inference failed for: r1v16 */
                        /* JADX WARN: Type inference failed for: r1v17 */
                        /* JADX WARN: Type inference failed for: r1v18 */
                        /* JADX WARN: Type inference failed for: r1v19 */
                        /* JADX WARN: Type inference failed for: r1v20 */
                        /* JADX WARN: Type inference failed for: r1v21 */
                        /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.String] */
                        /* JADX WARN: Type inference failed for: r1v27 */
                        /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
                        /* JADX WARN: Type inference failed for: r1v65 */
                        /* JADX WARN: Type inference failed for: r1v66 */
                        /* JADX WARN: Type inference failed for: r1v67 */
                        /* JADX WARN: Type inference failed for: r1v68 */
                        /* JADX WARN: Type inference failed for: r1v69 */
                        /* JADX WARN: Type inference failed for: r1v70 */
                        /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.String] */
                        /* JADX WARN: Type inference failed for: r3v42, types: [org.json.JSONObject] */
                        /* JADX WARN: Type inference failed for: r52v1 */
                        /* JADX WARN: Type inference failed for: r52v2 */
                        /* JADX WARN: Type inference failed for: r52v3 */
                        /* JADX WARN: Type inference failed for: r52v4 */
                        /* JADX WARN: Type inference failed for: r52v5 */
                        /* JADX WARN: Type inference failed for: r52v6 */
                        /* JADX WARN: Type inference failed for: r52v7 */
                        /* JADX WARN: Type inference failed for: r5v30, types: [java.lang.String] */
                        /* JADX WARN: Type inference failed for: r6v10 */
                        /* JADX WARN: Type inference failed for: r6v14 */
                        /* JADX WARN: Type inference failed for: r6v15 */
                        /* JADX WARN: Type inference failed for: r6v18, types: [java.io.File] */
                        /* JADX WARN: Type inference failed for: r6v28 */
                        /* JADX WARN: Type inference failed for: r6v30, types: [java.lang.String] */
                        /* JADX WARN: Type inference failed for: r6v34 */
                        /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.String] */
                        /* JADX WARN: Type inference failed for: r6v57 */
                        /* JADX WARN: Type inference failed for: r6v58 */
                        /* JADX WARN: Type inference failed for: r6v8 */
                        /* JADX WARN: Type inference failed for: r7v11 */
                        /* JADX WARN: Type inference failed for: r7v12 */
                        /* JADX WARN: Type inference failed for: r7v13 */
                        /* JADX WARN: Type inference failed for: r7v29 */
                        /* JADX WARN: Type inference failed for: r7v3, types: [android.content.Context] */
                        /* JADX WARN: Type inference failed for: r7v30, types: [android.content.Context] */
                        /* JADX WARN: Type inference failed for: r7v50 */
                        /* JADX WARN: Type inference failed for: r7v51 */
                        /* JADX WARN: Type inference failed for: r7v52 */
                        /* JADX WARN: Type inference failed for: r7v53 */
                        /* JADX WARN: Type inference failed for: r7v54 */
                        /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.String] */
                        /* JADX WARN: Type inference failed for: r8v10 */
                        /* JADX WARN: Type inference failed for: r8v11, types: [long] */
                        /* JADX WARN: Type inference failed for: r8v12 */
                        /* JADX WARN: Type inference failed for: r8v23, types: [java.lang.String] */
                        /* JADX WARN: Type inference failed for: r8v24 */
                        /* JADX WARN: Type inference failed for: r8v25 */
                        /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.String] */
                        /* JADX WARN: Type inference failed for: r8v32 */
                        /* JADX WARN: Type inference failed for: r8v33 */
                        /* JADX WARN: Type inference failed for: r8v5 */
                        /* JADX WARN: Type inference failed for: r8v9 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            Object dVar;
                            String str3;
                            Context context;
                            String str4;
                            Object obj;
                            z zVar;
                            x3 x3Var;
                            String str5;
                            ?? r11;
                            ?? r8;
                            ?? r7;
                            ?? r6;
                            ?? r1;
                            z3 z3Var;
                            String simpleName;
                            boolean z2;
                            ?? r12;
                            Context context2;
                            ?? r9;
                            ?? r2;
                            y3 y3Var;
                            File file4;
                            String str6;
                            ?? r10;
                            int length;
                            ?? r13;
                            ?? r3;
                            long[] jArr;
                            ?? r14;
                            Context context3;
                            y3 y3Var2;
                            String str7;
                            x3 x3Var2;
                            Context context4;
                            y3 y3Var3;
                            String strS;
                            String str8;
                            ?? r52;
                            ?? r53;
                            String str9;
                            String string;
                            Context context5 = applicationContext;
                            File file5 = file3;
                            String str10 = str2;
                            n3 n3Var2 = n3Var;
                            String str11 = str;
                            long j2 = jCurrentTimeMillis;
                            g4 g4Var2 = g4.f151a;
                            t.e.b(context5);
                            String str12 = "failed:";
                            String str13 = ":no-result:";
                            ?? r17 = "crewcore.v3.interop";
                            Object obj2 = "key";
                            ?? r19 = "fault";
                            String str14 = ":";
                            String str15 = "peakResidentKb";
                            y3 y3Var4 = y3.f604a;
                            String str16 = "elapsedMs";
                            String str17 = "stage";
                            z zVar2 = new z(4, file5);
                            k5.a(file5);
                            try {
                                x3 x3Var3 = new x3(context5, zVar2);
                                x3Var3.a();
                                x3Var3.start();
                                dVar = x3Var3;
                            } catch (Throwable th) {
                                dVar = new i.d(th);
                            }
                            boolean z3 = dVar instanceof i.d;
                            Object obj3 = dVar;
                            if (z3) {
                                obj3 = null;
                            }
                            x3 x3Var4 = (x3) obj3;
                            String str18 = "status";
                            try {
                                g4.b(context5);
                                File file6 = new File(context5.getFilesDir(), "interop-generated");
                                try {
                                    File file7 = new File(file6, str10 + ".work");
                                    if (!file7.exists()) {
                                        str3 = ".work";
                                        File file8 = new File(file7, "inputs");
                                        file8.mkdirs();
                                        zVar2.c("generate:start:key=" + str10);
                                        file4 = new File(file8, "libil2cpp.so");
                                        File file9 = new File(file8, "global-metadata.dat");
                                        if (g4.a(n3Var2.f314c, "lib/arm64-v8a/libil2cpp.so", file4).equals(n3Var2.f312a)) {
                                            str13 = ":no-result:";
                                            context = context5;
                                            str4 = str10;
                                            zVar = zVar2;
                                            x3Var = x3Var4;
                                            str5 = str14;
                                            obj = "interop-generated";
                                            throw new z3("inputs-changed");
                                        }
                                        str13 = ":no-result:";
                                        context = context5;
                                        str4 = str10;
                                        zVar = zVar2;
                                        x3Var = x3Var4;
                                        str5 = str14;
                                        obj = "interop-generated";
                                        throw new z3("inputs-changed");
                                    }
                                    try {
                                        try {
                                            try {
                                                p.j.D(file7);
                                                str3 = ".work";
                                                try {
                                                    File file10 = new File(file7, "inputs");
                                                    file10.mkdirs();
                                                    zVar2.c("generate:start:key=" + str10);
                                                    file4 = new File(file10, "libil2cpp.so");
                                                    File file11 = new File(file10, "global-metadata.dat");
                                                    if (g4.a(n3Var2.f314c, "lib/arm64-v8a/libil2cpp.so", file4).equals(n3Var2.f312a) || !g4.a(n3Var2.f315d, "assets/bin/Data/Managed/Metadata/global-metadata.dat", file11).equals(n3Var2.f313b)) {
                                                        str13 = ":no-result:";
                                                        context = context5;
                                                        str4 = str10;
                                                        zVar = zVar2;
                                                        x3Var = x3Var4;
                                                        str5 = str14;
                                                        obj = "interop-generated";
                                                        try {
                                                            throw new z3("inputs-changed");
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                        }
                                                    } else {
                                                        File file12 = new File(new File(file5, "BepInEx"), "unity-libs");
                                                        File file13 = new File(file7, "dummy");
                                                        File file14 = new File(file7, "out");
                                                        long[] jArr2 = new long[4];
                                                        int i4 = 1;
                                                        y3Var4 = y3Var4;
                                                        while (true) {
                                                            File file15 = file11;
                                                            n3 n3Var3 = n3Var2;
                                                            ?? r15 = "libil2cpp";
                                                            long[] jArr3 = jArr2;
                                                            if (i4 < 3) {
                                                                if (i4 == 1) {
                                                                    try {
                                                                        y3Var2 = y3.f605b;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        str13 = str13;
                                                                        y3Var = y3Var4;
                                                                        context2 = context5;
                                                                        str4 = str10;
                                                                        zVar = zVar2;
                                                                        x3Var = x3Var4;
                                                                        str12 = str12;
                                                                        r9 = r17;
                                                                        r2 = obj2;
                                                                        str5 = str14;
                                                                        r12 = y3Var;
                                                                        r8 = "interop-generated";
                                                                        r1 = r2;
                                                                        r6 = r9;
                                                                        r7 = context2;
                                                                        r11 = r12;
                                                                        if (th instanceof z3) {
                                                                            z3Var = th;
                                                                        } else {
                                                                            z3Var = null;
                                                                        }
                                                                        if (z3Var != null) {
                                                                            simpleName = th.getClass().getSimpleName();
                                                                        } else {
                                                                            simpleName = th.getClass().getSimpleName();
                                                                        }
                                                                        zVar.c("generate:failed:stage=" + r11 + str5 + simpleName);
                                                                        if (x3Var != null) {
                                                                            x3Var.c(null);
                                                                        }
                                                                        if (g4.f153c) {
                                                                            z2 = true;
                                                                        } else {
                                                                            z2 = true;
                                                                        }
                                                                        if (z2) {
                                                                            t.e.e(str4, r1);
                                                                            r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                        } else {
                                                                            t.e.e(str4, r1);
                                                                            r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                        }
                                                                        p.j.D(new File(new File(r7.getFilesDir(), (String) r8), str4 + str3));
                                                                        g4.d(new b4(str4, r11, simpleName));
                                                                        if (x3Var == null) {
                                                                            return;
                                                                        }
                                                                    }
                                                                } else {
                                                                    y3Var2 = y3.f606c;
                                                                }
                                                                if (x3Var4 != null) {
                                                                    try {
                                                                        x3Var4.f554c = i4;
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        str13 = str13;
                                                                        context2 = context5;
                                                                        str4 = str10;
                                                                        zVar = zVar2;
                                                                        x3Var = x3Var4;
                                                                        str12 = str12;
                                                                        r9 = r17;
                                                                        r2 = obj2;
                                                                        str5 = str14;
                                                                        r12 = y3Var2;
                                                                        r8 = "interop-generated";
                                                                        r1 = r2;
                                                                        r6 = r9;
                                                                        r7 = context2;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                File file16 = file14;
                                                                try {
                                                                    g4.d(new d4(str10, y3Var2, j2));
                                                                    y3Var4 = y3Var2;
                                                                    try {
                                                                        StringBuilder sb = new StringBuilder();
                                                                        long j3 = j2;
                                                                        sb.append("p");
                                                                        sb.append(i4);
                                                                        File file17 = new File(file7, sb.toString());
                                                                        file17.mkdirs();
                                                                        if (x3Var4 != null) {
                                                                            x3Var4.f556e = file17;
                                                                        }
                                                                        File file18 = new File(file17, "result.json");
                                                                        JSONObject jSONObjectPut = new JSONObject().put("phase", i4).put("libil2cpp", file4.getAbsolutePath()).put("metadata", file15.getAbsolutePath()).put("unityVersion", str11).put("unityLibsDir", file12.getAbsolutePath()).put("dummyDir", file13.getAbsolutePath()).put("outputDir", file16.getAbsolutePath()).put("resultPath", file18.getAbsolutePath());
                                                                        File file19 = new File(file17, "interopgen-request.json");
                                                                        String string2 = jSONObjectPut.toString();
                                                                        t.e.d(string2, "toString(...)");
                                                                        p.j.J(file19, string2, y.a.f1571a);
                                                                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                                                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                                                        g4.e(context5, str10, file17, file18);
                                                                        String str19 = str11;
                                                                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                                        if (file18.isFile()) {
                                                                            str7 = str10;
                                                                            try {
                                                                                try {
                                                                                    ?? jSONObject = new JSONObject(p.j.H(file18, y.a.f1571a));
                                                                                    String str20 = str18;
                                                                                    boolean zA = t.e.a(jSONObject.optString(str20), "ok");
                                                                                    String strOptString = jSONObject.optString(str20);
                                                                                    String str21 = str17;
                                                                                    String strOptString2 = jSONObject.optString(str21);
                                                                                    File file20 = file7;
                                                                                    int iOptInt = jSONObject.optInt("count");
                                                                                    str18 = str20;
                                                                                    x3Var2 = x3Var4;
                                                                                    String str22 = str16;
                                                                                    z zVar3 = zVar2;
                                                                                    try {
                                                                                        long jOptLong = jSONObject.optLong(str22);
                                                                                        String str23 = str15;
                                                                                        context5 = context5;
                                                                                        try {
                                                                                            long jOptLong2 = jSONObject.optLong(str23);
                                                                                            str13 = str13;
                                                                                            try {
                                                                                                long jOptLong3 = jSONObject.optLong("cpuMs", -1L);
                                                                                                ?? r4 = r19;
                                                                                                String strOptString3 = jSONObject.optString(r4);
                                                                                                t.e.b(strOptString3);
                                                                                                try {
                                                                                                    try {
                                                                                                        if (strOptString3.length() > 0) {
                                                                                                            ?? r54 = r4;
                                                                                                            try {
                                                                                                                r52 = r54;
                                                                                                                if (!strOptString3.equals("null")) {
                                                                                                                    r53 = r54;
                                                                                                                }
                                                                                                                if (strOptString3 != null) {
                                                                                                                    StringBuilder sb2 = new StringBuilder();
                                                                                                                    str9 = str21;
                                                                                                                    sb2.append(":fault=");
                                                                                                                    sb2.append(strOptString3);
                                                                                                                    string = sb2.toString();
                                                                                                                    if (string == null) {
                                                                                                                    }
                                                                                                                    StringBuilder sb3 = new StringBuilder();
                                                                                                                    sb3.append("phase");
                                                                                                                    sb3.append(i4);
                                                                                                                    str5 = str14;
                                                                                                                    sb3.append(str5);
                                                                                                                    sb3.append(strOptString);
                                                                                                                    sb3.append(":stage=");
                                                                                                                    sb3.append(strOptString2);
                                                                                                                    sb3.append(":count=");
                                                                                                                    sb3.append(iOptInt);
                                                                                                                    sb3.append(":ms=");
                                                                                                                    sb3.append(jOptLong);
                                                                                                                    sb3.append(":peakKb=");
                                                                                                                    sb3.append(jOptLong2);
                                                                                                                    sb3.append(":cpuMs=");
                                                                                                                    sb3.append(jOptLong3);
                                                                                                                    sb3.append(":wallMs=");
                                                                                                                    sb3.append(jElapsedRealtime2);
                                                                                                                    sb3.append(string);
                                                                                                                    zVar = zVar3;
                                                                                                                    zVar.c(sb3.toString());
                                                                                                                    if (zA) {
                                                                                                                        throw new z3("phase" + i4 + str5 + jSONObject.optString(str9) + str5 + jSONObject.optString(r53));
                                                                                                                    }
                                                                                                                    int i5 = (i4 - 1) * 2;
                                                                                                                    jArr3[i5] = jSONObject.optLong(str22);
                                                                                                                    jArr3[i5 + 1] = jSONObject.optLong(str23);
                                                                                                                    if (i4 == 1) {
                                                                                                                        p.j.D(file10);
                                                                                                                    }
                                                                                                                    i4++;
                                                                                                                    zVar2 = zVar;
                                                                                                                    str16 = str22;
                                                                                                                    str14 = str5;
                                                                                                                    context5 = context5;
                                                                                                                    file7 = file20;
                                                                                                                    file11 = file15;
                                                                                                                    n3Var2 = n3Var3;
                                                                                                                    jArr2 = jArr3;
                                                                                                                    file14 = file16;
                                                                                                                    j2 = j3;
                                                                                                                    x3Var4 = x3Var2;
                                                                                                                    str11 = str19;
                                                                                                                    str13 = str13;
                                                                                                                    r19 = r53;
                                                                                                                    str17 = str9;
                                                                                                                    str15 = str23;
                                                                                                                    str10 = str7;
                                                                                                                    y3Var4 = y3Var4;
                                                                                                                } else {
                                                                                                                    str9 = str21;
                                                                                                                }
                                                                                                                string = "";
                                                                                                                StringBuilder sb4 = new StringBuilder();
                                                                                                                sb4.append("phase");
                                                                                                                sb4.append(i4);
                                                                                                                str5 = str14;
                                                                                                                sb4.append(str5);
                                                                                                                sb4.append(strOptString);
                                                                                                                sb4.append(":stage=");
                                                                                                                sb4.append(strOptString2);
                                                                                                                sb4.append(":count=");
                                                                                                                sb4.append(iOptInt);
                                                                                                                sb4.append(":ms=");
                                                                                                                sb4.append(jOptLong);
                                                                                                                sb4.append(":peakKb=");
                                                                                                                sb4.append(jOptLong2);
                                                                                                                sb4.append(":cpuMs=");
                                                                                                                sb4.append(jOptLong3);
                                                                                                                sb4.append(":wallMs=");
                                                                                                                sb4.append(jElapsedRealtime2);
                                                                                                                sb4.append(string);
                                                                                                                zVar = zVar3;
                                                                                                                zVar.c(sb4.toString());
                                                                                                                if (zA) {
                                                                                                                    throw new z3("phase" + i4 + str5 + jSONObject.optString(str9) + str5 + jSONObject.optString(r53));
                                                                                                                }
                                                                                                                int i6 = (i4 - 1) * 2;
                                                                                                                jArr3[i6] = jSONObject.optLong(str22);
                                                                                                                jArr3[i6 + 1] = jSONObject.optLong(str23);
                                                                                                                if (i4 == 1) {
                                                                                                                    p.j.D(file10);
                                                                                                                }
                                                                                                                i4++;
                                                                                                                zVar2 = zVar;
                                                                                                                str16 = str22;
                                                                                                                str14 = str5;
                                                                                                                context5 = context5;
                                                                                                                file7 = file20;
                                                                                                                file11 = file15;
                                                                                                                n3Var2 = n3Var3;
                                                                                                                jArr2 = jArr3;
                                                                                                                file14 = file16;
                                                                                                                j2 = j3;
                                                                                                                x3Var4 = x3Var2;
                                                                                                                str11 = str19;
                                                                                                                str13 = str13;
                                                                                                                r19 = r53;
                                                                                                                str17 = str9;
                                                                                                                str15 = str23;
                                                                                                                str10 = str7;
                                                                                                                y3Var4 = y3Var4;
                                                                                                            } catch (Throwable th5) {
                                                                                                                th = th5;
                                                                                                                str5 = str14;
                                                                                                                context4 = context5;
                                                                                                                y3Var3 = y3Var4;
                                                                                                                zVar = zVar3;
                                                                                                                r8 = "interop-generated";
                                                                                                                str4 = str7;
                                                                                                                x3Var = x3Var2;
                                                                                                                r1 = obj2;
                                                                                                                r6 = r17;
                                                                                                                r7 = context4;
                                                                                                                r11 = y3Var3;
                                                                                                                if (th instanceof z3) {
                                                                                                                    z3Var = th;
                                                                                                                } else {
                                                                                                                    z3Var = null;
                                                                                                                }
                                                                                                                if (z3Var != null) {
                                                                                                                    simpleName = th.getClass().getSimpleName();
                                                                                                                } else {
                                                                                                                    simpleName = th.getClass().getSimpleName();
                                                                                                                }
                                                                                                                zVar.c("generate:failed:stage=" + r11 + str5 + simpleName);
                                                                                                                if (x3Var != null) {
                                                                                                                    x3Var.c(null);
                                                                                                                }
                                                                                                                if (g4.f153c) {
                                                                                                                    z2 = true;
                                                                                                                } else {
                                                                                                                    z2 = true;
                                                                                                                }
                                                                                                                if (z2) {
                                                                                                                    t.e.e(str4, r1);
                                                                                                                    r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                                                } else {
                                                                                                                    t.e.e(str4, r1);
                                                                                                                    r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                                                }
                                                                                                                p.j.D(new File(new File(r7.getFilesDir(), (String) r8), str4 + str3));
                                                                                                                g4.d(new b4(str4, r11, simpleName));
                                                                                                                if (x3Var == null) {
                                                                                                                    return;
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            r52 = r4;
                                                                                                        }
                                                                                                        if (strOptString3 != null) {
                                                                                                            StringBuilder sb5 = new StringBuilder();
                                                                                                            str9 = str21;
                                                                                                            sb5.append(":fault=");
                                                                                                            sb5.append(strOptString3);
                                                                                                            string = sb5.toString();
                                                                                                            if (string == null) {
                                                                                                            }
                                                                                                            StringBuilder sb6 = new StringBuilder();
                                                                                                            sb6.append("phase");
                                                                                                            sb6.append(i4);
                                                                                                            str5 = str14;
                                                                                                            sb6.append(str5);
                                                                                                            sb6.append(strOptString);
                                                                                                            sb6.append(":stage=");
                                                                                                            sb6.append(strOptString2);
                                                                                                            sb6.append(":count=");
                                                                                                            sb6.append(iOptInt);
                                                                                                            sb6.append(":ms=");
                                                                                                            sb6.append(jOptLong);
                                                                                                            sb6.append(":peakKb=");
                                                                                                            sb6.append(jOptLong2);
                                                                                                            sb6.append(":cpuMs=");
                                                                                                            sb6.append(jOptLong3);
                                                                                                            sb6.append(":wallMs=");
                                                                                                            sb6.append(jElapsedRealtime2);
                                                                                                            sb6.append(string);
                                                                                                            zVar = zVar3;
                                                                                                            zVar.c(sb6.toString());
                                                                                                            if (zA) {
                                                                                                                throw new z3("phase" + i4 + str5 + jSONObject.optString(str9) + str5 + jSONObject.optString(r53));
                                                                                                            }
                                                                                                            int i7 = (i4 - 1) * 2;
                                                                                                            jArr3[i7] = jSONObject.optLong(str22);
                                                                                                            jArr3[i7 + 1] = jSONObject.optLong(str23);
                                                                                                            if (i4 == 1) {
                                                                                                                p.j.D(file10);
                                                                                                            }
                                                                                                            i4++;
                                                                                                            zVar2 = zVar;
                                                                                                            str16 = str22;
                                                                                                            str14 = str5;
                                                                                                            context5 = context5;
                                                                                                            file7 = file20;
                                                                                                            file11 = file15;
                                                                                                            n3Var2 = n3Var3;
                                                                                                            jArr2 = jArr3;
                                                                                                            file14 = file16;
                                                                                                            j2 = j3;
                                                                                                            x3Var4 = x3Var2;
                                                                                                            str11 = str19;
                                                                                                            str13 = str13;
                                                                                                            r19 = r53;
                                                                                                            str17 = str9;
                                                                                                            str15 = str23;
                                                                                                            str10 = str7;
                                                                                                            y3Var4 = y3Var4;
                                                                                                        } else {
                                                                                                            str9 = str21;
                                                                                                        }
                                                                                                        zVar.c(sb6.toString());
                                                                                                        if (zA) {
                                                                                                            throw new z3("phase" + i4 + str5 + jSONObject.optString(str9) + str5 + jSONObject.optString(r53));
                                                                                                        }
                                                                                                        int i8 = (i4 - 1) * 2;
                                                                                                        jArr3[i8] = jSONObject.optLong(str22);
                                                                                                        jArr3[i8 + 1] = jSONObject.optLong(str23);
                                                                                                        if (i4 == 1) {
                                                                                                            p.j.D(file10);
                                                                                                        }
                                                                                                        i4++;
                                                                                                        zVar2 = zVar;
                                                                                                        str16 = str22;
                                                                                                        str14 = str5;
                                                                                                        context5 = context5;
                                                                                                        file7 = file20;
                                                                                                        file11 = file15;
                                                                                                        n3Var2 = n3Var3;
                                                                                                        jArr2 = jArr3;
                                                                                                        file14 = file16;
                                                                                                        j2 = j3;
                                                                                                        x3Var4 = x3Var2;
                                                                                                        str11 = str19;
                                                                                                        str13 = str13;
                                                                                                        r19 = r53;
                                                                                                        str17 = str9;
                                                                                                        str15 = str23;
                                                                                                        str10 = str7;
                                                                                                        y3Var4 = y3Var4;
                                                                                                    } catch (Throwable th6) {
                                                                                                        th = th6;
                                                                                                        context4 = context5;
                                                                                                        y3Var3 = y3Var4;
                                                                                                        r8 = "interop-generated";
                                                                                                        str4 = str7;
                                                                                                        x3Var = x3Var2;
                                                                                                        r1 = obj2;
                                                                                                        r6 = r17;
                                                                                                        r7 = context4;
                                                                                                        r11 = y3Var3;
                                                                                                        if (th instanceof z3) {
                                                                                                            z3Var = th;
                                                                                                        } else {
                                                                                                            z3Var = null;
                                                                                                        }
                                                                                                        if (z3Var != null) {
                                                                                                            simpleName = th.getClass().getSimpleName();
                                                                                                        } else {
                                                                                                            simpleName = th.getClass().getSimpleName();
                                                                                                        }
                                                                                                        zVar.c("generate:failed:stage=" + r11 + str5 + simpleName);
                                                                                                        if (x3Var != null) {
                                                                                                            x3Var.c(null);
                                                                                                        }
                                                                                                        if (g4.f153c) {
                                                                                                            z2 = true;
                                                                                                        } else {
                                                                                                            z2 = true;
                                                                                                        }
                                                                                                        if (z2) {
                                                                                                            t.e.e(str4, r1);
                                                                                                            r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                                        } else {
                                                                                                            t.e.e(str4, r1);
                                                                                                            r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                                        }
                                                                                                        p.j.D(new File(new File(r7.getFilesDir(), (String) r8), str4 + str3));
                                                                                                        g4.d(new b4(str4, r11, simpleName));
                                                                                                        if (x3Var == null) {
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                    sb6.append(str5);
                                                                                                    sb6.append(strOptString);
                                                                                                    sb6.append(":stage=");
                                                                                                    sb6.append(strOptString2);
                                                                                                    sb6.append(":count=");
                                                                                                    sb6.append(iOptInt);
                                                                                                    sb6.append(":ms=");
                                                                                                    sb6.append(jOptLong);
                                                                                                    sb6.append(":peakKb=");
                                                                                                    sb6.append(jOptLong2);
                                                                                                    sb6.append(":cpuMs=");
                                                                                                    sb6.append(jOptLong3);
                                                                                                    sb6.append(":wallMs=");
                                                                                                    sb6.append(jElapsedRealtime2);
                                                                                                    sb6.append(string);
                                                                                                    zVar = zVar3;
                                                                                                } catch (Throwable th7) {
                                                                                                    th = th7;
                                                                                                    zVar = zVar3;
                                                                                                    context4 = context5;
                                                                                                    y3Var3 = y3Var4;
                                                                                                    r8 = "interop-generated";
                                                                                                    str4 = str7;
                                                                                                    x3Var = x3Var2;
                                                                                                    r1 = obj2;
                                                                                                    r6 = r17;
                                                                                                    r7 = context4;
                                                                                                    r11 = y3Var3;
                                                                                                    if (th instanceof z3) {
                                                                                                        z3Var = th;
                                                                                                    } else {
                                                                                                        z3Var = null;
                                                                                                    }
                                                                                                    if (z3Var != null) {
                                                                                                        simpleName = th.getClass().getSimpleName();
                                                                                                    } else {
                                                                                                        simpleName = th.getClass().getSimpleName();
                                                                                                    }
                                                                                                    zVar.c("generate:failed:stage=" + r11 + str5 + simpleName);
                                                                                                    if (x3Var != null) {
                                                                                                        x3Var.c(null);
                                                                                                    }
                                                                                                    if (g4.f153c) {
                                                                                                        z2 = true;
                                                                                                    } else {
                                                                                                        z2 = true;
                                                                                                    }
                                                                                                    if (z2) {
                                                                                                        t.e.e(str4, r1);
                                                                                                        r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                                    } else {
                                                                                                        t.e.e(str4, r1);
                                                                                                        r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                                    }
                                                                                                    p.j.D(new File(new File(r7.getFilesDir(), (String) r8), str4 + str3));
                                                                                                    g4.d(new b4(str4, r11, simpleName));
                                                                                                    if (x3Var == null) {
                                                                                                        return;
                                                                                                    }
                                                                                                }
                                                                                                strOptString3 = null;
                                                                                                r53 = r52;
                                                                                                string = "";
                                                                                                StringBuilder sb7 = new StringBuilder();
                                                                                                sb7.append("phase");
                                                                                                sb7.append(i4);
                                                                                                str5 = str14;
                                                                                            } catch (Throwable th8) {
                                                                                                th = th8;
                                                                                                str5 = str14;
                                                                                                zVar = zVar3;
                                                                                                context4 = context5;
                                                                                                y3Var3 = y3Var4;
                                                                                                r8 = "interop-generated";
                                                                                                str4 = str7;
                                                                                                x3Var = x3Var2;
                                                                                                r1 = obj2;
                                                                                                r6 = r17;
                                                                                                r7 = context4;
                                                                                                r11 = y3Var3;
                                                                                                if (th instanceof z3) {
                                                                                                    z3Var = th;
                                                                                                } else {
                                                                                                    z3Var = null;
                                                                                                }
                                                                                                if (z3Var != null) {
                                                                                                    simpleName = th.getClass().getSimpleName();
                                                                                                } else {
                                                                                                    simpleName = th.getClass().getSimpleName();
                                                                                                }
                                                                                                zVar.c("generate:failed:stage=" + r11 + str5 + simpleName);
                                                                                                if (x3Var != null) {
                                                                                                    x3Var.c(null);
                                                                                                }
                                                                                                if (g4.f153c) {
                                                                                                    z2 = true;
                                                                                                } else {
                                                                                                    z2 = true;
                                                                                                }
                                                                                                if (z2) {
                                                                                                    t.e.e(str4, r1);
                                                                                                    r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                                } else {
                                                                                                    t.e.e(str4, r1);
                                                                                                    r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                                }
                                                                                                p.j.D(new File(new File(r7.getFilesDir(), (String) r8), str4 + str3));
                                                                                                g4.d(new b4(str4, r11, simpleName));
                                                                                                if (x3Var == null) {
                                                                                                    return;
                                                                                                }
                                                                                            }
                                                                                        } catch (Throwable th9) {
                                                                                            th = th9;
                                                                                            str13 = str13;
                                                                                        }
                                                                                    } catch (Throwable th10) {
                                                                                        th = th10;
                                                                                        str13 = str13;
                                                                                        context5 = context5;
                                                                                    }
                                                                                } catch (Throwable th11) {
                                                                                    th = th11;
                                                                                    zVar = zVar2;
                                                                                    x3Var2 = x3Var4;
                                                                                    str5 = str14;
                                                                                    context4 = context5;
                                                                                    y3Var3 = y3Var4;
                                                                                    r8 = "interop-generated";
                                                                                    str4 = str7;
                                                                                    x3Var = x3Var2;
                                                                                    r1 = obj2;
                                                                                    r6 = r17;
                                                                                    r7 = context4;
                                                                                    r11 = y3Var3;
                                                                                    if (th instanceof z3) {
                                                                                        z3Var = th;
                                                                                    } else {
                                                                                        z3Var = null;
                                                                                    }
                                                                                    if (z3Var != null) {
                                                                                        simpleName = th.getClass().getSimpleName();
                                                                                    } else {
                                                                                        simpleName = th.getClass().getSimpleName();
                                                                                    }
                                                                                    zVar.c("generate:failed:stage=" + r11 + str5 + simpleName);
                                                                                    if (x3Var != null) {
                                                                                        x3Var.c(null);
                                                                                    }
                                                                                    if (g4.f153c) {
                                                                                        z2 = true;
                                                                                    } else {
                                                                                        z2 = true;
                                                                                    }
                                                                                    if (z2) {
                                                                                        t.e.e(str4, r1);
                                                                                        r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                    } else {
                                                                                        t.e.e(str4, r1);
                                                                                        r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                    }
                                                                                    p.j.D(new File(new File(r7.getFilesDir(), (String) r8), str4 + str3));
                                                                                    g4.d(new b4(str4, r11, simpleName));
                                                                                    if (x3Var == null) {
                                                                                        return;
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th12) {
                                                                                th = th12;
                                                                            }
                                                                        } else {
                                                                            try {
                                                                                File file21 = new File(file17, "boot-report.txt");
                                                                                if (!file21.isFile()) {
                                                                                    file21 = null;
                                                                                }
                                                                                String string3 = file21 != null ? y.i.L(y.r.g(p.j.H(file21, y.a.f1571a), '\n', ' ')).toString() : null;
                                                                                File file22 = new File(file17, "host.log");
                                                                                if (!file22.isFile()) {
                                                                                    file22 = null;
                                                                                }
                                                                                if (file22 != null) {
                                                                                    ArrayList arrayListG = p.j.G(file22);
                                                                                    ArrayList arrayList = new ArrayList();
                                                                                    int size = arrayListG.size();
                                                                                    int i9 = 0;
                                                                                    while (i9 < size) {
                                                                                        int i10 = size;
                                                                                        Object obj4 = arrayListG.get(i9);
                                                                                        int i11 = i9 + 1;
                                                                                        String str24 = (String) obj4;
                                                                                        ArrayList arrayList2 = arrayListG;
                                                                                        str6 = str10;
                                                                                        try {
                                                                                            if (y.r.i(str24, "status=", false) || y.r.i(str24, "chainloaderFault=", false) || y.r.i(str24, "arch=", false)) {
                                                                                                arrayList.add(obj4);
                                                                                            }
                                                                                            size = i10;
                                                                                            i9 = i11;
                                                                                            arrayListG = arrayList2;
                                                                                            str10 = str6;
                                                                                        } catch (Throwable th13) {
                                                                                            th = th13;
                                                                                            str13 = str13;
                                                                                            context3 = context5;
                                                                                            zVar = zVar2;
                                                                                            x3Var = x3Var4;
                                                                                            str5 = str14;
                                                                                            r14 = y3Var4;
                                                                                            r8 = "interop-generated";
                                                                                            str4 = str6;
                                                                                            r1 = obj2;
                                                                                            r6 = r17;
                                                                                            r7 = context3;
                                                                                            r11 = r14;
                                                                                            if (th instanceof z3) {
                                                                                                z3Var = th;
                                                                                            } else {
                                                                                                z3Var = null;
                                                                                            }
                                                                                            if (z3Var != null) {
                                                                                                simpleName = th.getClass().getSimpleName();
                                                                                            } else {
                                                                                                simpleName = th.getClass().getSimpleName();
                                                                                            }
                                                                                            zVar.c("generate:failed:stage=" + r11 + str5 + simpleName);
                                                                                            if (x3Var != null) {
                                                                                                x3Var.c(null);
                                                                                            }
                                                                                            if (g4.f153c) {
                                                                                                z2 = true;
                                                                                            } else {
                                                                                                z2 = true;
                                                                                            }
                                                                                            if (z2) {
                                                                                                t.e.e(str4, r1);
                                                                                                r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                            } else {
                                                                                                t.e.e(str4, r1);
                                                                                                r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                            }
                                                                                            p.j.D(new File(new File(r7.getFilesDir(), (String) r8), str4 + str3));
                                                                                            g4.d(new b4(str4, r11, simpleName));
                                                                                            if (x3Var == null) {
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str6 = str10;
                                                                                    strS = j.k.S(arrayList, " ", null, 62);
                                                                                } else {
                                                                                    str6 = str10;
                                                                                    strS = null;
                                                                                }
                                                                                String strC = g4.c(context5, jCurrentTimeMillis2);
                                                                                String str25 = string3 == 0 ? "killed" : string3;
                                                                                if (strS != null) {
                                                                                    str8 = " host[" + strS + "]";
                                                                                    if (str8 == null) {
                                                                                        str8 = "";
                                                                                    }
                                                                                } else {
                                                                                    str8 = "";
                                                                                }
                                                                                if (strC == null) {
                                                                                    strC = "unrecorded";
                                                                                }
                                                                                throw new z3("phase" + i4 + str13 + str25 + str8 + ":wallMs=" + jElapsedRealtime2 + ":exit=" + strC);
                                                                            } catch (Throwable th14) {
                                                                                th = th14;
                                                                                str6 = str10;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th15) {
                                                                        th = th15;
                                                                        str7 = str10;
                                                                    }
                                                                } catch (Throwable th16) {
                                                                    th = th16;
                                                                    str13 = str13;
                                                                    str7 = str10;
                                                                    zVar = zVar2;
                                                                    x3Var2 = x3Var4;
                                                                    str5 = str14;
                                                                    context4 = context5;
                                                                    y3Var3 = y3Var2;
                                                                }
                                                            } else {
                                                                File file23 = file7;
                                                                str13 = str13;
                                                                Context context6 = context5;
                                                                File file24 = file14;
                                                                str6 = str10;
                                                                String str26 = str11;
                                                                long j4 = j2;
                                                                zVar = zVar2;
                                                                x3 x3Var5 = x3Var4;
                                                                str5 = str14;
                                                                try {
                                                                    ?? r5 = y3.f607d;
                                                                    if (x3Var5 != null) {
                                                                        x3Var = x3Var5;
                                                                        try {
                                                                            x3Var.f554c = 0;
                                                                        } catch (Throwable th17) {
                                                                            th = th17;
                                                                            r14 = r5;
                                                                            context3 = context6;
                                                                            r8 = "interop-generated";
                                                                            str4 = str6;
                                                                            r1 = obj2;
                                                                            r6 = r17;
                                                                            r7 = context3;
                                                                            r11 = r14;
                                                                        }
                                                                    } else {
                                                                        x3Var = x3Var5;
                                                                    }
                                                                    try {
                                                                        r10 = j4;
                                                                        str4 = str6;
                                                                        try {
                                                                            g4.d(new d4(str4, r5, r10));
                                                                            r17 = file24;
                                                                            File[] fileArrListFiles = r17.listFiles(new w3());
                                                                            if (fileArrListFiles != null) {
                                                                                try {
                                                                                    length = fileArrListFiles.length;
                                                                                } catch (Throwable th18) {
                                                                                    th = th18;
                                                                                    r13 = r5;
                                                                                    r3 = obj2;
                                                                                    context2 = context6;
                                                                                    r2 = r3;
                                                                                    r9 = r17;
                                                                                    r12 = r13;
                                                                                    r8 = "interop-generated";
                                                                                    r1 = r2;
                                                                                    r6 = r9;
                                                                                    r7 = context2;
                                                                                    r11 = r12;
                                                                                    if (th instanceof z3) {
                                                                                        z3Var = th;
                                                                                    } else {
                                                                                        z3Var = null;
                                                                                    }
                                                                                    if (z3Var != null) {
                                                                                        simpleName = th.getClass().getSimpleName();
                                                                                    } else {
                                                                                        simpleName = th.getClass().getSimpleName();
                                                                                    }
                                                                                    zVar.c("generate:failed:stage=" + r11 + str5 + simpleName);
                                                                                    if (x3Var != null) {
                                                                                        x3Var.c(null);
                                                                                    }
                                                                                    if (g4.f153c) {
                                                                                        z2 = true;
                                                                                    } else {
                                                                                        z2 = true;
                                                                                    }
                                                                                    if (z2) {
                                                                                        t.e.e(str4, r1);
                                                                                        r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                    } else {
                                                                                        t.e.e(str4, r1);
                                                                                        r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                    }
                                                                                    p.j.D(new File(new File(r7.getFilesDir(), (String) r8), str4 + str3));
                                                                                    g4.d(new b4(str4, r11, simpleName));
                                                                                    if (x3Var == null) {
                                                                                        return;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                length = 0;
                                                                            }
                                                                            str12 = "Assembly-CSharp.dll";
                                                                            try {
                                                                                if (!new File((File) r17, "Assembly-CSharp.dll").isFile() || length < 50) {
                                                                                    throw new z3("output-incomplete:" + length);
                                                                                }
                                                                                if (x3Var != null) {
                                                                                    jArr = jArr3;
                                                                                    x3Var.c(jArr);
                                                                                } else {
                                                                                    jArr = jArr3;
                                                                                }
                                                                                File file25 = new File((File) r17, "interop-complete.json");
                                                                                r19 = r5;
                                                                                try {
                                                                                    r5 = obj2;
                                                                                    try {
                                                                                        String string4 = new JSONObject().put("schemaVersion", 1).put(r5, str4).put("libil2cpp", n3Var3.f312a).put("globalMetadata", n3Var3.f313b).put("unityVersion", str26).put("assemblies", length).put("phase1Ms", jArr[0]).put("phase1PeakKb", jArr[1]).put("phase2Ms", jArr[2]).put("phase2PeakKb", jArr[3]).toString();
                                                                                        t.e.d(string4, "toString(...)");
                                                                                        p.j.J(file25, string4, y.a.f1571a);
                                                                                        File file26 = new File(file6, str4);
                                                                                        if (file26.exists()) {
                                                                                            try {
                                                                                                p.j.D(file26);
                                                                                            } catch (Throwable th19) {
                                                                                                th = th19;
                                                                                                r13 = r19;
                                                                                                r3 = r5;
                                                                                                context2 = context6;
                                                                                                r2 = r3;
                                                                                                r9 = r17;
                                                                                                r12 = r13;
                                                                                                r8 = "interop-generated";
                                                                                                r1 = r2;
                                                                                                r6 = r9;
                                                                                                r7 = context2;
                                                                                                r11 = r12;
                                                                                                if (th instanceof z3) {
                                                                                                    z3Var = th;
                                                                                                } else {
                                                                                                    z3Var = null;
                                                                                                }
                                                                                                if (z3Var != null) {
                                                                                                    simpleName = th.getClass().getSimpleName();
                                                                                                } else {
                                                                                                    simpleName = th.getClass().getSimpleName();
                                                                                                }
                                                                                                zVar.c("generate:failed:stage=" + r11 + str5 + simpleName);
                                                                                                if (x3Var != null) {
                                                                                                    x3Var.c(null);
                                                                                                }
                                                                                                if (g4.f153c) {
                                                                                                    z2 = true;
                                                                                                } else {
                                                                                                    z2 = true;
                                                                                                }
                                                                                                if (z2) {
                                                                                                    t.e.e(str4, r1);
                                                                                                    r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                                } else {
                                                                                                    t.e.e(str4, r1);
                                                                                                    r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                                }
                                                                                                p.j.D(new File(new File(r7.getFilesDir(), (String) r8), str4 + str3));
                                                                                                g4.d(new b4(str4, r11, simpleName));
                                                                                                if (x3Var == null) {
                                                                                                    return;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (!r17.renameTo(file26)) {
                                                                                            throw new z3("rename");
                                                                                        }
                                                                                        p.j.D(file23);
                                                                                        try {
                                                                                            r10 = "interop-generated";
                                                                                            try {
                                                                                                File[] fileArrListFiles2 = new File(context6.getFilesDir(), (String) r10).listFiles();
                                                                                                if (fileArrListFiles2 != null) {
                                                                                                    for (File file27 : fileArrListFiles2) {
                                                                                                        if (!t.e.a(file27.getName(), str4)) {
                                                                                                            p.j.D(file27);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                r17 = r17;
                                                                                                r15 = context6;
                                                                                                try {
                                                                                                    r15.getSharedPreferences(r17, 0).edit().putBoolean(str12.concat(str4), false).apply();
                                                                                                    zVar.c("generate:done:assemblies=" + length + ":totalMs=" + ((long) (System.currentTimeMillis() - r10)));
                                                                                                    g4.d(new a4(file26, str4));
                                                                                                    if (x3Var != null) {
                                                                                                        break;
                                                                                                    } else {
                                                                                                        return;
                                                                                                    }
                                                                                                } catch (Throwable th20) {
                                                                                                    th = th20;
                                                                                                    str12 = str12;
                                                                                                    r11 = r19;
                                                                                                    r1 = r5;
                                                                                                    r6 = r17;
                                                                                                    r7 = r15;
                                                                                                    r8 = r10;
                                                                                                    if (th instanceof z3) {
                                                                                                        z3Var = th;
                                                                                                    } else {
                                                                                                        z3Var = null;
                                                                                                    }
                                                                                                    if (z3Var != null) {
                                                                                                        simpleName = th.getClass().getSimpleName();
                                                                                                    } else {
                                                                                                        simpleName = th.getClass().getSimpleName();
                                                                                                    }
                                                                                                    zVar.c("generate:failed:stage=" + r11 + str5 + simpleName);
                                                                                                    if (x3Var != null) {
                                                                                                        x3Var.c(null);
                                                                                                    }
                                                                                                    if (g4.f153c) {
                                                                                                        z2 = true;
                                                                                                    } else {
                                                                                                        z2 = true;
                                                                                                    }
                                                                                                    if (z2) {
                                                                                                        t.e.e(str4, r1);
                                                                                                        r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                                    } else {
                                                                                                        t.e.e(str4, r1);
                                                                                                        r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                                                                    }
                                                                                                    p.j.D(new File(new File(r7.getFilesDir(), (String) r8), str4 + str3));
                                                                                                    g4.d(new b4(str4, r11, simpleName));
                                                                                                    if (x3Var == null) {
                                                                                                        return;
                                                                                                    }
                                                                                                }
                                                                                            } catch (Throwable th21) {
                                                                                                th = th21;
                                                                                                str12 = str12;
                                                                                                r17 = r17;
                                                                                                r15 = context6;
                                                                                            }
                                                                                        } catch (Throwable th22) {
                                                                                            th = th22;
                                                                                            r5 = r5;
                                                                                            r19 = r19;
                                                                                            r15 = context6;
                                                                                            r10 = "interop-generated";
                                                                                        }
                                                                                    } catch (Throwable th23) {
                                                                                        th = th23;
                                                                                        r5 = r5;
                                                                                        r19 = r19;
                                                                                    }
                                                                                } catch (Throwable th24) {
                                                                                    th = th24;
                                                                                    r5 = obj2;
                                                                                    r19 = r19;
                                                                                }
                                                                            } catch (Throwable th25) {
                                                                                th = th25;
                                                                            }
                                                                        } catch (Throwable th26) {
                                                                            th = th26;
                                                                            r19 = r5;
                                                                        }
                                                                        r5 = obj2;
                                                                        r19 = r19;
                                                                        r15 = context6;
                                                                        r10 = "interop-generated";
                                                                    } catch (Throwable th27) {
                                                                        th = th27;
                                                                        r19 = r5;
                                                                        str12 = str12;
                                                                        r17 = r17;
                                                                        r5 = obj2;
                                                                        r15 = context6;
                                                                        r10 = "interop-generated";
                                                                        str4 = str6;
                                                                    }
                                                                    r11 = r19;
                                                                    r1 = r5;
                                                                    r6 = r17;
                                                                    r7 = r15;
                                                                    r8 = r10;
                                                                } catch (Throwable th28) {
                                                                    th = th28;
                                                                    context = context6;
                                                                    obj = "interop-generated";
                                                                    str4 = str6;
                                                                    x3Var = x3Var5;
                                                                    r11 = y3Var4;
                                                                    r1 = obj2;
                                                                    r6 = r17;
                                                                    r7 = context;
                                                                    r8 = obj;
                                                                }
                                                            }
                                                            if (th instanceof z3) {
                                                                z3Var = th;
                                                            } else {
                                                                z3Var = null;
                                                            }
                                                            if (z3Var != null || (simpleName = z3Var.getMessage()) == null) {
                                                                simpleName = th.getClass().getSimpleName();
                                                            }
                                                            zVar.c("generate:failed:stage=" + r11 + str5 + simpleName);
                                                            if (x3Var != null) {
                                                                x3Var.c(null);
                                                            }
                                                            if (g4.f153c || (g4.f154d != 0 && SystemClock.elapsedRealtime() - g4.f154d < 5000)) {
                                                                z2 = true;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            if (z2 || !y.i.j(simpleName, str13, false)) {
                                                                t.e.e(str4, r1);
                                                                r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                            } else {
                                                                zVar.c("generate:interrupted:left-screen:not-recorded-as-failed");
                                                            }
                                                            p.j.D(new File(new File(r7.getFilesDir(), (String) r8), str4 + str3));
                                                            g4.d(new b4(str4, r11, simpleName));
                                                            if (x3Var == null) {
                                                                return;
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th29) {
                                                    th = th29;
                                                    context = context5;
                                                    str4 = str10;
                                                    zVar = zVar2;
                                                    x3Var = x3Var4;
                                                    str5 = str14;
                                                    obj = "interop-generated";
                                                }
                                            } catch (Throwable th30) {
                                                th = th30;
                                                str13 = ":no-result:";
                                                str3 = ".work";
                                                y3Var = y3Var4;
                                                context2 = context5;
                                                str4 = str10;
                                                zVar = zVar2;
                                                x3Var = x3Var4;
                                                str12 = str12;
                                                r9 = r17;
                                                r2 = obj2;
                                                str5 = str14;
                                                r12 = y3Var;
                                                r8 = "interop-generated";
                                                r1 = r2;
                                                r6 = r9;
                                                r7 = context2;
                                                r11 = r12;
                                                if (th instanceof z3) {
                                                    z3Var = th;
                                                } else {
                                                    z3Var = null;
                                                }
                                                if (z3Var != null) {
                                                    simpleName = th.getClass().getSimpleName();
                                                } else {
                                                    simpleName = th.getClass().getSimpleName();
                                                }
                                                zVar.c("generate:failed:stage=" + r11 + str5 + simpleName);
                                                if (x3Var != null) {
                                                    x3Var.c(null);
                                                }
                                                if (g4.f153c) {
                                                    z2 = true;
                                                } else {
                                                    z2 = true;
                                                }
                                                if (z2) {
                                                    t.e.e(str4, r1);
                                                    r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                } else {
                                                    t.e.e(str4, r1);
                                                    r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                                }
                                                p.j.D(new File(new File(r7.getFilesDir(), (String) r8), str4 + str3));
                                                g4.d(new b4(str4, r11, simpleName));
                                                if (x3Var == null) {
                                                    return;
                                                }
                                            }
                                            p.j.D(new File(new File(r7.getFilesDir(), (String) r8), str4 + str3));
                                        } catch (Throwable unused3) {
                                        }
                                        if (th instanceof z3) {
                                            z3Var = th;
                                        } else {
                                            z3Var = null;
                                        }
                                        if (z3Var != null) {
                                            simpleName = th.getClass().getSimpleName();
                                        } else {
                                            simpleName = th.getClass().getSimpleName();
                                        }
                                        zVar.c("generate:failed:stage=" + r11 + str5 + simpleName);
                                        if (x3Var != null) {
                                            x3Var.c(null);
                                        }
                                        if (g4.f153c) {
                                            z2 = true;
                                        } else {
                                            z2 = true;
                                        }
                                        if (z2) {
                                            t.e.e(str4, r1);
                                            r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                        } else {
                                            t.e.e(str4, r1);
                                            r7.getSharedPreferences(r6, 0).edit().putBoolean(str12.concat(str4), true).apply();
                                        }
                                        g4.d(new b4(str4, r11, simpleName));
                                        if (x3Var == null) {
                                            return;
                                        }
                                    } finally {
                                        if (x3Var != null) {
                                            x3Var.f555d = false;
                                        }
                                    }
                                    r11 = y3Var4;
                                    r1 = obj2;
                                    r6 = r17;
                                    r7 = context;
                                    r8 = obj;
                                } catch (Throwable th31) {
                                    th = th31;
                                    str3 = ".work";
                                }
                            } catch (Throwable th32) {
                                th = th32;
                                str13 = ":no-result:";
                                str3 = ".work";
                                context = context5;
                                str4 = str10;
                                obj = "interop-generated";
                                zVar = zVar2;
                                x3Var = x3Var4;
                                str5 = str14;
                            }
                        }
                    }, "crewcore-interopgen-job").start();
                    n0.f305a.b(file3, "interop:generate:requested:installed=" + g6Var.f171e);
                    return;
                }
        }
    }

    public /* synthetic */ v2(GameHostActivity gameHostActivity, File file, m2 m2Var, i2 i2Var, ClassLoader classLoader, Resources resources, int i2) {
        this.f495a = i2;
        this.f496b = gameHostActivity;
        this.f497c = file;
        this.f498d = m2Var;
        this.f499e = i2Var;
        this.f500f = classLoader;
        this.f501g = resources;
    }
}
