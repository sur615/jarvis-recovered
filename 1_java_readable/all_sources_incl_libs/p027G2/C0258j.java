package p027G2;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0040j;
import p011C2.C0129p;
import p011C2.C0133t;
import p011C2.C0136w;
import p015D2.AbstractC0170c;
import p019E2.C0196b;
import p023F2.C0224c;
import p031H2.C0320a;
import p031H2.C0321b;
import p031H2.C0326g;
import p034I1.C0338g;
import p040K2.C0417n;
import p088Y1.AbstractC0935o;

/* renamed from: G2.j */
/* loaded from: classes.dex */
public final class C0258j implements Cloneable {

    /* renamed from: b */
    public final C0133t f928b;

    /* renamed from: c */
    public final C0338g f929c;

    /* renamed from: d */
    public final boolean f930d;

    /* renamed from: e */
    public final C0262n f931e;

    /* renamed from: f */
    public final C0257i f932f;

    /* renamed from: g */
    public final AtomicBoolean f933g;

    /* renamed from: h */
    public Object f934h;

    /* renamed from: i */
    public C0254f f935i;

    /* renamed from: j */
    public C0261m f936j;

    /* renamed from: k */
    public boolean f937k;

    /* renamed from: l */
    public C0253e f938l;

    /* renamed from: m */
    public boolean f939m;

    /* renamed from: n */
    public boolean f940n;

    /* renamed from: o */
    public boolean f941o;

    /* renamed from: p */
    public volatile boolean f942p;

    /* renamed from: q */
    public volatile C0253e f943q;

    /* renamed from: r */
    public volatile C0261m f944r;

    public C0258j(C0133t c0133t, C0338g c0338g, boolean z2) {
        AbstractC1547i.m3505e("client", c0133t);
        this.f928b = c0133t;
        this.f929c = c0338g;
        this.f930d = z2;
        this.f931e = (C0262n) c0133t.f526c.f95c;
        c0133t.f529f.getClass();
        C0257i c0257i = new C0257i(this);
        c0257i.mo1504g(0, TimeUnit.MILLISECONDS);
        this.f932f = c0257i;
        this.f933g = new AtomicBoolean();
        this.f941o = true;
    }

    /* renamed from: a */
    public static final String m633a(C0258j c0258j) {
        StringBuilder sb = new StringBuilder();
        sb.append(c0258j.f942p ? "canceled " : GeminiConstants.RELEASE_API_KEY);
        sb.append(c0258j.f930d ? "web socket" : "call");
        sb.append(" to ");
        sb.append(((C0129p) c0258j.f929c.f1171c).m289f());
        return sb.toString();
    }

