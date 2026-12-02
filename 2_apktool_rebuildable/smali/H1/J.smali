.class public final LH1/J;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/jarvis/assistant/background/JarvisConversationService;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LH1/J;->d:Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance v0, LH1/J;

    iget-object v1, p0, LH1/J;->d:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-direct {v0, v1, p2}, LH1/J;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V

    iput-object p1, v0, LH1/J;->c:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LH1/J;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LH1/J;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LH1/J;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LH1/J;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, LH1/J;->c:Ljava/lang/Object;

    check-cast v1, Lt2/t;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LH1/J;->c:Ljava/lang/Object;

    check-cast p1, Lt2/t;

    move-object v1, p1

    :cond_2
    :goto_0
    invoke-static {v1}, Lt2/v;->o(Lt2/t;)Z

    move-result p1

    if-eqz p1, :cond_4

    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->D0:Lw2/v;

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_4

    iput-object v1, p0, LH1/J;->c:Ljava/lang/Object;

    iput v2, p0, LH1/J;->b:I

    const-wide/16 v3, 0x3a98

    invoke-static {v3, v4, p0}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iget-object p1, p0, LH1/J;->d:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-wide v5, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->m:J

    sub-long/2addr v3, v5

    const-wide/32 v5, 0x1b7740

    cmp-long v3, v3, v5

    if-ltz v3, :cond_2

    invoke-virtual {p1}, Lcom/jarvis/assistant/background/JarvisConversationService;->T()V

    goto :goto_0

    :cond_4
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
