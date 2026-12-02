package p182x2;

import kotlin.jvm.internal.AbstractC1548j;
import p099b2.InterfaceC1173g;
import p099b2.InterfaceC1174h;
import p133k2.InterfaceC1532p;
import p167t2.C2139g0;
import p167t2.C2162s;
import p167t2.InterfaceC2123X;
import p167t2.InterfaceC2144j;
import p186y2.C2370t;

/* renamed from: x2.z */
/* loaded from: classes.dex */
public final class C2325z extends AbstractC1548j implements InterfaceC1532p {

    /* renamed from: b */
    public final /* synthetic */ C2322w f7753b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2325z(C2322w c2322w) {
        super(2);
        this.f7753b = c2322w;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        int intValue = ((Number) obj).intValue();
        InterfaceC1173g interfaceC1173g = (InterfaceC1173g) obj2;
        InterfaceC1174h key = interfaceC1173g.getKey();
        InterfaceC1173g interfaceC1173g2 = this.f7753b.f7747c.get(key);
        if (key != C2162s.f7083c) {
            return Integer.valueOf(interfaceC1173g != interfaceC1173g2 ? Integer.MIN_VALUE : intValue + 1);
        }
        InterfaceC2123X interfaceC2123X = (InterfaceC2123X) interfaceC1173g2;
        InterfaceC2123X interfaceC2123X2 = (InterfaceC2123X) interfaceC1173g;
        while (true) {
            if (interfaceC2123X2 != null) {
                if (interfaceC2123X2 == interfaceC2123X || !(interfaceC2123X2 instanceof C2370t)) {
                    break;
                }
                InterfaceC2144j interfaceC2144j = (InterfaceC2144j) C2139g0.f7054c.get((C2139g0) interfaceC2123X2);
                interfaceC2123X2 = interfaceC2144j != null ? interfaceC2144j.getParent() : null;
            } else {
                interfaceC2123X2 = null;
                break;
            }
        }
        if (interfaceC2123X2 == interfaceC2123X) {
            if (interfaceC2123X != null) {
                intValue++;
            }
            return Integer.valueOf(intValue);
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC2123X2 + ", expected child of " + interfaceC2123X + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }
}
