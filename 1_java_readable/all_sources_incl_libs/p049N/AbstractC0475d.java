package p049N;

import android.text.PrecomputedText;
import android.text.TextPaint;
import android.webkit.TracingConfig;

/* renamed from: N.d */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0475d {
    /* renamed from: j */
    public static /* synthetic */ PrecomputedText.Params.Builder m1072j(TextPaint textPaint) {
        return new PrecomputedText.Params.Builder(textPaint);
    }

    /* renamed from: r */
    public static /* synthetic */ void m1080r() {
        new TracingConfig.Builder();
    }

    /* renamed from: x */
    public static /* bridge */ /* synthetic */ boolean m1086x(CharSequence charSequence) {
        return charSequence instanceof PrecomputedText;
    }
}
