package p106d0;

import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: d0.i */
/* loaded from: classes.dex */
public final class DialogInterfaceOnCancelListenerC1358i implements DialogInterface.OnCancelListener {

    /* renamed from: b */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC1362m f4972b;

    public DialogInterfaceOnCancelListenerC1358i(DialogInterfaceOnCancelListenerC1362m dialogInterfaceOnCancelListenerC1362m) {
        this.f4972b = dialogInterfaceOnCancelListenerC1362m;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC1362m dialogInterfaceOnCancelListenerC1362m = this.f4972b;
        Dialog dialog = dialogInterfaceOnCancelListenerC1362m.f4988g0;
        if (dialog != null) {
            dialogInterfaceOnCancelListenerC1362m.onCancel(dialog);
        }
    }
}
