package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import com.jarvis.assistant.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p005B0.C0043b;
import p024G.AbstractC0226a;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p042L0.ViewOnTouchListenerC0428a;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p055P.C0576w0;
import p055P.C0580y0;
import p057P1.ViewOnClickListenerC0599h;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p075U0.C0754g;
import p092a.AbstractC0979a;
import p106d0.DialogInterfaceOnCancelListenerC1362m;
import p188z0.AbstractC2397a;

/* renamed from: com.google.android.material.datepicker.k */
/* loaded from: classes.dex */
public final class C1203k<S> extends DialogInterfaceOnCancelListenerC1362m {

    /* renamed from: A0 */
    public CharSequence f4213A0;

    /* renamed from: B0 */
    public int f4214B0;

    /* renamed from: C0 */
    public CharSequence f4215C0;

    /* renamed from: D0 */
    public TextView f4216D0;

    /* renamed from: E0 */
    public CheckableImageButton f4217E0;

    /* renamed from: F0 */
    public C0754g f4218F0;

    /* renamed from: G0 */
    public boolean f4219G0;

    /* renamed from: H0 */
    public CharSequence f4220H0;

    /* renamed from: I0 */
    public CharSequence f4221I0;

    /* renamed from: l0 */
    public final LinkedHashSet f4222l0;

    /* renamed from: m0 */
    public final LinkedHashSet f4223m0;

    /* renamed from: n0 */
    public int f4224n0;

    /* renamed from: o0 */
    public AbstractC1210r f4225o0;

    /* renamed from: p0 */
    public C1194b f4226p0;

    /* renamed from: q0 */
    public C1202j f4227q0;

    /* renamed from: r0 */
    public int f4228r0;

    /* renamed from: s0 */
    public CharSequence f4229s0;

    /* renamed from: t0 */
    public boolean f4230t0;

    /* renamed from: u0 */
    public int f4231u0;

    /* renamed from: v0 */
    public int f4232v0;

    /* renamed from: w0 */
    public CharSequence f4233w0;

    /* renamed from: x0 */
    public int f4234x0;

    /* renamed from: y0 */
    public CharSequence f4235y0;

    /* renamed from: z0 */
    public int f4236z0;

