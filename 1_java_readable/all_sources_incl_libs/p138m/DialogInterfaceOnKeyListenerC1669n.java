package p138m;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import p120h.DialogInterfaceC1427f;

/* renamed from: m.n */
/* loaded from: classes.dex */
public final class DialogInterfaceOnKeyListenerC1669n implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC1679x {

    /* renamed from: b */
    public SubMenuC1655E f6066b;

    /* renamed from: c */
    public DialogInterfaceC1427f f6067c;

    /* renamed from: d */
    public C1664i f6068d;

    @Override // p138m.InterfaceC1679x
    /* renamed from: a */
    public final void mo3396a(MenuC1668m menuC1668m, boolean z2) {
        DialogInterfaceC1427f dialogInterfaceC1427f;
        if ((z2 || menuC1668m == this.f6066b) && (dialogInterfaceC1427f = this.f6067c) != null) {
            dialogInterfaceC1427f.dismiss();
        }
    }

    @Override // p138m.InterfaceC1679x
    /* renamed from: b */
    public final boolean mo3397b(MenuC1668m menuC1668m) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C1664i c1664i = this.f6068d;
        if (c1664i.f6034g == null) {
            c1664i.f6034g = new C1663h(c1664i);
        }
        this.f6066b.m3761q(c1664i.f6034g.getItem(i), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f6068d.mo3720a(this.f6066b, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        SubMenuC1655E subMenuC1655E = this.f6066b;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f6067c.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f6067c.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                subMenuC1655E.m3755c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return subMenuC1655E.performShortcut(i, keyEvent, 0);
    }
}
