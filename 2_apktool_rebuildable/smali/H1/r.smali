.class public final LH1/r;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:Lcom/jarvis/assistant/background/JarvisConversationService;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LH1/r;->c:Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LH1/r;

    iget-object v0, p0, LH1/r;->c:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-direct {p1, v0, p2}, LH1/r;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LH1/r;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LH1/r;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LH1/r;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LH1/r;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iput v2, p0, LH1/r;->b:I

    const-wide/16 v3, 0x3a98

    invoke-static {v3, v4, p0}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->J0:Lw2/v;

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->THINKING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-ne p1, v0, :cond_4

    iget-object p1, p0, LH1/r;->c:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object p1, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, LL1/h;->d()Z

    move-result p1

    if-nez p1, :cond_4

    :cond_3
    const-string p1, "JarvisService"

    const-string v0, "Thinking timeout safety; returning to IDLE"

    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, LH1/r;->c:Lcom/jarvis/assistant/background/JarvisConversationService;

    sget-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->IDLE:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {p1, v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->f0(Lcom/jarvis/assistant/data/model/ConversationState;)V

    iget-object p1, p0, LH1/r;->c:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v2, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->T:Z

    iget-object p1, p0, LH1/r;->c:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {p1}, Lcom/jarvis/assistant/background/JarvisConversationService;->h0()V

    iget-object p1, p0, LH1/r;->c:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object p1, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    new-instance v0, LH1/q;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ld2/h;-><init>(ILb2/d;)V

    const/4 v1, 0x3

    invoke-static {p1, v2, v2, v0, v1}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    :cond_4
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
