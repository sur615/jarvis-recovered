package p141n;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.room.RoomSQLiteQuery;
import com.sun.jna.win32.DLLCallback;
import java.lang.reflect.InvocationTargetException;
import p028H.AbstractC0272h;
import p028H.InterfaceC0271g;

/* renamed from: n.l0 */
/* loaded from: classes.dex */
public abstract class AbstractC1843l0 {

    /* renamed from: a */
    public static final int[] f6384a = {R.attr.state_checked};

    /* renamed from: b */
    public static final int[] f6385b = new int[0];

    /* renamed from: c */
    public static final Rect f6386c = new Rect();

    /* renamed from: a */
    public static void m4101a(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || i >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f6384a);
        } else {
            drawable.setState(f6385b);
        }
        drawable.setState(state);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static Rect m4102b(Drawable drawable) {
        int i;
        int i3;
        int i4;
        int i5;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            Insets m4100a = AbstractC1841k0.m4100a(drawable);
            i = m4100a.left;
            i3 = m4100a.top;
            i4 = m4100a.right;
            i5 = m4100a.bottom;
            return new Rect(i, i3, i4, i5);
        }
        boolean z2 = drawable instanceof InterfaceC0271g;
        Object obj = drawable;
        if (z2) {
            ((AbstractC0272h) ((InterfaceC0271g) drawable)).getClass();
            obj = null;
        }
        if (i6 >= 29) {
            boolean z3 = AbstractC1839j0.f6355a;
        } else if (AbstractC1839j0.f6355a) {
            try {
                Object invoke = AbstractC1839j0.f6356b.invoke(obj, null);
                if (invoke != null) {
                    return new Rect(AbstractC1839j0.f6357c.getInt(invoke), AbstractC1839j0.f6358d.getInt(invoke), AbstractC1839j0.f6359e.getInt(invoke), AbstractC1839j0.f6360f.getInt(invoke));
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return f6386c;
    }

    /* renamed from: c */
    public static PorterDuff.Mode m4103c(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                return PorterDuff.Mode.SCREEN;
            case DLLCallback.DLL_FPTRS /* 16 */:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
