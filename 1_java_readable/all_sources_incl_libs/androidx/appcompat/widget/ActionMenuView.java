package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import p127j0.C1501d;
import p135l0.C1606d;
import p138m.C1670o;
import p138m.InterfaceC1651A;
import p138m.InterfaceC1667l;
import p138m.MenuC1668m;
import p141n.AbstractC1835h1;
import p141n.AbstractC1865w0;
import p141n.C1803V0;
import p141n.C1830g;
import p141n.C1838j;
import p141n.C1840k;
import p141n.C1844m;
import p141n.C1863v0;
import p141n.InterfaceC1842l;
import p141n.InterfaceC1846n;

/* loaded from: classes.dex */
public class ActionMenuView extends AbstractC1865w0 implements InterfaceC1667l, InterfaceC1651A {

    /* renamed from: A */
    public InterfaceC1846n f3355A;

    /* renamed from: q */
    public MenuC1668m f3356q;

    /* renamed from: r */
    public Context f3357r;

    /* renamed from: s */
    public int f3358s;

    /* renamed from: t */
    public boolean f3359t;

    /* renamed from: u */
    public C1840k f3360u;

    /* renamed from: v */
    public C1803V0 f3361v;

    /* renamed from: w */
    public boolean f3362w;

    /* renamed from: x */
    public int f3363x;

    /* renamed from: y */
    public final int f3364y;

