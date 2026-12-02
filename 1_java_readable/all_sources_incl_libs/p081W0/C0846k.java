package p081W0;

import android.os.Handler;
import android.os.Message;
import p004B.C0040j;

/* renamed from: W0.k */
/* loaded from: classes.dex */
public final class C0846k implements Handler.Callback {

    /* renamed from: a */
    public final /* synthetic */ C0040j f2729a;

    public C0846k(C0040j c0040j) {
        this.f2729a = c0040j;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        C0040j c0040j = this.f2729a;
        C0847l c0847l = (C0847l) message.obj;
        synchronized (c0040j.f117b) {
            if (((C0847l) c0040j.f119d) == c0847l || ((C0847l) c0040j.f120e) == c0847l) {
                c0040j.m141e(c0847l, 2);
            }
        }
        return true;
    }
}
