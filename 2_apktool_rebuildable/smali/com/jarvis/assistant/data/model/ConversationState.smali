.class public final enum Lcom/jarvis/assistant/data/model/ConversationState;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/jarvis/assistant/data/model/ConversationState;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Le2/a;

.field private static final synthetic $VALUES:[Lcom/jarvis/assistant/data/model/ConversationState;

.field public static final enum IDLE:Lcom/jarvis/assistant/data/model/ConversationState;

.field public static final enum LISTENING:Lcom/jarvis/assistant/data/model/ConversationState;

.field public static final enum SPEAKING:Lcom/jarvis/assistant/data/model/ConversationState;

.field public static final enum THINKING:Lcom/jarvis/assistant/data/model/ConversationState;


# instance fields
.field private final displayName:Ljava/lang/String;

.field private final orbKey:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[Lcom/jarvis/assistant/data/model/ConversationState;
    .locals 4

    sget-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->IDLE:Lcom/jarvis/assistant/data/model/ConversationState;

    sget-object v1, Lcom/jarvis/assistant/data/model/ConversationState;->LISTENING:Lcom/jarvis/assistant/data/model/ConversationState;

    sget-object v2, Lcom/jarvis/assistant/data/model/ConversationState;->THINKING:Lcom/jarvis/assistant/data/model/ConversationState;

    sget-object v3, Lcom/jarvis/assistant/data/model/ConversationState;->SPEAKING:Lcom/jarvis/assistant/data/model/ConversationState;

    filled-new-array {v0, v1, v2, v3}, [Lcom/jarvis/assistant/data/model/ConversationState;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/jarvis/assistant/data/model/ConversationState;

    const-string v1, "idle"

    const-string v2, "IDLE"

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3, v2, v1}, Lcom/jarvis/assistant/data/model/ConversationState;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->IDLE:Lcom/jarvis/assistant/data/model/ConversationState;

    new-instance v0, Lcom/jarvis/assistant/data/model/ConversationState;

    const-string v1, "listening"

    const-string v2, "LISTENING"

    const/4 v3, 0x1

    invoke-direct {v0, v2, v3, v2, v1}, Lcom/jarvis/assistant/data/model/ConversationState;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->LISTENING:Lcom/jarvis/assistant/data/model/ConversationState;

    new-instance v0, Lcom/jarvis/assistant/data/model/ConversationState;

    const-string v1, "thinking"

    const-string v2, "THINKING"

    const/4 v3, 0x2

    invoke-direct {v0, v2, v3, v2, v1}, Lcom/jarvis/assistant/data/model/ConversationState;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->THINKING:Lcom/jarvis/assistant/data/model/ConversationState;

    new-instance v0, Lcom/jarvis/assistant/data/model/ConversationState;

    const-string v1, "speaking"

    const-string v2, "SPEAKING"

    const/4 v3, 0x3

    invoke-direct {v0, v2, v3, v2, v1}, Lcom/jarvis/assistant/data/model/ConversationState;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->SPEAKING:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-static {}, Lcom/jarvis/assistant/data/model/ConversationState;->$values()[Lcom/jarvis/assistant/data/model/ConversationState;

    move-result-object v0

    sput-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->$VALUES:[Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-static {v0}, LK2/l;->Y([Ljava/lang/Enum;)Le2/b;

    move-result-object v0

    sput-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->$ENTRIES:Le2/a;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lcom/jarvis/assistant/data/model/ConversationState;->displayName:Ljava/lang/String;

    iput-object p4, p0, Lcom/jarvis/assistant/data/model/ConversationState;->orbKey:Ljava/lang/String;

    return-void
.end method

.method public static getEntries()Le2/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Le2/a;"
        }
    .end annotation

    sget-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->$ENTRIES:Le2/a;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/jarvis/assistant/data/model/ConversationState;
    .locals 1

    const-class v0, Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/jarvis/assistant/data/model/ConversationState;

    return-object p0
.end method

.method public static values()[Lcom/jarvis/assistant/data/model/ConversationState;
    .locals 1

    sget-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->$VALUES:[Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/jarvis/assistant/data/model/ConversationState;

    return-object v0
.end method


# virtual methods
.method public final getDisplayName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ConversationState;->displayName:Ljava/lang/String;

    return-object v0
.end method

.method public final getOrbKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/data/model/ConversationState;->orbKey:Ljava/lang/String;

    return-object v0
.end method
