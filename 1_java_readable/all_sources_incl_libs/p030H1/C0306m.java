package p030H1;

import android.app.Application;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.ConversationState;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.AbstractC1547i;
import org.json.JSONObject;
import p004B.C0040j;
import p006B1.C0048e;
import p006B1.C0057n;
import p006B1.EnumC0047d;
import p006B1.EnumC0050g;
import p010C1.AbstractC0087a;
import p010C1.AbstractC0089c;
import p010C1.C0086E;
import p010C1.C0091e;
import p010C1.C0101o;
import p022F1.C0221a;
import p038J1.C0373b;
import p043L1.C0437h;
import p047M1.C0470c;
import p070S2.AbstractC0730a;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p092a.AbstractC0979a;
import p122h1.C1465o;
import p136l1.InterfaceC1648a;
import p143n1.C1885k;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2053n;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.C2151m0;
import p167t2.InterfaceC2123X;
import p178w2.C2269v;
import p189z1.C2402e;

/* renamed from: H1.m */
/* loaded from: classes.dex */
public final class C0306m implements InterfaceC1648a {

    /* renamed from: a */
    public int f1074a;

    /* renamed from: b */
    public final Object f1075b;

    /* renamed from: c */
    public final Object f1076c;

    /* renamed from: d */
    public final Object f1077d;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0044, code lost:
    
