package a;

import android.content.pm.ProviderInfo;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class l2 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f282a;

    public /* synthetic */ l2(int i2) {
        this.f282a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f282a) {
            case 0:
                return b.b.j(Integer.valueOf(((ProviderInfo) obj2).initOrder), Integer.valueOf(((ProviderInfo) obj).initOrder));
            case 1:
                return b.b.j(Integer.valueOf(((Method) obj2).getParameterTypes().length), Integer.valueOf(((Method) obj).getParameterTypes().length));
            case 2:
                return b.b.j(((File) obj).getName(), ((File) obj2).getName());
            case 3:
                return b.b.j(((f.c) obj).f849a, ((f.c) obj2).f849a);
            default:
                return b.b.j((Integer) ((Map.Entry) obj2).getValue(), (Integer) ((Map.Entry) obj).getValue());
        }
    }
}
