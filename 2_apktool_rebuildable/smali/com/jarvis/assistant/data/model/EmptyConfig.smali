.class public final Lcom/jarvis/assistant/data/model/EmptyConfig;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final unused:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/jarvis/assistant/data/model/EmptyConfig;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/e;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/jarvis/assistant/data/model/EmptyConfig;->unused:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ILkotlin/jvm/internal/e;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 3
    :cond_0
    invoke-direct {p0, p1}, Lcom/jarvis/assistant/data/model/EmptyConfig;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/jarvis/assistant/data/model/EmptyConfig;Ljava/lang/String;ILjava/lang/Object;)Lcom/jarvis/assistant/data/model/EmptyConfig;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    iget-object p1, p0, Lcom/jarvis/assistant/data/model/EmptyConfig;->unused:Ljava/lang/String;

    :cond_0
    invoke-virtual {p0, p1}, Lcom/jarvis/assistant/data/model/EmptyConfig;->copy(Ljava/lang/String;)Lcom/jarvis/assistant/data/model/EmptyConfig;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/EmptyConfig;->unused:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;)Lcom/jarvis/assistant/data/model/EmptyConfig;
    .locals 1

    new-instance v0, Lcom/jarvis/assistant/data/model/EmptyConfig;

    invoke-direct {v0, p1}, Lcom/jarvis/assistant/data/model/EmptyConfig;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/jarvis/assistant/data/model/EmptyConfig;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/jarvis/assistant/data/model/EmptyConfig;

    iget-object v1, p0, Lcom/jarvis/assistant/data/model/EmptyConfig;->unused:Ljava/lang/String;

    iget-object p1, p1, Lcom/jarvis/assistant/data/model/EmptyConfig;->unused:Ljava/lang/String;

    invoke-static {v1, p1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final getUnused()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/EmptyConfig;->unused:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/EmptyConfig;->unused:Ljava/lang/String;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    :goto_0
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/EmptyConfig;->unused:Ljava/lang/String;

    const-string v1, "EmptyConfig(unused="

    const-string v2, ")"

    invoke-static {v1, v0, v2}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
