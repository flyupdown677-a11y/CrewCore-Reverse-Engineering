package a;

import dev.crewcore.v3.GameHostActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o2 implements s.p, r5 {
    @Override // s.p
    public Object b(Object obj, Object obj2) {
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        int i2 = GameHostActivity.D;
        t.e.e(num, "a");
        t.e.e(num2, "b");
        return Integer.valueOf(num2.intValue() + num.intValue());
    }
}
