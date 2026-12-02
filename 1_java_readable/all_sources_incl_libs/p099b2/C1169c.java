package p099b2;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.io.Serializable;
import kotlin.jvm.internal.AbstractC1547i;
import p133k2.InterfaceC1532p;

/* renamed from: b2.c */
/* loaded from: classes.dex */
public final class C1169c implements InterfaceC1175i, Serializable {

    /* renamed from: b */
    public final InterfaceC1175i f4004b;

    /* renamed from: c */
    public final InterfaceC1173g f4005c;

    public C1169c(InterfaceC1173g interfaceC1173g, InterfaceC1175i interfaceC1175i) {
        AbstractC1547i.m3505e("left", interfaceC1175i);
        AbstractC1547i.m3505e("element", interfaceC1173g);
        this.f4004b = interfaceC1175i;
        this.f4005c = interfaceC1173g;
    }

    public final boolean equals(Object obj) {
        boolean z2;
        if (this != obj) {
            if (!(obj instanceof C1169c)) {
                return false;
            }
            C1169c c1169c = (C1169c) obj;
            c1169c.getClass();
            int i = 2;
            C1169c c1169c2 = c1169c;
            int i3 = 2;
            while (true) {
                InterfaceC1175i interfaceC1175i = c1169c2.f4004b;
                c1169c2 = interfaceC1175i instanceof C1169c ? (C1169c) interfaceC1175i : null;
                if (c1169c2 == null) {
                    break;
                }
                i3++;
            }
            C1169c c1169c3 = this;
            while (true) {
                InterfaceC1175i interfaceC1175i2 = c1169c3.f4004b;
                c1169c3 = interfaceC1175i2 instanceof C1169c ? (C1169c) interfaceC1175i2 : null;
                if (c1169c3 == null) {
                    break;
                }
                i++;
            }
            if (i3 != i) {
                return false;
            }
            C1169c c1169c4 = this;
            while (true) {
                InterfaceC1173g interfaceC1173g = c1169c4.f4005c;
                if (!AbstractC1547i.m3501a(c1169c.get(interfaceC1173g.getKey()), interfaceC1173g)) {
                    z2 = false;
                    break;
                }
                InterfaceC1175i interfaceC1175i3 = c1169c4.f4004b;
                if (!(interfaceC1175i3 instanceof C1169c)) {
                    AbstractC1547i.m3503c("null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element", interfaceC1175i3);
                    InterfaceC1173g interfaceC1173g2 = (InterfaceC1173g) interfaceC1175i3;
                    z2 = AbstractC1547i.m3501a(c1169c.get(interfaceC1173g2.getKey()), interfaceC1173g2);
                    break;
                }
                c1169c4 = (C1169c) interfaceC1175i3;
            }
            if (!z2) {
                return false;
            }
        }
        return true;
    }

    @Override // p099b2.InterfaceC1175i
    public final Object fold(Object obj, InterfaceC1532p interfaceC1532p) {
        return interfaceC1532p.invoke(this.f4004b.fold(obj, interfaceC1532p), this.f4005c);
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1173g get(InterfaceC1174h interfaceC1174h) {
        AbstractC1547i.m3505e("key", interfaceC1174h);
        C1169c c1169c = this;
        while (true) {
            InterfaceC1173g interfaceC1173g = c1169c.f4005c.get(interfaceC1174h);
            if (interfaceC1173g != null) {
                return interfaceC1173g;
            }
            InterfaceC1175i interfaceC1175i = c1169c.f4004b;
            if (!(interfaceC1175i instanceof C1169c)) {
                return interfaceC1175i.get(interfaceC1174h);
            }
            c1169c = (C1169c) interfaceC1175i;
        }
    }

    public final int hashCode() {
        return this.f4005c.hashCode() + this.f4004b.hashCode();
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1175i minusKey(InterfaceC1174h interfaceC1174h) {
        AbstractC1547i.m3505e("key", interfaceC1174h);
        InterfaceC1173g interfaceC1173g = this.f4005c;
        InterfaceC1173g interfaceC1173g2 = interfaceC1173g.get(interfaceC1174h);
        InterfaceC1175i interfaceC1175i = this.f4004b;
        if (interfaceC1173g2 != null) {
            return interfaceC1175i;
        }
        InterfaceC1175i minusKey = interfaceC1175i.minusKey(interfaceC1174h);
        return minusKey == interfaceC1175i ? this : minusKey == C1176j.f4007b ? interfaceC1173g : new C1169c(interfaceC1173g, minusKey);
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1175i plus(InterfaceC1175i interfaceC1175i) {
        AbstractC1547i.m3505e("context", interfaceC1175i);
        return interfaceC1175i == C1176j.f4007b ? this : (InterfaceC1175i) interfaceC1175i.fold(this, C1168b.f4002d);
    }

    public final String toString() {
        return "[" + ((String) fold(GeminiConstants.RELEASE_API_KEY, C1168b.f4001c)) + ']';
    }
}
