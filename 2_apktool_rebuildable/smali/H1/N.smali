.class public final LH1/N;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:LW1/A;

.field public c:Ljava/lang/String;

.field public d:Lkotlin/jvm/internal/t;

.field public e:Lkotlin/jvm/internal/t;

.field public f:I

.field public g:I

.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lcom/jarvis/assistant/background/JarvisConversationService;

.field public k:I


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ld2/c;)V
    .locals 0

    iput-object p1, p0, LH1/N;->j:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LH1/N;->i:Ljava/lang/Object;

    iget p1, p0, LH1/N;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LH1/N;->k:I

    iget-object p1, p0, LH1/N;->j:Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 v0, 0x0

    invoke-static {p1, v0, v0, p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->I(Lcom/jarvis/assistant/background/JarvisConversationService;LW1/A;Ljava/lang/String;Ld2/c;)Ljava/io/Serializable;

    move-result-object p1

    return-object p1
.end method
