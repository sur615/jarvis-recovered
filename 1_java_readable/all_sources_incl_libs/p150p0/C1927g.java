package p150p0;

import p010C1.AbstractC0087a;

/* renamed from: p0.g */
/* loaded from: classes.dex */
public final class C1927g extends RuntimeException {

    /* renamed from: b */
    public final int f6581b;

    /* renamed from: c */
    public final Throwable f6582c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1927g(int i, Throwable th) {
        super(th);
        AbstractC0087a.m252y(i, "callbackName");
        this.f6581b = i;
        this.f6582c = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f6582c;
    }
}
