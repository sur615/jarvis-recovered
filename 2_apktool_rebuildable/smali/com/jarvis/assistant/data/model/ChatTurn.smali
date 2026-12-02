.class public final Lcom/jarvis/assistant/data/model/ChatTurn;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final id:Ljava/lang/String;

.field private final jarvisResponse:Ljava/lang/String;

.field private final timestamp:J

.field private final userTranscript:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 1

    const-string v0, "id"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "userTranscript"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "jarvisResponse"

    invoke-static {v0, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->id:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->userTranscript:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->jarvisResponse:Ljava/lang/String;

    .line 5
    iput-wide p4, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->timestamp:J

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILkotlin/jvm/internal/e;)V
    .locals 6

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    .line 6
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_0
    move-object v1, p1

    and-int/lit8 p1, p6, 0x8

    if-eqz p1, :cond_1

    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p4

    :cond_1
    move-wide v4, p4

    move-object v0, p0

    move-object v2, p2

    move-object v3, p3

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/jarvis/assistant/data/model/ChatTurn;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/jarvis/assistant/data/model/ChatTurn;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Lcom/jarvis/assistant/data/model/ChatTurn;
    .locals 3

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    iget-object p1, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->id:Ljava/lang/String;

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    iget-object p2, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->userTranscript:Ljava/lang/String;

    :cond_1
    move-object p7, p2

    and-int/lit8 p2, p6, 0x4

    if-eqz p2, :cond_2

    iget-object p3, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->jarvisResponse:Ljava/lang/String;

    :cond_2
    move-object v0, p3

    and-int/lit8 p2, p6, 0x8

    if-eqz p2, :cond_3

    iget-wide p4, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->timestamp:J

    :cond_3
    move-wide v1, p4

    move-object p2, p0

    move-object p3, p1

    move-object p4, p7

    move-object p5, v0

    move-wide p6, v1

    invoke-virtual/range {p2 .. p7}, Lcom/jarvis/assistant/data/model/ChatTurn;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/jarvis/assistant/data/model/ChatTurn;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->userTranscript:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->jarvisResponse:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()J
    .locals 2

    iget-wide v0, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->timestamp:J

    return-wide v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/jarvis/assistant/data/model/ChatTurn;
    .locals 7

    const-string v0, "id"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "userTranscript"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "jarvisResponse"

    invoke-static {v0, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/jarvis/assistant/data/model/ChatTurn;

    move-object v1, v0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-wide v5, p4

    invoke-direct/range {v1 .. v6}, Lcom/jarvis/assistant/data/model/ChatTurn;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/jarvis/assistant/data/model/ChatTurn;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/jarvis/assistant/data/model/ChatTurn;

    iget-object v1, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->id:Ljava/lang/String;

    iget-object v3, p1, Lcom/jarvis/assistant/data/model/ChatTurn;->id:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->userTranscript:Ljava/lang/String;

    iget-object v3, p1, Lcom/jarvis/assistant/data/model/ChatTurn;->userTranscript:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->jarvisResponse:Ljava/lang/String;

    iget-object v3, p1, Lcom/jarvis/assistant/data/model/ChatTurn;->jarvisResponse:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-wide v3, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->timestamp:J

    iget-wide v5, p1, Lcom/jarvis/assistant/data/model/ChatTurn;->timestamp:J

    cmp-long p1, v3, v5

    if-eqz p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final getFormattedTime()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v1, "HH:mm:ss"

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v1, Ljava/util/Date;

    iget-wide v2, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->timestamp:J

    invoke-direct {v1, v2, v3}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "format(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0
.end method

.method public final getId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final getJarvisResponse()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->jarvisResponse:Ljava/lang/String;

    return-object v0
.end method

.method public final getTimestamp()J
    .locals 2

    iget-wide v0, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->timestamp:J

    return-wide v0
.end method

.method public final getUserTranscript()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->userTranscript:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->id:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->userTranscript:Ljava/lang/String;

    invoke-static {v2, v0, v1}, LC1/a;->g(Ljava/lang/String;II)I

    move-result v0

    iget-object v2, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->jarvisResponse:Ljava/lang/String;

    invoke-static {v2, v0, v1}, LC1/a;->g(Ljava/lang/String;II)I

    move-result v0

    iget-wide v1, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->timestamp:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->id:Ljava/lang/String;

    iget-object v1, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->userTranscript:Ljava/lang/String;

    iget-object v2, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->jarvisResponse:Ljava/lang/String;

    iget-wide v3, p0, Lcom/jarvis/assistant/data/model/ChatTurn;->timestamp:J

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "ChatTurn(id="

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", userTranscript="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", jarvisResponse="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", timestamp="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
