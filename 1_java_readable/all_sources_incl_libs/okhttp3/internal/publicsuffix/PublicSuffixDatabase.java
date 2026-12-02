package okhttp3.internal.publicsuffix;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import kotlin.jvm.internal.AbstractC1547i;
import p040K2.C0417n;
import p062Q2.AbstractC0693o;
import p062Q2.C0683e;
import p062Q2.C0691m;
import p062Q2.C0696r;
import p062Q2.C0704z;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p088Y1.AbstractC0929i;
import p092a.AbstractC0979a;
import p163s2.AbstractC2049j;

/* loaded from: classes.dex */
public final class PublicSuffixDatabase {

    /* renamed from: e */
    public static final byte[] f6532e = {42};

    /* renamed from: f */
    public static final List f6533f = AbstractC0979a.m2020C("*");

    /* renamed from: g */
    public static final PublicSuffixDatabase f6534g = new PublicSuffixDatabase();

    /* renamed from: a */
    public final AtomicBoolean f6535a = new AtomicBoolean(false);

    /* renamed from: b */
    public final CountDownLatch f6536b = new CountDownLatch(1);

    /* renamed from: c */
    public byte[] f6537c;

    /* renamed from: d */
    public byte[] f6538d;

    /* renamed from: c */
    public static List m4157c(String str) {
        List m4296a1 = AbstractC2049j.m4296a1(str, new char[]{'.'});
        if (!AbstractC1547i.m3501a(AbstractC0929i.m1924v0(m4296a1), GeminiConstants.RELEASE_API_KEY)) {
            return m4296a1;
        }
        int size = m4296a1.size() - 1;
        return AbstractC0929i.m1909A0(m4296a1, size >= 0 ? size : 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x009b, code lost:
    
        if (r3 <= 1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009d, code lost:
    
        r5 = (byte[][]) r4.clone();
        r9 = r5.length - 1;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a6, code lost:
    
        if (r10 >= r9) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a8, code lost:
    
        r5[r10] = okhttp3.internal.publicsuffix.PublicSuffixDatabase.f6532e;
        r11 = r12.f6537c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ae, code lost:
    
        if (r11 == null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b0, code lost:
    
        r11 = p075U0.C0752e.m1610a(r11, r5, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b4, code lost:
    
        if (r11 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b7, code lost:
    
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00be, code lost:
    
        if (r11 == null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c0, code lost:
    
        r3 = r3 - 1;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c2, code lost:
    
        if (r5 >= r3) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c4, code lost:
    
        r7 = r12.f6538d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c6, code lost:
    
        if (r7 == null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c8, code lost:
    
        r7 = p075U0.C0752e.m1610a(r7, r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cc, code lost:
    
        if (r7 == null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cf, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00da, code lost:
    
        if (r7 == null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00dc, code lost:
    
        r3 = p163s2.AbstractC2049j.m4296a1("!".concat(r7), new char[]{'.'});
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0121, code lost:
    
        if (r2.size() != r3.size()) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012d, code lost:
    
        if (((java.lang.String) r3.get(0)).charAt(0) == '!') goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012f, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x013a, code lost:
    
        if (((java.lang.String) r3.get(0)).charAt(0) != '!') goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x013c, code lost:
    
        r1 = r2.size() - r3.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0151, code lost:
    
        r2 = new p088Y1.C0936p(0, m4157c(r13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x015a, code lost:
    
        if (r1 < 0) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x015c, code lost:
    
        if (r1 != 0) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0161, code lost:
    
        if ((r2 instanceof p160r2.InterfaceC2000d) == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0163, code lost:
    
        r2 = ((p160r2.InterfaceC2000d) r2).mo4227a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x016a, code lost:
    
        r2 = new p160r2.C1999c(r2, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0178, code lost:
    
        return p160r2.AbstractC2005i.m4231u0(r2, ".", null, 62);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x018a, code lost:
    
        throw new java.lang.IllegalArgumentException(p010C1.AbstractC0087a.m238k(r1, "Requested element count ", " is less than zero.").toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0146, code lost:
    
        r1 = r2.size() - (r3.size() + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00eb, code lost:
    
        if (r8 != null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00ed, code lost:
    
        if (r11 != null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00ef, code lost:
    
        r3 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.f6533f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00f2, code lost:
    
        r4 = p088Y1.C0938r.f3124b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00f4, code lost:
    
        if (r8 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00f6, code lost:
    
        r5 = p163s2.AbstractC2049j.m4296a1(r8, new char[]{'.'});
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0100, code lost:
    
        if (r11 == null) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0102, code lost:
    
        r4 = p163s2.AbstractC2049j.m4296a1(r11, new char[]{'.'});
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0112, code lost:
    
        if (r5.size() <= r4.size()) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0114, code lost:
    
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0116, code lost:
    
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00ff, code lost:
    
        r5 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00d1, code lost:
    
        kotlin.jvm.internal.AbstractC1547i.m3508h("publicSuffixExceptionListBytes");
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00d6, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00d7, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00b9, code lost:
    
        kotlin.jvm.internal.AbstractC1547i.m3508h("publicSuffixListBytes");
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00bc, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00bd, code lost:
    
        r11 = null;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m4158a(String str) {
        String str2;
        String unicode = IDN.toUnicode(str);
        AbstractC1547i.m3504d("unicodeDomain", unicode);
        List m4157c = m4157c(unicode);
        if (this.f6535a.get() || !this.f6535a.compareAndSet(false, true)) {
            try {
                this.f6536b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        m4159b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z2 = true;
                    } catch (IOException e) {
                        C0417n c0417n = C0417n.f1487a;
                        C0417n.f1487a.getClass();
                        C0417n.m1008i("Failed to read public suffix list", 5, e);
                        if (z2) {
                        }
                    }
                } finally {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        if (this.f6537c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size = m4157c.size();
        byte[][] bArr = new byte[size][];
        for (int i = 0; i < size; i++) {
            String str3 = (String) m4157c.get(i);
            Charset charset = StandardCharsets.UTF_8;
            AbstractC1547i.m3504d("UTF_8", charset);
            byte[] bytes = str3.getBytes(charset);
            AbstractC1547i.m3504d("this as java.lang.String).getBytes(charset)", bytes);
            bArr[i] = bytes;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                str2 = null;
                break;
            }
            byte[] bArr2 = this.f6537c;
            if (bArr2 == null) {
                AbstractC1547i.m3508h("publicSuffixListBytes");
                throw null;
            }
            str2 = C0752e.m1610a(bArr2, bArr, i3);
            if (str2 != null) {
                break;
            }
            i3++;
        }
    }

    /* renamed from: b */
    public final void m4159b() {
        try {
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream == null) {
                return;
            }
            Logger logger = AbstractC0693o.f2321a;
            C0696r c0696r = new C0696r(new C0691m(new C0683e(resourceAsStream, 1, new C0704z())));
            try {
                long m1519m = c0696r.m1519m();
                c0696r.m1524r(m1519m);
                byte[] m1472l = c0696r.f2328c.m1472l(m1519m);
                long m1519m2 = c0696r.m1519m();
                c0696r.m1524r(m1519m2);
                byte[] m1472l2 = c0696r.f2328c.m1472l(m1519m2);
                AbstractC0730a.m1584l(c0696r, null);
                synchronized (this) {
                    this.f6537c = m1472l;
                    this.f6538d = m1472l2;
                }
            } finally {
            }
        } finally {
            this.f6536b.countDown();
        }
    }
}
