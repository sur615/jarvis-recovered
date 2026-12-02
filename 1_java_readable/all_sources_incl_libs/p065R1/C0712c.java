package p065R1;

import android.util.TypedValue;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.jarvis.assistant.R;
import com.jarvis.assistant.p104ui.memory.MemoryActivity;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p016E.AbstractC0172b;
import p034I1.C0341j;
import p042L0.C0429b;
import p061Q1.DialogInterfaceOnClickListenerC0657e;
import p085X1.C0914j;
import p120h.C1423b;
import p133k2.InterfaceC1528l;

/* renamed from: R1.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C0712c implements InterfaceC1528l {

    /* renamed from: b */
    public final /* synthetic */ int f2376b;

    /* renamed from: c */
    public final /* synthetic */ MemoryActivity f2377c;

    public /* synthetic */ C0712c(MemoryActivity memoryActivity, int i) {
        this.f2376b = i;
        this.f2377c = memoryActivity;
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(Object obj) {
        C0914j c0914j = C0914j.f3069a;
        int i = 1;
        MemoryActivity memoryActivity = this.f2377c;
        C0341j c0341j = (C0341j) obj;
        switch (this.f2376b) {
            case 0:
                int i3 = MemoryActivity.f4738H;
                AbstractC1547i.m3505e("memory", c0341j);
                memoryActivity.getClass();
                TypedValue typedValue = new TypedValue();
                memoryActivity.getTheme().resolveAttribute(R.attr.themeTextPrimary, typedValue, true);
                int i4 = typedValue.data;
                if (i4 == 0) {
                    i4 = AbstractC0172b.m393a(memoryActivity, R.color.text_primary);
                }
                EditText editText = new EditText(memoryActivity);
                editText.setText(c0341j.f1182e);
                editText.setTextColor(i4);
                editText.setBackgroundResource(R.drawable.bg_input_field);
                editText.setPadding(24, 24, 24, 24);
                LinearLayout linearLayout = new LinearLayout(memoryActivity);
                linearLayout.setPadding(48, 24, 48, 16);
                linearLayout.addView(editText);
                C0429b c0429b = new C0429b(memoryActivity);
                C1423b c1423b = (C1423b) c0429b.f654c;
                c1423b.f5273d = "Edit Memory";
                c1423b.f5286q = linearLayout;
                c0429b.m1023e("UPDATE", new DialogInterfaceOnClickListenerC0713d(editText, memoryActivity, c0341j));
                c1423b.f5278i = "CANCEL";
                c0429b.m423d();
                break;
            default:
                int i5 = MemoryActivity.f4738H;
                AbstractC1547i.m3505e("memory", c0341j);
                memoryActivity.getClass();
                C0429b c0429b2 = new C0429b(memoryActivity);
                C1423b c1423b2 = (C1423b) c0429b2.f654c;
                c1423b2.f5273d = "Delete Memory";
                c1423b2.f5275f = AbstractC0087a.m243p(new StringBuilder("Are you sure you want JARVIS to forget this fact?\n\n\""), c0341j.f1182e, "\"");
                c0429b2.m1023e("DELETE", new DialogInterfaceOnClickListenerC0657e(memoryActivity, i, c0341j));
                c1423b2.f5278i = "CANCEL";
                c0429b2.m423d();
                break;
        }
        return c0914j;
    }
}
