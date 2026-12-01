package h;

import a.a5;
import a.a6;
import a.b6;
import a.h4;
import a.u5;
import a.v5;
import a.x6;
import a.z5;
import android.content.Context;
import android.graphics.Color;
import android.media.SoundPool;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class w1 implements b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1371a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LauncherActivity f1372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f1373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScrollView f1374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f1377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f1378h;

    public w1(LauncherActivity launcherActivity, t tVar, a5 a5Var) {
        Object dVar;
        LinkedHashMap linkedHashMap;
        Iterator it;
        t.e.e(tVar, "components");
        this.f1372b = launcherActivity;
        this.f1373c = tVar;
        this.f1375e = a5Var;
        List list = v5.f514e;
        try {
            ArrayList arrayListD = new x6(launcherActivity).d();
            if (arrayListD != null) {
                ArrayList arrayList = new ArrayList(j.m.K(arrayListD));
                int size = arrayListD.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayListD.get(i2);
                    i2++;
                    arrayList.add(((f.c) obj).f849a);
                }
                dVar = j.k.b0(arrayList);
            } else {
                dVar = null;
            }
            while (true) {
                int i3 = 2;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                u5 u5Var = (u5) next;
                t tVar2 = this.f1373c;
                String strF = f(u5Var.f488c);
                String strF2 = f(u5Var.f489d);
                u5 u5Var2 = v5.f510a;
                linkedHashMap.put(next, tVar2.G(strF, strF2, null, v5.a(this.f1372b, u5Var), u5Var.f491f, new a.e1(this, u5Var, i3)));
            }
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        Set set = (Set) (dVar instanceof i.d ? null : dVar);
        if (set != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (set.contains("BepInEx/plugins/".concat(((u5) obj2).f487b))) {
                    arrayList2.add(obj2);
                }
            }
            list = arrayList2;
        }
        TextView textViewS = this.f1373c.s(f(R.string.mods_applies_next_play), "#A78BFA");
        i.f fVar = g0.f1054a;
        textViewS.setPadding(0, g0.c(this.f1372b, 8), 0, 0);
        textViewS.setVisibility(8);
        this.f1377g = textViewS;
        int iD = j.x.D(j.m.K(list));
        linkedHashMap = new LinkedHashMap(iD < 16 ? 16 : iD);
        it = list.iterator();
        this.f1378h = linkedHashMap;
        t tVar3 = this.f1373c;
        k.c cVar = new k.c(10);
        cVar.add(this.f1373c.B(f(R.string.mods_section)));
        cVar.add(this.f1373c.o(8));
        int i4 = 0;
        for (Object obj3 : linkedHashMap.values()) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                j.l.J();
                throw null;
            }
            LinearLayout linearLayout = (LinearLayout) obj3;
            if (i4 > 0) {
                cVar.add(this.f1373c.o(8));
                cVar.add(this.f1373c.j());
            }
            cVar.add(linearLayout);
            i4 = i5;
        }
        cVar.add((TextView) this.f1377g);
        View[] viewArr = (View[]) b.b.c(cVar).toArray(new View[0]);
        LinearLayout linearLayoutE = tVar3.e((View[]) Arrays.copyOf(viewArr, viewArr.length));
        TextView textViewS2 = this.f1373c.s(f(R.string.mods_footer), "#C2BDE8");
        i.f fVar2 = g0.f1054a;
        textViewS2.setPadding(g0.c(this.f1372b, 8), g0.c(this.f1372b, 12), g0.c(this.f1372b, 8), 0);
        v1 v1Var = new v1(this.f1372b);
        v1Var.setLayoutParams(new LinearLayout.LayoutParams(g0.c(this.f1372b, 86), g0.c(this.f1372b, 83)));
        v1Var.setPose(R.drawable.mascot_party);
        ScrollView scrollView = new ScrollView(this.f1372b);
        scrollView.setFillViewport(true);
        scrollView.setClipToPadding(false);
        t tVar4 = this.f1373c;
        LinearLayout linearLayoutH = tVar4.h(b.b.x(tVar4, this.f1372b, v1Var, f(R.string.mods_title), f(R.string.mods_subtitle)), this.f1373c.o(20), linearLayoutE, textViewS2, this.f1373c.o(32));
        LauncherActivity launcherActivity2 = this.f1372b;
        int iC = g0.c(launcherActivity2, g0.i(launcherActivity2));
        linearLayoutH.setPadding(iC, g0.c(this.f1372b, 20), iC, g0.c(this.f1372b, 96));
        scrollView.addView(linearLayoutH, this.f1373c.v());
        this.f1374d = scrollView;
    }

    @Override // h.b2
    public final void b() {
        Object dVar;
        boolean zBooleanValue;
        ArrayList arrayList;
        Iterator it;
        int i2 = this.f1371a;
        LauncherActivity launcherActivity = this.f1372b;
        int i3 = 0;
        Object obj = this.f1378h;
        switch (i2) {
            case 0:
                for (Map.Entry entry : ((LinkedHashMap) obj).entrySet()) {
                    u5 u5Var = (u5) entry.getKey();
                    LinearLayout linearLayout = (LinearLayout) entry.getValue();
                    u5 u5Var2 = v5.f510a;
                    boolean zA = v5.a(launcherActivity, u5Var);
                    v.c cVarB = b.b.B(0, linearLayout.getChildCount());
                    ArrayList arrayList2 = new ArrayList(j.m.K(cVarB));
                    Iterator it2 = cVarB.iterator();
                    while (true) {
                        v.b bVar = (v.b) it2;
                        if (bVar.f1554c) {
                            arrayList2.add(linearLayout.getChildAt(bVar.nextInt()));
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            int size = arrayList2.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj2 = arrayList2.get(i4);
                                i4++;
                                if (obj2 instanceof Switch) {
                                    arrayList3.add(obj2);
                                }
                            }
                            Switch r3 = (Switch) j.k.R(arrayList3);
                            if (r3 != null && r3.isChecked() != zA) {
                                r3.setChecked(zA);
                            }
                        }
                    }
                }
                break;
            default:
                s sVar = (s) obj;
                try {
                    dVar = Boolean.valueOf(launcherActivity.getSharedPreferences("crewcore.account", 0).getBoolean("guestFallback", true));
                    while (true) {
                        v.b bVar2 = (v.b) it;
                        if (!bVar2.f1554c) {
                            ArrayList arrayList4 = new ArrayList();
                            int size2 = arrayList.size();
                            while (i3 < size2) {
                                Object obj3 = arrayList.get(i3);
                                i3++;
                                if (obj3 instanceof Switch) {
                                    arrayList4.add(obj3);
                                }
                            }
                            Switch r1 = (Switch) j.k.R(arrayList4);
                            if (r1 != null && r1.isChecked() != zBooleanValue) {
                                r1.setChecked(zBooleanValue);
                                break;
                            }
                        } else {
                            arrayList.add(sVar.getChildAt(bVar2.nextInt()));
                        }
                    }
                } catch (Throwable th) {
                    dVar = new i.d(th);
                }
                Object obj4 = Boolean.TRUE;
                if (dVar instanceof i.d) {
                    dVar = obj4;
                }
                zBooleanValue = ((Boolean) dVar).booleanValue();
                v.c cVarB2 = b.b.B(0, sVar.getChildCount());
                arrayList = new ArrayList(j.m.K(cVarB2));
                it = cVarB2.iterator();
                break;
        }
    }

    @Override // h.b2
    public final View c() {
        switch (this.f1371a) {
            case 0:
                break;
        }
        return this.f1374d;
    }

    public LinearLayout d(h4 h4Var, String str, h4 h4Var2) {
        boolean z = h4Var == h4Var2;
        String str2 = z ? "#A78BFA" : "#9C95D4";
        t tVar = this.f1373c;
        ImageView imageViewP = t.p(tVar, R.drawable.ic_check, str2, 20);
        ViewGroup.LayoutParams layoutParams = imageViewP.getLayoutParams();
        t.e.c(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LauncherActivity launcherActivity = this.f1372b;
        ((LinearLayout.LayoutParams) layoutParams).rightMargin = g0.c(launcherActivity, 12);
        imageViewP.setAlpha(z ? 1.0f : 0.0f);
        LinearLayout linearLayoutZ = tVar.z(imageViewP, t.d(tVar, str, z ? "#F4F2FF" : "#C2BDE8", 4));
        linearLayoutZ.setGravity(16);
        linearLayoutZ.setBackground(tVar.x());
        linearLayoutZ.setClickable(true);
        linearLayoutZ.setFocusable(true);
        int iC = g0.c(launcherActivity, 12);
        linearLayoutZ.setPadding(0, iC, 0, iC);
        linearLayoutZ.setMinimumHeight(g0.c(launcherActivity, 48));
        linearLayoutZ.setContentDescription(str);
        linearLayoutZ.setSelected(z);
        linearLayoutZ.setOnClickListener(new a.x2(h4Var, this, 2));
        return linearLayoutZ;
    }

    public String e() {
        a6 a6Var = (a6) this.f1375e;
        return a6Var.f33a + "x" + a6Var.f34b;
    }

    public String f(int i2) {
        String string = this.f1372b.getString(i2);
        t.e.d(string, "getString(...)");
        return string;
    }

    public String g(int i2, Object... objArr) {
        String string = this.f1372b.getString(i2, Arrays.copyOf(objArr, objArr.length));
        t.e.d(string, "getString(...)");
        return string;
    }

    public String h(int i2) {
        String string = this.f1372b.getString(i2);
        t.e.d(string, "getString(...)");
        return string;
    }

    public View i(u5 u5Var) {
        t.e.e(u5Var, "mod");
        return (View) ((LinkedHashMap) this.f1378h).get(u5Var);
    }

    public Switch j(u5 u5Var) {
        t.e.e(u5Var, "mod");
        LinearLayout linearLayout = (LinearLayout) ((LinkedHashMap) this.f1378h).get(u5Var);
        if (linearLayout == null) {
            return null;
        }
        int i2 = 0;
        v.c cVarB = b.b.B(0, linearLayout.getChildCount());
        ArrayList arrayList = new ArrayList(j.m.K(cVarB));
        Iterator it = cVarB.iterator();
        while (true) {
            v.b bVar = (v.b) it;
            if (!bVar.f1554c) {
                break;
            }
            arrayList.add(linearLayout.getChildAt(bVar.nextInt()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof Switch) {
                arrayList2.add(obj);
            }
        }
        return (Switch) j.k.R(arrayList2);
    }

    public w1(LauncherActivity launcherActivity, t tVar) {
        Object dVar;
        String str;
        Object dVar2;
        Integer num;
        String strH;
        String strG;
        String str2;
        Object dVar3;
        Object dVar4;
        boolean zBooleanValue;
        LinearLayout linearLayoutE;
        z5 z5Var;
        String strH2;
        View view;
        String str3;
        final int i2 = 1;
        z5 z5Var2 = z5.f634a;
        z5 z5Var3 = z5.f635b;
        t.e.e(tVar, "components");
        this.f1372b = launcherActivity;
        this.f1373c = tVar;
        this.f1375e = a.n1.D(launcherActivity);
        try {
            File file = new File(new File(new x6(launcherActivity).b(), "logs"), "androidfix.log");
            if (file.isFile()) {
                final t.j jVar = new t.j();
                p.j.E(file, y.a.f1571a, new s.l() { // from class: a.y5
                    @Override // s.l
                    public final Object c(Object obj) {
                        String str4 = (String) obj;
                        switch (i2) {
                            case 0:
                                t.e.e(str4, "line");
                                if (y.r.i(str4, "render-scale:alive:", false) && y.i.j(str4, ":fps=", false)) {
                                    String strF = y.i.F(str4, ":fps=", str4);
                                    String strI = y.i.I(strF, ':', strF);
                                    Float fValueOf = null;
                                    try {
                                        if (y.h.f1590a.d(strI)) {
                                            fValueOf = Float.valueOf(Float.parseFloat(strI));
                                        }
                                        break;
                                    } catch (NumberFormatException unused) {
                                    }
                                    if (fValueOf != null && fValueOf.floatValue() > 0.0f) {
                                        jVar.f1547a = Integer.valueOf(Math.round(fValueOf.floatValue()));
                                    }
                                }
                                break;
                            default:
                                t.e.e(str4, "line");
                                String str5 = ":surface=";
                                if (!y.i.j(str4, ":surface=", false)) {
                                    str5 = ":screen=";
                                    if (!y.i.j(str4, ":screen=", false)) {
                                        str5 = null;
                                    }
                                }
                                if (str5 != null) {
                                    String strF2 = y.i.F(str4, str5, str4);
                                    String strI2 = y.i.I(strF2, ':', strF2);
                                    Pattern patternCompile = Pattern.compile("\\d{2,5}x\\d{2,5}");
                                    t.e.d(patternCompile, "compile(...)");
                                    if (patternCompile.matcher(strI2).matches()) {
                                        jVar.f1547a = strI2;
                                    }
                                }
                                break;
                        }
                        return i.h.f1461a;
                    }
                });
                dVar = (String) jVar.f1547a;
                str = (String) (dVar instanceof i.d ? null : dVar);
            } else {
                str = null;
            }
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        this.f1376f = str;
        final int i3 = 0;
        try {
            File file2 = new File(new File(new x6(this.f1372b).b(), "logs"), "androidfix.log");
            if (file2.isFile()) {
                final t.j jVar2 = new t.j();
                p.j.E(file2, y.a.f1571a, new s.l() { // from class: a.y5
                    @Override // s.l
                    public final Object c(Object obj) {
                        String str4 = (String) obj;
                        switch (i3) {
                            case 0:
                                t.e.e(str4, "line");
                                if (y.r.i(str4, "render-scale:alive:", false) && y.i.j(str4, ":fps=", false)) {
                                    String strF = y.i.F(str4, ":fps=", str4);
                                    String strI = y.i.I(strF, ':', strF);
                                    Float fValueOf = null;
                                    try {
                                        if (y.h.f1590a.d(strI)) {
                                            fValueOf = Float.valueOf(Float.parseFloat(strI));
                                        }
                                        break;
                                    } catch (NumberFormatException unused) {
                                    }
                                    if (fValueOf != null && fValueOf.floatValue() > 0.0f) {
                                        jVar2.f1547a = Integer.valueOf(Math.round(fValueOf.floatValue()));
                                    }
                                }
                                break;
                            default:
                                t.e.e(str4, "line");
                                String str5 = ":surface=";
                                if (!y.i.j(str4, ":surface=", false)) {
                                    str5 = ":screen=";
                                    if (!y.i.j(str4, ":screen=", false)) {
                                        str5 = null;
                                    }
                                }
                                if (str5 != null) {
                                    String strF2 = y.i.F(str4, str5, str4);
                                    String strI2 = y.i.I(strF2, ':', strF2);
                                    Pattern patternCompile = Pattern.compile("\\d{2,5}x\\d{2,5}");
                                    t.e.d(patternCompile, "compile(...)");
                                    if (patternCompile.matcher(strI2).matches()) {
                                        jVar2.f1547a = strI2;
                                    }
                                }
                                break;
                        }
                        return i.h.f1461a;
                    }
                });
                dVar2 = (Integer) jVar2.f1547a;
                num = (Integer) (dVar2 instanceof i.d ? null : dVar2);
            } else {
                num = null;
            }
        } catch (Throwable th2) {
            dVar2 = new i.d(th2);
        }
        this.f1377g = num;
        t tVar2 = this.f1373c;
        View viewB = tVar2.B(h(R.string.home_quality_title));
        View viewO = this.f1373c.o(8);
        View viewI = this.f1373c.i(h(R.string.home_quality_render_title));
        View viewS = this.f1373c.s(h(R.string.home_quality_render_subtitle), "#9C95D4");
        View viewO2 = this.f1373c.o(8);
        final t tVar3 = this.f1373c;
        b6[] b6VarArrValues = b6.values();
        ArrayList arrayList = new ArrayList(b6VarArrValues.length);
        int length = b6VarArrValues.length;
        int i4 = 0;
        while (i4 < length) {
            b6 b6Var = b6VarArrValues[i4];
            int i5 = i4;
            int iOrdinal = b6Var.ordinal();
            if (iOrdinal != 0) {
                z5Var = z5Var2;
                if (iOrdinal == 1) {
                    strH2 = h(R.string.home_quality_render_opt_balanced);
                } else if (iOrdinal == 2) {
                    strH2 = h(R.string.home_quality_render_opt_native);
                } else {
                    throw new i.b();
                }
            } else {
                z5Var = z5Var2;
                strH2 = h(R.string.home_quality_render_opt_game);
            }
            i.c cVarW = a.n1.W(b6Var, (a6) this.f1375e);
            if (cVarW != null) {
                view = viewB;
                str3 = cVarW.f1454a + "x" + cVarW.f1455b;
            } else {
                view = viewB;
                str3 = b6Var == b6.f55a ? (String) this.f1376f : null;
            }
            arrayList.add(new i.c(strH2, str3));
            i4 = i5 + 1;
            z5Var2 = z5Var;
            viewB = view;
        }
        z5 z5Var4 = z5Var2;
        View view2 = viewB;
        int iOrdinal2 = a.n1.Q(this.f1372b).ordinal();
        final f2 f2Var = new f2(this, 0);
        tVar3.getClass();
        Context context = tVar3.f1293a;
        boolean z = context.getResources().getConfiguration().fontScale >= 1.3f;
        final ArrayList arrayList2 = new ArrayList(arrayList.size());
        int i6 = 4;
        r rVar = new r(z, arrayList2, g0.c(context, 4), g0.c(context, 8), tVar3.f1293a);
        rVar.setOrientation(z ? 1 : 0);
        rVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        int size = arrayList.size();
        final int i7 = 0;
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            int i9 = i8 + 1;
            int i10 = i7 + 1;
            if (i7 >= 0) {
                i.c cVar = (i.c) obj;
                int i11 = size;
                String str4 = (String) cVar.f1454a;
                String str5 = (String) cVar.f1455b;
                ArrayList arrayList3 = arrayList;
                LinearLayout linearLayout = new LinearLayout(context);
                Context context2 = context;
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                i.f fVar = g0.f1054a;
                Context context3 = linearLayout.getContext();
                t.e.d(context3, "getContext(...)");
                t tVar4 = tVar2;
                int iC = g0.c(context3, 8);
                Context context4 = linearLayout.getContext();
                t.e.d(context4, "getContext(...)");
                z5 z5Var5 = z5Var3;
                int iC2 = g0.c(context4, 12);
                linearLayout.setPadding(iC, iC2, iC, iC2);
                Context context5 = linearLayout.getContext();
                t.e.d(context5, "getContext(...)");
                linearLayout.setMinimumHeight(g0.c(context5, 48));
                linearLayout.setClickable(true);
                linearLayout.setFocusable(true);
                linearLayout.setStateListAnimator(tVar3.t());
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(0, -2));
                TextView textView = new TextView(linearLayout.getContext());
                textView.setText(str4);
                textView.setTypeface(g0.f());
                textView.setTextSize(15.0f);
                textView.setGravity(17);
                linearLayout.addView(textView);
                if (str5 != null && str5.length() != 0) {
                    TextView textView2 = new TextView(linearLayout.getContext());
                    textView2.setText(str5);
                    textView2.setTextColor(Color.parseColor("#9C95D4"));
                    textView2.setTypeface(g0.h());
                    textView2.setTextSize(13.0f);
                    textView2.setGravity(17);
                    Context context6 = textView2.getContext();
                    t.e.d(context6, "getContext(...)");
                    textView2.setPadding(0, g0.c(context6, 2), 0, 0);
                    linearLayout.addView(textView2);
                }
                linearLayout.setOnClickListener(new View.OnClickListener() { // from class: h.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ArrayList arrayList4 = arrayList2;
                        t tVar5 = tVar3;
                        int i12 = i7;
                        t.g(arrayList4, tVar5, i12);
                        f2Var.c(Integer.valueOf(i12));
                    }
                });
                arrayList2.add(linearLayout);
                rVar.addView(linearLayout);
                size = i11;
                i7 = i10;
                arrayList = arrayList3;
                context = context2;
                i8 = i9;
                tVar2 = tVar4;
                z5Var3 = z5Var5;
            } else {
                j.l.J();
                throw null;
            }
        }
        z5 z5Var6 = z5Var3;
        t tVar5 = tVar2;
        t.g(arrayList2, tVar3, iOrdinal2);
        View viewO3 = this.f1373c.o(8);
        t tVar6 = this.f1373c;
        a6 a6Var = (a6) this.f1375e;
        if (a6Var.f33a > 0 && a6Var.f34b > 0) {
            String str6 = (String) this.f1376f;
            if (str6 != null && ((Integer) this.f1377g) != null) {
                strH = g(R.string.home_quality_render_measured_fps, e(), (String) this.f1376f, (Integer) this.f1377g);
            } else if (str6 != null) {
                strH = g(R.string.home_quality_render_measured_both, e(), (String) this.f1376f);
            } else {
                strH = g(R.string.home_quality_render_measured_panel, e());
            }
        } else {
            strH = h(R.string.home_quality_render_unmeasured);
        }
        View viewS2 = tVar6.s(strH, "#9C95D4");
        View viewO4 = this.f1373c.o(12);
        View viewJ = this.f1373c.j();
        t tVar7 = this.f1373c;
        String strH3 = h(R.string.home_quality_fps_title);
        String strH4 = h(R.string.settings_fps_body);
        a6 a6Var2 = (a6) this.f1375e;
        float f2 = a6Var2.f36d;
        if (f2 <= 0.0f) {
            str2 = null;
        } else {
            float f3 = a6Var2.f35c;
            if (f2 > 1.0f + f3) {
                strG = g(R.string.home_quality_fps_measured_max, Integer.valueOf((int) f3), Integer.valueOf((int) ((a6) this.f1375e).f36d));
            } else if (f2 < 61.0f) {
                strG = g(R.string.home_quality_fps_nothing_to_gain, Integer.valueOf((int) f2));
            } else {
                strG = g(R.string.home_quality_fps_measured, Integer.valueOf((int) f3));
            }
            str2 = strG;
        }
        try {
            try {
                dVar3 = t.e.a(this.f1372b.getSharedPreferences("crewcore.v3.prefs", 0).getString("quality.frameRate", null), "screen") ? z5Var6 : z5Var4;
            } catch (Throwable th3) {
                th = th3;
                dVar3 = new i.d(th);
            }
        } catch (Throwable th4) {
            th = th4;
        }
        int i12 = 3;
        LinearLayout linearLayoutE2 = tVar5.e(view2, viewO, viewI, viewS, viewO2, rVar, viewO3, viewS2, viewO4, viewJ, tVar7.G(strH3, strH4, str2, ((z5) (dVar3 instanceof i.d ? z5Var4 : dVar3)) == z5Var6, 0, new f2(this, 1)), this.f1373c.o(8), this.f1373c.s(h(R.string.home_quality_note), "#9C95D4"));
        a.c0 c0Var = h4.f194b;
        LauncherActivity launcherActivity2 = this.f1372b;
        c0Var.getClass();
        h4 h4VarE = a.c0.e(launcherActivity2);
        t tVar8 = this.f1373c;
        LinearLayout linearLayoutE3 = tVar8.e(tVar8.B(h(R.string.account_language_title)), this.f1373c.o(8), d(h4.f195c, h(R.string.account_language_system), h4VarE), d(h4.f196d, h(R.string.account_language_english), h4VarE), d(h4.f197e, h(R.string.account_language_portuguese), h4VarE));
        t tVar9 = this.f1373c;
        String strH5 = h(R.string.account_guest_switch_title);
        String strH6 = h(R.string.settings_guest_body);
        try {
            dVar4 = Boolean.valueOf(this.f1372b.getSharedPreferences("crewcore.account", 0).getBoolean("guestFallback", true));
        } catch (Throwable th5) {
            dVar4 = new i.d(th5);
        }
        s sVarG = tVar9.G(strH5, strH6, null, ((Boolean) (dVar4 instanceof i.d ? Boolean.TRUE : dVar4)).booleanValue(), 0, new f2(this, 2));
        this.f1378h = sVarG;
        t tVar10 = this.f1373c;
        TextView textViewB = tVar10.B(h(R.string.settings_comfort_title));
        View viewO5 = this.f1373c.o(8);
        t tVar11 = this.f1373c;
        String strH7 = h(R.string.settings_motion_title);
        String strH8 = h(R.string.settings_motion_body);
        LauncherActivity launcherActivity3 = this.f1372b;
        Boolean bool = b.b.f639a;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = launcherActivity3.getApplicationContext().getSharedPreferences("crewcore.v3.prefs", 0).getBoolean("ui.reduce_motion", false);
            b.b.f639a = Boolean.valueOf(zBooleanValue);
        }
        s sVarG2 = tVar11.G(strH7, strH8, null, zBooleanValue, 0, new f2(this, i12));
        View viewO6 = this.f1373c.o(8);
        View viewJ2 = this.f1373c.j();
        t tVar12 = this.f1373c;
        String strH9 = h(R.string.settings_guide_sounds_title);
        String strH10 = h(R.string.settings_guide_sounds_body);
        SoundPool soundPool = l0.f1167a;
        LinearLayout linearLayoutE4 = tVar10.e(textViewB, viewO5, sVarG2, viewO6, viewJ2, tVar12.G(strH9, strH10, null, l0.b(this.f1372b), 0, new f2(this, i6)), this.f1373c.o(8), this.f1373c.j(), sVarG);
        if (a.n1.v(this.f1372b)) {
            t tVar13 = this.f1373c;
            linearLayoutE = tVar13.e(tVar13.B(h(R.string.settings_rate_title)), this.f1373c.o(8), this.f1373c.s(h(R.string.settings_rate_body), "#9C95D4"), this.f1373c.o(8), t.I(this.f1373c, h(R.string.settings_rate_action), null, Integer.valueOf(R.drawable.ic_chevron_right), new a.g3(2, this), 2));
        } else {
            linearLayoutE = null;
        }
        v1 v1Var = new v1(this.f1372b);
        i.f fVar2 = g0.f1054a;
        v1Var.setLayoutParams(new LinearLayout.LayoutParams(g0.c(this.f1372b, 86), g0.c(this.f1372b, 83)));
        v1Var.setPose(R.drawable.mascot_settings);
        ScrollView scrollView = new ScrollView(this.f1372b);
        scrollView.setFillViewport(true);
        scrollView.setClipToPadding(false);
        t tVar14 = this.f1373c;
        View[] viewArr = (View[]) j.l.G(b.b.x(tVar14, this.f1372b, v1Var, h(R.string.settings_title), h(R.string.settings_subtitle)), this.f1373c.o(20), linearLayoutE2, this.f1373c.o(12), linearLayoutE3, this.f1373c.o(12), linearLayoutE4, linearLayoutE != null ? this.f1373c.o(12) : null, linearLayoutE, this.f1373c.o(32)).toArray(new View[0]);
        LinearLayout linearLayoutH = tVar14.h((View[]) Arrays.copyOf(viewArr, viewArr.length));
        LauncherActivity launcherActivity4 = this.f1372b;
        int iC3 = g0.c(launcherActivity4, g0.i(launcherActivity4));
        linearLayoutH.setPadding(iC3, g0.c(this.f1372b, 20), iC3, g0.c(this.f1372b, 96));
        scrollView.addView(linearLayoutH, this.f1373c.v());
        this.f1374d = scrollView;
    }
}
