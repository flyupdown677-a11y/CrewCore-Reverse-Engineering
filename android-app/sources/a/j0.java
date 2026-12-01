package a;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f228a = b.b.z("crash-managed", "crash-native", "anr", "initialisation-failure");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f229b = b.b.z("foreground", "foreground-service", "visible", "perceptible");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f230c = j.l.F("android.", "com.android.", "java.", "javax.", "dalvik.", "kotlin.", "kotlinx.", "libcore.", "sun.", "jdk.");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y.g f231d = new y.g("^(\\d{4})-(\\d\\d-\\d\\d \\d\\d:\\d\\d:\\d\\d)\\s+(\\S+)\\s+status=\\S+\\s+importance=(\\S+)\\s+pss=\\S+\\s+process=(\\S+)");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y.g f232e = new y.g("^=== crash at (\\d{4})-(\\d\\d-\\d\\d \\d\\d:\\d\\d:\\d\\d)\\.\\d{3}.*?thread=(.*)$");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y.g f233f = new y.g("\\sprocess=(\\S+)");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y.g f234g = new y.g("^(\\d\\d-\\d\\d \\d\\d:\\d\\d:\\d\\d)\\.\\d{3}\\s+(\\d+)\\s+(\\d+)\\s+([VDIWEF])\\s+(.+?)\\s*: ?(.*)$");

    public static long a(int i2, String str) {
        Object dVar;
        t.e.e(str, "monthDayTime");
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).parse(i2 + "-" + str);
            t.e.b(date);
            dVar = Long.valueOf(date.getTime() / ((long) 1000));
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
        if (dVar instanceof i.d) {
            dVar = 0L;
        }
        return ((Number) dVar).longValue();
    }

    public static String b(List list) {
        Object next;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            String str = (String) next;
            List list2 = f230c;
            if (list2 == null || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                do {
                    if (it2.hasNext()) {
                    }
                } while (!y.r.i(str, (String) it2.next(), false));
            }
            return (String) next;
        }
        next = null;
        return (String) next;
    }

    public static final void c(t.j jVar, ArrayList arrayList, ArrayList arrayList2) {
        y.d dVar = (y.d) jVar.f1547a;
        if (dVar == null) {
            return;
        }
        int i2 = Integer.parseInt((String) ((j.a0) dVar.a()).get(1));
        arrayList.add(new g0(((j.a0) dVar.a()).get(1) + "-" + ((j.a0) dVar.a()).get(2), a(i2, (String) ((j.a0) dVar.a()).get(2)), i2, (String) ((j.a0) dVar.a()).get(3), (String) ((j.a0) dVar.a()).get(4), (String) ((j.a0) dVar.a()).get(5), new ArrayList(arrayList2)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:198:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:381:0x0992  */
    /* JADX WARN: Code duplicated, block: B:382:0x0999  */
    /* JADX WARN: Code duplicated, block: B:384:0x099c  */
    /* JADX WARN: Code duplicated, block: B:385:0x09a1  */
    /* JADX WARN: Code duplicated, block: B:389:0x09c3  */
    /* JADX WARN: Code duplicated, block: B:391:0x09ec  */
    /* JADX WARN: Code duplicated, block: B:403:0x0a26  */
    /* JADX WARN: Code duplicated, block: B:404:0x0a28  */
    /* JADX WARN: Code duplicated, block: B:407:0x0a33  */
    /* JADX WARN: Code duplicated, block: B:410:0x0a5b  */
    /* JADX WARN: Code duplicated, block: B:411:0x0a5d  */
    /* JADX WARN: Code duplicated, block: B:416:0x0a74  */
    /* JADX WARN: Code duplicated, block: B:428:0x0aa1  */
    /* JADX WARN: Code duplicated, block: B:430:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:431:0x0ab9  */
    /* JADX WARN: Code duplicated, block: B:434:0x0ac4  */
    /* JADX WARN: Code duplicated, block: B:437:0x0aea  */
    /* JADX WARN: Code duplicated, block: B:441:0x0af6  */
    /* JADX WARN: Code duplicated, block: B:443:0x0b00  */
    /* JADX WARN: Code duplicated, block: B:444:0x0b02  */
    /* JADX WARN: Code duplicated, block: B:447:0x0b0d  */
    /* JADX WARN: Code duplicated, block: B:450:0x0b27  */
    /* JADX WARN: Code duplicated, block: B:456:0x0b36  */
    /* JADX WARN: Code duplicated, block: B:458:0x0b54  */
    /* JADX WARN: Code duplicated, block: B:459:0x0b57  */
    /* JADX WARN: Code duplicated, block: B:461:0x0b6b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:462:0x0b6d  */
    /* JADX WARN: Code duplicated, block: B:463:0x0b84  */
    /* JADX WARN: Code duplicated, block: B:465:0x0b8b  */
    /* JADX WARN: Code duplicated, block: B:490:0x0c55  */
    /* JADX WARN: Code duplicated, block: B:496:0x0c69  */
    /* JADX WARN: Code duplicated, block: B:498:0x0c73 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:613:0x0a10 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x0a03 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:0x0cbb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x0cbb A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:200:0x05e3. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v54, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r3v75 */
    /* JADX WARN: Type inference failed for: r3v76, types: [int] */
    /* JADX WARN: Type inference failed for: r3v97 */
    /* JADX WARN: Type inference failed for: r5v77 */
    /* JADX WARN: Type inference failed for: r5v78 */
    /* JADX WARN: Type inference failed for: r5v80 */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:466:0x0b9f
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public static java.lang.String d(java.lang.String r41, java.lang.String r42, java.lang.String r43) {
        /*
            Method dump skipped, instruction units count: 3666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a.j0.d(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    public static void e(ArrayList arrayList, List list, int i2, StringBuilder sb) {
        String str = (String) j.k.R(arrayList);
        if (str != null) {
            sb.append("    exception : ");
            sb.append(str);
            sb.append('\n');
        }
        if (i2 > 0 && i2 < arrayList.size()) {
            sb.append("      (no frames of its own; these are of: ");
            sb.append((String) arrayList.get(i2));
            sb.append(")\n");
        }
        for (String str2 : j.k.X(list, 6)) {
            sb.append("      at ");
            sb.append(str2);
            sb.append('\n');
        }
        if (list.size() > 6) {
            sb.append("      ... ");
            sb.append(list.size() - 6);
            sb.append(" more\n");
        }
        String strB = b(list);
        if (strB != null) {
            sb.append("    first app frame: ");
            sb.append(strB);
            sb.append('\n');
        }
        for (String str3 : j.k.X(j.k.O(arrayList, 1), 3)) {
            sb.append("    caused by : ");
            sb.append(y.i.y(str3, "Caused by: "));
            sb.append('\n');
        }
    }
}
