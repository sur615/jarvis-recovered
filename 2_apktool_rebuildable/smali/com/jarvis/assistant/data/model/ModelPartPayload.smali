.class public final Lcom/jarvis/assistant/data/model/ModelPartPayload;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final inlineData:Lcom/jarvis/assistant/data/model/InlineAudioPayload;
    .annotation runtime Lq1/b;
        value = "inlineData"
    .end annotation
.end field

.field private final text:Ljava/lang/String;
    .annotation runtime Lq1/b;
        value = "text"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, Lcom/jarvis/assistant/data/model/ModelPartPayload;-><init>(Ljava/lang/String;Lcom/jarvis/assistant/data/model/InlineAudioPayload;ILkotlin/jvm/internal/e;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/jarvis/assistant/data/model/InlineAudioPayload;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/jarvis/assistant/data/model/ModelPartPayload;->text:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/jarvis/assistant/data/model/ModelPartPayload;->inlineData:Lcom/jarvis/assistant/data/model/InlineAudioPayload;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/jarvis/assistant/data/model/InlineAudioPayload;ILkotlin/jvm/internal/e;)V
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
    invoke-direct {p0, p1, p2}, Lcom/jarvis/assistant/data/model/ModelPartPayload;-><init>(Ljava/lang/String;Lcom/jarvis/assistant/data/model/InlineAudioPayload;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/jarvis/assistant/data/model/ModelPartPayload;Ljava/lang/String;Lcom/jarvis/assistant/data/model/InlineAudioPayload;ILjava/lang/Object;)Lcom/jarvis/assistant/data/model/ModelPartPayload;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    iget-object p1, p0, Lcom/jarvis/assistant/data/model/ModelPartPayload;->text:Ljava/lang/String;

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget-object p2, p0, Lcom/jarvis/assistant/data/model/ModelPartPayload;->inlineData:Lcom/jarvis/assistant/data/model/InlineAudioPayload;

    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/jarvis/assistant/data/model/ModelPartPayload;->copy(Ljava/lang/String;Lcom/jarvis/assistant/data/model/InlineAudioPayload;)Lcom/jarvis/assistant/data/model/ModelPartPayload;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ModelPartPayload;->text:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Lcom/jarvis/assistant/data/model/InlineAudioPayload;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ModelPartPayload;->inlineData:Lcom/jarvis/assistant/data/model/InlineAudioPayload;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Lcom/jarvis/assistant/data/model/InlineAudioPayload;)Lcom/jarvis/assistant/data/model/ModelPartPayload;
    .locals 1

    new-instance v0, Lcom/jarvis/assistant/data/model/ModelPartPayload;

    invoke-direct {v0, p1, p2}, Lcom/jarvis/assistant/data/model/ModelPartPayload;-><init>(Ljava/lang/String;Lcom/jarvis/assistant/data/model/InlineAudioPayload;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/jarvis/assistant/data/model/ModelPartPayload;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/jarvis/assistant/data/model/ModelPartPayload;

    iget-object v1, p0, Lcom/jarvis/assistant/data/model/ModelPartPayload;->text:Ljava/lang/String;

    iget-object v3, p1, Lcom/jarvis/assistant/data/model/ModelPartPayload;->text:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/jarvis/assistant/data/model/ModelPartPayload;->inlineData:Lcom/jarvis/assistant/data/model/InlineAudioPayload;

    iget-object p1, p1, Lcom/jarvis/assistant/data/model/ModelPartPayload;->inlineData:Lcom/jarvis/assistant/data/model/InlineAudioPayload;

    invoke-static {v1, p1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final getInlineData()Lcom/jarvis/assistant/data/model/InlineAudioPayload;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ModelPartPayload;->inlineData:Lcom/jarvis/assistant/data/model/InlineAudioPayload;

    return-object v0
.end method

.method public final getText()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ModelPartPayload;->text:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ModelPartPayload;->text:Ljava/lang/String;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/jarvis/assistant/data/model/ModelPartPayload;->inlineData:Lcom/jarvis/assistant/data/model/InlineAudioPayload;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Lcom/jarvis/assistant/data/model/InlineAudioPayload;->hashCode()I

    move-result v1

    :goto_1
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ModelPartPayload;->text:Ljava/lang/String;

    iget-object v1, p0, Lcom/jarvis/assistant/data/model/ModelPartPayload;->inlineData:Lcom/jarvis/assistant/data/model/InlineAudioPayload;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "ModelPartPayload(text="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", inlineData="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
