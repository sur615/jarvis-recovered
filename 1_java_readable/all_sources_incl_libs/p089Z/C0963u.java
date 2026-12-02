package p089Z;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Z.u */
/* loaded from: classes.dex */
public final class C0963u implements TextWatcher, SpanWatcher {

    /* renamed from: b */
    public final Object f3174b;

    /* renamed from: c */
    public final AtomicInteger f3175c = new AtomicInteger(0);

    public C0963u(Object obj) {
        this.f3174b = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f3174b).afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i3, int i4) {
        ((TextWatcher) this.f3174b).beforeTextChanged(charSequence, i, i3, i4);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i, int i3) {
        if (this.f3175c.get() <= 0 || !(obj instanceof C0966x)) {
            ((SpanWatcher) this.f3174b).onSpanAdded(spannable, obj, i, i3);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i, int i3, int i4, int i5) {
        int i6;
        int i7;
        if (this.f3175c.get() <= 0 || !(obj instanceof C0966x)) {
            if (Build.VERSION.SDK_INT < 28) {
                if (i > i3) {
                    i = 0;
                }
                if (i4 > i5) {
                    i6 = i;
                    i7 = 0;
                    ((SpanWatcher) this.f3174b).onSpanChanged(spannable, obj, i6, i3, i7, i5);
                }
            }
            i6 = i;
            i7 = i4;
            ((SpanWatcher) this.f3174b).onSpanChanged(spannable, obj, i6, i3, i7, i5);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i, int i3) {
        if (this.f3175c.get() <= 0 || !(obj instanceof C0966x)) {
            ((SpanWatcher) this.f3174b).onSpanRemoved(spannable, obj, i, i3);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i3, int i4) {
        ((TextWatcher) this.f3174b).onTextChanged(charSequence, i, i3, i4);
    }
}
