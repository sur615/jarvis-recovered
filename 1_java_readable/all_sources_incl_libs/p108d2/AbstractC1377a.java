package p108d2;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC1547i;
import p044L2.C0448i;
import p070S2.AbstractC0730a;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;

/* renamed from: d2.a */
/* loaded from: classes.dex */
public abstract class AbstractC1377a implements InterfaceC1170d, InterfaceC1380d, Serializable {
    private final InterfaceC1170d completion;

    public AbstractC1377a(InterfaceC1170d interfaceC1170d) {
        this.completion = interfaceC1170d;
    }

    public InterfaceC1170d create(InterfaceC1170d interfaceC1170d) {
        AbstractC1547i.m3505e("completion", interfaceC1170d);
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // p108d2.InterfaceC1380d
    public InterfaceC1380d getCallerFrame() {
        InterfaceC1170d interfaceC1170d = this.completion;
        if (interfaceC1170d instanceof InterfaceC1380d) {
            return (InterfaceC1380d) interfaceC1170d;
        }
        return null;
    }

    public final InterfaceC1170d getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        InterfaceC1381e interfaceC1381e = (InterfaceC1381e) getClass().getAnnotation(InterfaceC1381e.class);
        String str2 = null;
        if (interfaceC1381e == null) {
            return null;
        }
        int m3300v = interfaceC1381e.m3300v();
        if (m3300v > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + m3300v + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i = -1;
        }
        int i3 = i >= 0 ? interfaceC1381e.m3298l()[i] : -1;
        C0448i c0448i = AbstractC1382f.f5079b;
        C0448i c0448i2 = AbstractC1382f.f5078a;
        if (c0448i == null) {
            try {
                C0448i c0448i3 = new C0448i(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                AbstractC1382f.f5079b = c0448i3;
                c0448i = c0448i3;
            } catch (Exception unused2) {
                AbstractC1382f.f5079b = c0448i2;
                c0448i = c0448i2;
            }
        }
        if (c0448i != c0448i2) {
            Method method = c0448i.f1695a;
            Object invoke = method != null ? method.invoke(getClass(), null) : null;
            if (invoke != null) {
                Method method2 = c0448i.f1696b;
                Object invoke2 = method2 != null ? method2.invoke(invoke, null) : null;
                if (invoke2 != null) {
                    Method method3 = c0448i.f1697c;
                    Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
                    if (invoke3 instanceof String) {
                        str2 = (String) invoke3;
                    }
                }
            }
        }
        if (str2 == null) {
            str = interfaceC1381e.m3296c();
        } else {
            str = str2 + '/' + interfaceC1381e.m3296c();
        }
        return new StackTraceElement(str, interfaceC1381e.m3299m(), interfaceC1381e.m3297f(), i3);
    }

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    @Override // p099b2.InterfaceC1170d
    public final void resumeWith(Object obj) {
        InterfaceC1170d interfaceC1170d = this;
        while (true) {
            AbstractC1377a abstractC1377a = (AbstractC1377a) interfaceC1170d;
            InterfaceC1170d interfaceC1170d2 = abstractC1377a.completion;
            AbstractC1547i.m3502b(interfaceC1170d2);
            try {
                obj = abstractC1377a.invokeSuspend(obj);
                if (obj == EnumC1187a.f4024b) {
                    return;
                }
            } catch (Throwable th) {
                obj = AbstractC0730a.m1591s(th);
            }
            abstractC1377a.releaseIntercepted();
            if (!(interfaceC1170d2 instanceof AbstractC1377a)) {
                interfaceC1170d2.resumeWith(obj);
                return;
            }
            interfaceC1170d = interfaceC1170d2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