        if (r4.equals("HMACSHA256") == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0306m(String str, SecretKeySpec secretKeySpec) {
        C1885k c1885k = new C1885k(this);
        this.f1075b = c1885k;
        char c3 = 2;
        if (!AbstractC0087a.m232e(2)) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f1076c = str;
        this.f1077d = secretKeySpec;
        if (secretKeySpec.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        switch (str.hashCode()) {
            case -1823053428:
                if (str.equals("HMACSHA1")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case 392315023:
                if (str.equals("HMACSHA224")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case 392315118:
                break;
            case 392316170:
                if (str.equals("HMACSHA384")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case 392317873:
                if (str.equals("HMACSHA512")) {
                    c3 = 4;
                    break;
                }
                c3 = 65535;
                break;
            default:
                c3 = 65535;
                break;
        }
        switch (c3) {
            case 0:
                this.f1074a = 20;
                break;
            case 1:
                this.f1074a = 28;
                break;
            case 2:
                this.f1074a = 32;
                break;
            case 3:
                this.f1074a = 48;
                break;
            case 4:
                this.f1074a = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
        }
        c1885k.get();
    }

    @Override // p136l1.InterfaceC1648a
    /* renamed from: a */
    public byte[] mo592a(int i, byte[] bArr) {
        if (i > this.f1074a) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        C1885k c1885k = (C1885k) this.f1075b;
        ((Mac) c1885k.get()).update(bArr);
        return Arrays.copyOf(((Mac) c1885k.get()).doFinal(), i);
    }

    /* renamed from: b */
    public void m699b(String str) {
        CharSequence charSequence;
        if (str.length() == 0) {
            return;
        }
        C2151m0 c2151m0 = ((JarvisConversationService) this.f1075b).f4705t;
        if (c2151m0 != null) {
            c2151m0.mo4431a(null);
        }
        JarvisConversationService jarvisConversationService = (JarvisConversationService) this.f1075b;
        jarvisConversationService.f4705t = null;
        jarvisConversationService.f4661T = false;
        JarvisConversationService jarvisConversationService2 = (JarvisConversationService) this.f1075b;
        synchronized (jarvisConversationService2.f4687k) {
            try {
                if (jarvisConversationService2.f4687k.length() > 0 && AbstractC2049j.m4287R0(jarvisConversationService2.f4687k) == ' ') {
                    int length = str.length();
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            charSequence = GeminiConstants.RELEASE_API_KEY;
                            break;
                        } else {
                            if (!AbstractC0730a.m1558E(str.charAt(i))) {
                                charSequence = str.subSequence(i, str.length());
                                break;
                            }
                            i++;
                        }
                    }
                    str = charSequence.toString();
                }
                if (str.length() > 0) {
                    if (jarvisConversationService2.f4687k.length() > 0) {
                        char m4287R0 = AbstractC2049j.m4287R0(jarvisConversationService2.f4687k);
                        if (str.length() == 0) {
                            throw new NoSuchElementException("Char sequence is empty.");
                        }
                        char charAt = str.charAt(0);
                        if (!Character.isWhitespace(m4287R0) && !Character.isWhitespace(charAt) && (Character.isLetterOrDigit(charAt) || charAt == '(' || charAt == '[')) {
                            jarvisConversationService2.f4687k.append(' ');
                        }
                    }
                    jarvisConversationService2.f4687k.append(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C2269v c2269v = JarvisConversationService.f4635R0;
        String sb = ((JarvisConversationService) this.f1075b).f4687k.toString();
        AbstractC1547i.m3504d("toString(...)", sb);
        c2269v.m4751g(AbstractC2049j.m4303h1(sb).toString());
        String sb2 = ((JarvisConversationService) this.f1075b).f4687k.toString();
        AbstractC1547i.m3504d("toString(...)", sb2);
        Locale locale = Locale.ROOT;
        Log.d("JarvisService", "Assistant text so far: '" + AbstractC0087a.m244q(locale, "ROOT", sb2, locale, "toLowerCase(...)") + "'");
    }

    /* renamed from: c */
    public void m700c(byte[] bArr) {
        String str;
        C2151m0 c2151m0 = ((JarvisConversationService) this.f1075b).f4705t;
        if (c2151m0 != null) {
            c2151m0.mo4431a(null);
        }
        JarvisConversationService jarvisConversationService = (JarvisConversationService) this.f1075b;
        jarvisConversationService.f4705t = null;
        jarvisConversationService.f4661T = false;
        ((JarvisConversationService) this.f1075b).getClass();
        if (((C0373b) this.f1076c).m794q() && (((JarvisConversationService) this.f1075b).f4646E || ((JarvisConversationService) this.f1075b).f4712w0 || ((str = ((JarvisConversationService) this.f1075b).f4640A) != null && !AbstractC2049j.m4286Q0(str)))) {
            C0437h c0437h = ((JarvisConversationService) this.f1075b).f4681h;
            if (c0437h != null) {
                c0437h.m1027b();
                return;
            }
            return;
        }
        if (((JarvisConversationService) this.f1075b).f4655N) {
            JarvisConversationService jarvisConversationService2 = (JarvisConversationService) this.f1075b;
            synchronized (jarvisConversationService2.f4656O) {
                if (jarvisConversationService2.f4658Q + bArr.length <= 2000000) {
                    ArrayList arrayList = jarvisConversationService2.f4657P;
                    byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                    AbstractC1547i.m3504d("copyOf(...)", copyOf);
                    arrayList.add(copyOf);
                    jarvisConversationService2.f4658Q += bArr.length;
                }
            }
            return;
        }
        int i = this.f1074a + 1;
        this.f1074a = i;
        if (i % 25 == 1) {
            Log.d("JarvisService", "Streaming audio chunk #" + i + " (" + bArr.length + " bytes) to AudioPlayer");
        }
        ((JarvisConversationService) this.f1075b).m3120f0(ConversationState.SPEAKING);
        C0437h c0437h2 = ((JarvisConversationService) this.f1075b).f4681h;
        if (c0437h2 != null) {
            c0437h2.m1026a(bArr);
        }
    }

    /* renamed from: d */
    public void m701d(String str) {
        C0470c c0470c;
        JarvisConversationService.f4629L0.m4751g(str);
        ((JarvisConversationService) this.f1075b).m3122h0();
        if (str.equals("LIVE")) {
            JarvisConversationService.f4625H0.m4751g(null);
            JarvisConversationService jarvisConversationService = (JarvisConversationService) this.f1075b;
            AbstractC2168v.m4514q(jarvisConversationService.f4669b, AbstractC2103C.f7000a, null, new C0302i(jarvisConversationService, null), 2);
            ((JarvisConversationService) this.f1075b).f4646E = false;
            ((JarvisConversationService) this.f1075b).f4655N = false;
            JarvisConversationService jarvisConversationService2 = (JarvisConversationService) this.f1075b;
            synchronized (jarvisConversationService2.f4656O) {
                jarvisConversationService2.f4657P.clear();
                jarvisConversationService2.f4658Q = 0;
            }
            ((JarvisConversationService) this.f1075b).f4651J = 0;
            C2151m0 c2151m0 = ((JarvisConversationService) this.f1075b).f4666Y;
            if (c2151m0 != null) {
                c2151m0.mo4431a(null);
            }
            ((JarvisConversationService) this.f1075b).f4666Y = null;
            C2269v c2269v = JarvisConversationService.f4627J0;
            if (c2269v.m4750f() != ConversationState.SPEAKING && c2269v.m4750f() != ConversationState.THINKING) {
                ((JarvisConversationService) this.f1075b).m3120f0(ConversationState.IDLE);
            }
            if (((JarvisConversationService) this.f1075b).f4704s0) {
                ((JarvisConversationService) this.f1075b).f4704s0 = false;
                JarvisConversationService jarvisConversationService3 = (JarvisConversationService) this.f1075b;
                if (jarvisConversationService3.f4695o || (c0470c = jarvisConversationService3.f4683i) == null) {
                    return;
                }
                c0470c.m1049f("Hey Jarvis");
            }
        }
    }

    /* renamed from: e */
    public void m702e(String str, String str2, boolean z2) {
        AbstractC1547i.m3505e("message", str);
        Log.e("JarvisService", "GeminiLive onError: fatal=" + z2 + ", code=" + str2 + ", msg=" + str);
        JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
        JarvisConversationService jarvisConversationService2 = (JarvisConversationService) this.f1075b;
        jarvisConversationService2.m3122h0();
        AbstractC2168v.m4514q(jarvisConversationService2.f4669b, null, null, new C0303j(str, null), 3);
        if (str2 != null) {
            int hashCode = str2.hashCode();
            if (hashCode != -1800638118) {
                if (hashCode != 1040080001) {
                    if (hashCode == 1930415378 && str2.equals("API_KEY_INVALID")) {
                        JarvisConversationService.f4625H0.m4751g(new C0293O("API KEY INVALID", "Google rejected your Gemini API key (400/403). Please verify and enter a valid API key in Settings.", "API_KEY_INVALID", "OPEN SETTINGS"));
                        return;
                    }
                } else if (str2.equals("API_KEY_MISSING")) {
                    JarvisConversationService.f4625H0.m4751g(new C0293O("API KEY MISSING", "No Gemini API key found. Enter your BYOK key in Settings to activate Jarvis.", "API_KEY_MISSING", "OPEN SETTINGS"));
                    return;
                }
            } else if (str2.equals("QUOTA_EXCEEDED")) {
                JarvisConversationService.f4625H0.m4751g(new C0293O("API QUOTA EXHAUSTED", "Gemini API quota or rate limit exceeded. Please check your Google AI Studio plan.", "QUOTA_EXCEEDED", "CHECK PLAN"));
                return;
            }
        }
        if (z2) {
            C2269v c2269v = JarvisConversationService.f4625H0;
            if (str2 == null) {
                str2 = "FATAL_ERROR";
            }
            c2269v.m4751g(new C0293O("CONNECTION FAILED", str, str2, "RETRY"));
            return;
        }
        C2269v c2269v2 = JarvisConversationService.f4625H0;
        if (c2269v2.m4750f() == null) {
            c2269v2.m4751g(new C0293O("CONNECTION DROP", str, "CONNECTION_ERROR", "RECONNECT"));
        }
    }

    /* renamed from: f */
    public void m703f() {
        C2402e c2402e = ((JarvisConversationService) this.f1075b).f4706t0;
        boolean z2 = true;
        boolean z3 = c2402e != null && c2402e.f8122e;
        C2269v c2269v = JarvisConversationService.f4627J0;
        Log.w("JarvisService", "onInterrupted received from server (hasHeadset=" + z3 + ", state=" + c2269v.m4750f() + ")");
        JarvisConversationService jarvisConversationService = (JarvisConversationService) this.f1075b;
        boolean z4 = jarvisConversationService.f4695o || !AbstractC2049j.m4286Q0(jarvisConversationService.f4689l);
        if (!((JarvisConversationService) this.f1075b).f4654M || z4) {
            ((JarvisConversationService) this.f1075b).f4655N = false;
            JarvisConversationService jarvisConversationService2 = (JarvisConversationService) this.f1075b;
            synchronized (jarvisConversationService2.f4656O) {
                jarvisConversationService2.f4657P.clear();
                jarvisConversationService2.f4658Q = 0;
            }
            ((JarvisConversationService) this.f1075b).m3106P();
            if (z4) {
                JarvisConversationService jarvisConversationService3 = (JarvisConversationService) this.f1075b;
                String sb = jarvisConversationService3.f4689l.toString();
                AbstractC1547i.m3504d("toString(...)", sb);
                if (!JarvisConversationService.m3093q(jarvisConversationService3, sb)) {
                    ((JarvisConversationService) this.f1075b).f4647F = GeminiConstants.RELEASE_API_KEY;
                    ((JarvisConversationService) this.f1075b).f4652K = 0;
                    ((JarvisConversationService) this.f1075b).f4654M = false;
                }
            }
        } else {
            Log.i("JarvisService", "Preserving task state for the assistant's automatic continuation");
            ((JarvisConversationService) this.f1075b).f4654M = false;
        }
        C2151m0 c2151m0 = ((JarvisConversationService) this.f1075b).f4705t;
        if (c2151m0 != null) {
            c2151m0.mo4431a(null);
        }
        ((JarvisConversationService) this.f1075b).f4705t = null;
        if (z3 || c2269v.m4750f() != ConversationState.SPEAKING) {
            C0437h c0437h = ((JarvisConversationService) this.f1075b).f4681h;
            if (c0437h != null) {
                c0437h.m1027b();
            }
            AbstractC2053n.m4307w0(((JarvisConversationService) this.f1075b).f4687k);
            JarvisConversationService.f4635R0.m4751g(GeminiConstants.RELEASE_API_KEY);
        }
        if (!z4) {
            AbstractC2053n.m4307w0(((JarvisConversationService) this.f1075b).f4689l);
            JarvisConversationService.f4634Q0.m4751g(GeminiConstants.RELEASE_API_KEY);
        }
        JarvisConversationService jarvisConversationService4 = (JarvisConversationService) this.f1075b;
        jarvisConversationService4.f4695o = false;
        jarvisConversationService4.f4697p = false;
        jarvisConversationService4.f4699q = 0;
        jarvisConversationService4.f4701r = 0;
        synchronized (jarvisConversationService4.f4709v) {
            jarvisConversationService4.f4709v.reset();
        }
        JarvisConversationService jarvisConversationService5 = (JarvisConversationService) this.f1075b;
        if (((C0373b) this.f1076c).m793p() && ((C0373b) this.f1076c).m792o()) {
            z2 = false;
        }
        jarvisConversationService5.f4711w = z2;
        if (c2269v.m4750f() != ConversationState.SPEAKING) {
            ((JarvisConversationService) this.f1075b).m3120f0(z4 ? ConversationState.LISTENING : ConversationState.IDLE);
        }
        ((JarvisConversationService) this.f1075b).m3122h0();
    }

    /* renamed from: g */
    public void m704g(String str, String str2, JSONObject jSONObject) {
        boolean z2 = System.currentTimeMillis() - ((JarvisConversationService) this.f1075b).f4713x < 120000;
        JarvisConversationService jarvisConversationService = (JarvisConversationService) this.f1075b;
        boolean z3 = ((JarvisConversationService) this.f1075b).f4711w || z2 || (!jarvisConversationService.f4695o && jarvisConversationService.f4689l.length() == 0) || ((JarvisConversationService) this.f1075b).f4646E;
        if (((C0373b) this.f1076c).m793p() && ((C0373b) this.f1076c).m792o() && !z3) {
            Log.w("JarvisService", AbstractC0087a.m225C("QUEUED tool call '", str2, "' (callId=", str, "): Owner verification pending, will execute after silence detection confirms speaker."));
            ((JarvisConversationService) this.f1075b).f4692m0.add(new C0298e(str, str2, jSONObject));
        } else {
            JarvisConversationService jarvisConversationService2 = (JarvisConversationService) this.f1075b;
            jarvisConversationService2.getClass();
            jarvisConversationService2.f4690l0 = AbstractC2168v.m4514q(jarvisConversationService2.f4669b, AbstractC2103C.f7001b, null, new C0280B(jarvisConversationService2, str2, str, jSONObject, null), 2);
        }
    }

    /* renamed from: h */
    public void m705h() {
        String obj;
        List list;
        C0437h c0437h;
        List<byte[]> m1913E0;
        boolean z2;
        String str;
        ((JarvisConversationService) this.f1075b).f4654M = false;
        C2151m0 c2151m0 = ((JarvisConversationService) this.f1075b).f4705t;
        if (c2151m0 != null) {
            c2151m0.mo4431a(null);
        }
        JarvisConversationService jarvisConversationService = (JarvisConversationService) this.f1075b;
        jarvisConversationService.f4705t = null;
        synchronized (jarvisConversationService.f4687k) {
            String sb = jarvisConversationService.f4687k.toString();
            AbstractC1547i.m3504d("toString(...)", sb);
            obj = AbstractC2049j.m4303h1(sb).toString();
        }
        if (((JarvisConversationService) this.f1075b).f4655N) {
            ((JarvisConversationService) this.f1075b).f4655N = false;
            JarvisConversationService jarvisConversationService2 = (JarvisConversationService) this.f1075b;
            synchronized (jarvisConversationService2.f4656O) {
                m1913E0 = AbstractC0929i.m1913E0(jarvisConversationService2.f4657P);
                jarvisConversationService2.f4657P.clear();
                jarvisConversationService2.f4658Q = 0;
            }
            boolean z3 = (((JarvisConversationService) this.f1075b).f4646E && ((str = ((JarvisConversationService) this.f1075b).f4640A) == null || AbstractC2049j.m4286Q0(str))) ? false : true;
            JarvisConversationService jarvisConversationService3 = (JarvisConversationService) this.f1075b;
            jarvisConversationService3.getClass();
            if (AbstractC2049j.m4286Q0(obj) && (obj = jarvisConversationService3.f4640A) == null) {
                obj = GeminiConstants.RELEASE_API_KEY;
            }
            String obj2 = AbstractC2049j.m4303h1(obj).toString();
            if (!AbstractC2049j.m4286Q0(obj2)) {
                String m3074M = JarvisConversationService.m3074M(obj2);
                if (!AbstractC2049j.m4286Q0(m3074M)) {
                    boolean m3073L = JarvisConversationService.m3073L(obj2);
                    synchronized (jarvisConversationService3.f4659R) {
                        ArrayList arrayList = jarvisConversationService3.f4659R;
                        if (arrayList == null || !arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (JarvisConversationService.m3072K((String) it.next(), m3074M)) {
                                    z2 = true;
                                    break;
                                }
                            }
                        }
                        z2 = false;
                        if (!z2 || z3) {
                            if (jarvisConversationService3.f4660S < 3 || z3 || m3073L) {
                                if (!z2) {
                                    jarvisConversationService3.f4659R.add(m3074M);
                                    if (jarvisConversationService3.f4659R.size() > 8) {
                                        jarvisConversationService3.f4659R.remove(0);
                                    }
                                    jarvisConversationService3.f4660S++;
                                }
                                if (!m1913E0.isEmpty()) {
                                    JarvisConversationService jarvisConversationService4 = (JarvisConversationService) this.f1075b;
                                    for (byte[] bArr : m1913E0) {
                                        C0437h c0437h2 = jarvisConversationService4.f4681h;
                                        if (c0437h2 != null) {
                                            c0437h2.m1026a(bArr);
                                        }
                                    }
                                    Log.i("JarvisService", "Playing a new autonomous milestone; buffered repeated narration is discarded");
                                }
                            }
                        }
                    }
                }
            }
            Log.i("JarvisService", "Suppressing repeated or routine speech from automatic task continuation");
        } else if (((JarvisConversationService) this.f1075b).f4646E && !AbstractC2049j.m4286Q0(obj)) {
            JarvisConversationService jarvisConversationService5 = (JarvisConversationService) this.f1075b;
            jarvisConversationService5.getClass();
            String m3074M2 = JarvisConversationService.m3074M(obj);
            if (!AbstractC2049j.m4286Q0(m3074M2)) {
                synchronized (jarvisConversationService5.f4659R) {
                    try {
                        ArrayList arrayList2 = jarvisConversationService5.f4659R;
                        if (arrayList2 == null || !arrayList2.isEmpty()) {
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                if (JarvisConversationService.m3072K((String) it2.next(), m3074M2)) {
                                }
                            }
                        }
                        jarvisConversationService5.f4659R.add(m3074M2);
                        if (jarvisConversationService5.f4659R.size() > 8) {
                            jarvisConversationService5.f4659R.remove(0);
                        }
                        jarvisConversationService5.f4660S++;
                    } finally {
                    }
                }
            }
        }
        C0437h c0437h3 = ((JarvisConversationService) this.f1075b).f4681h;
        if (c0437h3 != null) {
            ((AtomicBoolean) c0437h3.f1628i).set(true);
        }
        this.f1074a = 0;
        ((JarvisConversationService) this.f1075b).getClass();
        JarvisConversationService jarvisConversationService6 = (JarvisConversationService) this.f1075b;
        jarvisConversationService6.f4695o = false;
        jarvisConversationService6.f4697p = false;
        jarvisConversationService6.f4699q = 0;
        jarvisConversationService6.f4701r = 0;
        if (JarvisConversationService.f4627J0.m4750f() == ConversationState.THINKING && ((c0437h = ((JarvisConversationService) this.f1075b).f4681h) == null || !c0437h.m1029d())) {
            ((JarvisConversationService) this.f1075b).m3120f0(ConversationState.IDLE);
        }
        ((JarvisConversationService) this.f1075b).f4661T = false;
        ((JarvisConversationService) this.f1075b).m3122h0();
        JarvisConversationService jarvisConversationService7 = (JarvisConversationService) this.f1075b;
        boolean z4 = jarvisConversationService7.f4695o || jarvisConversationService7.f4689l.length() > 0;
        boolean z5 = System.currentTimeMillis() - ((JarvisConversationService) this.f1075b).f4713x < 120000;
        if (((C0373b) this.f1076c).m793p() && ((C0373b) this.f1076c).m792o() && !((JarvisConversationService) this.f1075b).f4711w && !z5 && z4) {
            String sb2 = ((JarvisConversationService) this.f1075b).f4689l.toString();
            AbstractC1547i.m3504d("toString(...)", sb2);
            String obj3 = AbstractC2049j.m4303h1(sb2).toString();
            Log.w("JarvisService", "Turn completed by NON-OWNER: Suppressing response and logging ignored.");
            Application application = ((JarvisConversationService) this.f1075b).getApplication();
            JarvisApp jarvisApp = application instanceof JarvisApp ? (JarvisApp) application : null;
            if (obj3.length() <= 0) {
                obj3 = "(Unrecognized voice)";
            }
            if (jarvisApp != null) {
                jarvisApp.m3007a().m593b("[Non-Owner Voice]: ".concat(obj3), "[IGNORED] Voice not recognized as owner");
            }
            C0437h c0437h4 = ((JarvisConversationService) this.f1075b).f4681h;
            if (c0437h4 != null) {
                c0437h4.m1027b();
            }
            AbstractC2053n.m4307w0(((JarvisConversationService) this.f1075b).f4687k);
            AbstractC2053n.m4307w0(((JarvisConversationService) this.f1075b).f4689l);
            JarvisConversationService.f4635R0.m4751g(GeminiConstants.RELEASE_API_KEY);
            JarvisConversationService.f4634Q0.m4751g(GeminiConstants.RELEASE_API_KEY);
            ((JarvisConversationService) this.f1075b).m3118d0(false);
            return;
        }
        String sb3 = ((JarvisConversationService) this.f1075b).f4689l.toString();
        AbstractC1547i.m3504d("toString(...)", sb3);
        String obj4 = AbstractC2049j.m4303h1(sb3).toString();
        if (obj4.length() > 0) {
            ((JarvisApp) this.f1077d).m3008b().m3443l(obj4);
        }
        String sb4 = ((JarvisConversationService) this.f1075b).f4687k.toString();
        AbstractC1547i.m3504d("toString(...)", sb4);
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", sb4, locale, "toLowerCase(...)");
        boolean z6 = AbstractC2049j.m4276G0(m244q, "not understand", false) || AbstractC2049j.m4276G0(m244q, "didn't understand", false) || AbstractC2049j.m4276G0(m244q, "don't understand", false) || AbstractC2049j.m4276G0(m244q, "couldn't understand", false) || AbstractC2049j.m4276G0(m244q, "sorry, i can't", false) || AbstractC2049j.m4276G0(m244q, "i'm not sure", false);
        if (!((JarvisConversationService) this.f1075b).f4712w0 && !z6) {
            JarvisConversationService jarvisConversationService8 = (JarvisConversationService) this.f1075b;
            jarvisConversationService8.getClass();
            String obj5 = AbstractC2049j.m4303h1(obj4).toString();
            if (!AbstractC2049j.m4286Q0(obj5)) {
                String lowerCase = obj5.toLowerCase(locale);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
                Pattern compile = Pattern.compile(".*\\b(stop|cancel task|cancel automation|bas karo|ruk jao)\\b.*");
                AbstractC1547i.m3504d("compile(...)", compile);
                if (compile.matcher(lowerCase).matches()) {
                    C0057n c0057n = C0057n.f227a;
                    C0057n.m176t();
                    C2151m0 c2151m02 = jarvisConversationService8.f4666Y;
                    if (c2151m02 != null) {
                        c2151m02.mo4431a(null);
                    }
                    Iterator it3 = jarvisConversationService8.f4688k0.iterator();
                    while (it3.hasNext()) {
                        ((InterfaceC2123X) it3.next()).mo4431a(null);
                    }
                    C2151m0 c2151m03 = jarvisConversationService8.f4690l0;
                    if (c2151m03 != null) {
                        c2151m03.mo4431a(null);
                    }
                    jarvisConversationService8.f4646E = false;
                    jarvisConversationService8.f4708u0 = obj5;
                    AbstractC2168v.m4514q(jarvisConversationService8.f4669b, null, null, new C0299f("Okay, I stopped the current task.", null), 3);
                } else if (!jarvisConversationService8.f4712w0 && !obj5.equals(jarvisConversationService8.f4708u0)) {
                    if (jarvisConversationService8.m3114Z().m793p() && jarvisConversationService8.m3114Z().m792o() && !jarvisConversationService8.f4711w) {
                        Log.w("JarvisService", "BLOCKED local command execution: Speaker is not verified owner! ('" + obj5 + "')");
                    } else {
                        Log.d("JarvisService", "checkAndExecuteCommand: '" + obj5 + "'");
                        Application application2 = jarvisConversationService8.getApplication();
                        JarvisApp jarvisApp2 = application2 instanceof JarvisApp ? (JarvisApp) application2 : null;
                        if (jarvisApp2 != null) {
                            C0040j c0040j = jarvisApp2.f4592k;
                            if (c0040j == null) {
                                AbstractC1547i.m3508h("whatsAppAssistant");
                                throw null;
                            }
                            boolean z7 = (((C0221a) c0040j.f120e) == null && jarvisConversationService8.f4716y0 == null) ? false : true;
                            C0040j c0040j2 = jarvisApp2.f4592k;
                            if (c0040j2 == null) {
                                AbstractC1547i.m3508h("whatsAppAssistant");
                                throw null;
                            }
                            ArrayList arrayList3 = (ArrayList) c0040j2.f119d;
                            C0086E m254a = AbstractC0089c.m254a(z7, !(arrayList3 == null || arrayList3.isEmpty()), obj5);
                            AbstractC0730a abstractC0730a = m254a.f353a;
                            if ((abstractC0730a instanceof C0091e) && jarvisConversationService8.f4716y0 != null) {
                                jarvisConversationService8.f4708u0 = obj5;
                                AbstractC0730a abstractC0730a2 = jarvisConversationService8.f4716y0;
                                jarvisConversationService8.f4716y0 = null;
                                if (!((C0091e) abstractC0730a).f363a || abstractC0730a2 == null) {
                                    Log.i("JarvisService", "User cancelled pending command: " + abstractC0730a2);
                                    AbstractC2168v.m4514q(jarvisConversationService8.f4669b, null, null, new C0299f("Okay, I won't do that.", null), 3);
                                } else {
                                    Log.i("JarvisService", "User confirmed pending command: " + abstractC0730a2);
                                    jarvisConversationService8.m3110U(abstractC0730a2, obj5);
                                }
                            } else {
                                if (abstractC0730a != null && m254a.f354b >= 0.9f) {
                                    if (abstractC0730a instanceof C0101o) {
                                        C0101o c0101o = (C0101o) abstractC0730a;
                                        String str2 = c0101o.f373a;
                                        AbstractC1547i.m3505e("query", str2);
                                        String lowerCase2 = AbstractC2049j.m4303h1(str2).toString().toLowerCase(locale);
                                        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
                                        if (!AbstractC2049j.m4286Q0(lowerCase2) && lowerCase2.length() >= 3) {
                                            Set set = AbstractC0089c.f359a;
                                            if (!set.contains(lowerCase2)) {
                                                Pattern compile2 = Pattern.compile("\\s+");
                                                AbstractC1547i.m3504d("compile(...)", compile2);
                                                AbstractC2049j.m4294Y0(0);
                                                Matcher matcher = compile2.matcher(lowerCase2);
                                                if (matcher.find()) {
                                                    ArrayList arrayList4 = new ArrayList(10);
                                                    int i = 0;
                                                    do {
                                                        i = AbstractC0087a.m235h(matcher, lowerCase2, i, arrayList4);
                                                    } while (matcher.find());
                                                    AbstractC0087a.m223A(lowerCase2, i, arrayList4);
                                                    list = arrayList4;
                                                } else {
                                                    list = AbstractC0979a.m2020C(lowerCase2.toString());
                                                }
                                                ArrayList arrayList5 = new ArrayList();
                                                for (Object obj6 : list) {
                                                    if (!AbstractC2049j.m4286Q0((String) obj6)) {
                                                        arrayList5.add(obj6);
                                                    }
                                                }
                                                if (!arrayList5.isEmpty() && ((arrayList5.size() != 1 || ((String) arrayList5.get(0)).length() > 3) && !arrayList5.isEmpty())) {
                                                    Iterator it4 = arrayList5.iterator();
                                                    while (it4.hasNext()) {
                                                        if (!set.contains((String) it4.next())) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        jarvisConversationService8.f4708u0 = obj5;
                                        jarvisConversationService8.f4716y0 = abstractC0730a;
                                        Log.i("JarvisService", "Ambiguous YouTube query '" + c0101o.f373a + "', asking for confirmation before playing");
                                        AbstractC2168v.m4514q(jarvisConversationService8.f4669b, null, null, new C0299f(AbstractC0087a.m241n("Did you want me to play \"", c0101o.f373a, "\" on YouTube? Say yes to confirm, or tell me the name again."), null), 3);
                                    }
                                    jarvisConversationService8.f4708u0 = obj5;
                                    Log.i("JarvisService", "USER TEXT → Detected command [" + m254a.f355c + "] confidence=" + m254a.f354b + ": " + abstractC0730a);
                                    jarvisConversationService8.m3110U(abstractC0730a, obj5);
                                    break;
                                }
                                Log.d("JarvisService", "No command match from user text (confidence=" + m254a.f354b + ")");
                            }
                        }
                    }
                }
            }
            JarvisConversationService jarvisConversationService9 = (JarvisConversationService) this.f1075b;
            String sb5 = jarvisConversationService9.f4687k.toString();
            AbstractC1547i.m3504d("toString(...)", sb5);
            JarvisConversationService.m3078b(jarvisConversationService9, sb5);
        }
        if (((C0373b) this.f1076c).m793p() && ((C0373b) this.f1076c).m792o() && System.currentTimeMillis() - ((JarvisConversationService) this.f1075b).f4713x >= 120000) {
            ((JarvisConversationService) this.f1075b).f4711w = false;
        }
        ((JarvisConversationService) this.f1075b).f4692m0.clear();
        String str3 = ((JarvisConversationService) this.f1075b).f4640A;
        if (str3 != null && !AbstractC2049j.m4286Q0(str3)) {
            String str4 = ((JarvisConversationService) this.f1075b).f4640A;
            ((JarvisConversationService) this.f1075b).f4640A = null;
            C0470c c0470c = ((JarvisConversationService) this.f1075b).f4683i;
            boolean z8 = c0470c != null && c0470c.m1047d();
            if (!((C0373b) this.f1076c).m794q() && !z8) {
                Log.i("JarvisService", "Offline fallback: Speaking confirmation via TTS: '" + str4 + "'");
                TextToSpeech textToSpeech = ((JarvisConversationService) this.f1075b).f4696o0;
                if (textToSpeech != null) {
                    textToSpeech.speak(str4, 0, null, "task_done");
                }
            }
        }
        C0057n c0057n2 = C0057n.f227a;
        C0048e c0048e = C0057n.f228b;
        EnumC0050g enumC0050g = c0048e != null ? c0048e.f150F : null;
        if (((JarvisConversationService) this.f1075b).f4646E && enumC0050g == EnumC0050g.f196m) {
            Log.i("JarvisService", "Task engine already verified completion; skipping another automatic continuation");
            ((JarvisConversationService) this.f1075b).f4646E = false;
            ((JarvisConversationService) this.f1075b).f4651J = 0;
            C2151m0 c2151m04 = ((JarvisConversationService) this.f1075b).f4666Y;
            if (c2151m04 != null) {
                c2151m04.mo4431a(null);
            }
            ((JarvisConversationService) this.f1075b).f4666Y = null;
        }
        if (((JarvisConversationService) this.f1075b).f4646E) {
            int i3 = ((JarvisConversationService) this.f1075b).f4651J;
            JarvisConversationService jarvisConversationService10 = (JarvisConversationService) this.f1075b;
            if (i3 >= (jarvisConversationService10.m3115a0() ? 400 : jarvisConversationService10.f4667Z)) {
                JarvisConversationService jarvisConversationService11 = (JarvisConversationService) this.f1075b;
                Log.w("JarvisService", "Autonomous task reached its step safety cap (" + (jarvisConversationService11.m3115a0() ? 400 : jarvisConversationService11.f4667Z) + "). Terminating loop safety.");
                ((JarvisConversationService) this.f1075b).f4676e0 = true;
                ((JarvisConversationService) this.f1075b).f4646E = false;
                c0057n2.m186p(EnumC0047d.f143h, "Reached the current action batch limit; the original task is preserved and can resume from a fresh screen.");
                c0057n2.m182g("Reached the current action batch limit. Say continue to resume this same task from a fresh screen.", true);
                c0057n2.m192x(EnumC0050g.f195l);
                ((JarvisConversationService) this.f1075b).f4651J = 0;
                C2151m0 c2151m05 = ((JarvisConversationService) this.f1075b).f4666Y;
                if (c2151m05 != null) {
                    c2151m05.mo4431a(null);
                }
                ((JarvisConversationService) this.f1075b).f4666Y = null;
                return;
            }
        }
        if (((JarvisConversationService) this.f1075b).f4646E) {
            String sb6 = ((JarvisConversationService) this.f1075b).f4687k.toString();
            AbstractC1547i.m3504d("toString(...)", sb6);
            String obj7 = AbstractC2049j.m4303h1(sb6).toString();
            if (AbstractC2049j.m4286Q0(obj7)) {
                obj7 = "The Instagram bulk task is still in progress.";
            }
            ((JarvisConversationService) this.f1075b).getClass();
            boolean m3073L2 = JarvisConversationService.m3073L(obj7);
            if (!((JarvisConversationService) this.f1075b).f4653L && !m3073L2 && ((JarvisConversationService) this.f1075b).f4652K < 25) {
                ((JarvisConversationService) this.f1075b).f4652K++;
                int i4 = ((JarvisConversationService) this.f1075b).f4652K;
                C2151m0 c2151m06 = ((JarvisConversationService) this.f1075b).f4666Y;
                if (c2151m06 != null) {
                    c2151m06.mo4431a(null);
                }
                JarvisConversationService jarvisConversationService12 = (JarvisConversationService) this.f1075b;
                jarvisConversationService12.f4666Y = AbstractC2168v.m4514q(jarvisConversationService12.f4669b, null, null, new C0304k(jarvisConversationService12, jarvisConversationService12.f4691m, i4, null), 3);
                return;
            }
            if (((JarvisConversationService) this.f1075b).f4653L || m3073L2) {
                c0057n2.m182g("The assistant requested user clarification or confirmation.", true);
                c0057n2.m192x(EnumC0050g.f195l);
            } else {
                Log.w("JarvisService", "Auto-resume limit reached; stopping task to avoid an unattended loop");
                ((JarvisConversationService) this.f1075b).f4646E = false;
                c0057n2.m182g("Automatic continuation limit reached without verified completion.", true);
                AbstractC2168v.m4514q(((JarvisConversationService) this.f1075b).f4669b, null, null, new C0305l(2, null), 3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cb  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m706i(String str) {
        List list;
        boolean z2;
        AbstractC1547i.m3505e("textChunk", str);
        ((JarvisConversationService) this.f1075b).f4691m = System.currentTimeMillis();
        String obj = AbstractC2049j.m4303h1(str).toString();
        int i = 0;
        Object obj2 = null;
        if (obj.length() > 0) {
            boolean z3 = ((JarvisConversationService) this.f1075b).f4689l.length() == 0;
            boolean z4 = z3 && ((JarvisConversationService) this.f1075b).f4646E && ((JarvisConversationService) this.f1075b).f4653L;
            if (z4) {
                ((JarvisConversationService) this.f1075b).f4653L = false;
                C0057n.f227a.m190v();
            }
            if (z3 && ((JarvisConversationService) this.f1075b).f4646E && !JarvisConversationService.m3093q((JarvisConversationService) this.f1075b, obj) && !z4) {
                Log.i("JarvisService", "New user request superseded the previous automation task; cancelling stale actions.");
                ((JarvisConversationService) this.f1075b).m3106P();
                ((JarvisConversationService) this.f1075b).f4647F = GeminiConstants.RELEASE_API_KEY;
                ((JarvisConversationService) this.f1075b).f4652K = 0;
                ((JarvisConversationService) this.f1075b).f4648G = false;
                ((JarvisConversationService) this.f1075b).f4649H = 0;
                JarvisConversationService jarvisConversationService = (JarvisConversationService) this.f1075b;
                jarvisConversationService.f4650I = null;
                jarvisConversationService.f4654M = false;
            }
            if (z3 && ((JarvisConversationService) this.f1075b).f4676e0) {
                if (JarvisConversationService.m3093q((JarvisConversationService) this.f1075b, obj) && !AbstractC2049j.m4286Q0(((JarvisConversationService) this.f1075b).f4647F)) {
                    C0057n c0057n = C0057n.f227a;
                    if (C0057n.f228b != null) {
                        z2 = true;
                        Log.i("JarvisService", !z2 ? "User requested continuation; preserving the original task and resuming from fresh UI." : "New user request received: clearing automation hard stop.");
                        ((JarvisConversationService) this.f1075b).f4676e0 = false;
                        ((JarvisConversationService) this.f1075b).f4652K = 0;
                        ((JarvisConversationService) this.f1075b).f4678f0 = 0;
                        JarvisConversationService jarvisConversationService2 = (JarvisConversationService) this.f1075b;
                        jarvisConversationService2.f4684i0 = 0;
                        jarvisConversationService2.f4682h0 = GeminiConstants.RELEASE_API_KEY;
                        if (z2) {
                            jarvisConversationService2.f4646E = false;
                            ((JarvisConversationService) this.f1075b).f4651J = 0;
                            ((JarvisConversationService) this.f1075b).f4647F = GeminiConstants.RELEASE_API_KEY;
                        } else {
                            jarvisConversationService2.f4646E = true;
                            ((JarvisConversationService) this.f1075b).f4651J = 0;
                            C0057n.f227a.m190v();
                        }
                    }
                }
                z2 = false;
                Log.i("JarvisService", !z2 ? "User requested continuation; preserving the original task and resuming from fresh UI." : "New user request received: clearing automation hard stop.");
                ((JarvisConversationService) this.f1075b).f4676e0 = false;
                ((JarvisConversationService) this.f1075b).f4652K = 0;
                ((JarvisConversationService) this.f1075b).f4678f0 = 0;
                JarvisConversationService jarvisConversationService22 = (JarvisConversationService) this.f1075b;
                jarvisConversationService22.f4684i0 = 0;
                jarvisConversationService22.f4682h0 = GeminiConstants.RELEASE_API_KEY;
                if (z2) {
                }
            }
            if (((JarvisConversationService) this.f1075b).f4689l.length() > 0 && !AbstractC2049j.m4279J0(((JarvisConversationService) this.f1075b).f4689l, " ")) {
                ((JarvisConversationService) this.f1075b).f4689l.append(" ");
            }
            ((JarvisConversationService) this.f1075b).f4689l.append(obj);
            C2269v c2269v = JarvisConversationService.f4634Q0;
            String sb = ((JarvisConversationService) this.f1075b).f4689l.toString();
            AbstractC1547i.m3504d("toString(...)", sb);
            c2269v.m4751g(AbstractC2049j.m4303h1(sb).toString());
            if (JarvisConversationService.f4627J0.m4750f() == ConversationState.IDLE) {
                ((JarvisConversationService) this.f1075b).m3120f0(ConversationState.LISTENING);
            }
        }
        ((JarvisConversationService) this.f1075b).f4661T = false;
        ((JarvisConversationService) this.f1075b).m3122h0();
        String sb2 = ((JarvisConversationService) this.f1075b).f4689l.toString();
        AbstractC1547i.m3504d("toString(...)", sb2);
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", sb2, locale, "toLowerCase(...)");
        ((JarvisConversationService) this.f1075b).getClass();
        String lowerCase = m244q.toLowerCase(locale);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        String obj3 = AbstractC2049j.m4303h1(lowerCase).toString();
        Iterator it = AbstractC0930j.m1931g0("stop", "ruk jao", "ruko", "cancel", "abort", "pause", "bas karo", "thahar", "hold on", "ruk ja", "band karo").iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (JarvisConversationService.m3075Q(obj3, (String) next)) {
                obj2 = next;
                break;
            }
        }
        String str2 = (String) obj2;
        if (str2 != null) {
            String obj4 = AbstractC2049j.m4303h1(AbstractC2049j.m4302g1(AbstractC2049j.m4284O0(obj3, str2, 0, false, 6), obj3)).toString();
            Pattern compile = Pattern.compile("\\s+");
            AbstractC1547i.m3504d("compile(...)", compile);
            AbstractC1547i.m3505e("input", obj4);
            AbstractC2049j.m4294Y0(0);
            Matcher matcher = compile.matcher(obj4);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                do {
                    i = AbstractC0087a.m235h(matcher, obj4, i, arrayList);
                } while (matcher.find());
                AbstractC0087a.m223A(obj4, i, arrayList);
                list = arrayList;
            } else {
                list = AbstractC0979a.m2020C(obj4.toString());
            }
            List m1910B0 = AbstractC0929i.m1910B0(list, 3);
            if (!m1910B0.isEmpty()) {
                Iterator it2 = m1910B0.iterator();
                while (it2.hasNext()) {
                    if (AbstractC0928h.m1908d0(new String[]{"not", "dont", "don't", "never", "without", "mat", "nahi"}).contains((String) it2.next())) {
                        break;
                    }
                }
            }
            Log.i("JarvisService", "Detected explicit stop/cancel in user speech: '" + m244q + "'. Aborting all tasks.");
            ((JarvisConversationService) this.f1075b).m3106P();
        }
        if (!JarvisConversationService.m3094r((JarvisConversationService) this.f1075b, m244q)) {
            C1465o m3008b = ((JarvisApp) this.f1077d).m3008b();
            String sb3 = ((JarvisConversationService) this.f1075b).f4689l.toString();
            AbstractC1547i.m3504d("toString(...)", sb3);
            m3008b.m3443l(sb3);
            return;
        }
        Log.i("JarvisService", "Detected explicit background / standby command in user speech: '" + m244q + "'");
        ((JarvisConversationService) this.f1075b).m3116b0();
        ((JarvisConversationService) this.f1075b).m3109T();
    }

    public C0306m(JarvisConversationService jarvisConversationService, C0373b c0373b, JarvisApp jarvisApp) {
        this.f1075b = jarvisConversationService;
        this.f1076c = c0373b;
        this.f1077d = jarvisApp;
    }
}
