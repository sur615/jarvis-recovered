package p039J2;

import java.io.IOException;
import p023F2.AbstractC0222a;
import p062Q2.C0686h;

/* renamed from: J2.l */
/* loaded from: classes.dex */
public final class C0389l extends AbstractC0222a {

    /* renamed from: e */
    public final /* synthetic */ C0393p f1365e;

    /* renamed from: f */
    public final /* synthetic */ int f1366f;

    /* renamed from: g */
    public final /* synthetic */ C0686h f1367g;

    /* renamed from: h */
    public final /* synthetic */ int f1368h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0389l(String str, C0393p c0393p, int i, C0686h c0686h, int i3, boolean z2) {
        super(str, true);
        this.f1365e = c0393p;
        this.f1366f = i;
        this.f1367g = c0686h;
        this.f1368h = i3;
    }

    @Override // p023F2.AbstractC0222a
    /* renamed from: a */
    public final long mo530a() {
        try {
            C0375B c0375b = this.f1365e.f1390l;
            C0686h c0686h = this.f1367g;
            int i = this.f1368h;
            c0375b.getClass();
            c0686h.m1479s(i);
            this.f1365e.f1403y.m847m(this.f1366f, 9);
            synchronized (this.f1365e) {
                this.f1365e.f1379A.remove(Integer.valueOf(this.f1366f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
