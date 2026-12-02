package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.jarvis.assistant.R;
import p017E0.ViewOnClickListenerC0183j;
import p040K2.AbstractC0415l;
import p055P.AbstractC0521P;
import p055P.C0529Y;
import p116g.AbstractC1399a;
import p134l.AbstractC1562a;
import p138m.InterfaceC1651A;
import p138m.MenuC1668m;
import p141n.AbstractC1835h1;
import p141n.C1812a;
import p141n.C1830g;
import p141n.C1840k;

/* loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* renamed from: b */
    public final C1812a f3304b;

    /* renamed from: c */
    public final Context f3305c;

    /* renamed from: d */
    public ActionMenuView f3306d;

    /* renamed from: e */
    public C1840k f3307e;

    /* renamed from: f */
    public int f3308f;

    /* renamed from: g */
    public C0529Y f3309g;

    /* renamed from: h */
    public boolean f3310h;

    /* renamed from: i */
    public boolean f3311i;

    /* renamed from: j */
    public CharSequence f3312j;

    /* renamed from: k */
    public CharSequence f3313k;

    /* renamed from: l */
    public View f3314l;

    /* renamed from: m */
    public View f3315m;

    /* renamed from: n */
    public View f3316n;

    /* renamed from: o */
    public LinearLayout f3317o;

    /* renamed from: p */
    public TextView f3318p;

    /* renamed from: q */
    public TextView f3319q;

    /* renamed from: r */
    public final int f3320r;

    /* renamed from: s */
    public final int f3321s;

    /* renamed from: t */
    public boolean f3322t;

    /* renamed from: u */
    public final int f3323u;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.actionModeStyle);
        int resourceId;
        this.f3304b = new C1812a(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f3305c = context;
        } else {
            this.f3305c = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1399a.f5106d, R.attr.actionModeStyle, 0);
        setBackground((!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) ? obtainStyledAttributes.getDrawable(0) : AbstractC0415l.m962d0(context, resourceId));
        this.f3320r = obtainStyledAttributes.getResourceId(5, 0);
        this.f3321s = obtainStyledAttributes.getResourceId(4, 0);
        this.f3308f = obtainStyledAttributes.getLayoutDimension(3, 0);
        this.f3323u = obtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: f */
    public static int m2101f(View view, int i, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i3);
        return Math.max(0, i - view.getMeasuredWidth());
    }

    /* renamed from: g */
    public static int m2102g(View view, int i, int i3, int i4, boolean z2) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i5 = ((i4 - measuredHeight) / 2) + i3;
        if (z2) {
            view.layout(i - measuredWidth, i5, i, measuredHeight + i5);
        } else {
            view.layout(i, i5, i + measuredWidth, measuredHeight + i5);
        }
        return z2 ? -measuredWidth : measuredWidth;
    }

    /* renamed from: c */
    public final void m2103c(AbstractC1562a abstractC1562a) {
        View view = this.f3314l;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.f3323u, (ViewGroup) this, false);
            this.f3314l = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f3314l);
        }
        View findViewById = this.f3314l.findViewById(R.id.action_mode_close_button);
        this.f3315m = findViewById;
        findViewById.setOnClickListener(new ViewOnClickListenerC0183j(3, abstractC1562a));
        MenuC1668m mo3359d = abstractC1562a.mo3359d();
        C1840k c1840k = this.f3307e;
        if (c1840k != null) {
            c1840k.m4097e();
            C1830g c1830g = c1840k.f6380u;
            if (c1830g != null && c1830g.m3776b()) {
                c1830g.f6118i.dismiss();
            }
        }
        C1840k c1840k2 = new C1840k(getContext());
        this.f3307e = c1840k2;
        c1840k2.f6372m = true;
        c1840k2.f6373n = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        mo3359d.m3754b(this.f3307e, this.f3305c);
        C1840k c1840k3 = this.f3307e;
        InterfaceC1651A interfaceC1651A = c1840k3.f6368i;
        if (interfaceC1651A == null) {
            InterfaceC1651A interfaceC1651A2 = (InterfaceC1651A) c1840k3.f6364e.inflate(c1840k3.f6366g, (ViewGroup) this, false);
            c1840k3.f6368i = interfaceC1651A2;
            interfaceC1651A2.mo2097a(c1840k3.f6363d);
            c1840k3.mo3723h();
        }
        InterfaceC1651A interfaceC1651A3 = c1840k3.f6368i;
        if (interfaceC1651A != interfaceC1651A3) {
            ((ActionMenuView) interfaceC1651A3).setPresenter(c1840k3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) interfaceC1651A3;
        this.f3306d = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f3306d, layoutParams);
    }

    /* renamed from: d */
    public final void m2104d() {
        if (this.f3317o == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f3317o = linearLayout;
            this.f3318p = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f3319q = (TextView) this.f3317o.findViewById(R.id.action_bar_subtitle);
            int i = this.f3320r;
            if (i != 0) {
                this.f3318p.setTextAppearance(getContext(), i);
            }
            int i3 = this.f3321s;
            if (i3 != 0) {
                this.f3319q.setTextAppearance(getContext(), i3);
            }
        }
        this.f3318p.setText(this.f3312j);
        this.f3319q.setText(this.f3313k);
        boolean isEmpty = TextUtils.isEmpty(this.f3312j);
        boolean isEmpty2 = TextUtils.isEmpty(this.f3313k);
        this.f3319q.setVisibility(!isEmpty2 ? 0 : 8);
        this.f3317o.setVisibility((isEmpty && isEmpty2) ? 8 : 0);
        if (this.f3317o.getParent() == null) {
            addView(this.f3317o);
        }
    }

    /* renamed from: e */
    public final void m2105e() {
        removeAllViews();
        this.f3316n = null;
        this.f3306d = null;
        this.f3307e = null;
        View view = this.f3315m;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f3309g != null ? this.f3304b.f6305b : getVisibility();
    }

    public int getContentHeight() {
        return this.f3308f;
    }

    public CharSequence getSubtitle() {
        return this.f3313k;
    }

    public CharSequence getTitle() {
        return this.f3312j;
    }

    @Override // android.view.View
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i) {
        if (i != getVisibility()) {
            C0529Y c0529y = this.f3309g;
            if (c0529y != null) {
                c0529y.m1240b();
            }
            super.setVisibility(i);
        }
    }

    /* renamed from: i */
    public final C0529Y m2107i(int i, long j) {
        C0529Y c0529y = this.f3309g;
        if (c0529y != null) {
            c0529y.m1240b();
        }
        C1812a c1812a = this.f3304b;
        if (i != 0) {
            C0529Y m1213a = AbstractC0521P.m1213a(this);
            m1213a.m1239a(0.0f);
            m1213a.m1241c(j);
            c1812a.f6306c.f3309g = m1213a;
            c1812a.f6305b = i;
            m1213a.m1242d(c1812a);
            return m1213a;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C0529Y m1213a2 = AbstractC0521P.m1213a(this);
        m1213a2.m1239a(1.0f);
        m1213a2.m1241c(j);
        c1812a.f6306c.f3309g = m1213a2;
        c1812a.f6305b = i;
        m1213a2.m1242d(c1812a);
        return m1213a2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC1399a.f5103a, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
        C1840k c1840k = this.f3307e;
        if (c1840k != null) {
            Configuration configuration2 = c1840k.f6362c.getResources().getConfiguration();
            int i = configuration2.screenWidthDp;
            int i3 = configuration2.screenHeightDp;
            c1840k.f6376q = (configuration2.smallestScreenWidthDp > 600 || i > 600 || (i > 960 && i3 > 720) || (i > 720 && i3 > 960)) ? 5 : (i >= 500 || (i > 640 && i3 > 480) || (i > 480 && i3 > 640)) ? 4 : i >= 360 ? 3 : 2;
            MenuC1668m menuC1668m = c1840k.f6363d;
            if (menuC1668m != null) {
                menuC1668m.m3760p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1840k c1840k = this.f3307e;
        if (c1840k != null) {
            c1840k.m4097e();
            C1830g c1830g = this.f3307e.f6380u;
            if (c1830g == null || !c1830g.m3776b()) {
                return;
            }
            c1830g.f6118i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f3311i = false;
        }
        if (!this.f3311i) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f3311i = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f3311i = false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        boolean z3 = AbstractC1835h1.f6349a;
        boolean z4 = getLayoutDirection() == 1;
        int paddingRight = z4 ? (i4 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i5 - i3) - getPaddingTop()) - getPaddingBottom();
        View view = this.f3314l;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f3314l.getLayoutParams();
            int i6 = z4 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i7 = z4 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i8 = z4 ? paddingRight - i6 : paddingRight + i6;
            int m2102g = m2102g(this.f3314l, i8, paddingTop, paddingTop2, z4) + i8;
            paddingRight = z4 ? m2102g - i7 : m2102g + i7;
        }
        LinearLayout linearLayout = this.f3317o;
        if (linearLayout != null && this.f3316n == null && linearLayout.getVisibility() != 8) {
            paddingRight += m2102g(this.f3317o, paddingRight, paddingTop, paddingTop2, z4);
        }
        View view2 = this.f3316n;
        if (view2 != null) {
            m2102g(view2, paddingRight, paddingTop, paddingTop2, z4);
        }
        int paddingLeft = z4 ? getPaddingLeft() : (i4 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.f3306d;
        if (actionMenuView != null) {
            m2102g(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z4);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i3) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i3) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.f3308f;
        if (i4 <= 0) {
            i4 = View.MeasureSpec.getSize(i3);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int i5 = i4 - paddingBottom;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE);
        View view = this.f3314l;
        if (view != null) {
            int m2101f = m2101f(view, paddingLeft, makeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f3314l.getLayoutParams();
            paddingLeft = m2101f - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f3306d;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = m2101f(this.f3306d, paddingLeft, makeMeasureSpec);
        }
        LinearLayout linearLayout = this.f3317o;
        if (linearLayout != null && this.f3316n == null) {
            if (this.f3322t) {
                this.f3317o.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                int measuredWidth = this.f3317o.getMeasuredWidth();
                boolean z2 = measuredWidth <= paddingLeft;
                if (z2) {
                    paddingLeft -= measuredWidth;
                }
                this.f3317o.setVisibility(z2 ? 0 : 8);
            } else {
                paddingLeft = m2101f(linearLayout, paddingLeft, makeMeasureSpec);
            }
        }
        View view2 = this.f3316n;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i6 = layoutParams.width;
            int i7 = i6 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i6 >= 0) {
                paddingLeft = Math.min(i6, paddingLeft);
            }
            int i8 = layoutParams.height;
            int i9 = i8 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i8 >= 0) {
                i5 = Math.min(i8, i5);
            }
            this.f3316n.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i7), View.MeasureSpec.makeMeasureSpec(i5, i9));
        }
        if (this.f3308f > 0) {
            setMeasuredDimension(size, i4);
            return;
        }
        int childCount = getChildCount();
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            int measuredHeight = getChildAt(i11).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i10) {
                i10 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i10);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3310h = false;
        }
        if (!this.f3310h) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f3310h = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f3310h = false;
        }
        return true;
    }

    public void setContentHeight(int i) {
        this.f3308f = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f3316n;
        if (view2 != null) {
            removeView(view2);
        }
        this.f3316n = view;
        if (view != null && (linearLayout = this.f3317o) != null) {
            removeView(linearLayout);
            this.f3317o = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f3313k = charSequence;
        m2104d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f3312j = charSequence;
        m2104d();
        AbstractC0521P.m1225m(this, charSequence);
    }

    public void setTitleOptional(boolean z2) {
        if (z2 != this.f3322t) {
            requestLayout();
        }
        this.f3322t = z2;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
