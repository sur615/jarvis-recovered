package p030H1;

import android.widget.EditText;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.ConversationState;
import kotlin.jvm.internal.AbstractC1547i;
import p043L1.C0437h;
import p057P1.C0596e;
import p085X1.C0914j;
import p133k2.InterfaceC1528l;

/* renamed from: H1.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C0296c implements InterfaceC1528l {

    /* renamed from: b */
    public final /* synthetic */ int f1052b;

    /* renamed from: c */
    public final /* synthetic */ Object f1053c;

    public /* synthetic */ C0296c(int i, Object obj) {
        this.f1052b = i;
        this.f1053c = obj;
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(Object obj) {
        switch (this.f1052b) {
            case 0:
                String str = (String) obj;
                JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                AbstractC1547i.m3505e("k", str);
                break;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
                JarvisConversationService jarvisConversationService3 = (JarvisConversationService) this.f1053c;
                if (booleanValue) {
                    jarvisConversationService3.m3120f0(ConversationState.SPEAKING);
                } else {
                    jarvisConversationService3.f4693n = System.currentTimeMillis();
                    jarvisConversationService3.m3112X();
                    if (((Boolean) JarvisConversationService.f4621D0.m4750f()).booleanValue()) {
                        jarvisConversationService3.m3120f0(ConversationState.IDLE);
                    }
                }
                break;
            default:
                String str2 = (String) obj;
                AbstractC1547i.m3505e("text", str2);
                C0596e c0596e = (C0596e) this.f1053c;
                C0437h c0437h = c0596e.f2054V;
                AbstractC1547i.m3502b(c0437h);
                ((EditText) c0437h.f1627h).setText(str2);
                C0437h c0437h2 = c0596e.f2054V;
                AbstractC1547i.m3502b(c0437h2);
                ((EditText) c0437h2.f1627h).setSelection(str2.length());
                C0437h c0437h3 = c0596e.f2054V;
                AbstractC1547i.m3502b(c0437h3);
                ((EditText) c0437h3.f1627h).requestFocus();
                break;
        }
        return C0914j.f3069a;
    }
}
