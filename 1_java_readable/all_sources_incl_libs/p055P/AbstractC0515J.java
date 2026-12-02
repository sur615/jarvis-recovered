package p055P;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import java.util.List;
import p071T.AbstractC0731a;

/* renamed from: P.J */
/* loaded from: classes.dex */
public abstract class AbstractC0515J {
    /* renamed from: a */
    public static View.AccessibilityDelegate m1198a(View view) {
        return view.getAccessibilityDelegate();
    }

    /* renamed from: b */
    public static ContentCaptureSession m1199b(View view) {
        return view.getContentCaptureSession();
    }

    /* renamed from: c */
    public static List<Rect> m1200c(View view) {
        return view.getSystemGestureExclusionRects();
    }

    /* renamed from: d */
    public static void m1201d(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i3) {
        view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i3);
    }

    /* renamed from: e */
    public static void m1202e(View view, AbstractC0731a abstractC0731a) {
        view.setContentCaptureSession(null);
    }

    /* renamed from: f */
    public static void m1203f(View view, List<Rect> list) {
        view.setSystemGestureExclusionRects(list);
    }
}
