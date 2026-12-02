package p084X0;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import com.google.android.material.textfield.TextInputLayout;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.List;
import java.util.Locale;
import p040K2.AbstractC0407d;
import p052O0.AbstractC0496k;
import p075U0.C0754g;
import p090Z0.AbstractC0969a;
import p141n.C1770E0;
import p141n.C1848o;
import p188z0.AbstractC2397a;

/* renamed from: X0.u */
/* loaded from: classes.dex */
public final class C0899u extends C1848o {

    /* renamed from: f */
    public final C1770E0 f3034f;

    /* renamed from: g */
    public final AccessibilityManager f3035g;

    /* renamed from: h */
    public final Rect f3036h;

    /* renamed from: i */
    public final int f3037i;

    /* renamed from: j */
    public final float f3038j;

    /* renamed from: k */
    public ColorStateList f3039k;

    /* renamed from: l */
    public int f3040l;

    /* renamed from: m */
    public ColorStateList f3041m;

    public C0899u(Context context, AttributeSet attributeSet) {
        super(AbstractC0969a.m1987a(context, attributeSet, R.attr.autoCompleteTextViewStyle, 0), attributeSet);
        this.f3036h = new Rect();
        Context context2 = getContext();
        TypedArray m1120f = AbstractC0496k.m1120f(context2, attributeSet, AbstractC2397a.f8080k, R.attr.autoCompleteTextViewStyle, R.style.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (m1120f.hasValue(0) && m1120f.getInt(0, 0) == 0) {
            setKeyListener(null);
        }
        this.f3037i = m1120f.getResourceId(3, R.layout.mtrl_auto_complete_simple_item);
        this.f3038j = m1120f.getDimensionPixelOffset(1, R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        if (m1120f.hasValue(2)) {
            this.f3039k = ColorStateList.valueOf(m1120f.getColor(2, 0));
        }
        this.f3040l = m1120f.getColor(4, 0);
        this.f3041m = AbstractC0407d.m859B(context2, m1120f, 5);
        this.f3035g = (AccessibilityManager) context2.getSystemService("accessibility");
        C1770E0 c1770e0 = new C1770E0(context2, null, R.attr.listPopupWindowStyle);
        this.f3034f = c1770e0;
        c1770e0.f6207z = true;
        c1770e0.f6182A.setFocusable(true);
        c1770e0.f6197p = this;
        c1770e0.f6182A.setInputMethodMode(2);
        c1770e0.mo4012o(getAdapter());
        c1770e0.f6198q = new C0897s(0, this);
        if (m1120f.hasValue(6)) {
            setSimpleItems(m1120f.getResourceId(6, 0));
        }
        m1120f.recycle();
    }

    /* renamed from: a */
    public static void m1836a(C0899u c0899u, Object obj) {
        c0899u.setText(c0899u.convertSelectionToString(obj), false);
    }

    /* renamed from: b */
    public final TextInputLayout m1837b() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* renamed from: c */
    public final boolean m1838c() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f3035g;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16)) != null) {
                for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                    if (accessibilityServiceInfo.getSettingsActivityName() == null || !accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.widget.AutoCompleteTextView
    public final void dismissDropDown() {
        if (m1838c()) {
            this.f3034f.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f3039k;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout m1837b = m1837b();
        return (m1837b == null || !m1837b.f4333F) ? super.getHint() : m1837b.getHint();
    }

    public float getPopupElevation() {
        return this.f3038j;
    }

    public int getSimpleItemSelectedColor() {
        return this.f3040l;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f3041m;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout m1837b = m1837b();
        if (m1837b != null && m1837b.f4333F && super.getHint() == null) {
            String str = Build.MANUFACTURER;
            if ((str != null ? str.toLowerCase(Locale.ENGLISH) : GeminiConstants.RELEASE_API_KEY).equals("meizu")) {
                setHint(GeminiConstants.RELEASE_API_KEY);
            }
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3034f.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i3) {
        super.onMeasure(i, i3);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout m1837b = m1837b();
            int i4 = 0;
            if (adapter != null && m1837b != null) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                C1770E0 c1770e0 = this.f3034f;
                int min = Math.min(adapter.getCount(), Math.max(0, !c1770e0.f6182A.isShowing() ? -1 : c1770e0.f6185d.getSelectedItemPosition()) + 15);
                View view = null;
                int i5 = 0;
                for (int max = Math.max(0, min - 15); max < min; max++) {
                    int itemViewType = adapter.getItemViewType(max);
                    if (itemViewType != i4) {
                        view = null;
                        i4 = itemViewType;
                    }
                    view = adapter.getView(max, view, m1837b);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i5 = Math.max(i5, view.getMeasuredWidth());
                }
                Drawable background = c1770e0.f6182A.getBackground();
                if (background != null) {
                    Rect rect = this.f3036h;
                    background.getPadding(rect);
                    i5 += rect.left + rect.right;
                }
                i4 = m1837b.getEndIconView().getMeasuredWidth() + i5;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, i4), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        if (m1838c()) {
            return;
        }
        super.onWindowFocusChanged(z2);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t3) {
        super.setAdapter(t3);
        this.f3034f.mo4012o(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        C1770E0 c1770e0 = this.f3034f;
        if (c1770e0 != null) {
            c1770e0.m4010m(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f3039k = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof C0754g) {
            ((C0754g) dropDownBackground).m1646l(this.f3039k);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f3034f.f6199r = getOnItemSelectedListener();
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i) {
        super.setRawInputType(i);
        TextInputLayout m1837b = m1837b();
        if (m1837b != null) {
            m1837b.m2654s();
        }
    }

    public void setSimpleItemSelectedColor(int i) {
        this.f3040l = i;
        if (getAdapter() instanceof C0898t) {
            ((C0898t) getAdapter()).m1835a();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f3041m = colorStateList;
        if (getAdapter() instanceof C0898t) {
            ((C0898t) getAdapter()).m1835a();
        }
    }

    public void setSimpleItems(int i) {
        setSimpleItems(getResources().getStringArray(i));
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        if (m1838c()) {
            this.f3034f.mo3718e();
        } else {
            super.showDropDown();
        }
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new C0898t(this, getContext(), this.f3037i, strArr));
    }
}
