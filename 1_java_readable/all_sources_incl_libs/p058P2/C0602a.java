package p058P2;

import java.io.Closeable;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import p035I2.C0357f;
import p062Q2.C0686h;
import p062Q2.C0692n;
import p062Q2.C0696r;

/* renamed from: P2.a */
/* loaded from: classes.dex */
public final class C0602a implements Closeable {

    /* renamed from: b */
    public final /* synthetic */ int f2066b;

    /* renamed from: c */
    public final boolean f2067c;

    /* renamed from: d */
    public final C0686h f2068d;

    /* renamed from: e */
    public final Object f2069e;

    /* renamed from: f */
    public final Closeable f2070f;

    public C0602a(int i, boolean z2) {
        this.f2066b = i;
        switch (i) {
            case 1:
                this.f2067c = z2;
                C0686h c0686h = new C0686h();
                this.f2068d = c0686h;
                Inflater inflater = new Inflater(true);
                this.f2069e = inflater;
                this.f2070f = new C0692n(new C0696r(c0686h), inflater);
                break;
            default:
                this.f2067c = z2;
                C0686h c0686h2 = new C0686h();
                this.f2068d = c0686h2;
                Deflater deflater = new Deflater(-1, true);
                this.f2069e = deflater;
                this.f2070f = new C0357f(c0686h2, deflater);
                break;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f2066b) {
            case 0:
                ((C0357f) this.f2070f).close();
                break;
            default:
                ((C0692n) this.f2070f).close();
                break;
        }
    }
}
