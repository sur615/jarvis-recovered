package p186y2;

import kotlin.jvm.internal.AbstractC1547i;
import p099b2.InterfaceC1174h;

/* renamed from: y2.z */
/* loaded from: classes.dex */
public final class C2376z implements InterfaceC1174h {

    /* renamed from: b */
    public final ThreadLocal f7831b;

    public C2376z(ThreadLocal threadLocal) {
        this.f7831b = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2376z) && AbstractC1547i.m3501a(this.f7831b, ((C2376z) obj).f7831b);
    }

    public final int hashCode() {
        return this.f7831b.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f7831b + ')';
    }
}
