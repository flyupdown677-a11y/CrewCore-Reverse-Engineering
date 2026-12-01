package v;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class a implements Iterable, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1551c;

    public a(int i2, int i3, int i4) {
        if (i4 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i4 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f1549a = i2;
        if (i4 > 0) {
            if (i2 < i3) {
                int i5 = i3 % i4;
                int i6 = i2 % i4;
                int i7 = ((i5 < 0 ? i5 + i4 : i5) - (i6 < 0 ? i6 + i4 : i6)) % i4;
                i3 -= i7 < 0 ? i7 + i4 : i7;
            }
        } else {
            if (i4 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i2 > i3) {
                int i8 = -i4;
                int i9 = i2 % i8;
                int i10 = i3 % i8;
                int i11 = ((i9 < 0 ? i9 + i8 : i9) - (i10 < 0 ? i10 + i8 : i10)) % i8;
                i3 += i11 < 0 ? i11 + i8 : i11;
            }
        }
        this.f1550b = i3;
        this.f1551c = i4;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (isEmpty() && ((a) obj).isEmpty()) {
            return true;
        }
        a aVar = (a) obj;
        return this.f1549a == aVar.f1549a && this.f1550b == aVar.f1550b && this.f1551c == aVar.f1551c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f1549a * 31) + this.f1550b) * 31) + this.f1551c;
    }

    public boolean isEmpty() {
        int i2 = this.f1551c;
        int i3 = this.f1550b;
        int i4 = this.f1549a;
        if (i2 > 0) {
            return i4 > i3;
        }
        return i4 < i3;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f1549a, this.f1550b, this.f1551c);
    }

    public String toString() {
        StringBuilder sb;
        int i2 = this.f1550b;
        int i3 = this.f1549a;
        int i4 = this.f1551c;
        if (i4 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i2);
            sb.append(" step ");
            sb.append(i4);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i2);
            sb.append(" step ");
            sb.append(-i4);
        }
        return sb.toString();
    }
}
