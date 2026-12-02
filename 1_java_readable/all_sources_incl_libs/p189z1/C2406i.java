package p189z1;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.File;
import kotlin.jvm.internal.AbstractC1547i;
import org.vosk.Model;
import org.vosk.SpeakerModel;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p126i2.AbstractC1497i;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p178w2.C2269v;

/* renamed from: z1.i */
/* loaded from: classes.dex */
public final class C2406i extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public final /* synthetic */ Context f8133b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2406i(Context context, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f8133b = context;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C2406i(this.f8133b, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        C2406i c2406i = (C2406i) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2);
        C0914j c0914j = C0914j.f3069a;
        c2406i.invokeSuspend(c0914j);
        return c0914j;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(3:2|3|4)|(10:9|10|11|12|(5:17|18|19|20|21)|25|18|19|20|21)|29|10|11|12|(6:14|17|18|19|20|21)|25|18|19|20|21) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ce, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0112, code lost:
    
        android.util.Log.e("VoskModelManager", "Failed to load Vosk SpeakerModel: " + r2.getMessage(), r2);
     */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        File file;
        File file2;
        File file3;
        File file4;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        try {
            file = new File(this.f8133b.getFilesDir(), "vosk-model");
            file2 = new File(file, "am/final.mdl");
        } catch (Throwable th) {
            AbstractC2407j.f8139f.set(false);
            Log.e("VoskModelManager", "FATAL: Failed to load Vosk model: " + th.getMessage(), th);
        }
        if (file2.exists() && file2.length() != 0) {
            Log.i("VoskModelManager", "Vosk model already unpacked at: " + file.getAbsolutePath());
            Model model = new Model(file.getAbsolutePath());
            C2269v c2269v = AbstractC2407j.f8134a;
            AbstractC2407j.f8137d = model;
            C2269v c2269v2 = AbstractC2407j.f8134a;
            Boolean bool = Boolean.TRUE;
            c2269v2.m4751g(bool);
            Log.i("VoskModelManager", "Vosk Model ready in memory!");
            file3 = new File(this.f8133b.getFilesDir(), "vosk-spk-model");
            file4 = new File(file3, "final.ext.raw");
            if (file4.exists() && file4.length() != 0) {
                Log.i("VoskModelManager", "Vosk Speaker model already unpacked at: " + file3.getAbsolutePath());
                AbstractC2407j.f8138e = new SpeakerModel(file3.getAbsolutePath());
                AbstractC2407j.f8136c.m4751g(bool);
                Log.i("VoskModelManager", "Vosk SpeakerModel ready in memory!");
                AbstractC2407j.f8139f.set(false);
                return C0914j.f3069a;
            }
            Log.i("VoskModelManager", "Unpacking Vosk Speaker model to: " + file3.getAbsolutePath());
            AbstractC1497i.m3465e0(file3);
            file3.mkdirs();
            AssetManager assets = this.f8133b.getAssets();
            AbstractC1547i.m3504d("getAssets(...)", assets);
            AbstractC2407j.m4971a(assets, "model-spk", file3);
            Log.i("VoskModelManager", "Vosk Speaker model unpacked successfully.");
            AbstractC2407j.f8138e = new SpeakerModel(file3.getAbsolutePath());
            AbstractC2407j.f8136c.m4751g(bool);
            Log.i("VoskModelManager", "Vosk SpeakerModel ready in memory!");
            AbstractC2407j.f8139f.set(false);
            return C0914j.f3069a;
        }
        Log.i("VoskModelManager", "Unpacking Vosk model to internal storage: " + file.getAbsolutePath());
        AbstractC1497i.m3465e0(file);
        file.mkdirs();
        C2269v c2269v3 = AbstractC2407j.f8134a;
        AssetManager assets2 = this.f8133b.getAssets();
        AbstractC1547i.m3504d("getAssets(...)", assets2);
        AbstractC2407j.m4971a(assets2, "model-en-us", file);
        Log.i("VoskModelManager", "Vosk model unpacked successfully.");
        Model model2 = new Model(file.getAbsolutePath());
        C2269v c2269v4 = AbstractC2407j.f8134a;
        AbstractC2407j.f8137d = model2;
        C2269v c2269v22 = AbstractC2407j.f8134a;
        Boolean bool2 = Boolean.TRUE;
        c2269v22.m4751g(bool2);
        Log.i("VoskModelManager", "Vosk Model ready in memory!");
        file3 = new File(this.f8133b.getFilesDir(), "vosk-spk-model");
        file4 = new File(file3, "final.ext.raw");
        if (file4.exists()) {
            Log.i("VoskModelManager", "Vosk Speaker model already unpacked at: " + file3.getAbsolutePath());
            AbstractC2407j.f8138e = new SpeakerModel(file3.getAbsolutePath());
            AbstractC2407j.f8136c.m4751g(bool2);
            Log.i("VoskModelManager", "Vosk SpeakerModel ready in memory!");
            AbstractC2407j.f8139f.set(false);
            return C0914j.f3069a;
        }
        Log.i("VoskModelManager", "Unpacking Vosk Speaker model to: " + file3.getAbsolutePath());
        AbstractC1497i.m3465e0(file3);
        file3.mkdirs();
        AssetManager assets3 = this.f8133b.getAssets();
        AbstractC1547i.m3504d("getAssets(...)", assets3);
        AbstractC2407j.m4971a(assets3, "model-spk", file3);
        Log.i("VoskModelManager", "Vosk Speaker model unpacked successfully.");
        AbstractC2407j.f8138e = new SpeakerModel(file3.getAbsolutePath());
        AbstractC2407j.f8136c.m4751g(bool2);
        Log.i("VoskModelManager", "Vosk SpeakerModel ready in memory!");
        AbstractC2407j.f8139f.set(false);
        return C0914j.f3069a;
    }
}
