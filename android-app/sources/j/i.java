package j;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends b.b {
    public static void D(Object[] objArr, Object[] objArr2, int i2, int i3, int i4) {
        t.e.e(objArr, "<this>");
        t.e.e(objArr2, "destination");
        System.arraycopy(objArr, i3, objArr2, i2, i4 - i3);
    }

    public static byte[] E(byte[] bArr, int i2, int i3) {
        b.b.l(i3, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i2, i3);
        t.e.d(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static void F(byte[] bArr) {
        int length = bArr.length;
        t.e.e(bArr, "<this>");
        Arrays.fill(bArr, 0, length, (byte) 0);
    }

    public static void G(boolean[] zArr) {
        int length = zArr.length;
        t.e.e(zArr, "<this>");
        Arrays.fill(zArr, 0, length, false);
    }

    public static Object H(Object[] objArr) {
        t.e.e(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static String I(byte[] bArr, s.l lVar) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (byte b2 : bArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) "");
            }
            sb.append((CharSequence) lVar.c(Byte.valueOf(b2)));
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        t.e.d(string, "toString(...)");
        return string;
    }

    public static List J(int i2, Object[] objArr) {
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t.f1483a;
        }
        if (i2 >= objArr.length) {
            return K(objArr);
        }
        if (i2 == 1) {
            return b.b.q(objArr[0]);
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        for (Object obj : objArr) {
            arrayList.add(obj);
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        return arrayList;
    }

    public static List K(Object[] objArr) {
        t.e.e(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? new ArrayList(new g(objArr, false)) : b.b.q(objArr[0]);
        }
        return t.f1483a;
    }
}
