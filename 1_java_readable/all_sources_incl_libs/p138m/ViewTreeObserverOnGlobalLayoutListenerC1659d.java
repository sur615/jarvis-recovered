package p138m;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import p141n.C1780J0;
import p141n.C1783L;
import p141n.C1789O;

/* renamed from: m.d */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1659d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: b */
    public final /* synthetic */ int f5993b;

    /* renamed from: c */
    public final /* synthetic */ Object f5994c;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC1659d(int i, Object obj) {
        this.f5993b = i;
        this.f5994c = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f5993b) {
            case 0:
                ViewOnKeyListenerC1662g viewOnKeyListenerC1662g = (ViewOnKeyListenerC1662g) this.f5994c;
                if (viewOnKeyListenerC1662g.mo3717b()) {
                    ArrayList arrayList = viewOnKeyListenerC1662g.f6009i;
                    if (arrayList.size() > 0 && !((C1661f) arrayList.get(0)).f5999a.f6207z) {
                        View view = viewOnKeyListenerC1662g.f6016p;
                        if (view != null && view.isShown()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((C1661f) it.next()).f5999a.mo3718e();
                            }
                            break;
                        } else {
                            viewOnKeyListenerC1662g.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                ViewOnKeyListenerC1654D viewOnKeyListenerC1654D = (ViewOnKeyListenerC1654D) this.f5994c;
                if (viewOnKeyListenerC1654D.mo3717b()) {
                    C1780J0 c1780j0 = viewOnKeyListenerC1654D.f5960i;
                    if (!c1780j0.f6207z) {
                        View view2 = viewOnKeyListenerC1654D.f5965n;
                        if (view2 != null && view2.isShown()) {
                            c1780j0.mo3718e();
                            break;
                        } else {
                            viewOnKeyListenerC1654D.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 2:
                C1789O c1789o = (C1789O) this.f5994c;
                if (!c1789o.getInternalPopup().mo4022b()) {
                    c1789o.f6258g.mo4024d(c1789o.getTextDirection(), c1789o.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = c1789o.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    break;
                }
                break;
            default:
                C1783L c1783l = (C1783L) this.f5994c;
                C1789O c1789o2 = c1783l.f6234H;
                c1783l.getClass();
                if (!c1789o2.isAttachedToWindow() || !c1789o2.getGlobalVisibleRect(c1783l.f6232F)) {
                    c1783l.dismiss();
                    break;
                } else {
                    c1783l.m4032s();
                    c1783l.mo3718e();
                    break;
                }
                break;
        }
    }
}
