package p106d0;

import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: d0.j */
/* loaded from: classes.dex */
public final class DialogInterfaceOnDismissListenerC1359j implements DialogInterface.OnDismissListener {

    /* renamed from: b */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC1362m f4973b;

    public DialogInterfaceOnDismissListenerC1359j(DialogInterfaceOnCancelListenerC1362m dialogInterfaceOnCancelListenerC1362m) {
        this.f4973b = dialogInterfaceOnCancelListenerC1362m;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC1362m dialogInterfaceOnCancelListenerC1362m = this.f4973b;
        Dialog dialog = dialogInterfaceOnCancelListenerC1362m.f4988g0;
        if (dialog != null) {
            dialogInterfaceOnCancelListenerC1362m.onDismiss(dialog);
        }
    }
}
