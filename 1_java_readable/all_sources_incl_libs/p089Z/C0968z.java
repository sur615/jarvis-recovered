package p089Z;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;
import p075U0.C0752e;

/* renamed from: Z.z */
/* loaded from: classes.dex */
public final class C0968z implements Spannable {

    /* renamed from: b */
    public boolean f3187b = false;

    /* renamed from: c */
    public Spannable f3188c;

    public C0968z(Spannable spannable) {
        this.f3188c = spannable;
    }

    /* renamed from: a */
    public final void m1986a() {
        Spannable spannable = this.f3188c;
        if (!this.f3187b) {
            if ((Build.VERSION.SDK_INT < 28 ? new C0752e() : new C0967y()).mo1634z(spannable)) {
                this.f3188c = new SpannableString(spannable);
            }
        }
        this.f3187b = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f3188c.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f3188c.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f3188c.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f3188c.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f3188c.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f3188c.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i, int i3, Class cls) {
        return this.f3188c.getSpans(i, i3, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f3188c.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i3, Class cls) {
        return this.f3188c.nextSpanTransition(i, i3, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        m1986a();
        this.f3188c.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i3, int i4) {
        m1986a();
        this.f3188c.setSpan(obj, i, i3, i4);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i3) {
        return this.f3188c.subSequence(i, i3);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f3188c.toString();
    }
}
