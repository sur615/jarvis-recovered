package p005B0;

import android.view.View;
import p055P.C0574v0;
import p055P.InterfaceC0561p;

/* renamed from: B0.b */
/* loaded from: classes.dex */
public final class C0043b implements InterfaceC0561p {

    /* renamed from: b */
    public int f124b;

    /* renamed from: c */
    public final View f125c;

    /* renamed from: d */
    public int f126d;

    public C0043b(View view) {
        this.f125c = view;
    }

    @Override // p055P.InterfaceC0561p
    /* renamed from: f */
    public C0574v0 mo91f(View view, C0574v0 c0574v0) {
        int i = c0574v0.f2018a.mo1313f(7).f822b;
        View view2 = this.f125c;
        int i3 = this.f124b;
        if (i3 >= 0) {
            view2.getLayoutParams().height = i3 + i;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f126d + i, view2.getPaddingRight(), view2.getPaddingBottom());
        return c0574v0;
    }

    public C0043b(View view, int i, int i3) {
        this.f124b = i;
        this.f125c = view;
        this.f126d = i3;
    }
}
