.class public final Lcom/jarvis/assistant/data/model/RealtimeAudioInput;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final audio:Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;
    .annotation runtime Lq1/b;
        value = "audio"
    .end annotation
.end field

.field private final audioStreamEnd:Ljava/lang/Boolean;
    .annotation runtime Lq1/b;
        value = "audioStreamEnd"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;-><init>(Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;Ljava/lang/Boolean;ILkotlin/jvm/internal/e;)V

    return-void
.end method

.method public constructor <init>(Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;Ljava/lang/Boolean;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audio:Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;

    .line 4
    iput-object p2, p0, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audioStreamEnd:Ljava/lang/Boolean;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;Ljava/lang/Boolean;ILkotlin/jvm/internal/e;)V
    .locals 1

    and-int/lit8 p4, p3, 0x1

    const/4 v0, 0x0

    if-eqz p4, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    move-object p2, v0

    .line 5
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;-><init>(Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;Ljava/lang/Boolean;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/jarvis/assistant/data/model/RealtimeAudioInput;Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;Ljava/lang/Boolean;ILjava/lang/Object;)Lcom/jarvis/assistant/data/model/RealtimeAudioInput;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    iget-object p1, p0, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audio:Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget-object p2, p0, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audioStreamEnd:Ljava/lang/Boolean;

    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->copy(Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;Ljava/lang/Boolean;)Lcom/jarvis/assistant/data/model/RealtimeAudioInput;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audio:Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;

    return-object v0
.end method

.method public final component2()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audioStreamEnd:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final copy(Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;Ljava/lang/Boolean;)Lcom/jarvis/assistant/data/model/RealtimeAudioInput;
    .locals 1

    new-instance v0, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;

    invoke-direct {v0, p1, p2}, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;-><init>(Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;Ljava/lang/Boolean;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;

    iget-object v1, p0, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audio:Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;

    iget-object v3, p1, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audio:Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audioStreamEnd:Ljava/lang/Boolean;

    iget-object p1, p1, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audioStreamEnd:Ljava/lang/Boolean;

    invoke-static {v1, p1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final getAudio()Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audio:Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;

    return-object v0
.end method

.method public final getAudioStreamEnd()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audioStreamEnd:Ljava/lang/Boolean;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audio:Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;->hashCode()I

    move-result v0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audioStreamEnd:Ljava/lang/Boolean;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_1
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audio:Lcom/jarvis/assistant/data/model/RealtimeAudioPayload;

    iget-object v1, p0, Lcom/jarvis/assistant/data/model/RealtimeAudioInput;->audioStreamEnd:Ljava/lang/Boolean;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "RealtimeAudioInput(audio="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", audioStreamEnd="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
