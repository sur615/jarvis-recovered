package p189z1;

import android.media.AudioRecord;
import android.os.Process;
import android.util.Log;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AbstractC1547i;
import p030H1.C0294a;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1382f;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p164t.AbstractC2059a;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;
import p170u1.AbstractC2197a;

/* renamed from: z1.b */
/* loaded from: classes.dex */
public final class C2399b extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public byte[] f8101b;

    /* renamed from: c */
    public AudioRecord f8102c;

    /* renamed from: d */
    public int f8103d;

    /* renamed from: e */
    public int f8104e;

    /* renamed from: f */
    public /* synthetic */ Object f8105f;

    /* renamed from: g */
    public final /* synthetic */ AudioRecord f8106g;

    /* renamed from: h */
    public final /* synthetic */ C2400c f8107h;

    /* renamed from: i */
    public final /* synthetic */ int f8108i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2399b(AudioRecord audioRecord, C2400c c2400c, int i, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f8106g = audioRecord;
        this.f8107h = c2400c;
        this.f8108i = i;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C2399b c2399b = new C2399b(this.f8106g, this.f8107h, this.f8108i, interfaceC1170d);
        c2399b.f8105f = obj;
        return c2399b;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C2399b) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:68|(2:97|98)|70|71|(4:73|74|75|76)(5:83|84|85|86|(1:88)(2:89|90))|11|12|(0)|111|112) */
    /* JADX WARN: Can't wrap try/catch for region: R(5:83|84|85|86|(1:88)(2:89|90)) */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0214, code lost:
    
        r6 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0155, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x010b, code lost:
    
        if (r0 >= 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010d, code lost:
    
        r5 = r17 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x010f, code lost:
    
        android.util.Log.w("AudioRecorder", "AudioRecord read error code: " + r0 + " (error count: " + r5 + ")");
        r25.f8105f = r7;
        r25.f8101b = r15;
        r25.f8102c = r14;
        r25.f8103d = r5;
        r25.f8104e = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0140, code lost:
    
        if (p167t2.AbstractC2168v.m4504g(40, r25) != r2) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0142, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01f7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01d7, code lost:
    
        r24 = r7;
        r7 = r0;
        r0 = r14;
        r14 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01d6, code lost:
    
        r6 = 4;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010b A[EDGE_INSN: B:48:0x010b->B:49:0x010b BREAK  A[LOOP:0: B:18:0x00b5->B:32:0x0102], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ba A[Catch: Exception -> 0x01d5, TRY_LEAVE, TryCatch #8 {Exception -> 0x01d5, blocks: (B:71:0x01a1, B:73:0x01ba, B:83:0x01de), top: B:70:0x01a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0213 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01de A[Catch: Exception -> 0x01d5, TRY_ENTER, TRY_LEAVE, TryCatch #8 {Exception -> 0x01d5, blocks: (B:71:0x01a1, B:73:0x01ba, B:83:0x01de), top: B:70:0x01a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0159 -> B:17:0x00b5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x01c8 -> B:11:0x01cc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0211 -> B:9:0x002d). Please report as a decompilation issue!!! */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC2164t interfaceC2164t;
        byte[] bArr;
        AudioRecord audioRecord;
        InterfaceC2164t interfaceC2164t2;
        byte[] bArr2;
        Exception exc;
        char c3;
        AudioRecord audioRecord2;
        char c4;
        AudioRecord audioRecord3;
        byte[] bArr3;
        InterfaceC2164t interfaceC2164t3;
        int i;
        int i3;
        Exception e;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i4 = this.f8104e;
        C2400c c2400c = this.f8107h;
        int i5 = 1;
        int i6 = 0;
        AtomicBoolean atomicBoolean = c2400c.f8115g;
        if (i4 == 0) {
            AbstractC0730a.m1569P(obj);
            interfaceC2164t = (InterfaceC2164t) this.f8105f;
            try {
                Process.setThreadPriority(-19);
            } catch (Exception unused) {
            }
            bArr = new byte[640];
            audioRecord = this.f8106g;
            if (AbstractC2168v.m4512o(interfaceC2164t)) {
            }
            return C0914j.f3069a;
        }
        if (i4 == 1) {
            int i7 = this.f8103d;
            audioRecord = this.f8102c;
            bArr3 = this.f8101b;
            InterfaceC2164t interfaceC2164t4 = (InterfaceC2164t) this.f8105f;
            try {
                AbstractC0730a.m1569P(obj);
                i = i7;
                interfaceC2164t3 = interfaceC2164t4;
            } catch (Exception e3) {
                e = e3;
                i = i7;
                interfaceC2164t3 = interfaceC2164t4;
            }
            if (i > 10 && atomicBoolean.get()) {
                Log.e("AudioRecorder", "Consecutive AudioRecord read errors exceeded limit. Attempting auto-recovery...");
                interfaceC2164t = interfaceC2164t3;
                bArr = bArr3;
                if (AbstractC2168v.m4512o(interfaceC2164t)) {
                }
                c3 = 4;
                i5 = 1;
                i6 = 0;
                if (AbstractC2168v.m4512o(interfaceC2164t)) {
                }
                return C0914j.f3069a;
            }
            i3 = i;
            i6 = 0;
            while (AbstractC2168v.m4512o(interfaceC2164t3)) {
            }
            interfaceC2164t = interfaceC2164t3;
            bArr = bArr3;
            if (AbstractC2168v.m4512o(interfaceC2164t)) {
            }
            c3 = 4;
            i5 = 1;
            i6 = 0;
            if (AbstractC2168v.m4512o(interfaceC2164t)) {
            }
            return C0914j.f3069a;
        }
        if (i4 == 2) {
            int i8 = this.f8103d;
            audioRecord = this.f8102c;
            bArr3 = this.f8101b;
            interfaceC2164t3 = (InterfaceC2164t) this.f8105f;
            AbstractC0730a.m1569P(obj);
            i3 = i8;
            i6 = 0;
            while (AbstractC2168v.m4512o(interfaceC2164t3)) {
            }
            interfaceC2164t = interfaceC2164t3;
            bArr = bArr3;
            if (AbstractC2168v.m4512o(interfaceC2164t)) {
            }
            c3 = 4;
            i5 = 1;
            i6 = 0;
            if (AbstractC2168v.m4512o(interfaceC2164t)) {
            }
            return C0914j.f3069a;
        }
        if (i4 == 3) {
            AudioRecord audioRecord4 = this.f8102c;
            byte[] bArr4 = this.f8101b;
            interfaceC2164t2 = (InterfaceC2164t) this.f8105f;
            AbstractC0730a.m1569P(obj);
            c4 = 3;
            bArr = bArr4;
            audioRecord = audioRecord4;
            if (audioRecord != null) {
            }
            audioRecord3 = new AudioRecord(7, 16000, 16, 2, this.f8108i);
            if (audioRecord3.getState() != i5) {
            }
            i6 = 0;
            if (AbstractC2168v.m4512o(interfaceC2164t)) {
            }
            return C0914j.f3069a;
        }
        if (i4 == 4) {
            audioRecord = this.f8102c;
            byte[] bArr5 = this.f8101b;
            InterfaceC2164t interfaceC2164t5 = (InterfaceC2164t) this.f8105f;
            try {
                AbstractC0730a.m1569P(obj);
                bArr = bArr5;
                interfaceC2164t = interfaceC2164t5;
            } catch (Exception e4) {
                exc = e4;
                c3 = 4;
                audioRecord2 = audioRecord;
                bArr2 = bArr5;
                interfaceC2164t2 = interfaceC2164t5;
                AbstractC2059a.m4319c("AudioRecord auto-recovery failed: ", exc.getMessage(), "AudioRecorder");
                this.f8105f = interfaceC2164t2;
                this.f8101b = bArr2;
                this.f8102c = audioRecord2;
                this.f8104e = 5;
                if (AbstractC2168v.m4504g(1000L, this) == enumC1187a) {
                }
                bArr = bArr2;
                audioRecord = audioRecord2;
                interfaceC2164t = interfaceC2164t2;
                i5 = 1;
                i6 = 0;
                if (AbstractC2168v.m4512o(interfaceC2164t)) {
                }
                return C0914j.f3069a;
            }
            i6 = 0;
            if (AbstractC2168v.m4512o(interfaceC2164t)) {
            }
            return C0914j.f3069a;
        }
        if (i4 != 5) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        audioRecord2 = this.f8102c;
        bArr2 = this.f8101b;
        interfaceC2164t2 = (InterfaceC2164t) this.f8105f;
        AbstractC0730a.m1569P(obj);
        c3 = 4;
        bArr = bArr2;
        audioRecord = audioRecord2;
        interfaceC2164t = interfaceC2164t2;
        i5 = 1;
        i6 = 0;
        if (AbstractC2168v.m4512o(interfaceC2164t) || !atomicBoolean.get()) {
            return C0914j.f3069a;
        }
        bArr3 = bArr;
        i3 = i6;
        interfaceC2164t3 = interfaceC2164t;
        while (AbstractC2168v.m4512o(interfaceC2164t3) && atomicBoolean.get() && audioRecord != null) {
            try {
            } catch (Exception e5) {
                e = e5;
                i = i3;
            }
            int read = audioRecord.read(bArr3, i6, bArr3.length);
            if (read <= 0) {
                break;
            }
            try {
            } catch (Exception e6) {
                e = e6;
                i = 0;
            }
            C2398a m4576a = AbstractC2197a.m4576a(read, bArr3);
            boolean z2 = c2400c.f8116h.get();
            C0294a c0294a = c2400c.f8109a;
            if (z2) {
                c0294a.invoke(new byte[i6], new Float(0.0f), new C2398a(31, 0.0f));
            } else {
                try {
                } catch (Exception e7) {
                    e = e7;
                    i = i6;
                }
                byte[] copyOf = Arrays.copyOf(bArr3, read);
                AbstractC1547i.m3504d("copyOf(...)", copyOf);
                c0294a.invoke(copyOf, new Float(m4576a.f8096a), m4576a);
            }
            i6 = 0;
            i3 = 0;
            AbstractC2059a.m4320d("Exception during AudioRecord read loop: ", e.getMessage(), "AudioRecorder", e);
            this.f8105f = interfaceC2164t3;
            this.f8101b = bArr3;
            this.f8102c = audioRecord;
            this.f8103d = i;
            this.f8104e = 2;
            if (AbstractC2168v.m4504g(50L, this) == enumC1187a) {
                return enumC1187a;
            }
            i3 = i;
            i6 = 0;
            while (AbstractC2168v.m4512o(interfaceC2164t3)) {
                int read2 = audioRecord.read(bArr3, i6, bArr3.length);
                if (read2 <= 0) {
                }
                AbstractC2059a.m4320d("Exception during AudioRecord read loop: ", e.getMessage(), "AudioRecorder", e);
                this.f8105f = interfaceC2164t3;
                this.f8101b = bArr3;
                this.f8102c = audioRecord;
                this.f8103d = i;
                this.f8104e = 2;
                if (AbstractC2168v.m4504g(50L, this) == enumC1187a) {
                }
                i3 = i;
                i6 = 0;
                while (AbstractC2168v.m4512o(interfaceC2164t3)) {
                }
            }
        }
        interfaceC2164t = interfaceC2164t3;
        bArr = bArr3;
        if (AbstractC2168v.m4512o(interfaceC2164t) || !atomicBoolean.get()) {
            c3 = 4;
            i5 = 1;
            i6 = 0;
            if (AbstractC2168v.m4512o(interfaceC2164t)) {
            }
            return C0914j.f3069a;
        }
        this.f8105f = interfaceC2164t;
        this.f8101b = bArr;
        this.f8102c = audioRecord;
        c4 = 3;
        this.f8104e = 3;
        if (AbstractC2168v.m4504g(400L, this) == enumC1187a) {
            return enumC1187a;
        }
        interfaceC2164t2 = interfaceC2164t;
        if (audioRecord != null) {
            audioRecord.release();
        }
        audioRecord3 = new AudioRecord(7, 16000, 16, 2, this.f8108i);
        if (audioRecord3.getState() != i5) {
            audioRecord3.startRecording();
            try {
            } catch (Exception e8) {
                bArr2 = bArr;
                exc = e8;
                audioRecord2 = audioRecord3;
                c3 = 4;
                AbstractC2059a.m4319c("AudioRecord auto-recovery failed: ", exc.getMessage(), "AudioRecorder");
                this.f8105f = interfaceC2164t2;
                this.f8101b = bArr2;
                this.f8102c = audioRecord2;
                this.f8104e = 5;
                if (AbstractC2168v.m4504g(1000L, this) == enumC1187a) {
                    return enumC1187a;
                }
                bArr = bArr2;
                audioRecord = audioRecord2;
                interfaceC2164t = interfaceC2164t2;
                i5 = 1;
                i6 = 0;
                if (AbstractC2168v.m4512o(interfaceC2164t)) {
                }
                return C0914j.f3069a;
            }
            c2400c.f8110b = audioRecord3;
            AbstractC1382f.m3302b(Log.i("AudioRecorder", "AudioRecord successfully auto-recovered and restarted!"));
            audioRecord = audioRecord3;
            interfaceC2164t = interfaceC2164t2;
        } else {
            audioRecord3.release();
            this.f8105f = interfaceC2164t2;
            this.f8101b = bArr;
            this.f8102c = audioRecord;
            c3 = 4;
            this.f8104e = 4;
            if (AbstractC2168v.m4504g(1000L, this) == enumC1187a) {
                return enumC1187a;
            }
            interfaceC2164t = interfaceC2164t2;
        }
        i6 = 0;
        if (AbstractC2168v.m4512o(interfaceC2164t)) {
        }
        return C0914j.f3069a;
    }
}
