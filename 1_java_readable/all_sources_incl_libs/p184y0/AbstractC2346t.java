package p184y0;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import p070S2.AbstractC0730a;
import p135l0.C1606d;
import p175v2.AbstractC2230s;

/* renamed from: y0.t */
/* loaded from: classes.dex */
public abstract class AbstractC2346t {

    /* renamed from: a */
    public static final InterfaceC2347u f7769a;

    static {
        InterfaceC2347u c2340n;
        try {
            c2340n = new C1606d(15, (WebViewProviderFactoryBoundaryInterface) AbstractC0730a.m1579f(WebViewProviderFactoryBoundaryInterface.class, AbstractC2230s.m4646b()));
        } catch (ClassNotFoundException unused) {
            c2340n = new C2340n();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
        f7769a = c2340n;
    }
}
