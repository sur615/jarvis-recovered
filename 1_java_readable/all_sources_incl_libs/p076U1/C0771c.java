package p076U1;

import android.media.AudioRecord;
import com.jarvis.assistant.p104ui.voice.VoiceEnrollmentActivity;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1528l;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: U1.c */
/* loaded from: classes.dex */
public final class C0771c extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public /* synthetic */ Object f2557b;

    /* renamed from: c */
    public final /* synthetic */ VoiceEnrollmentActivity f2558c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC1528l f2559d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0771c(VoiceEnrollmentActivity voiceEnrollmentActivity, InterfaceC1528l interfaceC1528l, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2558c = voiceEnrollmentActivity;
        this.f2559d = interfaceC1528l;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C0771c c0771c = new C0771c(this.f2558c, this.f2559d, interfaceC1170d);
        c0771c.f2557b = obj;
        return c0771c;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0771c) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
    
        if (r11 != null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0075, code lost:
    
        r11.release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0087, code lost:
    
        if (r11 == null) goto L31;
     */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        AudioRecord audioRecord;
        C0914j c0914j = C0914j.f3069a;
        VoiceEnrollmentActivity voiceEnrollmentActivity = this.f2558c;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        InterfaceC2164t interfaceC2164t = (InterfaceC2164t) this.f2557b;
        try {
            try {
                try {
                    AudioRecord audioRecord2 = new AudioRecord(7, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2) * 2, 32000));
                    if (audioRecord2.getState() != 1) {
                        audioRecord2.release();
                        return c0914j;
                    }
                    audioRecord2.startRecording();
                    voiceEnrollmentActivity.f4784J = audioRecord2;
                    byte[] bArr = new byte[640];
                    while (AbstractC2168v.m4512o(interfaceC2164t)) {
                        int read = audioRecord2.read(bArr, 0, 640);
                        if (read > 0) {
                            InterfaceC1528l interfaceC1528l = this.f2559d;
                            byte[] copyOf = Arrays.copyOf(bArr, read);
                            AbstractC1547i.m3504d("copyOf(...)", copyOf);
                            interfaceC1528l.invoke(copyOf);
                        }
                    }
                    AudioRecord audioRecord3 = voiceEnrollmentActivity.f4784J;
                    if (audioRecord3 != null) {
                        audioRecord3.stop();
                    }
                    audioRecord = voiceEnrollmentActivity.f4784J;
                } finally {
                    try {
                        AudioRecord audioRecord4 = voiceEnrollmentActivity.f4784J;
                        if (audioRecord4 != null) {
                            audioRecord4.stop();
                        }
                        AudioRecord audioRecord5 = voiceEnrollmentActivity.f4784J;
                        if (audioRecord5 != null) {
                            audioRecord5.release();
                        }
                    } catch (Exception unused) {
                    }
                    voiceEnrollmentActivity.f4784J = null;
                }
            } catch (Exception e) {
                e.printStackTrace();
                AudioRecord audioRecord6 = voiceEnrollmentActivity.f4784J;
                if (audioRecord6 != null) {
                    audioRecord6.stop();
                }
                audioRecord = voiceEnrollmentActivity.f4784J;
            }
        } catch (Exception unused2) {
        }
        voiceEnrollmentActivity.f4784J = null;
        return c0914j;
    }
}
