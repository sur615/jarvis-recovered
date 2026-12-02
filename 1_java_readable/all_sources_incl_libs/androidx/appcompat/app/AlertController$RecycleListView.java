package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import p116g.AbstractC1399a;

/* loaded from: classes.dex */
public class AlertController$RecycleListView extends ListView {

    /* renamed from: b */
    public final int f3263b;

    /* renamed from: c */
    public final int f3264c;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1399a.f5122t);
        this.f3264c = obtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.f3263b = obtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
