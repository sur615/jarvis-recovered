package p175v2;

import p089Z.C0958p;
import p133k2.InterfaceC1528l;
import p167t2.InterfaceC2136f;
import p186y2.AbstractC2351a;

/* renamed from: v2.g */
/* loaded from: classes.dex */
public abstract class AbstractC2218g {

    /* renamed from: a */
    public static final C2225n f7296a = new C2225n(-1, null, null, 0);

    /* renamed from: b */
    public static final int f7297b = AbstractC2351a.m4905k("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);

    /* renamed from: c */
    public static final int f7298c = AbstractC2351a.m4905k("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);

    /* renamed from: d */
    public static final C0958p f7299d = new C0958p("BUFFERED", 4);

    /* renamed from: e */
    public static final C0958p f7300e = new C0958p("SHOULD_BUFFER", 4);

    /* renamed from: f */
    public static final C0958p f7301f = new C0958p("S_RESUMING_BY_RCV", 4);

    /* renamed from: g */
    public static final C0958p f7302g = new C0958p("RESUMING_BY_EB", 4);

    /* renamed from: h */
    public static final C0958p f7303h = new C0958p("POISONED", 4);

    /* renamed from: i */
    public static final C0958p f7304i = new C0958p("DONE_RCV", 4);

    /* renamed from: j */
    public static final C0958p f7305j = new C0958p("INTERRUPTED_SEND", 4);

    /* renamed from: k */
    public static final C0958p f7306k = new C0958p("INTERRUPTED_RCV", 4);

    /* renamed from: l */
    public static final C0958p f7307l = new C0958p("CHANNEL_CLOSED", 4);

    /* renamed from: m */
    public static final C0958p f7308m = new C0958p("SUSPEND", 4);

    /* renamed from: n */
    public static final C0958p f7309n = new C0958p("SUSPEND_NO_WAITER", 4);

    /* renamed from: o */
    public static final C0958p f7310o = new C0958p("FAILED", 4);

    /* renamed from: p */
    public static final C0958p f7311p = new C0958p("NO_RECEIVE_RESULT", 4);

    /* renamed from: q */
    public static final C0958p f7312q = new C0958p("CLOSE_HANDLER_CLOSED", 4);

    /* renamed from: r */
    public static final C0958p f7313r = new C0958p("CLOSE_HANDLER_INVOKED", 4);

    /* renamed from: s */
    public static final C0958p f7314s = new C0958p("NO_CLOSE_CAUSE", 4);

    /* renamed from: a */
    public static final boolean m4635a(InterfaceC2136f interfaceC2136f, Object obj, InterfaceC1528l interfaceC1528l) {
        C0958p mo204i = interfaceC2136f.mo204i(obj, interfaceC1528l);
        if (mo204i == null) {
            return false;
        }
        interfaceC2136f.mo203h(mo204i);
        return true;
    }
}
