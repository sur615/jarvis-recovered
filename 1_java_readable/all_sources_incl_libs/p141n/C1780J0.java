package p141n;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import p135l0.C1606d;
import p138m.C1670o;
import p138m.MenuC1668m;

/* renamed from: n.J0 */
/* loaded from: classes.dex */
public final class C1780J0 extends C1770E0 implements InterfaceC1772F0 {

    /* renamed from: E */
    public static final Method f6226E;

    /* renamed from: D */
    public C1606d f6227D;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f6226E = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // p141n.InterfaceC1772F0
    /* renamed from: g */
    public final void mo3642g(MenuC1668m menuC1668m, C1670o c1670o) {
        C1606d c1606d = this.f6227D;
        if (c1606d != null) {
            c1606d.mo3642g(menuC1668m, c1670o);
        }
    }

    @Override // p141n.InterfaceC1772F0
    /* renamed from: l */
    public final void mo3644l(MenuC1668m menuC1668m, C1670o c1670o) {
        C1606d c1606d = this.f6227D;
        if (c1606d != null) {
            c1606d.mo3644l(menuC1668m, c1670o);
        }
    }

    @Override // p141n.C1770E0
    /* renamed from: q */
    public final C1855r0 mo4013q(Context context, boolean z2) {
        C1778I0 c1778i0 = new C1778I0(context, z2);
        c1778i0.setHoverListener(this);
        return c1778i0;
    }
}
