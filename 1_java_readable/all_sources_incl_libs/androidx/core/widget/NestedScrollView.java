package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import p004B.C0031a;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p055P.AbstractC0524T;
import p055P.AbstractC0573v;
import p055P.AbstractC0575w;
import p055P.C0543g;
import p055P.C0553l;
import p055P.C0559o;
import p055P.C0577x;
import p055P.InterfaceC0557n;
import p070S2.AbstractC0730a;
import p077V.AbstractC0780e;
import p077V.AbstractC0784i;
import p077V.C0783h;
import p077V.C0786k;
import p077V.InterfaceC0785j;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC0557n {

    /* renamed from: C */
    public static final float f3533C = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* renamed from: D */
    public static final C0783h f3534D = new C0783h(0);

    /* renamed from: E */
    public static final int[] f3535E = {R.attr.fillViewport};

    /* renamed from: A */
    public float f3536A;

    /* renamed from: B */
    public final C0543g f3537B;

    /* renamed from: b */
    public final float f3538b;

    /* renamed from: c */
    public long f3539c;

    /* renamed from: d */
    public final Rect f3540d;

    /* renamed from: e */
    public final OverScroller f3541e;

    /* renamed from: f */
    public final EdgeEffect f3542f;

    /* renamed from: g */
    public final EdgeEffect f3543g;

    /* renamed from: h */
    public int f3544h;

    /* renamed from: i */
    public boolean f3545i;

    /* renamed from: j */
    public boolean f3546j;

    /* renamed from: k */
    public View f3547k;

    /* renamed from: l */
    public boolean f3548l;

    /* renamed from: m */
    public VelocityTracker f3549m;

    /* renamed from: n */
    public boolean f3550n;

    /* renamed from: o */
    public boolean f3551o;

    /* renamed from: p */
    public final int f3552p;

    /* renamed from: q */
    public final int f3553q;

    /* renamed from: r */
    public final int f3554r;

    /* renamed from: s */
    public int f3555s;

    /* renamed from: t */
    public final int[] f3556t;

    /* renamed from: u */
    public final int[] f3557u;

    /* renamed from: v */
    public int f3558v;

    /* renamed from: w */
    public int f3559w;

    /* renamed from: x */
    public C0786k f3560x;

    /* renamed from: y */
    public final C0559o f3561y;

    /* renamed from: z */
    public final C0553l f3562z;

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.jarvis.assistant.R.attr.nestedScrollViewStyle);
        this.f3540d = new Rect();
        this.f3545i = true;
        this.f3546j = false;
        this.f3547k = null;
        this.f3548l = false;
        this.f3551o = true;
        this.f3555s = -1;
        this.f3556t = new int[2];
        this.f3557u = new int[2];
        this.f3537B = new C0543g(getContext(), new C0031a(17, this));
        int i = Build.VERSION.SDK_INT;
        this.f3542f = i >= 31 ? AbstractC0780e.m1673a(context, attributeSet) : new EdgeEffect(context);
        this.f3543g = i >= 31 ? AbstractC0780e.m1673a(context, attributeSet) : new EdgeEffect(context);
        this.f3538b = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f3541e = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f3552p = viewConfiguration.getScaledTouchSlop();
        this.f3553q = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3554r = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3535E, com.jarvis.assistant.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f3561y = new C0559o();
        this.f3562z = new C0553l(this);
        setNestedScrollingEnabled(true);
        AbstractC0521P.m1224l(this, f3534D);
    }

    /* renamed from: l */
    public static boolean m2174l(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m2174l((View) parent, nestedScrollView);
    }

    @Override // p055P.InterfaceC0555m
    /* renamed from: a */
    public final void mo1299a(View view, View view2, int i, int i3) {
        C0559o c0559o = this.f3561y;
        if (i3 == 1) {
            c0559o.f1993b = i;
        } else {
            c0559o.f1992a = i;
        }
        this.f3562z.m1294g(2, i3);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // p055P.InterfaceC0555m
    /* renamed from: b */
    public final void mo1300b(View view, int i) {
        C0559o c0559o = this.f3561y;
        if (i == 1) {
            c0559o.f1993b = 0;
        } else {
            c0559o.f1992a = 0;
        }
        m2190w(i);
    }

    @Override // p055P.InterfaceC0555m
    /* renamed from: c */
    public final void mo1301c(View view, int i, int i3, int[] iArr, int i4) {
        this.f3562z.m1290c(i, i3, iArr, null, i4);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e6  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void computeScroll() {
        int round;
        int i;
        if (this.f3541e.isFinished()) {
            return;
        }
        this.f3541e.computeScrollOffset();
        int currY = this.f3541e.getCurrY();
        int i3 = currY - this.f3559w;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f3543g;
        EdgeEffect edgeEffect2 = this.f3542f;
        if (i3 <= 0 || AbstractC0730a.m1597y(edgeEffect2) == 0.0f) {
            if (i3 < 0 && AbstractC0730a.m1597y(edgeEffect) != 0.0f) {
                float f3 = height;
                round = Math.round(AbstractC0730a.m1564K(edgeEffect, (i3 * 4.0f) / f3, 0.5f) * (f3 / 4.0f));
                if (round != i3) {
                    edgeEffect.finish();
                }
            }
            this.f3559w = currY;
            int[] iArr = this.f3557u;
            iArr[1] = 0;
            this.f3562z.m1290c(0, i3, iArr, null, 1);
            i = i3 - iArr[1];
            int scrollRange = getScrollRange();
            if (i != 0) {
                int scrollY = getScrollY();
                m2183p(i, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i4 = i - scrollY2;
                iArr[1] = 0;
                this.f3562z.m1291d(0, scrollY2, 0, i4, this.f3556t, 1, iArr);
                i = i4 - iArr[1];
            }
            if (i != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i < 0) {
                        if (edgeEffect2.isFinished()) {
                            edgeEffect2.onAbsorb((int) this.f3541e.getCurrVelocity());
                        }
                    } else if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.f3541e.getCurrVelocity());
                    }
                }
                this.f3541e.abortAnimation();
                m2190w(1);
            }
            if (this.f3541e.isFinished()) {
                postInvalidateOnAnimation();
                return;
            } else {
                m2190w(1);
                return;
            }
        }
        round = Math.round(AbstractC0730a.m1564K(edgeEffect2, ((-i3) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (round != i3) {
            edgeEffect2.finish();
        }
        i3 -= round;
        this.f3559w = currY;
        int[] iArr2 = this.f3557u;
        iArr2[1] = 0;
        this.f3562z.m1290c(0, i3, iArr2, null, 1);
        i = i3 - iArr2[1];
        int scrollRange2 = getScrollRange();
        if (i != 0) {
        }
        if (i != 0) {
        }
        if (this.f3541e.isFinished()) {
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > max ? bottom + (scrollY - max) : bottom;
    }

    @Override // p055P.InterfaceC0557n
    /* renamed from: d */
    public final void mo1305d(View view, int i, int i3, int i4, int i5, int i6, int[] iArr) {
        m2181n(i5, i6, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m2177i(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f3, float f4, boolean z2) {
        return this.f3562z.m1288a(f3, f4, z2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f3, float f4) {
        return this.f3562z.m1289b(f3, f4);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i3, int[] iArr, int[] iArr2) {
        return this.f3562z.m1290c(i, i3, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i3, int i4, int i5, int[] iArr) {
        return this.f3562z.m1291d(i, i3, i4, i5, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f3542f;
        int i3 = 0;
        if (!edgeEffect.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (AbstractC0784i.m1685a(this)) {
                width -= getPaddingRight() + getPaddingLeft();
                i = getPaddingLeft();
            } else {
                i = 0;
            }
            if (AbstractC0784i.m1685a(this)) {
                height -= getPaddingBottom() + getPaddingTop();
                min += getPaddingTop();
            }
            canvas.translate(i, min);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect2 = this.f3543g;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int save2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int max = Math.max(getScrollRange(), scrollY) + height2;
        if (AbstractC0784i.m1685a(this)) {
            width2 -= getPaddingRight() + getPaddingLeft();
            i3 = getPaddingLeft();
        }
        if (AbstractC0784i.m1685a(this)) {
            height2 -= getPaddingBottom() + getPaddingTop();
            max -= getPaddingBottom();
        }
        canvas.translate(i3 - width2, max);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(save2);
    }

    @Override // p055P.InterfaceC0555m
    /* renamed from: e */
    public final void mo1302e(View view, int i, int i3, int i4, int i5, int i6) {
        m2181n(i5, i6, null);
    }

    @Override // p055P.InterfaceC0555m
    /* renamed from: f */
    public final boolean mo1303f(View view, View view2, int i, int i3) {
        return (i & 2) != 0;
    }

    /* renamed from: g */
    public final boolean m2175g(int i) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !m2180m(findNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m2186s(maxScrollAmount, 0, 1, true);
        } else {
            Rect rect = this.f3540d;
            findNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findNextFocus, rect);
            m2186s(m2176h(rect), 0, 1, true);
            findNextFocus.requestFocus(i);
        }
        if (findFocus != null && findFocus.isFocused() && !m2180m(findFocus, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0559o c0559o = this.f3561y;
        return c0559o.f1993b | c0559o.f1992a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.f3536A == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f3536A = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f3536A;
    }

    /* renamed from: h */
    public final int m2176h(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i3 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i - verticalFadingEdgeLength : i;
        int i4 = rect.bottom;
        if (i4 > i3 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i3, (childAt.getBottom() + layoutParams.bottomMargin) - i);
        }
        if (rect.top >= scrollY || i4 >= i3) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i3 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f3562z.m1293f(0);
    }

    /* renamed from: i */
    public final boolean m2177i(KeyEvent keyEvent) {
        this.f3540d.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19) {
                    return keyEvent.isAltPressed() ? m2179k(33) : m2175g(33);
                }
                if (keyCode == 20) {
                    return keyEvent.isAltPressed() ? m2179k(130) : m2175g(130);
                }
                if (keyCode == 62) {
                    m2184q(keyEvent.isShiftPressed() ? 33 : 130);
                    return false;
                }
                if (keyCode == 92) {
                    return m2179k(33);
                }
                if (keyCode == 93) {
                    return m2179k(130);
                }
                if (keyCode == 122) {
                    m2184q(33);
                    return false;
                }
                if (keyCode != 123) {
                    return false;
                }
                m2184q(130);
                return false;
            }
        }
        if (!isFocused() || keyEvent.getKeyCode() == 4) {
            return false;
        }
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
        return (findNextFocus == null || findNextFocus == this || !findNextFocus.requestFocus(130)) ? false : true;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f3562z.f1987d;
    }

    /* renamed from: j */
    public final void m2178j(int i) {
        if (getChildCount() > 0) {
            this.f3541e.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            this.f3562z.m1294g(2, 1);
            this.f3559w = getScrollY();
            postInvalidateOnAnimation();
        }
    }

    /* renamed from: k */
    public final boolean m2179k(int i) {
        int childCount;
        boolean z2 = i == 130;
        int height = getHeight();
        Rect rect = this.f3540d;
        rect.top = 0;
        rect.bottom = height;
        if (z2 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return m2185r(i, rect.top, rect.bottom);
    }

    /* renamed from: m */
    public final boolean m2180m(View view, int i, int i3) {
        Rect rect = this.f3540d;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i >= getScrollY() && rect.top - i <= getScrollY() + i3;
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i, int i3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    /* renamed from: n */
    public final void m2181n(int i, int i3, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f3562z.m1291d(0, scrollY2, 0, i - scrollY2, null, i3, iArr);
    }

    /* renamed from: o */
    public final void m2182o(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3555s) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f3544h = (int) motionEvent.getY(i);
            this.f3555s = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f3549m;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3546j = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02b1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f3;
        int i;
        int i3;
        char c3;
        int i4;
        int scaledMinimumFlingVelocity;
        int scaledMaximumFlingVelocity;
        int dimensionPixelSize;
        char c4;
        boolean z2;
        VelocityTracker velocityTracker;
        float f4;
        float f5;
        long j;
        float sqrt;
        int i5;
        VelocityTracker velocityTracker2;
        float[] fArr;
        int i6;
        float f6;
        if (motionEvent.getAction() != 8 || this.f3548l) {
            return false;
        }
        if ((motionEvent.getSource() & 2) == 2) {
            i = 9;
            f3 = motionEvent.getAxisValue(9);
            i3 = (int) motionEvent.getX();
        } else if ((motionEvent.getSource() & 4194304) == 4194304) {
            f3 = motionEvent.getAxisValue(26);
            i3 = getWidth() / 2;
            i = 26;
        } else {
            f3 = 0.0f;
            i = 0;
            i3 = 0;
        }
        if (f3 == 0.0f) {
            return false;
        }
        m2186s(-((int) (getVerticalScrollFactorCompat() * f3)), i3, 1, (motionEvent.getSource() & 8194) == 8194);
        if (i == 0) {
            return true;
        }
        C0543g c0543g = this.f3537B;
        c0543g.getClass();
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        int i7 = c0543g.f1964f;
        int[] iArr = c0543g.f1966h;
        if (i7 == source && c0543g.f1965g == deviceId && c0543g.f1963e == i) {
            c4 = 0;
            z2 = false;
        } else {
            Context context = c0543g.f1959a;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int deviceId2 = motionEvent.getDeviceId();
            int source2 = motionEvent.getSource();
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 34) {
                i4 = AbstractC0524T.m1231b(viewConfiguration, deviceId2, i, source2);
            } else {
                InputDevice device = InputDevice.getDevice(deviceId2);
                if (device == null || device.getMotionRange(i, source2) == null) {
                    c3 = 0;
                    i4 = Integer.MAX_VALUE;
                    iArr[c3] = i4;
                    int deviceId3 = motionEvent.getDeviceId();
                    int source3 = motionEvent.getSource();
                    if (i8 < 34) {
                        scaledMaximumFlingVelocity = AbstractC0524T.m1230a(viewConfiguration, deviceId3, i, source3);
                    } else {
                        InputDevice device2 = InputDevice.getDevice(deviceId3);
                        int i9 = Integer.MIN_VALUE;
                        if ((device2 == null || device2.getMotionRange(i, source3) == null) ? false : true) {
                            Resources resources = context.getResources();
                            int identifier = (source3 == 4194304 && i == 26) ? resources.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                            Objects.requireNonNull(viewConfiguration);
                            if (identifier == -1) {
                                scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                            } else if (identifier != 0 && (dimensionPixelSize = resources.getDimensionPixelSize(identifier)) >= 0) {
                                i9 = dimensionPixelSize;
                            }
                        }
                        scaledMaximumFlingVelocity = i9;
                    }
                    iArr[1] = scaledMaximumFlingVelocity;
                    c0543g.f1964f = source;
                    c0543g.f1965g = deviceId;
                    c0543g.f1963e = i;
                    c4 = 0;
                    z2 = true;
                } else {
                    Resources resources2 = context.getResources();
                    int identifier2 = (source2 == 4194304 && i == 26) ? resources2.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier2 == -1) {
                        scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
                    } else if (identifier2 != 0) {
                        scaledMinimumFlingVelocity = resources2.getDimensionPixelSize(identifier2);
                        if (scaledMinimumFlingVelocity < 0) {
                            scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                        }
                    } else {
                        i4 = Integer.MAX_VALUE;
                    }
                    i4 = scaledMinimumFlingVelocity;
                }
            }
            c3 = 0;
            iArr[c3] = i4;
            int deviceId32 = motionEvent.getDeviceId();
            int source32 = motionEvent.getSource();
            if (i8 < 34) {
            }
            iArr[1] = scaledMaximumFlingVelocity;
            c0543g.f1964f = source;
            c0543g.f1965g = deviceId;
            c0543g.f1963e = i;
            c4 = 0;
            z2 = true;
        }
        if (iArr[c4] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker3 = c0543g.f1961c;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                c0543g.f1961c = null;
            }
        } else {
            if (c0543g.f1961c == null) {
                c0543g.f1961c = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker4 = c0543g.f1961c;
            Map map = AbstractC0575w.f2019a;
            velocityTracker4.addMovement(motionEvent);
            if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
                Map map2 = AbstractC0575w.f2019a;
                if (!map2.containsKey(velocityTracker4)) {
                    map2.put(velocityTracker4, new C0577x());
                }
                C0577x c0577x = (C0577x) map2.get(velocityTracker4);
                c0577x.getClass();
                long eventTime = motionEvent.getEventTime();
                int i10 = c0577x.f2024d;
                long[] jArr = c0577x.f2022b;
                if (i10 != 0 && eventTime - jArr[c0577x.f2025e] > 40) {
                    c0577x.f2024d = 0;
                    c0577x.f2023c = 0.0f;
                }
                int i11 = (c0577x.f2025e + 1) % 20;
                c0577x.f2025e = i11;
                int i12 = c0577x.f2024d;
                if (i12 != 20) {
                    c0577x.f2024d = i12 + 1;
                }
                c0577x.f2021a[i11] = motionEvent.getAxisValue(26);
                jArr[c0577x.f2025e] = eventTime;
            }
            velocityTracker4.computeCurrentVelocity(1000, Float.MAX_VALUE);
            C0577x c0577x2 = (C0577x) AbstractC0575w.f2019a.get(velocityTracker4);
            if (c0577x2 != null) {
                int i13 = c0577x2.f2024d;
                if (i13 >= 2) {
                    int i14 = c0577x2.f2025e;
                    int i15 = ((i14 + 20) - (i13 - 1)) % 20;
                    long[] jArr2 = c0577x2.f2022b;
                    long j3 = jArr2[i14];
                    while (true) {
                        j = jArr2[i15];
                        if (j3 - j <= 100) {
                            break;
                        }
                        c0577x2.f2024d--;
                        i15 = (i15 + 1) % 20;
                    }
                    int i16 = c0577x2.f2024d;
                    if (i16 >= 2) {
                        float[] fArr2 = c0577x2.f2021a;
                        if (i16 == 2) {
                            int i17 = (i15 + 1) % 20;
                            if (j != jArr2[i17]) {
                                velocityTracker = velocityTracker4;
                                i5 = 1000;
                                sqrt = fArr2[i17] / (r8 - j);
                            }
                        } else {
                            float f7 = 0.0f;
                            int i18 = 0;
                            int i19 = 0;
                            while (true) {
                                if (i18 >= c0577x2.f2024d - 1) {
                                    break;
                                }
                                int i20 = i18 + i15;
                                long j4 = jArr2[i20 % 20];
                                int i21 = (i20 + 1) % 20;
                                if (jArr2[i21] == j4) {
                                    velocityTracker2 = velocityTracker4;
                                    fArr = fArr2;
                                    i6 = 1;
                                } else {
                                    i19++;
                                    velocityTracker2 = velocityTracker4;
                                    float sqrt2 = (f7 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f7) * 2.0f));
                                    float f8 = fArr2[i21];
                                    long j5 = jArr2[i21];
                                    fArr = fArr2;
                                    float f9 = f8 / (j5 - j4);
                                    float abs = (Math.abs(f9) * (f9 - sqrt2)) + f7;
                                    i6 = 1;
                                    if (i19 == 1) {
                                        abs *= 0.5f;
                                    }
                                    f7 = abs;
                                }
                                i18 += i6;
                                fArr2 = fArr;
                                velocityTracker4 = velocityTracker2;
                            }
                            velocityTracker = velocityTracker4;
                            sqrt = ((float) Math.sqrt(Math.abs(f7) * 2.0f)) * (f7 < 0.0f ? -1.0f : 1.0f);
                            i5 = 1000;
                        }
                        f6 = sqrt * i5;
                        c0577x2.f2023c = f6;
                        if (f6 >= (-Math.abs(Float.MAX_VALUE))) {
                            c0577x2.f2023c = -Math.abs(Float.MAX_VALUE);
                        } else if (c0577x2.f2023c > Math.abs(Float.MAX_VALUE)) {
                            c0577x2.f2023c = Math.abs(Float.MAX_VALUE);
                        }
                    }
                }
                velocityTracker = velocityTracker4;
                i5 = 1000;
                sqrt = 0.0f;
                f6 = sqrt * i5;
                c0577x2.f2023c = f6;
                if (f6 >= (-Math.abs(Float.MAX_VALUE))) {
                }
            } else {
                velocityTracker = velocityTracker4;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                f4 = AbstractC0573v.m1334a(velocityTracker, i);
            } else {
                VelocityTracker velocityTracker5 = velocityTracker;
                if (i == 0) {
                    f4 = velocityTracker5.getXVelocity();
                } else if (i == 1) {
                    f4 = velocityTracker5.getYVelocity();
                } else {
                    C0577x c0577x3 = (C0577x) AbstractC0575w.f2019a.get(velocityTracker5);
                    f4 = (c0577x3 == null || i != 26) ? 0.0f : c0577x3.f2023c;
                }
            }
            NestedScrollView nestedScrollView = (NestedScrollView) c0543g.f1960b.f95c;
            float f10 = f4 * (-nestedScrollView.getVerticalScrollFactorCompat());
            float signum = Math.signum(f10);
            if (z2 || (signum != Math.signum(c0543g.f1962d) && signum != 0.0f)) {
                nestedScrollView.f3541e.abortAnimation();
            }
            if (Math.abs(f10) >= iArr[0]) {
                float max = Math.max(-r4, Math.min(f10, iArr[1]));
                if (max == 0.0f) {
                    f5 = 0.0f;
                } else {
                    nestedScrollView.f3541e.abortAnimation();
                    nestedScrollView.m2178j((int) max);
                    f5 = max;
                }
                c0543g.f1962d = f5;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z2 = true;
        if (action == 2 && this.f3548l) {
            return true;
        }
        int i = action & 255;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    int i3 = this.f3555s;
                    if (i3 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i3);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i3 + " in onInterceptTouchEvent");
                        } else {
                            int y3 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y3 - this.f3544h) > this.f3552p && (2 & getNestedScrollAxes()) == 0) {
                                this.f3548l = true;
                                this.f3544h = y3;
                                if (this.f3549m == null) {
                                    this.f3549m = VelocityTracker.obtain();
                                }
                                this.f3549m.addMovement(motionEvent);
                                this.f3558v = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                } else if (i != 3) {
                    if (i == 6) {
                        m2182o(motionEvent);
                    }
                }
            }
            this.f3548l = false;
            this.f3555s = -1;
            VelocityTracker velocityTracker = this.f3549m;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f3549m = null;
            }
            if (this.f3541e.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m2190w(0);
        } else {
            int y4 = (int) motionEvent.getY();
            int x3 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y4 >= childAt.getTop() - scrollY && y4 < childAt.getBottom() - scrollY && x3 >= childAt.getLeft() && x3 < childAt.getRight()) {
                    this.f3544h = y4;
                    this.f3555s = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.f3549m;
                    if (velocityTracker2 == null) {
                        this.f3549m = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.f3549m.addMovement(motionEvent);
                    this.f3541e.computeScrollOffset();
                    if (!m2189v(motionEvent) && this.f3541e.isFinished()) {
                        z2 = false;
                    }
                    this.f3548l = z2;
                    this.f3562z.m1294g(2, 0);
                }
            }
            if (!m2189v(motionEvent) && this.f3541e.isFinished()) {
                z2 = false;
            }
            this.f3548l = z2;
            VelocityTracker velocityTracker3 = this.f3549m;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f3549m = null;
            }
        }
        return this.f3548l;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        int i6;
        super.onLayout(z2, i, i3, i4, i5);
        int i7 = 0;
        this.f3545i = false;
        View view = this.f3547k;
        if (view != null && m2174l(view, this)) {
            View view2 = this.f3547k;
            Rect rect = this.f3540d;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int m2176h = m2176h(rect);
            if (m2176h != 0) {
                scrollBy(0, m2176h);
            }
        }
        this.f3547k = null;
        if (!this.f3546j) {
            if (this.f3560x != null) {
                scrollTo(getScrollX(), this.f3560x.f2598b);
                this.f3560x = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i6 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                i6 = 0;
            }
            int paddingTop = ((i5 - i3) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < i6 && scrollY >= 0) {
                i7 = paddingTop + scrollY > i6 ? i6 - paddingTop : scrollY;
            }
            if (i7 != scrollY) {
                scrollTo(getScrollX(), i7);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f3546j = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i3) {
        super.onMeasure(i, i3);
        if (this.f3550n && View.MeasureSpec.getMode(i3) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f3, float f4, boolean z2) {
        if (z2) {
            return false;
        }
        dispatchNestedFling(0.0f, f4, true);
        m2178j((int) f4);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f3, float f4) {
        return this.f3562z.m1289b(f3, f4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i3, int[] iArr) {
        this.f3562z.m1290c(i, i3, iArr, null, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i3, int i4, int i5) {
        m2181n(i5, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        mo1299a(view, view2, i, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i, int i3, boolean z2, boolean z3) {
        super.scrollTo(i, i3);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        View findNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (findNextFocus != null && m2180m(findNextFocus, 0, getHeight())) {
            return findNextFocus.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0786k)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0786k c0786k = (C0786k) parcelable;
        super.onRestoreInstanceState(c0786k.getSuperState());
        this.f3560x = c0786k;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0786k c0786k = new C0786k(super.onSaveInstanceState());
        c0786k.f2598b = getScrollY();
        return c0786k;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i3, int i4, int i5) {
        super.onScrollChanged(i, i3, i4, i5);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i3, int i4, int i5) {
        super.onSizeChanged(i, i3, i4, i5);
        View findFocus = findFocus();
        if (findFocus == null || this == findFocus || !m2180m(findFocus, 0, i5)) {
            return;
        }
        Rect rect = this.f3540d;
        findFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(findFocus, rect);
        int m2176h = m2176h(rect);
        if (m2176h != 0) {
            if (this.f3551o) {
                m2188u(0, m2176h, false);
            } else {
                scrollBy(0, m2176h);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return mo1303f(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        mo1300b(view, 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        if (this.f3549m == null) {
            this.f3549m = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3558v = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        float f3 = 0.0f;
        obtain.offsetLocation(0.0f, this.f3558v);
        C0553l c0553l = this.f3562z;
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f3543g;
            EdgeEffect edgeEffect2 = this.f3542f;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f3549m;
                velocityTracker.computeCurrentVelocity(1000, this.f3554r);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f3555s);
                if (Math.abs(yVelocity) >= this.f3553q) {
                    if (AbstractC0730a.m1597y(edgeEffect2) != 0.0f) {
                        if (m2187t(edgeEffect2, yVelocity)) {
                            edgeEffect2.onAbsorb(yVelocity);
                        } else {
                            m2178j(-yVelocity);
                        }
                    } else if (AbstractC0730a.m1597y(edgeEffect) != 0.0f) {
                        int i = -yVelocity;
                        if (m2187t(edgeEffect, i)) {
                            edgeEffect.onAbsorb(i);
                        } else {
                            m2178j(i);
                        }
                    } else {
                        int i3 = -yVelocity;
                        float f4 = i3;
                        if (!c0553l.m1289b(0.0f, f4)) {
                            dispatchNestedFling(0.0f, f4, true);
                            m2178j(i3);
                        }
                    }
                } else if (this.f3541e.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f3555s = -1;
                this.f3548l = false;
                VelocityTracker velocityTracker2 = this.f3549m;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f3549m = null;
                }
                m2190w(0);
                this.f3542f.onRelease();
                this.f3543g.onRelease();
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f3555s);
                if (findPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f3555s + " in onTouchEvent");
                } else {
                    int y3 = (int) motionEvent.getY(findPointerIndex);
                    int i4 = this.f3544h - y3;
                    float x3 = motionEvent.getX(findPointerIndex) / getWidth();
                    float height = i4 / getHeight();
                    if (AbstractC0730a.m1597y(edgeEffect2) != 0.0f) {
                        float f5 = -AbstractC0730a.m1564K(edgeEffect2, -height, x3);
                        if (AbstractC0730a.m1597y(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                        f3 = f5;
                    } else if (AbstractC0730a.m1597y(edgeEffect) != 0.0f) {
                        float m1564K = AbstractC0730a.m1564K(edgeEffect, height, 1.0f - x3);
                        if (AbstractC0730a.m1597y(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                        f3 = m1564K;
                    }
                    int round = Math.round(f3 * getHeight());
                    if (round != 0) {
                        invalidate();
                    }
                    int i5 = i4 - round;
                    if (!this.f3548l && Math.abs(i5) > this.f3552p) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f3548l = true;
                        i5 = i5 > 0 ? i5 - this.f3552p : i5 + this.f3552p;
                    }
                    if (this.f3548l) {
                        int m2186s = m2186s(i5, (int) motionEvent.getX(findPointerIndex), 0, false);
                        this.f3544h = y3 - m2186s;
                        this.f3558v += m2186s;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f3548l && getChildCount() > 0 && this.f3541e.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f3555s = -1;
                this.f3548l = false;
                VelocityTracker velocityTracker3 = this.f3549m;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f3549m = null;
                }
                m2190w(0);
                this.f3542f.onRelease();
                this.f3543g.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f3544h = (int) motionEvent.getY(actionIndex);
                this.f3555s = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m2182o(motionEvent);
                this.f3544h = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f3555s));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f3548l && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f3541e.isFinished()) {
                this.f3541e.abortAnimation();
                m2190w(1);
            }
            int y4 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f3544h = y4;
            this.f3555s = pointerId;
            c0553l.m1294g(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f3549m;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    /* renamed from: p */
    public final boolean m2183p(int i, int i3, int i4, int i5) {
        boolean z2;
        boolean z3;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i6 = i4 + i;
        if (i3 <= 0 && i3 >= 0) {
            z2 = false;
        } else {
            i3 = 0;
            z2 = true;
        }
        if (i6 <= i5) {
            if (i6 >= 0) {
                i5 = i6;
                z3 = false;
                if (z3 && !this.f3562z.m1293f(1)) {
                    this.f3541e.springBack(i3, i5, 0, 0, 0, getScrollRange());
                }
                super.scrollTo(i3, i5);
                return z2 || z3;
            }
            i5 = 0;
        }
        z3 = true;
        if (z3) {
            this.f3541e.springBack(i3, i5, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i3, i5);
        if (z2) {
            return true;
        }
    }

    /* renamed from: q */
    public final void m2184q(int i) {
        boolean z2 = i == 130;
        int height = getHeight();
        Rect rect = this.f3540d;
        if (z2) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i3 = rect.top;
        int i4 = height + i3;
        rect.bottom = i4;
        m2185r(i, i3, i4);
    }

    /* renamed from: r */
    public final boolean m2185r(int i, int i3, int i4) {
        boolean z2;
        int height = getHeight();
        int scrollY = getScrollY();
        int i5 = height + scrollY;
        boolean z3 = i == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z4 = false;
        for (int i6 = 0; i6 < size; i6++) {
            View view2 = focusables.get(i6);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i3 < bottom && top < i4) {
                boolean z5 = i3 < top && bottom < i4;
                if (view == null) {
                    view = view2;
                    z4 = z5;
                } else {
                    boolean z6 = (z3 && top < view.getTop()) || (!z3 && bottom > view.getBottom());
                    if (z4) {
                        if (z5) {
                            if (!z6) {
                            }
                            view = view2;
                        }
                    } else if (z5) {
                        view = view2;
                        z4 = true;
                    } else {
                        if (!z6) {
                        }
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i3 < scrollY || i4 > i5) {
            m2186s(z3 ? i3 - scrollY : i4 - i5, 0, 1, true);
            z2 = true;
        } else {
            z2 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i);
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f3545i) {
            this.f3547k = view2;
        } else {
            Rect rect = this.f3540d;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int m2176h = m2176h(rect);
            if (m2176h != 0) {
                scrollBy(0, m2176h);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int m2176h = m2176h(rect);
        boolean z3 = m2176h != 0;
        if (z3) {
            if (z2) {
                scrollBy(0, m2176h);
            } else {
                m2188u(0, m2176h, false);
            }
        }
        return z3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        VelocityTracker velocityTracker;
        if (z2 && (velocityTracker = this.f3549m) != null) {
            velocityTracker.recycle();
            this.f3549m = null;
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f3545i = true;
        super.requestLayout();
    }

    /* renamed from: s */
    public final int m2186s(int i, int i3, int i4, boolean z2) {
        int i5;
        int i6;
        boolean z3;
        VelocityTracker velocityTracker;
        C0553l c0553l = this.f3562z;
        if (i4 == 1) {
            c0553l.m1294g(2, i4);
        }
        boolean m1290c = this.f3562z.m1290c(0, i, this.f3557u, this.f3556t, i4);
        int[] iArr = this.f3557u;
        int[] iArr2 = this.f3556t;
        if (m1290c) {
            i5 = i - iArr[1];
            i6 = iArr2[1];
        } else {
            i5 = i;
            i6 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z4 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z2;
        boolean z5 = m2183p(i5, 0, scrollY, scrollRange) && !c0553l.m1293f(i4);
        int scrollY2 = getScrollY() - scrollY;
        iArr[1] = 0;
        this.f3562z.m1291d(0, scrollY2, 0, i5 - scrollY2, this.f3556t, i4, iArr);
        int i7 = i6 + iArr2[1];
        int i8 = i5 - iArr[1];
        int i9 = scrollY + i8;
        EdgeEffect edgeEffect = this.f3543g;
        EdgeEffect edgeEffect2 = this.f3542f;
        if (i9 < 0) {
            if (z4) {
                AbstractC0730a.m1564K(edgeEffect2, (-i8) / getHeight(), i3 / getWidth());
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i9 > scrollRange && z4) {
            AbstractC0730a.m1564K(edgeEffect, i8 / getHeight(), 1.0f - (i3 / getWidth()));
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
        }
        if (edgeEffect2.isFinished() && edgeEffect.isFinished()) {
            z3 = z5;
        } else {
            postInvalidateOnAnimation();
            z3 = false;
        }
        if (z3 && i4 == 0 && (velocityTracker = this.f3549m) != null) {
            velocityTracker.clear();
        }
        if (i4 == 1) {
            m2190w(i4);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i7;
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i3) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i < 0) {
                i = 0;
            } else if (width + i > width2) {
                i = width2 - width;
            }
            if (height >= height2 || i3 < 0) {
                i3 = 0;
            } else if (height + i3 > height2) {
                i3 = height2 - height;
            }
            if (i == getScrollX() && i3 == getScrollY()) {
                return;
            }
            super.scrollTo(i, i3);
        }
    }

    public void setFillViewport(boolean z2) {
        if (z2 != this.f3550n) {
            this.f3550n = z2;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z2) {
        C0553l c0553l = this.f3562z;
        if (c0553l.f1987d) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            AbstractC0510E.m1167z(c0553l.f1986c);
        }
        c0553l.f1987d = z2;
    }

    public void setOnScrollChangeListener(InterfaceC0785j interfaceC0785j) {
    }

    public void setSmoothScrollingEnabled(boolean z2) {
        this.f3551o = z2;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return this.f3562z.m1294g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        m2190w(0);
    }

    /* renamed from: t */
    public final boolean m2187t(EdgeEffect edgeEffect, int i) {
        if (i > 0) {
            return true;
        }
        float m1597y = AbstractC0730a.m1597y(edgeEffect) * getHeight();
        float abs = Math.abs(-i) * 0.35f;
        float f3 = this.f3538b * 0.015f;
        double log = Math.log(abs / f3);
        double d3 = f3533C;
        return ((float) (Math.exp((d3 / (d3 - 1.0d)) * log) * ((double) f3))) < m1597y;
    }

    /* renamed from: u */
    public final void m2188u(int i, int i3, boolean z2) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f3539c > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f3541e.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i3 + scrollY, Math.max(0, height - height2))) - scrollY, 250);
            if (z2) {
                this.f3562z.m1294g(2, 1);
            } else {
                m2190w(1);
            }
            this.f3559w = getScrollY();
            postInvalidateOnAnimation();
        } else {
            if (!this.f3541e.isFinished()) {
                this.f3541e.abortAnimation();
                m2190w(1);
            }
            scrollBy(i, i3);
        }
        this.f3539c = AnimationUtils.currentAnimationTimeMillis();
    }

    /* renamed from: v */
    public final boolean m2189v(MotionEvent motionEvent) {
        boolean z2;
        EdgeEffect edgeEffect = this.f3542f;
        if (AbstractC0730a.m1597y(edgeEffect) != 0.0f) {
            AbstractC0730a.m1564K(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z2 = true;
        } else {
            z2 = false;
        }
        EdgeEffect edgeEffect2 = this.f3543g;
        if (AbstractC0730a.m1597y(edgeEffect2) == 0.0f) {
            return z2;
        }
        AbstractC0730a.m1564K(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    /* renamed from: w */
    public final void m2190w(int i) {
        this.f3562z.m1295h(i);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
