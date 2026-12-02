package p173v0;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p161s.C2012b;

/* renamed from: v0.a */
/* loaded from: classes.dex */
public abstract class AbstractC2207a {

    /* renamed from: a */
    public final C2012b f7251a;

    /* renamed from: b */
    public final C2012b f7252b;

    /* renamed from: c */
    public final C2012b f7253c;

    public AbstractC2207a(C2012b c2012b, C2012b c2012b2, C2012b c2012b3) {
        this.f7251a = c2012b;
        this.f7252b = c2012b2;
        this.f7253c = c2012b3;
    }

    /* renamed from: a */
    public abstract C2208b mo4592a();

    /* renamed from: b */
    public final Class m4593b(Class cls) {
        String name = cls.getName();
        C2012b c2012b = this.f7253c;
        Class cls2 = (Class) c2012b.getOrDefault(name, null);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        c2012b.put(cls.getName(), cls3);
        return cls3;
    }

    /* renamed from: c */
    public final Method m4594c(String str) {
        C2012b c2012b = this.f7251a;
        Method method = (Method) c2012b.getOrDefault(str, null);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC2207a.class.getClassLoader()).getDeclaredMethod("read", AbstractC2207a.class);
        c2012b.put(str, declaredMethod);
        return declaredMethod;
    }

    /* renamed from: d */
    public final Method m4595d(Class cls) {
        String name = cls.getName();
        C2012b c2012b = this.f7252b;
        Method method = (Method) c2012b.getOrDefault(name, null);
        if (method != null) {
            return method;
        }
        Class m4593b = m4593b(cls);
        System.currentTimeMillis();
        Method declaredMethod = m4593b.getDeclaredMethod("write", cls, AbstractC2207a.class);
        c2012b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* renamed from: e */
    public abstract boolean mo4596e(int i);

    /* renamed from: f */
    public final Parcelable m4597f(Parcelable parcelable, int i) {
        if (!mo4596e(i)) {
            return parcelable;
        }
        return ((C2208b) this).f7255e.readParcelable(C2208b.class.getClassLoader());
    }

    /* renamed from: g */
    public final InterfaceC2209c m4598g() {
        String readString = ((C2208b) this).f7255e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (InterfaceC2209c) m4594c(readString).invoke(null, mo4592a());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e4);
        } catch (InvocationTargetException e5) {
            if (e5.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e5.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e5);
        }
    }

    /* renamed from: h */
    public abstract void mo4599h(int i);

    /* renamed from: i */
    public final void m4600i(InterfaceC2209c interfaceC2209c) {
        if (interfaceC2209c == null) {
            ((C2208b) this).f7255e.writeString(null);
            return;
        }
        try {
            ((C2208b) this).f7255e.writeString(m4593b(interfaceC2209c.getClass()).getName());
            C2208b mo4592a = mo4592a();
            try {
                m4595d(interfaceC2209c.getClass()).invoke(null, interfaceC2209c, mo4592a);
                int i = mo4592a.f7259i;
                if (i >= 0) {
                    int i3 = mo4592a.f7254d.get(i);
                    Parcel parcel = mo4592a.f7255e;
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i3);
                    parcel.writeInt(dataPosition - i3);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e3);
            } catch (NoSuchMethodException e4) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e4);
            } catch (InvocationTargetException e5) {
                if (!(e5.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e5);
                }
                throw ((RuntimeException) e5.getCause());
            }
        } catch (ClassNotFoundException e6) {
            throw new RuntimeException(interfaceC2209c.getClass().getSimpleName().concat(" does not have a Parcelizer"), e6);
        }
    }
}
