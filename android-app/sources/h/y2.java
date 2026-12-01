package h;

import a.g6;
import a.u5;
import a.v5;
import a.z4;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Rect;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LauncherActivity f1418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f1419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0 f1420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y0 f1421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w1 f1422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z4 f1423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f1424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j3 f1425h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u2 f1426i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1427j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1428k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1429m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f1430n;

    public y2(LauncherActivity launcherActivity, t tVar, c0 c0Var, y0 y0Var, w1 w1Var, z4 z4Var) {
        t.e.e(tVar, "components");
        t.e.e(c0Var, "shell");
        t.e.e(y0Var, "home");
        t.e.e(w1Var, "mods");
        this.f1418a = launcherActivity;
        this.f1419b = tVar;
        this.f1420c = c0Var;
        this.f1421d = y0Var;
        this.f1422e = w1Var;
        this.f1423f = z4Var;
        this.f1424g = launcherActivity.getSharedPreferences("crewcore.tutorial", 0);
    }

    public final void a(final boolean z) {
        String strName;
        j3 j3Var = this.f1425h;
        if (j3Var == null) {
            return;
        }
        a.n0 n0Var = a.n0.f305a;
        String str = z ? "skipped" : "done";
        u2 u2Var = this.f1426i;
        if (u2Var == null || (strName = u2Var.name()) == null) {
            strName = "-";
        }
        n0Var.a(this.f1418a, "tutorial:" + str + ":" + strName);
        this.f1424g.edit().putBoolean("done", true).putBoolean("pet_shown", true).remove("step").remove("replay").remove("news").apply();
        this.f1420c.f998m = null;
        this.f1422e.f1376f = null;
        this.f1426i = null;
        this.f1427j = false;
        this.f1429m = false;
        this.f1428k = false;
        this.f1430n = 0L;
        this.f1425h = null;
        j3Var.c(new s.a() { // from class: h.r2
            @Override // s.a
            public final Object a() {
                SoundPool soundPool = l0.f1167a;
                l0.a();
                if (z) {
                    y2 y2Var = this;
                    y2Var.f1423f.c(y2Var.h(R.string.tut_skipped));
                }
                return i.h.f1461a;
            }
        });
    }

    public final t2 b() {
        t1 t1Var = this.f1421d.K;
        t2 t2Var = t2.f1324a;
        if (t1Var == null) {
            return t2Var;
        }
        g6 g6Var = t1Var.f1310b;
        boolean z = t1Var.f1309a;
        if (z && g6Var == null) {
            return t2Var;
        }
        if (!z && g6Var != null && t1Var.f1311c != null && t1Var.f1312d == null && !(t1Var.q instanceof d1)) {
            return t2.f1325b;
        }
        if ((g6Var != null ? g6Var.f167a : null) == f.d.f854c) {
            return t2.f1326c;
        }
        return z ? t2Var : t2.f1327d;
    }

    public final boolean c() {
        return this.f1425h != null;
    }

    public final void d(u2 u2Var) {
        int i2;
        String string;
        List listF;
        String strH;
        long j2;
        o0 o0Var = o0.THINK;
        List listQ = j.t.f1483a;
        j3 j3Var = this.f1425h;
        if (j3Var == null) {
            return;
        }
        if (this.f1426i != u2Var) {
            a.n0.f305a.a(this.f1418a, "tutorial:step=" + u2Var.name());
        }
        this.f1426i = u2Var;
        this.f1424g.edit().putString("step", u2Var.name()).apply();
        List listQ2 = this.f1428k ? b.b.q(h(R.string.tut_resume)) : listQ;
        final int i3 = 0;
        this.f1428k = false;
        int iOrdinal = u2Var.ordinal();
        int i4 = 12;
        int i5 = 5;
        final int i6 = 3;
        final int i7 = 2;
        final int i8 = 1;
        int i9 = R.string.tut_btn_next;
        switch (iOrdinal) {
            case 0:
                o0 o0Var2 = o0.WAVE;
                if (this.f1427j) {
                    listF = b.b.q(h(R.string.tut_welcome_replay));
                } else {
                    List list = e2.f1025a;
                    int iOrdinal2 = e2.f1026b.ordinal();
                    if (iOrdinal2 == 0) {
                        int hour = LocalTime.now().getHour();
                        if (5 > hour || hour >= 12) {
                            i2 = (12 > hour || hour >= 18) ? R.string.tut_hello_night : R.string.tut_hello_afternoon;
                        } else {
                            i2 = R.string.tut_hello_morning;
                        }
                        string = this.f1418a.getString(R.string.tut_welcome_1, Arrays.copyOf(new Object[]{h(i2)}, 1));
                        t.e.d(string, "getString(...)");
                    } else if (iOrdinal2 == 1) {
                        string = h(R.string.tut_welcome_halloween);
                    } else if (iOrdinal2 == 2) {
                        string = h(R.string.tut_welcome_christmas);
                    } else {
                        if (iOrdinal2 != 3) {
                            throw new i.b();
                        }
                        string = h(R.string.tut_welcome_newyear);
                    }
                    listF = j.l.F(string, h(this.l ? R.string.tut_welcome_2_update : R.string.tut_welcome_2));
                }
                j3Var.q(new g3(null, null, false, o0Var2, listF, h(R.string.tut_btn_start), null, new n2(this, 8), 192));
                return;
            case 1:
                f(this.f1421d.E);
                int iOrdinal3 = b().ordinal();
                if (iOrdinal3 == 0) {
                    strH = h(R.string.tut_tasks_checking);
                } else if (iOrdinal3 == 1) {
                    strH = h(R.string.tut_tasks_ready);
                } else if (iOrdinal3 == 2) {
                    strH = h(R.string.tut_tasks_missing);
                } else {
                    if (iOrdinal3 != 3) {
                        throw new i.b();
                    }
                    strH = h(R.string.tut_tasks_problem);
                }
                n2 n2Var = new n2(this, 9);
                if (b() != t2.f1326c) {
                    o0Var = null;
                }
                j3Var.q(new g3(n2Var, null, false, o0Var, j.k.V(listQ2, j.l.F(h(R.string.tut_tasks_1), strH)), h(R.string.tut_btn_next), null, new n2(this, 10), 192));
                return;
            case 2:
                final a0 a0Var = a0.MODS;
                j3Var.q(new g3(new s.a(this) { // from class: h.s2

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ y2 f1289b;

                    {
                        this.f1289b = this;
                    }

                    @Override // s.a
                    public final Object a() {
                        switch (i3) {
                            case 0:
                                c0 c0Var = this.f1289b.f1420c;
                                c0Var.getClass();
                                a0 a0Var2 = a0Var;
                                t.e.e(a0Var2, "tab");
                                z zVar = (z) c0Var.f990d.get(a0Var2);
                                return j.l.H(zVar != null ? zVar.f1435e : null);
                            default:
                                c0 c0Var2 = this.f1289b.f1420c;
                                c0Var2.getClass();
                                a0 a0Var3 = a0Var;
                                t.e.e(a0Var3, "tab");
                                z zVar2 = (z) c0Var2.f990d.get(a0Var3);
                                if (zVar2 != null) {
                                    return zVar2.f1435e;
                                }
                                return null;
                        }
                    }
                }, new s.a(this) { // from class: h.s2

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ y2 f1289b;

                    {
                        this.f1289b = this;
                    }

                    @Override // s.a
                    public final Object a() {
                        switch (i8) {
                            case 0:
                                c0 c0Var = this.f1289b.f1420c;
                                c0Var.getClass();
                                a0 a0Var2 = a0Var;
                                t.e.e(a0Var2, "tab");
                                z zVar = (z) c0Var.f990d.get(a0Var2);
                                return j.l.H(zVar != null ? zVar.f1435e : null);
                            default:
                                c0 c0Var2 = this.f1289b.f1420c;
                                c0Var2.getClass();
                                a0 a0Var3 = a0Var;
                                t.e.e(a0Var3, "tab");
                                z zVar2 = (z) c0Var2.f990d.get(a0Var3);
                                if (zVar2 != null) {
                                    return zVar2.f1435e;
                                }
                                return null;
                        }
                    }
                }, true, null, j.k.V(listQ2, b.b.q(g(R.string.tut_tab_mods, h(R.string.nav_mods)))), null, null, new a.i1(17), 128));
                return;
            case 3:
                w1 w1Var = this.f1422e;
                u5 u5Var = v5.f510a;
                View viewI = w1Var.i(u5Var);
                if (viewI == null) {
                    d(u2.f1339e);
                    return;
                }
                String strH2 = h(u5Var.f488c);
                f(viewI);
                boolean z = this.l;
                if (v5.a(this.f1418a, u5Var)) {
                    j3Var.q(new g3(new n2(this, 11), null, false, o0.THUMBS, j.k.V(listQ2, b.b.q(g(z ? R.string.tut_mod_menu_kept : R.string.tut_mod_menu_on, strH2))), h(R.string.tut_btn_next), null, new n2(this, i4), 192));
                    return;
                } else {
                    SpannableStringBuilder spannableStringBuilderG = g(R.string.tut_mod_menu_2, strH2);
                    j3Var.q(new g3(new n2(this, 13), new n2(this, 14), true, null, j.k.V(listQ2, z ? b.b.q(spannableStringBuilderG) : j.l.F(h(R.string.tut_mod_menu_1), spannableStringBuilderG)), null, new n2(this, 19), new a.i1(17), 64));
                    return;
                }
            case 4:
                w1 w1Var2 = this.f1422e;
                final u5 u5Var2 = v5.f511b;
                View viewI2 = w1Var2.i(u5Var2);
                w1 w1Var3 = this.f1422e;
                u5 u5Var3 = v5.f512c;
                View viewI3 = w1Var3.i(u5Var3);
                if (viewI2 == null && viewI3 == null) {
                    d(u2.f1340f);
                    return;
                }
                final String strH3 = h(u5Var2.f488c);
                final String strH4 = h(u5Var3.f488c);
                if (viewI2 == null) {
                    u5Var2 = u5Var3;
                }
                s.a aVar = (viewI2 == null || viewI3 == null) ? new s.a(this) { // from class: h.p2

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ y2 f1256b;

                    {
                        this.f1256b = this;
                    }

                    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
                    @Override // s.a
                    public final Object a() {
                        Object obj;
                        int i10 = i3;
                        TextView textView = null;
                        u5 u5Var4 = u5Var2;
                        y2 y2Var = this.f1256b;
                        switch (i10) {
                            case 0:
                                u5 u5Var5 = v5.f510a;
                                return y2Var.g(v5.a(y2Var.f1418a, u5Var4) ? R.string.tut_mod_fun_one_on : R.string.tut_mod_fun_one, y2Var.h(u5Var4.f488c));
                            case 1:
                                w1 w1Var4 = y2Var.f1422e;
                                View viewI4 = w1Var4.i(u5Var4);
                                LinkedHashMap linkedHashMap = (LinkedHashMap) w1Var4.f1378h;
                                TextView textView2 = (TextView) w1Var4.f1377g;
                                if (textView2.getVisibility() == 0) {
                                    Collection collectionValues = linkedHashMap.values();
                                    t.e.e(collectionValues, "<this>");
                                    if (collectionValues instanceof List) {
                                        List list2 = (List) collectionValues;
                                        if (list2.isEmpty()) {
                                            obj = null;
                                        } else {
                                            obj = list2.get(list2.size() - 1);
                                        }
                                    } else {
                                        Iterator it = collectionValues.iterator();
                                        if (it.hasNext()) {
                                            Object next = it.next();
                                            while (it.hasNext()) {
                                                next = it.next();
                                            }
                                            obj = next;
                                        } else {
                                            obj = null;
                                        }
                                    }
                                    if (obj == linkedHashMap.get(u5Var4)) {
                                        textView = textView2;
                                    }
                                }
                                return j.l.G(viewI4, textView);
                            case 2:
                                u5 u5Var6 = v5.f510a;
                                if (v5.a(y2Var.f1418a, u5Var4)) {
                                    return null;
                                }
                                return y2Var.f1422e.j(u5Var4);
                            default:
                                return j.l.H(y2Var.f1422e.j(u5Var4));
                        }
                    }
                } : new s.a() { // from class: h.o2
                    @Override // s.a
                    public final Object a() {
                        u5 u5Var4 = v5.f512c;
                        y2 y2Var = this.f1228a;
                        return y2Var.g(v5.a(y2Var.f1418a, u5Var4) ? R.string.tut_mod_fun_2_on : R.string.tut_mod_fun_2, strH3, strH4);
                    }
                };
                if (viewI2 != null && viewI3 != null) {
                    listQ = b.b.q(h(R.string.tut_mod_fun_1));
                }
                w2 w2Var = new w2(j.k.V(listQ2, listQ), aVar);
                View[] viewArr = (View[]) j.l.G(viewI2, viewI3).toArray(new View[0]);
                f((View[]) Arrays.copyOf(viewArr, viewArr.length));
                j3Var.q(new g3(new n2(this, i8), null, true, o0.PRESENT, w2Var, h(R.string.tut_btn_next), new n2(this, i7), new n2(this, i6), 64));
                return;
            case 5:
                final u5 u5Var4 = v5.f513d;
                this.f1424g.edit().putBoolean("pet_shown", true).apply();
                View viewI4 = this.f1422e.i(u5Var4);
                if (viewI4 == null) {
                    if (this.f1429m) {
                        a(false);
                        return;
                    } else {
                        d(u2.f1341g);
                        return;
                    }
                }
                if (this.f1429m) {
                    listQ = b.b.q(h(R.string.tut_pet_news));
                }
                x2 x2Var = new x2(j.k.V(j.k.V(listQ2, listQ), j.l.F(g(R.string.tut_pet_1, h(u5Var4.f488c)), h(R.string.tut_pet_2))), this, u5Var4);
                f(viewI4);
                s.a aVar2 = new s.a(this) { // from class: h.p2

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ y2 f1256b;

                    {
                        this.f1256b = this;
                    }

                    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
                    @Override // s.a
                    public final Object a() {
                        Object obj;
                        int i10 = i8;
                        TextView textView = null;
                        u5 u5Var5 = u5Var4;
                        y2 y2Var = this.f1256b;
                        switch (i10) {
                            case 0:
                                u5 u5Var6 = v5.f510a;
                                return y2Var.g(v5.a(y2Var.f1418a, u5Var5) ? R.string.tut_mod_fun_one_on : R.string.tut_mod_fun_one, y2Var.h(u5Var5.f488c));
                            case 1:
                                w1 w1Var4 = y2Var.f1422e;
                                View viewI5 = w1Var4.i(u5Var5);
                                LinkedHashMap linkedHashMap = (LinkedHashMap) w1Var4.f1378h;
                                TextView textView2 = (TextView) w1Var4.f1377g;
                                if (textView2.getVisibility() == 0) {
                                    Collection collectionValues = linkedHashMap.values();
                                    t.e.e(collectionValues, "<this>");
                                    if (collectionValues instanceof List) {
                                        List list2 = (List) collectionValues;
                                        if (list2.isEmpty()) {
                                            obj = null;
                                        } else {
                                            obj = list2.get(list2.size() - 1);
                                        }
                                    } else {
                                        Iterator it = collectionValues.iterator();
                                        if (it.hasNext()) {
                                            Object next = it.next();
                                            while (it.hasNext()) {
                                                next = it.next();
                                            }
                                            obj = next;
                                        } else {
                                            obj = null;
                                        }
                                    }
                                    if (obj == linkedHashMap.get(u5Var5)) {
                                        textView = textView2;
                                    }
                                }
                                return j.l.G(viewI5, textView);
                            case 2:
                                u5 u5Var7 = v5.f510a;
                                if (v5.a(y2Var.f1418a, u5Var5)) {
                                    return null;
                                }
                                return y2Var.f1422e.j(u5Var5);
                            default:
                                return j.l.H(y2Var.f1422e.j(u5Var5));
                        }
                    }
                };
                s.a aVar3 = new s.a(this) { // from class: h.p2

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ y2 f1256b;

                    {
                        this.f1256b = this;
                    }

                    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
                    @Override // s.a
                    public final Object a() {
                        Object obj;
                        int i10 = i7;
                        TextView textView = null;
                        u5 u5Var5 = u5Var4;
                        y2 y2Var = this.f1256b;
                        switch (i10) {
                            case 0:
                                u5 u5Var6 = v5.f510a;
                                return y2Var.g(v5.a(y2Var.f1418a, u5Var5) ? R.string.tut_mod_fun_one_on : R.string.tut_mod_fun_one, y2Var.h(u5Var5.f488c));
                            case 1:
                                w1 w1Var4 = y2Var.f1422e;
                                View viewI5 = w1Var4.i(u5Var5);
                                LinkedHashMap linkedHashMap = (LinkedHashMap) w1Var4.f1378h;
                                TextView textView2 = (TextView) w1Var4.f1377g;
                                if (textView2.getVisibility() == 0) {
                                    Collection collectionValues = linkedHashMap.values();
                                    t.e.e(collectionValues, "<this>");
                                    if (collectionValues instanceof List) {
                                        List list2 = (List) collectionValues;
                                        if (list2.isEmpty()) {
                                            obj = null;
                                        } else {
                                            obj = list2.get(list2.size() - 1);
                                        }
                                    } else {
                                        Iterator it = collectionValues.iterator();
                                        if (it.hasNext()) {
                                            Object next = it.next();
                                            while (it.hasNext()) {
                                                next = it.next();
                                            }
                                            obj = next;
                                        } else {
                                            obj = null;
                                        }
                                    }
                                    if (obj == linkedHashMap.get(u5Var5)) {
                                        textView = textView2;
                                    }
                                }
                                return j.l.G(viewI5, textView);
                            case 2:
                                u5 u5Var7 = v5.f510a;
                                if (v5.a(y2Var.f1418a, u5Var5)) {
                                    return null;
                                }
                                return y2Var.f1422e.j(u5Var5);
                            default:
                                return j.l.H(y2Var.f1422e.j(u5Var5));
                        }
                    }
                };
                o0 o0Var3 = o0.EXCITED;
                if (this.f1429m) {
                    i9 = R.string.tut_btn_ok;
                }
                j3Var.q(new g3(aVar2, aVar3, true, o0Var3, x2Var, h(i9), new s.a(this) { // from class: h.p2

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ y2 f1256b;

                    {
                        this.f1256b = this;
                    }

                    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
                    @Override // s.a
                    public final Object a() {
                        Object obj;
                        int i10 = i6;
                        TextView textView = null;
                        u5 u5Var5 = u5Var4;
                        y2 y2Var = this.f1256b;
                        switch (i10) {
                            case 0:
                                u5 u5Var6 = v5.f510a;
                                return y2Var.g(v5.a(y2Var.f1418a, u5Var5) ? R.string.tut_mod_fun_one_on : R.string.tut_mod_fun_one, y2Var.h(u5Var5.f488c));
                            case 1:
                                w1 w1Var4 = y2Var.f1422e;
                                View viewI5 = w1Var4.i(u5Var5);
                                LinkedHashMap linkedHashMap = (LinkedHashMap) w1Var4.f1378h;
                                TextView textView2 = (TextView) w1Var4.f1377g;
                                if (textView2.getVisibility() == 0) {
                                    Collection collectionValues = linkedHashMap.values();
                                    t.e.e(collectionValues, "<this>");
                                    if (collectionValues instanceof List) {
                                        List list2 = (List) collectionValues;
                                        if (list2.isEmpty()) {
                                            obj = null;
                                        } else {
                                            obj = list2.get(list2.size() - 1);
                                        }
                                    } else {
                                        Iterator it = collectionValues.iterator();
                                        if (it.hasNext()) {
                                            Object next = it.next();
                                            while (it.hasNext()) {
                                                next = it.next();
                                            }
                                            obj = next;
                                        } else {
                                            obj = null;
                                        }
                                    }
                                    if (obj == linkedHashMap.get(u5Var5)) {
                                        textView = textView2;
                                    }
                                }
                                return j.l.G(viewI5, textView);
                            case 2:
                                u5 u5Var7 = v5.f510a;
                                if (v5.a(y2Var.f1418a, u5Var5)) {
                                    return null;
                                }
                                return y2Var.f1422e.j(u5Var5);
                            default:
                                return j.l.H(y2Var.f1422e.j(u5Var5));
                        }
                    }
                }, new n2(this, 4), 64));
                return;
            case 6:
                final a0 a0Var2 = a0.ACCOUNT;
                j3Var.q(new g3(new s.a(this) { // from class: h.s2

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ y2 f1289b;

                    {
                        this.f1289b = this;
                    }

                    @Override // s.a
                    public final Object a() {
                        switch (i3) {
                            case 0:
                                c0 c0Var = this.f1289b.f1420c;
                                c0Var.getClass();
                                a0 a0Var3 = a0Var2;
                                t.e.e(a0Var3, "tab");
                                z zVar = (z) c0Var.f990d.get(a0Var3);
                                return j.l.H(zVar != null ? zVar.f1435e : null);
                            default:
                                c0 c0Var2 = this.f1289b.f1420c;
                                c0Var2.getClass();
                                a0 a0Var4 = a0Var2;
                                t.e.e(a0Var4, "tab");
                                z zVar2 = (z) c0Var2.f990d.get(a0Var4);
                                if (zVar2 != null) {
                                    return zVar2.f1435e;
                                }
                                return null;
                        }
                    }
                }, new s.a(this) { // from class: h.s2

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ y2 f1289b;

                    {
                        this.f1289b = this;
                    }

                    @Override // s.a
                    public final Object a() {
                        switch (i8) {
                            case 0:
                                c0 c0Var = this.f1289b.f1420c;
                                c0Var.getClass();
                                a0 a0Var3 = a0Var2;
                                t.e.e(a0Var3, "tab");
                                z zVar = (z) c0Var.f990d.get(a0Var3);
                                return j.l.H(zVar != null ? zVar.f1435e : null);
                            default:
                                c0 c0Var2 = this.f1289b.f1420c;
                                c0Var2.getClass();
                                a0 a0Var4 = a0Var2;
                                t.e.e(a0Var4, "tab");
                                z zVar2 = (z) c0Var2.f990d.get(a0Var4);
                                if (zVar2 != null) {
                                    return zVar2.f1435e;
                                }
                                return null;
                        }
                    }
                }, true, null, j.k.V(listQ2, b.b.q(g(R.string.tut_tab_account, h(R.string.nav_account)))), null, null, new a.i1(17), 128));
                return;
            case 7:
                j3Var.q(new g3(null, null, false, o0.EXPLAIN, j.k.V(listQ2, j.l.F(h(R.string.tut_account_1), h(R.string.tut_account_2))), h(R.string.tut_btn_next), null, new n2(this, i5), 192));
                return;
            case 8:
                int iOrdinal4 = b().ordinal();
                if (iOrdinal4 != 0) {
                    if (iOrdinal4 != 1) {
                        this.f1430n = 0L;
                        i(j3Var, listQ2);
                        return;
                    } else {
                        this.f1430n = 0L;
                        f(this.f1421d.F.f942i);
                        j3Var.q(new g3(new n2(this, 6), new n2(this, 7), true, null, j.k.V(listQ2, b.b.q(g(R.string.tut_play, h(R.string.action_play)))), null, null, new a.i1(17), 192));
                        return;
                    }
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (!listQ2.isEmpty()) {
                    this.f1428k = true;
                }
                if (this.f1430n == 0) {
                    this.f1430n = jUptimeMillis;
                    j2 = jUptimeMillis;
                    j3Var.q(new g3(null, null, false, o0Var, b.b.q(h(R.string.tut_play_wait)), null, null, new a.i1(17), 192));
                } else {
                    j2 = jUptimeMillis;
                }
                if (j2 - this.f1430n < 25000) {
                    j3Var.postDelayed(new a.l1(15, this), 400L);
                    return;
                } else {
                    this.f1430n = 0L;
                    i(j3Var, listQ2);
                    return;
                }
            default:
                throw new i.b();
        }
    }

    public final void e(boolean z, boolean z2) {
        if (c()) {
            return;
        }
        this.l = !z;
        SharedPreferences sharedPreferences = this.f1424g;
        u2 u2Var = null;
        String string = sharedPreferences.getString("step", null);
        if (string != null) {
            for (u2 u2Var2 : u2.values()) {
                if (t.e.a(u2Var2.name(), string)) {
                    u2Var = u2Var2;
                    break;
                }
            }
        }
        if (u2Var != null) {
            this.f1427j = sharedPreferences.getBoolean("replay", false);
            this.f1429m = sharedPreferences.getBoolean("news", false);
            this.f1428k = (u2Var == u2.f1335a || z2) ? false : true;
            j(u2Var);
            return;
        }
        if (!sharedPreferences.getBoolean("done", false)) {
            j(u2.f1335a);
        } else {
            if (sharedPreferences.getBoolean("pet_shown", false)) {
                return;
            }
            this.f1429m = true;
            sharedPreferences.edit().putBoolean("news", true).apply();
            j(u2.f1340f);
        }
    }

    public final void f(View... viewArr) {
        int iHeight;
        View view = (View) j.i.H(viewArr);
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        while (parent != null && !(parent instanceof ScrollView)) {
            parent = parent.getParent();
        }
        ScrollView scrollView = parent instanceof ScrollView ? (ScrollView) parent : null;
        if (scrollView == null) {
            return;
        }
        Rect rect = new Rect();
        for (View view2 : viewArr) {
            Rect rect2 = new Rect(0, 0, view2.getWidth(), view2.getHeight());
            scrollView.offsetDescendantRectToMyCoords(view2, rect2);
            if (rect.isEmpty()) {
                rect.set(rect2);
            } else {
                rect.union(rect2);
            }
        }
        int height = scrollView.getHeight();
        c0 c0Var = this.f1420c;
        LinearLayout linearLayout = c0Var.f997k;
        int height2 = height - (linearLayout.getHeight() > 0 ? linearLayout.getHeight() : c0Var.f993g);
        View childAt = scrollView.getChildAt(0);
        if (childAt != null) {
            int height3 = childAt.getHeight();
            if (height2 <= 0) {
                return;
            }
            int iMax = Math.max(0, height3 - scrollView.getHeight());
            if (rect.height() > height2 * 0.45f) {
                int i2 = rect.top;
                i.f fVar = g0.f1054a;
                iHeight = i2 - g0.c(this.f1418a, 84);
            } else {
                iHeight = rect.top - ((height2 - rect.height()) / 2);
            }
            scrollView.scrollTo(0, b.b.i(iHeight, 0, iMax));
        }
    }

    public final SpannableStringBuilder g(int i2, String... strArr) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f1418a.getString(i2, Arrays.copyOf(strArr, strArr.length)));
        for (String str : strArr) {
            for (int iP = y.i.p(spannableStringBuilder, str, 0, false, 6); iP >= 0; iP = y.i.p(spannableStringBuilder, str, str.length() + iP, false, 4)) {
                i.f fVar = g0.f1054a;
                spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#7C3AED")), iP, str.length() + iP, 33);
            }
        }
        return spannableStringBuilder;
    }

    public final String h(int i2) {
        String string = this.f1418a.getString(i2);
        t.e.d(string, "getString(...)");
        return string;
    }

    public final void i(j3 j3Var, List list) {
        f(this.f1421d.z.f1112g);
        j3Var.q(new g3(new n2(this, 15), null, false, o0.OOPS, j.k.V(list, b.b.q(g(R.string.tut_not_ready, h(R.string.action_play)))), h(R.string.tut_btn_ok), null, new n2(this, 16), 192));
    }

    public final void j(u2 u2Var) {
        a0 a0Var;
        y0 y0Var = this.f1421d;
        y0Var.q.edit().putBoolean("ui.home_coach_seen", true).apply();
        y0Var.f1411v.setVisibility(8);
        SoundPool soundPool = l0.f1167a;
        SoundPool soundPool2 = l0.f1167a;
        int i2 = 0;
        LauncherActivity launcherActivity = this.f1418a;
        if (soundPool2 == null) {
            l0.f1176j = launcherActivity.getApplicationContext();
            try {
                SoundPool soundPoolBuild = new SoundPool.Builder().setMaxStreams(4).setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(4).build()).build();
                j.i.G(l0.f1169c);
                soundPoolBuild.setOnLoadCompleteListener(new j0());
                for (k0 k0Var : k0.values()) {
                    l0.f1168b[k0Var.ordinal()] = soundPoolBuild.load(launcherActivity.getApplicationContext(), k0Var.f1158a, 1);
                }
                l0.f1167a = soundPoolBuild;
            } catch (Throwable unused) {
            }
        }
        final j3 j3Var = new j3(launcherActivity, this.f1419b);
        j3Var.setOnSkip(new n2(this, i2));
        final int[] iArr = new int[2];
        final int[] iArr2 = new int[2];
        j3Var.setContentBottom(new s.a() { // from class: h.q2
            @Override // s.a
            public final Object a() {
                FrameLayout frameLayout = this.f1263a.f1420c.l;
                if (frameLayout.getHeight() == 0) {
                    return null;
                }
                int[] iArr3 = iArr;
                frameLayout.getLocationInWindow(iArr3);
                j3 j3Var2 = j3Var;
                int[] iArr4 = iArr2;
                j3Var2.getLocationInWindow(iArr4);
                return Float.valueOf(iArr3[1] - iArr4[1]);
            }
        });
        c0 c0Var = this.f1420c;
        c0Var.f994h.addView(j3Var);
        this.f1425h = j3Var;
        int i3 = 9;
        c0Var.f998m = new a.z(i3, this);
        this.f1422e.f1376f = new a.p1(2, this);
        a.n0 n0Var = a.n0.f305a;
        String strName = u2Var.name();
        boolean z = this.f1427j;
        String str = z ? ":replay" : "";
        String str2 = this.f1428k ? ":resumed" : "";
        String str3 = (!this.l || z) ? "" : ":upgraded";
        String str4 = this.f1429m ? ":news" : "";
        StringBuilder sbD = a.k.d("tutorial:start:", strName, str, str2, str3);
        sbD.append(str4);
        n0Var.a(launcherActivity, sbD.toString());
        switch (u2Var.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 8:
                a0Var = a0.HOME;
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                a0Var = a0.MODS;
                break;
            case 7:
                a0Var = a0.ACCOUNT;
                break;
            default:
                throw new i.b();
        }
        if (c0Var.f991e == a0Var) {
            d(u2Var);
        } else {
            c0Var.b(a0Var, false);
            j3Var.postDelayed(new a.o1(this, j3Var, u2Var, i3), 320L);
        }
    }
}
