package p090Z0;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p134l.C1564c;

/* renamed from: Z0.a */
/* loaded from: classes.dex */
public abstract class AbstractC0969a {

    /* renamed from: a */
    public static final int[] f3189a = {R.attr.theme, com.jarvis.assistant.R.attr.theme};

    /* renamed from: b */
    public static final int[] f3190b = {com.jarvis.assistant.R.attr.materialThemeOverlay};

    /* renamed from: a */
    public static Context m1987a(Context context, AttributeSet attributeSet, int i, int i3) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3190b, i, i3);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        boolean z2 = (context instanceof C1564c) && ((C1564c) context).f5541a == resourceId;
        if (resourceId == 0 || z2) {
            return context;
        }
        C1564c c1564c = new C1564c(context, resourceId);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f3189a);
        int resourceId2 = obtainStyledAttributes2.getResourceId(0, 0);
        int resourceId3 = obtainStyledAttributes2.getResourceId(1, 0);
        obtainStyledAttributes2.recycle();
        if (resourceId2 == 0) {
            resourceId2 = resourceId3;
        }
        if (resourceId2 != 0) {
            c1564c.getTheme().applyStyle(resourceId2, true);
        }
        return c1564c;
    }
}
