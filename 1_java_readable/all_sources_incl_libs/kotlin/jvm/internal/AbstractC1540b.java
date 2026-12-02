package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import p156q2.EnumC1969n;
import p156q2.InterfaceC1957b;
import p156q2.InterfaceC1959d;
import p156q2.InterfaceC1968m;

/* renamed from: kotlin.jvm.internal.b */
/* loaded from: classes.dex */
public abstract class AbstractC1540b implements InterfaceC1957b, Serializable {
    public static final Object NO_RECEIVER = C1539a.f5526b;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient InterfaceC1957b reflected;
    private final String signature;

    public AbstractC1540b(Object obj, Class cls, String str, String str2, boolean z2) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z2;
    }

    @Override // p156q2.InterfaceC1957b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // p156q2.InterfaceC1957b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public InterfaceC1957b compute() {
        InterfaceC1957b interfaceC1957b = this.reflected;
        if (interfaceC1957b != null) {
            return interfaceC1957b;
        }
        InterfaceC1957b computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public abstract InterfaceC1957b computeReflected();

    @Override // p156q2.InterfaceC1956a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public InterfaceC1959d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return AbstractC1559u.m3511a(cls);
        }
        AbstractC1559u.f5537a.getClass();
        return new C1551m(cls);
    }

    @Override // p156q2.InterfaceC1957b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract InterfaceC1957b getReflected();

    @Override // p156q2.InterfaceC1957b
    public InterfaceC1968m getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // p156q2.InterfaceC1957b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // p156q2.InterfaceC1957b
    public EnumC1969n getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // p156q2.InterfaceC1957b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // p156q2.InterfaceC1957b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // p156q2.InterfaceC1957b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // p156q2.InterfaceC1957b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
