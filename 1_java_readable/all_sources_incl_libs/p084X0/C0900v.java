package p084X0;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.jarvis.assistant.R;
import p057P1.ViewOnClickListenerC0599h;

/* renamed from: X0.v */
/* loaded from: classes.dex */
public final class C0900v extends AbstractC0893o {

    /* renamed from: e */
    public final int f3042e;

    /* renamed from: f */
    public EditText f3043f;

    /* renamed from: g */
    public final ViewOnClickListenerC0599h f3044g;

    public C0900v(C0892n c0892n, int i) {
        super(c0892n);
        this.f3042e = R.drawable.design_password_eye;
        this.f3044g = new ViewOnClickListenerC0599h(5, this);
        if (i != 0) {
            this.f3042e = i;
        }
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: b */
    public final void mo1823b() {
        m1825q();
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: c */
    public final int mo1785c() {
        return R.string.password_toggle_content_description;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: d */
    public final int mo1786d() {
        return this.f3042e;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: f */
    public final View.OnClickListener mo1788f() {
        return this.f3044g;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: k */
    public final boolean mo1824k() {
        return true;
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: l */
    public final boolean mo1800l() {
        EditText editText = this.f3043f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: m */
    public final void mo1790m(EditText editText) {
        this.f3043f = editText;
        m1825q();
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: r */
    public final void mo1792r() {
        EditText editText = this.f3043f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f3043f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // p084X0.AbstractC0893o
    /* renamed from: s */
    public final void mo1793s() {
        EditText editText = this.f3043f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
