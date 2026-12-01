package h;

import a.u5;
import a.v5;
import dev.crewcore.modloader.v3.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class x2 extends j.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y2 f1389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u5 f1390c;

    public x2(ArrayList arrayList, y2 y2Var, u5 u5Var) {
        this.f1388a = arrayList;
        this.f1389b = y2Var;
        this.f1390c = u5Var;
    }

    @Override // j.e
    public final int a() {
        return this.f1388a.size() + 1;
    }

    @Override // j.e, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof CharSequence) {
            return super.contains((CharSequence) obj);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    @Override // java.util.List
    public final Object get(int i2) {
        Object obj;
        if (i2 >= 0) {
            ArrayList arrayList = this.f1388a;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
            } else {
                obj = null;
            }
        } else {
            obj = null;
        }
        CharSequence charSequence = (CharSequence) obj;
        if (charSequence != null) {
            return charSequence;
        }
        u5 u5Var = v5.f510a;
        y2 y2Var = this.f1389b;
        return y2Var.h(v5.a(y2Var.f1418a, this.f1390c) ? R.string.tut_pet_3_on : R.string.tut_pet_3);
    }

    @Override // j.e, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof CharSequence) {
            return super.indexOf((CharSequence) obj);
        }
        return -1;
    }

    @Override // j.e, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof CharSequence) {
            return super.lastIndexOf((CharSequence) obj);
        }
        return -1;
    }
}
