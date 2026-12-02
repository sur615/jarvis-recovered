package p089Z;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;
import p051O.AbstractC0485e;

/* renamed from: Z.v */
/* loaded from: classes.dex */
public final class C0964v extends SpannableStringBuilder {

    /* renamed from: b */
    public final Class f3176b;

    /* renamed from: c */
    public final ArrayList f3177c;

    public C0964v(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f3177c = new ArrayList();
        AbstractC0485e.m1095d("watcherClass cannot be null", cls);
        this.f3176b = cls;
    }

    /* renamed from: a */
    public final void m1978a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f3177c;
            if (i >= arrayList.size()) {
                return;
            }
            ((C0963u) arrayList.get(i)).f3175c.incrementAndGet();
            i++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    /* renamed from: b */
    public final void m1979b() {
        m1982e();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f3177c;
            if (i >= arrayList.size()) {
                return;
            }
            ((C0963u) arrayList.get(i)).onTextChanged(this, 0, length(), length());
            i++;
        }
    }

    /* renamed from: c */
    public final C0963u m1980c(Object obj) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f3177c;
            if (i >= arrayList.size()) {
                return null;
            }
            C0963u c0963u = (C0963u) arrayList.get(i);
            if (c0963u.f3174b == obj) {
                return c0963u;
            }
            i++;
        }
    }

    /* renamed from: d */
    public final boolean m1981d(Object obj) {
        if (obj != null) {
            if (this.f3176b == obj.getClass()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable delete(int i, int i3) {
        super.delete(i, i3);
        return this;
    }

    /* renamed from: e */
    public final void m1982e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f3177c;
            if (i >= arrayList.size()) {
                return;
            }
            ((C0963u) arrayList.get(i)).f3175c.decrementAndGet();
            i++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        C0963u m1980c;
        if (m1981d(obj) && (m1980c = m1980c(obj)) != null) {
            obj = m1980c;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        C0963u m1980c;
        if (m1981d(obj) && (m1980c = m1980c(obj)) != null) {
            obj = m1980c;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        C0963u m1980c;
        if (m1981d(obj) && (m1980c = m1980c(obj)) != null) {
            obj = m1980c;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final Object[] getSpans(int i, int i3, Class cls) {
        if (this.f3176b != cls) {
            return super.getSpans(i, i3, cls);
        }
        C0963u[] c0963uArr = (C0963u[]) super.getSpans(i, i3, C0963u.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, c0963uArr.length);
        for (int i4 = 0; i4 < c0963uArr.length; i4++) {
            objArr[i4] = c0963uArr[i4].f3174b;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i, int i3, Class cls) {
        if (cls == null || this.f3176b == cls) {
            cls = C0963u.class;
        }
        return super.nextSpanTransition(i, i3, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        C0963u c0963u;
        if (m1981d(obj)) {
            c0963u = m1980c(obj);
            if (c0963u != null) {
                obj = c0963u;
            }
        } else {
            c0963u = null;
        }
        super.removeSpan(obj);
        if (c0963u != null) {
            this.f3177c.remove(c0963u);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i3, CharSequence charSequence) {
        replace(i, i3, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i, int i3, int i4) {
        if (m1981d(obj)) {
            C0963u c0963u = new C0963u(obj);
            this.f3177c.add(c0963u);
            obj = c0963u;
        }
        super.setSpan(obj, i, i3, i4);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int i, int i3) {
        return new C0964v(this.f3176b, this, i, i3);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int i, int i3) {
        super.delete(i, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i3, CharSequence charSequence, int i4, int i5) {
        replace(i, i3, charSequence, i4, i5);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i, CharSequence charSequence, int i3, int i4) {
        super.insert(i, charSequence, i3, i4);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i3, CharSequence charSequence) {
        m1978a();
        super.replace(i, i3, charSequence);
        m1982e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(char c3) {
        super.append(c3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence, int i3, int i4) {
        super.insert(i, charSequence, i3, i4);
        return this;
    }

    public C0964v(Class cls, C0964v c0964v, int i, int i3) {
        super(c0964v, i, i3);
        this.f3177c = new ArrayList();
        AbstractC0485e.m1095d("watcherClass cannot be null", cls);
        this.f3176b = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char c3) {
        super.append(c3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(char c3) {
        super.append(c3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i3, CharSequence charSequence, int i4, int i5) {
        m1978a();
        super.replace(i, i3, charSequence, i4, i5);
        m1982e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence, int i, int i3) {
        super.append(charSequence, i, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence, int i, int i3) {
        super.append(charSequence, i, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i3) {
        super.append(charSequence, i, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i) {
        super.append(charSequence, obj, i);
        return this;
    }
}
