package p065R1;

import android.content.DialogInterface;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.lifecycle.AbstractC1023Y;
import com.jarvis.assistant.p104ui.memory.MemoryActivity;
import p034I1.C0341j;
import p163s2.AbstractC2049j;
import p167t2.AbstractC2168v;

/* renamed from: R1.d */
/* loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0713d implements DialogInterface.OnClickListener {

    /* renamed from: b */
    public final /* synthetic */ int f2378b = 0;

    /* renamed from: c */
    public final /* synthetic */ EditText f2379c;

    /* renamed from: d */
    public final /* synthetic */ MemoryActivity f2380d;

    /* renamed from: e */
    public final /* synthetic */ Object f2381e;

    public /* synthetic */ DialogInterfaceOnClickListenerC0713d(EditText editText, Spinner spinner, MemoryActivity memoryActivity) {
        this.f2379c = editText;
        this.f2381e = spinner;
        this.f2380d = memoryActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Object obj = this.f2381e;
        MemoryActivity memoryActivity = this.f2380d;
        EditText editText = this.f2379c;
        switch (this.f2378b) {
            case 0:
                int i3 = MemoryActivity.f4738H;
                String obj2 = AbstractC2049j.m4303h1(editText.getText().toString()).toString();
                String obj3 = ((Spinner) obj).getSelectedItem().toString();
                if (!AbstractC2049j.m4286Q0(obj2)) {
                    AbstractC2168v.m4514q(AbstractC1023Y.m2215e(memoryActivity), null, null, new C0718i(memoryActivity, obj2, obj3, null), 3);
                    break;
                }
                break;
            default:
                int i4 = MemoryActivity.f4738H;
                String obj4 = AbstractC2049j.m4303h1(editText.getText().toString()).toString();
                if (!AbstractC2049j.m4286Q0(obj4)) {
                    AbstractC2168v.m4514q(AbstractC1023Y.m2215e(memoryActivity), null, null, new C0719j(memoryActivity, (C0341j) obj, obj4, null), 3);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ DialogInterfaceOnClickListenerC0713d(EditText editText, MemoryActivity memoryActivity, C0341j c0341j) {
        this.f2379c = editText;
        this.f2380d = memoryActivity;
        this.f2381e = c0341j;
    }
}
