package androidx.lifecycle;

import kotlin.jvm.internal.C1558t;
import p007B2.AbstractC0071e;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.C2138g;
import p167t2.InterfaceC2123X;
import p167t2.InterfaceC2164t;

/* renamed from: androidx.lifecycle.O */
/* loaded from: classes.dex */
public final class C1014O extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public C1558t f3598b;

    /* renamed from: c */
    public C1558t f3599c;

    /* renamed from: d */
    public int f3600d;

    /* renamed from: e */
    public final /* synthetic */ C1057x f3601e;

    /* renamed from: f */
    public final /* synthetic */ InterfaceC2164t f3602f;

    /* renamed from: g */
    public final /* synthetic */ AbstractC1384h f3603g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1014O(C1057x c1057x, InterfaceC2164t interfaceC2164t, InterfaceC1532p interfaceC1532p, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f3601e = c1057x;
        this.f3602f = interfaceC2164t;
        this.f3603g = (AbstractC1384h) interfaceC1532p;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d2.h, k2.p] */
    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C1014O(this.f3601e, this.f3602f, this.f3603g, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C1014O) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009e  */
    /* JADX WARN: Type inference failed for: r15v0, types: [d2.h, k2.p] */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C1558t c1558t;
        C1558t c1558t2;
        InterfaceC2123X interfaceC2123X;
        InterfaceC1053t interfaceC1053t;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f3600d;
        C0914j c0914j = C0914j.f3069a;
        C1057x c1057x = this.f3601e;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            if (c1057x.f3674d == EnumC1048o.f3658b) {
                return c0914j;
            }
            C1558t c1558t3 = new C1558t();
            C1558t c1558t4 = new C1558t();
            try {
                EnumC1048o enumC1048o = EnumC1048o.f3661e;
                InterfaceC2164t interfaceC2164t = this.f3602f;
                ?? r15 = this.f3603g;
                this.f3598b = c1558t3;
                this.f3599c = c1558t4;
                this.f3600d = 1;
                C2138g c2138g = new C2138g(1, AbstractC0407d.m864S(this));
                c2138g.m4457r();
                EnumC1047n.Companion.getClass();
                C1013N c1013n = new C1013N(EnumC1047n.ON_START, c1558t3, interfaceC2164t, C1045l.m2236a(enumC1048o), c2138g, AbstractC0071e.m210a(), r15);
                c1558t4.f5536b = c1013n;
                c1057x.m2241a(c1013n);
                if (c2138g.m4456q() == enumC1187a) {
                    return enumC1187a;
                }
                c1558t = c1558t3;
                c1558t2 = c1558t4;
            } catch (Throwable th) {
                th = th;
                c1558t = c1558t3;
                c1558t2 = c1558t4;
                interfaceC2123X = (InterfaceC2123X) c1558t.f5536b;
                if (interfaceC2123X != null) {
                }
                interfaceC1053t = (InterfaceC1053t) c1558t2.f5536b;
                if (interfaceC1053t != null) {
                }
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1558t2 = this.f3599c;
            c1558t = this.f3598b;
            try {
                AbstractC0730a.m1569P(obj);
            } catch (Throwable th2) {
                th = th2;
                interfaceC2123X = (InterfaceC2123X) c1558t.f5536b;
                if (interfaceC2123X != null) {
                    interfaceC2123X.mo4431a(null);
                }
                interfaceC1053t = (InterfaceC1053t) c1558t2.f5536b;
                if (interfaceC1053t != null) {
                    c1057x.m2246f(interfaceC1053t);
                }
                throw th;
            }
        }
        InterfaceC2123X interfaceC2123X2 = (InterfaceC2123X) c1558t.f5536b;
        if (interfaceC2123X2 != null) {
            interfaceC2123X2.mo4431a(null);
        }
        InterfaceC1053t interfaceC1053t2 = (InterfaceC1053t) c1558t2.f5536b;
        if (interfaceC1053t2 != null) {
            c1057x.m2246f(interfaceC1053t2);
        }
        return c0914j;
    }
}
