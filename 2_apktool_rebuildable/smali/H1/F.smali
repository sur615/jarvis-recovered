.class public final LH1/F;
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

    iput-object p1, p0, LH1/F;->c:Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LH1/F;

    iget-object v0, p0, LH1/F;->c:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-direct {p1, v0, p2}, LH1/F;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LH1/F;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LH1/F;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LH1/F;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    const/4 v0, 0x1

    const/4 v1, 0x0

    sget-object v2, Lc2/a;->b:Lc2/a;

    iget v3, p0, LH1/F;->b:I

    sget-object v4, LX1/j;->a:LX1/j;

    if-eqz v3, :cond_1

    if-ne v3, v0, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    new-instance p1, LH1/D;

    const/4 v3, 0x5

    const/4 v5, 0x0

    invoke-direct {p1, v3, v5, v1}, LH1/D;-><init>(ILb2/d;I)V

    const/4 v3, 0x4

    new-array v3, v3, [Lw2/d;

    sget-object v6, LB1/n;->d:Ll0/d;

    aput-object v6, v3, v1

    sget-object v6, Lcom/jarvis/assistant/JarvisApp;->o:Ll0/d;

    aput-object v6, v3, v0

    sget-object v6, Lcom/jarvis/assistant/background/JarvisConversationService;->D0:Lw2/v;

    const/4 v7, 0x2

    aput-object v6, v3, v7

    sget-object v6, Lcom/jarvis/assistant/background/JarvisConversationService;->F0:Lw2/v;

    const/4 v7, 0x3

    aput-object v6, v3, v7

    new-instance v6, LH1/E;

    iget-object v7, p0, LH1/F;->c:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-direct {v6, v7, v1}, LH1/E;-><init>(Landroid/content/ComponentCallbacks;I)V

    iput v0, p0, LH1/F;->b:I

    new-instance v0, Lw2/l;

    invoke-direct {v0, v5, p1}, Lw2/l;-><init>(Lb2/d;LH1/D;)V

    invoke-static {v6, v3, v0, p0}, Lx2/c;->a(Lw2/e;[Lw2/d;Lk2/q;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lc2/a;->b:Lc2/a;

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v4

    :goto_0
    if-ne p1, v2, :cond_3

    return-object v2

    :cond_3
    :goto_1
    return-object v4
.end method
