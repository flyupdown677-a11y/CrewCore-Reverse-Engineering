package h;

import dev.crewcore.modloader.v3.R;

/* JADX INFO: loaded from: classes.dex */
public enum a0 {
    HOME(0, R.string.nav_home, R.drawable.ic_home),
    MODS(1, R.string.nav_mods, R.drawable.ic_mods),
    ACCOUNT(2, R.string.nav_account, R.drawable.ic_account),
    SETTINGS(3, R.string.nav_settings, R.drawable.ic_settings),
    HELP(4, R.string.nav_help, R.drawable.ic_help);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f923c;

    a0(int i2, int i3, int i4) {
        this.f921a = i2;
        this.f922b = i3;
        this.f923c = i4;
    }
}
