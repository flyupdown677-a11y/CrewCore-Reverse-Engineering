package h;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w2 extends j.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s.a f1380b;

    public w2(ArrayList arrayList, s.a aVar) {
        this.f1379a = arrayList;
        this.f1380b = aVar;
    }

    @Override // j.e
    public final int a() {
        return this.f1379a.size() + 1;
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
            ArrayList arrayList = this.f1379a;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
            } else {
                obj = null;
            }
        } else {
            obj = null;
        }
        CharSequence charSequence = (CharSequence) obj;
        return charSequence == null ? (CharSequence) this.f1380b.a() : charSequence;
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
