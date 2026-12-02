package p159r1;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;

/* renamed from: r1.o */
/* loaded from: classes.dex */
public final class C1989o extends AbstractC1991q {

    /* renamed from: b */
    public final /* synthetic */ Method f6697b;

    public C1989o(Method method) {
        this.f6697b = method;
    }

    @Override // p159r1.AbstractC1991q
    /* renamed from: a */
    public final boolean mo4225a(Object obj, AccessibleObject accessibleObject) {
        try {
            return ((Boolean) this.f6697b.invoke(accessibleObject, obj)).booleanValue();
        } catch (Exception e) {
            throw new RuntimeException("Failed invoking canAccess", e);
        }
    }
}
