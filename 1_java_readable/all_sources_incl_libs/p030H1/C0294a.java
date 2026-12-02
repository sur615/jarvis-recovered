package p030H1;

import android.app.Application;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.ConversationState;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.AbstractC1547i;
import p038J1.C0373b;
import p043L1.C0437h;
import p047M1.C0470c;
import p075U0.C0752e;
import p082W1.C0852d;
import p085X1.C0914j;
import p092a.AbstractC0979a;
import p133k2.InterfaceC1533q;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2053n;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.C2151m0;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;
import p189z1.C2398a;
import p189z1.C2402e;
import p189z1.C2404g;
import p189z1.C2405h;

/* renamed from: H1.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C0294a implements InterfaceC1533q {

    /* renamed from: b */
    public final /* synthetic */ JarvisConversationService f1049b;

    /* renamed from: c */
    public final /* synthetic */ C0373b f1050c;

    public /* synthetic */ C0294a(JarvisConversationService jarvisConversationService, C0373b c0373b) {
        this.f1049b = jarvisConversationService;
        this.f1050c = c0373b;
    }

    @Override // p133k2.InterfaceC1533q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        TextToSpeech textToSpeech;
        byte[] m1762a;
        C0470c c0470c;
        byte[] byteArray;
        byte[] byteArray2;
        byte[] bArr;
        JarvisConversationService jarvisConversationService = this.f1049b;
        C0373b c0373b = this.f1050c;
        byte[] bArr2 = (byte[]) obj;
        Float f3 = (Float) obj2;
        float floatValue = f3.floatValue();
        C2398a c2398a = (C2398a) obj3;
        JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
        AbstractC1547i.m3505e("chunk", bArr2);
        AbstractC1547i.m3505e("frequencyData", c2398a);
        if (((Boolean) JarvisConversationService.f4621D0.m4750f()).booleanValue()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - jarvisConversationService.f4693n < 150) {
                jarvisConversationService.f4699q = 0;
            } else {
                C0437h c0437h = jarvisConversationService.f4681h;
                if ((c0437h == null || !c0437h.m1029d()) && (((textToSpeech = jarvisConversationService.f4696o0) == null || !textToSpeech.isSpeaking()) && JarvisConversationService.f4627J0.m4750f() != ConversationState.SPEAKING)) {
                    C0470c c0470c2 = jarvisConversationService.f4683i;
                    if (c0470c2 != null && c0470c2.m1047d()) {
                        while (!jarvisConversationService.f4717z.isEmpty() && (bArr = (byte[]) jarvisConversationService.f4717z.poll()) != null) {
                            C0470c c0470c3 = jarvisConversationService.f4683i;
                            if (c0470c3 != null) {
                                c0470c3.m1048e(bArr);
                            }
                        }
                        C0470c c0470c4 = jarvisConversationService.f4683i;
                        if (c0470c4 != null) {
                            c0470c4.m1048e(bArr2);
                        }
                    } else if (jarvisConversationService.f4717z.size() < 60) {
                        ConcurrentLinkedQueue concurrentLinkedQueue = jarvisConversationService.f4717z;
                        byte[] copyOf = Arrays.copyOf(bArr2, bArr2.length);
                        AbstractC1547i.m3504d("copyOf(...)", copyOf);
                        concurrentLinkedQueue.offer(copyOf);
                    }
                    if (floatValue < 0.1f) {
                        jarvisConversationService.f4703s = AbstractC0979a.m2049l((0.03f * floatValue) + (jarvisConversationService.f4703s * 0.97f), 0.015f, 0.1f);
                    }
                    synchronized (jarvisConversationService.f4715y) {
                        try {
                            if (jarvisConversationService.f4715y.size() >= 10) {
                                jarvisConversationService.f4715y.pollFirst();
                            }
                            ArrayDeque arrayDeque = jarvisConversationService.f4715y;
                            byte[] copyOf2 = Arrays.copyOf(bArr2, bArr2.length);
                            AbstractC1547i.m3504d("copyOf(...)", copyOf2);
                            arrayDeque.addLast(copyOf2);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (floatValue > Math.max(jarvisConversationService.f4668a0, jarvisConversationService.f4703s * jarvisConversationService.f4670b0)) {
                        jarvisConversationService.f4699q++;
                        jarvisConversationService.f4691m = currentTimeMillis;
                        JarvisConversationService.f4631N0.m4751g(f3);
                        JarvisConversationService.f4632O0.m4751g(c2398a);
                        if (jarvisConversationService.f4699q >= jarvisConversationService.f4672c0) {
                            if (!jarvisConversationService.f4695o) {
                                AbstractC2053n.m4307w0(jarvisConversationService.f4689l);
                                AbstractC2053n.m4307w0(jarvisConversationService.f4687k);
                                JarvisConversationService.f4634Q0.m4751g(GeminiConstants.RELEASE_API_KEY);
                                JarvisConversationService.f4635R0.m4751g(GeminiConstants.RELEASE_API_KEY);
                                jarvisConversationService.f4712w0 = false;
                                jarvisConversationService.f4701r = 0;
                                synchronized (jarvisConversationService.f4709v) {
                                    jarvisConversationService.f4709v.reset();
                                    synchronized (jarvisConversationService.f4715y) {
                                        Iterator it = jarvisConversationService.f4715y.iterator();
                                        AbstractC1547i.m3504d("iterator(...)", it);
                                        while (it.hasNext()) {
                                            jarvisConversationService.f4709v.write((byte[]) it.next());
                                        }
                                    }
                                }
                                jarvisConversationService.f4711w = (c0373b.m793p() && c0373b.m792o()) ? false : true;
                            }
                            jarvisConversationService.f4695o = true;
                            jarvisConversationService.f4697p = false;
                            jarvisConversationService.f4701r++;
                            if (!jarvisConversationService.f4711w && c0373b.m793p() && c0373b.m792o() && jarvisConversationService.f4701r == 15) {
                                synchronized (jarvisConversationService.f4709v) {
                                    byteArray2 = jarvisConversationService.f4709v.toByteArray();
                                }
                                if (byteArray2.length >= 8000.0d) {
                                    AbstractC2168v.m4514q(jarvisConversationService.f4669b, AbstractC2103C.f7000a, null, new C0309p(byteArray2, c0373b, jarvisConversationService, null), 2);
                                }
                            }
                            synchronized (jarvisConversationService.f4709v) {
                                if (jarvisConversationService.f4709v.size() < 480000) {
                                    jarvisConversationService.f4709v.write(bArr2);
                                }
                            }
                            Object m4750f = JarvisConversationService.f4627J0.m4750f();
                            ConversationState conversationState = ConversationState.LISTENING;
                            if (m4750f != conversationState) {
                                jarvisConversationService.m3120f0(conversationState);
                            }
                        }
                    } else {
                        int i = jarvisConversationService.f4699q;
                        if (i > 0) {
                            jarvisConversationService.f4699q = i - 1;
                        }
                        long j = currentTimeMillis - jarvisConversationService.f4691m;
                        if (jarvisConversationService.f4695o && j < 450) {
                            synchronized (jarvisConversationService.f4709v) {
                                if (jarvisConversationService.f4709v.size() < 480000) {
                                    jarvisConversationService.f4709v.write(bArr2);
                                }
                            }
                        }
                        C2269v c2269v = JarvisConversationService.f4627J0;
                        if (c2269v.m4750f() == ConversationState.LISTENING) {
                            JarvisConversationService.f4631N0.m4751g(f3);
                            JarvisConversationService.f4632O0.m4751g(c2398a);
                            if (j > 450) {
                                if (c0373b.m793p() && c0373b.m792o()) {
                                    if (currentTimeMillis - jarvisConversationService.f4713x < 120000) {
                                        jarvisConversationService.f4713x = currentTimeMillis;
                                        jarvisConversationService.f4711w = true;
                                        jarvisConversationService.m3118d0(true);
                                    } else if (!jarvisConversationService.f4711w) {
                                        synchronized (jarvisConversationService.f4709v) {
                                            byteArray = jarvisConversationService.f4709v.toByteArray();
                                        }
                                        if (byteArray.length >= 9600.0d) {
                                            C2405h m4970c = C2404g.f8127a.m4970c(byteArray, c0373b);
                                            if (m4970c.f8128a || m4970c.f8129b < m4970c.f8131d * 1.35f) {
                                                jarvisConversationService.f4713x = currentTimeMillis;
                                                jarvisConversationService.f4711w = true;
                                                Log.i("JarvisService", "Speech verification passed: Owner confirmed (dist: " + m4970c.f8129b + ", sim: " + m4970c.f8130c + "%)");
                                                jarvisConversationService.m3118d0(true);
                                            } else {
                                                jarvisConversationService.f4711w = false;
                                                C0437h c0437h2 = jarvisConversationService.f4681h;
                                                if (c0437h2 != null) {
                                                    c0437h2.m1027b();
                                                }
                                                AbstractC2053n.m4307w0(jarvisConversationService.f4687k);
                                                JarvisConversationService.f4635R0.m4751g(GeminiConstants.RELEASE_API_KEY);
                                                Log.w("JarvisService", "Speech verification rejected: Non-owner (dist: " + m4970c.f8129b + ", thr: " + m4970c.f8131d + ")");
                                                jarvisConversationService.m3118d0(false);
                                            }
                                        } else {
                                            jarvisConversationService.f4711w = (c0373b.m793p() && c0373b.m792o()) ? false : true;
                                            if (!jarvisConversationService.f4711w) {
                                                jarvisConversationService.m3118d0(false);
                                            }
                                        }
                                    }
                                }
                                if (jarvisConversationService.f4701r < jarvisConversationService.f4674d0 && AbstractC2049j.m4303h1(jarvisConversationService.f4689l).length() <= 0) {
                                    jarvisConversationService.f4695o = false;
                                    jarvisConversationService.f4697p = false;
                                    jarvisConversationService.m3120f0(ConversationState.IDLE);
                                } else if (c0373b.m793p() && c0373b.m792o() && !jarvisConversationService.f4711w) {
                                    String sb = jarvisConversationService.f4689l.toString();
                                    AbstractC1547i.m3504d("toString(...)", sb);
                                    String obj4 = AbstractC2049j.m4303h1(sb).toString();
                                    Log.w("JarvisService", "Non-owner speech ended: '" + obj4 + "'; IGNORING utterance, suppressing reply, and recording to history.");
                                    Application application = jarvisConversationService.getApplication();
                                    JarvisApp jarvisApp = application instanceof JarvisApp ? (JarvisApp) application : null;
                                    if (obj4.length() <= 0) {
                                        obj4 = "(Unrecognized voice)";
                                    }
                                    if (jarvisApp != null) {
                                        jarvisApp.m3007a().m593b("[Non-Owner Voice]: ".concat(obj4), "[IGNORED] Voice not recognized as owner");
                                    }
                                    C0437h c0437h3 = jarvisConversationService.f4681h;
                                    if (c0437h3 != null) {
                                        c0437h3.m1027b();
                                    }
                                    AbstractC2053n.m4307w0(jarvisConversationService.f4687k);
                                    AbstractC2053n.m4307w0(jarvisConversationService.f4689l);
                                    JarvisConversationService.f4634Q0.m4751g(GeminiConstants.RELEASE_API_KEY);
                                    JarvisConversationService.f4635R0.m4751g(GeminiConstants.RELEASE_API_KEY);
                                    jarvisConversationService.f4695o = false;
                                    jarvisConversationService.f4697p = false;
                                    jarvisConversationService.f4699q = 0;
                                    jarvisConversationService.f4701r = 0;
                                    synchronized (jarvisConversationService.f4709v) {
                                        jarvisConversationService.f4709v.reset();
                                    }
                                    jarvisConversationService.m3120f0(ConversationState.IDLE);
                                    jarvisConversationService.m3118d0(false);
                                } else {
                                    if (!jarvisConversationService.f4697p) {
                                        jarvisConversationService.f4697p = true;
                                        C0752e c0752e = C0852d.f2749s;
                                        if (((Boolean) ((C2269v) ((InterfaceC2261n) c0752e.m1631p().f2758h.f5726c)).m4750f()).booleanValue() && (m1762a = c0752e.m1631p().m1762a(60)) != null && m1762a.length != 0 && (c0470c = jarvisConversationService.f4683i) != null) {
                                            c0470c.m1050g(m1762a);
                                        }
                                    }
                                    jarvisConversationService.m3120f0(ConversationState.THINKING);
                                    C2151m0 c2151m0 = jarvisConversationService.f4705t;
                                    if (c2151m0 != null) {
                                        c2151m0.mo4431a(null);
                                    }
                                    jarvisConversationService.f4705t = AbstractC2168v.m4514q(jarvisConversationService.f4669b, null, null, new C0311r(jarvisConversationService, null), 3);
                                }
                            }
                        } else if (c2269v.m4750f() == ConversationState.IDLE) {
                            JarvisConversationService.f4631N0.m4751g(Float.valueOf(0.0f));
                        }
                    }
                } else {
                    C2402e c2402e = jarvisConversationService.f4706t0;
                    if (c2402e == null || !c2402e.f8122e) {
                        jarvisConversationService.f4699q = 0;
                    } else if (floatValue > 0.25f) {
                        int i3 = jarvisConversationService.f4699q + 1;
                        jarvisConversationService.f4699q = i3;
                        if (i3 >= 4) {
                            Log.i("JarvisService", "Headset voice barge-in: user spoke over assistant (amp=" + floatValue + ")");
                            C0437h c0437h4 = jarvisConversationService.f4681h;
                            if (c0437h4 != null) {
                                c0437h4.m1027b();
                            }
                            try {
                                TextToSpeech textToSpeech2 = jarvisConversationService.f4696o0;
                                if (textToSpeech2 != null) {
                                    textToSpeech2.stop();
                                }
                            } catch (Exception unused) {
                            }
                            jarvisConversationService.m3120f0(ConversationState.LISTENING);
                            jarvisConversationService.f4691m = currentTimeMillis;
                            jarvisConversationService.f4695o = true;
                            jarvisConversationService.f4697p = false;
                            AbstractC2053n.m4307w0(jarvisConversationService.f4689l);
                            AbstractC2053n.m4307w0(jarvisConversationService.f4687k);
                            JarvisConversationService.f4634Q0.m4751g(GeminiConstants.RELEASE_API_KEY);
                            JarvisConversationService.f4635R0.m4751g(GeminiConstants.RELEASE_API_KEY);
                            jarvisConversationService.f4712w0 = false;
                            jarvisConversationService.f4701r = 4;
                            synchronized (jarvisConversationService.f4709v) {
                                jarvisConversationService.f4709v.reset();
                                jarvisConversationService.f4709v.write(bArr2);
                            }
                            jarvisConversationService.f4711w = (c0373b.m793p() && c0373b.m792o()) ? false : true;
                        }
                    } else {
                        jarvisConversationService.f4699q = 0;
                    }
                }
            }
        }
        return C0914j.f3069a;
    }
}
