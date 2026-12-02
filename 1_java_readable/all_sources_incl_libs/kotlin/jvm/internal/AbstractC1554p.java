package kotlin.jvm.internal;

import p129j2.C1512a;
import p156q2.InterfaceC1957b;
import p156q2.InterfaceC1967l;

/* renamed from: kotlin.jvm.internal.p */
/* loaded from: classes.dex */
public abstract class AbstractC1554p extends AbstractC1540b implements InterfaceC1967l {
    private final boolean syntheticJavaProperty;

    public AbstractC1554p(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.syntheticJavaProperty = false;
    }

    @Override // kotlin.jvm.internal.AbstractC1540b
    public InterfaceC1957b compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1554p) {
            AbstractC1554p abstractC1554p = (AbstractC1554p) obj;
            return getOwner().equals(abstractC1554p.getOwner()) && getName().equals(abstractC1554p.getName()) && getSignature().equals(abstractC1554p.getSignature()) && AbstractC1547i.m3501a(getBoundReceiver(), abstractC1554p.getBoundReceiver());
        }
        if (obj instanceof InterfaceC1967l) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // p156q2.InterfaceC1967l
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // p156q2.InterfaceC1967l
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        InterfaceC1957b compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // kotlin.jvm.internal.AbstractC1540b
    public InterfaceC1967l getReflected() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        InterfaceC1957b compute = compute();
        if (compute != this) {
            return (InterfaceC1967l) compute;
        }
        throw new C1512a("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }
}
