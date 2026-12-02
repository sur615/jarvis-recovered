package p064R0;

import android.graphics.Typeface;
import p004B.C0031a;
import p040K2.AbstractC0415l;
import p052O0.C0487b;

/* renamed from: R0.a */
/* loaded from: classes.dex */
public final class C0706a extends AbstractC0415l {

    /* renamed from: c */
    public final Typeface f2347c;

    /* renamed from: d */
    public final C0031a f2348d;

    /* renamed from: e */
    public boolean f2349e;

    public C0706a(C0031a c0031a, Typeface typeface) {
        this.f2347c = typeface;
        this.f2348d = c0031a;
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: q0 */
    public final void mo740q0(int i) {
        if (this.f2349e) {
            return;
        }
        C0487b c0487b = (C0487b) this.f2348d.f95c;
        if (c0487b.m1108j(this.f2347c)) {
            c0487b.m1106h(false);
        }
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: r0 */
    public final void mo741r0(Typeface typeface, boolean z2) {
        if (this.f2349e) {
            return;
        }
        C0487b c0487b = (C0487b) this.f2348d.f95c;
        if (c0487b.m1108j(typeface)) {
            c0487b.m1106h(false);
        }
    }
}
