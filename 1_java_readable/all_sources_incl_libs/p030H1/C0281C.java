package p030H1;

import android.speech.tts.UtteranceProgressListener;
import android.util.Log;
import com.jarvis.assistant.background.JarvisConversationService;
import p164t.AbstractC2059a;

/* renamed from: H1.C */
/* loaded from: classes.dex */
public final class C0281C extends UtteranceProgressListener {

    /* renamed from: a */
    public final /* synthetic */ JarvisConversationService f1010a;

    public C0281C(JarvisConversationService jarvisConversationService) {
        this.f1010a = jarvisConversationService;
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onDone(String str) {
        Log.d("JarvisService", "TTS onDone: " + str);
        JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
        this.f1010a.getClass();
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str) {
        AbstractC2059a.m4319c("TTS onError: ", str, "JarvisService");
        JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
        this.f1010a.getClass();
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onStart(String str) {
        Log.d("JarvisService", "TTS onStart: " + str);
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str, int i) {
        Log.e("JarvisService", "TTS onError: " + str + " code: " + i);
        JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
        this.f1010a.getClass();
    }
}
