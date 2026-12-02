package p120h;

import android.app.Dialog;
import p106d0.DialogInterfaceOnCancelListenerC1362m;

/* renamed from: h.E */
/* loaded from: classes.dex */
public class C1412E extends DialogInterfaceOnCancelListenerC1362m {
    @Override // p106d0.DialogInterfaceOnCancelListenerC1362m
    /* renamed from: R */
    public Dialog mo435R() {
        return new DialogC1411D(m3284i(), this.f4982a0);
    }

    @Override // p106d0.DialogInterfaceOnCancelListenerC1362m
    /* renamed from: S */
    public final void mo3267S(Dialog dialog, int i) {
        if (!(dialog instanceof DialogC1411D)) {
            super.mo3267S(dialog, i);
            return;
        }
        DialogC1411D dialogC1411D = (DialogC1411D) dialog;
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        dialogC1411D.m3351f().mo3333g(1);
    }
}
