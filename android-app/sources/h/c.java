package h;

import a.a5;
import a.v4;
import a.z4;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.DiscordKeysSession$Store;
import dev.crewcore.v3.DiscordLinkService;
import dev.crewcore.v3.LauncherActivity;
import java.io.File;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LauncherActivity f969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a.s1 f971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z4 f972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a5 f973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearLayout f977i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f978j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f979k;
    public final LinearLayout l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinearLayout f980m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f981n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f982o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ScrollView f983p;
    public boolean q;
    public boolean r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f984s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f985t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final v4 f986u;

    public c(LauncherActivity launcherActivity, t tVar, boolean z, String str, String str2, a.e1 e1Var, a.s1 s1Var, z4 z4Var, a5 a5Var) {
        t.e.e(tVar, "components");
        this.f969a = launcherActivity;
        this.f970b = tVar;
        this.f971c = s1Var;
        this.f972d = z4Var;
        this.f973e = a5Var;
        final int i2 = 0;
        LinearLayout linearLayoutH = tVar.h(new View[0]);
        View viewP = t.p(tVar, R.drawable.ic_account, "#C2BDE8", 20);
        ViewGroup.LayoutParams layoutParams = viewP.getLayoutParams();
        t.e.c(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).rightMargin = g0.c(launcherActivity, 12);
        final int i3 = 1;
        LinearLayout linearLayoutE = tVar.e(tVar.z(viewP, tVar.f(str)), tVar.o(12), t.d(tVar, f(R.string.account_provider_short), "#C2BDE8", 4), tVar.o(16), linearLayoutH);
        LinearLayout linearLayoutM = t.m(tVar, g(R.string.account_steps_title, str2), null, tVar.h(tVar.F(1, f(R.string.account_step_open_page)), tVar.F(2, g(R.string.account_step_authenticate, str2)), tVar.F(3, f(R.string.account_step_return)), tVar.F(4, g(R.string.account_step_paste, f(R.string.panel_paste_address), f(R.string.panel_paste_confirm), f(R.string.action_play))), tVar.o(8), tVar.s(g(R.string.account_steps_note, 60), "#9C95D4")), 110);
        View viewP2 = t.p(tVar, R.drawable.ic_check, "#3FD07A", 20);
        ViewGroup.LayoutParams layoutParams2 = viewP2.getLayoutParams();
        t.e.c(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams2).rightMargin = g0.c(launcherActivity, 12);
        LinearLayout linearLayoutE2 = tVar.e(tVar.z(viewP2, tVar.f(f(R.string.account_guest_title))), tVar.o(12), t.d(tVar, f(R.string.account_guest_body), "#C2BDE8", 4));
        TextView textViewS = tVar.s(f(R.string.account_discord_not_signed_in), "#9C95D4");
        this.f974f = textViewS;
        h hVar = new h(launcherActivity, 40);
        this.f975g = hVar;
        View view = hVar.f1076c;
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        t.e.c(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams3).rightMargin = g0.c(launcherActivity, 12);
        LinearLayout linearLayoutZ = tVar.z(view, textViewS);
        String strF = f(R.string.action_discord_sign_in);
        Integer numValueOf = Integer.valueOf(R.drawable.ic_open_in_new);
        LinearLayout linearLayoutJ = tVar.J(strF, numValueOf, new s.a(this) { // from class: h.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f914b;

            {
                this.f914b = this;
            }

            @Override // s.a
            public final Object a() {
                int i4 = i2;
                i.h hVar2 = i.h.f1461a;
                c cVar = this.f914b;
                switch (i4) {
                    case 0:
                        cVar.j();
                        break;
                    case 1:
                        LauncherActivity launcherActivity2 = cVar.f969a;
                        try {
                            launcherActivity2.getSharedPreferences("crewcore.v3.prefs", 0).edit().remove("link.displayName").remove("link.shortId").remove("link.expiresAt").apply();
                            break;
                        } catch (Throwable unused) {
                        }
                        String str3 = cVar.f978j;
                        if (str3 != null) {
                            try {
                                new File(new File(launcherActivity2.getCacheDir(), "avatars"), str3.concat(".img")).delete();
                                break;
                            } catch (Throwable unused2) {
                            }
                        }
                        cVar.f978j = null;
                        try {
                            DiscordKeysSession$Store discordKeysSession$Store = (DiscordKeysSession$Store) a.j1.f235a.a();
                            if (discordKeysSession$Store != null) {
                                discordKeysSession$Store.clear(launcherActivity2);
                            }
                            break;
                        } catch (Throwable unused3) {
                        }
                        cVar.i(cVar.f(R.string.account_keys_sign_in));
                        h hVar3 = cVar.f975g;
                        hVar3.f1077d = false;
                        hVar3.f1078e = null;
                        ImageView imageView = hVar3.f1075b;
                        imageView.setImageDrawable(null);
                        imageView.setVisibility(8);
                        hVar3.f1074a.setVisibility(0);
                        hVar3.f1076c.setVisibility(8);
                        TextView textView = cVar.f974f;
                        textView.setText(cVar.f(R.string.account_discord_not_signed_in));
                        i.f fVar = g0.f1054a;
                        textView.setTextColor(Color.parseColor("#9C95D4"));
                        cVar.f976h.setVisibility(0);
                        cVar.f977i.setVisibility(8);
                        break;
                    case 2:
                        cVar.e();
                        break;
                    default:
                        try {
                            cVar.f969a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://docs.crewcore.online/android/delete-data/")));
                        } catch (Throwable unused4) {
                        }
                        break;
                }
                return hVar2;
            }
        });
        this.f976h = linearLayoutJ;
        LinearLayout linearLayoutI = t.I(tVar, f(R.string.action_discord_use_another), null, null, new s.a(this) { // from class: h.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f914b;

            {
                this.f914b = this;
            }

            @Override // s.a
            public final Object a() {
                int i4 = i3;
                i.h hVar2 = i.h.f1461a;
                c cVar = this.f914b;
                switch (i4) {
                    case 0:
                        cVar.j();
                        break;
                    case 1:
                        LauncherActivity launcherActivity2 = cVar.f969a;
                        try {
                            launcherActivity2.getSharedPreferences("crewcore.v3.prefs", 0).edit().remove("link.displayName").remove("link.shortId").remove("link.expiresAt").apply();
                            break;
                        } catch (Throwable unused) {
                        }
                        String str3 = cVar.f978j;
                        if (str3 != null) {
                            try {
                                new File(new File(launcherActivity2.getCacheDir(), "avatars"), str3.concat(".img")).delete();
                                break;
                            } catch (Throwable unused2) {
                            }
                        }
                        cVar.f978j = null;
                        try {
                            DiscordKeysSession$Store discordKeysSession$Store = (DiscordKeysSession$Store) a.j1.f235a.a();
                            if (discordKeysSession$Store != null) {
                                discordKeysSession$Store.clear(launcherActivity2);
                            }
                            break;
                        } catch (Throwable unused3) {
                        }
                        cVar.i(cVar.f(R.string.account_keys_sign_in));
                        h hVar3 = cVar.f975g;
                        hVar3.f1077d = false;
                        hVar3.f1078e = null;
                        ImageView imageView = hVar3.f1075b;
                        imageView.setImageDrawable(null);
                        imageView.setVisibility(8);
                        hVar3.f1074a.setVisibility(0);
                        hVar3.f1076c.setVisibility(8);
                        TextView textView = cVar.f974f;
                        textView.setText(cVar.f(R.string.account_discord_not_signed_in));
                        i.f fVar = g0.f1054a;
                        textView.setTextColor(Color.parseColor("#9C95D4"));
                        cVar.f976h.setVisibility(0);
                        cVar.f977i.setVisibility(8);
                        break;
                    case 2:
                        cVar.e();
                        break;
                    default:
                        try {
                            cVar.f969a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://docs.crewcore.online/android/delete-data/")));
                        } catch (Throwable unused4) {
                        }
                        break;
                }
                return hVar2;
            }
        }, 6);
        linearLayoutI.setVisibility(8);
        this.f977i = linearLayoutI;
        View viewP3 = t.p(tVar, R.drawable.ic_shield, "#A78BFA", 20);
        ViewGroup.LayoutParams layoutParams4 = viewP3.getLayoutParams();
        t.e.c(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams4).rightMargin = g0.c(launcherActivity, 12);
        final int i4 = 3;
        LinearLayout linearLayoutE3 = tVar.e(tVar.z(viewP3, tVar.f(f(R.string.action_discord_sign_in))), tVar.o(12), tVar.o(4), tVar.s(f(R.string.account_discord_short), "#9C95D4"), tVar.o(4), linearLayoutZ, tVar.o(16), linearLayoutJ, linearLayoutI);
        TextView textViewS2 = tVar.s(f(R.string.account_keys_sign_in), "#9C95D4");
        this.f979k = textViewS2;
        LinearLayout linearLayoutH2 = tVar.h(new View[0]);
        this.l = linearLayoutH2;
        final int i5 = 2;
        View viewI = t.I(tVar, f(R.string.account_keys_refresh), Integer.valueOf(R.drawable.ic_refresh), null, new s.a(this) { // from class: h.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f914b;

            {
                this.f914b = this;
            }

            @Override // s.a
            public final Object a() {
                int i6 = i5;
                i.h hVar2 = i.h.f1461a;
                c cVar = this.f914b;
                switch (i6) {
                    case 0:
                        cVar.j();
                        break;
                    case 1:
                        LauncherActivity launcherActivity2 = cVar.f969a;
                        try {
                            launcherActivity2.getSharedPreferences("crewcore.v3.prefs", 0).edit().remove("link.displayName").remove("link.shortId").remove("link.expiresAt").apply();
                            break;
                        } catch (Throwable unused) {
                        }
                        String str3 = cVar.f978j;
                        if (str3 != null) {
                            try {
                                new File(new File(launcherActivity2.getCacheDir(), "avatars"), str3.concat(".img")).delete();
                                break;
                            } catch (Throwable unused2) {
                            }
                        }
                        cVar.f978j = null;
                        try {
                            DiscordKeysSession$Store discordKeysSession$Store = (DiscordKeysSession$Store) a.j1.f235a.a();
                            if (discordKeysSession$Store != null) {
                                discordKeysSession$Store.clear(launcherActivity2);
                            }
                            break;
                        } catch (Throwable unused3) {
                        }
                        cVar.i(cVar.f(R.string.account_keys_sign_in));
                        h hVar3 = cVar.f975g;
                        hVar3.f1077d = false;
                        hVar3.f1078e = null;
                        ImageView imageView = hVar3.f1075b;
                        imageView.setImageDrawable(null);
                        imageView.setVisibility(8);
                        hVar3.f1074a.setVisibility(0);
                        hVar3.f1076c.setVisibility(8);
                        TextView textView = cVar.f974f;
                        textView.setText(cVar.f(R.string.account_discord_not_signed_in));
                        i.f fVar = g0.f1054a;
                        textView.setTextColor(Color.parseColor("#9C95D4"));
                        cVar.f976h.setVisibility(0);
                        cVar.f977i.setVisibility(8);
                        break;
                    case 2:
                        cVar.e();
                        break;
                    default:
                        try {
                            cVar.f969a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://docs.crewcore.online/android/delete-data/")));
                        } catch (Throwable unused4) {
                        }
                        break;
                }
                return hVar2;
            }
        }, 4);
        View viewP4 = t.p(tVar, R.drawable.ic_copy, "#A78BFA", 20);
        ViewGroup.LayoutParams layoutParams5 = viewP4.getLayoutParams();
        t.e.c(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams5).rightMargin = g0.c(launcherActivity, 12);
        LinearLayout linearLayoutH3 = tVar.h(tVar.o(12), tVar.e(tVar.z(viewP4, tVar.f(f(R.string.account_keys_title))), tVar.o(8), textViewS2, linearLayoutH2, tVar.o(8), viewI));
        linearLayoutH3.setVisibility(((DiscordKeysSession$Store) a.j1.f235a.a()) != null ? 0 : 8);
        LinearLayout linearLayoutH4 = tVar.h(tVar.o(12), linearLayoutE3, linearLayoutH3);
        linearLayoutH4.setVisibility(8);
        this.f980m = linearLayoutH4;
        LinearLayout linearLayoutH5 = tVar.h(t.I(tVar, f(R.string.account_delete_data), numValueOf, null, new s.a(this) { // from class: h.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f914b;

            {
                this.f914b = this;
            }

            @Override // s.a
            public final Object a() {
                int i6 = i4;
                i.h hVar2 = i.h.f1461a;
                c cVar = this.f914b;
                switch (i6) {
                    case 0:
                        cVar.j();
                        break;
                    case 1:
                        LauncherActivity launcherActivity2 = cVar.f969a;
                        try {
                            launcherActivity2.getSharedPreferences("crewcore.v3.prefs", 0).edit().remove("link.displayName").remove("link.shortId").remove("link.expiresAt").apply();
                            break;
                        } catch (Throwable unused) {
                        }
                        String str3 = cVar.f978j;
                        if (str3 != null) {
                            try {
                                new File(new File(launcherActivity2.getCacheDir(), "avatars"), str3.concat(".img")).delete();
                                break;
                            } catch (Throwable unused2) {
                            }
                        }
                        cVar.f978j = null;
                        try {
                            DiscordKeysSession$Store discordKeysSession$Store = (DiscordKeysSession$Store) a.j1.f235a.a();
                            if (discordKeysSession$Store != null) {
                                discordKeysSession$Store.clear(launcherActivity2);
                            }
                            break;
                        } catch (Throwable unused3) {
                        }
                        cVar.i(cVar.f(R.string.account_keys_sign_in));
                        h hVar3 = cVar.f975g;
                        hVar3.f1077d = false;
                        hVar3.f1078e = null;
                        ImageView imageView = hVar3.f1075b;
                        imageView.setImageDrawable(null);
                        imageView.setVisibility(8);
                        hVar3.f1074a.setVisibility(0);
                        hVar3.f1076c.setVisibility(8);
                        TextView textView = cVar.f974f;
                        textView.setText(cVar.f(R.string.account_discord_not_signed_in));
                        i.f fVar = g0.f1054a;
                        textView.setTextColor(Color.parseColor("#9C95D4"));
                        cVar.f976h.setVisibility(0);
                        cVar.f977i.setVisibility(8);
                        break;
                    case 2:
                        cVar.e();
                        break;
                    default:
                        try {
                            cVar.f969a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://docs.crewcore.online/android/delete-data/")));
                        } catch (Throwable unused4) {
                        }
                        break;
                }
                return hVar2;
            }
        }, 4), tVar.s(f(R.string.account_delete_data_hint), "#9C95D4"));
        v1 v1Var = new v1(launcherActivity);
        v1Var.setLayoutParams(new LinearLayout.LayoutParams(g0.c(launcherActivity, 86), g0.c(launcherActivity, 83)));
        v1Var.setPose(R.drawable.mascot_key);
        ScrollView scrollView = new ScrollView(launcherActivity);
        scrollView.setFillViewport(true);
        scrollView.setClipToPadding(false);
        k.c cVar = new k.c(10);
        cVar.add(b.b.x(tVar, launcherActivity, v1Var, f(R.string.nav_account), f(R.string.account_subtitle)));
        cVar.add(tVar.o(20));
        cVar.add(linearLayoutH4);
        if (z) {
            cVar.add(tVar.o(12));
            cVar.add(linearLayoutE);
            cVar.add(tVar.o(12));
            cVar.add(linearLayoutM);
        } else {
            cVar.add(tVar.o(12));
            cVar.add(linearLayoutE2);
        }
        cVar.add(tVar.o(20));
        cVar.add(linearLayoutH5);
        cVar.add(tVar.o(32));
        View[] viewArr = (View[]) b.b.c(cVar).toArray(new View[0]);
        LinearLayout linearLayoutH6 = tVar.h((View[]) Arrays.copyOf(viewArr, viewArr.length));
        int iC = g0.c(launcherActivity, g0.i(launcherActivity));
        linearLayoutH6.setPadding(iC, g0.c(launcherActivity, 24), iC, g0.c(launcherActivity, 96));
        scrollView.addView(linearLayoutH6, tVar.v());
        this.f983p = scrollView;
        this.f986u = new v4(1, this);
        if (z) {
            e1Var.c(linearLayoutH);
        }
    }

    @Override // h.b2
    public final void a(t1 t1Var) {
        t.e.e(t1Var, "state");
        this.f980m.setVisibility((this.f971c == null || !t1Var.f1317i) ? 8 : 0);
        if (!this.q) {
            a.t1 t1VarF = a.c0.f(this.f969a);
            if (t1VarF != null) {
                h(t1VarF.f447a, t1VarF.f448b, null);
            } else {
                this.f976h.setVisibility(0);
                this.f977i.setVisibility(8);
            }
        }
        if (this.f971c != null) {
            a.w1 w1Var = a.s1.f428c;
            a.s1.f428c = null;
            if (w1Var != null) {
                if (this.q && this.f984s) {
                    this.q = false;
                    this.f984s = false;
                    this.f974f.removeCallbacks(this.f986u);
                    this.f976h.setEnabled(true);
                    this.f973e.a();
                }
                d(w1Var);
            }
        }
        if (this.q || this.r || this.f971c == null || !a.s1.f429d.get()) {
            return;
        }
        this.q = true;
        this.f984s = true;
        this.f976h.setEnabled(false);
        this.f973e.a();
        this.f985t = SystemClock.elapsedRealtime();
        this.f986u.run();
    }

    @Override // h.b2
    public final void b() {
        if (this.f980m.getVisibility() != 0 || this.f982o) {
            return;
        }
        e();
    }

    @Override // h.b2
    public final View c() {
        return this.f983p;
    }

    public final void d(a.w1 w1Var) {
        String strF;
        if (w1Var instanceof a.u1) {
            a.u1 u1Var = (a.u1) w1Var;
            String str = u1Var.f474b;
            String str2 = u1Var.f473a;
            h(str2, str, u1Var.f476d);
            try {
                this.f969a.getSharedPreferences("crewcore.v3.prefs", 0).edit().putString("link.displayName", str2).putString("link.shortId", str).putLong("link.expiresAt", u1Var.f475c).apply();
            } catch (Throwable unused) {
            }
            e();
            return;
        }
        if (!(w1Var instanceof a.v1)) {
            throw new i.b();
        }
        switch (((a.v1) w1Var).f494a.ordinal()) {
            case 0:
                strF = f(R.string.refusal_no_consumer);
                break;
            case 1:
                strF = f(R.string.refusal_device_id);
                break;
            case 2:
                strF = f(R.string.refusal_loopback);
                break;
            case 3:
                strF = f(R.string.refusal_transport);
                break;
            case 4:
                strF = f(R.string.refusal_handoff);
                break;
            case 5:
                strF = f(R.string.refusal_auth_url);
                break;
            case 6:
                strF = f(R.string.refusal_browser_unavailable);
                break;
            case 7:
                strF = g(R.string.refusal_browser_blocked, f(R.string.action_discord_sign_in));
                break;
            case 8:
                strF = g(R.string.refusal_timeout, f(R.string.action_discord_sign_in));
                break;
            case 9:
            case 12:
                strF = g(R.string.refusal_no_token, f(R.string.action_discord_sign_in));
                break;
            case 10:
            case 11:
                strF = g(R.string.refusal_wrong_attempt, f(R.string.action_discord_sign_in));
                break;
            case 13:
            case 15:
                strF = g(R.string.refusal_unusable, f(R.string.action_share_logs), LauncherActivity.f792x);
                break;
            case 14:
                strF = f(R.string.refusal_token_expired);
                break;
            case 16:
                strF = f(R.string.refusal_device_mismatch);
                break;
            case 17:
                strF = f(R.string.refusal_write_failed);
                break;
            case 18:
                strF = f(R.string.refusal_already_running);
                break;
            default:
                throw new i.b();
        }
        TextView textView = this.f974f;
        textView.setText(strF);
        i.f fVar = g0.f1054a;
        textView.setTextColor(Color.parseColor("#F7C531"));
    }

    public final void e() {
        Object dVar;
        i.f fVar = a.j1.f235a;
        if (((DiscordKeysSession$Store) fVar.a()) == null || this.f981n) {
            return;
        }
        this.f982o = true;
        LauncherActivity launcherActivity = this.f969a;
        try {
            DiscordKeysSession$Store discordKeysSession$Store = (DiscordKeysSession$Store) fVar.a();
            dVar = Boolean.valueOf(discordKeysSession$Store != null && discordKeysSession$Store.present(launcherActivity));
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        Object obj = Boolean.FALSE;
        if (dVar instanceof i.d) {
            dVar = obj;
        }
        if (!((Boolean) dVar).booleanValue()) {
            i(f(R.string.account_keys_sign_in));
            return;
        }
        this.f981n = true;
        this.l.removeAllViews();
        String strF = f(R.string.account_keys_loading);
        TextView textView = this.f979k;
        textView.setText(strF);
        textView.setVisibility(0);
        new Thread(new a.l1(5, this), "crewcore-user-keys").start();
    }

    public final String f(int i2) {
        String string = this.f969a.getString(i2);
        t.e.d(string, "getString(...)");
        return string;
    }

    public final String g(int i2, Object... objArr) {
        String string = this.f969a.getString(i2, Arrays.copyOf(objArr, objArr.length));
        t.e.d(string, "getString(...)");
        return string;
    }

    public final void h(String str, String str2, String str3) {
        String strG = g(R.string.account_discord_signed_in_as, str);
        TextView textView = this.f974f;
        textView.setText(strG);
        i.f fVar = g0.f1054a;
        textView.setTextColor(Color.parseColor("#3FD07A"));
        this.f976h.setVisibility(8);
        this.f977i.setVisibility(0);
        this.f978j = str2;
        h hVar = this.f975g;
        if (hVar.f1077d && t.e.a(hVar.f1078e, str2)) {
            return;
        }
        hVar.b(str, str2);
        Bitmap bitmapZ = a.n1.z(this.f969a, str2);
        if (bitmapZ != null) {
            hVar.a(bitmapZ);
        } else {
            if (str3 == null) {
                return;
            }
            new Thread(new g.e(this, str3, str2, hVar, 2), "crewcore-avatar-discord").start();
        }
    }

    public final void i(String str) {
        this.l.removeAllViews();
        TextView textView = this.f979k;
        textView.setText(str);
        textView.setVisibility(0);
    }

    public final boolean j() {
        a.s1 s1Var = this.f971c;
        if (s1Var == null || this.q) {
            return true;
        }
        int i2 = 0;
        if (!a.n1.w(this.f969a)) {
            this.f974f.setText(f(R.string.account_offline));
            TextView textView = this.f974f;
            i.f fVar = g0.f1054a;
            textView.setTextColor(Color.parseColor("#F7C531"));
            return false;
        }
        this.q = true;
        this.r = true;
        this.f976h.setEnabled(false);
        TextView textView2 = this.f974f;
        i.f fVar2 = g0.f1054a;
        textView2.setTextColor(Color.parseColor("#C2BDE8"));
        this.f985t = SystemClock.elapsedRealtime();
        this.f986u.run();
        this.f973e.a();
        a.z zVar = new a.z(5, this);
        if (!a.s1.f429d.compareAndSet(false, true)) {
            zVar.c(new a.v1(a.x1.f547s));
            return true;
        }
        int i3 = DiscordLinkService.f766a;
        Context context = s1Var.f430a;
        t.e.e(context, "context");
        try {
            context.startForegroundService(new Intent(context, (Class<?>) DiscordLinkService.class));
        } catch (Throwable unused) {
        }
        a.m1 m1Var = new a.m1(s1Var.b());
        if (!m1Var.f291b) {
            m1Var.f291b = true;
            Thread thread = new Thread(new a.l1(i2, m1Var), "crewcore-discord-heartbeat");
            thread.setDaemon(true);
            m1Var.f292c = thread;
            thread.start();
        }
        new Thread(new a.o1(s1Var, m1Var, zVar, i2), "crewcore-discord-link").start();
        return true;
    }
}