    /* renamed from: z */
    public final int f3365z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f3 = context.getResources().getDisplayMetrics().density;
        this.f3364y = (int) (56.0f * f3);
        this.f3365z = (int) (f3 * 4.0f);
        this.f3357r = context;
        this.f3358s = 0;
    }

    /* renamed from: j */
    public static C1844m m2114j() {
        C1844m c1844m = new C1844m(-2, -2);
        c1844m.f6387a = false;
        ((LinearLayout.LayoutParams) c1844m).gravity = 16;
        return c1844m;
    }

    /* renamed from: k */
    public static C1844m m2115k(ViewGroup.LayoutParams layoutParams) {
        C1844m c1844m;
        if (layoutParams == null) {
            return m2114j();
        }
        if (layoutParams instanceof C1844m) {
            C1844m c1844m2 = (C1844m) layoutParams;
            c1844m = new C1844m(c1844m2);
            c1844m.f6387a = c1844m2.f6387a;
        } else {
            c1844m = new C1844m(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c1844m).gravity <= 0) {
            ((LinearLayout.LayoutParams) c1844m).gravity = 16;
        }
        return c1844m;
    }

    @Override // p138m.InterfaceC1651A
    /* renamed from: a */
    public final void mo2097a(MenuC1668m menuC1668m) {
        this.f3356q = menuC1668m;
    }

    @Override // p138m.InterfaceC1667l
    /* renamed from: c */
    public final boolean mo2098c(C1670o c1670o) {
        return this.f3356q.m3761q(c1670o, null, 0);
    }

    @Override // p141n.AbstractC1865w0, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1844m;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // p141n.AbstractC1865w0
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ C1863v0 generateDefaultLayoutParams() {
        return m2114j();
    }

    @Override // p141n.AbstractC1865w0
    /* renamed from: g */
    public final C1863v0 generateLayoutParams(AttributeSet attributeSet) {
        return new C1844m(getContext(), attributeSet);
    }

    @Override // p141n.AbstractC1865w0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m2114j();
    }

    @Override // p141n.AbstractC1865w0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m2115k(layoutParams);
    }

    public Menu getMenu() {
        if (this.f3356q == null) {
            Context context = getContext();
            MenuC1668m menuC1668m = new MenuC1668m(context);
            this.f3356q = menuC1668m;
            menuC1668m.f6046e = new C1606d(5, this);
            C1840k c1840k = new C1840k(context);
            this.f3360u = c1840k;
            c1840k.f6372m = true;
            c1840k.f6373n = true;
            c1840k.f6365f = new C1501d(3);
            this.f3356q.m3754b(c1840k, this.f3357r);
            C1840k c1840k2 = this.f3360u;
            c1840k2.f6368i = this;
            this.f3356q = c1840k2.f6363d;
        }
        return this.f3356q;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C1840k c1840k = this.f3360u;
        C1838j c1838j = c1840k.f6369j;
        if (c1838j != null) {
            return c1838j.getDrawable();
        }
        if (c1840k.f6371l) {
            return c1840k.f6370k;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f3358s;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // p141n.AbstractC1865w0
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ C1863v0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m2115k(layoutParams);
    }

    /* renamed from: l */
    public final boolean m2119l(int i) {
        boolean z2 = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof InterfaceC1842l)) {
            z2 = ((InterfaceC1842l) childAt).mo2092a();
        }
        return (i <= 0 || !(childAt2 instanceof InterfaceC1842l)) ? z2 : z2 | ((InterfaceC1842l) childAt2).mo2094c();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C1840k c1840k = this.f3360u;
        if (c1840k != null) {
            c1840k.mo3723h();
            if (this.f3360u.m4098j()) {
                this.f3360u.m4097e();
                this.f3360u.m4099l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1840k c1840k = this.f3360u;
        if (c1840k != null) {
            c1840k.m4097e();
            C1830g c1830g = c1840k.f6380u;
            if (c1830g == null || !c1830g.m3776b()) {
                return;
            }
            c1830g.f6118i.dismiss();
        }
    }

    @Override // p141n.AbstractC1865w0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        int width;
        int i6;
        if (!this.f3362w) {
            super.onLayout(z2, i, i3, i4, i5);
            return;
        }
        int childCount = getChildCount();
        int i7 = (i5 - i3) / 2;
        int dividerWidth = getDividerWidth();
        int i8 = i4 - i;
        int paddingRight = (i8 - getPaddingRight()) - getPaddingLeft();
        boolean z3 = AbstractC1835h1.f6349a;
        boolean z4 = getLayoutDirection() == 1;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C1844m c1844m = (C1844m) childAt.getLayoutParams();
                if (c1844m.f6387a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m2119l(i11)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z4) {
                        i6 = getPaddingLeft() + ((LinearLayout.LayoutParams) c1844m).leftMargin;
                        width = i6 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c1844m).rightMargin;
                        i6 = width - measuredWidth;
                    }
                    int i12 = i7 - (measuredHeight / 2);
                    childAt.layout(i6, i12, width, measuredHeight + i12);
                    paddingRight -= measuredWidth;
                    i9 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c1844m).leftMargin) + ((LinearLayout.LayoutParams) c1844m).rightMargin;
                    m2119l(i11);
                    i10++;
                }
            }
        }
        if (childCount == 1 && i9 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i13 = (i8 / 2) - (measuredWidth2 / 2);
            int i14 = i7 - (measuredHeight2 / 2);
            childAt2.layout(i13, i14, measuredWidth2 + i13, measuredHeight2 + i14);
            return;
        }
        int i15 = i10 - (i9 ^ 1);
        int max = Math.max(0, i15 > 0 ? paddingRight / i15 : 0);
        if (z4) {
            int width2 = getWidth() - getPaddingRight();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt3 = getChildAt(i16);
                C1844m c1844m2 = (C1844m) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c1844m2.f6387a) {
                    int i17 = width2 - ((LinearLayout.LayoutParams) c1844m2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i18 = i7 - (measuredHeight3 / 2);
                    childAt3.layout(i17 - measuredWidth3, i18, i17, measuredHeight3 + i18);
                    width2 = i17 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c1844m2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt4 = getChildAt(i19);
            C1844m c1844m3 = (C1844m) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c1844m3.f6387a) {
                int i20 = paddingLeft + ((LinearLayout.LayoutParams) c1844m3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i21 = i7 - (measuredHeight4 / 2);
                childAt4.layout(i20, i21, i20 + measuredWidth4, measuredHeight4 + i21);
                paddingLeft = measuredWidth4 + ((LinearLayout.LayoutParams) c1844m3).rightMargin + max + i20;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v36 */
    @Override // p141n.AbstractC1865w0, android.view.View
    public final void onMeasure(int i, int i3) {
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        int i6;
        int i7;
        int i8;
        ?? r4;
        int i9;
        int i10;
        int i11;
        MenuC1668m menuC1668m;
        boolean z4 = this.f3362w;
        boolean z5 = View.MeasureSpec.getMode(i) == 1073741824;
        this.f3362w = z5;
        if (z4 != z5) {
            this.f3363x = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.f3362w && (menuC1668m = this.f3356q) != null && size != this.f3363x) {
            this.f3363x = size;
            menuC1668m.m3760p(true);
        }
        int childCount = getChildCount();
        if (!this.f3362w || childCount <= 0) {
            for (int i12 = 0; i12 < childCount; i12++) {
                C1844m c1844m = (C1844m) getChildAt(i12).getLayoutParams();
                ((LinearLayout.LayoutParams) c1844m).rightMargin = 0;
                ((LinearLayout.LayoutParams) c1844m).leftMargin = 0;
            }
            super.onMeasure(i, i3);
            return;
        }
        int mode = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i3);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, paddingBottom, -2);
        int i13 = size2 - paddingRight;
        int i14 = this.f3364y;
        int i15 = i13 / i14;
        int i16 = i13 % i14;
        if (i15 == 0) {
            setMeasuredDimension(i13, 0);
            return;
        }
        int i17 = (i16 / i15) + i14;
        int childCount2 = getChildCount();
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        boolean z6 = false;
        int i22 = 0;
        long j = 0;
        while (true) {
            i4 = this.f3365z;
            if (i21 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i21);
            int i23 = size3;
            int i24 = i13;
            if (childAt.getVisibility() == 8) {
                i9 = mode;
                i10 = paddingBottom;
            } else {
                boolean z7 = childAt instanceof ActionMenuItemView;
                int i25 = i19 + 1;
                if (z7) {
                    childAt.setPadding(i4, 0, i4, 0);
                }
                C1844m c1844m2 = (C1844m) childAt.getLayoutParams();
                c1844m2.f6392f = false;
                c1844m2.f6389c = 0;
                c1844m2.f6388b = 0;
                c1844m2.f6390d = false;
                ((LinearLayout.LayoutParams) c1844m2).leftMargin = 0;
                ((LinearLayout.LayoutParams) c1844m2).rightMargin = 0;
                c1844m2.f6391e = z7 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i26 = c1844m2.f6387a ? 1 : i15;
                C1844m c1844m3 = (C1844m) childAt.getLayoutParams();
                i9 = mode;
                i10 = paddingBottom;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z7 ? (ActionMenuItemView) childAt : null;
                boolean z8 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                if (i26 <= 0 || (z8 && i26 < 2)) {
                    i11 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i26 * i17, Integer.MIN_VALUE), makeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i11 = measuredWidth / i17;
                    if (measuredWidth % i17 != 0) {
                        i11++;
                    }
                    if (z8 && i11 < 2) {
                        i11 = 2;
                    }
                }
                c1844m3.f6390d = !c1844m3.f6387a && z8;
                c1844m3.f6388b = i11;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i11 * i17, 1073741824), makeMeasureSpec);
                i20 = Math.max(i20, i11);
                if (c1844m2.f6390d) {
                    i22++;
                }
                if (c1844m2.f6387a) {
                    z6 = true;
                }
                i15 -= i11;
                i18 = Math.max(i18, childAt.getMeasuredHeight());
                if (i11 == 1) {
                    j |= 1 << i21;
                }
                i19 = i25;
            }
            i21++;
            size3 = i23;
            i13 = i24;
            paddingBottom = i10;
            mode = i9;
        }
        int i27 = mode;
        int i28 = i13;
        int i29 = size3;
        boolean z9 = z6 && i19 == 2;
        boolean z10 = false;
        while (i22 > 0 && i15 > 0) {
            int i30 = Integer.MAX_VALUE;
            int i31 = 0;
            int i32 = 0;
            long j3 = 0;
            while (i32 < childCount2) {
                C1844m c1844m4 = (C1844m) getChildAt(i32).getLayoutParams();
                boolean z11 = z10;
                if (c1844m4.f6390d) {
                    int i33 = c1844m4.f6388b;
                    if (i33 < i30) {
                        j3 = 1 << i32;
                        i30 = i33;
                        i31 = 1;
                    } else if (i33 == i30) {
                        j3 |= 1 << i32;
                        i31++;
                    }
                }
                i32++;
                z10 = z11;
            }
            z2 = z10;
            j |= j3;
            if (i31 > i15) {
                break;
            }
            int i34 = i30 + 1;
            int i35 = 0;
            while (i35 < childCount2) {
                View childAt2 = getChildAt(i35);
                C1844m c1844m5 = (C1844m) childAt2.getLayoutParams();
                int i36 = i18;
                int i37 = childMeasureSpec;
                int i38 = childCount2;
                long j4 = 1 << i35;
                if ((j3 & j4) != 0) {
                    if (z9 && c1844m5.f6391e) {
                        r4 = 1;
                        r4 = 1;
                        if (i15 == 1) {
                            childAt2.setPadding(i4 + i17, 0, i4, 0);
                        }
                    } else {
                        r4 = 1;
                    }
                    c1844m5.f6388b += r4;
                    c1844m5.f6392f = r4;
                    i15--;
                } else if (c1844m5.f6388b == i34) {
                    j |= j4;
                }
                i35++;
                childMeasureSpec = i37;
                i18 = i36;
                childCount2 = i38;
            }
            z10 = true;
        }
        z2 = z10;
        int i39 = i18;
        int i40 = childMeasureSpec;
        int i41 = childCount2;
        boolean z12 = !z6 && i19 == 1;
        if (i15 <= 0 || j == 0 || (i15 >= i19 - 1 && !z12 && i20 <= 1)) {
            i5 = i41;
            z3 = z2;
        } else {
            float bitCount = Long.bitCount(j);
            if (!z12) {
                if ((j & 1) != 0 && !((C1844m) getChildAt(0).getLayoutParams()).f6391e) {
                    bitCount -= 0.5f;
                }
                int i42 = i41 - 1;
                if ((j & (1 << i42)) != 0 && !((C1844m) getChildAt(i42).getLayoutParams()).f6391e) {
                    bitCount -= 0.5f;
                }
            }
            int i43 = bitCount > 0.0f ? (int) ((i15 * i17) / bitCount) : 0;
            boolean z13 = z2;
            i5 = i41;
            for (int i44 = 0; i44 < i5; i44++) {
                if ((j & (1 << i44)) != 0) {
                    View childAt3 = getChildAt(i44);
                    C1844m c1844m6 = (C1844m) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c1844m6.f6389c = i43;
                        c1844m6.f6392f = true;
                        if (i44 == 0 && !c1844m6.f6391e) {
                            ((LinearLayout.LayoutParams) c1844m6).leftMargin = (-i43) / 2;
                        }
                        z13 = true;
                    } else {
                        if (c1844m6.f6387a) {
                            c1844m6.f6389c = i43;
                            c1844m6.f6392f = true;
                            ((LinearLayout.LayoutParams) c1844m6).rightMargin = (-i43) / 2;
                            z13 = true;
                        } else {
                            if (i44 != 0) {
                                ((LinearLayout.LayoutParams) c1844m6).leftMargin = i43 / 2;
                            }
                            if (i44 != i5 - 1) {
                                ((LinearLayout.LayoutParams) c1844m6).rightMargin = i43 / 2;
                            }
                        }
                    }
                }
            }
            z3 = z13;
        }
        if (z3) {
            int i45 = 0;
            while (i45 < i5) {
                View childAt4 = getChildAt(i45);
                C1844m c1844m7 = (C1844m) childAt4.getLayoutParams();
                if (c1844m7.f6392f) {
                    i8 = i40;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c1844m7.f6388b * i17) + c1844m7.f6389c, 1073741824), i8);
                } else {
                    i8 = i40;
                }
                i45++;
                i40 = i8;
            }
        }
        if (i27 != 1073741824) {
            i7 = i28;
            i6 = i39;
        } else {
            i6 = i29;
            i7 = i28;
        }
        setMeasuredDimension(i7, i6);
    }

    public void setExpandedActionViewsExclusive(boolean z2) {
        this.f3360u.f6377r = z2;
    }

    public void setOnMenuItemClickListener(InterfaceC1846n interfaceC1846n) {
        this.f3355A = interfaceC1846n;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C1840k c1840k = this.f3360u;
        C1838j c1838j = c1840k.f6369j;
        if (c1838j != null) {
            c1838j.setImageDrawable(drawable);
        } else {
            c1840k.f6371l = true;
            c1840k.f6370k = drawable;
        }
    }

    public void setOverflowReserved(boolean z2) {
        this.f3359t = z2;
    }

    public void setPopupTheme(int i) {
        if (this.f3358s != i) {
            this.f3358s = i;
            if (i == 0) {
                this.f3357r = getContext();
            } else {
                this.f3357r = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(C1840k c1840k) {
        this.f3360u = c1840k;
        c1840k.f6368i = this;
        this.f3356q = c1840k.f6363d;
    }

    @Override // p141n.AbstractC1865w0, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1844m(getContext(), attributeSet);
    }
}
