package androidx.lifecycle;

import android.os.Handler;
import kotlin.jvm.internal.AbstractC1547i;
import p012D.RunnableC0140a;

/* renamed from: androidx.lifecycle.K */
/* loaded from: classes.dex */
public final class C1010K implements InterfaceC1055v {

    /* renamed from: j */
    public static final C1010K f3574j = new C1010K();

    /* renamed from: b */
    public int f3575b;

    /* renamed from: c */
    public int f3576c;

    /* renamed from: f */
    public Handler f3579f;

    /* renamed from: d */
    public boolean f3577d = true;

    /* renamed from: e */
    public boolean f3578e = true;

    /* renamed from: g */
    public final C1057x f3580g = new C1057x(this);

    /* renamed from: h */
    public final RunnableC0140a f3581h = new RunnableC0140a(12, this);

    /* renamed from: i */
    public final C1009J f3582i = new C1009J(this);

    /* renamed from: a */
    public final void m2202a() {
        int i = this.f3576c + 1;
        this.f3576c = i;
        if (i == 1) {
            if (this.f3577d) {
                this.f3580g.m2244d(EnumC1047n.ON_RESUME);
                this.f3577d = false;
            } else {
                Handler handler = this.f3579f;
                AbstractC1547i.m3502b(handler);
                handler.removeCallbacks(this.f3581h);
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC1055v
    /* renamed from: e */
    public final C1057x mo2203e() {
        return this.f3580g;
    }
}
