package a;

import android.content.pm.ApplicationInfo;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ApplicationInfo f212d;

    public i2(File file, ArrayList arrayList, File file2, ApplicationInfo applicationInfo) {
        this.f209a = file;
        this.f210b = arrayList;
        this.f211c = file2;
        this.f212d = applicationInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return this.f209a.equals(i2Var.f209a) && this.f210b.equals(i2Var.f210b) && this.f211c.equals(i2Var.f211c) && this.f212d.equals(i2Var.f212d);
    }

    public final int hashCode() {
        return this.f212d.hashCode() + ((this.f211c.hashCode() + ((this.f210b.hashCode() + (this.f209a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "GamePackageInfo(sourceApk=" + this.f209a + ", splitApks=" + this.f210b + ", nativeLibraryDir=" + this.f211c + ", applicationInfo=" + this.f212d + ")";
    }
}
