package p084X0;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.WeakHashMap;
import p024G.AbstractC0226a;
import p028H.AbstractC0265a;
import p055P.AbstractC0521P;

/* renamed from: X0.t */
/* loaded from: classes.dex */
public final class C0898t extends ArrayAdapter {

    /* renamed from: a */
    public ColorStateList f3031a;

    /* renamed from: b */
    public ColorStateList f3032b;

    /* renamed from: c */
    public final /* synthetic */ C0899u f3033c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0898t(C0899u c0899u, Context context, int i, String[] strArr) {
        super(context, i, strArr);
        this.f3033c = c0899u;
        m1835a();
    }

    /* renamed from: a */
    public final void m1835a() {
        ColorStateList colorStateList;
        C0899u c0899u = this.f3033c;
        ColorStateList colorStateList2 = c0899u.f3041m;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.f3032b = colorStateList;
        if (c0899u.f3040l != 0 && c0899u.f3041m != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{AbstractC0226a.m543c(c0899u.f3041m.getColorForState(iArr3, 0), c0899u.f3040l), AbstractC0226a.m543c(c0899u.f3041m.getColorForState(iArr2, 0), c0899u.f3040l), c0899u.f3040l});
        }
        this.f3031a = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            C0899u c0899u = this.f3033c;
            Drawable drawable = null;
            if (c0899u.getText().toString().contentEquals(textView.getText()) && c0899u.f3040l != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(c0899u.f3040l);
                if (this.f3032b != null) {
                    AbstractC0265a.m675h(colorDrawable, this.f3031a);
                    drawable = new RippleDrawable(this.f3032b, colorDrawable, null);
                } else {
                    drawable = colorDrawable;
                }
            }
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            textView.setBackground(drawable);
        }
        return view2;
    }
}
