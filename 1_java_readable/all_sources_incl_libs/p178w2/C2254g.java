package p178w2;

import com.jarvis.assistant.data.model.ConversationState;
import p061Q1.C0631B;
import p065R1.C0715f;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1533q;

/* renamed from: w2.g */
/* loaded from: classes.dex */
public final class C2254g extends AbstractC1384h implements InterfaceC1533q {

    /* renamed from: b */
    public final /* synthetic */ int f7531b = 0;

    /* renamed from: c */
    public int f7532c;

    /* renamed from: d */
    public /* synthetic */ InterfaceC2252e f7533d;

    /* renamed from: e */
    public /* synthetic */ Object f7534e;

    /* renamed from: f */
    public final /* synthetic */ AbstractC1384h f7535f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2254g(C0715f c0715f, InterfaceC1170d interfaceC1170d) {
        super(3, interfaceC1170d);
        this.f7535f = c0715f;
    }

    @Override // p133k2.InterfaceC1533q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC2252e interfaceC2252e = (InterfaceC2252e) obj;
        switch (this.f7531b) {
            case 0:
                C2254g c2254g = new C2254g((C0715f) this.f7535f, (InterfaceC1170d) obj3);
                c2254g.f7533d = interfaceC2252e;
                c2254g.f7534e = obj2;
                return c2254g.invokeSuspend(C0914j.f3069a);
            default:
                C2254g c2254g2 = new C2254g((InterfaceC1170d) obj3, (C0631B) this.f7535f);
                c2254g2.f7533d = interfaceC2252e;
                c2254g2.f7534e = (Object[]) obj2;
                return c2254g2.invokeSuspend(C0914j.f3069a);
        }
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        InterfaceC2252e interfaceC2252e;
        InterfaceC2252e interfaceC2252e2;
        switch (this.f7531b) {
            case 0:
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                int i = this.f7532c;
                C0914j c0914j = C0914j.f3069a;
                if (i == 0) {
                    AbstractC0730a.m1569P(obj);
                    interfaceC2252e = this.f7533d;
                    Object obj2 = this.f7534e;
                    this.f7533d = interfaceC2252e;
                    this.f7532c = 1;
                    ((C0715f) this.f7535f).invoke(obj2, this);
                    if (c0914j == enumC1187a) {
                        return enumC1187a;
                    }
                    obj = c0914j;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC0730a.m1569P(obj);
                        return c0914j;
                    }
                    interfaceC2252e = this.f7533d;
                    AbstractC0730a.m1569P(obj);
                }
                this.f7533d = null;
                this.f7532c = 2;
                if (interfaceC2252e.mo698a(obj, this) == enumC1187a) {
                    return enumC1187a;
                }
                return c0914j;
            default:
                EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
                int i3 = this.f7532c;
                if (i3 == 0) {
                    AbstractC0730a.m1569P(obj);
                    interfaceC2252e2 = this.f7533d;
                    Object[] objArr = (Object[]) this.f7534e;
                    Object obj3 = objArr[0];
                    Object obj4 = objArr[1];
                    Object obj5 = objArr[2];
                    this.f7533d = interfaceC2252e2;
                    this.f7532c = 1;
                    ((C0631B) this.f7535f).getClass();
                    boolean booleanValue = ((Boolean) obj3).booleanValue();
                    boolean booleanValue2 = ((Boolean) obj5).booleanValue();
                    C0631B c0631b = new C0631B(4, this);
                    c0631b.f2155b = booleanValue;
                    c0631b.f2156c = (ConversationState) obj4;
                    c0631b.f2157d = booleanValue2;
                    obj = c0631b.invokeSuspend(C0914j.f3069a);
                    if (obj == enumC1187a2) {
                        return enumC1187a2;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC0730a.m1569P(obj);
                        return C0914j.f3069a;
                    }
                    interfaceC2252e2 = this.f7533d;
                    AbstractC0730a.m1569P(obj);
                }
                this.f7533d = null;
                this.f7532c = 2;
                if (interfaceC2252e2.mo698a(obj, this) == enumC1187a2) {
                    return enumC1187a2;
                }
                return C0914j.f3069a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2254g(InterfaceC1170d interfaceC1170d, C0631B c0631b) {
        super(3, interfaceC1170d);
        this.f7535f = c0631b;
    }
}
