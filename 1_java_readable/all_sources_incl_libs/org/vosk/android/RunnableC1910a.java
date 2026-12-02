package org.vosk.android;

import java.io.IOException;
import org.vosk.Model;
import org.vosk.android.SpeechService;
import org.vosk.android.SpeechStreamService;
import org.vosk.android.StorageService;

/* renamed from: org.vosk.android.a */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1910a implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f6539b;

    /* renamed from: c */
    public final /* synthetic */ Object f6540c;

    /* renamed from: d */
    public final /* synthetic */ Object f6541d;

    public /* synthetic */ RunnableC1910a(Object obj, int i, Object obj2) {
        this.f6539b = i;
        this.f6541d = obj;
        this.f6540c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6539b) {
            case 0:
                ((SpeechService.RecognizerThread) this.f6541d).lambda$run$0((IOException) this.f6540c);
                break;
            case 1:
                ((SpeechStreamService.RecognizerThread) this.f6541d).lambda$run$2((IOException) this.f6540c);
                break;
            case 2:
                ((StorageService.Callback) this.f6541d).onComplete((Model) this.f6540c);
                break;
            default:
                ((StorageService.Callback) this.f6541d).onComplete((IOException) this.f6540c);
                break;
        }
    }
}
