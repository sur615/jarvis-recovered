package p141n;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import p026G1.C0247h;
import p055P.AbstractC0521P;
import p116g.AbstractC1399a;

/* renamed from: n.w0 */
/* loaded from: classes.dex */
public abstract class AbstractC1865w0 extends ViewGroup {

    /* renamed from: b */
    public boolean f6453b;

    /* renamed from: c */
    public int f6454c;

    /* renamed from: d */
    public int f6455d;

    /* renamed from: e */
    public int f6456e;

    /* renamed from: f */
    public int f6457f;

    /* renamed from: g */
    public int f6458g;

    /* renamed from: h */
    public float f6459h;

    /* renamed from: i */
    public boolean f6460i;

    /* renamed from: j */
    public int[] f6461j;

    /* renamed from: k */
    public int[] f6462k;

    /* renamed from: l */
    public Drawable f6463l;

    /* renamed from: m */
    public int f6464m;

    /* renamed from: n */
    public int f6465n;

    /* renamed from: o */
    public int f6466o;

    /* renamed from: p */
    public int f6467p;

    public AbstractC1865w0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f6453b = true;
        this.f6454c = -1;
        this.f6455d = 0;
        this.f6457f = 8388659;
        int[] iArr = AbstractC1399a.f5116n;
        C0247h m589t = C0247h.m589t(context, attributeSet, iArr, 0);
        AbstractC0521P.m1223k(this, context, iArr, attributeSet, (TypedArray) m589t.f886c, 0);
        TypedArray typedArray = (TypedArray) m589t.f886c;
        int i = typedArray.getInt(1, -1);
        if (i >= 0) {
            setOrientation(i);
        }
        int i3 = typedArray.getInt(0, -1);
        if (i3 >= 0) {
            setGravity(i3);
        }
        boolean z2 = typedArray.getBoolean(2, true);
        if (!z2) {
            setBaselineAligned(z2);
        }
        this.f6459h = typedArray.getFloat(4, -1.0f);
        this.f6454c = typedArray.getInt(3, -1);
        this.f6460i = typedArray.getBoolean(7, false);
        setDividerDrawable(m589t.m601l(5));
        this.f6466o = typedArray.getInt(8, 0);
        this.f6467p = typedArray.getDimensionPixelSize(6, 0);
        m589t.m610w();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1863v0;
    }

    /* renamed from: d */
    public final void m4123d(Canvas canvas, int i) {
        this.f6463l.setBounds(getPaddingLeft() + this.f6467p, i, (getWidth() - getPaddingRight()) - this.f6467p, this.f6465n + i);
        this.f6463l.draw(canvas);
    }

    /* renamed from: e */
    public final void m4124e(Canvas canvas, int i) {
        this.f6463l.setBounds(i, getPaddingTop() + this.f6467p, this.f6464m + i, (getHeight() - getPaddingBottom()) - this.f6467p);
        this.f6463l.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C1863v0 generateDefaultLayoutParams() {
        int i = this.f6456e;
        if (i == 0) {
            return new C1863v0(-2, -2);
        }
        if (i == 1) {
            return new C1863v0(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C1863v0 generateLayoutParams(AttributeSet attributeSet) {
        return new C1863v0(getContext(), attributeSet);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.f6454c < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i3 = this.f6454c;
        if (childCount <= i3) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i3);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f6454c == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int i4 = this.f6455d;
        if (this.f6456e == 1 && (i = this.f6457f & 112) != 48) {
            if (i == 16) {
                i4 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f6458g) / 2;
            } else if (i == 80) {
                i4 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f6458g;
            }
        }
        return i4 + ((LinearLayout.LayoutParams) ((C1863v0) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f6454c;
    }

    public Drawable getDividerDrawable() {
        return this.f6463l;
    }

    public int getDividerPadding() {
        return this.f6467p;
    }

    public int getDividerWidth() {
        return this.f6464m;
    }

    public int getGravity() {
        return this.f6457f;
    }

    public int getOrientation() {
        return this.f6456e;
    }

    public int getShowDividers() {
        return this.f6466o;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f6459h;
    }

    @Override // android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C1863v0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1863v0 ? new C1863v0((C1863v0) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C1863v0((ViewGroup.MarginLayoutParams) layoutParams) : new C1863v0(layoutParams);
    }

    /* renamed from: i */
    public final boolean m4125i(int i) {
        if (i == 0) {
            return (this.f6466o & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.f6466o & 4) != 0;
        }
        if ((this.f6466o & 2) == 0) {
            return false;
        }
        for (int i3 = i - 1; i3 >= 0; i3--) {
            if (getChildAt(i3).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i;
        if (this.f6463l == null) {
            return;
        }
        int i3 = 0;
        if (this.f6456e == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i3 < virtualChildCount) {
                View childAt = getChildAt(i3);
                if (childAt != null && childAt.getVisibility() != 8 && m4125i(i3)) {
                    m4123d(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((C1863v0) childAt.getLayoutParams())).topMargin) - this.f6465n);
                }
                i3++;
            }
            if (m4125i(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                m4123d(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.f6465n : childAt2.getBottom() + ((LinearLayout.LayoutParams) ((C1863v0) childAt2.getLayoutParams())).bottomMargin);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean z2 = AbstractC1835h1.f6349a;
        boolean z3 = getLayoutDirection() == 1;
        while (i3 < virtualChildCount2) {
            View childAt3 = getChildAt(i3);
            if (childAt3 != null && childAt3.getVisibility() != 8 && m4125i(i3)) {
                C1863v0 c1863v0 = (C1863v0) childAt3.getLayoutParams();
                m4124e(canvas, z3 ? childAt3.getRight() + ((LinearLayout.LayoutParams) c1863v0).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) c1863v0).leftMargin) - this.f6464m);
            }
            i3++;
        }
        if (m4125i(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                C1863v0 c1863v02 = (C1863v0) childAt4.getLayoutParams();
                if (z3) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) c1863v02).leftMargin;
                    i = this.f6464m;
                    right = left - i;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) c1863v02).rightMargin;
                }
            } else if (z3) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i = this.f6464m;
                right = left - i;
            }
            m4124e(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20 = 8;
        if (this.f6456e == 1) {
            int paddingLeft = getPaddingLeft();
            int i21 = i4 - i;
            int paddingRight = i21 - getPaddingRight();
            int paddingRight2 = (i21 - paddingLeft) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i22 = this.f6457f;
            int i23 = i22 & 112;
            int i24 = 8388615 & i22;
            int paddingTop = i23 != 16 ? i23 != 80 ? getPaddingTop() : ((getPaddingTop() + i5) - i3) - this.f6458g : getPaddingTop() + (((i5 - i3) - this.f6458g) / 2);
            int i25 = 0;
            while (i25 < virtualChildCount) {
                View childAt = getChildAt(i25);
                if (childAt != null && childAt.getVisibility() != i20) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    C1863v0 c1863v0 = (C1863v0) childAt.getLayoutParams();
                    int i26 = ((LinearLayout.LayoutParams) c1863v0).gravity;
                    if (i26 < 0) {
                        i26 = i24;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i26, getLayoutDirection()) & 7;
                    if (absoluteGravity == 1) {
                        i17 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) c1863v0).leftMargin;
                        i18 = ((LinearLayout.LayoutParams) c1863v0).rightMargin;
                    } else if (absoluteGravity != 5) {
                        i19 = ((LinearLayout.LayoutParams) c1863v0).leftMargin + paddingLeft;
                        if (m4125i(i25)) {
                            paddingTop += this.f6465n;
                        }
                        int i27 = paddingTop + ((LinearLayout.LayoutParams) c1863v0).topMargin;
                        childAt.layout(i19, i27, measuredWidth + i19, i27 + measuredHeight);
                        paddingTop = measuredHeight + ((LinearLayout.LayoutParams) c1863v0).bottomMargin + i27;
                    } else {
                        i17 = paddingRight - measuredWidth;
                        i18 = ((LinearLayout.LayoutParams) c1863v0).rightMargin;
                    }
                    i19 = i17 - i18;
                    if (m4125i(i25)) {
                    }
                    int i272 = paddingTop + ((LinearLayout.LayoutParams) c1863v0).topMargin;
                    childAt.layout(i19, i272, measuredWidth + i19, i272 + measuredHeight);
                    paddingTop = measuredHeight + ((LinearLayout.LayoutParams) c1863v0).bottomMargin + i272;
                }
                i25++;
                i20 = 8;
            }
            return;
        }
        boolean z3 = AbstractC1835h1.f6349a;
        boolean z4 = getLayoutDirection() == 1;
        int paddingTop2 = getPaddingTop();
        int i28 = i5 - i3;
        int paddingBottom = i28 - getPaddingBottom();
        int paddingBottom2 = (i28 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i29 = this.f6457f;
        int i30 = 8388615 & i29;
        int i31 = i29 & 112;
        boolean z5 = this.f6453b;
        int[] iArr = this.f6461j;
        int[] iArr2 = this.f6462k;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i30, getLayoutDirection());
        int paddingLeft2 = absoluteGravity2 != 1 ? absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i4) - i) - this.f6458g : getPaddingLeft() + (((i4 - i) - this.f6458g) / 2);
        if (z4) {
            i7 = virtualChildCount2 - 1;
            i6 = -1;
        } else {
            i6 = 1;
            i7 = 0;
        }
        int i32 = 0;
        while (i32 < virtualChildCount2) {
            int i33 = (i6 * i32) + i7;
            View childAt2 = getChildAt(i33);
            if (childAt2 == null) {
                i8 = i7;
                i9 = i6;
                i10 = virtualChildCount2;
                i11 = i31;
                i12 = 1;
            } else {
                i8 = i7;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight2 = childAt2.getMeasuredHeight();
                    C1863v0 c1863v02 = (C1863v0) childAt2.getLayoutParams();
                    i9 = i6;
                    if (z5) {
                        i10 = virtualChildCount2;
                        if (((LinearLayout.LayoutParams) c1863v02).height != -1) {
                            i13 = childAt2.getBaseline();
                            i14 = ((LinearLayout.LayoutParams) c1863v02).gravity;
                            if (i14 < 0) {
                                i14 = i31;
                            }
                            i15 = i14 & 112;
                            i11 = i31;
                            if (i15 != 16) {
                                i16 = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop2) + ((LinearLayout.LayoutParams) c1863v02).topMargin) - ((LinearLayout.LayoutParams) c1863v02).bottomMargin;
                            } else if (i15 == 48) {
                                i16 = ((LinearLayout.LayoutParams) c1863v02).topMargin + paddingTop2;
                                if (i13 != -1) {
                                    i16 = (iArr[1] - i13) + i16;
                                }
                            } else if (i15 != 80) {
                                i16 = paddingTop2;
                            } else {
                                i16 = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) c1863v02).bottomMargin;
                                if (i13 != -1) {
                                    i16 -= iArr2[2] - (childAt2.getMeasuredHeight() - i13);
                                }
                            }
                            if (m4125i(i33)) {
                                paddingLeft2 += this.f6464m;
                            }
                            int i34 = paddingLeft2 + ((LinearLayout.LayoutParams) c1863v02).leftMargin;
                            childAt2.layout(i34, i16, i34 + measuredWidth2, i16 + measuredHeight2);
                            paddingLeft2 = measuredWidth2 + ((LinearLayout.LayoutParams) c1863v02).rightMargin + i34;
                        }
                    } else {
                        i10 = virtualChildCount2;
                    }
                    i13 = -1;
                    i14 = ((LinearLayout.LayoutParams) c1863v02).gravity;
                    if (i14 < 0) {
                    }
                    i15 = i14 & 112;
                    i11 = i31;
                    if (i15 != 16) {
                    }
                    if (m4125i(i33)) {
                    }
                    int i342 = paddingLeft2 + ((LinearLayout.LayoutParams) c1863v02).leftMargin;
                    childAt2.layout(i342, i16, i342 + measuredWidth2, i16 + measuredHeight2);
                    paddingLeft2 = measuredWidth2 + ((LinearLayout.LayoutParams) c1863v02).rightMargin + i342;
                } else {
                    i9 = i6;
                    i10 = virtualChildCount2;
                    i11 = i31;
                }
                i12 = 1;
            }
            i32 += i12;
            i7 = i8;
            i6 = i9;
            virtualChildCount2 = i10;
            i31 = i11;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x02e0, code lost:
    
        if (((android.widget.LinearLayout.LayoutParams) r13).width == (-1)) goto L148;
     */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:352:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x06b4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i3) {
        char c3;
        int i4;
        int max;
        float f3;
        int i5;
        int i6;
        int i7;
        int i8;
        char c4;
        int i9;
        int i10;
        int i11;
        int i12;
        float f4;
        int i13;
        int i14;
        boolean z2;
        int baseline;
        int i15;
        int i16;
        float f5;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z3;
        boolean z4;
        C1863v0 c1863v0;
        boolean z5;
        int i22;
        boolean z6;
        int i23;
        int i24;
        int baseline2;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        boolean z7;
        C1863v0 c1863v02;
        boolean z8;
        int i34;
        boolean z9;
        int max2;
        int i35 = -2;
        int i36 = 1073741824;
        int i37 = 8;
        int i38 = Integer.MIN_VALUE;
        float f6 = 0.0f;
        boolean z10 = true;
        if (this.f6456e == 1) {
            this.f6458g = 0;
            int virtualChildCount = getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i3);
            int i39 = this.f6454c;
            boolean z11 = this.f6460i;
            boolean z12 = true;
            int i40 = 0;
            int i41 = 0;
            int i42 = 0;
            boolean z13 = false;
            int i43 = 0;
            int i44 = 0;
            int i45 = 0;
            boolean z14 = false;
            float f7 = 0.0f;
            while (i40 < virtualChildCount) {
                View childAt = getChildAt(i40);
                if (childAt == null) {
                    this.f6458g = this.f6458g;
                } else if (childAt.getVisibility() != i37) {
                    if (m4125i(i40)) {
                        this.f6458g += this.f6465n;
                    }
                    C1863v0 c1863v03 = (C1863v0) childAt.getLayoutParams();
                    float f8 = ((LinearLayout.LayoutParams) c1863v03).weight;
                    f7 += f8;
                    if (mode2 == i36 && ((LinearLayout.LayoutParams) c1863v03).height == 0 && f8 > f6) {
                        int i46 = this.f6458g;
                        this.f6458g = Math.max(i46, ((LinearLayout.LayoutParams) c1863v03).topMargin + i46 + ((LinearLayout.LayoutParams) c1863v03).bottomMargin);
                        i30 = i39;
                        i31 = mode2;
                        i32 = mode;
                        i33 = virtualChildCount;
                        c1863v02 = c1863v03;
                        z8 = true;
                        z7 = true;
                    } else {
                        if (((LinearLayout.LayoutParams) c1863v03).height != 0 || f8 <= f6) {
                            i29 = i38;
                        } else {
                            ((LinearLayout.LayoutParams) c1863v03).height = i35;
                            i29 = 0;
                        }
                        int i47 = f7 == f6 ? this.f6458g : 0;
                        i30 = i39;
                        i31 = mode2;
                        i32 = mode;
                        i33 = virtualChildCount;
                        z7 = true;
                        c1863v02 = c1863v03;
                        measureChildWithMargins(childAt, i, 0, i3, i47);
                        if (i29 != i38) {
                            ((LinearLayout.LayoutParams) c1863v02).height = i29;
                        }
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i48 = this.f6458g;
                        this.f6458g = Math.max(i48, i48 + measuredHeight + ((LinearLayout.LayoutParams) c1863v02).topMargin + ((LinearLayout.LayoutParams) c1863v02).bottomMargin);
                        int i49 = i43;
                        if (z11) {
                            i43 = Math.max(measuredHeight, i49);
                        }
                        z8 = z13;
                    }
                    if (i30 >= 0 && i30 == i40 + 1) {
                        this.f6455d = this.f6458g;
                    }
                    if (i40 < i30 && ((LinearLayout.LayoutParams) c1863v02).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    i34 = i32;
                    if (i34 == 1073741824 || ((LinearLayout.LayoutParams) c1863v02).width != -1) {
                        z9 = false;
                    } else {
                        z9 = z7;
                        z14 = z9;
                    }
                    int i50 = ((LinearLayout.LayoutParams) c1863v02).leftMargin + ((LinearLayout.LayoutParams) c1863v02).rightMargin;
                    int measuredWidth = childAt.getMeasuredWidth() + i50;
                    max2 = Math.max(i44, measuredWidth);
                    int combineMeasuredStates = View.combineMeasuredStates(i45, childAt.getMeasuredState());
                    boolean z15 = (z12 && ((LinearLayout.LayoutParams) c1863v02).width == -1) ? z7 : false;
                    if (((LinearLayout.LayoutParams) c1863v02).weight > 0.0f) {
                        if (!z9) {
                            i50 = measuredWidth;
                        }
                        i42 = Math.max(i42, i50);
                    } else {
                        int i51 = i42;
                        if (!z9) {
                            i50 = measuredWidth;
                        }
                        i41 = Math.max(i41, i50);
                        i42 = i51;
                    }
                    z13 = z8;
                    i45 = combineMeasuredStates;
                    z12 = z15;
                    i40++;
                    mode = i34;
                    i44 = max2;
                    i39 = i30;
                    z10 = z7;
                    mode2 = i31;
                    virtualChildCount = i33;
                    i35 = -2;
                    i36 = 1073741824;
                    i37 = 8;
                    i38 = Integer.MIN_VALUE;
                    f6 = 0.0f;
                }
                i30 = i39;
                i31 = mode2;
                i34 = mode;
                i33 = virtualChildCount;
                max2 = i44;
                z7 = true;
                i40++;
                mode = i34;
                i44 = max2;
                i39 = i30;
                z10 = z7;
                mode2 = i31;
                virtualChildCount = i33;
                i35 = -2;
                i36 = 1073741824;
                i37 = 8;
                i38 = Integer.MIN_VALUE;
                f6 = 0.0f;
            }
            int i52 = mode2;
            int i53 = mode;
            int i54 = virtualChildCount;
            boolean z16 = z10;
            int i55 = i41;
            int i56 = i42;
            int i57 = i43;
            int i58 = i44;
            int i59 = i45;
            if (this.f6458g > 0 && m4125i(i54)) {
                this.f6458g += this.f6465n;
            }
            int i60 = i52;
            if (z11 && (i60 == Integer.MIN_VALUE || i60 == 0)) {
                this.f6458g = 0;
                for (int i61 = 0; i61 < i54; i61++) {
                    View childAt2 = getChildAt(i61);
                    if (childAt2 == null) {
                        this.f6458g = this.f6458g;
                    } else if (childAt2.getVisibility() != 8) {
                        C1863v0 c1863v04 = (C1863v0) childAt2.getLayoutParams();
                        int i62 = this.f6458g;
                        this.f6458g = Math.max(i62, i62 + i57 + ((LinearLayout.LayoutParams) c1863v04).topMargin + ((LinearLayout.LayoutParams) c1863v04).bottomMargin);
                    }
                }
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop() + this.f6458g;
            this.f6458g = paddingBottom;
            int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i3, 0);
            int i63 = (16777215 & resolveSizeAndState) - this.f6458g;
            if (z13 || (i63 != 0 && f7 > 0.0f)) {
                float f9 = this.f6459h;
                if (f9 > 0.0f) {
                    f7 = f9;
                }
                this.f6458g = 0;
                int i64 = 0;
                while (i64 < i54) {
                    View childAt3 = getChildAt(i64);
                    if (childAt3.getVisibility() == 8) {
                        i26 = i60;
                    } else {
                        C1863v0 c1863v05 = (C1863v0) childAt3.getLayoutParams();
                        float f10 = ((LinearLayout.LayoutParams) c1863v05).weight;
                        if (f10 > 0.0f) {
                            int i65 = (int) ((i63 * f10) / f7);
                            f7 -= f10;
                            int i66 = i63 - i65;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + ((LinearLayout.LayoutParams) c1863v05).leftMargin + ((LinearLayout.LayoutParams) c1863v05).rightMargin, ((LinearLayout.LayoutParams) c1863v05).width);
                            if (((LinearLayout.LayoutParams) c1863v05).height == 0) {
                                i28 = 1073741824;
                                if (i60 == 1073741824) {
                                    if (i65 <= 0) {
                                        i65 = 0;
                                    }
                                    childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i65, 1073741824));
                                    i59 = View.combineMeasuredStates(i59, childAt3.getMeasuredState() & (-256));
                                    i63 = i66;
                                }
                            } else {
                                i28 = 1073741824;
                            }
                            int measuredHeight2 = childAt3.getMeasuredHeight() + i65;
                            if (measuredHeight2 < 0) {
                                measuredHeight2 = 0;
                            }
                            childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight2, i28));
                            i59 = View.combineMeasuredStates(i59, childAt3.getMeasuredState() & (-256));
                            i63 = i66;
                        }
                        int i67 = ((LinearLayout.LayoutParams) c1863v05).leftMargin + ((LinearLayout.LayoutParams) c1863v05).rightMargin;
                        int measuredWidth2 = childAt3.getMeasuredWidth() + i67;
                        int max3 = Math.max(i58, measuredWidth2);
                        if (i53 != 1073741824) {
                            i26 = i60;
                            i27 = -1;
                        } else {
                            i26 = i60;
                            i27 = -1;
                        }
                        i67 = measuredWidth2;
                        i55 = Math.max(i55, i67);
                        boolean z17 = (z12 && ((LinearLayout.LayoutParams) c1863v05).width == i27) ? z16 : false;
                        int i68 = this.f6458g;
                        this.f6458g = Math.max(i68, childAt3.getMeasuredHeight() + i68 + ((LinearLayout.LayoutParams) c1863v05).topMargin + ((LinearLayout.LayoutParams) c1863v05).bottomMargin);
                        z12 = z17;
                        i58 = max3;
                    }
                    i64++;
                    i60 = i26;
                }
                this.f6458g = getPaddingBottom() + getPaddingTop() + this.f6458g;
            } else {
                i55 = Math.max(i55, i56);
                if (z11 && i60 != 1073741824) {
                    for (int i69 = 0; i69 < i54; i69++) {
                        View childAt4 = getChildAt(i69);
                        if (childAt4 != null && childAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((C1863v0) childAt4.getLayoutParams())).weight > 0.0f) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i57, 1073741824));
                        }
                    }
                }
            }
            int i70 = i58;
            if (z12 || i53 == 1073741824) {
                i55 = i70;
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + i55, getSuggestedMinimumWidth()), i, i59), resolveSizeAndState);
            if (z14) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
                for (int i71 = 0; i71 < i54; i71++) {
                    View childAt5 = getChildAt(i71);
                    if (childAt5.getVisibility() != 8) {
                        C1863v0 c1863v06 = (C1863v0) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) c1863v06).width == -1) {
                            int i72 = ((LinearLayout.LayoutParams) c1863v06).height;
                            ((LinearLayout.LayoutParams) c1863v06).height = childAt5.getMeasuredHeight();
                            measureChildWithMargins(childAt5, makeMeasureSpec, 0, i3, 0);
                            ((LinearLayout.LayoutParams) c1863v06).height = i72;
                        }
                    }
                }
                return;
            }
            return;
        }
        this.f6458g = 0;
        int virtualChildCount2 = getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i);
        int mode4 = View.MeasureSpec.getMode(i3);
        if (this.f6461j == null || this.f6462k == null) {
            this.f6461j = new int[4];
            this.f6462k = new int[4];
        }
        int[] iArr = this.f6461j;
        int[] iArr2 = this.f6462k;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z18 = this.f6453b;
        boolean z19 = this.f6460i;
        boolean z20 = mode3 == 1073741824;
        boolean z21 = true;
        int i73 = 0;
        float f11 = 0.0f;
        int i74 = 0;
        int i75 = 0;
        int i76 = 0;
        int i77 = 0;
        int i78 = 0;
        boolean z22 = false;
        boolean z23 = false;
        while (i75 < virtualChildCount2) {
            View childAt6 = getChildAt(i75);
            if (childAt6 == null) {
                this.f6458g = this.f6458g;
                i21 = i75;
                z3 = z19;
                z4 = z18;
            } else {
                int i79 = i73;
                int i80 = i74;
                if (childAt6.getVisibility() == 8) {
                    z4 = z18;
                    i73 = i79;
                    i74 = i80;
                    i21 = i75;
                    z3 = z19;
                } else {
                    if (m4125i(i75)) {
                        this.f6458g += this.f6464m;
                    }
                    C1863v0 c1863v07 = (C1863v0) childAt6.getLayoutParams();
                    float f12 = ((LinearLayout.LayoutParams) c1863v07).weight;
                    float f13 = f11 + f12;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) c1863v07).width == 0 && f12 > 0.0f) {
                        if (z20) {
                            i25 = i75;
                            this.f6458g = ((LinearLayout.LayoutParams) c1863v07).leftMargin + ((LinearLayout.LayoutParams) c1863v07).rightMargin + this.f6458g;
                        } else {
                            i25 = i75;
                            int i81 = this.f6458g;
                            this.f6458g = Math.max(i81, ((LinearLayout.LayoutParams) c1863v07).leftMargin + i81 + ((LinearLayout.LayoutParams) c1863v07).rightMargin);
                        }
                        if (z18) {
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(makeMeasureSpec2, makeMeasureSpec2);
                            c1863v0 = c1863v07;
                            i18 = i79;
                            i19 = i80;
                            i21 = i25;
                            z3 = z19;
                            z4 = z18;
                        } else {
                            c1863v0 = c1863v07;
                            i18 = i79;
                            i19 = i80;
                            i21 = i25;
                            i22 = 1073741824;
                            z3 = z19;
                            z4 = z18;
                            z5 = true;
                            if (mode4 == i22 && ((LinearLayout.LayoutParams) c1863v0).height == -1) {
                                z6 = true;
                                z23 = true;
                            } else {
                                z6 = false;
                            }
                            i23 = ((LinearLayout.LayoutParams) c1863v0).topMargin + ((LinearLayout.LayoutParams) c1863v0).bottomMargin;
                            int measuredHeight3 = childAt6.getMeasuredHeight() + i23;
                            int combineMeasuredStates2 = View.combineMeasuredStates(i76, childAt6.getMeasuredState());
                            if (z4 || (baseline2 = childAt6.getBaseline()) == -1) {
                                i24 = i23;
                            } else {
                                int i82 = ((LinearLayout.LayoutParams) c1863v0).gravity;
                                if (i82 < 0) {
                                    i82 = this.f6457f;
                                }
                                int i83 = (((i82 & 112) >> 4) & (-2)) >> 1;
                                i24 = i23;
                                iArr[i83] = Math.max(iArr[i83], baseline2);
                                iArr2[i83] = Math.max(iArr2[i83], measuredHeight3 - baseline2);
                            }
                            int max4 = Math.max(i19, measuredHeight3);
                            boolean z24 = !z21 && ((LinearLayout.LayoutParams) c1863v0).height == -1;
                            if (((LinearLayout.LayoutParams) c1863v0).weight <= 0.0f) {
                                if (z6) {
                                    measuredHeight3 = i24;
                                }
                                i78 = Math.max(i78, measuredHeight3);
                                i73 = i18;
                            } else {
                                if (z6) {
                                    measuredHeight3 = i24;
                                }
                                i73 = Math.max(i18, measuredHeight3);
                            }
                            i74 = max4;
                            i76 = combineMeasuredStates2;
                            z22 = z5;
                            z21 = z24;
                            f11 = f13;
                        }
                    } else {
                        int i84 = i75;
                        if (((LinearLayout.LayoutParams) c1863v07).width == 0) {
                            f5 = 0.0f;
                            if (f12 > 0.0f) {
                                ((LinearLayout.LayoutParams) c1863v07).width = -2;
                                i17 = 0;
                                i18 = i79;
                                i19 = i80;
                                i20 = i17;
                                i21 = i84;
                                z3 = z19;
                                z4 = z18;
                                measureChildWithMargins(childAt6, i, f13 != f5 ? this.f6458g : 0, i3, 0);
                                if (i20 == Integer.MIN_VALUE) {
                                    c1863v0 = c1863v07;
                                    ((LinearLayout.LayoutParams) c1863v0).width = i20;
                                } else {
                                    c1863v0 = c1863v07;
                                }
                                int measuredWidth3 = childAt6.getMeasuredWidth();
                                if (z20) {
                                    int i85 = this.f6458g;
                                    this.f6458g = Math.max(i85, i85 + measuredWidth3 + ((LinearLayout.LayoutParams) c1863v0).leftMargin + ((LinearLayout.LayoutParams) c1863v0).rightMargin);
                                } else {
                                    this.f6458g = ((LinearLayout.LayoutParams) c1863v0).leftMargin + measuredWidth3 + ((LinearLayout.LayoutParams) c1863v0).rightMargin + this.f6458g;
                                }
                                if (z3) {
                                    i77 = Math.max(measuredWidth3, i77);
                                }
                            }
                        } else {
                            f5 = 0.0f;
                        }
                        i17 = Integer.MIN_VALUE;
                        i18 = i79;
                        i19 = i80;
                        i20 = i17;
                        i21 = i84;
                        z3 = z19;
                        z4 = z18;
                        measureChildWithMargins(childAt6, i, f13 != f5 ? this.f6458g : 0, i3, 0);
                        if (i20 == Integer.MIN_VALUE) {
                        }
                        int measuredWidth32 = childAt6.getMeasuredWidth();
                        if (z20) {
                        }
                        if (z3) {
                        }
                    }
                    z5 = z22;
                    i22 = 1073741824;
                    if (mode4 == i22) {
                    }
                    z6 = false;
                    i23 = ((LinearLayout.LayoutParams) c1863v0).topMargin + ((LinearLayout.LayoutParams) c1863v0).bottomMargin;
                    int measuredHeight32 = childAt6.getMeasuredHeight() + i23;
                    int combineMeasuredStates22 = View.combineMeasuredStates(i76, childAt6.getMeasuredState());
                    if (z4) {
                    }
                    i24 = i23;
                    int max42 = Math.max(i19, measuredHeight32);
                    if (z21) {
                    }
                    if (((LinearLayout.LayoutParams) c1863v0).weight <= 0.0f) {
                    }
                    i74 = max42;
                    i76 = combineMeasuredStates22;
                    z22 = z5;
                    z21 = z24;
                    f11 = f13;
                }
            }
            i75 = i21 + 1;
            z19 = z3;
            z18 = z4;
        }
        int i86 = i74;
        boolean z25 = z19;
        boolean z26 = z18;
        if (this.f6458g > 0 && m4125i(virtualChildCount2)) {
            this.f6458g += this.f6464m;
        }
        int i87 = iArr[1];
        if (i87 == -1 && iArr[0] == -1 && iArr[2] == -1) {
            c3 = 3;
            if (iArr[3] == -1) {
                max = i86;
                i4 = i76;
                if (z25 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
                    this.f6458g = 0;
                    for (i16 = 0; i16 < virtualChildCount2; i16++) {
                        View childAt7 = getChildAt(i16);
                        if (childAt7 == null) {
                            this.f6458g = this.f6458g;
                        } else if (childAt7.getVisibility() != 8) {
                            C1863v0 c1863v08 = (C1863v0) childAt7.getLayoutParams();
                            if (z20) {
                                this.f6458g = ((LinearLayout.LayoutParams) c1863v08).leftMargin + i77 + ((LinearLayout.LayoutParams) c1863v08).rightMargin + this.f6458g;
                            } else {
                                int i88 = this.f6458g;
                                this.f6458g = Math.max(i88, i88 + i77 + ((LinearLayout.LayoutParams) c1863v08).leftMargin + ((LinearLayout.LayoutParams) c1863v08).rightMargin);
                            }
                        }
                    }
                }
                int paddingRight = getPaddingRight() + getPaddingLeft() + this.f6458g;
                this.f6458g = paddingRight;
                int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, 0);
                int i89 = (16777215 & resolveSizeAndState2) - this.f6458g;
                if (!z22 || (i89 != 0 && f11 > 0.0f)) {
                    f3 = this.f6459h;
                    if (f3 > 0.0f) {
                        f11 = f3;
                    }
                    iArr[3] = -1;
                    iArr[2] = -1;
                    iArr[1] = -1;
                    iArr[0] = -1;
                    iArr2[3] = -1;
                    iArr2[2] = -1;
                    iArr2[1] = -1;
                    iArr2[0] = -1;
                    this.f6458g = 0;
                    int i90 = i4;
                    max = -1;
                    i5 = 0;
                    while (i5 < virtualChildCount2) {
                        View childAt8 = getChildAt(i5);
                        if (childAt8 == null || childAt8.getVisibility() == 8) {
                            i10 = i89;
                            i11 = virtualChildCount2;
                        } else {
                            C1863v0 c1863v09 = (C1863v0) childAt8.getLayoutParams();
                            float f14 = ((LinearLayout.LayoutParams) c1863v09).weight;
                            if (f14 > 0.0f) {
                                i11 = virtualChildCount2;
                                int i91 = (int) ((i89 * f14) / f11);
                                float f15 = f11 - f14;
                                int i92 = i89 - i91;
                                int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + ((LinearLayout.LayoutParams) c1863v09).topMargin + ((LinearLayout.LayoutParams) c1863v09).bottomMargin, ((LinearLayout.LayoutParams) c1863v09).height);
                                if (((LinearLayout.LayoutParams) c1863v09).width == 0) {
                                    i15 = 1073741824;
                                    if (mode3 == 1073741824) {
                                        if (i91 <= 0) {
                                            i91 = 0;
                                        }
                                        childAt8.measure(View.MeasureSpec.makeMeasureSpec(i91, 1073741824), childMeasureSpec2);
                                        i90 = View.combineMeasuredStates(i90, childAt8.getMeasuredState() & (-16777216));
                                        f11 = f15;
                                        i12 = i92;
                                    }
                                } else {
                                    i15 = 1073741824;
                                }
                                int measuredWidth4 = childAt8.getMeasuredWidth() + i91;
                                if (measuredWidth4 < 0) {
                                    measuredWidth4 = 0;
                                }
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i15), childMeasureSpec2);
                                i90 = View.combineMeasuredStates(i90, childAt8.getMeasuredState() & (-16777216));
                                f11 = f15;
                                i12 = i92;
                            } else {
                                i12 = i89;
                                i11 = virtualChildCount2;
                            }
                            if (z20) {
                                f4 = f11;
                                this.f6458g = childAt8.getMeasuredWidth() + ((LinearLayout.LayoutParams) c1863v09).leftMargin + ((LinearLayout.LayoutParams) c1863v09).rightMargin + this.f6458g;
                                i13 = i12;
                            } else {
                                f4 = f11;
                                int i93 = this.f6458g;
                                i13 = i12;
                                this.f6458g = Math.max(i93, childAt8.getMeasuredWidth() + i93 + ((LinearLayout.LayoutParams) c1863v09).leftMargin + ((LinearLayout.LayoutParams) c1863v09).rightMargin);
                            }
                            boolean z27 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) c1863v09).height == -1;
                            int i94 = ((LinearLayout.LayoutParams) c1863v09).topMargin + ((LinearLayout.LayoutParams) c1863v09).bottomMargin;
                            int measuredHeight4 = childAt8.getMeasuredHeight() + i94;
                            max = Math.max(max, measuredHeight4);
                            if (!z27) {
                                i94 = measuredHeight4;
                            }
                            i73 = Math.max(i73, i94);
                            if (z21) {
                                i14 = -1;
                                if (((LinearLayout.LayoutParams) c1863v09).height == -1) {
                                    z2 = true;
                                    if (!z26 && (baseline = childAt8.getBaseline()) != i14) {
                                        int i95 = ((LinearLayout.LayoutParams) c1863v09).gravity;
                                        if (i95 < 0) {
                                            i95 = this.f6457f;
                                        }
                                        int i96 = (((i95 & 112) >> 4) & (-2)) >> 1;
                                        iArr[i96] = Math.max(iArr[i96], baseline);
                                        iArr2[i96] = Math.max(iArr2[i96], measuredHeight4 - baseline);
                                    }
                                    z21 = z2;
                                    i10 = i13;
                                    f11 = f4;
                                }
                            } else {
                                i14 = -1;
                            }
                            z2 = false;
                            if (!z26) {
                            }
                            z21 = z2;
                            i10 = i13;
                            f11 = f4;
                        }
                        i5++;
                        i89 = i10;
                        virtualChildCount2 = i11;
                    }
                    i6 = i3;
                    i7 = virtualChildCount2;
                    this.f6458g = getPaddingRight() + getPaddingLeft() + this.f6458g;
                    i8 = iArr[1];
                    if (i8 != -1 && iArr[0] == -1 && iArr[2] == -1) {
                        c4 = 3;
                        if (iArr[3] == -1) {
                            i9 = 0;
                            i4 = i90;
                        }
                    } else {
                        c4 = 3;
                    }
                    i9 = 0;
                    max = Math.max(max, Math.max(iArr2[c4], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c4], Math.max(iArr[0], Math.max(i8, iArr[2]))));
                    i4 = i90;
                } else {
                    i73 = Math.max(i73, i78);
                    if (z25 && mode3 != 1073741824) {
                        for (int i97 = 0; i97 < virtualChildCount2; i97++) {
                            View childAt9 = getChildAt(i97);
                            if (childAt9 != null && childAt9.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((C1863v0) childAt9.getLayoutParams())).weight > 0.0f) {
                                childAt9.measure(View.MeasureSpec.makeMeasureSpec(i77, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt9.getMeasuredHeight(), 1073741824));
                            }
                        }
                    }
                    i6 = i3;
                    i7 = virtualChildCount2;
                    i9 = 0;
                }
                if (!z21 || mode4 == 1073741824) {
                    i73 = max;
                }
                setMeasuredDimension((i4 & (-16777216)) | resolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + i73, getSuggestedMinimumHeight()), i6, i4 << 16));
                if (z23) {
                    return;
                }
                int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                int i98 = i7;
                while (i9 < i98) {
                    View childAt10 = getChildAt(i9);
                    if (childAt10.getVisibility() != 8) {
                        C1863v0 c1863v010 = (C1863v0) childAt10.getLayoutParams();
                        if (((LinearLayout.LayoutParams) c1863v010).height == -1) {
                            int i99 = ((LinearLayout.LayoutParams) c1863v010).width;
                            ((LinearLayout.LayoutParams) c1863v010).width = childAt10.getMeasuredWidth();
                            measureChildWithMargins(childAt10, i, 0, makeMeasureSpec3, 0);
                            ((LinearLayout.LayoutParams) c1863v010).width = i99;
                        }
                    }
                    i9++;
                }
                return;
            }
        } else {
            c3 = 3;
        }
        i4 = i76;
        max = Math.max(i86, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c3], Math.max(iArr[0], Math.max(i87, iArr[2]))));
        if (z25) {
            this.f6458g = 0;
            while (i16 < virtualChildCount2) {
            }
        }
        int paddingRight2 = getPaddingRight() + getPaddingLeft() + this.f6458g;
        this.f6458g = paddingRight2;
        int resolveSizeAndState22 = View.resolveSizeAndState(Math.max(paddingRight2, getSuggestedMinimumWidth()), i, 0);
        int i892 = (16777215 & resolveSizeAndState22) - this.f6458g;
        if (z22) {
        }
        f3 = this.f6459h;
        if (f3 > 0.0f) {
        }
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        this.f6458g = 0;
        int i902 = i4;
        max = -1;
        i5 = 0;
        while (i5 < virtualChildCount2) {
        }
        i6 = i3;
        i7 = virtualChildCount2;
        this.f6458g = getPaddingRight() + getPaddingLeft() + this.f6458g;
        i8 = iArr[1];
        if (i8 != -1) {
        }
        c4 = 3;
        i9 = 0;
        max = Math.max(max, Math.max(iArr2[c4], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c4], Math.max(iArr[0], Math.max(i8, iArr[2]))));
        i4 = i902;
        if (!z21) {
        }
        i73 = max;
        setMeasuredDimension((i4 & (-16777216)) | resolveSizeAndState22, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + i73, getSuggestedMinimumHeight()), i6, i4 << 16));
        if (z23) {
        }
    }

    public void setBaselineAligned(boolean z2) {
        this.f6453b = z2;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.f6454c = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f6463l) {
            return;
        }
        this.f6463l = drawable;
        if (drawable != null) {
            this.f6464m = drawable.getIntrinsicWidth();
            this.f6465n = drawable.getIntrinsicHeight();
        } else {
            this.f6464m = 0;
            this.f6465n = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.f6467p = i;
    }

    public void setGravity(int i) {
        if (this.f6457f != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f6457f = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i3 = i & 8388615;
        int i4 = this.f6457f;
        if ((8388615 & i4) != i3) {
            this.f6457f = i3 | ((-8388616) & i4);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z2) {
        this.f6460i = z2;
    }

    public void setOrientation(int i) {
        if (this.f6456e != i) {
            this.f6456e = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.f6466o) {
            requestLayout();
        }
        this.f6466o = i;
    }

    public void setVerticalGravity(int i) {
        int i3 = i & 112;
        int i4 = this.f6457f;
        if ((i4 & 112) != i3) {
            this.f6457f = i3 | (i4 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f3) {
        this.f6459h = Math.max(0.0f, f3);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
