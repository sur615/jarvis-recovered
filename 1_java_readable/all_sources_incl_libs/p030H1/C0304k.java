package p030H1;

import android.speech.tts.TextToSpeech;
import android.util.Log;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.ConversationState;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.Set;
import p006B1.C0048e;
import p006B1.C0057n;
import p006B1.EnumC0050g;
import p010C1.AbstractC0087a;
import p043L1.C0437h;
import p047M1.C0470c;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p082W1.C0848A;
import p082W1.C0855g;
import p085X1.C0914j;
import p088Y1.AbstractC0928h;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p163s2.AbstractC2049j;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: H1.k */
/* loaded from: classes.dex */
public final class C0304k extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public long f1066b;

    /* renamed from: c */
    public long f1067c;

    /* renamed from: d */
    public int f1068d;

    /* renamed from: e */
    public /* synthetic */ Object f1069e;

    /* renamed from: f */
    public final /* synthetic */ JarvisConversationService f1070f;

    /* renamed from: g */
    public final /* synthetic */ long f1071g;

    /* renamed from: h */
    public final /* synthetic */ int f1072h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0304k(JarvisConversationService jarvisConversationService, long j, int i, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1070f = jarvisConversationService;
        this.f1071g = j;
        this.f1072h = i;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C0304k c0304k = new C0304k(this.f1070f, this.f1071g, this.f1072h, interfaceC1170d);
        c0304k.f1069e = obj;
        return c0304k;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0304k) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x00c2, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r13) >= 350) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x01c4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x01bc -> B:7:0x01bd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x00d3 -> B:71:0x00d6). Please report as a decompilation issue!!! */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC2164t interfaceC2164t;
        long currentTimeMillis;
        long j;
        C0470c c0470c;
        long currentTimeMillis2;
        C0855g c0855g;
        C0470c c0470c2;
        TextToSpeech textToSpeech;
        long j3;
        InterfaceC2164t interfaceC2164t2;
        Object obj2;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f1068d;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            interfaceC2164t = (InterfaceC2164t) this.f1069e;
            currentTimeMillis = System.currentTimeMillis();
            j = 0;
            if (AbstractC2168v.m4512o(interfaceC2164t)) {
            }
            if (AbstractC2168v.m4512o(interfaceC2164t)) {
            }
            Log.w("JarvisService", "Auto-resume timed out waiting for speech playback to finish");
            return C0914j.f3069a;
        }
        if (i == 1) {
            currentTimeMillis = this.f1067c;
            j = this.f1066b;
            interfaceC2164t = (InterfaceC2164t) this.f1069e;
            AbstractC0730a.m1569P(obj);
            if (AbstractC2168v.m4512o(interfaceC2164t) && System.currentTimeMillis() - currentTimeMillis < 90000) {
                if (this.f1070f.f4646E) {
                    JarvisConversationService jarvisConversationService = this.f1070f;
                    if (jarvisConversationService.f4691m <= this.f1071g && (c0470c2 = jarvisConversationService.f4683i) != null && c0470c2.m1047d()) {
                        C0437h c0437h = this.f1070f.f4681h;
                        if ((c0437h != null && c0437h.m1029d()) || (((textToSpeech = this.f1070f.f4696o0) != null && textToSpeech.isSpeaking()) || JarvisConversationService.f4627J0.m4750f() == ConversationState.SPEAKING)) {
                            j = 0;
                        } else if (j == 0) {
                            j = System.currentTimeMillis();
                        }
                        this.f1069e = interfaceC2164t;
                        this.f1066b = j;
                        this.f1067c = currentTimeMillis;
                        this.f1068d = 1;
                        if (AbstractC2168v.m4504g(100L, this) == enumC1187a) {
                            return enumC1187a;
                        }
                        if (AbstractC2168v.m4512o(interfaceC2164t)) {
                            if (this.f1070f.f4646E) {
                            }
                        }
                    }
                }
                Log.i("JarvisService", "Auto-resume cancelled because the task/session changed or the user spoke");
                return C0914j.f3069a;
            }
            if (AbstractC2168v.m4512o(interfaceC2164t) || System.currentTimeMillis() - currentTimeMillis >= 90000) {
                Log.w("JarvisService", "Auto-resume timed out waiting for speech playback to finish");
                return C0914j.f3069a;
            }
            Set m1908d0 = AbstractC0928h.m1908d0(new EnumC0050g[]{EnumC0050g.f196m, EnumC0050g.f197n, EnumC0050g.f198o, EnumC0050g.f195l});
            C0057n c0057n = C0057n.f227a;
            C0048e c0048e = C0057n.f228b;
            if (m1908d0.contains(c0048e != null ? c0048e.f150F : null)) {
                this.f1070f.f4646E = false;
                return C0914j.f3069a;
            }
            if (this.f1070f.f4646E && !this.f1070f.f4707u && this.f1070f.f4688k0.isEmpty() && this.f1070f.f4692m0.isEmpty()) {
                JarvisConversationService jarvisConversationService2 = this.f1070f;
                if (jarvisConversationService2.f4691m <= this.f1071g && (c0470c = jarvisConversationService2.f4683i) != null && c0470c.m1047d()) {
                    currentTimeMillis2 = System.currentTimeMillis() + 45000;
                    c0855g = null;
                    if (AbstractC2168v.m4512o(interfaceC2164t)) {
                    }
                    if (AbstractC2168v.m4512o(interfaceC2164t)) {
                    }
                    return C0914j.f3069a;
                }
            }
            return C0914j.f3069a;
        }
        if (i != 2) {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j4 = this.f1066b;
            InterfaceC2164t interfaceC2164t3 = (InterfaceC2164t) this.f1069e;
            AbstractC0730a.m1569P(obj);
            j3 = j4;
            Object m1760w = obj;
            c0855g = (C0855g) m1760w;
            if (!c0855g.f2786a) {
                C0057n.f227a.m193z(EnumC0050g.f194k, "Waiting for a stable screen before continuing: ".concat(c0855g.f2791f));
            }
            interfaceC2164t = interfaceC2164t3;
            currentTimeMillis2 = j3;
            if (AbstractC2168v.m4512o(interfaceC2164t) || !this.f1070f.f4646E || System.currentTimeMillis() >= currentTimeMillis2 || this.f1070f.f4691m > this.f1071g || (c0855g != null && c0855g.f2786a)) {
                if (AbstractC2168v.m4512o(interfaceC2164t) || !this.f1070f.f4646E || this.f1070f.f4691m > this.f1071g) {
                    return C0914j.f3069a;
                }
                String m1620o = c0855g != null ? C0752e.m1620o(c0855g.f2787b, c0855g.f2788c) : null;
                if (m1620o == null) {
                    m1620o = GeminiConstants.RELEASE_API_KEY;
                }
                if (c0855g == null || !c0855g.f2786a) {
                    C0057n.f227a.m182g("The UI did not become stable within 45 seconds; task needs a fresh strategy.", false);
                }
                Log.i("JarvisService", "Auto-resuming task after speech playback ended (attempt " + this.f1072h + ")");
                this.f1070f.f4654M = true;
                this.f1070f.f4655N = true;
                JarvisConversationService jarvisConversationService3 = this.f1070f;
                synchronized (jarvisConversationService3.f4656O) {
                    jarvisConversationService3.f4657P.clear();
                    jarvisConversationService3.f4658Q = 0;
                }
                C0470c c0470c3 = this.f1070f.f4683i;
                if (c0470c3 != null) {
                    c0470c3.m1049f(AbstractC0087a.m225C("Continue the existing task from the fresh phone state; this is an automatic continuation, not a new user command. Do not quote, paraphrase, repeat, or summarize previous assistant messages; use task state and this fresh screen only. UI readiness: ", c0855g != null ? c0855g.f2791f : "not observed", ". Latest accessibility observation: ", AbstractC2049j.m4302g1(5000, m1620o), ". Use the current observation to select the next safe plan step or recover/replan if the screen changed. Do not repeat verified steps, do not ask the user to say continue, and never claim completion without local verification. Keep the phone quiet while continuing: do not narrate each click, inspection, scroll, or repeated blocker. The task start was already acknowledged. Speak only for a new material milestone, a genuine user decision that is required, or one final verified result. Never repeat the same status wording. If a genuine clarification or permission is required, explain the blocker and wait for the user's answer."));
                }
                return C0914j.f3069a;
            }
            C0057n c0057n2 = C0057n.f227a;
            this.f1069e = interfaceC2164t;
            this.f1066b = currentTimeMillis2;
            this.f1068d = 2;
            obj2 = c0057n2.m178a(this);
            if (obj2 == enumC1187a) {
                return enumC1187a;
            }
            interfaceC2164t2 = interfaceC2164t;
            j3 = currentTimeMillis2;
            if (((Boolean) obj2).booleanValue()) {
                return C0914j.f3069a;
            }
            String m3076W = JarvisConversationService.m3076W(this.f1070f.f4647F);
            C0848A m1632q = C0848A.f2733k.m1632q();
            this.f1069e = interfaceC2164t2;
            this.f1066b = j3;
            this.f1068d = 3;
            m1760w = m1632q.m1760w(null, m3076W, 8000L, this);
            if (m1760w == enumC1187a) {
                return enumC1187a;
            }
            interfaceC2164t3 = interfaceC2164t2;
            c0855g = (C0855g) m1760w;
            if (!c0855g.f2786a) {
            }
            interfaceC2164t = interfaceC2164t3;
            currentTimeMillis2 = j3;
            if (AbstractC2168v.m4512o(interfaceC2164t)) {
            }
            if (AbstractC2168v.m4512o(interfaceC2164t)) {
            }
            return C0914j.f3069a;
        }
        long j5 = this.f1066b;
        InterfaceC2164t interfaceC2164t4 = (InterfaceC2164t) this.f1069e;
        AbstractC0730a.m1569P(obj);
        obj2 = obj;
        j3 = j5;
        interfaceC2164t2 = interfaceC2164t4;
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
