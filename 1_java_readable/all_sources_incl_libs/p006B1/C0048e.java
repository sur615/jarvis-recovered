package p006B1;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: B1.e */
/* loaded from: classes.dex */
public final class C0048e {

    /* renamed from: A */
    public int f145A;

    /* renamed from: B */
    public int f146B;

    /* renamed from: C */
    public int f147C;

    /* renamed from: D */
    public final long f148D;

    /* renamed from: E */
    public long f149E;

    /* renamed from: F */
    public EnumC0050g f150F;

    /* renamed from: G */
    public String f151G;

    /* renamed from: H */
    public EnumC0047d f152H;

    /* renamed from: I */
    public String f153I;

    /* renamed from: J */
    public volatile boolean f154J;

    /* renamed from: a */
    public final String f155a;

    /* renamed from: b */
    public final String f156b;

    /* renamed from: c */
    public final String f157c;

    /* renamed from: d */
    public final EnumC0051h f158d;

    /* renamed from: e */
    public final String f159e;

    /* renamed from: f */
    public final long f160f;

    /* renamed from: g */
    public String f161g;

    /* renamed from: h */
    public final String f162h;

    /* renamed from: i */
    public final List f163i;

    /* renamed from: j */
    public String f164j;

    /* renamed from: k */
    public final List f165k;

    /* renamed from: l */
    public final List f166l;

    /* renamed from: m */
    public final List f167m;

    /* renamed from: n */
    public String f168n;

    /* renamed from: o */
    public int f169o;

    /* renamed from: p */
    public String f170p;

    /* renamed from: q */
    public final Set f171q;

    /* renamed from: r */
    public final Set f172r;

    /* renamed from: s */
    public String f173s;

    /* renamed from: t */
    public String f174t;

    /* renamed from: u */
    public boolean f175u;

    /* renamed from: v */
    public String f176v;

    /* renamed from: w */
    public C0059p f177w;

    /* renamed from: x */
    public C0059p f178x;

    /* renamed from: y */
    public int f179y;

    /* renamed from: z */
    public final int f180z;

    public C0048e(String str, String str2, String str3, EnumC0051h enumC0051h, String str4, long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        long currentTimeMillis = System.currentTimeMillis();
        EnumC0050g enumC0050g = EnumC0050g.f185b;
        EnumC0047d enumC0047d = EnumC0047d.f137b;
        AbstractC1547i.m3505e("originalGoal", str2);
        AbstractC1547i.m3505e("origin", str4);
        this.f155a = str;
        this.f156b = str2;
        this.f157c = str3;
        this.f158d = enumC0051h;
        this.f159e = str4;
        this.f160f = j;
        this.f161g = null;
        this.f162h = null;
        this.f163i = arrayList;
        this.f164j = null;
        this.f165k = arrayList2;
        this.f166l = arrayList3;
        this.f167m = arrayList4;
        this.f168n = null;
        this.f169o = 0;
        this.f170p = null;
        this.f171q = linkedHashSet;
        this.f172r = linkedHashSet2;
        this.f173s = null;
        this.f174t = null;
        this.f175u = false;
        this.f176v = null;
        this.f177w = null;
        this.f178x = null;
        this.f179y = 0;
        this.f180z = 0;
        this.f145A = 0;
        this.f146B = 0;
        this.f147C = 0;
        this.f148D = currentTimeMillis;
        this.f149E = currentTimeMillis;
        this.f150F = enumC0050g;
        this.f151G = null;
        this.f152H = enumC0047d;
        this.f153I = null;
        this.f154J = false;
    }

    /* renamed from: a */
    public final long m165a() {
        return this.f160f;
    }

    /* renamed from: b */
    public final int m166b() {
        return this.f145A;
    }

