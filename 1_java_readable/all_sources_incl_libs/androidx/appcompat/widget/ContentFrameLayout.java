package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import p055P.C0529Y;
import p120h.C1439r;
import p120h.LayoutInflaterFactory2C1409B;
import p138m.MenuC1668m;
import p141n.C1820c1;
import p141n.C1830g;
import p141n.C1840k;
import p141n.InterfaceC1831g0;
import p141n.InterfaceC1834h0;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: b */
    public TypedValue f3370b;

    /* renamed from: c */
    public TypedValue f3371c;

    /* renamed from: d */
    public TypedValue f3372d;

    /* renamed from: e */
    public TypedValue f3373e;

    /* renamed from: f */
    public TypedValue f3374f;

    /* renamed from: g */
    public TypedValue f3375g;

    /* renamed from: h */
    public final Rect f3376h;

    /* renamed from: i */
    public InterfaceC1831g0 f3377i;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f3376h = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f3374f == null) {
            this.f3374f = new TypedValue();
        }
        return this.f3374f;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f3375g == null) {
            this.f3375g = new TypedValue();
        }
        return this.f3375g;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f3372d == null) {
            this.f3372d = new TypedValue();
        }
        return this.f3372d;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f3373e == null) {
            this.f3373e = new TypedValue();
        }
        return this.f3373e;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f3370b == null) {
            this.f3370b = new TypedValue();
        }
        return this.f3370b;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f3371c == null) {
            this.f3371c = new TypedValue();
        }
        return this.f3371c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC1831g0 interfaceC1831g0 = this.f3377i;
        if (interfaceC1831g0 != null) {
            interfaceC1831g0.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C1840k c1840k;
        super.onDetachedFromWindow();
        InterfaceC1831g0 interfaceC1831g0 = this.f3377i;
        if (interfaceC1831g0 != null) {
            LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = ((C1439r) interfaceC1831g0).f5350c;
            InterfaceC1834h0 interfaceC1834h0 = layoutInflaterFactory2C1409B.f5205s;
            if (interfaceC1834h0 != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC1834h0;
                actionBarOverlayLayout.m2112k();
                ActionMenuView actionMenuView = ((C1820c1) actionBarOverlayLayout.f3334f).f6314a.f3444b;
                if (actionMenuView != null && (c1840k = actionMenuView.f3360u) != null) {
                    c1840k.m4097e();
                    C1830g c1830g = c1840k.f6380u;
                    if (c1830g != null && c1830g.m3776b()) {
                        c1830g.f6118i.dismiss();
                    }
                }
            }
            if (layoutInflaterFactory2C1409B.f5210x != null) {
                layoutInflaterFactory2C1409B.f5199m.getDecorView().removeCallbacks(layoutInflaterFactory2C1409B.f5211y);
                if (layoutInflaterFactory2C1409B.f5210x.isShowing()) {
                    try {
                        layoutInflaterFactory2C1409B.f5210x.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                layoutInflaterFactory2C1409B.f5210x = null;
            }
            C0529Y c0529y = layoutInflaterFactory2C1409B.f5212z;
            if (c0529y != null) {
                c0529y.m1240b();
            }
            MenuC1668m menuC1668m = layoutInflaterFactory2C1409B.m3349y(0).f5151h;
            if (menuC1668m != null) {
                menuC1668m.m3755c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i3) {
        int i4;
        boolean z2;
        int i5;
        int measuredWidth;
        TypedValue typedValue;
        int i6;
        int i7;
        float fraction;
        int i8;
        int i9;
        float fraction2;
        int i10;
        int i11;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z3 = true;
        boolean z4 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i3);
        Rect rect = this.f3376h;
        if (mode == Integer.MIN_VALUE) {
            TypedValue typedValue2 = z4 ? this.f3373e : this.f3372d;
            if (typedValue2 != null && (i10 = typedValue2.type) != 0) {
                if (i10 == 5) {
                    fraction3 = typedValue2.getDimension(displayMetrics);
                } else if (i10 == 6) {
                    int i12 = displayMetrics.widthPixels;
                    fraction3 = typedValue2.getFraction(i12, i12);
                } else {
                    i11 = 0;
                    if (i11 > 0) {
                        i4 = View.MeasureSpec.makeMeasureSpec(Math.min(i11 - (rect.left + rect.right), View.MeasureSpec.getSize(i)), 1073741824);
                        z2 = true;
                        if (mode2 == Integer.MIN_VALUE) {
                            TypedValue typedValue3 = z4 ? this.f3374f : this.f3375g;
                            if (typedValue3 != null && (i8 = typedValue3.type) != 0) {
                                if (i8 == 5) {
                                    fraction2 = typedValue3.getDimension(displayMetrics);
                                } else if (i8 == 6) {
                                    int i13 = displayMetrics.heightPixels;
                                    fraction2 = typedValue3.getFraction(i13, i13);
                                } else {
                                    i9 = 0;
                                    if (i9 > 0) {
                                        i5 = View.MeasureSpec.makeMeasureSpec(Math.min(i9 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i3)), 1073741824);
                                        super.onMeasure(i4, i5);
                                        measuredWidth = getMeasuredWidth();
                                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                                        if (!z2 && mode == Integer.MIN_VALUE) {
                                            typedValue = !z4 ? this.f3371c : this.f3370b;
                                            if (typedValue != null && (i6 = typedValue.type) != 0) {
                                                if (i6 != 5) {
                                                    fraction = typedValue.getDimension(displayMetrics);
                                                } else if (i6 == 6) {
                                                    int i14 = displayMetrics.widthPixels;
                                                    fraction = typedValue.getFraction(i14, i14);
                                                } else {
                                                    i7 = 0;
                                                    if (i7 > 0) {
                                                        i7 -= rect.left + rect.right;
                                                    }
                                                    if (measuredWidth < i7) {
                                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                                                        if (z3) {
                                                            return;
                                                        }
                                                        super.onMeasure(makeMeasureSpec, i5);
                                                        return;
                                                    }
                                                }
                                                i7 = (int) fraction;
                                                if (i7 > 0) {
                                                }
                                                if (measuredWidth < i7) {
                                                }
                                            }
                                        }
                                        z3 = false;
                                        if (z3) {
                                        }
                                    }
                                }
                                i9 = (int) fraction2;
                                if (i9 > 0) {
                                }
                            }
                        }
                        i5 = i3;
                        super.onMeasure(i4, i5);
                        measuredWidth = getMeasuredWidth();
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                        if (!z2) {
                            if (!z4) {
                            }
                            if (typedValue != null) {
                                if (i6 != 5) {
                                }
                                i7 = (int) fraction;
                                if (i7 > 0) {
                                }
                                if (measuredWidth < i7) {
                                }
                            }
                        }
                        z3 = false;
                        if (z3) {
                        }
                    }
                }
                i11 = (int) fraction3;
                if (i11 > 0) {
                }
            }
        }
        i4 = i;
        z2 = false;
        if (mode2 == Integer.MIN_VALUE) {
        }
        i5 = i3;
        super.onMeasure(i4, i5);
        measuredWidth = getMeasuredWidth();
        int makeMeasureSpec22 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (!z2) {
        }
        z3 = false;
        if (z3) {
        }
    }

    public void setAttachListener(InterfaceC1831g0 interfaceC1831g0) {
        this.f3377i = interfaceC1831g0;
    }
}
