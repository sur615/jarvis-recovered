.class public final Lcom/jarvis/assistant/data/model/ServerContentPayload;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final interrupted:Z
    .annotation runtime Lq1/b;
        value = "interrupted"
    .end annotation
.end field

.field private final modelTurn:Lcom/jarvis/assistant/data/model/ModelTurnPayload;
    .annotation runtime Lq1/b;
        value = "modelTurn"
    .end annotation
.end field

.field private final turnComplete:Z
    .annotation runtime Lq1/b;
        value = "turnComplete"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/jarvis/assistant/data/model/ServerContentPayload;-><init>(Lcom/jarvis/assistant/data/model/ModelTurnPayload;ZZILkotlin/jvm/internal/e;)V

    return-void
.end method

.method public constructor <init>(Lcom/jarvis/assistant/data/model/ModelTurnPayload;ZZ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->modelTurn:Lcom/jarvis/assistant/data/model/ModelTurnPayload;

    .line 4
    iput-boolean p2, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->turnComplete:Z

    .line 5
    iput-boolean p3, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->interrupted:Z

    return-void
.end method

.method public synthetic constructor <init>(Lcom/jarvis/assistant/data/model/ModelTurnPayload;ZZILkotlin/jvm/internal/e;)V
    .locals 1

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x0

    if-eqz p5, :cond_1

    move p2, v0

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    move p3, v0

    .line 6
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/jarvis/assistant/data/model/ServerContentPayload;-><init>(Lcom/jarvis/assistant/data/model/ModelTurnPayload;ZZ)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/jarvis/assistant/data/model/ServerContentPayload;Lcom/jarvis/assistant/data/model/ModelTurnPayload;ZZILjava/lang/Object;)Lcom/jarvis/assistant/data/model/ServerContentPayload;
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    iget-object p1, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->modelTurn:Lcom/jarvis/assistant/data/model/ModelTurnPayload;

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    iget-boolean p2, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->turnComplete:Z

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    iget-boolean p3, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->interrupted:Z

    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/jarvis/assistant/data/model/ServerContentPayload;->copy(Lcom/jarvis/assistant/data/model/ModelTurnPayload;ZZ)Lcom/jarvis/assistant/data/model/ServerContentPayload;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/jarvis/assistant/data/model/ModelTurnPayload;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->modelTurn:Lcom/jarvis/assistant/data/model/ModelTurnPayload;

    return-object v0
.end method

.method public final component2()Z
    .locals 1

    iget-boolean v0, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->turnComplete:Z

    return v0
.end method

.method public final component3()Z
    .locals 1

    iget-boolean v0, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->interrupted:Z

    return v0
.end method

.method public final copy(Lcom/jarvis/assistant/data/model/ModelTurnPayload;ZZ)Lcom/jarvis/assistant/data/model/ServerContentPayload;
    .locals 1

    new-instance v0, Lcom/jarvis/assistant/data/model/ServerContentPayload;

    invoke-direct {v0, p1, p2, p3}, Lcom/jarvis/assistant/data/model/ServerContentPayload;-><init>(Lcom/jarvis/assistant/data/model/ModelTurnPayload;ZZ)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/jarvis/assistant/data/model/ServerContentPayload;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/jarvis/assistant/data/model/ServerContentPayload;

    iget-object v1, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->modelTurn:Lcom/jarvis/assistant/data/model/ModelTurnPayload;

    iget-object v3, p1, Lcom/jarvis/assistant/data/model/ServerContentPayload;->modelTurn:Lcom/jarvis/assistant/data/model/ModelTurnPayload;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-boolean v1, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->turnComplete:Z

    iget-boolean v3, p1, Lcom/jarvis/assistant/data/model/ServerContentPayload;->turnComplete:Z

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-boolean v1, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->interrupted:Z

    iget-boolean p1, p1, Lcom/jarvis/assistant/data/model/ServerContentPayload;->interrupted:Z

    if-eq v1, p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getInterrupted()Z
    .locals 1

    iget-boolean v0, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->interrupted:Z

    return v0
.end method

.method public final getModelTurn()Lcom/jarvis/assistant/data/model/ModelTurnPayload;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->modelTurn:Lcom/jarvis/assistant/data/model/ModelTurnPayload;

    return-object v0
.end method

.method public final getTurnComplete()Z
    .locals 1

    iget-boolean v0, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->turnComplete:Z

    return v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->modelTurn:Lcom/jarvis/assistant/data/model/ModelTurnPayload;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/jarvis/assistant/data/model/ModelTurnPayload;->hashCode()I

    move-result v0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->turnComplete:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-boolean v0, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->interrupted:Z

    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->modelTurn:Lcom/jarvis/assistant/data/model/ModelTurnPayload;

    iget-boolean v1, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->turnComplete:Z

    iget-boolean v2, p0, Lcom/jarvis/assistant/data/model/ServerContentPayload;->interrupted:Z

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "ServerContentPayload(modelTurn="

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", turnComplete="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ", interrupted="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
