package p084X0;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.jarvis.assistant.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p010C1.AbstractC0087a;
import p026G1.C0247h;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p052O0.AbstractC0496k;
import p055P.AbstractC0521P;
import p059Q.AccessibilityManagerTouchExplorationStateChangeListenerC0612b;
import p061Q1.C0654b;
import p141n.C1810Z;

/* renamed from: X0.n */
/* loaded from: classes.dex */
public final class C0892n extends LinearLayout {

    /* renamed from: b */
    public final TextInputLayout f2969b;

    /* renamed from: c */
    public final FrameLayout f2970c;

    /* renamed from: d */
    public final CheckableImageButton f2971d;

    /* renamed from: e */
    public ColorStateList f2972e;

    /* renamed from: f */
    public PorterDuff.Mode f2973f;

    /* renamed from: g */
    public View.OnLongClickListener f2974g;

    /* renamed from: h */
    public final CheckableImageButton f2975h;

    /* renamed from: i */
    public final C0891m f2976i;

    /* renamed from: j */
    public int f2977j;

    /* renamed from: k */
    public final LinkedHashSet f2978k;

    /* renamed from: l */
    public ColorStateList f2979l;

    /* renamed from: m */
    public PorterDuff.Mode f2980m;

    /* renamed from: n */
    public int f2981n;

    /* renamed from: o */
    public ImageView.ScaleType f2982o;

    /* renamed from: p */
    public View.OnLongClickListener f2983p;

    /* renamed from: q */
    public CharSequence f2984q;

    /* renamed from: r */
    public final C1810Z f2985r;

    /* renamed from: s */
    public boolean f2986s;

    /* renamed from: t */
    public EditText f2987t;

    /* renamed from: u */
    public final AccessibilityManager f2988u;

    /* renamed from: v */
    public C0654b f2989v;

    /* renamed from: w */
    public final C0888j f2990w;