    /* renamed from: c */
    public final void m167c(int i) {
        this.f145A = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0048e)) {
            return false;
        }
        C0048e c0048e = (C0048e) obj;
        return AbstractC1547i.m3501a(this.f155a, c0048e.f155a) && AbstractC1547i.m3501a(this.f156b, c0048e.f156b) && AbstractC1547i.m3501a(this.f157c, c0048e.f157c) && this.f158d == c0048e.f158d && AbstractC1547i.m3501a(this.f159e, c0048e.f159e) && this.f160f == c0048e.f160f && AbstractC1547i.m3501a(this.f161g, c0048e.f161g) && AbstractC1547i.m3501a(this.f162h, c0048e.f162h) && AbstractC1547i.m3501a(this.f163i, c0048e.f163i) && AbstractC1547i.m3501a(this.f164j, c0048e.f164j) && AbstractC1547i.m3501a(this.f165k, c0048e.f165k) && AbstractC1547i.m3501a(this.f166l, c0048e.f166l) && AbstractC1547i.m3501a(this.f167m, c0048e.f167m) && AbstractC1547i.m3501a(this.f168n, c0048e.f168n) && this.f169o == c0048e.f169o && AbstractC1547i.m3501a(this.f170p, c0048e.f170p) && AbstractC1547i.m3501a(this.f171q, c0048e.f171q) && AbstractC1547i.m3501a(this.f172r, c0048e.f172r) && AbstractC1547i.m3501a(this.f173s, c0048e.f173s) && AbstractC1547i.m3501a(this.f174t, c0048e.f174t) && this.f175u == c0048e.f175u && AbstractC1547i.m3501a(this.f176v, c0048e.f176v) && AbstractC1547i.m3501a(this.f177w, c0048e.f177w) && AbstractC1547i.m3501a(this.f178x, c0048e.f178x) && this.f179y == c0048e.f179y && this.f180z == c0048e.f180z && this.f145A == c0048e.f145A && this.f146B == c0048e.f146B && this.f147C == c0048e.f147C && this.f148D == c0048e.f148D && this.f149E == c0048e.f149E && this.f150F == c0048e.f150F && AbstractC1547i.m3501a(this.f151G, c0048e.f151G) && this.f152H == c0048e.f152H && AbstractC1547i.m3501a(this.f153I, c0048e.f153I) && this.f154J == c0048e.f154J;
    }

    public final int hashCode() {
        int hashCode = (Long.hashCode(this.f160f) + AbstractC0087a.m234g(this.f159e, (this.f158d.hashCode() + AbstractC0087a.m234g(this.f157c, AbstractC0087a.m234g(this.f156b, this.f155a.hashCode() * 31, 31), 31)) * 31, 31)) * 31;
        String str = this.f161g;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f162h;
        int hashCode3 = (this.f163i.hashCode() + ((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.f164j;
        int hashCode4 = (this.f167m.hashCode() + ((this.f166l.hashCode() + ((this.f165k.hashCode() + ((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31)) * 31)) * 31;
        String str4 = this.f168n;
        int hashCode5 = (Integer.hashCode(this.f169o) + ((hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31;
        String str5 = this.f170p;
        int hashCode6 = (this.f172r.hashCode() + ((this.f171q.hashCode() + ((hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31)) * 31)) * 31;
        String str6 = this.f173s;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f174t;
        int hashCode8 = (Boolean.hashCode(this.f175u) + ((hashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31)) * 31;
        String str8 = this.f176v;
        int hashCode9 = (hashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        C0059p c0059p = this.f177w;
        int hashCode10 = (hashCode9 + (c0059p == null ? 0 : c0059p.hashCode())) * 31;
        C0059p c0059p2 = this.f178x;
        int hashCode11 = (this.f150F.hashCode() + ((Long.hashCode(this.f149E) + ((Long.hashCode(this.f148D) + ((Integer.hashCode(this.f147C) + ((Integer.hashCode(this.f146B) + ((Integer.hashCode(this.f145A) + ((Integer.hashCode(this.f180z) + ((Integer.hashCode(this.f179y) + ((hashCode10 + (c0059p2 == null ? 0 : c0059p2.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str9 = this.f151G;
        int hashCode12 = (this.f152H.hashCode() + ((hashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31)) * 31;
        String str10 = this.f153I;
        return Boolean.hashCode(this.f154J) + ((hashCode12 + (str10 != null ? str10.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Context(taskId=" + this.f155a + ", originalGoal=" + this.f156b + ", normalizedGoal=" + this.f157c + ", taskScope=" + this.f158d + ", origin=" + this.f159e + ", actionGeneration=" + this.f160f + ", currentApp=" + this.f161g + ", targetApp=" + this.f162h + ", plan=" + this.f163i + ", currentStep=" + this.f164j + ", completedSteps=" + this.f165k + ", pendingSteps=" + this.f166l + ", steps=" + this.f167m + ", currentStepId=" + this.f168n + ", recoveryCount=" + this.f169o + ", finalVerificationResult=" + this.f170p + ", processedItemIds=" + this.f171q + ", processedItemSignatures=" + this.f172r + ", lastAction=" + this.f173s + ", lastActionResult=" + this.f174t + ", lastActionVerified=" + this.f175u + ", lastObservation=" + this.f176v + ", currentScreenSignature=" + this.f177w + ", previousScreenSignature=" + this.f178x + ", retryCount=" + this.f179y + ", actionRetryCount=" + this.f180z + ", scrollCount=" + this.f145A + ", noProgressCount=" + this.f146B + ", consecutiveFailureCount=" + this.f147C + ", startTime=" + this.f148D + ", lastProgressTime=" + this.f149E + ", status=" + this.f150F + ", failureReason=" + this.f151G + ", completionEvidence=" + this.f152H + ", completionEvidenceDetail=" + this.f153I + ", cancellationRequested=" + this.f154J + ")";
    }
}
