package p052O0;

import android.text.TextPaint;
import java.lang.ref.WeakReference;
import p037J0.C0367b;
import p037J0.C0371f;
import p064R0.C0709d;

/* renamed from: O0.i */
/* loaded from: classes.dex */
public final class C0494i {

    /* renamed from: c */
    public float f1862c;

    /* renamed from: e */
    public final WeakReference f1864e;

    /* renamed from: f */
    public C0709d f1865f;

    /* renamed from: a */
    public final TextPaint f1860a = new TextPaint(1);

    /* renamed from: b */
    public final C0367b f1861b = new C0367b(1, this);

    /* renamed from: d */
    public boolean f1863d = true;

    public C0494i(C0371f c0371f) {
        this.f1864e = new WeakReference(null);
        this.f1864e = new WeakReference(c0371f);
    }

    /* renamed from: a */
    public final float m1114a(String str) {
        if (!this.f1863d) {
            return this.f1862c;
        }
        TextPaint textPaint = this.f1860a;
        this.f1862c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        if (str != null) {
            Math.abs(textPaint.getFontMetrics().ascent);
        }
        this.f1863d = false;
        return this.f1862c;
    }
}
