package p141n;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.jarvis.assistant.R;
import p084X0.C0897s;
import p138m.ViewTreeObserverOnGlobalLayoutListenerC1659d;

/* renamed from: n.L */
/* loaded from: classes.dex */
public final class C1783L extends C1770E0 implements InterfaceC1787N {

    /* renamed from: D */
    public CharSequence f6230D;

    /* renamed from: E */
    public C1779J f6231E;

    /* renamed from: F */
    public final Rect f6232F;

    /* renamed from: G */
    public int f6233G;

    /* renamed from: H */
    public final /* synthetic */ C1789O f6234H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1783L(C1789O c1789o, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.f6234H = c1789o;
        this.f6232F = new Rect();
        this.f6197p = c1789o;
        this.f6207z = true;
        this.f6182A.setFocusable(true);
        this.f6198q = new C0897s(1, this);
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: d */
    public final void mo4024d(int i, int i3) {
        ViewTreeObserver viewTreeObserver;
        C1870z c1870z = this.f6182A;
        boolean isShowing = c1870z.isShowing();
        m4032s();
        this.f6182A.setInputMethodMode(2);
        mo3718e();
        C1855r0 c1855r0 = this.f6185d;
        c1855r0.setChoiceMode(1);
        c1855r0.setTextDirection(i);
        c1855r0.setTextAlignment(i3);
        C1789O c1789o = this.f6234H;
        int selectedItemPosition = c1789o.getSelectedItemPosition();
        C1855r0 c1855r02 = this.f6185d;
        if (c1870z.isShowing() && c1855r02 != null) {
            c1855r02.setListSelectionHidden(false);
            c1855r02.setSelection(selectedItemPosition);
            if (c1855r02.getChoiceMode() != 0) {
                c1855r02.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = c1789o.getViewTreeObserver()) == null) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC1659d viewTreeObserverOnGlobalLayoutListenerC1659d = new ViewTreeObserverOnGlobalLayoutListenerC1659d(3, this);
        viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1659d);
        this.f6182A.setOnDismissListener(new C1781K(this, viewTreeObserverOnGlobalLayoutListenerC1659d));
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: i */
    public final CharSequence mo4027i() {
        return this.f6230D;
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: k */
    public final void mo4028k(CharSequence charSequence) {
        this.f6230D = charSequence;
    }

    @Override // p141n.C1770E0, p141n.InterfaceC1787N
    /* renamed from: o */
    public final void mo4012o(ListAdapter listAdapter) {
        super.mo4012o(listAdapter);
        this.f6231E = (C1779J) listAdapter;
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: p */
    public final void mo4031p(int i) {
        this.f6233G = i;
    }

    /* renamed from: s */
    public final void m4032s() {
        int i;
        C1870z c1870z = this.f6182A;
        Drawable background = c1870z.getBackground();
        C1789O c1789o = this.f6234H;
        if (background != null) {
            background.getPadding(c1789o.f6260i);
            boolean z2 = AbstractC1835h1.f6349a;
            int layoutDirection = c1789o.getLayoutDirection();
            Rect rect = c1789o.f6260i;
            i = layoutDirection == 1 ? rect.right : -rect.left;
        } else {
            Rect rect2 = c1789o.f6260i;
            rect2.right = 0;
            rect2.left = 0;
            i = 0;
        }
        int paddingLeft = c1789o.getPaddingLeft();
        int paddingRight = c1789o.getPaddingRight();
        int width = c1789o.getWidth();
        int i3 = c1789o.f6259h;
        if (i3 == -2) {
            int m4041a = c1789o.m4041a(this.f6231E, c1870z.getBackground());
            int i4 = c1789o.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = c1789o.f6260i;
            int i5 = (i4 - rect3.left) - rect3.right;
            if (m4041a > i5) {
                m4041a = i5;
            }
            m4014r(Math.max(m4041a, (width - paddingLeft) - paddingRight));
        } else if (i3 == -1) {
            m4014r((width - paddingLeft) - paddingRight);
        } else {
            m4014r(i3);
        }
        boolean z3 = AbstractC1835h1.f6349a;
        this.f6188g = c1789o.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f6187f) - this.f6233G) + i : paddingLeft + this.f6233G + i;
    }
}
