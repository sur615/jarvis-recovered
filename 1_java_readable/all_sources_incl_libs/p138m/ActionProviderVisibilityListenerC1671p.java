package p138m;

import android.view.ActionProvider;
import p135l0.C1606d;

/* renamed from: m.p */
/* loaded from: classes.dex */
public final class ActionProviderVisibilityListenerC1671p implements ActionProvider.VisibilityListener {

    /* renamed from: a */
    public C1606d f6098a;

    /* renamed from: b */
    public final ActionProvider f6099b;

    /* renamed from: c */
    public final /* synthetic */ MenuItemC1675t f6100c;

    public ActionProviderVisibilityListenerC1671p(MenuItemC1675t menuItemC1675t, ActionProvider actionProvider) {
        this.f6100c = menuItemC1675t;
        this.f6099b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z2) {
        C1606d c1606d = this.f6098a;
        if (c1606d != null) {
            MenuC1668m menuC1668m = ((C1670o) c1606d.f5726c).f6085n;
            menuC1668m.f6049h = true;
            menuC1668m.m3760p(true);
        }
    }
}
