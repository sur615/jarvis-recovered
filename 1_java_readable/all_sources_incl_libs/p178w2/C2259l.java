package p178w2;

import com.jarvis.assistant.data.model.ConversationState;
import p006B1.C0058o;
import p030H1.C0282D;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1533q;

/* renamed from: w2.l */
/* loaded from: classes.dex */
public final class C2259l extends AbstractC1384h implements InterfaceC1533q {

    /* renamed from: b */
    public final /* synthetic */ int f7549b = 0;

    /* renamed from: c */
    public int f7550c;

    /* renamed from: d */
    public /* synthetic */ InterfaceC2252e f7551d;

    /* renamed from: e */
    public /* synthetic */ Object[] f7552e;

    /* renamed from: f */
    public final /* synthetic */ AbstractC1384h f7553f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2259l(InterfaceC1170d interfaceC1170d, C0282D c0282d) {
        super(3, interfaceC1170d);
        this.f7553f = c0282d;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [d2.h, k2.q] */
    @Override // p133k2.InterfaceC1533q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC2252e interfaceC2252e = (InterfaceC2252e) obj;
        Object[] objArr = (Object[]) obj2;
        InterfaceC1170d interfaceC1170d = (InterfaceC1170d) obj3;
        switch (this.f7549b) {
            case 0:
                C2259l c2259l = new C2259l(interfaceC1170d, (C0282D) this.f7553f);
                c2259l.f7551d = interfaceC2252e;
                c2259l.f7552e = objArr;
                return c2259l.invokeSuspend(C0914j.f3069a);
            default:
                C2259l c2259l2 = new C2259l((InterfaceC1533q) this.f7553f, interfaceC1170d);
                c2259l2.f7551d = interfaceC2252e;
                c2259l2.f7552e = objArr;
                return c2259l2.invokeSuspend(C0914j.f3069a);
        }
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [d2.h, k2.q] */
    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        InterfaceC2252e interfaceC2252e;
        InterfaceC2252e interfaceC2252e2;
        switch (this.f7549b) {
            case 0:
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                int i = this.f7550c;
                if (i == 0) {
                    AbstractC0730a.m1569P(obj);
                    interfaceC2252e = this.f7551d;
                    Object[] objArr = this.f7552e;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    Object obj4 = objArr[2];
                    Object obj5 = objArr[3];
                    this.f7551d = interfaceC2252e;
                    this.f7550c = 1;
                    switch (((C0282D) this.f7553f).f1011b) {
                        case 0:
                            boolean booleanValue = ((Boolean) obj3).booleanValue();
                            boolean booleanValue2 = ((Boolean) obj4).booleanValue();
                            boolean booleanValue3 = ((Boolean) obj5).booleanValue();
                            C0282D c0282d = new C0282D(5, this, 0);
                            c0282d.f1015f = (C0058o) obj2;
                            c0282d.f1012c = booleanValue;
                            c0282d.f1013d = booleanValue2;
                            c0282d.f1014e = booleanValue3;
                            obj = c0282d.invokeSuspend(C0914j.f3069a);
                            break;
                        default:
                            boolean booleanValue4 = ((Boolean) obj2).booleanValue();
                            boolean booleanValue5 = ((Boolean) obj3).booleanValue();
                            boolean booleanValue6 = ((Boolean) obj5).booleanValue();
                            C0282D c0282d2 = new C0282D(5, this, 1);
                            c0282d2.f1012c = booleanValue4;
                            c0282d2.f1013d = booleanValue5;
                            c0282d2.f1015f = (ConversationState) obj4;
                            c0282d2.f1014e = booleanValue6;
                            obj = c0282d2.invokeSuspend(C0914j.f3069a);
                            break;
                    }
                    if (obj == enumC1187a) {
                        return enumC1187a;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC0730a.m1569P(obj);
                        return C0914j.f3069a;
                    }
                    interfaceC2252e = this.f7551d;
                    AbstractC0730a.m1569P(obj);
                }
                this.f7551d = null;
                this.f7550c = 2;
                if (interfaceC2252e.mo698a(obj, this) == enumC1187a) {
                    return enumC1187a;
                }
                return C0914j.f3069a;
            default:
                EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
                int i3 = this.f7550c;
                if (i3 == 0) {
                    AbstractC0730a.m1569P(obj);
                    interfaceC2252e2 = this.f7551d;
                    Object[] objArr2 = this.f7552e;
                    Object obj6 = objArr2[0];
                    Object obj7 = objArr2[1];
                    this.f7551d = interfaceC2252e2;
                    this.f7550c = 1;
                    obj = this.f7553f.invoke(obj6, obj7, this);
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
                    interfaceC2252e2 = this.f7551d;
                    AbstractC0730a.m1569P(obj);
                }
                this.f7551d = null;
                this.f7550c = 2;
                if (interfaceC2252e2.mo698a(obj, this) == enumC1187a2) {
                    return enumC1187a2;
                }
                return C0914j.f3069a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2259l(InterfaceC1533q interfaceC1533q, InterfaceC1170d interfaceC1170d) {
        super(3, interfaceC1170d);
        this.f7553f = (AbstractC1384h) interfaceC1533q;
    }
}
