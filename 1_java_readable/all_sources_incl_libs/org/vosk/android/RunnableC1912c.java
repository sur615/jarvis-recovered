package org.vosk.android;

import org.vosk.android.SpeechService;
import org.vosk.android.SpeechStreamService;

/* renamed from: org.vosk.android.c */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1912c implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f6545b;

    /* renamed from: c */
    public final /* synthetic */ Thread f6546c;

    public /* synthetic */ RunnableC1912c(Thread thread, int i) {
        this.f6545b = i;
        this.f6546c = thread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6545b) {
            case 0:
                ((SpeechService.RecognizerThread) this.f6546c).lambda$run$3();
                break;
            default:
                ((SpeechStreamService.RecognizerThread) this.f6546c).lambda$run$3();
                break;
        }
    }
}
