package p057P1;

import android.content.Context;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import com.google.android.material.datepicker.C1203k;
import com.jarvis.assistant.p104ui.permission.PermissionActivity;
import com.jarvis.assistant.p104ui.settings.OverlayAvatarActivity;
import p084X0.C0882d;
import p084X0.C0887i;
import p084X0.C0900v;
import p133k2.InterfaceC1517a;

/* renamed from: P1.h */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0599h implements View.OnClickListener {

    /* renamed from: b */
    public final /* synthetic */ int f2060b;

    /* renamed from: c */
    public final /* synthetic */ Object f2061c;

    public /* synthetic */ ViewOnClickListenerC0599h(int i, Object obj) {
        this.f2060b = i;
        this.f2061c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f2061c;
        switch (this.f2060b) {
            case 0:
                Toast.makeText((Context) obj, "Playing response...", 0).show();
                return;
            case 1:
                int i = PermissionActivity.f4745M;
                ((InterfaceC1517a) obj).invoke();
                return;
            case 2:
                int i3 = OverlayAvatarActivity.f4763E;
                ((OverlayAvatarActivity) obj).finish();
                return;
            case 3:
                C0882d c0882d = (C0882d) obj;
                EditText editText = c0882d.f2937i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                c0882d.m1825q();
                return;
            case 4:
                ((C0887i) obj).m1804u();
                return;
            case 5:
                C0900v c0900v = (C0900v) obj;
                EditText editText2 = c0900v.f3043f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = c0900v.f3043f;
                if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    c0900v.f3043f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    c0900v.f3043f.setTransformationMethod(null);
                }
                if (selectionEnd >= 0) {
                    c0900v.f3043f.setSelection(selectionEnd);
                }
                c0900v.m1825q();
                return;
            default:
                ((C1203k) obj).m2613T();
                throw null;
        }
    }
}
