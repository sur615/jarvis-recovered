package p042L0;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.Window;
import com.jarvis.assistant.R;
import java.util.WeakHashMap;
import p016E.AbstractC0172b;
import p017E0.C0178e;
import p043L1.C0431b;
import p052O0.AbstractC0496k;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p075U0.C0748a;
import p075U0.C0754g;
import p090Z0.AbstractC0969a;
import p092a.AbstractC0979a;
import p120h.C1423b;
import p120h.DialogInterfaceC1427f;
import p134l.C1564c;
import p188z0.AbstractC2397a;

/* renamed from: L0.b */
/* loaded from: classes.dex */
public final class C0429b extends C0178e {

    /* renamed from: d */
    public final C0754g f1503d;

    /* renamed from: e */
    public final Rect f1504e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0429b(Context context) {
        super(r8, r1 == null ? 0 : r1.data);
        TypedValue m2025L = AbstractC0979a.m2025L(context, R.attr.materialAlertDialogTheme);
        int i = m2025L == null ? 0 : m2025L.data;
        Context m1987a = AbstractC0969a.m1987a(context, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        m1987a = i != 0 ? new C1564c(m1987a, i) : m1987a;
        TypedValue m2025L2 = AbstractC0979a.m2025L(context, R.attr.materialAlertDialogTheme);
        ContextThemeWrapper contextThemeWrapper = ((C1423b) this.f654c).f5270a;
        Resources.Theme theme = contextThemeWrapper.getTheme();
        int[] iArr = AbstractC2397a.f8079j;
        AbstractC0496k.m1115a(contextThemeWrapper, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        AbstractC0496k.m1116b(contextThemeWrapper, null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents, new int[0]);
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(2, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_start));
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(3, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_top));
        int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(1, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_end));
        int dimensionPixelSize4 = obtainStyledAttributes.getDimensionPixelSize(0, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_bottom));
        obtainStyledAttributes.recycle();
        if (contextThemeWrapper.getResources().getConfiguration().getLayoutDirection() == 1) {
            dimensionPixelSize3 = dimensionPixelSize;
            dimensionPixelSize = dimensionPixelSize3;
        }
        this.f1504e = new Rect(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        TypedValue m2027N = AbstractC0979a.m2027N(contextThemeWrapper, R.attr.colorSurface, C0429b.class.getCanonicalName());
        int i3 = m2027N.resourceId;
        int m393a = i3 != 0 ? AbstractC0172b.m393a(contextThemeWrapper, i3) : m2027N.data;
        TypedArray obtainStyledAttributes2 = contextThemeWrapper.obtainStyledAttributes(null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int color = obtainStyledAttributes2.getColor(4, m393a);
        obtainStyledAttributes2.recycle();
        C0754g c0754g = new C0754g(contextThemeWrapper, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        c0754g.m1643i(contextThemeWrapper);
        c0754g.m1646l(ColorStateList.valueOf(color));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(android.R.attr.dialogCornerRadius, typedValue, true);
            float dimension = typedValue.getDimension(((C1423b) this.f654c).f5270a.getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                C0431b m1656e = c0754g.f2480b.f2463a.m1656e();
                m1656e.f1525e = new C0748a(dimension);
                m1656e.f1526f = new C0748a(dimension);
                m1656e.f1527g = new C0748a(dimension);
                m1656e.f1528h = new C0748a(dimension);
                c0754g.setShapeAppearanceModel(m1656e.m1025a());
            }
        }
        this.f1503d = c0754g;
    }

    @Override // p017E0.C0178e
    /* renamed from: a */
    public final DialogInterfaceC1427f mo421a() {
        DialogInterfaceC1427f mo421a = super.mo421a();
        Window window = mo421a.getWindow();
        View decorView = window.getDecorView();
        C0754g c0754g = this.f1503d;
        if (c0754g != null) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            c0754g.m1645k(AbstractC0510E.m1150i(decorView));
        }
        Rect rect = this.f1504e;
        window.setBackgroundDrawable(new InsetDrawable((Drawable) c0754g, rect.left, rect.top, rect.right, rect.bottom));
        decorView.setOnTouchListener(new ViewOnTouchListenerC0428a(mo421a, rect));
        return mo421a;
    }

    /* renamed from: e */
    public final void m1023e(String str, DialogInterface.OnClickListener onClickListener) {
        C1423b c1423b = (C1423b) this.f654c;
        c1423b.f5276g = str;
        c1423b.f5277h = onClickListener;
    }
}
