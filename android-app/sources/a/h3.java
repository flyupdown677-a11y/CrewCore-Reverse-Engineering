package a;

import dev.crewcore.v3.GameHostActivity;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GameHostActivity f189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f193e;

    public h3(GameHostActivity gameHostActivity, File file, j jVar) {
        this.f189a = gameHostActivity;
        this.f190b = file;
        this.f191c = jVar;
        this.f192d = new File(file, "bridge");
    }
}