    public C1203k() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.f4222l0 = new LinkedHashSet();
        this.f4223m0 = new LinkedHashSet();
    }

    /* renamed from: U */
    public static int m2609U(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar m2624b = AbstractC1213u.m2624b();
        m2624b.set(5, 1);
        Calendar m2623a = AbstractC1213u.m2623a(m2624b);
        m2623a.get(2);
        m2623a.get(1);
        int maximum = m2623a.getMaximum(7);
        m2623a.getActualMaximum(5);
        m2623a.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    /* renamed from: V */
    public static boolean m2610V(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(AbstractC0979a.m2027N(context, R.attr.materialCalendarStyle, C1202j.class.getCanonicalName()).data, new int[]{i});
        boolean z2 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z2;
    }

    @Override // p106d0.DialogInterfaceOnCancelListenerC1362m, p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: D */
    public final void mo2605D(Bundle bundle) {
        super.mo2605D(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f4224n0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        C1194b c1194b = this.f4226p0;
        C1193a c1193a = new C1193a();
        int i = C1193a.f4178b;
        int i3 = C1193a.f4178b;
        long j = c1194b.f4180b.f4244g;
        long j3 = c1194b.f4181c.f4244g;
        c1193a.f4179a = Long.valueOf(c1194b.f4183e.f4244g);
        C1202j c1202j = this.f4227q0;
        C1205m c1205m = c1202j == null ? null : c1202j.f4204Y;
        if (c1205m != null) {
            c1193a.f4179a = Long.valueOf(c1205m.f4244g);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", c1194b.f4182d);
        C1205m m2615b = C1205m.m2615b(j);
        C1205m m2615b2 = C1205m.m2615b(j3);
        C1196d c1196d = (C1196d) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l3 = c1193a.f4179a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new C1194b(m2615b, m2615b2, c1196d, l3 == null ? null : C1205m.m2615b(l3.longValue()), c1194b.f4184f));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f4228r0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f4229s0);
        bundle.putInt("INPUT_MODE_KEY", this.f4231u0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f4232v0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f4233w0);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f4234x0);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f4235y0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f4236z0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f4213A0);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f4214B0);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f4215C0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p106d0.DialogInterfaceOnCancelListenerC1362m, p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: E */
    public final void mo2611E() {
        C0576w0 c0576w0;
        C0576w0 c0576w02;
        WindowInsetsController insetsController;
        WindowInsetsController insetsController2;
        super.mo2611E();
        Dialog dialog = this.f4988g0;
        if (dialog == null) {
            throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
        }
        Window window = dialog.getWindow();
        if (this.f4230t0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f4218F0);
            if (!this.f4219G0) {
                View findViewById = m3276L().findViewById(R.id.fullscreen_header);
                ColorStateList m860C = AbstractC0407d.m860C(findViewById.getBackground());
                Integer valueOf = m860C != null ? Integer.valueOf(m860C.getDefaultColor()) : null;
                int i = Build.VERSION.SDK_INT;
                boolean z2 = false;
                boolean z3 = valueOf == null || valueOf.intValue() == 0;
                int m1595w = AbstractC0730a.m1595w(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z3) {
                    valueOf = Integer.valueOf(m1595w);
                }
                AbstractC0415l.m930C0(window, false);
                window.getContext();
                int m545e = i < 27 ? AbstractC0226a.m545e(AbstractC0730a.m1595w(window.getContext(), android.R.attr.navigationBarColor, -16777216), 128) : 0;
                window.setStatusBarColor(0);
                window.setNavigationBarColor(m545e);
                boolean z4 = AbstractC0730a.m1557D(0) || AbstractC0730a.m1557D(valueOf.intValue());
                C0752e c0752e = new C0752e(window.getDecorView(), 7);
                if (i >= 30) {
                    insetsController2 = window.getInsetsController();
                    C0580y0 c0580y0 = new C0580y0(insetsController2, c0752e);
                    c0580y0.f2027h = window;
                    c0576w0 = c0580y0;
                } else {
                    c0576w0 = new C0576w0(window, c0752e);
                }
                c0576w0.mo1345T(z4);
                boolean m1557D = AbstractC0730a.m1557D(m1595w);
                if (AbstractC0730a.m1557D(m545e) || (m545e == 0 && m1557D)) {
                    z2 = true;
                }
                C0752e c0752e2 = new C0752e(window.getDecorView(), 7);
                if (Build.VERSION.SDK_INT >= 30) {
                    insetsController = window.getInsetsController();
                    C0580y0 c0580y02 = new C0580y0(insetsController, c0752e2);
                    c0580y02.f2027h = window;
                    c0576w02 = c0580y02;
                } else {
                    c0576w02 = new C0576w0(window, c0752e2);
                }
                c0576w02.mo1344S(z2);
                C0043b c0043b = new C0043b(findViewById, findViewById.getLayoutParams().height, findViewById.getPaddingTop());
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                AbstractC0510E.m1162u(findViewById, c0043b);
                this.f4219G0 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = m3287l().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f4218F0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            View decorView = window.getDecorView();
            Dialog dialog2 = this.f4988g0;
            if (dialog2 == null) {
                throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
            }
            decorView.setOnTouchListener(new ViewOnTouchListenerC0428a(dialog2, rect));
        }
        m3275K();
        int i3 = this.f4224n0;
        if (i3 == 0) {
            m2613T();
            throw null;
        }
        m2613T();
        C1194b c1194b = this.f4226p0;
        C1202j c1202j = new C1202j();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i3);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c1194b);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", c1194b.f4183e);
        c1202j.m3279O(bundle);
        this.f4227q0 = c1202j;
        AbstractC1210r abstractC1210r = c1202j;
        if (this.f4231u0 == 1) {
            m2613T();
            C1194b c1194b2 = this.f4226p0;
            AbstractC1210r c1204l = new C1204l();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i3);
            bundle2.putParcelable("DATE_SELECTOR_KEY", null);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", c1194b2);
            c1204l.m3279O(bundle2);
            abstractC1210r = c1204l;
        }
        this.f4225o0 = abstractC1210r;
        this.f4216D0.setText((this.f4231u0 == 1 && m3287l().getConfiguration().orientation == 2) ? this.f4221I0 : this.f4220H0);
        m2613T();
        throw null;
    }

    @Override // p106d0.DialogInterfaceOnCancelListenerC1362m, p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: F */
    public final void mo2612F() {
        this.f4225o0.f4258V.clear();
        super.mo2612F();
    }

    @Override // p106d0.DialogInterfaceOnCancelListenerC1362m
    /* renamed from: R */
    public final Dialog mo435R() {
        Context m3275K = m3275K();
        m3275K();
        int i = this.f4224n0;
        if (i == 0) {
            m2613T();
            throw null;
        }
        Dialog dialog = new Dialog(m3275K, i);
        Context context = dialog.getContext();
        this.f4230t0 = m2610V(context, android.R.attr.windowFullscreen);
        this.f4218F0 = new C0754g(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC2397a.f8083n, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        int color = obtainStyledAttributes.getColor(1, 0);
        obtainStyledAttributes.recycle();
        this.f4218F0.m1643i(context);
        this.f4218F0.m1646l(ColorStateList.valueOf(color));
        C0754g c0754g = this.f4218F0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        c0754g.m1645k(AbstractC0510E.m1150i(decorView));
        return dialog;
    }

    /* renamed from: T */
    public final void m2613T() {
        if (this.f5038g.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
    }

    @Override // p106d0.DialogInterfaceOnCancelListenerC1362m, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f4222l0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // p106d0.DialogInterfaceOnCancelListenerC1362m, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f4223m0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.f5018F;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // p106d0.DialogInterfaceOnCancelListenerC1362m, p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: v */
    public final void mo2608v(Bundle bundle) {
        super.mo2608v(bundle);
        if (bundle == null) {
            bundle = this.f5038g;
        }
        this.f4224n0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f4226p0 = (C1194b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f4228r0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f4229s0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f4231u0 = bundle.getInt("INPUT_MODE_KEY");
        this.f4232v0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f4233w0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f4234x0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f4235y0 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f4236z0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f4213A0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f4214B0 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f4215C0 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence charSequence = this.f4229s0;
        if (charSequence == null) {
            charSequence = m3275K().getResources().getText(this.f4228r0);
        }
        this.f4220H0 = charSequence;
        if (charSequence != null) {
            CharSequence[] split = TextUtils.split(String.valueOf(charSequence), "\n");
            if (split.length > 1) {
                charSequence = split[0];
            }
        } else {
            charSequence = null;
        }
        this.f4221I0 = charSequence;
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: w */
    public final View mo1378w(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(this.f4230t0 ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = inflate.getContext();
        if (this.f4230t0) {
            inflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(m2609U(context), -2));
        } else {
            inflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(m2609U(context), -1));
        }
        TextView textView = (TextView) inflate.findViewById(R.id.mtrl_picker_header_selection_text);
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        textView.setAccessibilityLiveRegion(1);
        this.f4217E0 = (CheckableImageButton) inflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.f4216D0 = (TextView) inflate.findViewById(R.id.mtrl_picker_title_text);
        this.f4217E0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f4217E0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, AbstractC0415l.m962d0(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], AbstractC0415l.m962d0(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f4217E0.setChecked(this.f4231u0 != 0);
        AbstractC0521P.m1224l(this.f4217E0, null);
        CheckableImageButton checkableImageButton2 = this.f4217E0;
        this.f4217E0.setContentDescription(this.f4231u0 == 1 ? checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
        this.f4217E0.setOnClickListener(new ViewOnClickListenerC0599h(6, this));
        m2613T();
        throw null;
    }
}
