package p076U1;

import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import com.jarvis.assistant.R;
import com.jarvis.assistant.p104ui.voice.VoiceEnrollmentActivity;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC1547i;
import p043L1.C0432c;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p189z1.C2405h;

/* renamed from: U1.f */
/* loaded from: classes.dex */
public final class C0774f extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public final /* synthetic */ VoiceEnrollmentActivity f2565b;

    /* renamed from: c */
    public final /* synthetic */ C2405h f2566c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0774f(VoiceEnrollmentActivity voiceEnrollmentActivity, C2405h c2405h, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2565b = voiceEnrollmentActivity;
        this.f2566c = c2405h;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0774f(this.f2565b, this.f2566c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        C0774f c0774f = (C0774f) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2);
        C0914j c0914j = C0914j.f3069a;
        c0774f.invokeSuspend(c0914j);
        return c0914j;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        VoiceEnrollmentActivity voiceEnrollmentActivity = this.f2565b;
        C0432c c0432c = voiceEnrollmentActivity.f4776B;
        if (c0432c == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        ((MaterialButton) c0432c.f1543k).setEnabled(true);
        C0432c c0432c2 = voiceEnrollmentActivity.f4776B;
        if (c0432c2 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        c0432c2.f1534b.setVisibility(0);
        C2405h c2405h = this.f2566c;
        if (c2405h.f8128a) {
            C0432c c0432c3 = voiceEnrollmentActivity.f4776B;
            if (c0432c3 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((TextView) c0432c3.f1553u).setText("VERIFIED: OWNER (" + c2405h.f8130c + "% MATCH)");
            C0432c c0432c4 = voiceEnrollmentActivity.f4776B;
            if (c0432c4 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((TextView) c0432c4.f1553u).setTextColor(voiceEnrollmentActivity.getColor(R.color.status_green));
            C0432c c0432c5 = voiceEnrollmentActivity.f4776B;
            if (c0432c5 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((TextView) c0432c5.f1552t).setText("Voice matched! Jarvis will accept commands. (Distance: " + String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{new Float(c2405h.f8129b)}, 1)) + ", Threshold: " + c2405h.f8131d + ")");
        } else {
            C0432c c0432c6 = voiceEnrollmentActivity.f4776B;
            if (c0432c6 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((TextView) c0432c6.f1553u).setText("REJECTED: UNKNOWN VOICE (" + c2405h.f8130c + "% MATCH)");
            C0432c c0432c7 = voiceEnrollmentActivity.f4776B;
            if (c0432c7 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((TextView) c0432c7.f1553u).setTextColor(voiceEnrollmentActivity.getColor(R.color.status_red));
            C0432c c0432c8 = voiceEnrollmentActivity.f4776B;
            if (c0432c8 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((TextView) c0432c8.f1552t).setText("Non-owner voice detected! Jarvis will ignore. (Distance: " + String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{new Float(c2405h.f8129b)}, 1)) + ", Threshold: " + c2405h.f8131d + ")");
        }
        return C0914j.f3069a;
    }
}
