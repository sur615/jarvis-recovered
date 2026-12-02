package p084X0;

import android.text.Editable;
import p052O0.AbstractC0495j;

/* renamed from: X0.j */
/* loaded from: classes.dex */
public final class C0888j extends AbstractC0495j {

    /* renamed from: b */
    public final /* synthetic */ C0892n f2961b;

    public C0888j(C0892n c0892n) {
        this.f2961b = c0892n;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.f2961b.m1810b().mo1784a();
    }

    @Override // p052O0.AbstractC0495j, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i3, int i4) {
        this.f2961b.m1810b().mo1823b();
    }
}
