package p084X0;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.jarvis.assistant.R;
import p001A0.AbstractC0001a;
import p012D.RunnableC0140a;
import p040K2.AbstractC0407d;
import p057P1.ViewOnClickListenerC0599h;

/* renamed from: X0.d */
/* loaded from: classes.dex */
public final class C0882d extends AbstractC0893o {

    /* renamed from: e */
    public final int f2933e;

    /* renamed from: f */
    public final int f2934f;

    /* renamed from: g */
    public final TimeInterpolator f2935g;

    /* renamed from: h */
    public final TimeInterpolator f2936h;

    /* renamed from: i */
    public EditText f2937i;

    /* renamed from: j */
    public final ViewOnClickListenerC0599h f2938j;

    /* renamed from: k */
    public final ViewOnFocusChangeListenerC0879a f2939k;

    /* renamed from: l */
    public AnimatorSet f2940l;

    /* renamed from: m */
    public ValueAnimator f2941m;

    public C0882d(C0892n c0892n) {
        super(c0892n);
        this.f2938j = new ViewOnClickListenerC0599h(3, this);
        this.f2939k = new ViewOnFocusChangeListenerC0879a(this, 0);
        this.f2933e = AbstractC0407d.m876j0(c0892n.getContext(), R.attr.motionDurationShort3, 100);
        this.f2934f = AbstractC0407d.m876j0(c0892n.getContext(), R.attr.motionDurationShort3, 150);
        this.f2935g = AbstractC0407d.m878k0(c0892n.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC0001a.f2a);
        this.f2936h = AbstractC0407d.m878k0(c0892n.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC0001a.f5d);
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: a */
    public final void mo1784a() {
        if (this.f2992b.f2984q != null) {
            return;
        }
        m1794t(m1795u());
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: c */
    public final int mo1785c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: d */
    public final int mo1786d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: e */
    public final View.OnFocusChangeListener mo1787e() {
        return this.f2939k;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: f */
    public final View.OnClickListener mo1788f() {
        return this.f2938j;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: g */
    public final View.OnFocusChangeListener mo1789g() {
        return this.f2939k;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: m */
    public final void mo1790m(EditText editText) {
        this.f2937i = editText;
        this.f2991a.setEndIconVisible(m1795u());
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: p */
    public final void mo1791p(boolean z2) {
        if (this.f2992b.f2984q == null) {
            return;
        }
        m1794t(z2);
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: r */
    public final void mo1792r() {
        final int i = 1;
        final int i3 = 0;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(this.f2936h);
        ofFloat.setDuration(this.f2934f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: X0.b

            /* renamed from: b */
            public final /* synthetic */ C0882d f2930b;

            {
                this.f2930b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i) {
                    case 0:
                        C0882d c0882d = this.f2930b;
                        c0882d.getClass();
                        c0882d.f2994d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C0882d c0882d2 = this.f2930b;
                        c0882d2.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c0882d2.f2994d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f2935g;
        ofFloat2.setInterpolator(timeInterpolator);
        int i4 = this.f2933e;
        ofFloat2.setDuration(i4);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: X0.b

            /* renamed from: b */
            public final /* synthetic */ C0882d f2930b;

            {
                this.f2930b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i3) {
                    case 0:
                        C0882d c0882d = this.f2930b;
                        c0882d.getClass();
                        c0882d.f2994d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C0882d c0882d2 = this.f2930b;
                        c0882d2.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c0882d2.f2994d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f2940l = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2);
        this.f2940l.addListener(new C0881c(this, i3));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat3.setInterpolator(timeInterpolator);
        ofFloat3.setDuration(i4);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: X0.b

            /* renamed from: b */
            public final /* synthetic */ C0882d f2930b;

            {
                this.f2930b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i3) {
                    case 0:
                        C0882d c0882d = this.f2930b;
                        c0882d.getClass();
                        c0882d.f2994d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C0882d c0882d2 = this.f2930b;
                        c0882d2.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c0882d2.f2994d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                }
            }
        });
        this.f2941m = ofFloat3;
        ofFloat3.addListener(new C0881c(this, i));
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: s */
    public final void mo1793s() {
        EditText editText = this.f2937i;
        if (editText != null) {
            editText.post(new RunnableC0140a(8, this));
        }
    }

    /* renamed from: t */
    public final void m1794t(boolean z2) {
        boolean z3 = this.f2992b.m1812d() == z2;
        if (z2 && !this.f2940l.isRunning()) {
            this.f2941m.cancel();
            this.f2940l.start();
            if (z3) {
                this.f2940l.end();
                return;
            }
            return;
        }
        if (z2) {
            return;
        }
        this.f2940l.cancel();
        this.f2941m.start();
        if (z3) {
            this.f2941m.end();
        }
    }

    /* renamed from: u */
    public final boolean m1795u() {
        EditText editText = this.f2937i;
        return editText != null && (editText.hasFocus() || this.f2994d.hasFocus()) && this.f2937i.getText().length() > 0;
    }
}
