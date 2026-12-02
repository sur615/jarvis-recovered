package p084X0;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;
import com.jarvis.assistant.R;
import java.util.WeakHashMap;
import p001A0.AbstractC0001a;
import p009C0.C0079a;
import p012D.RunnableC0140a;
import p025G0.C0237b;
import p040K2.AbstractC0407d;
import p055P.AbstractC0521P;
import p057P1.ViewOnClickListenerC0599h;
import p059Q.C0619i;
import p061Q1.C0654b;
import p061Q1.ViewOnTouchListenerC0655c;
import p092a.AbstractC0979a;

/* renamed from: X0.i */
/* loaded from: classes.dex */
public final class C0887i extends AbstractC0893o {

    /* renamed from: e */
    public final int f2947e;

    /* renamed from: f */
    public final int f2948f;

    /* renamed from: g */
    public final TimeInterpolator f2949g;

    /* renamed from: h */
    public AutoCompleteTextView f2950h;

    /* renamed from: i */
    public final ViewOnClickListenerC0599h f2951i;

    /* renamed from: j */
    public final ViewOnFocusChangeListenerC0879a f2952j;

    /* renamed from: k */
    public final C0654b f2953k;

    /* renamed from: l */
    public boolean f2954l;

    /* renamed from: m */
    public boolean f2955m;

    /* renamed from: n */
    public boolean f2956n;

    /* renamed from: o */
    public long f2957o;

    /* renamed from: p */
    public AccessibilityManager f2958p;

    /* renamed from: q */
    public ValueAnimator f2959q;

    /* renamed from: r */
    public ValueAnimator f2960r;

    public C0887i(C0892n c0892n) {
        super(c0892n);
        this.f2951i = new ViewOnClickListenerC0599h(4, this);
        this.f2952j = new ViewOnFocusChangeListenerC0879a(this, 1);
        this.f2953k = new C0654b(3, this);
        this.f2957o = Long.MAX_VALUE;
        this.f2948f = AbstractC0407d.m876j0(c0892n.getContext(), R.attr.motionDurationShort3, 67);
        this.f2947e = AbstractC0407d.m876j0(c0892n.getContext(), R.attr.motionDurationShort3, 50);
        this.f2949g = AbstractC0407d.m878k0(c0892n.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC0001a.f2a);
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: a */
    public final void mo1784a() {
        if (this.f2958p.isTouchExplorationEnabled() && AbstractC0979a.m2019B(this.f2950h) && !this.f2994d.hasFocus()) {
            this.f2950h.dismissDropDown();
        }
        this.f2950h.post(new RunnableC0140a(9, this));
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: c */
    public final int mo1785c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: d */
    public final int mo1786d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: e */
    public final View.OnFocusChangeListener mo1787e() {
        return this.f2952j;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: f */
    public final View.OnClickListener mo1788f() {
        return this.f2951i;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: h */
    public final C0654b mo1797h() {
        return this.f2953k;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: i */
    public final boolean mo1798i(int i) {
        return i != 0;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: j */
    public final boolean mo1799j() {
        return this.f2954l;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: l */
    public final boolean mo1800l() {
        return this.f2956n;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: m */
    public final void mo1790m(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f2950h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new ViewOnTouchListenerC0655c(1, this));
        this.f2950h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: X0.h
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                C0887i c0887i = C0887i.this;
                c0887i.f2955m = true;
                c0887i.f2957o = System.currentTimeMillis();
                c0887i.m1803t(false);
            }
        });
        this.f2950h.setThreshold(0);
        TextInputLayout textInputLayout = this.f2991a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (!AbstractC0979a.m2019B(editText) && this.f2958p.isTouchExplorationEnabled()) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            this.f2994d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: n */
    public final void mo1801n(C0619i c0619i) {
        if (!AbstractC0979a.m2019B(this.f2950h)) {
            c0619i.m1432h(Spinner.class.getName());
        }
        AccessibilityNodeInfo accessibilityNodeInfo = c0619i.f2147a;
        if (accessibilityNodeInfo.isShowingHintText()) {
            accessibilityNodeInfo.setHintText(null);
        }
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: o */
    public final void mo1802o(AccessibilityEvent accessibilityEvent) {
        if (!this.f2958p.isEnabled() || AbstractC0979a.m2019B(this.f2950h)) {
            return;
        }
        boolean z2 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f2956n && !this.f2950h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z2) {
            m1804u();
            this.f2955m = true;
            this.f2957o = System.currentTimeMillis();
        }
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: r */
    public final void mo1792r() {
        int i = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f2949g;
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.setDuration(this.f2948f);
        ofFloat.addUpdateListener(new C0237b(i, this));
        this.f2960r = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat2.setInterpolator(timeInterpolator);
        ofFloat2.setDuration(this.f2947e);
        ofFloat2.addUpdateListener(new C0237b(i, this));
        this.f2959q = ofFloat2;
        ofFloat2.addListener(new C0079a(5, this));
        this.f2958p = (AccessibilityManager) this.f2993c.getSystemService("accessibility");
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: s */
    public final void mo1793s() {
        AutoCompleteTextView autoCompleteTextView = this.f2950h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f2950h.setOnDismissListener(null);
        }
    }

    /* renamed from: t */
    public final void m1803t(boolean z2) {
        if (this.f2956n != z2) {
            this.f2956n = z2;
            this.f2960r.cancel();
            this.f2959q.start();
        }
    }

    /* renamed from: u */
    public final void m1804u() {
        if (this.f2950h == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.f2957o;
        if (currentTimeMillis < 0 || currentTimeMillis > 300) {
            this.f2955m = false;
        }
        if (this.f2955m) {
            this.f2955m = false;
            return;
        }
        m1803t(!this.f2956n);
        if (!this.f2956n) {
            this.f2950h.dismissDropDown();
        } else {
            this.f2950h.requestFocus();
            this.f2950h.showDropDown();
        }
    }
}
