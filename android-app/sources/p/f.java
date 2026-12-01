package p;

import a.o;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import x.l;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Iterator, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x.e f1521e;

    public f(h hVar) {
        this.f1517a = 0;
        this.f1521e = hVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f1520d = arrayDeque;
        File file = (File) hVar.f1524b;
        if (file.isDirectory()) {
            arrayDeque.push(b(file));
        } else if (file.isFile()) {
            arrayDeque.push(new d(file));
        } else {
            this.f1518b = 2;
        }
    }

    public void a() {
        x.c cVar = (x.c) this.f1521e;
        Iterator it = (Iterator) this.f1519c;
        while (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) cVar.f1561c.c(next)).booleanValue() == cVar.f1560b) {
                this.f1520d = next;
                this.f1518b = 1;
                return;
            }
        }
        this.f1518b = 0;
    }

    public b b(File file) {
        int iOrdinal = ((i) ((h) this.f1521e).f1525c).ordinal();
        if (iOrdinal == 0) {
            return new e(file);
        }
        if (iOrdinal == 1) {
            return new c(file);
        }
        throw new i.b();
    }

    public void c() {
        Iterator it = (Iterator) this.f1519c;
        while (it.hasNext()) {
            Object next = it.next();
            if (!((Boolean) ((o) ((h) this.f1521e).f1525c).c(next)).booleanValue()) {
                this.f1520d = next;
                this.f1518b = 1;
                return;
            }
        }
        this.f1518b = 0;
    }

    public boolean d() {
        h hVar = (h) this.f1521e;
        Iterator it = (Iterator) this.f1519c;
        Iterator it2 = (Iterator) this.f1520d;
        if (it2 != null && it2.hasNext()) {
            this.f1518b = 1;
            return true;
        }
        while (it.hasNext()) {
            Iterator it3 = (Iterator) x.k.f1568i.c(((o) hVar.f1525c).c(it.next()));
            if (it3.hasNext()) {
                this.f1520d = it3;
                this.f1518b = 1;
                return true;
            }
        }
        this.f1518b = 2;
        this.f1520d = null;
        return false;
    }

    public boolean e() {
        File file;
        this.f1518b = 3;
        ArrayDeque arrayDeque = (ArrayDeque) this.f1520d;
        while (true) {
            g gVar = (g) arrayDeque.peek();
            if (gVar == null) {
                file = null;
                break;
            }
            File fileA = gVar.a();
            if (fileA == null) {
                arrayDeque.pop();
            } else {
                if (fileA.equals(gVar.f1522a) || !fileA.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                    file = fileA;
                    break;
                }
                arrayDeque.push(b(fileA));
            }
        }
        if (file != null) {
            this.f1519c = file;
            this.f1518b = 1;
        } else {
            this.f1518b = 2;
        }
        return this.f1518b == 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1517a) {
            case 0:
                int i2 = this.f1518b;
                if (i2 == 0) {
                    return e();
                }
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2) {
                    return false;
                }
                throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
            case 1:
                if (this.f1518b == -1) {
                    c();
                }
                return this.f1518b == 1 || ((Iterator) this.f1519c).hasNext();
            case 2:
                if (this.f1518b == -1) {
                    a();
                }
                return this.f1518b == 1;
            default:
                int i3 = this.f1518b;
                if (i3 == 1) {
                    return true;
                }
                if (i3 == 2) {
                    return false;
                }
                return d();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1517a) {
            case 0:
                int i2 = this.f1518b;
                if (i2 == 1) {
                    this.f1518b = 0;
                    return (File) this.f1519c;
                }
                if (i2 == 2 || !e()) {
                    throw new NoSuchElementException();
                }
                this.f1518b = 0;
                return (File) this.f1519c;
            case 1:
                if (this.f1518b == -1) {
                    c();
                }
                if (this.f1518b != 1) {
                    return ((Iterator) this.f1519c).next();
                }
                Object obj = this.f1520d;
                this.f1520d = null;
                this.f1518b = 0;
                return obj;
            case 2:
                if (this.f1518b == -1) {
                    a();
                }
                if (this.f1518b == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f1520d;
                this.f1520d = null;
                this.f1518b = -1;
                return obj2;
            default:
                int i3 = this.f1518b;
                if (i3 == 2) {
                    throw new NoSuchElementException();
                }
                if (i3 == 0 && !d()) {
                    throw new NoSuchElementException();
                }
                this.f1518b = 0;
                Iterator it = (Iterator) this.f1520d;
                t.e.b(it);
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1517a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f(x.c cVar) {
        this.f1517a = 2;
        this.f1521e = cVar;
        this.f1519c = cVar.f1559a.iterator();
        this.f1518b = -1;
    }

    public f(h hVar, char c2) {
        this.f1517a = 3;
        this.f1521e = hVar;
        this.f1519c = ((ArrayList) ((j.j) hVar.f1524b).f1480b).iterator();
    }

    public f(h hVar, byte b2) {
        this.f1517a = 1;
        this.f1521e = hVar;
        this.f1519c = new l((h) hVar.f1524b);
        this.f1518b = -1;
    }
}
