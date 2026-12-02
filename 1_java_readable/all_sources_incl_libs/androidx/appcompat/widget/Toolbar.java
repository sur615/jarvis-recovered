package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.jarvis.assistant.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p017E0.RunnableC0181h;
import p017E0.ViewOnClickListenerC0183j;
import p026G1.C0247h;
import p040K2.AbstractC0415l;
import p055P.AbstractC0521P;
import p106d0.C1330B;
import p116g.AbstractC1399a;
import p134l.C1569h;
import p138m.C1670o;
import p138m.MenuC1668m;
import p141n.AbstractC1805W0;
import p141n.AbstractC1823d1;
import p141n.AbstractC1835h1;
import p141n.C1788N0;
import p141n.C1803V0;
import p141n.C1807X0;
import p141n.C1809Y0;
import p141n.C1810Z;
import p141n.C1814a1;
import p141n.C1820c1;
import p141n.C1840k;
import p141n.C1864w;
import p141n.C1866x;
import p141n.InterfaceC1811Z0;
import p141n.InterfaceC1837i0;
import p141n.RunnableC1801U0;
import p141n.ViewOnClickListenerC1817b1;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* renamed from: A */
    public ColorStateList f3426A;

    /* renamed from: B */
    public ColorStateList f3427B;

    /* renamed from: C */
    public boolean f3428C;

    /* renamed from: D */
    public boolean f3429D;

    /* renamed from: E */
    public final ArrayList f3430E;

    /* renamed from: F */
    public final ArrayList f3431F;

    /* renamed from: G */
    public final int[] f3432G;

    /* renamed from: H */
    public final C0247h f3433H;

    /* renamed from: I */
    public ArrayList f3434I;

    /* renamed from: J */
    public final C1803V0 f3435J;

    /* renamed from: K */
    public C1820c1 f3436K;

    /* renamed from: L */
    public C1840k f3437L;

    /* renamed from: M */
    public C1807X0 f3438M;

    /* renamed from: N */
    public boolean f3439N;

    /* renamed from: O */
    public OnBackInvokedCallback f3440O;

    /* renamed from: P */
    public OnBackInvokedDispatcher f3441P;

    /* renamed from: Q */
    public boolean f3442Q;

    /* renamed from: R */
    public final RunnableC0181h f3443R;

    /* renamed from: b */
    public ActionMenuView f3444b;

    /* renamed from: c */
    public C1810Z f3445c;

    /* renamed from: d */
    public C1810Z f3446d;

    /* renamed from: e */
    public C1864w f3447e;

    /* renamed from: f */
    public C1866x f3448f;

    /* renamed from: g */
    public final Drawable f3449g;

    /* renamed from: h */
    public final CharSequence f3450h;

    /* renamed from: i */
    public C1864w f3451i;

    /* renamed from: j */
    public View f3452j;

    /* renamed from: k */
    public Context f3453k;

    /* renamed from: l */
    public int f3454l;

    /* renamed from: m */
    public int f3455m;

    /* renamed from: n */
    public int f3456n;

    /* renamed from: o */
    public final int f3457o;

    /* renamed from: p */
    public final int f3458p;

    /* renamed from: q */
    public int f3459q;

    /* renamed from: r */
    public int f3460r;

    /* renamed from: s */
    public int f3461s;

    /* renamed from: t */
    public int f3462t;

    /* renamed from: u */
    public C1788N0 f3463u;

    /* renamed from: v */
    public int f3464v;

    /* renamed from: w */
    public int f3465w;

    /* renamed from: x */
    public final int f3466x;

    /* renamed from: y */
    public CharSequence f3467y;

    /* renamed from: z */
    public CharSequence f3468z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C1569h(getContext());
    }

    /* renamed from: h */
    public static C1809Y0 m2125h() {
        C1809Y0 c1809y0 = new C1809Y0(-2, -2);
        c1809y0.f6296b = 0;
        c1809y0.f6295a = 8388627;
        return c1809y0;
    }

    /* renamed from: i */
    public static C1809Y0 m2126i(ViewGroup.LayoutParams layoutParams) {
        boolean z2 = layoutParams instanceof C1809Y0;
        if (z2) {
            C1809Y0 c1809y0 = (C1809Y0) layoutParams;
            C1809Y0 c1809y02 = new C1809Y0(c1809y0);
            c1809y02.f6296b = 0;
            c1809y02.f6296b = c1809y0.f6296b;
            return c1809y02;
        }
        if (z2) {
            C1809Y0 c1809y03 = new C1809Y0((C1809Y0) layoutParams);
            c1809y03.f6296b = 0;
            return c1809y03;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            C1809Y0 c1809y04 = new C1809Y0(layoutParams);
            c1809y04.f6296b = 0;
            return c1809y04;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        C1809Y0 c1809y05 = new C1809Y0(marginLayoutParams);
        c1809y05.f6296b = 0;
        ((ViewGroup.MarginLayoutParams) c1809y05).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) c1809y05).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) c1809y05).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) c1809y05).bottomMargin = marginLayoutParams.bottomMargin;
        return c1809y05;
    }

    /* renamed from: k */
    public static int m2127k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    /* renamed from: l */
    public static int m2128l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: a */
    public final void m2129a(ArrayList arrayList, int i) {
        boolean z2 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z2) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                C1809Y0 c1809y0 = (C1809Y0) childAt.getLayoutParams();
                if (c1809y0.f6296b == 0 && m2144t(childAt)) {
                    int i4 = c1809y0.f6295a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i4, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            View childAt2 = getChildAt(i5);
            C1809Y0 c1809y02 = (C1809Y0) childAt2.getLayoutParams();
            if (c1809y02.f6296b == 0 && m2144t(childAt2)) {
                int i6 = c1809y02.f6295a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i6, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    /* renamed from: b */
    public final void m2130b(View view, boolean z2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C1809Y0 m2125h = layoutParams == null ? m2125h() : !checkLayoutParams(layoutParams) ? m2126i(layoutParams) : (C1809Y0) layoutParams;
        m2125h.f6296b = 1;
        if (!z2 || this.f3452j == null) {
            addView(view, m2125h);
        } else {
            view.setLayoutParams(m2125h);
            this.f3431F.add(view);
        }
    }

    /* renamed from: c */
    public final void m2131c() {
        if (this.f3451i == null) {
            C1864w c1864w = new C1864w(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f3451i = c1864w;
            c1864w.setImageDrawable(this.f3449g);
            this.f3451i.setContentDescription(this.f3450h);
            C1809Y0 m2125h = m2125h();
            m2125h.f6295a = (this.f3457o & 112) | 8388611;
            m2125h.f6296b = 2;
            this.f3451i.setLayoutParams(m2125h);
            this.f3451i.setOnClickListener(new ViewOnClickListenerC0183j(4, this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C1809Y0);
    }

    /* renamed from: d */
    public final void m2132d() {
        if (this.f3463u == null) {
            C1788N0 c1788n0 = new C1788N0();
            c1788n0.f6244a = 0;
            c1788n0.f6245b = 0;
            c1788n0.f6246c = Integer.MIN_VALUE;
            c1788n0.f6247d = Integer.MIN_VALUE;
            c1788n0.f6248e = 0;
            c1788n0.f6249f = 0;
            c1788n0.f6250g = false;
            c1788n0.f6251h = false;
            this.f3463u = c1788n0;
        }
    }

    /* renamed from: e */
    public final void m2133e() {
        m2134f();
        ActionMenuView actionMenuView = this.f3444b;
        if (actionMenuView.f3356q == null) {
            MenuC1668m menuC1668m = (MenuC1668m) actionMenuView.getMenu();
            if (this.f3438M == null) {
                this.f3438M = new C1807X0(this);
            }
            this.f3444b.setExpandedActionViewsExclusive(true);
            menuC1668m.m3754b(this.f3438M, this.f3453k);
            m2145u();
        }
    }

    /* renamed from: f */
    public final void m2134f() {
        if (this.f3444b == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f3444b = actionMenuView;
            actionMenuView.setPopupTheme(this.f3454l);
            this.f3444b.setOnMenuItemClickListener(this.f3435J);
            ActionMenuView actionMenuView2 = this.f3444b;
            C1803V0 c1803v0 = new C1803V0(this);
            actionMenuView2.getClass();
            actionMenuView2.f3361v = c1803v0;
            C1809Y0 m2125h = m2125h();
            m2125h.f6295a = (this.f3457o & 112) | 8388613;
            this.f3444b.setLayoutParams(m2125h);
            m2130b(this.f3444b, false);
        }
    }

    /* renamed from: g */
    public final void m2135g() {
        if (this.f3447e == null) {
            this.f3447e = new C1864w(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            C1809Y0 m2125h = m2125h();
            m2125h.f6295a = (this.f3457o & 112) | 8388611;
            this.f3447e.setLayoutParams(m2125h);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m2125h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m2126i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C1864w c1864w = this.f3451i;
        if (c1864w != null) {
            return c1864w.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C1864w c1864w = this.f3451i;
        if (c1864w != null) {
            return c1864w.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C1788N0 c1788n0 = this.f3463u;
        if (c1788n0 != null) {
            return c1788n0.f6250g ? c1788n0.f6244a : c1788n0.f6245b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.f3465w;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C1788N0 c1788n0 = this.f3463u;
        if (c1788n0 != null) {
            return c1788n0.f6244a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C1788N0 c1788n0 = this.f3463u;
        if (c1788n0 != null) {
            return c1788n0.f6245b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C1788N0 c1788n0 = this.f3463u;
        if (c1788n0 != null) {
            return c1788n0.f6250g ? c1788n0.f6245b : c1788n0.f6244a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.f3464v;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuC1668m menuC1668m;
        ActionMenuView actionMenuView = this.f3444b;
        return (actionMenuView == null || (menuC1668m = actionMenuView.f3356q) == null || !menuC1668m.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f3465w, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f3464v, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C1866x c1866x = this.f3448f;
        if (c1866x != null) {
            return c1866x.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C1866x c1866x = this.f3448f;
        if (c1866x != null) {
            return c1866x.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m2133e();
        return this.f3444b.getMenu();
    }

    public View getNavButtonView() {
        return this.f3447e;
    }

    public CharSequence getNavigationContentDescription() {
        C1864w c1864w = this.f3447e;
        if (c1864w != null) {
            return c1864w.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C1864w c1864w = this.f3447e;
        if (c1864w != null) {
            return c1864w.getDrawable();
        }
        return null;
    }

    public C1840k getOuterActionMenuPresenter() {
        return this.f3437L;
    }

    public Drawable getOverflowIcon() {
        m2133e();
        return this.f3444b.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f3453k;
    }

    public int getPopupTheme() {
        return this.f3454l;
    }

    public CharSequence getSubtitle() {
        return this.f3468z;
    }

    public final TextView getSubtitleTextView() {
        return this.f3446d;
    }

    public CharSequence getTitle() {
        return this.f3467y;
    }

    public int getTitleMarginBottom() {
        return this.f3462t;
    }

    public int getTitleMarginEnd() {
        return this.f3460r;
    }

    public int getTitleMarginStart() {
        return this.f3459q;
    }

    public int getTitleMarginTop() {
        return this.f3461s;
    }

    public final TextView getTitleTextView() {
        return this.f3445c;
    }

    public InterfaceC1837i0 getWrapper() {
        Drawable drawable;
        if (this.f3436K == null) {
            C1820c1 c1820c1 = new C1820c1();
            c1820c1.f6327n = 0;
            c1820c1.f6314a = this;
            c1820c1.f6321h = getTitle();
            c1820c1.f6322i = getSubtitle();
            c1820c1.f6320g = c1820c1.f6321h != null;
            c1820c1.f6319f = getNavigationIcon();
            C0247h m589t = C0247h.m589t(getContext(), null, AbstractC1399a.f5103a, R.attr.actionBarStyle);
            c1820c1.f6328o = m589t.m601l(15);
            TypedArray typedArray = (TypedArray) m589t.f886c;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                c1820c1.f6320g = true;
                c1820c1.f6321h = text;
                if ((c1820c1.f6315b & 8) != 0) {
                    Toolbar toolbar = c1820c1.f6314a;
                    toolbar.setTitle(text);
                    if (c1820c1.f6320g) {
                        AbstractC0521P.m1225m(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                c1820c1.f6322i = text2;
                if ((c1820c1.f6315b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable m601l = m589t.m601l(20);
            if (m601l != null) {
                c1820c1.f6318e = m601l;
                c1820c1.m4082c();
            }
            Drawable m601l2 = m589t.m601l(17);
            if (m601l2 != null) {
                c1820c1.f6317d = m601l2;
                c1820c1.m4082c();
            }
            if (c1820c1.f6319f == null && (drawable = c1820c1.f6328o) != null) {
                c1820c1.f6319f = drawable;
                int i = c1820c1.f6315b & 4;
                Toolbar toolbar2 = c1820c1.f6314a;
                if (i != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            c1820c1.m4080a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View inflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = c1820c1.f6316c;
                if (view != null && (c1820c1.f6315b & 16) != 0) {
                    removeView(view);
                }
                c1820c1.f6316c = inflate;
                if (inflate != null && (c1820c1.f6315b & 16) != 0) {
                    addView(inflate);
                }
                c1820c1.m4080a(c1820c1.f6315b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int max = Math.max(dimensionPixelOffset, 0);
                int max2 = Math.max(dimensionPixelOffset2, 0);
                m2132d();
                this.f3463u.m4040a(max, max2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.f3455m = resourceId2;
                C1810Z c1810z = this.f3445c;
                if (c1810z != null) {
                    c1810z.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.f3456n = resourceId3;
                C1810Z c1810z2 = this.f3446d;
                if (c1810z2 != null) {
                    c1810z2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            m589t.m610w();
            if (R.string.abc_action_bar_up_description != c1820c1.f6327n) {
                c1820c1.f6327n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i3 = c1820c1.f6327n;
                    c1820c1.f6323j = i3 != 0 ? getContext().getString(i3) : null;
                    c1820c1.m4081b();
                }
            }
            c1820c1.f6323j = getNavigationContentDescription();
            setNavigationOnClickListener(new ViewOnClickListenerC1817b1(c1820c1));
            this.f3436K = c1820c1;
        }
        return this.f3436K;
    }

    /* renamed from: j */
    public final int m2136j(View view, int i) {
        C1809Y0 c1809y0 = (C1809Y0) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i3 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i4 = c1809y0.f6295a & 112;
        if (i4 != 16 && i4 != 48 && i4 != 80) {
            i4 = this.f3466x & 112;
        }
        if (i4 == 48) {
            return getPaddingTop() - i3;
        }
        if (i4 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c1809y0).bottomMargin) - i3;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i5 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i6 = ((ViewGroup.MarginLayoutParams) c1809y0).topMargin;
        if (i5 < i6) {
            i5 = i6;
        } else {
            int i7 = (((height - paddingBottom) - measuredHeight) - i5) - paddingTop;
            int i8 = ((ViewGroup.MarginLayoutParams) c1809y0).bottomMargin;
            if (i7 < i8) {
                i5 = Math.max(0, i5 - (i8 - i7));
            }
        }
        return paddingTop + i5;
    }

    /* renamed from: m */
    public void mo2137m(int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    /* renamed from: n */
    public final void m2138n() {
        Iterator it = this.f3434I.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it2 = ((CopyOnWriteArrayList) this.f3433H.f886c).iterator();
        while (it2.hasNext()) {
            ((C1330B) it2.next()).f4813a.m3204j();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f3434I = currentMenuItems2;
    }

    /* renamed from: o */
    public final boolean m2139o(View view) {
        return view.getParent() == this || this.f3431F.contains(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2145u();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f3443R);
        m2145u();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f3429D = false;
        }
        if (!this.f3429D) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f3429D = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f3429D = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0298 A[LOOP:0: B:40:0x0296->B:41:0x0298, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02b5 A[LOOP:1: B:44:0x02b3->B:45:0x02b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02d3 A[LOOP:2: B:48:0x02d1->B:49:0x02d3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0321 A[LOOP:3: B:57:0x031f->B:58:0x0321, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0221  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        int i6;
        int i7;
        boolean m2144t;
        boolean m2144t2;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z3;
        int i12;
        int i13;
        int i14;
        int paddingTop;
        int i15;
        int i16;
        int i17;
        int i18;
        int size;
        int i19;
        int i20;
        int size2;
        int i21;
        int size3;
        int i22;
        int i23;
        int i24;
        int size4;
        boolean z4 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i25 = width - paddingRight;
        int[] iArr = this.f3432G;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        int minimumHeight = getMinimumHeight();
        int min = minimumHeight >= 0 ? Math.min(minimumHeight, i5 - i3) : 0;
        if (!m2144t(this.f3447e)) {
            i6 = paddingLeft;
        } else {
            if (z4) {
                i7 = m2141q(this.f3447e, i25, min, iArr);
                i6 = paddingLeft;
                if (m2144t(this.f3451i)) {
                    if (z4) {
                        i7 = m2141q(this.f3451i, i7, min, iArr);
                    } else {
                        i6 = m2140p(this.f3451i, i6, min, iArr);
                    }
                }
                if (m2144t(this.f3444b)) {
                    if (z4) {
                        i6 = m2140p(this.f3444b, i6, min, iArr);
                    } else {
                        i7 = m2141q(this.f3444b, i7, min, iArr);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - i6);
                iArr[1] = Math.max(0, currentContentInsetRight - (i25 - i7));
                int max = Math.max(i6, currentContentInsetLeft);
                int min2 = Math.min(i7, i25 - currentContentInsetRight);
                if (m2144t(this.f3452j)) {
                    if (z4) {
                        min2 = m2141q(this.f3452j, min2, min, iArr);
                    } else {
                        max = m2140p(this.f3452j, max, min, iArr);
                    }
                }
                if (m2144t(this.f3448f)) {
                    if (z4) {
                        min2 = m2141q(this.f3448f, min2, min, iArr);
                    } else {
                        max = m2140p(this.f3448f, max, min, iArr);
                    }
                }
                m2144t = m2144t(this.f3445c);
                m2144t2 = m2144t(this.f3446d);
                if (m2144t) {
                    i8 = paddingRight;
                    i9 = 0;
                } else {
                    C1809Y0 c1809y0 = (C1809Y0) this.f3445c.getLayoutParams();
                    i8 = paddingRight;
                    i9 = ((ViewGroup.MarginLayoutParams) c1809y0).bottomMargin + this.f3445c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1809y0).topMargin;
                }
                if (m2144t2) {
                    i10 = width;
                } else {
                    C1809Y0 c1809y02 = (C1809Y0) this.f3446d.getLayoutParams();
                    i10 = width;
                    i9 += this.f3446d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1809y02).topMargin + ((ViewGroup.MarginLayoutParams) c1809y02).bottomMargin;
                }
                if (!m2144t || m2144t2) {
                    C1810Z c1810z = !m2144t ? this.f3445c : this.f3446d;
                    C1810Z c1810z2 = !m2144t2 ? this.f3446d : this.f3445c;
                    C1809Y0 c1809y03 = (C1809Y0) c1810z.getLayoutParams();
                    C1809Y0 c1809y04 = (C1809Y0) c1810z2.getLayoutParams();
                    if ((m2144t || this.f3445c.getMeasuredWidth() <= 0) && (!m2144t2 || this.f3446d.getMeasuredWidth() <= 0)) {
                        i11 = paddingLeft;
                        z3 = false;
                    } else {
                        i11 = paddingLeft;
                        z3 = true;
                    }
                    i12 = this.f3466x & 112;
                    i13 = min;
                    if (i12 != 48) {
                        i14 = max;
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c1809y03).topMargin + this.f3461s;
                    } else if (i12 != 80) {
                        int i26 = (((height - paddingTop2) - paddingBottom) - i9) / 2;
                        i14 = max;
                        int i27 = ((ViewGroup.MarginLayoutParams) c1809y03).topMargin + this.f3461s;
                        if (i26 < i27) {
                            i26 = i27;
                        } else {
                            int i28 = (((height - paddingBottom) - i9) - i26) - paddingTop2;
                            int i29 = ((ViewGroup.MarginLayoutParams) c1809y03).bottomMargin;
                            int i30 = this.f3462t;
                            if (i28 < i29 + i30) {
                                i26 = Math.max(0, i26 - ((((ViewGroup.MarginLayoutParams) c1809y04).bottomMargin + i30) - i28));
                            }
                        }
                        paddingTop = paddingTop2 + i26;
                    } else {
                        i14 = max;
                        paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c1809y04).bottomMargin) - this.f3462t) - i9;
                    }
                    if (z4) {
                        int i31 = (z3 ? this.f3459q : 0) - iArr[0];
                        max = Math.max(0, i31) + i14;
                        iArr[0] = Math.max(0, -i31);
                        if (m2144t) {
                            C1809Y0 c1809y05 = (C1809Y0) this.f3445c.getLayoutParams();
                            int measuredWidth = this.f3445c.getMeasuredWidth() + max;
                            int measuredHeight = this.f3445c.getMeasuredHeight() + paddingTop;
                            this.f3445c.layout(max, paddingTop, measuredWidth, measuredHeight);
                            i15 = measuredWidth + this.f3460r;
                            paddingTop = measuredHeight + ((ViewGroup.MarginLayoutParams) c1809y05).bottomMargin;
                        } else {
                            i15 = max;
                        }
                        if (m2144t2) {
                            int i32 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C1809Y0) this.f3446d.getLayoutParams())).topMargin;
                            int measuredWidth2 = this.f3446d.getMeasuredWidth() + max;
                            this.f3446d.layout(max, i32, measuredWidth2, this.f3446d.getMeasuredHeight() + i32);
                            i16 = measuredWidth2 + this.f3460r;
                        } else {
                            i16 = max;
                        }
                        if (z3) {
                            max = Math.max(i15, i16);
                        }
                    } else {
                        int i33 = (z3 ? this.f3459q : 0) - iArr[1];
                        min2 -= Math.max(0, i33);
                        iArr[1] = Math.max(0, -i33);
                        if (m2144t) {
                            C1809Y0 c1809y06 = (C1809Y0) this.f3445c.getLayoutParams();
                            int measuredWidth3 = min2 - this.f3445c.getMeasuredWidth();
                            int measuredHeight2 = this.f3445c.getMeasuredHeight() + paddingTop;
                            this.f3445c.layout(measuredWidth3, paddingTop, min2, measuredHeight2);
                            i17 = measuredWidth3 - this.f3460r;
                            paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) c1809y06).bottomMargin;
                        } else {
                            i17 = min2;
                        }
                        if (m2144t2) {
                            int i34 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C1809Y0) this.f3446d.getLayoutParams())).topMargin;
                            this.f3446d.layout(min2 - this.f3446d.getMeasuredWidth(), i34, min2, this.f3446d.getMeasuredHeight() + i34);
                            i18 = min2 - this.f3460r;
                        } else {
                            i18 = min2;
                        }
                        if (z3) {
                            min2 = Math.min(i17, i18);
                        }
                        max = i14;
                    }
                } else {
                    i11 = paddingLeft;
                    i13 = min;
                }
                ArrayList arrayList = this.f3430E;
                m2129a(arrayList, 3);
                size = arrayList.size();
                i19 = max;
                for (i20 = 0; i20 < size; i20++) {
                    i19 = m2140p((View) arrayList.get(i20), i19, i13, iArr);
                }
                int i35 = i13;
                m2129a(arrayList, 5);
                size2 = arrayList.size();
                for (i21 = 0; i21 < size2; i21++) {
                    min2 = m2141q((View) arrayList.get(i21), min2, i35, iArr);
                }
                m2129a(arrayList, 1);
                int i36 = iArr[0];
                int i37 = iArr[1];
                size3 = arrayList.size();
                int i38 = i37;
                int i39 = i36;
                i22 = 0;
                int i40 = 0;
                while (i22 < size3) {
                    View view = (View) arrayList.get(i22);
                    C1809Y0 c1809y07 = (C1809Y0) view.getLayoutParams();
                    int i41 = ((ViewGroup.MarginLayoutParams) c1809y07).leftMargin - i39;
                    int i42 = ((ViewGroup.MarginLayoutParams) c1809y07).rightMargin - i38;
                    int max2 = Math.max(0, i41);
                    int max3 = Math.max(0, i42);
                    int max4 = Math.max(0, -i41);
                    int max5 = Math.max(0, -i42);
                    i40 += view.getMeasuredWidth() + max2 + max3;
                    i22++;
                    i38 = max5;
                    i39 = max4;
                }
                i24 = ((((i10 - i11) - i8) / 2) + i11) - (i40 / 2);
                int i43 = i40 + i24;
                if (i24 >= i19) {
                    i19 = i43 > min2 ? i24 - (i43 - min2) : i24;
                }
                size4 = arrayList.size();
                for (i23 = 0; i23 < size4; i23++) {
                    i19 = m2140p((View) arrayList.get(i23), i19, i35, iArr);
                }
                arrayList.clear();
            }
            i6 = m2140p(this.f3447e, paddingLeft, min, iArr);
        }
        i7 = i25;
        if (m2144t(this.f3451i)) {
        }
        if (m2144t(this.f3444b)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - i6);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i25 - i7));
        int max6 = Math.max(i6, currentContentInsetLeft2);
        int min22 = Math.min(i7, i25 - currentContentInsetRight2);
        if (m2144t(this.f3452j)) {
        }
        if (m2144t(this.f3448f)) {
        }
        m2144t = m2144t(this.f3445c);
        m2144t2 = m2144t(this.f3446d);
        if (m2144t) {
        }
        if (m2144t2) {
        }
        if (m2144t) {
        }
        if (!m2144t) {
        }
        if (!m2144t2) {
        }
        C1809Y0 c1809y032 = (C1809Y0) c1810z.getLayoutParams();
        C1809Y0 c1809y042 = (C1809Y0) c1810z2.getLayoutParams();
        if (m2144t) {
        }
        i11 = paddingLeft;
        z3 = false;
        i12 = this.f3466x & 112;
        i13 = min;
        if (i12 != 48) {
        }
        if (z4) {
        }
        ArrayList arrayList2 = this.f3430E;
        m2129a(arrayList2, 3);
        size = arrayList2.size();
        i19 = max6;
        while (i20 < size) {
        }
        int i352 = i13;
        m2129a(arrayList2, 5);
        size2 = arrayList2.size();
        while (i21 < size2) {
        }
        m2129a(arrayList2, 1);
        int i362 = iArr[0];
        int i372 = iArr[1];
        size3 = arrayList2.size();
        int i382 = i372;
        int i392 = i362;
        i22 = 0;
        int i402 = 0;
        while (i22 < size3) {
        }
        i24 = ((((i10 - i11) - i8) / 2) + i11) - (i402 / 2);
        int i432 = i402 + i24;
        if (i24 >= i19) {
        }
        size4 = arrayList2.size();
        while (i23 < size4) {
        }
        arrayList2.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i3) {
        char c3;
        char c4;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z2 = AbstractC1835h1.f6349a;
        int i11 = 0;
        if (getLayoutDirection() == 1) {
            c4 = 1;
            c3 = 0;
        } else {
            c3 = 1;
            c4 = 0;
        }
        if (m2144t(this.f3447e)) {
            m2143s(this.f3447e, i, 0, i3, this.f3458p);
            i4 = m2127k(this.f3447e) + this.f3447e.getMeasuredWidth();
            i5 = Math.max(0, m2128l(this.f3447e) + this.f3447e.getMeasuredHeight());
            i6 = View.combineMeasuredStates(0, this.f3447e.getMeasuredState());
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        if (m2144t(this.f3451i)) {
            m2143s(this.f3451i, i, 0, i3, this.f3458p);
            i4 = m2127k(this.f3451i) + this.f3451i.getMeasuredWidth();
            i5 = Math.max(i5, m2128l(this.f3451i) + this.f3451i.getMeasuredHeight());
            i6 = View.combineMeasuredStates(i6, this.f3451i.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i4);
        int max2 = Math.max(0, currentContentInsetStart - i4);
        int[] iArr = this.f3432G;
        iArr[c4] = max2;
        if (m2144t(this.f3444b)) {
            m2143s(this.f3444b, i, max, i3, this.f3458p);
            i7 = m2127k(this.f3444b) + this.f3444b.getMeasuredWidth();
            i5 = Math.max(i5, m2128l(this.f3444b) + this.f3444b.getMeasuredHeight());
            i6 = View.combineMeasuredStates(i6, this.f3444b.getMeasuredState());
        } else {
            i7 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = max + Math.max(currentContentInsetEnd, i7);
        iArr[c3] = Math.max(0, currentContentInsetEnd - i7);
        if (m2144t(this.f3452j)) {
            max3 += m2142r(this.f3452j, i, max3, i3, 0, iArr);
            i5 = Math.max(i5, m2128l(this.f3452j) + this.f3452j.getMeasuredHeight());
            i6 = View.combineMeasuredStates(i6, this.f3452j.getMeasuredState());
        }
        if (m2144t(this.f3448f)) {
            max3 += m2142r(this.f3448f, i, max3, i3, 0, iArr);
            i5 = Math.max(i5, m2128l(this.f3448f) + this.f3448f.getMeasuredHeight());
            i6 = View.combineMeasuredStates(i6, this.f3448f.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (((C1809Y0) childAt.getLayoutParams()).f6296b == 0 && m2144t(childAt)) {
                max3 += m2142r(childAt, i, max3, i3, 0, iArr);
                i5 = Math.max(i5, m2128l(childAt) + childAt.getMeasuredHeight());
                i6 = View.combineMeasuredStates(i6, childAt.getMeasuredState());
            }
        }
        int i13 = this.f3461s + this.f3462t;
        int i14 = this.f3459q + this.f3460r;
        if (m2144t(this.f3445c)) {
            m2142r(this.f3445c, i, max3 + i14, i3, i13, iArr);
            int m2127k = m2127k(this.f3445c) + this.f3445c.getMeasuredWidth();
            i8 = m2128l(this.f3445c) + this.f3445c.getMeasuredHeight();
            i9 = View.combineMeasuredStates(i6, this.f3445c.getMeasuredState());
            i10 = m2127k;
        } else {
            i8 = 0;
            i9 = i6;
            i10 = 0;
        }
        if (m2144t(this.f3446d)) {
            i10 = Math.max(i10, m2142r(this.f3446d, i, max3 + i14, i3, i8 + i13, iArr));
            i8 = m2128l(this.f3446d) + this.f3446d.getMeasuredHeight() + i8;
            i9 = View.combineMeasuredStates(i9, this.f3446d.getMeasuredState());
        }
        int max4 = Math.max(i5, i8);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max4;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + max3 + i10, getSuggestedMinimumWidth()), i, (-16777216) & i9);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i3, i9 << 16);
        if (this.f3439N) {
            int childCount2 = getChildCount();
            for (int i15 = 0; i15 < childCount2; i15++) {
                View childAt2 = getChildAt(i15);
                if (!m2144t(childAt2) || childAt2.getMeasuredWidth() <= 0 || childAt2.getMeasuredHeight() <= 0) {
                }
            }
            setMeasuredDimension(resolveSizeAndState, i11);
        }
        i11 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i11);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof C1814a1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1814a1 c1814a1 = (C1814a1) parcelable;
        super.onRestoreInstanceState(c1814a1.f2924b);
        ActionMenuView actionMenuView = this.f3444b;
        MenuC1668m menuC1668m = actionMenuView != null ? actionMenuView.f3356q : null;
        int i = c1814a1.f6307d;
        if (i != 0 && this.f3438M != null && menuC1668m != null && (findItem = menuC1668m.findItem(i)) != null) {
            findItem.expandActionView();
        }
        if (c1814a1.f6308e) {
            RunnableC0181h runnableC0181h = this.f3443R;
            removeCallbacks(runnableC0181h);
            post(runnableC0181h);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        m2132d();
        C1788N0 c1788n0 = this.f3463u;
        boolean z2 = i == 1;
        if (z2 == c1788n0.f6250g) {
            return;
        }
        c1788n0.f6250g = z2;
        if (!c1788n0.f6251h) {
            c1788n0.f6244a = c1788n0.f6248e;
            c1788n0.f6245b = c1788n0.f6249f;
            return;
        }
        if (z2) {
            int i3 = c1788n0.f6247d;
            if (i3 == Integer.MIN_VALUE) {
                i3 = c1788n0.f6248e;
            }
            c1788n0.f6244a = i3;
            int i4 = c1788n0.f6246c;
            if (i4 == Integer.MIN_VALUE) {
                i4 = c1788n0.f6249f;
            }
            c1788n0.f6245b = i4;
            return;
        }
        int i5 = c1788n0.f6246c;
        if (i5 == Integer.MIN_VALUE) {
            i5 = c1788n0.f6248e;
        }
        c1788n0.f6244a = i5;
        int i6 = c1788n0.f6247d;
        if (i6 == Integer.MIN_VALUE) {
            i6 = c1788n0.f6249f;
        }
        c1788n0.f6245b = i6;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C1840k c1840k;
        C1670o c1670o;
        C1814a1 c1814a1 = new C1814a1(super.onSaveInstanceState());
        C1807X0 c1807x0 = this.f3438M;
        if (c1807x0 != null && (c1670o = c1807x0.f6292c) != null) {
            c1814a1.f6307d = c1670o.f6072a;
        }
        ActionMenuView actionMenuView = this.f3444b;
        c1814a1.f6308e = (actionMenuView == null || (c1840k = actionMenuView.f3360u) == null || !c1840k.m4098j()) ? false : true;
        return c1814a1;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3428C = false;
        }
        if (!this.f3428C) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f3428C = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f3428C = false;
        }
        return true;
    }

    /* renamed from: p */
    public final int m2140p(View view, int i, int i3, int[] iArr) {
        C1809Y0 c1809y0 = (C1809Y0) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) c1809y0).leftMargin - iArr[0];
        int max = Math.max(0, i4) + i;
        iArr[0] = Math.max(0, -i4);
        int m2136j = m2136j(view, i3);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, m2136j, max + measuredWidth, view.getMeasuredHeight() + m2136j);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) c1809y0).rightMargin + max;
    }

    /* renamed from: q */
    public final int m2141q(View view, int i, int i3, int[] iArr) {
        C1809Y0 c1809y0 = (C1809Y0) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) c1809y0).rightMargin - iArr[1];
        int max = i - Math.max(0, i4);
        iArr[1] = Math.max(0, -i4);
        int m2136j = m2136j(view, i3);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, m2136j, max, view.getMeasuredHeight() + m2136j);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) c1809y0).leftMargin);
    }

    /* renamed from: r */
    public final int m2142r(View view, int i, int i3, int i4, int i5, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i6 = marginLayoutParams.leftMargin - iArr[0];
        int i7 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i7) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i6);
        iArr[1] = Math.max(0, -i7);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + max + i3, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i5, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    /* renamed from: s */
    public final void m2143s(View view, int i, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public void setBackInvokedCallbackEnabled(boolean z2) {
        if (this.f3442Q != z2) {
            this.f3442Q = z2;
            m2145u();
        }
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(AbstractC0415l.m962d0(getContext(), i));
    }

    public void setCollapsible(boolean z2) {
        this.f3439N = z2;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f3465w) {
            this.f3465w = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f3464v) {
            this.f3464v = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(AbstractC0415l.m962d0(getContext(), i));
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(AbstractC0415l.m962d0(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m2135g();
        this.f3447e.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(InterfaceC1811Z0 interfaceC1811Z0) {
    }

    public void setOverflowIcon(Drawable drawable) {
        m2133e();
        this.f3444b.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.f3454l != i) {
            this.f3454l = i;
            if (i == 0) {
                this.f3453k = getContext();
            } else {
                this.f3453k = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.f3462t = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.f3460r = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.f3459q = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.f3461s = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    /* renamed from: t */
    public final boolean m2144t(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* renamed from: u */
    public final void m2145u() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher m4069a = AbstractC1805W0.m4069a(this);
            C1807X0 c1807x0 = this.f3438M;
            boolean z2 = (c1807x0 == null || c1807x0.f6292c == null || m4069a == null || !isAttachedToWindow() || !this.f3442Q) ? false : true;
            if (z2 && this.f3441P == null) {
                if (this.f3440O == null) {
                    this.f3440O = AbstractC1805W0.m4070b(new RunnableC1801U0(this, 0));
                }
                AbstractC1805W0.m4071c(m4069a, this.f3440O);
                this.f3441P = m4069a;
                return;
            }
            if (z2 || (onBackInvokedDispatcher = this.f3441P) == null) {
                return;
            }
            AbstractC1805W0.m4072d(onBackInvokedDispatcher, this.f3440O);
            this.f3441P = null;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f3466x = 8388627;
        this.f3430E = new ArrayList();
        this.f3431F = new ArrayList();
        this.f3432G = new int[2];
        this.f3433H = new C0247h(new RunnableC1801U0(this, 1));
        this.f3434I = new ArrayList();
        this.f3435J = new C1803V0(this);
        this.f3443R = new RunnableC0181h(12, this);
        Context context2 = getContext();
        int[] iArr = AbstractC1399a.f5126x;
        C0247h m589t = C0247h.m589t(context2, attributeSet, iArr, R.attr.toolbarStyle);
        AbstractC0521P.m1223k(this, context, iArr, attributeSet, (TypedArray) m589t.f886c, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) m589t.f886c;
        this.f3455m = typedArray.getResourceId(28, 0);
        this.f3456n = typedArray.getResourceId(19, 0);
        this.f3466x = typedArray.getInteger(0, 8388627);
        this.f3457o = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f3462t = dimensionPixelOffset;
        this.f3461s = dimensionPixelOffset;
        this.f3460r = dimensionPixelOffset;
        this.f3459q = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f3459q = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f3460r = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f3461s = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f3462t = dimensionPixelOffset5;
        }
        this.f3458p = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        m2132d();
        C1788N0 c1788n0 = this.f3463u;
        c1788n0.f6251h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c1788n0.f6248e = dimensionPixelSize;
            c1788n0.f6244a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c1788n0.f6249f = dimensionPixelSize2;
            c1788n0.f6245b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            c1788n0.m4040a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f3464v = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f3465w = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f3449g = m589t.m601l(4);
        this.f3450h = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f3453k = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable m601l = m589t.m601l(16);
        if (m601l != null) {
            setNavigationIcon(m601l);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable m601l2 = m589t.m601l(11);
        if (m601l2 != null) {
            setLogo(m601l2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(m589t.m600k(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(m589t.m600k(20));
        }
        if (typedArray.hasValue(14)) {
            mo2137m(typedArray.getResourceId(14, 0));
        }
        m589t.m610w();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C1809Y0 c1809y0 = new C1809Y0(context, attributeSet);
        c1809y0.f6295a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1399a.f5104b);
        c1809y0.f6295a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        c1809y0.f6296b = 0;
        return c1809y0;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m2131c();
        }
        C1864w c1864w = this.f3451i;
        if (c1864w != null) {
            c1864w.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m2131c();
            this.f3451i.setImageDrawable(drawable);
        } else {
            C1864w c1864w = this.f3451i;
            if (c1864w != null) {
                c1864w.setImageDrawable(this.f3449g);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f3448f == null) {
                this.f3448f = new C1866x(getContext(), null, 0);
            }
            if (!m2139o(this.f3448f)) {
                m2130b(this.f3448f, true);
            }
        } else {
            C1866x c1866x = this.f3448f;
            if (c1866x != null && m2139o(c1866x)) {
                removeView(this.f3448f);
                this.f3431F.remove(this.f3448f);
            }
        }
        C1866x c1866x2 = this.f3448f;
        if (c1866x2 != null) {
            c1866x2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f3448f == null) {
            this.f3448f = new C1866x(getContext(), null, 0);
        }
        C1866x c1866x = this.f3448f;
        if (c1866x != null) {
            c1866x.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m2135g();
        }
        C1864w c1864w = this.f3447e;
        if (c1864w != null) {
            c1864w.setContentDescription(charSequence);
            AbstractC1823d1.m4083a(this.f3447e, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m2135g();
            if (!m2139o(this.f3447e)) {
                m2130b(this.f3447e, true);
            }
        } else {
            C1864w c1864w = this.f3447e;
            if (c1864w != null && m2139o(c1864w)) {
                removeView(this.f3447e);
                this.f3431F.remove(this.f3447e);
            }
        }
        C1864w c1864w2 = this.f3447e;
        if (c1864w2 != null) {
            c1864w2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C1810Z c1810z = this.f3446d;
            if (c1810z != null && m2139o(c1810z)) {
                removeView(this.f3446d);
                this.f3431F.remove(this.f3446d);
            }
        } else {
            if (this.f3446d == null) {
                Context context = getContext();
                C1810Z c1810z2 = new C1810Z(context, null);
                this.f3446d = c1810z2;
                c1810z2.setSingleLine();
                this.f3446d.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f3456n;
                if (i != 0) {
                    this.f3446d.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f3427B;
                if (colorStateList != null) {
                    this.f3446d.setTextColor(colorStateList);
                }
            }
            if (!m2139o(this.f3446d)) {
                m2130b(this.f3446d, true);
            }
        }
        C1810Z c1810z3 = this.f3446d;
        if (c1810z3 != null) {
            c1810z3.setText(charSequence);
        }
        this.f3468z = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f3427B = colorStateList;
        C1810Z c1810z = this.f3446d;
        if (c1810z != null) {
            c1810z.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C1810Z c1810z = this.f3445c;
            if (c1810z != null && m2139o(c1810z)) {
                removeView(this.f3445c);
                this.f3431F.remove(this.f3445c);
            }
        } else {
            if (this.f3445c == null) {
                Context context = getContext();
                C1810Z c1810z2 = new C1810Z(context, null);
                this.f3445c = c1810z2;
                c1810z2.setSingleLine();
                this.f3445c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f3455m;
                if (i != 0) {
                    this.f3445c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f3426A;
                if (colorStateList != null) {
                    this.f3445c.setTextColor(colorStateList);
                }
            }
            if (!m2139o(this.f3445c)) {
                m2130b(this.f3445c, true);
            }
        }
        C1810Z c1810z3 = this.f3445c;
        if (c1810z3 != null) {
            c1810z3.setText(charSequence);
        }
        this.f3467y = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f3426A = colorStateList;
        C1810Z c1810z = this.f3445c;
        if (c1810z != null) {
            c1810z.setTextColor(colorStateList);
        }
    }
}
