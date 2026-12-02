package p186y2;

import p099b2.InterfaceC1175i;

/* renamed from: y2.g */
/* loaded from: classes.dex */
public final class C2357g extends RuntimeException {

    /* renamed from: b */
    public final transient InterfaceC1175i f7790b;

    public C2357g(InterfaceC1175i interfaceC1175i) {
        this.f7790b = interfaceC1175i;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f7790b.toString();
    }
}
