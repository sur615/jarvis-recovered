package p141n;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.jarvis.assistant.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import p017E0.RunnableC0181h;
import p028H.AbstractC0265a;
import p077V.ViewOnTouchListenerC0782g;

/* renamed from: n.r0 */
/* loaded from: classes.dex */
public class C1855r0 extends ListView {

    /* renamed from: b */
    public final Rect f6415b;

    /* renamed from: c */
    public int f6416c;

    /* renamed from: d */
    public int f6417d;

    /* renamed from: e */
    public int f6418e;

    /* renamed from: f */
    public int f6419f;

    /* renamed from: g */
    public int f6420g;

    /* renamed from: h */
    public C1851p0 f6421h;

    /* renamed from: i */
    public boolean f6422i;

    /* renamed from: j */
    public final boolean f6423j;

    /* renamed from: k */
    public boolean f6424k;

    /* renamed from: l */
    public ViewOnTouchListenerC0782g f6425l;

    /* renamed from: m */
    public RunnableC0181h f6426m;

    public C1855r0(Context context, boolean z2) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f6415b = new Rect();
        this.f6416c = 0;
        this.f6417d = 0;
        this.f6418e = 0;
        this.f6419f = 0;
        this.f6423j = z2;
        setCacheColorHint(0);
    }

    /* renamed from: a */
    public final int m4111a(int i, int i3) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i4 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i5 = 0;
        View view = null;
        for (int i6 = 0; i6 < count; i6++) {
            int itemViewType = adapter.getItemViewType(i6);
            if (itemViewType != i5) {
                view = null;
                i5 = itemViewType;
            }
            view = adapter.getView(i6, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i7 = layoutParams.height;
            view.measure(i, i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i6 > 0) {
                i4 += dividerHeight;
            }
            i4 += view.getMeasuredHeight();
            if (i4 >= i3) {
                return i3;
            }
        }
        return i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0148 A[ADDED_TO_REGION] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m4112b(MotionEvent motionEvent, int i) {
        boolean z2;
        boolean z3;
        View childAt;
        View childAt2;
        int actionMasked = motionEvent.getActionMasked();
        boolean z4 = false;
        if (actionMasked == 1) {
            z2 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z2 = true;
                    if (z2 || z4) {
                        this.f6424k = false;
                        setPressed(false);
                        drawableStateChanged();
                        childAt2 = getChildAt(this.f6420g - getFirstVisiblePosition());
                        if (childAt2 != null) {
                            childAt2.setPressed(false);
                        }
                    }
                    if (z2) {
                        ViewOnTouchListenerC0782g viewOnTouchListenerC0782g = this.f6425l;
                        if (viewOnTouchListenerC0782g != null) {
                            if (viewOnTouchListenerC0782g.f2595q) {
                                viewOnTouchListenerC0782g.m1683d();
                            }
                            viewOnTouchListenerC0782g.f2595q = false;
                        }
                    } else {
                        if (this.f6425l == null) {
                            this.f6425l = new ViewOnTouchListenerC0782g(this);
                        }
                        ViewOnTouchListenerC0782g viewOnTouchListenerC0782g2 = this.f6425l;
                        boolean z5 = viewOnTouchListenerC0782g2.f2595q;
                        viewOnTouchListenerC0782g2.f2595q = true;
                        viewOnTouchListenerC0782g2.onTouch(this, motionEvent);
                    }
                    return z2;
                }
                z2 = false;
                if (z2) {
                }
                this.f6424k = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f6420g - getFirstVisiblePosition());
                if (childAt2 != null) {
                }
                if (z2) {
                }
                return z2;
            }
            z2 = true;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i);
        if (findPointerIndex >= 0) {
            int x3 = (int) motionEvent.getX(findPointerIndex);
            int y3 = (int) motionEvent.getY(findPointerIndex);
            int pointToPosition = pointToPosition(x3, y3);
            if (pointToPosition == -1) {
                z4 = true;
            } else {
                View childAt3 = getChildAt(pointToPosition - getFirstVisiblePosition());
                float f3 = x3;
                float f4 = y3;
                this.f6424k = true;
                int i3 = Build.VERSION.SDK_INT;
                AbstractC1845m0.m4104a(this, f3, f4);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i4 = this.f6420g;
                if (i4 != -1 && (childAt = getChildAt(i4 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f6420g = pointToPosition;
                AbstractC1845m0.m4104a(childAt3, f3 - childAt3.getLeft(), f4 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z6 = (selector == null || pointToPosition == -1) ? false : true;
                if (z6) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f6415b;
                rect.set(left, top, right, bottom);
                rect.left -= this.f6416c;
                rect.top -= this.f6417d;
                rect.right += this.f6418e;
                rect.bottom += this.f6419f;
                if (i3 >= 33) {
                    z3 = AbstractC1849o0.m4105a(this);
                } else {
                    Field field = AbstractC1853q0.f6410a;
                    if (field != null) {
                        try {
                            z3 = field.getBoolean(this);
                        } catch (IllegalAccessException e) {
                            e.printStackTrace();
                        }
                    }
                    z3 = false;
                }
                if (childAt3.isEnabled() != z3) {
                    boolean z7 = !z3;
                    if (Build.VERSION.SDK_INT >= 33) {
                        AbstractC1849o0.m4106b(this, z7);
                    } else {
                        Field field2 = AbstractC1853q0.f6410a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z7));
                            } catch (IllegalAccessException e3) {
                                e3.printStackTrace();
                            }
                        }
                    }
                    if (pointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z6) {
                    float exactCenterX = rect.exactCenterX();
                    float exactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    AbstractC0265a.m672e(selector, exactCenterX, exactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && pointToPosition != -1) {
                    AbstractC0265a.m672e(selector2, f3, f4);
                }
                C1851p0 c1851p0 = this.f6421h;
                if (c1851p0 != null) {
                    c1851p0.f6405c = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, pointToPosition, getItemIdAtPosition(pointToPosition));
                }
                z2 = true;
                z4 = false;
            }
            if (z2) {
            }
            this.f6424k = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f6420g - getFirstVisiblePosition());
            if (childAt2 != null) {
            }
            if (z2) {
            }
            return z2;
        }
        z2 = false;
        if (z2) {
        }
        this.f6424k = false;
        setPressed(false);
        drawableStateChanged();
        childAt2 = getChildAt(this.f6420g - getFirstVisiblePosition());
        if (childAt2 != null) {
        }
        if (z2) {
        }
        return z2;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f6415b;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f6426m != null) {
            return;
        }
        super.drawableStateChanged();
        C1851p0 c1851p0 = this.f6421h;
        if (c1851p0 != null) {
            c1851p0.f6405c = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f6424k && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f6423j || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f6423j || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f6423j || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f6423j && this.f6422i) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f6426m = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f6426m == null) {
            RunnableC0181h runnableC0181h = new RunnableC0181h(10, this);
            this.f6426m = runnableC0181h;
            post(runnableC0181h);
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (pointToPosition != -1 && pointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i < 30 || !AbstractC1847n0.f6396d) {
                        setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                    } else {
                        try {
                            AbstractC1847n0.f6393a.invoke(this, Integer.valueOf(pointToPosition), childAt, Boolean.FALSE, -1, -1);
                            AbstractC1847n0.f6394b.invoke(this, Integer.valueOf(pointToPosition));
                            AbstractC1847n0.f6395c.invoke(this, Integer.valueOf(pointToPosition));
                        } catch (IllegalAccessException e) {
                            e.printStackTrace();
                        } catch (InvocationTargetException e3) {
                            e3.printStackTrace();
                        }
                    }
                }
                Drawable selector = getSelector();
                if (selector != null && this.f6424k && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
        } else {
            setSelection(-1);
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f6420g = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC0181h runnableC0181h = this.f6426m;
        if (runnableC0181h != null) {
            C1855r0 c1855r0 = (C1855r0) runnableC0181h.f661c;
            c1855r0.f6426m = null;
            c1855r0.removeCallbacks(runnableC0181h);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z2) {
        this.f6422i = z2;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C1851p0 c1851p0 = null;
        if (drawable != null) {
            C1851p0 c1851p02 = new C1851p0();
            Drawable drawable2 = c1851p02.f6404b;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            c1851p02.f6404b = drawable;
            drawable.setCallback(c1851p02);
            c1851p02.f6405c = true;
            c1851p0 = c1851p02;
        }
        this.f6421h = c1851p0;
        super.setSelector(c1851p0);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f6416c = rect.left;
        this.f6417d = rect.top;
        this.f6418e = rect.right;
        this.f6419f = rect.bottom;
    }
}