    public C0892n(TextInputLayout textInputLayout, C0247h c0247h) {
        super(textInputLayout.getContext());
        CharSequence text;
        int i = 0;
        this.f2977j = 0;
        this.f2978k = new LinkedHashSet();
        this.f2990w = new C0888j(this);
        C0889k c0889k = new C0889k(this);
        this.f2988u = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f2969b = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f2970c = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton m1809a = m1809a(this, from, R.id.text_input_error_icon);
        this.f2971d = m1809a;
        CheckableImageButton m1809a2 = m1809a(frameLayout, from, R.id.text_input_end_icon);
        this.f2975h = m1809a2;
        this.f2976i = new C0891m(this, c0247h);
        C1810Z c1810z = new C1810Z(getContext(), null);
        this.f2985r = c1810z;
        TypedArray typedArray = (TypedArray) c0247h.f886c;
        if (typedArray.hasValue(38)) {
            this.f2972e = AbstractC0407d.m858A(getContext(), c0247h, 38);
        }
        if (typedArray.hasValue(39)) {
            this.f2973f = AbstractC0496k.m1121g(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            m1817i(c0247h.m601l(37));
        }
        m1809a.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        m1809a.setImportantForAccessibility(2);
        m1809a.setClickable(false);
        m1809a.setPressable(false);
        m1809a.setFocusable(false);
        if (!typedArray.hasValue(53)) {
            if (typedArray.hasValue(32)) {
                this.f2979l = AbstractC0407d.m858A(getContext(), c0247h, 32);
            }
            if (typedArray.hasValue(33)) {
                this.f2980m = AbstractC0496k.m1121g(typedArray.getInt(33, -1), null);
            }
        }
        if (typedArray.hasValue(30)) {
            m1815g(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27) && m1809a2.getContentDescription() != (text = typedArray.getText(27))) {
                m1809a2.setContentDescription(text);
            }
            m1809a2.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(53)) {
            if (typedArray.hasValue(54)) {
                this.f2979l = AbstractC0407d.m858A(getContext(), c0247h, 54);
            }
            if (typedArray.hasValue(55)) {
                this.f2980m = AbstractC0496k.m1121g(typedArray.getInt(55, -1), null);
            }
            m1815g(typedArray.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(51);
            if (m1809a2.getContentDescription() != text2) {
                m1809a2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f2981n) {
            this.f2981n = dimensionPixelSize;
            m1809a2.setMinimumWidth(dimensionPixelSize);
            m1809a2.setMinimumHeight(dimensionPixelSize);
            m1809a.setMinimumWidth(dimensionPixelSize);
            m1809a.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType m883n = AbstractC0407d.m883n(typedArray.getInt(31, -1));
            this.f2982o = m883n;
            m1809a2.setScaleType(m883n);
            m1809a.setScaleType(m883n);
        }
        c1810z.setVisibility(8);
        c1810z.setId(R.id.textinput_suffix_text);
        c1810z.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        c1810z.setAccessibilityLiveRegion(1);
        c1810z.setTextAppearance(typedArray.getResourceId(72, 0));
        if (typedArray.hasValue(73)) {
            c1810z.setTextColor(c0247h.m600k(73));
        }
        CharSequence text3 = typedArray.getText(71);
        this.f2984q = TextUtils.isEmpty(text3) ? null : text3;
        c1810z.setText(text3);
        m1822n();
        frameLayout.addView(m1809a2);
        addView(c1810z);
        addView(frameLayout);
        addView(m1809a);
        textInputLayout.f4361f0.add(c0889k);
        if (textInputLayout.f4358e != null) {
            c0889k.m1805a(textInputLayout);
        }
        addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0890l(i, this));
    }

    /* renamed from: a */
    public final CheckableImageButton m1809a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i);
        if (AbstractC0407d.m865U(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    /* renamed from: b */
    public final AbstractC0893o m1810b() {
        AbstractC0893o c0883e;
        int i = this.f2977j;
        C0891m c0891m = this.f2976i;
        SparseArray sparseArray = c0891m.f2965a;
        AbstractC0893o abstractC0893o = (AbstractC0893o) sparseArray.get(i);
        if (abstractC0893o == null) {
            C0892n c0892n = c0891m.f2966b;
            if (i == -1) {
                c0883e = new C0883e(c0892n, 0);
            } else if (i == 0) {
                c0883e = new C0883e(c0892n, 1);
            } else if (i == 1) {
                abstractC0893o = new C0900v(c0892n, c0891m.f2968d);
                sparseArray.append(i, abstractC0893o);
            } else if (i == 2) {
                c0883e = new C0882d(c0892n);
            } else {
                if (i != 3) {
                    throw new IllegalArgumentException(AbstractC0087a.m237j(i, "Invalid end icon mode: "));
                }
                c0883e = new C0887i(c0892n);
            }
            abstractC0893o = c0883e;
            sparseArray.append(i, abstractC0893o);
        }
        return abstractC0893o;
    }

    /* renamed from: c */
    public final int m1811c() {
        int marginStart;
        if (m1812d() || m1813e()) {
            CheckableImageButton checkableImageButton = this.f2975h;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        return this.f2985r.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    /* renamed from: d */
    public final boolean m1812d() {
        return this.f2970c.getVisibility() == 0 && this.f2975h.getVisibility() == 0;
    }

    /* renamed from: e */
    public final boolean m1813e() {
        return this.f2971d.getVisibility() == 0;
    }

    /* renamed from: f */
    public final void m1814f(boolean z2) {
        boolean z3;
        boolean isActivated;
        boolean z4;
        AbstractC0893o m1810b = m1810b();
        boolean mo1824k = m1810b.mo1824k();
        CheckableImageButton checkableImageButton = this.f2975h;
        boolean z5 = true;
        if (!mo1824k || (z4 = checkableImageButton.f4264e) == m1810b.mo1800l()) {
            z3 = false;
        } else {
            checkableImageButton.setChecked(!z4);
            z3 = true;
        }
        if (!(m1810b instanceof C0887i) || (isActivated = checkableImageButton.isActivated()) == m1810b.mo1799j()) {
            z5 = z3;
        } else {
            checkableImageButton.setActivated(!isActivated);
        }
        if (z2 || z5) {
            AbstractC0407d.m875i0(this.f2969b, checkableImageButton, this.f2979l);
        }
    }

    /* renamed from: g */
    public final void m1815g(int i) {
        if (this.f2977j == i) {
            return;
        }
        AbstractC0893o m1810b = m1810b();
        C0654b c0654b = this.f2989v;
        AccessibilityManager accessibilityManager = this.f2988u;
        if (c0654b != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(new AccessibilityManagerTouchExplorationStateChangeListenerC0612b(c0654b));
        }
        this.f2989v = null;
        m1810b.mo1793s();
        this.f2977j = i;
        Iterator it = this.f2978k.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        m1816h(i != 0);
        AbstractC0893o m1810b2 = m1810b();
        int i3 = this.f2976i.f2967c;
        if (i3 == 0) {
            i3 = m1810b2.mo1786d();
        }
        Drawable m962d0 = i3 != 0 ? AbstractC0415l.m962d0(getContext(), i3) : null;
        CheckableImageButton checkableImageButton = this.f2975h;
        checkableImageButton.setImageDrawable(m962d0);
        TextInputLayout textInputLayout = this.f2969b;
        if (m962d0 != null) {
            AbstractC0407d.m871e(textInputLayout, checkableImageButton, this.f2979l, this.f2980m);
            AbstractC0407d.m875i0(textInputLayout, checkableImageButton, this.f2979l);
        }
        int mo1785c = m1810b2.mo1785c();
        CharSequence text = mo1785c != 0 ? getResources().getText(mo1785c) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(m1810b2.mo1824k());
        if (!m1810b2.mo1798i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        m1810b2.mo1792r();
        C0654b mo1797h = m1810b2.mo1797h();
        this.f2989v = mo1797h;
        if (mo1797h != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            if (isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new AccessibilityManagerTouchExplorationStateChangeListenerC0612b(this.f2989v));
            }
        }
        View.OnClickListener mo1788f = m1810b2.mo1788f();
        View.OnLongClickListener onLongClickListener = this.f2983p;
        checkableImageButton.setOnClickListener(mo1788f);
        AbstractC0407d.m882m0(checkableImageButton, onLongClickListener);
        EditText editText = this.f2987t;
        if (editText != null) {
            m1810b2.mo1790m(editText);
            m1818j(m1810b2);
        }
        AbstractC0407d.m871e(textInputLayout, checkableImageButton, this.f2979l, this.f2980m);
        m1814f(true);
    }

    /* renamed from: h */
    public final void m1816h(boolean z2) {
        if (m1812d() != z2) {
            this.f2975h.setVisibility(z2 ? 0 : 8);
            m1819k();
            m1821m();
            this.f2969b.m2652q();
        }
    }

    /* renamed from: i */
    public final void m1817i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f2971d;
        checkableImageButton.setImageDrawable(drawable);
        m1820l();
        AbstractC0407d.m871e(this.f2969b, checkableImageButton, this.f2972e, this.f2973f);
    }

    /* renamed from: j */
    public final void m1818j(AbstractC0893o abstractC0893o) {
        if (this.f2987t == null) {
            return;
        }
        if (abstractC0893o.mo1787e() != null) {
            this.f2987t.setOnFocusChangeListener(abstractC0893o.mo1787e());
        }
        if (abstractC0893o.mo1789g() != null) {
            this.f2975h.setOnFocusChangeListener(abstractC0893o.mo1789g());
        }
    }

    /* renamed from: k */
    public final void m1819k() {
        this.f2970c.setVisibility((this.f2975h.getVisibility() != 0 || m1813e()) ? 8 : 0);
        setVisibility((m1812d() || m1813e() || !((this.f2984q == null || this.f2986s) ? 8 : false)) ? 0 : 8);
    }

    /* renamed from: l */
    public final void m1820l() {
        CheckableImageButton checkableImageButton = this.f2971d;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f2969b;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f4370k.f3019q && textInputLayout.m2648m()) ? 0 : 8);
        m1819k();
        m1821m();
        if (this.f2977j != 0) {
            return;
        }
        textInputLayout.m2652q();
    }

    /* renamed from: m */
    public final void m1821m() {
        int i;
        TextInputLayout textInputLayout = this.f2969b;
        if (textInputLayout.f4358e == null) {
            return;
        }
        if (m1812d() || m1813e()) {
            i = 0;
        } else {
            EditText editText = textInputLayout.f4358e;
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            i = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.f4358e.getPaddingTop();
        int paddingBottom = textInputLayout.f4358e.getPaddingBottom();
        WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
        this.f2985r.setPaddingRelative(dimensionPixelSize, paddingTop, i, paddingBottom);
    }

    /* renamed from: n */
    public final void m1822n() {
        C1810Z c1810z = this.f2985r;
        int visibility = c1810z.getVisibility();
        int i = (this.f2984q == null || this.f2986s) ? 8 : 0;
        if (visibility != i) {
            m1810b().mo1791p(i == 0);
        }
        m1819k();
        c1810z.setVisibility(i);
        this.f2969b.m2652q();
    }
}
