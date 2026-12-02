.class public final Lcom/jarvis/assistant/data/model/SetupPayload;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final generationConfig:Lcom/jarvis/assistant/data/model/GenerationConfigPayload;
    .annotation runtime Lq1/b;
        value = "generationConfig"
    .end annotation
.end field

.field private final inputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;
    .annotation runtime Lq1/b;
        value = "inputAudioTranscription"
    .end annotation
.end field

.field private final model:Ljava/lang/String;
    .annotation runtime Lq1/b;
        value = "model"
    .end annotation
.end field

.field private final outputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;
    .annotation runtime Lq1/b;
        value = "outputAudioTranscription"
    .end annotation
.end field

.field private final systemInstruction:Lcom/jarvis/assistant/data/model/ContentPayload;
    .annotation runtime Lq1/b;
        value = "systemInstruction"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/jarvis/assistant/data/model/GenerationConfigPayload;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/ContentPayload;)V
    .locals 1

    const-string v0, "model"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "generationConfig"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "inputAudioTranscription"

    invoke-static {v0, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "outputAudioTranscription"

    invoke-static {v0, p4}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->model:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->generationConfig:Lcom/jarvis/assistant/data/model/GenerationConfigPayload;

    .line 4
    iput-object p3, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->inputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    .line 5
    iput-object p4, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->outputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    .line 6
    iput-object p5, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->systemInstruction:Lcom/jarvis/assistant/data/model/ContentPayload;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/jarvis/assistant/data/model/GenerationConfigPayload;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/ContentPayload;ILkotlin/jvm/internal/e;)V
    .locals 8

    and-int/lit8 p7, p6, 0x4

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p7, :cond_0

    .line 7
    new-instance p3, Lcom/jarvis/assistant/data/model/EmptyConfig;

    invoke-direct {p3, v1, v0, v1}, Lcom/jarvis/assistant/data/model/EmptyConfig;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/e;)V

    :cond_0
    move-object v5, p3

    and-int/lit8 p3, p6, 0x8

    if-eqz p3, :cond_1

    .line 8
    new-instance p4, Lcom/jarvis/assistant/data/model/EmptyConfig;

    invoke-direct {p4, v1, v0, v1}, Lcom/jarvis/assistant/data/model/EmptyConfig;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/e;)V

    :cond_1
    move-object v6, p4

    and-int/lit8 p3, p6, 0x10

    if-eqz p3, :cond_2

    move-object v7, v1

    goto :goto_0

    :cond_2
    move-object v7, p5

    :goto_0
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    .line 9
    invoke-direct/range {v2 .. v7}, Lcom/jarvis/assistant/data/model/SetupPayload;-><init>(Ljava/lang/String;Lcom/jarvis/assistant/data/model/GenerationConfigPayload;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/ContentPayload;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/jarvis/assistant/data/model/SetupPayload;Ljava/lang/String;Lcom/jarvis/assistant/data/model/GenerationConfigPayload;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/ContentPayload;ILjava/lang/Object;)Lcom/jarvis/assistant/data/model/SetupPayload;
    .locals 3

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    iget-object p1, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->model:Ljava/lang/String;

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    iget-object p2, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->generationConfig:Lcom/jarvis/assistant/data/model/GenerationConfigPayload;

    :cond_1
    move-object p7, p2

    and-int/lit8 p2, p6, 0x4

    if-eqz p2, :cond_2

    iget-object p3, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->inputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    :cond_2
    move-object v0, p3

    and-int/lit8 p2, p6, 0x8

    if-eqz p2, :cond_3

    iget-object p4, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->outputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    :cond_3
    move-object v1, p4

    and-int/lit8 p2, p6, 0x10

    if-eqz p2, :cond_4

    iget-object p5, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->systemInstruction:Lcom/jarvis/assistant/data/model/ContentPayload;

    :cond_4
    move-object v2, p5

    move-object p2, p0

    move-object p3, p1

    move-object p4, p7

    move-object p5, v0

    move-object p6, v1

    move-object p7, v2

    invoke-virtual/range {p2 .. p7}, Lcom/jarvis/assistant/data/model/SetupPayload;->copy(Ljava/lang/String;Lcom/jarvis/assistant/data/model/GenerationConfigPayload;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/ContentPayload;)Lcom/jarvis/assistant/data/model/SetupPayload;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->model:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Lcom/jarvis/assistant/data/model/GenerationConfigPayload;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->generationConfig:Lcom/jarvis/assistant/data/model/GenerationConfigPayload;

    return-object v0
