package p;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ByteArrayOutputStream {
    public final byte[] a() {
        byte[] bArr = ((ByteArrayOutputStream) this).buf;
        t.e.d(bArr, "buf");
        return bArr;
    }
}
