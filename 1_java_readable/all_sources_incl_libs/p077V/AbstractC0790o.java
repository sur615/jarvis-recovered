package p077V;

import android.icu.text.DecimalFormatSymbols;
import android.text.PrecomputedText;
import android.widget.TextView;

/* renamed from: V.o */
/* loaded from: classes.dex */
public abstract class AbstractC0790o {
    /* renamed from: a */
    public static CharSequence m1699a(PrecomputedText precomputedText) {
        return precomputedText;
    }

    /* renamed from: b */
    public static String[] m1700b(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    /* renamed from: c */
    public static PrecomputedText.Params m1701c(TextView textView) {
        return textView.getTextMetricsParams();
    }

    /* renamed from: d */
    public static void m1702d(TextView textView, int i) {
        textView.setFirstBaselineToTopHeight(i);
    }
}
