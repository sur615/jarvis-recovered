package p150p0;

import android.content.Context;
import com.sun.jna.Callback;
import kotlin.jvm.internal.AbstractC1547i;
import p011C2.C0124k;
import p085X1.C0911g;
import p085X1.C0913i;
import p146o0.AbstractC1900d;
import p146o0.InterfaceC1898b;
import p146o0.InterfaceC1903g;

/* renamed from: p0.i */
/* loaded from: classes.dex */
public final class C1929i implements InterfaceC1903g {

    /* renamed from: b */
    public final Context f6590b;

    /* renamed from: c */
    public final String f6591c;

    /* renamed from: d */
    public final AbstractC1900d f6592d;

    /* renamed from: e */
    public final C0911g f6593e;

    /* renamed from: f */
    public boolean f6594f;

    public C1929i(Context context, String str, AbstractC1900d abstractC1900d) {
        AbstractC1547i.m3505e("context", context);
        AbstractC1547i.m3505e(Callback.METHOD_NAME, abstractC1900d);
        this.f6590b = context;
        this.f6591c = str;
        this.f6592d = abstractC1900d;
        this.f6593e = new C0911g(new C0124k(4, this));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f6593e.f3063c != C0913i.f3068a) {
            ((C1928h) this.f6593e.getValue()).close();
        }
    }

    @Override // p146o0.InterfaceC1903g
    public final String getDatabaseName() {
        return this.f6591c;
    }

    @Override // p146o0.InterfaceC1903g
    public final InterfaceC1898b getReadableDatabase() {
        return ((C1928h) this.f6593e.getValue()).m4179a(false);
    }

    @Override // p146o0.InterfaceC1903g
    public final InterfaceC1898b getWritableDatabase() {
        return ((C1928h) this.f6593e.getValue()).m4179a(true);
    }

    @Override // p146o0.InterfaceC1903g
    public final void setWriteAheadLoggingEnabled(boolean z2) {
        if (this.f6593e.f3063c != C0913i.f3068a) {
            C1928h c1928h = (C1928h) this.f6593e.getValue();
            AbstractC1547i.m3505e("sQLiteOpenHelper", c1928h);
            c1928h.setWriteAheadLoggingEnabled(z2);
        }
        this.f6594f = z2;
    }
}
