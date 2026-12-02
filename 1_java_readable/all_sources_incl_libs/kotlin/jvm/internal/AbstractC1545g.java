package kotlin.jvm.internal;

import p129j2.C1512a;
import p156q2.InterfaceC1957b;
import p156q2.InterfaceC1960e;

/* renamed from: kotlin.jvm.internal.g */
/* loaded from: classes.dex */
public abstract class AbstractC1545g extends AbstractC1540b implements InterfaceC1544f, InterfaceC1960e {
    private final int arity;
    private final int flags;

    public AbstractC1545g(int i, Object obj, Class cls, String str, String str2, int i3) {
        super(obj, cls, str, str2, (i3 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // kotlin.jvm.internal.AbstractC1540b
    public InterfaceC1957b computeReflected() {
        AbstractC1559u.f5537a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1545g) {
            AbstractC1545g abstractC1545g = (AbstractC1545g) obj;
            return getName().equals(abstractC1545g.getName()) && getSignature().equals(abstractC1545g.getSignature()) && this.flags == abstractC1545g.flags && this.arity == abstractC1545g.arity && AbstractC1547i.m3501a(getBoundReceiver(), abstractC1545g.getBoundReceiver()) && AbstractC1547i.m3501a(getOwner(), abstractC1545g.getOwner());
        }
        if (obj instanceof InterfaceC1960e) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC1544f
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // p156q2.InterfaceC1960e
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // p156q2.InterfaceC1960e
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // p156q2.InterfaceC1960e
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // p156q2.InterfaceC1960e
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.AbstractC1540b, p156q2.InterfaceC1957b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        InterfaceC1957b compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // kotlin.jvm.internal.AbstractC1540b
    public InterfaceC1960e getReflected() {
        InterfaceC1957b compute = compute();
        if (compute != this) {
            return (InterfaceC1960e) compute;
        }
        throw new C1512a("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }
}
