package p134l;

import android.view.MenuItem;
import java.lang.reflect.Method;

/* renamed from: l.f */
/* loaded from: classes.dex */
public final class MenuItemOnMenuItemClickListenerC1567f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: c */
    public static final Class[] f5554c = {MenuItem.class};

    /* renamed from: a */
    public Object f5555a;

    /* renamed from: b */
    public Method f5556b;

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        Method method = this.f5556b;
        try {
            Class<?> returnType = method.getReturnType();
            Class<?> cls = Boolean.TYPE;
            Object obj = this.f5555a;
            if (returnType == cls) {
                return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
            }
            method.invoke(obj, menuItem);
            return true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
