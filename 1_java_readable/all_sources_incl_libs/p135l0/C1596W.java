package p135l0;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* renamed from: l0.W */
/* loaded from: classes.dex */
public class C1596W extends ViewGroup.MarginLayoutParams {

    /* renamed from: a */
    public AbstractC1623l0 f5693a;

    /* renamed from: b */
    public final Rect f5694b;

    /* renamed from: c */
    public boolean f5695c;

    /* renamed from: d */
    public boolean f5696d;

    public C1596W(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5694b = new Rect();
        this.f5695c = true;
        this.f5696d = false;
    }

    public C1596W(int i, int i3) {
        super(i, i3);
        this.f5694b = new Rect();
        this.f5695c = true;
        this.f5696d = false;
    }

    public C1596W(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f5694b = new Rect();
        this.f5695c = true;
        this.f5696d = false;
    }

    public C1596W(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f5694b = new Rect();
        this.f5695c = true;
        this.f5696d = false;
    }

    public C1596W(C1596W c1596w) {
        super((ViewGroup.LayoutParams) c1596w);
        this.f5694b = new Rect();
        this.f5695c = true;
        this.f5696d = false;
    }
}
