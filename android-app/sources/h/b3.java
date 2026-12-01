package h;

import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PathInterpolator f965a = new PathInterpolator(0.05f, 0.7f, 0.1f, 1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PathInterpolator f966b = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PathInterpolator f967c = new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f968d = (long) ((((float) Math.log(500.0f)) / (Math.min(0.6f, 1.0f) * ((float) Math.sqrt(800.0f)))) * 1000.0f);
}
