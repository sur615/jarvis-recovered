package p178w2;

import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p089Z.AbstractC0949g;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p133k2.InterfaceC1532p;
import p175v2.C2231t;
import p175v2.EnumC2212a;
import p175v2.InterfaceC2232u;

/* renamed from: w2.c */
/* loaded from: classes.dex */
public final class C2250c extends AbstractC0949g {

    /* renamed from: f */
    public final InterfaceC1532p f7524f;

    public C2250c(InterfaceC1532p interfaceC1532p, InterfaceC1175i interfaceC1175i, int i, EnumC2212a enumC2212a) {
        super(interfaceC1175i, i, enumC2212a);
        this.f7524f = interfaceC1532p;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // p089Z.AbstractC0949g
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo1946a(InterfaceC2232u interfaceC2232u, InterfaceC1170d interfaceC1170d) {
        C2249b c2249b;
        int i;
        if (interfaceC1170d instanceof C2249b) {
            c2249b = (C2249b) interfaceC1170d;
            int i3 = c2249b.f7523e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2249b.f7523e = i3 - Integer.MIN_VALUE;
                Object obj = c2249b.f7521c;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c2249b.f7523e;
                C0914j c0914j = C0914j.f3069a;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    c2249b.f7520b = interfaceC2232u;
                    c2249b.f7523e = 1;
                    Object invoke = this.f7524f.invoke(interfaceC2232u, c2249b);
                    if (invoke != enumC1187a) {
                        invoke = c0914j;
                    }
                    if (invoke == enumC1187a) {
                        return enumC1187a;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC2232u = c2249b.f7520b;
                    AbstractC0730a.m1569P(obj);
                }
                if (((C2231t) interfaceC2232u).f7327e.m4629t()) {
                    throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
                }
                return c0914j;
            }
        }
        c2249b = new C2249b(this, (AbstractC1379c) interfaceC1170d);
        Object obj2 = c2249b.f7521c;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c2249b.f7523e;
        C0914j c0914j2 = C0914j.f3069a;
        if (i != 0) {
        }
        if (((C2231t) interfaceC2232u).f7327e.m4629t()) {
        }
    }

    @Override // p089Z.AbstractC0949g
    public final String toString() {
        return "block[" + this.f7524f + "] -> " + super.toString();
    }
}
