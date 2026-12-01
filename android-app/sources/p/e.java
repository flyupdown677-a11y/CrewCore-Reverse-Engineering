package p;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File[] f1515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1516d;

    @Override // p.g
    public final File a() {
        boolean z = this.f1514b;
        File file = this.f1522a;
        if (!z) {
            this.f1514b = true;
            return file;
        }
        File[] fileArr = this.f1515c;
        if (fileArr != null && this.f1516d >= fileArr.length) {
            return null;
        }
        if (fileArr == null) {
            File[] fileArrListFiles = file.listFiles();
            this.f1515c = fileArrListFiles;
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return null;
            }
        }
        File[] fileArr2 = this.f1515c;
        t.e.b(fileArr2);
        int i2 = this.f1516d;
        this.f1516d = i2 + 1;
        return fileArr2[i2];
    }
}
