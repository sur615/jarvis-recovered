package p057P1;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.jarvis.assistant.data.model.ChatTurn;
import kotlin.jvm.internal.AbstractC1547i;
import p030H1.C0296c;

/* renamed from: P1.g */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0598g implements View.OnClickListener {

    /* renamed from: b */
    public final /* synthetic */ int f2057b;

    /* renamed from: c */
    public final /* synthetic */ Object f2058c;

    /* renamed from: d */
    public final /* synthetic */ ChatTurn f2059d;

    public /* synthetic */ ViewOnClickListenerC0598g(C0600i c0600i, Context context, ChatTurn chatTurn, int i) {
        this.f2057b = i;
        this.f2058c = context;
        this.f2059d = chatTurn;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f2057b) {
            case 0:
                Context context = (Context) this.f2058c;
                AbstractC1547i.m3502b(context);
                String userTranscript = this.f2059d.getUserTranscript();
                Object systemService = context.getSystemService("clipboard");
                AbstractC1547i.m3503c("null cannot be cast to non-null type android.content.ClipboardManager", systemService);
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("User message", userTranscript));
                Toast.makeText(context, "Copied to clipboard", 0).show();
                break;
            case 1:
                Context context2 = (Context) this.f2058c;
                AbstractC1547i.m3502b(context2);
                String jarvisResponse = this.f2059d.getJarvisResponse();
                Object systemService2 = context2.getSystemService("clipboard");
                AbstractC1547i.m3503c("null cannot be cast to non-null type android.content.ClipboardManager", systemService2);
                ((ClipboardManager) systemService2).setPrimaryClip(ClipData.newPlainText("Jarvis response", jarvisResponse));
                Toast.makeText(context2, "Copied to clipboard", 0).show();
                break;
            default:
                C0296c c0296c = ((C0601j) this.f2058c).f2065e;
                if (c0296c != null) {
                    c0296c.invoke(this.f2059d.getUserTranscript());
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ViewOnClickListenerC0598g(C0601j c0601j, ChatTurn chatTurn) {
        this.f2057b = 2;
        this.f2058c = c0601j;
        this.f2059d = chatTurn;
    }
}
