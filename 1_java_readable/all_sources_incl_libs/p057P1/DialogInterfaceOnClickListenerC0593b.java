package p057P1;

import android.content.DialogInterface;
import com.jarvis.assistant.JarvisApp;
import p026G1.C0247h;
import p038J1.C0373b;
import p088Y1.C0938r;
import p165t0.AbstractC2097x;
import p178w2.C2269v;

/* renamed from: P1.b */
/* loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0593b implements DialogInterface.OnClickListener {
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C2269v c2269v = JarvisApp.f4580n;
        C0247h m3007a = AbstractC2097x.m4394a().m3007a();
        synchronized (m3007a) {
            ((C2269v) m3007a.f886c).m4751g(C0938r.f3124b);
            ((C0373b) m3007a.f885b).f1314a.edit().remove("key_chat_history").apply();
        }
    }
}
