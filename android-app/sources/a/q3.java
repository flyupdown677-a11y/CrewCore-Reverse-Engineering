package a;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class q3 extends s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f376a;

    public q3(File file) {
        this.f376a = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q3) && t.e.a(this.f376a, ((q3) obj).f376a);
    }

    public final int hashCode() {
        return this.f376a.hashCode();
    }

    public final String toString() {
        return "Ready(dir=" + this.f376a + ")";
    }
}
