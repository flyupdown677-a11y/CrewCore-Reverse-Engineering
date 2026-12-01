package p;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File[] f1510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1512e;

    @Override // p.g
    public final File a() {
        boolean z = this.f1512e;
        File file = this.f1522a;
        if (!z && this.f1510c == null) {
            File[] fileArrListFiles = file.listFiles();
            this.f1510c = fileArrListFiles;
            if (fileArrListFiles == null) {
                this.f1512e = true;
            }
        }
        File[] fileArr = this.f1510c;
        if (fileArr == null || this.f1511d >= fileArr.length) {
            if (this.f1509b) {
                return null;
            }
            this.f1509b = true;
            return file;
        }
        t.e.b(fileArr);
        int i2 = this.f1511d;
        this.f1511d = i2 + 1;
        return fileArr[i2];
    }
}
