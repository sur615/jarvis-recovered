package p126i2;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p085X1.C0906b;
import p088Y1.C0936p;
import p133k2.InterfaceC1528l;
import p137l2.InterfaceC1649a;
import p160r2.InterfaceC2003g;

/* renamed from: i2.e */
/* loaded from: classes.dex */
public final class C1493e implements Iterator, InterfaceC1649a {

    /* renamed from: b */
    public final /* synthetic */ int f5466b;

    /* renamed from: c */
    public int f5467c;

    /* renamed from: d */
    public Object f5468d;

    /* renamed from: e */
    public Object f5469e;

    /* renamed from: f */
    public final /* synthetic */ InterfaceC2003g f5470f;

    public C1493e(C1495g c1495g) {
        this.f5466b = 0;
        this.f5470f = c1495g;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f5469e = arrayDeque;
        boolean isDirectory = ((File) c1495g.f5473b).isDirectory();
        File file = (File) c1495g.f5473b;
        if (isDirectory) {
            arrayDeque.push(m3463b(file));
        } else if (file.isFile()) {
            arrayDeque.push(new C1491c(file));
        } else {
            this.f5467c = 2;
        }
    }

    /* renamed from: a */
    public void m3462a() {
        Object next;
        boolean booleanValue;
        do {
            Iterator it = (Iterator) this.f5468d;
            if (!it.hasNext()) {
                this.f5467c = 0;
                return;
            }
            next = it.next();
            C1495g c1495g = (C1495g) this.f5470f;
            booleanValue = ((Boolean) ((InterfaceC1528l) c1495g.f5474c).invoke(next)).booleanValue();
            c1495g.getClass();
        } while (!booleanValue);
        this.f5469e = next;
        this.f5467c = 1;
    }

    /* renamed from: b */
    public AbstractC1489a m3463b(File file) {
        int ordinal = ((EnumC1496h) ((C1495g) this.f5470f).f5474c).ordinal();
        if (ordinal == 0) {
            return new C1492d(this, file);
        }
        if (ordinal == 1) {
            return new C1490b(this, file);
        }
        throw new C0906b();
    }

    /* renamed from: c */
    public boolean m3464c() {
        File file;
        File mo3461a;
        this.f5467c = 3;
        while (true) {
            ArrayDeque arrayDeque = (ArrayDeque) this.f5469e;
            AbstractC1494f abstractC1494f = (AbstractC1494f) arrayDeque.peek();
            if (abstractC1494f != null) {
                mo3461a = abstractC1494f.mo3461a();
                if (mo3461a != null) {
                    if (mo3461a.equals(abstractC1494f.f5471a) || !mo3461a.isDirectory()) {
                        break;
                    }
                    int size = arrayDeque.size();
                    ((C1495g) this.f5470f).getClass();
                    if (size >= Integer.MAX_VALUE) {
                        break;
                    }
                    arrayDeque.push(m3463b(mo3461a));
                } else {
                    arrayDeque.pop();
                }
            } else {
                file = null;
                break;
            }
        }
        file = mo3461a;
        if (file != null) {
            this.f5468d = file;
            this.f5467c = 1;
        } else {
            this.f5467c = 2;
        }
        return this.f5467c == 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f5466b) {
            case 0:
                int i = this.f5467c;
                if (i == 0) {
                    return m3464c();
                }
                if (i == 1) {
                    return true;
                }
                if (i == 2) {
                    return false;
                }
                throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
            default:
                if (this.f5467c == -1) {
                    m3462a();
                }
                return this.f5467c == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f5466b) {
            case 0:
                int i = this.f5467c;
                if (i == 1) {
                    this.f5467c = 0;
                    return (File) this.f5468d;
                }
                if (i == 2 || !m3464c()) {
                    throw new NoSuchElementException();
                }
                this.f5467c = 0;
                return (File) this.f5468d;
            default:
                if (this.f5467c == -1) {
                    m3462a();
                }
                if (this.f5467c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f5469e;
                this.f5469e = null;
                this.f5467c = -1;
                return obj;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f5466b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1493e(C1495g c1495g, byte b3) {
        this.f5466b = 1;
        this.f5470f = c1495g;
        this.f5468d = ((List) ((C0936p) c1495g.f5473b).f3122b).iterator();
        this.f5467c = -1;
    }
}