.end method

.method public final component3()Lcom/jarvis/assistant/data/model/EmptyConfig;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->inputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    return-object v0
.end method

.method public final component4()Lcom/jarvis/assistant/data/model/EmptyConfig;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->outputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    return-object v0
.end method

.method public final component5()Lcom/jarvis/assistant/data/model/ContentPayload;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->systemInstruction:Lcom/jarvis/assistant/data/model/ContentPayload;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Lcom/jarvis/assistant/data/model/GenerationConfigPayload;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/ContentPayload;)Lcom/jarvis/assistant/data/model/SetupPayload;
    .locals 7

    const-string v0, "model"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "generationConfig"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "inputAudioTranscription"

    invoke-static {v0, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "outputAudioTranscription"

    invoke-static {v0, p4}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/jarvis/assistant/data/model/SetupPayload;

    move-object v1, v0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v1 .. v6}, Lcom/jarvis/assistant/data/model/SetupPayload;-><init>(Ljava/lang/String;Lcom/jarvis/assistant/data/model/GenerationConfigPayload;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/EmptyConfig;Lcom/jarvis/assistant/data/model/ContentPayload;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/jarvis/assistant/data/model/SetupPayload;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/jarvis/assistant/data/model/SetupPayload;

    iget-object v1, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->model:Ljava/lang/String;

    iget-object v3, p1, Lcom/jarvis/assistant/data/model/SetupPayload;->model:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->generationConfig:Lcom/jarvis/assistant/data/model/GenerationConfigPayload;

    iget-object v3, p1, Lcom/jarvis/assistant/data/model/SetupPayload;->generationConfig:Lcom/jarvis/assistant/data/model/GenerationConfigPayload;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->inputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    iget-object v3, p1, Lcom/jarvis/assistant/data/model/SetupPayload;->inputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->outputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    iget-object v3, p1, Lcom/jarvis/assistant/data/model/SetupPayload;->outputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->systemInstruction:Lcom/jarvis/assistant/data/model/ContentPayload;

    iget-object p1, p1, Lcom/jarvis/assistant/data/model/SetupPayload;->systemInstruction:Lcom/jarvis/assistant/data/model/ContentPayload;

    invoke-static {v1, p1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final getGenerationConfig()Lcom/jarvis/assistant/data/model/GenerationConfigPayload;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->generationConfig:Lcom/jarvis/assistant/data/model/GenerationConfigPayload;

    return-object v0
.end method

.method public final getInputAudioTranscription()Lcom/jarvis/assistant/data/model/EmptyConfig;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->inputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    return-object v0
.end method

.method public final getModel()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->model:Ljava/lang/String;

    return-object v0
.end method

.method public final getOutputAudioTranscription()Lcom/jarvis/assistant/data/model/EmptyConfig;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->outputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    return-object v0
.end method

.method public final getSystemInstruction()Lcom/jarvis/assistant/data/model/ContentPayload;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->systemInstruction:Lcom/jarvis/assistant/data/model/ContentPayload;

    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->model:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->generationConfig:Lcom/jarvis/assistant/data/model/GenerationConfigPayload;

    invoke-virtual {v1}, Lcom/jarvis/assistant/data/model/GenerationConfigPayload;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->inputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    invoke-virtual {v0}, Lcom/jarvis/assistant/data/model/EmptyConfig;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->outputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    invoke-virtual {v1}, Lcom/jarvis/assistant/data/model/EmptyConfig;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->systemInstruction:Lcom/jarvis/assistant/data/model/ContentPayload;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/jarvis/assistant/data/model/ContentPayload;->hashCode()I

    move-result v0

    :goto_0
    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->model:Ljava/lang/String;

    iget-object v1, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->generationConfig:Lcom/jarvis/assistant/data/model/GenerationConfigPayload;

    iget-object v2, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->inputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    iget-object v3, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->outputAudioTranscription:Lcom/jarvis/assistant/data/model/EmptyConfig;

    iget-object v4, p0, Lcom/jarvis/assistant/data/model/SetupPayload;->systemInstruction:Lcom/jarvis/assistant/data/model/ContentPayload;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "SetupPayload(model="

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", generationConfig="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", inputAudioTranscription="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", outputAudioTranscription="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", systemInstruction="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
