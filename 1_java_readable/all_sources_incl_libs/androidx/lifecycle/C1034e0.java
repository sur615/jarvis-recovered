package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC1547i;
import p075U0.C0752e;
import p117g0.C1402c;

/* renamed from: androidx.lifecycle.e0 */
/* loaded from: classes.dex */
public final class C1034e0 extends C1038g0 {

    /* renamed from: c */
    public static C1034e0 f3648c;

    /* renamed from: d */
    public static final C0752e f3649d = new C0752e();

    /* renamed from: b */
    public final Application f3650b;

    public C1034e0(Application application) {
        this.f3650b = application;
    }

    @Override // androidx.lifecycle.C1038g0, androidx.lifecycle.InterfaceC1036f0
    /* renamed from: a */
    public final AbstractC1032d0 mo2222a(Class cls) {
        Application application = this.f3650b;
        if (application != null) {
            return m2231d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.C1038g0, androidx.lifecycle.InterfaceC1036f0
    /* renamed from: b */
    public final AbstractC1032d0 mo2210b(Class cls, C1402c c1402c) {
        if (this.f3650b != null) {
            return mo2222a(cls);
        }
        Application application = (Application) ((LinkedHashMap) c1402c.f5130a).get(f3649d);
        if (application != null) {
            return m2231d(cls, application);
        }
        if (AbstractC1025a.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return super.mo2222a(cls);
    }

    /* renamed from: d */
    public final AbstractC1032d0 m2231d(Class cls, Application application) {
        if (!AbstractC1025a.class.isAssignableFrom(cls)) {
            return super.mo2222a(cls);
        }
        try {
            AbstractC1032d0 abstractC1032d0 = (AbstractC1032d0) cls.getConstructor(Application.class).newInstance(application);
            AbstractC1547i.m3504d("{\n                try {\n…          }\n            }", abstractC1032d0);
            return abstractC1032d0;
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Cannot create an instance of " + cls, e);
        } catch (InstantiationException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        } catch (InvocationTargetException e5) {
            throw new RuntimeException("Cannot create an instance of " + cls, e5);
        }
    }
}
