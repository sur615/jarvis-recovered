.class public final Lcom/jarvis/assistant/data/model/SpeechConfigPayload;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final voiceConfig:Lcom/jarvis/assistant/data/model/VoiceConfigPayload;
    .annotation runtime Lq1/b;
        value = "voiceConfig"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/data/model/VoiceConfigPayload;)V
    .locals 1

    const-string v0, "voiceConfig"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/jarvis/assistant/data/model/SpeechConfigPayload;->voiceConfig:Lcom/jarvis/assistant/data/model/VoiceConfigPayload;

    return-void
.end method

.method public static synthetic copy$default(Lcom/jarvis/assistant/data/model/SpeechConfigPayload;Lcom/jarvis/assistant/data/model/VoiceConfigPayload;ILjava/lang/Object;)Lcom/jarvis/assistant/data/model/SpeechConfigPayload;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    iget-object p1, p0, Lcom/jarvis/assistant/data/model/SpeechConfigPayload;->voiceConfig:Lcom/jarvis/assistant/data/model/VoiceConfigPayload;

    :cond_0
    invoke-virtual {p0, p1}, Lcom/jarvis/assistant/data/model/SpeechConfigPayload;->copy(Lcom/jarvis/assistant/data/model/VoiceConfigPayload;)Lcom/jarvis/assistant/data/model/SpeechConfigPayload;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/jarvis/assistant/data/model/VoiceConfigPayload;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SpeechConfigPayload;->voiceConfig:Lcom/jarvis/assistant/data/model/VoiceConfigPayload;

    return-object v0
.end method

.method public final copy(Lcom/jarvis/assistant/data/model/VoiceConfigPayload;)Lcom/jarvis/assistant/data/model/SpeechConfigPayload;
    .locals 1

    const-string v0, "voiceConfig"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/jarvis/assistant/data/model/SpeechConfigPayload;

    invoke-direct {v0, p1}, Lcom/jarvis/assistant/data/model/SpeechConfigPayload;-><init>(Lcom/jarvis/assistant/data/model/VoiceConfigPayload;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/jarvis/assistant/data/model/SpeechConfigPayload;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/jarvis/assistant/data/model/SpeechConfigPayload;

    iget-object v1, p0, Lcom/jarvis/assistant/data/model/SpeechConfigPayload;->voiceConfig:Lcom/jarvis/assistant/data/model/VoiceConfigPayload;

    iget-object p1, p1, Lcom/jarvis/assistant/data/model/SpeechConfigPayload;->voiceConfig:Lcom/jarvis/assistant/data/model/VoiceConfigPayload;

    invoke-static {v1, p1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final getVoiceConfig()Lcom/jarvis/assistant/data/model/VoiceConfigPayload;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SpeechConfigPayload;->voiceConfig:Lcom/jarvis/assistant/data/model/VoiceConfigPayload;

    return-object v0
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SpeechConfigPayload;->voiceConfig:Lcom/jarvis/assistant/data/model/VoiceConfigPayload;

    invoke-virtual {v0}, Lcom/jarvis/assistant/data/model/VoiceConfigPayload;->hashCode()I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SpeechConfigPayload;->voiceConfig:Lcom/jarvis/assistant/data/model/VoiceConfigPayload;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "SpeechConfigPayload(voiceConfig="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
