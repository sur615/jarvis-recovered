package p064R0;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import p040K2.AbstractC0415l;

/* renamed from: R0.c */
/* loaded from: classes.dex */
public final class C0708c extends AbstractC0415l {

    /* renamed from: c */
    public final /* synthetic */ Context f2352c;

    /* renamed from: d */
    public final /* synthetic */ TextPaint f2353d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC0415l f2354e;

    /* renamed from: f */
    public final /* synthetic */ C0709d f2355f;

    public C0708c(C0709d c0709d, Context context, TextPaint textPaint, AbstractC0415l abstractC0415l) {
        this.f2355f = c0709d;
        this.f2352c = context;
        this.f2353d = textPaint;
        this.f2354e = abstractC0415l;
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: q0 */
    public final void mo740q0(int i) {
        this.f2354e.mo740q0(i);
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: r0 */
    public final void mo741r0(Typeface typeface, boolean z2) {
        this.f2355f.m1543g(this.f2352c, this.f2353d, typeface);
        this.f2354e.mo741r0(typeface, z2);
    }
}
