package a;

/* JADX INFO: loaded from: classes.dex */
public enum c3 {
    NONE("no Google sign-in armed", false),
    ARMED("armed a new sign-in", true),
    REUSED("re-armed the kept sign-in", true),
    LAPSED("the kept sign-in had expired - not armed", false),
    REFUSED("the kept sign-in was refused - not armed", false),
    OFFLINE("offline - the kept sign-in was not checked", false),
    ARM_FAILED("arming failed", false);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f73b;

    c3(String str, boolean z) {
        this.f72a = str;
        this.f73b = z;
    }
}
