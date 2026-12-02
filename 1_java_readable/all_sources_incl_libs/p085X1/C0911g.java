package p085X1;

import java.io.Serializable;
import kotlin.jvm.internal.AbstractC1547i;
import p133k2.InterfaceC1517a;

/* renamed from: X1.g */
/* loaded from: classes.dex */
public final class C0911g implements InterfaceC0907c, Serializable {

    /* renamed from: b */
    public InterfaceC1517a f3062b;

    /* renamed from: c */
    public volatile Object f3063c = C0913i.f3068a;

    /* renamed from: d */
    public final Object f3064d = this;

    public C0911g(InterfaceC1517a interfaceC1517a) {
        this.f3062b = interfaceC1517a;
    }

    @Override // p085X1.InterfaceC0907c
    public final Object getValue() {
        Object obj;
        Object obj2 = this.f3063c;
        C0913i c0913i = C0913i.f3068a;
        if (obj2 != c0913i) {
            return obj2;
        }
        synchronized (this.f3064d) {
            obj = this.f3063c;
            if (obj == c0913i) {
                InterfaceC1517a interfaceC1517a = this.f3062b;
                AbstractC1547i.m3502b(interfaceC1517a);
                obj = interfaceC1517a.invoke();
                this.f3063c = obj;
                this.f3062b = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.f3063c != C0913i.f3068a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
