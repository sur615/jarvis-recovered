package p061Q1;

import com.jarvis.assistant.data.model.ConversationState;

/* renamed from: Q1.s */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0671s {

    /* renamed from: a */
    public static final /* synthetic */ int[] f2260a;

    static {
        int[] iArr = new int[ConversationState.values().length];
        try {
            iArr[ConversationState.LISTENING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ConversationState.SPEAKING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ConversationState.THINKING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ConversationState.IDLE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f2260a = iArr;
    }
}
