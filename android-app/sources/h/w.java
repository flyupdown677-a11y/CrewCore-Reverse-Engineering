package h;

import a.z4;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class w implements b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LauncherActivity f1359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f1360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z4 f1361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f1362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f1363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f1364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f1365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f1366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final FrameLayout f1367i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f1368j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinearLayout f1369k;
    public final FrameLayout l;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public w(LauncherActivity launcherActivity, t tVar, z4 z4Var) {
        t.e.e(tVar, "components");
        this.f1359a = launcherActivity;
        this.f1360b = tVar;
        this.f1361c = z4Var;
        List listF = j.l.F(new v("Kotlin Standard Library", "Apache-2.0", "licenses/Kotlin-stdlib-LICENSE-Apache-2.0.txt"), new v("Kotlin — attribution", "notice", "licenses/kotlin-stdlib-NOTICE.txt"), new v("AndroidX Credential Manager", "Apache-2.0", "licenses/androidx-LICENSE-Apache-2.0.txt"), new v("AndroidX — attribution", "notice", "licenses/androidx-NOTICE.txt"), new v(".NET Runtime", "MIT", "licenses/dotnet-runtime-LICENSE.txt"), new v("BepInEx", "LGPL-2.1", "licenses/BepInEx-LICENSE-LGPL-2.1.txt"), new v("Il2CppInterop", "LGPL-3.0", "licenses/Il2CppInterop-LICENSE-LGPL-3.0.txt"), new v("Il2CppInterop — GPLv3 base terms", "GPL-3.0", "licenses/Il2CppInterop-LICENSE-GPL-3.0.txt"), new v("MonoMod", "MIT", "licenses/MIT-components.txt"), new v("HarmonyX", "MIT", "licenses/MIT-components.txt"), new v("Mono.Cecil", "MIT", "licenses/MIT-components.txt"), new v("SemanticVersioning", "MIT", "licenses/MIT-components.txt"), new v("Microsoft.Extensions.Logging.Abstractions", "MIT", "licenses/MIT-components.txt"), new v("Dobby", "Apache-2.0", "licenses/dobby-LICENSE-Apache-2.0.txt"), new v("Dobby — attribution", "notice", "licenses/dobby-NOTICE.txt"), new v("Cpp2IL / LibCpp2IL / StableNameDotNet / WasmDisassembler", "MIT", "licenses/MIT-components.txt"), new v("AsmResolver", "MIT", "licenses/MIT-components.txt"), new v("AssetRipper.CIL / AssetRipper.Primitives", "MIT", "licenses/MIT-components.txt"), new v("Capstone.NET (AssetRipper.Gee.External.Capstone)", "MIT", "licenses/MIT-components.txt"), new v("Disarm", "MIT", "licenses/MIT-components.txt"), new v("Iced", "MIT", "licenses/MIT-components.txt"), new v("BouncyCastle", "MIT", "licenses/BouncyCastle-LICENSE-MIT.txt"), new v(".NET third-party notices", "various", "licenses/dotnet-runtime-THIRD-PARTY-NOTICES.txt"), new v("Corresponding source", "included", "licenses/source-offer.txt"));
        this.f1362d = j.l.F(new i.c(g(R.string.credits_role_owner), "Luke Dennyel"), new i.c(g(R.string.credits_role_helpers), "Zahraa"), new i.c(g(R.string.credits_role_testers), g(R.string.credits_testers_names)));
        this.f1363e = b.b.q(g(R.string.credits_thanks_helpers));
        Set set = t.f1291b;
        final int i2 = 0;
        TextView textViewA = tVar.A("", false);
        this.f1364f = textViewA;
        TextView textViewS = tVar.s("", "#9C95D4");
        this.f1365g = textViewS;
        TextView textViewH = tVar.H("");
        this.f1366h = textViewH;
        FrameLayout frameLayout = new FrameLayout(launcherActivity);
        i.f fVar = g0.f1054a;
        frameLayout.setBackgroundColor(Color.parseColor("#120E2E"));
        frameLayout.setVisibility(8);
        frameLayout.setClickable(true);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        ScrollView scrollView = new ScrollView(launcherActivity);
        LinearLayout linearLayoutI = t.I(tVar, g(R.string.action_back), Integer.valueOf(R.drawable.ic_arrow_back), null, new s.a(this) { // from class: h.u

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ w f1330b;

            {
                this.f1330b = this;
            }

            @Override // s.a
            public final Object a() {
                switch (i2) {
                    case 0:
                        this.f1330b.e();
                        break;
                    default:
                        w wVar = this.f1330b;
                        z4 z4Var2 = wVar.f1361c;
                        Object systemService = wVar.f1359a.getSystemService("clipboard");
                        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                        if (clipboardManager == null) {
                            z4Var2.c(wVar.g(R.string.credits_clipboard_unavailable));
                        } else {
                            clipboardManager.setPrimaryClip(ClipData.newPlainText("CrewCore build", w.d()));
                            z4Var2.c(wVar.g(R.string.credits_build_copied));
                        }
                        break;
                }
                return i.h.f1461a;
            }
        }, 4);
        linearLayoutI.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        int i3 = 1;
        LinearLayout linearLayoutH = tVar.h(linearLayoutI, tVar.o(12), textViewA, tVar.o(4), textViewS, tVar.o(16), textViewH, tVar.o(32));
        int iC = g0.c(launcherActivity, g0.i(launcherActivity));
        linearLayoutH.setPadding(iC, g0.c(launcherActivity, 16), iC, g0.c(launcherActivity, 96));
        scrollView.addView(linearLayoutH);
        frameLayout.addView(scrollView);
        this.f1367i = frameLayout;
        this.f1368j = tVar.H(d());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (f(((v) obj).f1347c) != null) {
                arrayList.add(obj);
            }
        }
        LinearLayout linearLayoutH2 = this.f1360b.h(new View[0]);
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj2 = arrayList.get(i5);
            i5++;
            int i6 = i4 + 1;
            if (i4 < 0) {
                j.l.J();
                throw null;
            }
            v vVar = (v) obj2;
            if (i4 > 0) {
                View view = new View(this.f1359a);
                i.f fVar2 = g0.f1054a;
                view.setBackgroundColor(Color.parseColor("#0B0920"));
                view.setLayoutParams(new LinearLayout.LayoutParams(-1, g0.c(this.f1359a, 1)));
                linearLayoutH2.addView(view);
            }
            linearLayoutH2.addView(t.r(this.f1360b, vVar.f1345a, null, vVar.f1346b, null, new b(this, vVar, i3), 10));
            i4 = i6;
        }
        this.f1369k = linearLayoutH2;
        t tVar2 = this.f1360b;
        k.c cVar = new k.c(10);
        cVar.add(this.f1360b.B(g(R.string.credits_team_title)));
        if (this.f1362d.isEmpty()) {
            cVar.add(this.f1360b.o(12));
            cVar.add(this.f1360b.s(g(R.string.credits_team_empty), "#9C95D4"));
        } else {
            for (i.c cVar2 : this.f1362d) {
                cVar.add(t.q(this.f1360b, (String) cVar2.f1454a, (String) cVar2.f1455b));
            }
        }
        if (!this.f1363e.isEmpty()) {
            cVar.add(this.f1360b.o(16));
            cVar.add(this.f1360b.B(g(R.string.credits_special_thanks)));
            Iterator it = this.f1363e.iterator();
            while (it.hasNext()) {
                cVar.add(t.d(this.f1360b, (String) it.next(), null, 6));
            }
        }
        View[] viewArr = (View[]) b.b.c(cVar).toArray(new View[0]);
        LinearLayout linearLayoutE = tVar2.e((View[]) Arrays.copyOf(viewArr, viewArr.length));
        ScrollView scrollView2 = new ScrollView(this.f1359a);
        scrollView2.setFillViewport(true);
        scrollView2.setClipToPadding(false);
        t tVar3 = this.f1360b;
        ImageView imageView = new ImageView(this.f1359a);
        imageView.setImageResource(R.mipmap.ic_launcher);
        imageView.setImportantForAccessibility(2);
        i.f fVar3 = g0.f1054a;
        imageView.setLayoutParams(new LinearLayout.LayoutParams(g0.c(this.f1359a, 56), g0.c(this.f1359a, 56)));
        View viewO = this.f1360b.o(12);
        t tVar4 = this.f1360b;
        String strG = g(R.string.app_name);
        tVar4.getClass();
        TextView textView = new TextView(tVar4.f1293a);
        textView.setText(strG);
        textView.setTextColor(Color.parseColor("#F4F2FF"));
        textView.setTypeface(g0.b());
        textView.setTextSize(26.0f);
        textView.setIncludeFontPadding(false);
        TextView textViewS2 = this.f1360b.s(g(R.string.credits_subtitle), "#9C95D4");
        View viewO2 = this.f1360b.o(4);
        TextView textView2 = new TextView(this.f1359a);
        String string = this.f1359a.getString(R.string.version_label, Arrays.copyOf(new Object[]{y.i.I("3.15-google-game-auth", '-', "3.15-google-game-auth")}, 1));
        t.e.d(string, "getString(...)");
        textView2.setText(string);
        textView2.setTextColor(Color.parseColor("#A78BFA"));
        textView2.setTypeface(g0.f());
        textView2.setTextSize(13.0f);
        LinearLayout linearLayoutH3 = tVar3.h(imageView, viewO, textView, textViewS2, viewO2, textView2);
        View viewO3 = this.f1360b.o(12);
        t tVar5 = this.f1360b;
        LinearLayout linearLayoutE2 = tVar5.e(tVar5.s(g(R.string.credits_disclaimer), "#9C95D4"));
        View viewO4 = this.f1360b.o(24);
        View viewO5 = this.f1360b.o(12);
        t tVar6 = this.f1360b;
        LinearLayout linearLayoutE3 = tVar6.e(tVar6.B(g(R.string.credits_open_source)), this.f1360b.o(8), this.f1369k);
        View viewO6 = this.f1360b.o(12);
        t tVar7 = this.f1360b;
        final int i7 = 1;
        LinearLayout linearLayoutH4 = tVar3.h(linearLayoutH3, viewO3, linearLayoutE2, viewO4, linearLayoutE, viewO5, linearLayoutE3, viewO6, tVar7.e(tVar7.B(g(R.string.credits_build_info)), this.f1360b.o(12), this.f1368j, this.f1360b.o(12), this.f1360b.J(g(R.string.credits_action_copy_build), Integer.valueOf(R.drawable.ic_copy), new s.a(this) { // from class: h.u

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ w f1330b;

            {
                this.f1330b = this;
            }

            @Override // s.a
            public final Object a() {
                switch (i7) {
                    case 0:
                        this.f1330b.e();
                        break;
                    default:
                        w wVar = this.f1330b;
                        z4 z4Var2 = wVar.f1361c;
                        Object systemService = wVar.f1359a.getSystemService("clipboard");
                        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                        if (clipboardManager == null) {
                            z4Var2.c(wVar.g(R.string.credits_clipboard_unavailable));
                        } else {
                            clipboardManager.setPrimaryClip(ClipData.newPlainText("CrewCore build", w.d()));
                            z4Var2.c(wVar.g(R.string.credits_build_copied));
                        }
                        break;
                }
                return i.h.f1461a;
            }
        })), this.f1360b.o(32));
        LauncherActivity launcherActivity2 = this.f1359a;
        int iC2 = g0.c(launcherActivity2, g0.i(launcherActivity2));
        linearLayoutH4.setPadding(iC2, g0.c(this.f1359a, 24), iC2, g0.c(this.f1359a, 96));
        scrollView2.addView(linearLayoutH4);
        FrameLayout frameLayout2 = new FrameLayout(this.f1359a);
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout2.addView(scrollView2);
        frameLayout2.addView(this.f1367i);
        this.l = frameLayout2;
    }

    public static String d() {
        String str = "Version        ".concat(y.i.I("3.15-google-game-auth", '-', "3.15-google-game-auth")) + "\nRevision       revision3\nChannel        release\nBuild type     release\nAuthentication googleGameAuthInternal";
        t.e.d(str, "toString(...)");
        return str;
    }

    @Override // h.b2
    public final View c() {
        return this.l;
    }

    public final boolean e() {
        FrameLayout frameLayout = this.f1367i;
        if (frameLayout.getVisibility() != 0) {
            return false;
        }
        LauncherActivity launcherActivity = this.f1359a;
        long jE = g0.e(launcherActivity, 230L);
        if (jE == 0) {
            frameLayout.setVisibility(8);
            return true;
        }
        frameLayout.animate().alpha(0.0f).translationX(g0.d(launcherActivity, 16)).setDuration(jE).setInterpolator(e0.f1022b).withEndAction(new a.l1(6, this)).start();
        return true;
    }

    public final String f(String str) {
        Object dVar;
        try {
            InputStream inputStreamOpen = this.f1359a.getAssets().open(str);
            t.e.d(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, y.a.f1571a), 8192);
            try {
                dVar = b.b.v(bufferedReader);
                bufferedReader.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.b.f(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            dVar = new i.d(th3);
        }
        if (dVar instanceof i.d) {
            dVar = null;
        }
        return (String) dVar;
    }

    public final String g(int i2) {
        String string = this.f1359a.getString(i2);
        t.e.d(string, "getString(...)");
        return string;
    }
}
