package p141n;

import android.widget.TextView;

/* renamed from: n.T */
/* loaded from: classes.dex */
public abstract class AbstractC1798T {
    /* renamed from: a */
    public static int m4050a(TextView textView) {
        return textView.getAutoSizeStepGranularity();
    }

    /* renamed from: b */
    public static void m4051b(TextView textView, int i, int i3, int i4, int i5) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(i, i3, i4, i5);
    }

    /* renamed from: c */
    public static void m4052c(TextView textView, int[] iArr, int i) {
        textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
    }

    /* renamed from: d */
    public static boolean m4053d(TextView textView, String str) {
        return textView.setFontVariationSettings(str);
    }
}
