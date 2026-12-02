package p055P;

import android.graphics.Rect;
import android.view.DisplayCutout;
import java.util.List;

/* renamed from: P.h */
/* loaded from: classes.dex */
public abstract class AbstractC0545h {
    /* renamed from: a */
    public static DisplayCutout m1264a(Rect rect, List<Rect> list) {
        return new DisplayCutout(rect, list);
    }

    /* renamed from: b */
    public static List<Rect> m1265b(DisplayCutout displayCutout) {
        return displayCutout.getBoundingRects();
    }

    /* renamed from: c */
    public static int m1266c(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    /* renamed from: d */
    public static int m1267d(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    /* renamed from: e */
    public static int m1268e(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    /* renamed from: f */
    public static int m1269f(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }
}
