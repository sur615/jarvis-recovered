package p061Q1;

import android.content.DialogInterface;
import android.widget.EditText;
import androidx.lifecycle.AbstractC1023Y;
import com.jarvis.assistant.p104ui.memory.MemoryActivity;
import com.jarvis.assistant.p104ui.settings.SettingsFragment;
import kotlin.jvm.internal.AbstractC1547i;
import p034I1.C0341j;
import p043L1.C0438i;
import p043L1.C0439j;
import p065R1.C0714e;
import p163s2.AbstractC2049j;
import p167t2.AbstractC2168v;

/* renamed from: Q1.e */
/* loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0657e implements DialogInterface.OnClickListener {

    /* renamed from: b */
    public final /* synthetic */ int f2232b;

    /* renamed from: c */
    public final /* synthetic */ Object f2233c;

    /* renamed from: d */
    public final /* synthetic */ Object f2234d;

    public /* synthetic */ DialogInterfaceOnClickListenerC0657e(Object obj, int i, Object obj2) {
        this.f2232b = i;
        this.f2233c = obj;
        this.f2234d = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Object obj = this.f2234d;
        Object obj2 = this.f2233c;
        switch (this.f2232b) {
            case 0:
                String str = ((String[]) obj2)[i];
                C0674v c0674v = (C0674v) obj;
                c0674v.m1440S().m797t(str);
                C0438i c0438i = c0674v.f2263V;
                AbstractC1547i.m3502b(c0438i);
                c0438i.f1648t.setText(str);
                dialogInterface.dismiss();
                break;
            case 1:
                int i3 = MemoryActivity.f4738H;
                MemoryActivity memoryActivity = (MemoryActivity) obj2;
                AbstractC2168v.m4514q(AbstractC1023Y.m2215e(memoryActivity), null, null, new C0714e(memoryActivity, (C0341j) obj, null), 3);
                break;
            case 2:
                String str2 = ((String[]) obj2)[i];
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                settingsFragment.m3151Q().m797t(str2);
                C0439j c0439j = settingsFragment.f4773V;
                AbstractC1547i.m3502b(c0439j);
                c0439j.f1676t.setText(str2);
                dialogInterface.dismiss();
                break;
            default:
                String obj3 = AbstractC2049j.m4303h1(((EditText) obj2).getText().toString()).toString();
                if (!AbstractC2049j.m4286Q0(obj3)) {
                    SettingsFragment settingsFragment2 = (SettingsFragment) obj;
                    settingsFragment2.m3151Q().m798u(obj3);
                    settingsFragment2.m3152R();
                    break;
                }
                break;
        }
    }
}
