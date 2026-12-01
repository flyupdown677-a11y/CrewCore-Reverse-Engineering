package dev.crewcore.v3.panels;

import a.a0;
import a.d6;
import a.g3;
import a.i1;
import a.m5;
import a.n0;
import a.n1;
import a.n5;
import a.o1;
import a.o2;
import a.o5;
import a.p5;
import a.q5;
import a.r1;
import a.r5;
import a.x6;
import a.y;
import a.z;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import b.n;
import d.c;
import d.d;
import d.e;
import d.e0;
import d.g;
import d.k;
import d.o;
import d.p;
import d.s;
import d.u;
import dev.crewcore.modloader.v3.R;
import dev.crewcore.v3.LauncherActivity;
import dev.crewcore.v3.accounts.googlemerge.gen.AuthBridgeAbi;
import dev.crewcore.v3.b;
import dev.crewcore.v3.panels.LauncherUiSectionImpl;
import g.l;
import g.q;
import g.r;
import h.g0;
import h.h;
import h.t;
import i.a;
import i.f;
import j.m;
import j.x;
import java.io.File;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import t.j;
import y.i;

/* JADX INFO: loaded from: classes.dex */
public final class LauncherUiSectionImpl implements LauncherActivity.UiSectionSink {
    private static final l Companion = new l();

