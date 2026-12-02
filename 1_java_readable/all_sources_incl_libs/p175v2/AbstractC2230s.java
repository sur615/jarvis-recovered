package p175v2;

import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC1561w;
import p007B2.C0073g;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p103c2.EnumC1187a;
import p108d2.AbstractC1377a;
import p108d2.AbstractC1379c;
import p133k2.InterfaceC1517a;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.C2138g;
import p167t2.C2150m;
import p167t2.C2162s;
import p184y0.AbstractC2338l;
import p186y2.C2370t;

/* renamed from: v2.s */
/* loaded from: classes.dex */
public abstract class AbstractC2230s {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4645a(InterfaceC2232u interfaceC2232u, InterfaceC1517a interfaceC1517a, AbstractC1379c abstractC1379c) {
        C2229r c2229r;
        int i;
        try {
            if (abstractC1379c instanceof C2229r) {
                c2229r = (C2229r) abstractC1379c;
                int i3 = c2229r.f7326d;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c2229r.f7326d = i3 - Integer.MIN_VALUE;
                    Object obj = c2229r.f7325c;
                    EnumC1187a enumC1187a = EnumC1187a.f4024b;
                    i = c2229r.f7326d;
                    if (i != 0) {
                        AbstractC0730a.m1569P(obj);
                        if (c2229r.getContext().get(C2162s.f7083c) != interfaceC2232u) {
                            throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                        }
                        c2229r.f7324b = interfaceC1517a;
                        c2229r.f7326d = 1;
                        C2138g c2138g = new C2138g(1, AbstractC0407d.m864S(c2229r));
                        c2138g.m4457r();
                        ((C2231t) interfaceC2232u).m4648U(new C0073g(3, c2138g));
                        if (c2138g.m4456q() == enumC1187a) {
                            return enumC1187a;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC1517a = c2229r.f7324b;
                        AbstractC0730a.m1569P(obj);
                    }
                    interfaceC1517a.invoke();
                    return C0914j.f3069a;
                }
            }
            if (i != 0) {
            }
            interfaceC1517a.invoke();
            return C0914j.f3069a;
        } catch (Throwable th) {
            interfaceC1517a.invoke();
            throw th;
        }
        c2229r = new C2229r(abstractC1379c);
        Object obj2 = c2229r.f7325c;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c2229r.f7326d;
    }

    /* renamed from: b */
    public static InvocationHandler m4646b() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = AbstractC2338l.m4885b();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException(e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException(e4);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    /* renamed from: c */
    public static final Object m4647c(C2370t c2370t, C2370t c2370t2, InterfaceC1532p interfaceC1532p) {
        Object c2150m;
        Object m4473H;
        try {
            if (interfaceC1532p instanceof AbstractC1377a) {
                AbstractC1561w.m3513a(2, interfaceC1532p);
                c2150m = interfaceC1532p.invoke(c2370t2, c2370t);
            } else {
                c2150m = AbstractC0407d.m891t0(interfaceC1532p, c2370t2, c2370t);
            }
        } catch (Throwable th) {
            c2150m = new C2150m(th, false);
        }
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        if (c2150m == enumC1187a || (m4473H = c2370t.m4473H(c2150m)) == AbstractC2168v.f7096e) {
            return enumC1187a;
        }
        if (m4473H instanceof C2150m) {
            throw ((C2150m) m4473H).f7066a;
        }
        return AbstractC2168v.m4520w(m4473H);
    }
}
