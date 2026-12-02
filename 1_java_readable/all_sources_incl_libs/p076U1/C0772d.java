package p076U1;

import android.widget.Toast;
import com.google.android.material.button.MaterialButton;
import com.jarvis.assistant.R;
import com.jarvis.assistant.p104ui.voice.VoiceEnrollmentActivity;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC1547i;
import org.json.JSONArray;
import p010C1.AbstractC0087a;
import p038J1.C0373b;
import p043L1.C0432c;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

/* renamed from: U1.d */
/* loaded from: classes.dex */
public final class C0772d extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public final /* synthetic */ VoiceEnrollmentActivity f2560b;

    /* renamed from: c */
    public final /* synthetic */ float[] f2561c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0772d(VoiceEnrollmentActivity voiceEnrollmentActivity, float[] fArr, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2560b = voiceEnrollmentActivity;
        this.f2561c = fArr;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0772d(this.f2560b, this.f2561c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        C0772d c0772d = (C0772d) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2);
        C0914j c0914j = C0914j.f3069a;
        c0772d.invokeSuspend(c0914j);
        return c0914j;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        VoiceEnrollmentActivity voiceEnrollmentActivity = this.f2560b;
        C0432c c0432c = voiceEnrollmentActivity.f4776B;
        float[] fArr = null;
        if (c0432c == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        ((MaterialButton) c0432c.f1542j).setEnabled(true);
        C0432c c0432c2 = voiceEnrollmentActivity.f4776B;
        if (c0432c2 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        ((MaterialButton) c0432c2.f1542j).setBackgroundColor(voiceEnrollmentActivity.getColor(R.color.primary_cyan));
        float[] fArr2 = this.f2561c;
        if (fArr2 == null || fArr2.length == 0) {
            C0432c c0432c3 = voiceEnrollmentActivity.f4776B;
            if (c0432c3 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0432c3.f1537e.setText("Could not detect clear speech. Please speak louder and retry.");
            C0432c c0432c4 = voiceEnrollmentActivity.f4776B;
            if (c0432c4 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((MaterialButton) c0432c4.f1542j).setText(AbstractC0087a.m237j(voiceEnrollmentActivity.f4780F + 1, "RETRY SAMPLE "));
        } else {
            ArrayList arrayList = voiceEnrollmentActivity.f4779E;
            arrayList.add(fArr2);
            int i = voiceEnrollmentActivity.f4780F + 1;
            voiceEnrollmentActivity.f4780F = i;
            if (i >= voiceEnrollmentActivity.f4778D.size()) {
                AbstractC1547i.m3505e("vectors", arrayList);
                if (!arrayList.isEmpty()) {
                    int length = ((float[]) arrayList.get(0)).length;
                    fArr = new float[length];
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        float[] fArr3 = (float[]) it.next();
                        if (fArr3.length == length) {
                            for (int i3 = 0; i3 < length; i3++) {
                                fArr[i3] = fArr[i3] + fArr3[i3];
                            }
                        }
                    }
                    float size = arrayList.size();
                    for (int i4 = 0; i4 < length; i4++) {
                        fArr[i4] = fArr[i4] / size;
                    }
                    double d3 = 0.0d;
                    for (int i5 = 0; i5 < length; i5++) {
                        double d4 = fArr[i5];
                        d3 += d4 * d4;
                    }
                    float sqrt = (float) Math.sqrt(d3);
                    if (sqrt > 0.0f) {
                        for (int i6 = 0; i6 < length; i6++) {
                            fArr[i6] = fArr[i6] / sqrt;
                        }
                    }
                }
                if (fArr != null) {
                    C0373b m3154v = voiceEnrollmentActivity.m3154v();
                    m3154v.getClass();
                    AbstractC1547i.m3505e("sampleVectors", arrayList);
                    JSONArray jSONArray = new JSONArray();
                    for (float f3 : fArr) {
                        jSONArray.put(f3);
                    }
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        float[] fArr4 = (float[]) it2.next();
                        JSONArray jSONArray3 = new JSONArray();
                        for (float f4 : fArr4) {
                            jSONArray3.put(f4);
                        }
                        jSONArray2.put(jSONArray3);
                    }
                    m3154v.f1314a.edit().putString("key_owner_voice_profile", jSONArray.toString()).putString("key_owner_voice_samples", jSONArray2.toString()).putInt("key_owner_voice_sample_count", arrayList.size()).putBoolean("key_owner_voice_enabled", true).apply();
                    voiceEnrollmentActivity.m3154v().f1314a.edit().putBoolean("key_owner_voice_enabled", true).apply();
                    Toast.makeText(voiceEnrollmentActivity, "Voice profile trained successfully!", 1).show();
                    voiceEnrollmentActivity.m3155w();
                } else {
                    Toast.makeText(voiceEnrollmentActivity, "Failed to average voice vectors. Please retry.", 0).show();
                }
            } else {
                Toast.makeText(voiceEnrollmentActivity, "Sample " + voiceEnrollmentActivity.f4780F + " saved! Say next phrase.", 0).show();
                voiceEnrollmentActivity.m3157y();
            }
        }
        return C0914j.f3069a;
    }
}
