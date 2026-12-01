package a;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public StringBuilder f592a;

    public static void b(StringBuilder sb) {
        int length = sb.length();
        for (int i2 = 0; i2 < length; i2++) {
            sb.setCharAt(i2, (char) 0);
        }
        sb.setLength(0);
    }

    public final synchronized void a() {
        try {
            StringBuilder sb = this.f592a;
            if (sb != null) {
                b(sb);
            }
            this.f592a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String toString() {
        return "ClipboardMergeOffer.Candidate(<redacted>)";
    }
}
