package p;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Iterator, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j.j f1530c;

    public k(j.j jVar) {
        this.f1530c = jVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        if (this.f1528a == null && !this.f1529b) {
            String line = ((BufferedReader) this.f1530c.f1480b).readLine();
            this.f1528a = line;
            if (line == null) {
                this.f1529b = true;
            }
        }
        return this.f1528a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.f1528a;
        this.f1528a = null;
        t.e.b(str);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
