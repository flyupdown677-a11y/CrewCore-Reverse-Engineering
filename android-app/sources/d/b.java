package d;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f681a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f682b = new b();

    public static void a(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.clear();
        while (byteBufferDuplicate.hasRemaining()) {
            byteBufferDuplicate.put((byte) 0);
        }
    }
}
