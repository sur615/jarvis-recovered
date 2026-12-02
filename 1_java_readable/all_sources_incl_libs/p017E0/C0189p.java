package p017E0;

import android.app.Dialog;
import android.content.Context;
import android.util.TypedValue;
import com.jarvis.assistant.R;
import p120h.C1412E;

/* renamed from: E0.p */
/* loaded from: classes.dex */
public class C0189p extends C1412E {
    @Override // p120h.C1412E, p106d0.DialogInterfaceOnCancelListenerC1362m
    /* renamed from: R */
    public final Dialog mo435R() {
        Context m3284i = m3284i();
        int i = this.f4982a0;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            i = m3284i.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog;
        }
        DialogC0188o dialogC0188o = new DialogC0188o(m3284i, i);
        dialogC0188o.f681k = true;
        dialogC0188o.f682l = true;
        dialogC0188o.f687q = new C0186m(dialogC0188o);
        dialogC0188o.m3351f().mo3333g(1);
        dialogC0188o.f685o = dialogC0188o.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
        return dialogC0188o;
    }
}
