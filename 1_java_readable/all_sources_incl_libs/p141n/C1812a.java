package p141n;

import androidx.appcompat.widget.ActionBarContextView;
import p055P.InterfaceC0530Z;

/* renamed from: n.a */
/* loaded from: classes.dex */
public final class C1812a implements InterfaceC0530Z {

    /* renamed from: a */
    public boolean f6304a = false;

    /* renamed from: b */
    public int f6305b;

    /* renamed from: c */
    public final /* synthetic */ ActionBarContextView f6306c;

    public C1812a(ActionBarContextView actionBarContextView) {
        this.f6306c = actionBarContextView;
    }

    @Override // p055P.InterfaceC0530Z
    /* renamed from: a */
    public final void mo1244a() {
        if (this.f6304a) {
            return;
        }
        ActionBarContextView actionBarContextView = this.f6306c;
        actionBarContextView.f3309g = null;
        super/*android.view.View*/.setVisibility(this.f6305b);
    }

    @Override // p055P.InterfaceC0530Z
    /* renamed from: b */
    public final void mo911b() {
        this.f6304a = true;
    }

    @Override // p055P.InterfaceC0530Z
    /* renamed from: c */
    public final void mo912c() {
        super/*android.view.View*/.setVisibility(0);
        this.f6304a = false;
    }
}
