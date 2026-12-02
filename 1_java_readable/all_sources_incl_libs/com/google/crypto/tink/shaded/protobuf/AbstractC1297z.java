package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p010C1.AbstractC0087a;
import p102c1.AbstractC1184d;

/* renamed from: com.google.crypto.tink.shaded.protobuf.z */
/* loaded from: classes.dex */
public abstract class AbstractC1297z extends AbstractC1251a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC1297z> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected C1268i0 unknownFields;

    public AbstractC1297z() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = C1268i0.f4518f;
    }

    /* renamed from: g */
    public static void m2989g(AbstractC1297z abstractC1297z) {
        if (!m2992o(abstractC1297z, true)) {
            throw new C1231F(new C1266h0().getMessage());
        }
    }

    /* renamed from: l */
    public static AbstractC1297z m2990l(Class cls) {
        AbstractC1297z abstractC1297z = defaultInstanceMap.get(cls);
        if (abstractC1297z == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC1297z = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (abstractC1297z == null) {
            abstractC1297z = ((AbstractC1297z) AbstractC1286r0.m2955b(cls)).mo2721a();
            if (abstractC1297z == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, abstractC1297z);
        }
        return abstractC1297z;
    }

    /* renamed from: n */
    public static Object m2991n(Method method, AbstractC1251a abstractC1251a, Object... objArr) {
        try {
            return method.invoke(abstractC1251a, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* renamed from: o */
    public static final boolean m2992o(AbstractC1297z abstractC1297z, boolean z2) {
        byte byteValue = ((Byte) abstractC1297z.mo2999k(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        C1256c0 c1256c0 = C1256c0.f4494c;
        c1256c0.getClass();
        boolean mo2755b = c1256c0.m2785a(abstractC1297z.getClass()).mo2755b(abstractC1297z);
        if (z2) {
            abstractC1297z.mo2999k(2);
        }
        return mo2755b;
    }

    /* renamed from: t */
    public static AbstractC1297z m2993t(AbstractC1297z abstractC1297z, AbstractC1269j abstractC1269j, C1285r c1285r) {
        C1267i c1267i = (C1267i) abstractC1269j;
        C1271k m2516h = AbstractC1184d.m2516h(c1267i.f4517e, c1267i.mo2841k(), c1267i.size(), true);
        AbstractC1297z m2994u = m2994u(abstractC1297z, m2516h, c1285r);
        m2516h.mo2522b(0);
        m2989g(m2994u);
        return m2994u;
    }

    /* renamed from: u */
    public static AbstractC1297z m2994u(AbstractC1297z abstractC1297z, AbstractC1184d abstractC1184d, C1285r c1285r) {
        AbstractC1297z m3004s = abstractC1297z.m3004s();
        try {
            C1256c0 c1256c0 = C1256c0.f4494c;
            c1256c0.getClass();
            InterfaceC1262f0 m2785a = c1256c0.m2785a(m3004s.getClass());
            C1275m c1275m = (C1275m) abstractC1184d.f4020b;
            if (c1275m == null) {
                c1275m = new C1275m(abstractC1184d);
            }
            m2785a.mo2756c(m3004s, c1275m, c1285r);
            m2785a.mo2763j(m3004s);
            return m3004s;
        } catch (C1231F e) {
            if (e.f4446b) {
                throw new C1231F(e.getMessage(), e);
            }
            throw e;
        } catch (C1266h0 e3) {
            throw new C1231F(e3.getMessage());
        } catch (IOException e4) {
            if (e4.getCause() instanceof C1231F) {
                throw ((C1231F) e4.getCause());
            }
            throw new C1231F(e4.getMessage(), e4);
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof C1231F) {
                throw ((C1231F) e5.getCause());
            }
            throw e5;
        }
    }

    /* renamed from: v */
    public static void m2995v(Class cls, AbstractC1297z abstractC1297z) {
        abstractC1297z.m3002q();
        defaultInstanceMap.put(cls, abstractC1297z);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1251a
    /* renamed from: b */
    public final int mo2777b(InterfaceC1262f0 interfaceC1262f0) {
        int mo2754a;
        int mo2754a2;
        if (m3001p()) {
            if (interfaceC1262f0 == null) {
                C1256c0 c1256c0 = C1256c0.f4494c;
                c1256c0.getClass();
                mo2754a2 = c1256c0.m2785a(getClass()).mo2754a(this);
            } else {
                mo2754a2 = interfaceC1262f0.mo2754a(this);
            }
            if (mo2754a2 >= 0) {
                return mo2754a2;
            }
            throw new IllegalStateException(AbstractC0087a.m237j(mo2754a2, "serialized size must be non-negative, was "));
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (interfaceC1262f0 == null) {
            C1256c0 c1256c02 = C1256c0.f4494c;
            c1256c02.getClass();
            mo2754a = c1256c02.m2785a(getClass()).mo2754a(this);
        } else {
            mo2754a = interfaceC1262f0.mo2754a(this);
        }
        m3005w(mo2754a);
        return mo2754a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1256c0 c1256c0 = C1256c0.f4494c;
        c1256c0.getClass();
        return c1256c0.m2785a(getClass()).mo2758e(this, (AbstractC1297z) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1251a
    /* renamed from: f */
    public final void mo2781f(C1277n c1277n) {
        C1256c0 c1256c0 = C1256c0.f4494c;
        c1256c0.getClass();
        InterfaceC1262f0 m2785a = c1256c0.m2785a(getClass());
        C1240O c1240o = c1277n.f4551a;
        if (c1240o == null) {
            c1240o = new C1240O(c1277n);
        }
        m2785a.mo2760g(this, c1240o);
    }

    /* renamed from: h */
    public final void m2996h() {
        this.memoizedHashCode = 0;
    }

    public final int hashCode() {
        if (m3001p()) {
            C1256c0 c1256c0 = C1256c0.f4494c;
            c1256c0.getClass();
            return c1256c0.m2785a(getClass()).mo2762i(this);
        }
        if (this.memoizedHashCode == 0) {
            C1256c0 c1256c02 = C1256c0.f4494c;
            c1256c02.getClass();
            this.memoizedHashCode = c1256c02.m2785a(getClass()).mo2762i(this);
        }
        return this.memoizedHashCode;
    }

    /* renamed from: i */
    public final void m2997i() {
        m3005w(Integer.MAX_VALUE);
    }

    /* renamed from: j */
    public final AbstractC1295x m2998j() {
        return (AbstractC1295x) mo2999k(5);
    }

    /* renamed from: k */
    public abstract Object mo2999k(int i);

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1245U
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final AbstractC1297z mo2721a() {
        return (AbstractC1297z) mo2999k(6);
    }

    /* renamed from: p */
    public final boolean m3001p() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    /* renamed from: q */
    public final void m3002q() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1251a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public final AbstractC1295x mo2779d() {
        return (AbstractC1295x) mo2999k(5);
    }

    /* renamed from: s */
    public final AbstractC1297z m3004s() {
        return (AbstractC1297z) mo2999k(4);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = AbstractC1246V.f4469a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        AbstractC1246V.m2724c(this, sb, 0);
        return sb.toString();
    }

    /* renamed from: w */
    public final void m3005w(int i) {
        if (i < 0) {
            throw new IllegalStateException(AbstractC0087a.m237j(i, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    /* renamed from: x */
    public final AbstractC1295x m3006x() {
        AbstractC1295x abstractC1295x = (AbstractC1295x) mo2999k(5);
        if (!abstractC1295x.f4578b.equals(this)) {
            abstractC1295x.m2988e();
            AbstractC1295x.m2984f(abstractC1295x.f4579c, this);
        }
        return abstractC1295x;
    }
}
