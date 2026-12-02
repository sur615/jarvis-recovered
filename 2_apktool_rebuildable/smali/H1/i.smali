.class public final LH1/i;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public final synthetic b:Lcom/jarvis/assistant/background/JarvisConversationService;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LH1/i;->b:Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LH1/i;

    iget-object v0, p0, LH1/i;->b:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-direct {p1, v0, p2}, LH1/i;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LH1/i;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LH1/i;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LH1/i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    :cond_0
    :goto_0
    iget-object p1, p0, LH1/i;->b:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->z:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->z:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->poll()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz p1, :cond_0

    invoke-virtual {p1, v0}, LM1/c;->e([B)V

    goto :goto_0

    :cond_2
    :goto_1
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
