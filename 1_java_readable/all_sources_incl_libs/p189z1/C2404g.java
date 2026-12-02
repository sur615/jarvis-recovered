package p189z1;

import android.content.SharedPreferences;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC1547i;
import org.json.JSONArray;
import org.json.JSONObject;
import org.vosk.Model;
import org.vosk.Recognizer;
import org.vosk.SpeakerModel;
import p038J1.C0373b;
import p088Y1.AbstractC0928h;
import p088Y1.C0938r;
import p092a.AbstractC0979a;
import p163s2.AbstractC2049j;
import p178w2.C2269v;

/* renamed from: z1.g */
/* loaded from: classes.dex */
public final class C2404g {

    /* renamed from: a */
    public static final C2404g f8127a = new C2404g();

    /* renamed from: a */
    public static float m4967a(float[] fArr, float[] fArr2) {
        AbstractC1547i.m3505e("v2", fArr2);
        if (fArr.length == 0 || fArr2.length == 0 || fArr.length != fArr2.length) {
            return 1.0f;
        }
        int length = fArr.length;
        double d3 = 0.0d;
        double d4 = 0.0d;
        double d5 = 0.0d;
        for (int i = 0; i < length; i++) {
            double d6 = fArr[i];
            double d7 = fArr2[i];
            d4 += d6 * d7;
            d3 += d6 * d6;
            d5 += d7 * d7;
        }
        if (d3 <= 0.0d || d5 <= 0.0d) {
            return 1.0f;
        }
        return AbstractC0979a.m2049l((float) (1.0d - AbstractC0979a.m2048k(d4 / (Math.sqrt(d5) * Math.sqrt(d3)), -1.0d)), 0.0f, 2.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0036 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2405h m4968d(float[] fArr, C0373b c0373b) {
        float[] fArr2;
        String string;
        float m785h;
        float f3;
        AbstractC1547i.m3505e("prefs", c0373b);
        SharedPreferences sharedPreferences = c0373b.f1314a;
        String string2 = sharedPreferences.getString("key_owner_voice_profile", null);
        if (string2 != null) {
            try {
                JSONArray jSONArray = new JSONArray(string2);
                int length = jSONArray.length();
                fArr2 = new float[length];
                for (int i = 0; i < length; i++) {
                    fArr2[i] = (float) jSONArray.getDouble(i);
                }
            } catch (Exception unused) {
            }
            string = sharedPreferences.getString("key_owner_voice_samples", null);
            C0938r c0938r = C0938r.f3124b;
            if (string != null) {
                try {
                    JSONArray jSONArray2 = new JSONArray(string);
                    ArrayList arrayList = new ArrayList();
                    int length2 = jSONArray2.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        JSONArray jSONArray3 = jSONArray2.getJSONArray(i3);
                        int length3 = jSONArray3.length();
                        float[] fArr3 = new float[length3];
                        for (int i4 = 0; i4 < length3; i4++) {
                            fArr3[i4] = (float) jSONArray3.getDouble(i4);
                        }
                        if (length3 != 0) {
                            arrayList.add(fArr3);
                        }
                    }
                    c0938r = arrayList;
                } catch (Exception unused2) {
                }
            }
            m785h = c0373b.m785h();
            if ((fArr2 != null || fArr2.length == 0) && c0938r.isEmpty()) {
                return new C2405h(true, 0.0f, 100, m785h, true);
            }
            float f4 = 2.0f;
            if (fArr2 != null && fArr2.length != 0) {
                float m4967a = m4967a(fArr, fArr2);
                if (m4967a < 2.0f) {
                    f4 = m4967a;
                }
            }
            Iterator it = c0938r.iterator();
            loop0: while (true) {
                f3 = f4;
                while (it.hasNext()) {
                    f4 = m4967a(fArr, (float[]) it.next());
                    if (f4 < f3) {
                        break;
                    }
                }
            }
            return new C2405h(f3 <= m785h, f3, AbstractC0979a.m2050m((int) ((1.0f - (f3 / 1.35f)) * 100.0f), 0, 100), m785h, true);
        }
        fArr2 = null;
        string = sharedPreferences.getString("key_owner_voice_samples", null);
        C0938r c0938r2 = C0938r.f3124b;
        if (string != null) {
        }
        m785h = c0373b.m785h();
        if (fArr2 != null) {
        }
        return new C2405h(true, 0.0f, 100, m785h, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00cb, code lost:
    
        if (r0 == null) goto L46;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized float[] m4969b(byte[] bArr) {
        Recognizer recognizer;
        int i;
        String finalResult;
        C2269v c2269v = AbstractC2407j.f8134a;
        Model model = AbstractC2407j.f8137d;
        SpeakerModel speakerModel = AbstractC2407j.f8138e;
        float[] fArr = null;
        if (model != null && speakerModel != null) {
            if (bArr.length < 3200) {
                Log.w("OwnerVoiceManager", "Audio buffer too short for speaker extraction (" + bArr.length + " bytes)");
                return null;
            }
            try {
                recognizer = new Recognizer(model, 16000.0f, speakerModel);
                int i3 = 0;
                while (i3 < bArr.length) {
                    try {
                        int min = Math.min(4096, bArr.length - i3);
                        int i4 = i3 + min;
                        recognizer.acceptWaveForm(AbstractC0928h.m1902X(i3, i4, bArr), min);
                        i3 = i4;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            Log.e("OwnerVoiceManager", "Error extracting speaker vector from PCM: " + th.getMessage(), th);
                        } catch (Throwable th2) {
                            if (recognizer != null) {
                                try {
                                    recognizer.close();
                                } catch (Exception unused) {
                                }
                            }
                            throw th2;
                        }
                    }
                }
                recognizer.acceptWaveForm(new byte[12800], 12800);
                finalResult = recognizer.getFinalResult();
            } catch (Throwable th3) {
                th = th3;
                recognizer = null;
            }
            if (finalResult != null && !AbstractC2049j.m4286Q0(finalResult)) {
                JSONObject jSONObject = new JSONObject(finalResult);
                if (jSONObject.has("spk")) {
                    JSONArray jSONArray = jSONObject.getJSONArray("spk");
                    int length = jSONArray.length();
                    float[] fArr2 = new float[length];
                    for (i = 0; i < length; i++) {
                        fArr2[i] = (float) jSONArray.getDouble(i);
                    }
                    if (length != 0) {
                        fArr = fArr2;
                    }
                } else {
                    Log.d("OwnerVoiceManager", "No 'spk' field found in Vosk final result: " + finalResult);
                }
                try {
                    recognizer.close();
                } catch (Exception unused2) {
                }
                return fArr;
            }
            try {
                recognizer.close();
            } catch (Exception unused3) {
            }
            return null;
        }
        Log.w("OwnerVoiceManager", "Cannot extract speaker vector: Vosk model or speaker model is not ready");
        return null;
    }

    /* renamed from: c */
    public final C2405h m4970c(byte[] bArr, C0373b c0373b) {
        AbstractC1547i.m3505e("prefs", c0373b);
        if (!c0373b.m793p() || !c0373b.m792o()) {
            return new C2405h(true, 0.0f, 100, c0373b.m785h(), true);
        }
        float[] m4969b = m4969b(bArr);
        if (m4969b != null) {
            return m4968d(m4969b, c0373b);
        }
        Log.w("OwnerVoiceManager", "Could not extract speaker vector from audio; insufficient voiced frames");
        return new C2405h(false, 1.0f, 0, c0373b.m785h(), false);
    }
}
