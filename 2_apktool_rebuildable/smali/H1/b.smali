.class public final synthetic LH1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/speech/tts/TextToSpeech$OnInitListener;


# instance fields
.field public final synthetic a:Lcom/jarvis/assistant/background/JarvisConversationService;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/background/JarvisConversationService;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH1/b;->a:Lcom/jarvis/assistant/background/JarvisConversationService;

    return-void
.end method


# virtual methods
.method public final onInit(I)V
    .locals 2

    if-nez p1, :cond_1

    iget-object p1, p0, LH1/b;->a:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->o0:Landroid/speech/tts/TextToSpeech;

    if-eqz v0, :cond_0

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Landroid/speech/tts/TextToSpeech;->setLanguage(Ljava/util/Locale;)I

    :cond_0
    iget-object v0, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->o0:Landroid/speech/tts/TextToSpeech;

    if-eqz v0, :cond_2

    new-instance v1, LH1/C;

    invoke-direct {v1, p1}, LH1/C;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;)V

    invoke-virtual {v0, v1}, Landroid/speech/tts/TextToSpeech;->setOnUtteranceProgressListener(Landroid/speech/tts/UtteranceProgressListener;)I

    goto :goto_0

    :cond_1
    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    :cond_2
    :goto_0
    return-void
.end method