    @Deprecated
    public static final String SIGN_IN_PAGE_URL = "https://accounts.innersloth.com/account-management";
    private static volatile boolean reuseAttempted;
    private h accountAvatar;
    private String accountAvatarHandle;
    private LinearLayout accountRow;
    private TextView accountView;
    private TextView adviceLine;
    private a0 clipboard;
    private q5 memory;
    private y offerCandidate;
    private View offerCard;
    private volatile g operation;
    private TextView outcomeLine;
    private String pendingUrl;
    private Handler pollHandler;
    private Runnable pollRunnable;
    private TextView recallLine;
    private volatile int removalGeneration;
    private View stateDot;
    private TextView stateView;
    private final a labAudiences$delegate = new f(new i1(8));
    private volatile b reuse = b.f818a;
    private final e sharedReplayGuard = new e();
    private final r5 mergeGate = new o2();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:106:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:114:0x0206  */
    /* JADX WARN: Code duplicated, block: B:115:0x0213  */
    /* JADX WARN: Code duplicated, block: B:150:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x014d A[EDGE_INSN: B:159:0x014d->B:72:0x014d BREAK  A[LOOP:0: B:62:0x012d->B:71:0x0148], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x014d A[EDGE_INSN: B:160:0x014d->B:72:0x014d BREAK  A[LOOP:0: B:62:0x012d->B:71:0x0148], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:60:0x0104  */
    /* JADX WARN: Code duplicated, block: B:61:0x0111  */
    /* JADX WARN: Code duplicated, block: B:64:0x0131  */
    /* JADX WARN: Code duplicated, block: B:71:0x0148 A[LOOP:0: B:62:0x012d->B:71:0x0148, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x0164  */
    /* JADX WARN: Code duplicated, block: B:79:0x0176 A[Catch: all -> 0x01a3, TryCatch #3 {, blocks: (B:77:0x0172, B:79:0x0176, B:81:0x0179, B:82:0x017c, B:84:0x018e, B:88:0x0194, B:89:0x019a, B:90:0x019b, B:91:0x01a2, B:83:0x0181), top: B:154:0x0172, outer: #0, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0179 A[Catch: all -> 0x01a3, TryCatch #3 {, blocks: (B:77:0x0172, B:79:0x0176, B:81:0x0179, B:82:0x017c, B:84:0x018e, B:88:0x0194, B:89:0x019a, B:90:0x019b, B:91:0x01a2, B:83:0x0181), top: B:154:0x0172, outer: #0, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x017c A[Catch: all -> 0x01a3, TRY_LEAVE, TryCatch #3 {, blocks: (B:77:0x0172, B:79:0x0176, B:81:0x0179, B:82:0x017c, B:84:0x018e, B:88:0x0194, B:89:0x019a, B:90:0x019b, B:91:0x01a2, B:83:0x0181), top: B:154:0x0172, outer: #0, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x019b A[Catch: all -> 0x01a3, TryCatch #3 {, blocks: (B:77:0x0172, B:79:0x0176, B:81:0x0179, B:82:0x017c, B:84:0x018e, B:88:0x0194, B:89:0x019a, B:90:0x019b, B:91:0x01a2, B:83:0x0181), top: B:154:0x0172, outer: #0, inners: #2 }] */
    public final void applyConfirmed(Activity activity, g gVar, String str, boolean z) {
        c cVar;
        long j2;
        p pVar;
        e eVar;
        d dVar;
        boolean zAdd;
        String str2;
        Object dVar2;
        UUID uuid;
        e.a aVar;
        String str3;
        StringBuilder sb;
        int length;
        int i2;
        long j3;
        String string;
        e.e eVarArm;
        int iOrdinal;
        c cVar2;
        Long l;
        b.g gVar2;
        b.g gVar3;
        byte[] bArr;
        ByteBuffer byteBufferAllocateDirect;
        char cCharAt;
        String str4;
        boolean zD;
        b.g gVar4 = gVar.f711c;
        gVar4.getClass();
        c.a aVar2 = c.a.f671g;
        if (!(gVar4.b(aVar2) instanceof b.c)) {
            n0.f305a.a(activity, "auth:confirm-refused");
            setStatus(s(activity, R.string.panel_confirmation_refused), "#FF6B73");
            return;
        }
        if (gVar.f711c.f652b == aVar2 && (cVar = gVar.f712d) != null) {
            e0 e0Var = cVar.f689d;
            e0Var.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j4 = e0Var.f706c;
            if (jElapsedRealtime < j4) {
                pVar = p.F;
            } else {
                long j5 = (jElapsedRealtime - j4) / 1000;
                if (j5 > 31536000) {
                    pVar = p.F;
                } else {
                    j2 = 300;
                    long j6 = e0Var.f705b + j5;
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    if (0 > jCurrentTimeMillis || jCurrentTimeMillis >= 253402300800L || jCurrentTimeMillis < j6 - 60 || jCurrentTimeMillis > 60 + j6) {
                        pVar = p.F;
                    } else {
                        pVar = e0Var.f704a - Math.max(j6, jCurrentTimeMillis) < 300 ? p.E : null;
                    }
                }
                if (pVar != null) {
                    gVar.f711c.a();
                } else {
                    eVar = gVar.f709a;
                    dVar = cVar.f691f;
                    synchronized (eVar) {
                        t.e.e(dVar, "fingerprint");
                        HashSet hashSet = eVar.f703b;
                        byte[] bArr2 = dVar.f692a;
                        byte[] bArrCopyOf = Arrays.copyOf(bArr2, bArr2.length);
                        t.e.d(bArrCopyOf, "copyOf(...)");
                        zAdd = hashSet.add(new d(bArrCopyOf));
                    }
                    if (zAdd) {
                        str2 = gVar.f713e;
                        if (str2 == null) {
                            pVar = p.I;
                            gVar.b();
                            gVar.f711c.e(c.a.f679p);
                        } else {
                            try {
                                dVar2 = UUID.fromString(str2);
                            } catch (Throwable th) {
                                dVar2 = new i.d(th);
                            }
                            if (dVar2 instanceof i.d) {
                                dVar2 = null;
                            }
                            uuid = (UUID) dVar2;
                            if (uuid == null) {
                                pVar = p.I;
                                gVar.b();
                                gVar.f711c.e(c.a.f679p);
                            } else {
                                long mostSignificantBits = uuid.getMostSignificantBits();
                                long leastSignificantBits = uuid.getLeastSignificantBits();
                                long j7 = cVar.f689d.f704a;
                                int i3 = cVar.f688c;
                                str3 = cVar.f686a;
                                sb = new StringBuilder();
                                length = str3.length();
                                i2 = 0;
                                while (true) {
                                    j3 = j2;
                                    if (i2 >= length) {
                                        cCharAt = str3.charAt(i2);
                                        if (' ' <= cCharAt && cCharAt < 127) {
                                            sb.append(cCharAt);
                                        }
                                        if (sb.length() != 64) {
                                            break;
                                        }
                                        i2++;
                                        j2 = j3;
                                    } else {
                                        break;
                                    }
                                }
                                String string2 = sb.toString();
                                t.e.d(string2, "toString(...)");
                                string = i.L(string2).toString();
                                if (string.length() == 0) {
                                    string = "Player";
                                }
                                aVar = new e.a(mostSignificantBits, leastSignificantBits, j7, i3, string);
                                try {
                                    synchronized (cVar) {
                                        bArr = cVar.f690e;
                                        if (bArr != null) {
                                            throw new IllegalStateException("credential is destroyed");
                                        }
                                        if (bArr.length == 0) {
                                            eVarArm = e.e.f836d;
                                        } else {
                                            byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
                                            try {
                                                byteBufferAllocateDirect.put(bArr).clear();
                                                eVarArm = AuthBridgeAbi.INSTANCE.arm(aVar, byteBufferAllocateDirect);
                                                d.b.a(byteBufferAllocateDirect);
                                            } catch (Throwable th2) {
                                                t.e.b(byteBufferAllocateDirect);
                                                d.b.a(byteBufferAllocateDirect);
                                                throw th2;
                                            }
                                        }
                                    }
                                } catch (RuntimeException unused) {
                                    eVarArm = e.e.f836d;
                                }
                                iOrdinal = eVarArm.ordinal();
                                if (iOrdinal != 1 || iOrdinal == 2) {
                                    gVar.f714f = uuid;
                                    cVar2 = gVar.f712d;
                                    if (cVar2 != null) {
                                        cVar2.close();
                                    }
                                    l = null;
                                    gVar.f712d = null;
                                    gVar2 = gVar.f711c;
                                    gVar2.getClass();
                                    if (!(gVar2.b(c.a.f672h) instanceof b.c)) {
                                        gVar.b();
                                        gVar.f711c.e(c.a.f679p);
                                        pVar = p.I;
                                    } else if (eVarArm == e.e.f835c) {
                                        gVar3 = gVar.f711c;
                                        gVar3.getClass();
                                        if (gVar3.b(c.a.f673i) instanceof b.c) {
                                            pVar = null;
                                        } else {
                                            gVar.b();
                                            gVar.f711c.e(c.a.f679p);
                                            pVar = p.I;
                                        }
                                    } else {
                                        pVar = null;
                                    }
                                } else {
                                    if (iOrdinal != 6) {
                                        pVar = p.H;
                                        gVar.b();
                                        gVar.f711c.e(c.a.f679p);
                                    } else {
                                        gVar.f711c.a();
                                        pVar = p.E;
                                    }
                                    l = null;
                                }
                            }
                        }
                    } else {
                        b.g gVar5 = gVar.f711c;
                        str4 = gVar.f713e;
                        if (str4 == null) {
                            str4 = "";
                        }
                        gVar5.d(str4);
                        pVar = p.G;
                    }
                }
                j3 = j2;
                l = null;
            }
            j2 = 300;
            if (pVar != null) {
                gVar.f711c.a();
            } else {
                eVar = gVar.f709a;
                dVar = cVar.f691f;
                synchronized (eVar) {
                    t.e.e(dVar, "fingerprint");
                    HashSet hashSet2 = eVar.f703b;
                    byte[] bArr3 = dVar.f692a;
                    byte[] bArrCopyOf2 = Arrays.copyOf(bArr3, bArr3.length);
                    t.e.d(bArrCopyOf2, "copyOf(...)");
                    zAdd = hashSet2.add(new d(bArrCopyOf2));
                    if (zAdd) {
                        b.g gVar6 = gVar.f711c;
                        str4 = gVar.f713e;
                        if (str4 == null) {
                            str4 = "";
                        }
                        gVar6.d(str4);
                        pVar = p.G;
                    } else {
                        str2 = gVar.f713e;
                        if (str2 == null) {
                            pVar = p.I;
                            gVar.b();
                            gVar.f711c.e(c.a.f679p);
                        } else {
                            dVar2 = UUID.fromString(str2);
                            if (dVar2 instanceof i.d) {
                                dVar2 = null;
                            }
                            uuid = (UUID) dVar2;
                            if (uuid == null) {
                                pVar = p.I;
                                gVar.b();
                                gVar.f711c.e(c.a.f679p);
                            } else {
                                long mostSignificantBits2 = uuid.getMostSignificantBits();
                                long leastSignificantBits2 = uuid.getLeastSignificantBits();
                                long j8 = cVar.f689d.f704a;
                                int i4 = cVar.f688c;
                                str3 = cVar.f686a;
                                sb = new StringBuilder();
                                length = str3.length();
                                i2 = 0;
                                while (true) {
                                    j3 = j2;
                                    if (i2 >= length) {
                                        cCharAt = str3.charAt(i2);
                                        if (' ' <= cCharAt) {
                                            sb.append(cCharAt);
                                        }
                                        if (sb.length() != 64) {
                                            break;
                                            break;
                                        } else {
                                            i2++;
                                            j2 = j3;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                String string3 = sb.toString();
                                t.e.d(string3, "toString(...)");
                                string = i.L(string3).toString();
                                if (string.length() == 0) {
                                    string = "Player";
                                }
                                aVar = new e.a(mostSignificantBits2, leastSignificantBits2, j8, i4, string);
                                synchronized (cVar) {
                                    bArr = cVar.f690e;
                                    if (bArr != null) {
                                        throw new IllegalStateException("credential is destroyed");
                                    }
                                    if (bArr.length == 0) {
                                        eVarArm = e.e.f836d;
                                    } else {
                                        byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
                                        byteBufferAllocateDirect.put(bArr).clear();
                                        eVarArm = AuthBridgeAbi.INSTANCE.arm(aVar, byteBufferAllocateDirect);
                                        d.b.a(byteBufferAllocateDirect);
                                    }
                                    iOrdinal = eVarArm.ordinal();
                                    if (iOrdinal != 1) {
                                    }
                                    gVar.f714f = uuid;
                                    cVar2 = gVar.f712d;
                                    if (cVar2 != null) {
                                        cVar2.close();
                                    }
                                    l = null;
                                    gVar.f712d = null;
                                    gVar2 = gVar.f711c;
                                    gVar2.getClass();
                                    if (!(gVar2.b(c.a.f672h) instanceof b.c)) {
                                        gVar.b();
                                        gVar.f711c.e(c.a.f679p);
                                        pVar = p.I;
                                    } else if (eVarArm == e.e.f835c) {
                                        gVar3 = gVar.f711c;
                                        gVar3.getClass();
                                        if (gVar3.b(c.a.f673i) instanceof b.c) {
                                            gVar.b();
                                            gVar.f711c.e(c.a.f679p);
                                            pVar = p.I;
                                        } else {
                                            pVar = null;
                                        }
                                    } else {
                                        pVar = null;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            j3 = j2;
            l = null;
        } else {
            pVar = p.I;
            l = null;
            j3 = 300;
        }
        if (pVar != null) {
            n0.f305a.a(activity, "auth:arm-rejected:" + pVar.name());
            setStatus(explain(activity, pVar), "#FF6B73");
            return;
        }
        n0 n0Var = n0.f305a;
        n0Var.a(activity, z ? "auth:armed:reused" : "auth:armed");
        this.reuse = b.f820c;
        q5 q5Var = this.memory;
        if (q5Var != null) {
            p5 p5VarC = q5Var.c();
            q5Var.b(new p5(true, o5.f343a, (Long) q5Var.f382b.a(), p5VarC.f360a ? p5VarC.f363d + 1 : 1));
        }
        refreshRecall();
        n nVar = gVar.f711c.f653c;
        Long l2 = nVar != null ? nVar.f660b : l;
        if (l2 != null) {
            long jLongValue = l2.longValue();
            t.e.e(str, "address");
            try {
                zD = new a.e((Context) activity).d("googlemerge", jLongValue + "\n" + str);
            } catch (Exception unused2) {
                zD = false;
            }
            n0Var.a(activity, "auth:address-kept:" + zD);
        }
        setStatus((!z || l2 == null) ? s(activity, R.string.panel_ready_open_game) : s(activity, R.string.panel_reused_open_game, clockTime(activity, l2.longValue() - j3)), "#F7C531");
        startBoundaryPoll(activity, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i.h attach$lambda$16(LauncherUiSectionImpl launcherUiSectionImpl, Activity activity) {
        launcherUiSectionImpl.useOffer(activity);
        return i.h.f1461a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i.h attach$lambda$17(LauncherUiSectionImpl launcherUiSectionImpl) {
        launcherUiSectionImpl.hideOffer();
        return i.h.f1461a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i.h attach$lambda$20(LauncherUiSectionImpl launcherUiSectionImpl, Activity activity) {
        launcherUiSectionImpl.clearClipboard(activity);
        return i.h.f1461a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i.h attach$lambda$26(LauncherUiSectionImpl launcherUiSectionImpl, Activity activity) {
        Object dVar;
        i.h hVar = i.h.f1461a;
        try {
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(SIGN_IN_PAGE_URL)));
            dVar = hVar;
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (i.e.a(dVar) != null) {
            launcherUiSectionImpl.showToast(activity, launcherUiSectionImpl.s(activity, R.string.browser_unavailable));
        }
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i.h attach$lambda$28(LauncherUiSectionImpl launcherUiSectionImpl, Activity activity) {
        y yVarA;
        a0 a0Var = launcherUiSectionImpl.clipboard;
        if (a0Var != null && (yVarA = a0Var.a(a.e0.f95b)) != null) {
            synchronized (yVarA) {
                try {
                    StringBuilder sb = yVarA.f592a;
                    if (sb != null) {
                        yVarA.f592a = null;
                        try {
                            attach$lambda$28$lambda$27(launcherUiSectionImpl, sb);
                            y.b(sb);
                        } catch (Throwable th) {
                            y.b(sb);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        launcherUiSectionImpl.hideOffer();
        launcherUiSectionImpl.showPasteDialog(activity);
        return i.h.f1461a;
    }

    private static final i.h attach$lambda$28$lambda$27(LauncherUiSectionImpl launcherUiSectionImpl, CharSequence charSequence) {
        t.e.e(charSequence, "text");
        launcherUiSectionImpl.pendingUrl = charSequence.toString();
        return i.h.f1461a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i.h attach$lambda$30(LauncherUiSectionImpl launcherUiSectionImpl, Activity activity) {
        boolean zIsFile;
        q5 q5Var;
        c.a aVar;
        i.h hVar = i.h.f1461a;
        launcherUiSectionImpl.removalGeneration++;
        t.e.e(activity, "context");
        try {
            Pattern patternCompile = Pattern.compile("[a-z0-9_-]{1,32}");
            t.e.d(patternCompile, "compile(...)");
            if (!patternCompile.matcher("googlemerge").matches()) {
                throw new IllegalArgumentException("invalid record name");
            }
            zIsFile = new File(new File(activity.getNoBackupFilesDir(), "vault"), "googlemerge".concat(".bin")).isFile();
            try {
                new a.e((Context) activity).f("googlemerge");
            } catch (Exception unused) {
            }
            g gVar = launcherUiSectionImpl.operation;
            int i2 = R.string.panel_sign_in_removed;
            if (gVar != null && ((aVar = gVar.f711c.f652b) == c.a.f671g || aVar == c.a.f672h || aVar == c.a.f673i || aVar == c.a.f674j)) {
                launcherUiSectionImpl.stopBoundaryPoll();
                gVar.a();
                launcherUiSectionImpl.operation = null;
                launcherUiSectionImpl.renderAccount(gVar);
                q5 q5Var2 = launcherUiSectionImpl.memory;
                if (q5Var2 != null) {
                    q5Var2.a();
                }
                launcherUiSectionImpl.setStatus(launcherUiSectionImpl.s(activity, R.string.panel_sign_in_removed), "#9C95D4");
                return hVar;
            }
            if (gVar == null || gVar.f711c.f652b != c.a.f675k) {
                if (!zIsFile) {
                    launcherUiSectionImpl.showToast(activity, launcherUiSectionImpl.s(activity, R.string.panel_nothing_to_remove));
                    return hVar;
                }
                q5 q5Var3 = launcherUiSectionImpl.memory;
                if (q5Var3 != null) {
                    q5Var3.a();
                }
                launcherUiSectionImpl.setStatus(launcherUiSectionImpl.s(activity, R.string.panel_sign_in_removed), "#9C95D4");
                return hVar;
            }
            launcherUiSectionImpl.stopBoundaryPoll();
            gVar.b();
            b.g gVar2 = gVar.f711c;
            gVar2.getClass();
            b.e eVarC = gVar2.c(c.a.f666b);
            if (eVarC == null) {
                eVarC = new b.d(b.f.f648e, gVar2.f652b);
            } else {
                gVar2.f655e.a();
                gVar2.f654d = null;
                gVar2.f653c = null;
            }
            boolean z = eVarC instanceof b.c;
            launcherUiSectionImpl.operation = null;
            launcherUiSectionImpl.renderAccount(gVar);
            if (z && (q5Var = launcherUiSectionImpl.memory) != null) {
                q5Var.a();
            }
            if (!z) {
                i2 = R.string.panel_nothing_to_remove;
            }
            launcherUiSectionImpl.setStatus(launcherUiSectionImpl.s(activity, i2), "#9C95D4");
            return hVar;
        } catch (Exception unused2) {
            zIsFile = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attach$lambda$34(a0 a0Var, LauncherUiSectionImpl launcherUiSectionImpl, LinearLayout linearLayout, boolean z) {
        boolean z2;
        y yVarA = null;
        if (z) {
            boolean zIsShown = linearLayout.isShown();
            a0Var.getClass();
            if (zIsShown && !a0Var.f8d) {
                a0Var.f8d = true;
                yVarA = a0Var.a(a.e0.f94a);
            }
            if (yVarA != null) {
                launcherUiSectionImpl.showOffer(yVarA);
                return;
            }
            return;
        }
        a0Var.f8d = false;
        y yVar = a0Var.f10f;
        if (yVar != null) {
            synchronized (yVar) {
                z2 = yVar.f592a == null;
            }
            if (!z2) {
                a0Var.f9e = 0L;
            }
        }
        y yVar2 = a0Var.f10f;
        if (yVar2 != null) {
            yVar2.a();
        }
        a0Var.f10f = null;
        launcherUiSectionImpl.hideOffer();
    }

    private final boolean automaticTimeIsOff(Activity activity) {
        Object dVar;
        try {
            boolean z = true;
            if (Settings.Global.getInt(activity.getContentResolver(), "auto_time", 1) != 0) {
                z = false;
            }
            dVar = Boolean.valueOf(z);
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        Object obj = Boolean.FALSE;
        if (dVar instanceof i.d) {
            dVar = obj;
        }
        return ((Boolean) dVar).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    private final void clearClipboard(Activity activity) {
        int i2;
        Object dVar;
        boolean zBooleanValue;
        hideOffer();
        a0 a0Var = this.clipboard;
        if (a0Var != null) {
            try {
                ClipboardManager clipboardManagerB = a0Var.f5a.b();
                if (clipboardManagerB == null) {
                    zBooleanValue = false;
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        clipboardManagerB.clearPrimaryClip();
                    } else {
                        clipboardManagerB.setPrimaryClip(ClipData.newPlainText("", ""));
                    }
                    dVar = Boolean.TRUE;
                    if (i.e.a(dVar) != null) {
                        dVar = Boolean.FALSE;
                    }
                    zBooleanValue = ((Boolean) dVar).booleanValue();
                }
            } catch (Throwable th) {
                dVar = new i.d(th);
            }
            a0Var.f9e = 0L;
            a0Var.f8d = true;
            if (zBooleanValue) {
                i2 = R.string.panel_clipboard_cleared;
            } else {
                i2 = R.string.panel_clipboard_not_cleared;
            }
        } else {
            i2 = R.string.panel_clipboard_not_cleared;
        }
        showToast(activity, s(activity, i2));
    }

    private final String clockTime(Activity activity, long j2) {
        String str = DateFormat.getTimeFormat(activity).format(new Date(j2 * ((long) 1000)));
        t.e.d(str, "format(...)");
        return str;
    }

    private final String explain(Activity activity, p pVar) {
        String strS = s(activity, automaticTimeIsOff(activity) ? R.string.explain_clock_off : R.string.explain_clock_check);
        switch (pVar.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
            case 13:
                return s(activity, R.string.explain_address_unreadable);
            case 3:
            case 4:
            case 8:
                return s(activity, R.string.explain_wrong_page);
            case 12:
                return s(activity, R.string.explain_store);
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 22:
            case 23:
            case 24:
            case 25:
                return s(activity, R.string.explain_sign_in_unreadable);
            case 20:
            case 21:
                return s(activity, R.string.explain_check_failed);
            case 26:
            case 27:
                return s(activity, R.string.explain_other_app);
            case 28:
            case 31:
                return s(activity, R.string.explain_clock_diverged, strS);
            case 29:
                return s(activity, R.string.explain_lifetime, strS);
            case 30:
                return s(activity, R.string.explain_expired, strS);
            case 32:
                return s(activity, R.string.explain_replay);
            case 33:
                return s(activity, R.string.explain_incompatible_game);
            case 34:
                return s(activity, R.string.explain_could_not_finish, s(activity, R.string.action_share_logs));
            default:
                throw new i.b();
        }
    }

    private final Map<String, Integer> getLabAudiences() {
        return (Map) ((f) this.labAudiences$delegate).a();
    }

    private final void hideOffer() {
        y yVar = this.offerCandidate;
        if (yVar != null) {
            yVar.a();
        }
        this.offerCandidate = null;
        View view = this.offerCard;
        if (view != null) {
            view.setVisibility(8);
            Context context = view.getContext();
            t.e.d(context, "getContext(...)");
            new t(context);
            t.f1291b.remove(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map labAudiences_delegate$lambda$2() {
        int i2 = 0;
        List listC = i.C("229679017402-kjalm0imngijq5q4vhesmsvqqgm2h5t7.apps.googleusercontent.com|229679017402-kjalm0imngijq5q4hvesmssvqqgm2h5t7.apps.googleusercontent.com", new char[]{'|'}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (!i.r((String) obj)) {
                arrayList.add(obj);
            }
        }
        int iD = x.D(m.K(arrayList));
        if (iD < 16) {
            iD = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
        int size = arrayList.size();
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            linkedHashMap.put(obj2, 1);
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean mergeGate$lambda$4(CharSequence charSequence) {
        t.e.e(charSequence, "candidate");
        o oVarB = new d.l().b(charSequence);
        if (!(oVarB instanceof d.m)) {
            if (oVarB instanceof d.n) {
                return false;
            }
            throw new i.b();
        }
        AutoCloseable autoCloseable = (AutoCloseable) oVarB;
        try {
            b.b.g(autoCloseable, null);
            return true;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.b.g(autoCloseable, th);
                throw th2;
            }
        }
    }

    private final void paintAccountAvatar(String str, String str2) {
        h hVar = this.accountAvatar;
        if (hVar == null) {
            t.e.g("accountAvatar");
            throw null;
        }
        if (hVar.f1077d && str2 != null && t.e.a(hVar.f1078e, d6.e(str2, "google"))) {
            return;
        }
        if (str2 == null) {
            this.accountAvatarHandle = null;
            h hVar2 = this.accountAvatar;
            if (hVar2 != null) {
                hVar2.b(str, str);
                return;
            } else {
                t.e.g("accountAvatar");
                throw null;
            }
        }
        String strE = d6.e(str2, "google");
        this.accountAvatarHandle = strE;
        h hVar3 = this.accountAvatar;
        if (hVar3 == null) {
            t.e.g("accountAvatar");
            throw null;
        }
        hVar3.b(str, strE);
        TextView textView = this.accountView;
        if (textView == null) {
            t.e.g("accountView");
            throw null;
        }
        Context applicationContext = textView.getContext().getApplicationContext();
        t.e.b(applicationContext);
        Bitmap bitmapZ = n1.z(applicationContext, strE);
        if (bitmapZ == null) {
            new Thread(new g.e(applicationContext, str2, strE, this, 0), "crewcore-avatar-google").start();
            return;
        }
        h hVar4 = this.accountAvatar;
        if (hVar4 != null) {
            hVar4.a(bitmapZ);
        } else {
            t.e.g("accountAvatar");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void paintAccountAvatar$lambda$67(Context context, String str, String str2, LauncherUiSectionImpl launcherUiSectionImpl) {
        t.e.b(context);
        Bitmap bitmapZ = n1.l(context, str, str2) ? n1.z(context, str2) : null;
        if (bitmapZ != null) {
            TextView textView = launcherUiSectionImpl.accountView;
            if (textView != null) {
                textView.post(new o1(launcherUiSectionImpl, str2, bitmapZ, 4));
            } else {
                t.e.g("accountView");
                throw null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void paintAccountAvatar$lambda$67$lambda$66(LauncherUiSectionImpl launcherUiSectionImpl, String str, Bitmap bitmap) {
        if (t.e.a(launcherUiSectionImpl.accountAvatarHandle, str)) {
            h hVar = launcherUiSectionImpl.accountAvatar;
            if (hVar != null) {
                hVar.a(bitmap);
            } else {
                t.e.g("accountAvatar");
                throw null;
            }
        }
    }

    private final void refreshOutcome(Context context) {
        File fileB;
        a.b bVarB;
        String string = null;
        try {
            fileB = new x6(context).b();
        } catch (Exception unused) {
            fileB = null;
        }
        if (fileB == null) {
            bVarB = null;
        } else {
            try {
                bVarB = a.c.b(fileB);
            } catch (Exception unused2) {
                bVarB = null;
            }
        }
        a.a aVarA = a.a.f3d;
        if (fileB != null) {
            try {
                aVarA = a.c.a(fileB);
            } catch (Exception unused3) {
            }
        }
        if (bVarB == a.b.f38b) {
            string = context.getString(R.string.panel_last_session_guest);
        } else if (aVarA == a.a.f1b || aVarA == a.a.f2c) {
            string = context.getString(R.string.panel_chat_still_quick);
        }
        TextView textView = this.outcomeLine;
        if (textView != null) {
            textView.setText(string == null ? "" : string);
            textView.setVisibility(string == null ? 8 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshRecall() {
        p5 p5VarC;
        q5 q5Var = this.memory;
        if (q5Var == null || (p5VarC = q5Var.c()) == null) {
            return;
        }
        refreshRecall(p5VarC);
    }

    private static final String refreshRecall$lambda$37(Context context, int i2, Object[] objArr) {
        t.e.e(objArr, "args");
        String string = context.getString(i2, Arrays.copyOf(objArr, objArr.length));
        t.e.d(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderAccount(g gVar) {
        String string;
        LinearLayout linearLayout = this.accountRow;
        if (linearLayout == null) {
            return;
        }
        n nVar = gVar.f711c.f653c;
        if (nVar == null) {
            if (linearLayout == null) {
                t.e.g("accountRow");
                throw null;
            }
            linearLayout.setVisibility(8);
            this.accountAvatarHandle = null;
            return;
        }
        String str = nVar.f659a;
        TextView textView = this.accountView;
        if (textView == null) {
            t.e.g("accountView");
            throw null;
        }
        Context context = textView.getContext();
        Long l = nVar.f660b;
        if (l == null) {
            string = context.getString(R.string.panel_validity_unknown);
        } else {
            String str2 = new SimpleDateFormat("HH:mm", Locale.US).format(new Date(l.longValue() * 1000));
            long jLongValue = l.longValue() - (System.currentTimeMillis() / 1000);
            if (jLongValue <= 0) {
                string = context.getString(R.string.panel_validity_expired);
            } else {
                string = jLongValue < 300 ? context.getString(R.string.panel_validity_soon, str2) : context.getString(R.string.panel_validity_at, str2, Long.valueOf(jLongValue / ((long) 60)));
            }
        }
        t.e.b(string);
        TextView textView2 = this.accountView;
        if (textView2 == null) {
            t.e.g("accountView");
            throw null;
        }
        textView2.setText(context.getString(R.string.panel_identity, str, string));
        LinearLayout linearLayout2 = this.accountRow;
        if (linearLayout2 == null) {
            t.e.g("accountRow");
            throw null;
        }
        linearLayout2.setVisibility(0);
        paintAccountAvatar(str, nVar.f661c);
    }

    private final void reuseSavedAddress(Activity activity) {
        if (reuseAttempted || getLabAudiences().isEmpty() || this.operation != null) {
            return;
        }
        reuseAttempted = true;
        this.reuse = b.f819b;
        new Thread(new g.c(this, activity, 1)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reuseSavedAddress$lambda$61(final LauncherUiSectionImpl launcherUiSectionImpl, final Activity activity) {
        Object dVar;
        Object dVar2;
        boolean zIsFile;
        b bVar = b.f818a;
        b bVar2 = b.f821d;
        try {
            t.e.e(activity, "context");
            try {
                Pattern patternCompile = Pattern.compile("[a-z0-9_-]{1,32}");
                t.e.d(patternCompile, "compile(...)");
                if (!patternCompile.matcher("googlemerge").matches()) {
                    throw new IllegalArgumentException("invalid record name");
                }
                zIsFile = new File(new File(activity.getNoBackupFilesDir(), "vault"), "googlemerge".concat(".bin")).isFile();
                dVar = Boolean.valueOf(zIsFile);
                Object obj = Boolean.FALSE;
                if (dVar instanceof i.d) {
                    dVar = obj;
                }
                boolean zBooleanValue = ((Boolean) dVar).booleanValue();
                try {
                    dVar2 = r.a(activity);
                } catch (Throwable th) {
                    dVar2 = new i.d(th);
                }
                if (dVar2 instanceof i.d) {
                    dVar2 = null;
                }
                final q qVar = (q) dVar2;
                if (qVar == null) {
                    if (zBooleanValue) {
                        n0.f305a.a(activity, "auth:reuse:lapsed");
                    }
                    if (zBooleanValue || launcherUiSectionImpl.reuse == bVar2) {
                        bVar = bVar2;
                    }
                    launcherUiSectionImpl.reuse = bVar;
                    final int i2 = 1;
                    activity.runOnUiThread(new Runnable() { // from class: g.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i2) {
                                case 0:
                                    LauncherUiSectionImpl.reuseAttempted = false;
                                    break;
                                default:
                                    LauncherUiSectionImpl.reuseAttempted = false;
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (!n1.w(activity)) {
                    n0.f305a.a(activity, "auth:reuse:offline");
                    launcherUiSectionImpl.reuse = bVar;
                    final int i3 = 0;
                    activity.runOnUiThread(new Runnable() { // from class: g.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i3) {
                                case 0:
                                    LauncherUiSectionImpl.reuseAttempted = false;
                                    break;
                                default:
                                    LauncherUiSectionImpl.reuseAttempted = false;
                                    break;
                            }
                        }
                    });
                    return;
                }
                n0.f305a.a(activity, "auth:reuse:start");
                final int i4 = launcherUiSectionImpl.removalGeneration;
                activity.runOnUiThread(new g.c(launcherUiSectionImpl, activity, 0));
                final g.o oVarValidateOffThread = launcherUiSectionImpl.validateOffThread(activity, qVar.f911a);
                activity.runOnUiThread(new Runnable() { // from class: g.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        LauncherUiSectionImpl.reuseSavedAddress$lambda$61$lambda$60(oVarValidateOffThread, launcherUiSectionImpl, i4, activity, qVar);
                    }
                });
            } catch (Exception unused) {
                zIsFile = false;
            }
        } catch (Throwable th2) {
            dVar = new i.d(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reuseSavedAddress$lambda$61$lambda$58(LauncherUiSectionImpl launcherUiSectionImpl, Activity activity) {
        launcherUiSectionImpl.setStatus(launcherUiSectionImpl.s(activity, R.string.panel_verifying), "#62D8F3");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reuseSavedAddress$lambda$61$lambda$60(g.o oVar, LauncherUiSectionImpl launcherUiSectionImpl, int i2, Activity activity, q qVar) {
        g gVar;
        d.t tVar;
        b bVar = b.f821d;
        b bVar2 = b.f819b;
        boolean z = oVar instanceof g.n;
        if (z) {
            gVar = ((g.n) oVar).f906a;
        } else {
            if (!(oVar instanceof g.m)) {
                throw new i.b();
            }
            gVar = ((g.m) oVar).f905b;
        }
        if (launcherUiSectionImpl.removalGeneration != i2 || (gVar != null && launcherUiSectionImpl.operation != gVar)) {
            n0.f305a.a(activity, "auth:reuse:superseded");
            if (launcherUiSectionImpl.reuse == bVar2) {
                launcherUiSectionImpl.reuse = b.f818a;
            }
            if (gVar != null) {
                try {
                    gVar.a();
                } catch (Throwable unused) {
                }
                if (launcherUiSectionImpl.operation == gVar) {
                    launcherUiSectionImpl.operation = null;
                    return;
                }
                return;
            }
            return;
        }
        if (z) {
            launcherUiSectionImpl.applyConfirmed(activity, ((g.n) oVar).f906a, qVar.f911a, true);
            if (launcherUiSectionImpl.reuse == bVar2) {
                launcherUiSectionImpl.reuse = bVar;
                return;
            }
            return;
        }
        if (!(oVar instanceof g.m)) {
            throw new i.b();
        }
        g.m mVar = (g.m) oVar;
        n0.f305a.a(activity, "auth:reuse:rejected:" + mVar.f904a.name());
        launcherUiSectionImpl.reuse = bVar;
        Set set = u.f755a;
        p pVar = mVar.f904a;
        if (u.f755a.contains(pVar)) {
            tVar = new d.t(true, true);
        } else {
            tVar = u.f756b.contains(pVar) ? new d.t(true, false) : new d.t(false, false);
        }
        if (!tVar.f753a) {
            try {
                new a.e((Context) activity).f("googlemerge");
            } catch (Exception unused2) {
            }
        }
        if (tVar.f754b) {
            if (launcherUiSectionImpl.operation == mVar.f905b) {
                launcherUiSectionImpl.operation = null;
            }
            reuseAttempted = false;
        }
        launcherUiSectionImpl.setStatus(launcherUiSectionImpl.explain(activity, mVar.f904a), "#F7C531");
    }

    private final void runFlow(Activity activity, String str) {
        if (getLabAudiences().isEmpty()) {
            setStatus(s(activity, R.string.panel_sign_in_disabled), "#FF6B73");
        } else if (!n1.w(activity)) {
            setStatus(s(activity, R.string.account_offline), "#F7C531");
        } else {
            activity.runOnUiThread(new g.c(this, activity, 2));
            new Thread(new o1(this, activity, str, 5)).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFlow$lambda$50(LauncherUiSectionImpl launcherUiSectionImpl, Activity activity) {
        launcherUiSectionImpl.setStatus(launcherUiSectionImpl.s(activity, R.string.panel_verifying), "#62D8F3");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFlow$lambda$52(LauncherUiSectionImpl launcherUiSectionImpl, Activity activity, String str) {
        activity.runOnUiThread(new g.e(launcherUiSectionImpl.validateOffThread(activity, str), launcherUiSectionImpl, activity, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFlow$lambda$52$lambda$51(g.o oVar, LauncherUiSectionImpl launcherUiSectionImpl, Activity activity, String str) {
        if (oVar instanceof g.m) {
            launcherUiSectionImpl.setStatus(launcherUiSectionImpl.explain(activity, ((g.m) oVar).f904a), "#FF6B73");
        } else {
            if (!(oVar instanceof g.n)) {
                throw new i.b();
            }
            launcherUiSectionImpl.showConfirmDialog(activity, ((g.n) oVar).f906a, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStatus(String str, String str2) {
        TextView textView = this.stateView;
        if (textView == null) {
            return;
        }
        if (textView == null) {
            t.e.g("stateView");
            throw null;
        }
        textView.setText(str);
        View view = this.stateDot;
        if (view == null) {
            t.e.g("stateDot");
            throw null;
        }
        Context context = view.getContext();
        t.e.d(context, "getContext(...)");
        t tVar = new t(context);
        View view2 = this.stateDot;
        if (view2 != null) {
            tVar.n(view2, str2);
        } else {
            t.e.g("stateDot");
            throw null;
        }
    }

    private final void showConfirmDialog(final Activity activity, final g gVar, final String str) {
        setStatus(s(activity, R.string.panel_verified), "#3FD07A");
        renderAccount(gVar);
        AlertDialog.Builder onCancelListener = new AlertDialog.Builder(activity).setTitle(s(activity, R.string.panel_confirm_title)).setMessage(s(activity, R.string.panel_confirm_message)).setPositiveButton(s(activity, R.string.panel_confirm_apply), new DialogInterface.OnClickListener() { // from class: g.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                this.f887a.applyConfirmed(activity, gVar, str, false);
            }
        }).setNegativeButton(s(activity, R.string.panel_confirm_discard), new g.g(this, gVar, activity)).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: g.h
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                LauncherUiSectionImpl.showConfirmDialog$lambda$64(this.f895a, gVar, activity, dialogInterface);
            }
        });
        t.e.d(onCancelListener, "setOnCancelListener(...)");
        b.b.A(onCancelListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showConfirmDialog$lambda$63(LauncherUiSectionImpl launcherUiSectionImpl, g gVar, Activity activity, DialogInterface dialogInterface, int i2) {
        launcherUiSectionImpl.stopBoundaryPoll();
        gVar.a();
        launcherUiSectionImpl.setStatus(launcherUiSectionImpl.s(activity, R.string.panel_discarded), "#9C95D4");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showConfirmDialog$lambda$64(LauncherUiSectionImpl launcherUiSectionImpl, g gVar, Activity activity, DialogInterface dialogInterface) {
        launcherUiSectionImpl.stopBoundaryPoll();
        gVar.a();
        launcherUiSectionImpl.setStatus(launcherUiSectionImpl.s(activity, R.string.panel_discarded), "#9C95D4");
    }

    private final void showOffer(y yVar) {
        y yVar2 = this.offerCandidate;
        if (yVar2 != null) {
            yVar2.a();
        }
        this.offerCandidate = yVar;
        View view = this.offerCard;
        if (view == null || view.getVisibility() == 0) {
            return;
        }
        view.setVisibility(0);
        Context context = view.getContext();
        t.e.d(context, "getContext(...)");
        new t(context).l(view);
    }

    private final void showPasteDialog(Activity activity) {
        final EditText editText = new EditText(activity);
        editText.setHint(s(activity, R.string.panel_paste_hint));
        editText.setTextSize(12.0f);
        editText.setSingleLine(false);
        editText.setInputType(524433);
        editText.setImeOptions(16777216);
        editText.setImportantForAutofill(8);
        String str = this.pendingUrl;
        if (str != null) {
            editText.setText(str);
        }
        this.pendingUrl = null;
        AlertDialog.Builder title = new AlertDialog.Builder(activity).setTitle(s(activity, R.string.panel_paste_title));
        if (str == null) {
            title.setMessage(s(activity, R.string.panel_paste_empty));
        }
        AlertDialog.Builder onDismissListener = title.setView(editText).setPositiveButton(s(activity, R.string.panel_paste_confirm), new g.g(editText, this, activity)).setNegativeButton(s(activity, R.string.action_cancel), new g.i(0, editText)).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: g.j
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                editText.setText("");
            }
        });
        t.e.d(onDismissListener, "setOnDismissListener(...)");
        b.b.A(onDismissListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPasteDialog$lambda$47(EditText editText, LauncherUiSectionImpl launcherUiSectionImpl, Activity activity, DialogInterface dialogInterface, int i2) {
        launcherUiSectionImpl.runFlow(activity, editText.getText().toString());
        editText.setText("");
    }

    private final void showToast(Activity activity, String str) {
        Toast.makeText(activity, str, 1).show();
    }

    private final void startBoundaryPoll(Activity activity, g gVar) {
        stopBoundaryPoll();
        Handler handler = new Handler(activity.getMainLooper());
        this.pollHandler = handler;
        g.p pVar = new g.p(this, gVar, activity, handler);
        this.pollRunnable = pVar;
        handler.postDelayed(pVar, 1000L);
    }

    private final void stopBoundaryPoll() {
        Handler handler;
        Runnable runnable = this.pollRunnable;
        if (runnable != null && (handler = this.pollHandler) != null) {
            handler.removeCallbacks(runnable);
        }
        this.pollRunnable = null;
        this.pollHandler = null;
    }

    private final void useOffer(Activity activity) {
        boolean z;
        String str;
        y yVar = this.offerCandidate;
        if (yVar == null) {
            return;
        }
        this.offerCandidate = null;
        hideOffer();
        j jVar = new j();
        synchronized (yVar) {
            StringBuilder sb = yVar.f592a;
            if (sb == null) {
                z = false;
            } else {
                yVar.f592a = null;
                try {
                    useOffer$lambda$36(jVar, sb);
                    y.b(sb);
                    z = true;
                } catch (Throwable th) {
                    y.b(sb);
                    throw th;
                }
            }
        }
        if (z && (str = (String) jVar.f1547a) != null) {
            runFlow(activity, str);
        }
    }

    private static final i.h useOffer$lambda$36(j jVar, CharSequence charSequence) {
        t.e.e(charSequence, "text");
        jVar.f1547a = charSequence.toString();
        return i.h.f1461a;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x003d  */
    private final g.o validateOffThread(Activity activity, String str) {
        b.e eVarC;
        String strName;
        String str2;
        String string;
        byte[] bArr;
        Object kVar;
        Object kVar2;
        n0 n0Var = n0.f305a;
        n0Var.a(activity, "auth:validate-start");
        e eVar = this.sharedReplayGuard;
        p pVar = null;
        try {
            d.l lVar = new d.l();
            d.i iVar = new d.i(new d.h(), b.b.r(getLabAudiences()), eVar);
            g gVar = new g(new d.b(), eVar);
            this.operation = gVar;
            String str3 = (String) gVar.f710b.a();
            if (g.f708g.d(str3)) {
                b.g gVar2 = gVar.f711c;
                gVar2.getClass();
                if (gVar2.f654d != null) {
                    eVarC = new b.d(b.f.f644a, gVar2.f652b);
                } else {
                    eVarC = gVar2.c(c.a.f667c);
                    if (eVarC == null) {
                        eVarC = new b.d(b.f.f648e, gVar2.f652b);
                    } else {
                        gVar2.f654d = new b.a(str3, ((Number) gVar2.f651a.a()).longValue());
                    }
                }
                if (eVarC instanceof b.c) {
                    gVar.f713e = str3;
                } else {
                    str3 = null;
                }
            } else {
                str3 = null;
            }
            if (str3 == null) {
                n0Var.a(activity, "auth:start-refused");
                return new g.m(p.I, gVar);
            }
            t.e.e(str, "input");
            b.g gVar3 = gVar.f711c;
            if (gVar3.f652b == c.a.f667c && gVar.f713e != null && (gVar3.b(c.a.f669e) instanceof b.c)) {
                o oVarB = lVar.b(str);
                if (oVarB instanceof d.n) {
                    kVar2 = new k(((d.n) oVarB).f728a);
                } else {
                    if (!(oVarB instanceof d.m)) {
                        throw new i.b();
                    }
                    AutoCloseable autoCloseable = (AutoCloseable) oVarB;
                    try {
                        d.m mVar = (d.m) autoCloseable;
                        synchronized (mVar) {
                            bArr = mVar.f727a;
                            if (bArr == null) {
                                throw new IllegalStateException("parsed input already consumed");
                            }
                            mVar.f727a = null;
                        }
                        s sVarB = iVar.b(bArr);
                        if (sVarB instanceof d.q) {
                            kVar = new d.j(((d.q) sVarB).f751a);
                        } else {
                            if (!(sVarB instanceof d.r)) {
                                throw new i.b();
                            }
                            j.i.F(bArr);
                            kVar = new k(((d.r) sVarB).f752a);
                        }
                        kVar2 = kVar;
                        b.b.g(autoCloseable, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            b.b.g(autoCloseable, th);
                            throw th2;
                        }
                    }
                }
                if (kVar2 instanceof k) {
                    k kVar3 = (k) kVar2;
                    if (kVar3.f725a == p.E) {
                        gVar.f711c.a();
                    } else {
                        gVar.f711c.e(c.a.f679p);
                    }
                    pVar = kVar3.f725a;
                } else {
                    if (!(kVar2 instanceof d.j)) {
                        throw new i.b();
                    }
                    d.j jVar = (d.j) kVar2;
                    c cVar = jVar.f724a;
                    gVar.f712d = cVar;
                    n nVar = new n(cVar.f686a, Long.valueOf(cVar.f689d.f704a), jVar.f724a.f687b);
                    b.g gVar4 = gVar.f711c;
                    gVar4.getClass();
                    boolean z = gVar4.b(c.a.f670f) instanceof b.c;
                    if (z) {
                        gVar4.f653c = nVar;
                    }
                    if (!z) {
                        gVar.b();
                        c cVar2 = gVar.f712d;
                        if (cVar2 != null) {
                            cVar2.close();
                        }
                        gVar.f712d = null;
                        gVar.f713e = null;
                        gVar.f711c.e(c.a.f679p);
                        pVar = p.I;
                    }
                }
            } else {
                pVar = p.I;
            }
            if (pVar == null || (strName = pVar.name()) == null) {
                strName = "accepted";
            }
            n0Var.a(activity, "auth:import:".concat(strName));
            Long l = d.h.f717d;
            int i2 = -1;
            try {
                i2 = Settings.Global.getInt(activity.getContentResolver(), "auto_time", -1);
            } catch (Exception unused) {
            }
            if (i2 != 0) {
                str2 = i2 != 1 ? "unknown" : "yes";
            } else {
                str2 = "no";
            }
            n0 n0Var2 = n0.f305a;
            if (l == null || (string = l.toString()) == null) {
                string = "unmeasured";
            }
            n0Var2.a(activity, "clock:autoTime=" + str2 + ":skewMs=" + string);
            return pVar != null ? new g.m(pVar, gVar) : new g.n(gVar);
        } catch (Exception unused2) {
            n0.f305a.a(activity, "auth:validator-unavailable");
            return new g.m(p.H, null);
        }
    }

    @Override // dev.crewcore.v3.LauncherActivity.UiSectionSink
    public void attach(final Activity activity, final LinearLayout linearLayout) {
        String strS;
        n5 n5Var = n5.f328a;
        t.e.e(activity, "activity");
        t.e.e(linearLayout, "column");
        t tVar = new t(activity);
        View viewK = t.k(tVar);
        ViewGroup.LayoutParams layoutParams = viewK.getLayoutParams();
        t.e.c(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.rightMargin = g0.c(activity, 8);
        layoutParams2.gravity = 16;
        this.stateDot = viewK;
        TextView textView = new TextView(activity);
        textView.setTextColor(Color.parseColor("#F4F2FF"));
        textView.setTypeface(g0.f());
        textView.setTextSize(15.0f);
        int i2 = 1;
        textView.setTextIsSelectable(true);
        this.stateView = textView;
        View view = this.stateDot;
        if (view == null) {
            t.e.g("stateDot");
            throw null;
        }
        final int i3 = 0;
        linearLayout.addView(tVar.z(view, textView));
        TextView textViewS = tVar.s("", "#9C95D4");
        textViewS.setPadding(0, g0.c(activity, 4), 0, 0);
        this.accountView = textViewS;
        this.accountAvatar = new h(activity, 32);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setVisibility(8);
        h hVar = this.accountAvatar;
        if (hVar == null) {
            t.e.g("accountAvatar");
            throw null;
        }
        FrameLayout frameLayout = hVar.f1076c;
        ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
        t.e.c(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams3).rightMargin = g0.c(activity, 12);
        linearLayout2.addView(frameLayout);
        TextView textView2 = this.accountView;
        if (textView2 == null) {
            t.e.g("accountView");
            throw null;
        }
        linearLayout2.addView(textView2);
        this.accountRow = linearLayout2;
        linearLayout.addView(linearLayout2);
        List list = q5.f379c;
        q5 q5Var = new q5(new r1(activity));
        this.memory = q5Var;
        p5 p5VarC = q5Var.c();
        if (getLabAudiences().isEmpty()) {
            setStatus(s(activity, R.string.panel_sign_in_disabled), "#FF6B73");
            i2 = 1;
        } else {
            t.e.e(p5VarC, "recall");
            n5 n5Var2 = p5VarC.f360a ? n5.f329b : n5Var;
            int iOrdinal = n5Var2.ordinal();
            if (iOrdinal == 0) {
                strS = s(activity, R.string.panel_status_never_signed_in);
            } else {
                if (iOrdinal != 1) {
                    throw new i.b();
                }
                strS = s(activity, R.string.panel_status_state_unknown, s(activity, R.string.action_play));
            }
            setStatus(strS, n5Var2 == n5Var ? "#9C95D4" : "#62D8F3");
            TextView textViewS2 = tVar.s("", "#9C95D4");
            linearLayout.addView(textViewS2);
            this.recallLine = textViewS2;
            TextView textViewS3 = tVar.s("", "#9C95D4");
            linearLayout.addView(textViewS3);
            this.adviceLine = textViewS3;
            TextView textViewS4 = tVar.s("", "#9C95D4");
            linearLayout.addView(textViewS4);
            this.outcomeLine = textViewS4;
            refreshRecall(p5VarC);
        }
        linearLayout.addView(tVar.o(16));
        r5 r5Var = this.mergeGate;
        t.e.e(r5Var, "gate");
        final a0 a0Var = new a0(new a.e(activity), r5Var, new z(i3, activity));
        this.clipboard = a0Var;
        ImageView imageViewP = t.p(tVar, R.drawable.ic_copy, "#62D8F3", 18);
        ViewGroup.LayoutParams layoutParams4 = imageViewP.getLayoutParams();
        t.e.c(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams4).rightMargin = g0.c(activity, 8);
        TextView textViewF = tVar.f(s(activity, R.string.panel_offer_title));
        View[] viewArr = new View[2];
        viewArr[0] = imageViewP;
        viewArr[i2] = textViewF;
        LinearLayout linearLayoutZ = tVar.z(viewArr);
        View viewO = tVar.o(4);
        TextView textViewS5 = tVar.s(s(activity, R.string.panel_offer_body), "#9C95D4");
        View viewO2 = tVar.o(12);
        LinearLayout linearLayoutJ = tVar.J(s(activity, R.string.panel_offer_use), Integer.valueOf(R.drawable.ic_check), new s.a(this) { // from class: g.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ LauncherUiSectionImpl f871b;

            {
                this.f871b = this;
            }

            @Override // s.a
            public final Object a() {
                switch (i3) {
                    case 0:
                        return LauncherUiSectionImpl.attach$lambda$16(this.f871b, activity);
                    case 1:
                        return LauncherUiSectionImpl.attach$lambda$20(this.f871b, activity);
                    case 2:
                        return LauncherUiSectionImpl.attach$lambda$26(this.f871b, activity);
                    case 3:
                        return LauncherUiSectionImpl.attach$lambda$28(this.f871b, activity);
                    default:
                        return LauncherUiSectionImpl.attach$lambda$30(this.f871b, activity);
                }
            }
        });
        View viewI = t.I(tVar, s(activity, R.string.panel_offer_not_now), null, null, new g3(i2, this), 6);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2);
        layoutParams5.weight = 1.0f;
        viewI.setLayoutParams(layoutParams5);
        final int i4 = 1;
        View viewI2 = t.I(tVar, s(activity, R.string.panel_offer_clear_clipboard), null, null, new s.a(this) { // from class: g.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ LauncherUiSectionImpl f871b;

            {
                this.f871b = this;
            }

            @Override // s.a
            public final Object a() {
                switch (i4) {
                    case 0:
                        return LauncherUiSectionImpl.attach$lambda$16(this.f871b, activity);
                    case 1:
                        return LauncherUiSectionImpl.attach$lambda$20(this.f871b, activity);
                    case 2:
                        return LauncherUiSectionImpl.attach$lambda$26(this.f871b, activity);
                    case 3:
                        return LauncherUiSectionImpl.attach$lambda$28(this.f871b, activity);
                    default:
                        return LauncherUiSectionImpl.attach$lambda$30(this.f871b, activity);
                }
            }
        }, 6);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -2);
        layoutParams6.weight = 1.0f;
        viewI2.setLayoutParams(layoutParams6);
        final int i5 = 2;
        final int i6 = 3;
        View[] viewArr2 = {linearLayoutZ, viewO, textViewS5, viewO2, linearLayoutJ, tVar.z(viewI, viewI2)};
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(g0.d(activity, 24));
        gradientDrawable.setColor(g0.a("#62D8F3", 0.06f));
        gradientDrawable.setStroke(g0.c(activity, 1), g0.a("#62D8F3", 0.34f));
        linearLayout3.setBackground(gradientDrawable);
        Context context = linearLayout3.getContext();
        t.e.d(context, "getContext(...)");
        int iC = g0.c(context, 16);
        linearLayout3.setPadding(iC, iC, iC, iC);
        linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        for (int i7 = 0; i7 < 6; i7++) {
            linearLayout3.addView(viewArr2[i7]);
        }
        linearLayout3.setVisibility(8);
        ViewGroup.LayoutParams layoutParams7 = linearLayout3.getLayoutParams();
        t.e.c(layoutParams7, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams7).bottomMargin = g0.c(activity, 12);
        this.offerCard = linearLayout3;
        linearLayout.addView(linearLayout3);
        linearLayout.addView(tVar.J(s(activity, R.string.panel_open_official_page), Integer.valueOf(R.drawable.ic_open_in_new), new s.a(this) { // from class: g.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ LauncherUiSectionImpl f871b;

            {
                this.f871b = this;
            }

            @Override // s.a
            public final Object a() {
                switch (i5) {
                    case 0:
                        return LauncherUiSectionImpl.attach$lambda$16(this.f871b, activity);
                    case 1:
                        return LauncherUiSectionImpl.attach$lambda$20(this.f871b, activity);
                    case 2:
                        return LauncherUiSectionImpl.attach$lambda$26(this.f871b, activity);
                    case 3:
                        return LauncherUiSectionImpl.attach$lambda$28(this.f871b, activity);
                    default:
                        return LauncherUiSectionImpl.attach$lambda$30(this.f871b, activity);
                }
            }
        }));
        linearLayout.addView(tVar.o(8));
        View view2 = t.u(tVar, s(activity, R.string.panel_paste_address), null, new s.a(this) { // from class: g.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ LauncherUiSectionImpl f871b;

            {
                this.f871b = this;
            }

            @Override // s.a
            public final Object a() {
                switch (i6) {
                    case 0:
                        return LauncherUiSectionImpl.attach$lambda$16(this.f871b, activity);
                    case 1:
                        return LauncherUiSectionImpl.attach$lambda$20(this.f871b, activity);
                    case 2:
                        return LauncherUiSectionImpl.attach$lambda$26(this.f871b, activity);
                    case 3:
                        return LauncherUiSectionImpl.attach$lambda$28(this.f871b, activity);
                    default:
                        return LauncherUiSectionImpl.attach$lambda$30(this.f871b, activity);
                }
            }
        }, 6).f942i;
        view2.setEnabled(!getLabAudiences().isEmpty());
        view2.setAlpha(!getLabAudiences().isEmpty() ? 1.0f : 0.55f);
        view2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(view2);
        linearLayout.addView(tVar.o(8));
        final int i8 = 4;
        View viewI3 = t.I(tVar, s(activity, R.string.panel_remove_sign_in), null, null, new s.a(this) { // from class: g.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ LauncherUiSectionImpl f871b;

            {
                this.f871b = this;
            }

            @Override // s.a
            public final Object a() {
                switch (i8) {
                    case 0:
                        return LauncherUiSectionImpl.attach$lambda$16(this.f871b, activity);
                    case 1:
                        return LauncherUiSectionImpl.attach$lambda$20(this.f871b, activity);
                    case 2:
                        return LauncherUiSectionImpl.attach$lambda$26(this.f871b, activity);
                    case 3:
                        return LauncherUiSectionImpl.attach$lambda$28(this.f871b, activity);
                    default:
                        return LauncherUiSectionImpl.attach$lambda$30(this.f871b, activity);
                }
            }
        }, 6);
        viewI3.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(viewI3);
        g gVar = this.operation;
        if (gVar != null) {
            renderAccount(gVar);
            c.a aVar = gVar.f711c.f652b;
            if (aVar == c.a.f672h || aVar == c.a.f673i) {
                setStatus(s(activity, R.string.panel_ready_open_game), "#F7C531");
            }
        }
        reuseSavedAddress(activity);
        if (getLabAudiences().isEmpty()) {
            return;
        }
        linearLayout.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: g.k
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                LauncherUiSectionImpl.attach$lambda$34(a0Var, this, linearLayout, z);
            }
        });
    }

    @Override // dev.crewcore.v3.LauncherActivity.UiSectionSink
    public dev.crewcore.v3.a gameSignIn() {
        if (getLabAudiences().isEmpty()) {
            return dev.crewcore.v3.a.f814a;
        }
        g gVar = this.operation;
        c.a aVar = gVar != null ? gVar.f711c.f652b : null;
        return (aVar == c.a.f672h || aVar == c.a.f673i || aVar == c.a.f674j) ? dev.crewcore.v3.a.f816c : dev.crewcore.v3.a.f815b;
    }

    @Override // dev.crewcore.v3.LauncherActivity.UiSectionSink
    public Long gameSignInExpiresAt() {
        g gVar;
        n nVar;
        Long l;
        if (gameSignIn() != dev.crewcore.v3.a.f816c || (gVar = this.operation) == null || (nVar = gVar.f711c.f653c) == null || (l = nVar.f660b) == null) {
            return null;
        }
        return Long.valueOf(l.longValue() - 300);
    }

    @Override // dev.crewcore.v3.LauncherActivity.UiSectionSink
    public void onLauncherStart(Activity activity) {
        t.e.e(activity, "activity");
        if (this.memory == null) {
            List list = q5.f379c;
            this.memory = new q5(new r1(activity));
        }
        reuseSavedAddress(activity);
    }

    @Override // dev.crewcore.v3.LauncherActivity.UiSectionSink
    public void onViewUrl(String str) {
        if (str == null || i.r(str)) {
            return;
        }
        this.pendingUrl = str;
    }

    @Override // dev.crewcore.v3.LauncherActivity.UiSectionSink
    public void runVaultSelfTest(Context context, File file) {
        Object dVar;
        t.e.e(context, "context");
        t.e.e(file, "logDir");
        try {
            dVar = r.a(context);
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = null;
        }
        q qVar = (q) dVar;
        try {
            b.b.w(context, file);
        } catch (Throwable unused) {
        }
        if (qVar != null) {
            try {
                String str = qVar.f911a;
                long j2 = qVar.f912b;
                new a.e(context).d("googlemerge", j2 + "\n" + str);
            } catch (Throwable unused2) {
            }
        }
    }

    @Override // dev.crewcore.v3.LauncherActivity.UiSectionSink
    public b signInReuse() {
        return this.reuse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String s(Activity activity, int i2) {
        String string = activity.getString(i2);
        t.e.d(string, "getString(...)");
        return string;
    }

    private final void refreshRecall(p5 p5Var) {
        Context context;
        Long l;
        String strRefreshRecall$lambda$37;
        String strRefreshRecall$lambda$38;
        String strRefreshRecall$lambda$39;
        TextView textView = this.recallLine;
        if (textView == null || (context = textView.getContext()) == null) {
            TextView textView2 = this.adviceLine;
            context = textView2 != null ? textView2.getContext() : null;
        }
        if (context == null) {
            return;
        }
        List list = q5.f379c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        t.e.e(p5Var, "recall");
        boolean z = p5Var.f360a;
        if (z && (l = p5Var.f362c) != null) {
            long jLongValue = l.longValue();
            o5 o5Var = p5Var.f361b;
            int i2 = o5Var == null ? -1 : m5.f300a[o5Var.ordinal()];
            if (i2 == -1) {
                strRefreshRecall$lambda$37 = refreshRecall$lambda$37(context, R.string.recall_outcome_unknown, new Object[0]);
            } else if (i2 == 1) {
                strRefreshRecall$lambda$37 = refreshRecall$lambda$37(context, R.string.recall_outcome_applied, new Object[0]);
            } else if (i2 == 2) {
                strRefreshRecall$lambda$37 = refreshRecall$lambda$37(context, R.string.recall_outcome_accepted, new Object[0]);
            } else if (i2 == 3) {
                strRefreshRecall$lambda$37 = refreshRecall$lambda$37(context, R.string.recall_outcome_refused, new Object[0]);
            } else if (i2 == 4) {
                strRefreshRecall$lambda$37 = refreshRecall$lambda$37(context, R.string.recall_outcome_expired, new Object[]{60});
            } else {
                throw new i.b();
            }
            long j2 = jCurrentTimeMillis - jLongValue;
            if (j2 < 0) {
                strRefreshRecall$lambda$38 = refreshRecall$lambda$37(context, R.string.recall_when_earlier, new Object[0]);
            } else if (j2 < 60000) {
                strRefreshRecall$lambda$38 = refreshRecall$lambda$37(context, R.string.recall_when_just_now, new Object[0]);
            } else if (j2 < 3600000) {
                strRefreshRecall$lambda$38 = refreshRecall$lambda$37(context, R.string.recall_when_minutes, new Object[]{Integer.valueOf((int) (j2 / 60000))});
            } else if (j2 < 86400000) {
                strRefreshRecall$lambda$38 = refreshRecall$lambda$37(context, R.string.recall_when_hours, new Object[]{Integer.valueOf((int) (j2 / 3600000))});
            } else if (j2 < 31536000000L) {
                strRefreshRecall$lambda$38 = refreshRecall$lambda$37(context, R.string.recall_when_days, new Object[]{Integer.valueOf((int) (j2 / 86400000))});
            } else {
                strRefreshRecall$lambda$38 = refreshRecall$lambda$37(context, R.string.recall_when_earlier, new Object[0]);
            }
            strRefreshRecall$lambda$39 = refreshRecall$lambda$37(context, R.string.recall_line, new Object[]{strRefreshRecall$lambda$38, strRefreshRecall$lambda$37});
        } else {
            strRefreshRecall$lambda$39 = null;
        }
        TextView textView3 = this.recallLine;
        if (textView3 != null) {
            textView3.setText(strRefreshRecall$lambda$39 != null ? strRefreshRecall$lambda$39 : "");
            textView3.setVisibility(strRefreshRecall$lambda$39 == null ? 8 : 0);
        }
        String strRefreshRecall$lambda$310 = z ? refreshRecall$lambda$37(context, R.string.recall_advice, new Object[]{refreshRecall$lambda$37(context, R.string.action_play, new Object[0])}) : null;
        TextView textView4 = this.adviceLine;
        if (textView4 != null) {
            textView4.setText(strRefreshRecall$lambda$310 != null ? strRefreshRecall$lambda$310 : "");
            textView4.setVisibility(strRefreshRecall$lambda$310 == null ? 8 : 0);
        }
        refreshOutcome(context);
    }

    private final String s(Activity activity, int i2, Object... objArr) {
        String string = activity.getString(i2, Arrays.copyOf(objArr, objArr.length));
        t.e.d(string, "getString(...)");
        return string;
    }
}
