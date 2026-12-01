package dev.crewcore.v3.accounts.googlemerge.gen;

import e.a;
import e.e;
import i.d;
import i.h;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class AuthBridgeAbi {
    public static final AuthBridgeAbi INSTANCE = new AuthBridgeAbi();
    private static final String LIBRARY_NAME = "crewcore_authbridge_google";
    private static final boolean loaded;

    static {
        Object dVar;
        try {
            System.loadLibrary(LIBRARY_NAME);
            dVar = h.f1461a;
        } catch (Throwable th) {
            dVar = new d(th);
        }
        loaded = !(dVar instanceof d);
    }

    private AuthBridgeAbi() {
    }

    private final void destroy(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.clear();
        while (byteBufferDuplicate.hasRemaining()) {
            byteBufferDuplicate.put((byte) 0);
        }
    }

    private final native int nativeArmRaw(long j2, long j3, int i2, ByteBuffer byteBuffer, long j4, int i3, String str);

    private final native int nativeDisarmRaw(long j2, long j3);

    private final native int nativeStateRaw();

    public final e arm(a aVar, ByteBuffer byteBuffer) {
        t.e.e(aVar, "metadata");
        t.e.e(byteBuffer, "credentialBuffer");
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("credential buffer must be direct");
        }
        if (byteBuffer.isReadOnly()) {
            throw new IllegalArgumentException("credential buffer must be mutable");
        }
        boolean z = loaded;
        e eVar = e.f836d;
        if (!z) {
            destroy(byteBuffer);
            return eVar;
        }
        int iNativeArmRaw = nativeArmRaw(aVar.f823a, aVar.f824b, 1, byteBuffer, aVar.f825c, aVar.f826d, aVar.f827e);
        e.f834b.getClass();
        e eVarA = e.d.a(iNativeArmRaw);
        return eVarA == null ? eVar : eVarA;
    }

    public final e disarm(long j2, long j3) {
        boolean z = loaded;
        e eVar = e.f836d;
        if (!z) {
            return eVar;
        }
        int iNativeDisarmRaw = nativeDisarmRaw(j2, j3);
        e.f834b.getClass();
        e eVarA = e.d.a(iNativeDisarmRaw);
        return eVarA == null ? eVar : eVarA;
    }

    public final e state() {
        boolean z = loaded;
        e eVar = e.f836d;
        if (!z) {
            return eVar;
        }
        int iNativeStateRaw = nativeStateRaw();
        e.f834b.getClass();
        e eVarA = e.d.a(iNativeStateRaw);
        return eVarA == null ? eVar : eVarA;
    }
}