    /* renamed from: b */
    public final void m634b(C0261m c0261m) {
        byte[] bArr = AbstractC0170c.f640a;
        if (this.f936j != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.f936j = c0261m;
        c0261m.f963p.add(new C0256h(this, this.f934h));
    }

    /* renamed from: c */
    public final IOException m635c(IOException iOException) {
        IOException interruptedIOException;
        Socket m642j;
        byte[] bArr = AbstractC0170c.f640a;
        C0261m c0261m = this.f936j;
        if (c0261m != null) {
            synchronized (c0261m) {
                m642j = m642j();
            }
            if (this.f936j == null) {
                if (m642j != null) {
                    AbstractC0170c.m367d(m642j);
                }
            } else if (m642j != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (!this.f937k && this.f932f.m1455j()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            AbstractC1547i.m3502b(interruptedIOException);
        }
        return interruptedIOException;
    }

    public final Object clone() {
        return new C0258j(this.f928b, this.f929c, this.f930d);
    }

    /* renamed from: d */
    public final void m636d() {
        Socket socket;
        if (this.f942p) {
            return;
        }
        this.f942p = true;
        C0253e c0253e = this.f943q;
        if (c0253e != null) {
            c0253e.f911c.cancel();
        }
        C0261m c0261m = this.f944r;
        if (c0261m == null || (socket = c0261m.f950c) == null) {
            return;
        }
        AbstractC0170c.m367d(socket);
    }

    /* renamed from: e */
    public final C0136w m637e() {
        if (!this.f933g.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f932f.m1454i();
        C0417n c0417n = C0417n.f1487a;
        this.f934h = C0417n.f1487a.mo856g();
        try {
            C0040j c0040j = this.f928b.f525b;
            synchronized (c0040j) {
                ((ArrayDeque) c0040j.f120e).add(this);
            }
            return m639g();
        } finally {
            C0040j c0040j2 = this.f928b.f525b;
            c0040j2.getClass();
            c0040j2.m147k((ArrayDeque) c0040j2.f120e, this);
        }
    }

    /* renamed from: f */
    public final void m638f(boolean z2) {
        C0253e c0253e;
        synchronized (this) {
            if (!this.f941o) {
                throw new IllegalStateException("released");
            }
        }
        if (z2 && (c0253e = this.f943q) != null) {
            c0253e.f911c.cancel();
            c0253e.f909a.m640h(c0253e, true, true, null);
        }
        this.f938l = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0136w m639g() {
        ArrayList arrayList = new ArrayList();
        AbstractC0935o.m1936l0(arrayList, this.f928b.f527d);
        arrayList.add(new C0320a(this.f928b));
        arrayList.add(new C0320a(this.f928b.f534k));
        this.f928b.getClass();
        arrayList.add(new C0196b());
        arrayList.add(C0249a.f891a);
        if (!this.f930d) {
            AbstractC0935o.m1936l0(arrayList, this.f928b.f528e);
        }
        arrayList.add(new C0321b(this.f930d));
        C0338g c0338g = this.f929c;
        C0133t c0133t = this.f928b;
        boolean z2 = false;
        try {
            C0136w m713b = new C0326g(this, arrayList, 0, null, c0338g, c0133t.f546w, c0133t.f547x, c0133t.f548y).m713b(this.f929c);
            if (this.f942p) {
                AbstractC0170c.m366c(m713b);
                throw new IOException("Canceled");
            }
            m641i(null);
            return m713b;
        } catch (IOException e) {
            try {
                IOException m641i = m641i(e);
                AbstractC1547i.m3503c("null cannot be cast to non-null type kotlin.Throwable", m641i);
                throw m641i;
            } catch (Throwable th) {
                th = th;
                z2 = true;
                if (!z2) {
                    m641i(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z2) {
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:50:0x0013, B:12:0x0022, B:14:0x0026, B:15:0x0028, B:17:0x002c, B:21:0x0035, B:23:0x0039, B:9:0x001c), top: B:49:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:50:0x0013, B:12:0x0022, B:14:0x0026, B:15:0x0028, B:17:0x002c, B:21:0x0035, B:23:0x0039, B:9:0x001c), top: B:49:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IOException m640h(C0253e c0253e, boolean z2, boolean z3, IOException iOException) {
        boolean z4;
        boolean z5;
        boolean z6;
        AbstractC1547i.m3505e("exchange", c0253e);
        if (!c0253e.equals(this.f943q)) {
            return iOException;
        }
        synchronized (this) {
            z4 = false;
            if (z2) {
                try {
                    if (!this.f939m) {
                    }
                    if (z2) {
                        this.f939m = false;
                    }
                    if (z3) {
                        this.f940n = false;
                    }
                    z6 = this.f939m;
                    boolean z7 = z6 && !this.f940n;
                    if (!z6 && !this.f940n) {
                        if (!this.f941o) {
                            z4 = true;
                        }
                    }
                    z5 = z4;
                    z4 = z7;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z3 || !this.f940n) {
                z5 = false;
            }
            if (z2) {
            }
            if (z3) {
            }
            z6 = this.f939m;
            if (z6) {
            }
            if (!z6) {
                if (!this.f941o) {
                }
            }
            z5 = z4;
            z4 = z7;
        }
        if (z4) {
            this.f943q = null;
            C0261m c0261m = this.f936j;
            if (c0261m != null) {
                synchronized (c0261m) {
                    c0261m.f960m++;
                }
            }
        }
        return z5 ? m635c(iOException) : iOException;
    }

    /* renamed from: i */
    public final IOException m641i(IOException iOException) {
        boolean z2;
        synchronized (this) {
            z2 = false;
            if (this.f941o) {
                this.f941o = false;
                if (!this.f939m) {
                    if (!this.f940n) {
                        z2 = true;
                    }
                }
            }
        }
        return z2 ? m635c(iOException) : iOException;
    }

    /* renamed from: j */
    public final Socket m642j() {
        C0261m c0261m = this.f936j;
        AbstractC1547i.m3502b(c0261m);
        byte[] bArr = AbstractC0170c.f640a;
        ArrayList arrayList = c0261m.f963p;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (AbstractC1547i.m3501a(((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            throw new IllegalStateException("Check failed.");
        }
        arrayList.remove(i);
        this.f936j = null;
        if (arrayList.isEmpty()) {
            c0261m.f964q = System.nanoTime();
            C0262n c0262n = this.f931e;
            c0262n.getClass();
            byte[] bArr2 = AbstractC0170c.f640a;
            boolean z2 = c0261m.f957j;
            C0224c c0224c = c0262n.f966b;
            if (z2) {
                c0261m.f957j = true;
                ConcurrentLinkedQueue concurrentLinkedQueue = c0262n.f968d;
                concurrentLinkedQueue.remove(c0261m);
                if (concurrentLinkedQueue.isEmpty()) {
                    c0224c.m531a();
                }
                Socket socket = c0261m.f951d;
                AbstractC1547i.m3502b(socket);
                return socket;
            }
            c0224c.m533c(c0262n.f967c, 0L);
        }
        return null;
    }
}
