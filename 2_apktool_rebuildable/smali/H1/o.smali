.class public final LH1/o;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:Lcom/jarvis/assistant/background/JarvisConversationService;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LJ1/b;

.field public final synthetic f:Lcom/jarvis/assistant/JarvisApp;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;LJ1/b;Lcom/jarvis/assistant/JarvisApp;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LH1/o;->c:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object p2, p0, LH1/o;->d:Ljava/lang/String;

    iput-object p3, p0, LH1/o;->e:LJ1/b;

    iput-object p4, p0, LH1/o;->f:Lcom/jarvis/assistant/JarvisApp;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 6

    new-instance p1, LH1/o;

    iget-object v3, p0, LH1/o;->e:LJ1/b;

    iget-object v4, p0, LH1/o;->f:Lcom/jarvis/assistant/JarvisApp;

    iget-object v1, p0, LH1/o;->c:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, p0, LH1/o;->d:Ljava/lang/String;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LH1/o;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;LJ1/b;Lcom/jarvis/assistant/JarvisApp;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LH1/o;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LH1/o;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LH1/o;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LH1/o;->b:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iput v3, p0, LH1/o;->b:I

    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object p1, p0, LH1/o;->c:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {p1}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v1

    instance-of v3, v1, Lcom/jarvis/assistant/JarvisApp;

    const/4 v4, 0x0

    if-eqz v3, :cond_3

    check-cast v1, Lcom/jarvis/assistant/JarvisApp;

    goto :goto_0

    :cond_3
    move-object v1, v4

    :goto_0
    if-nez v1, :cond_4

    const-string p1, ""

    goto :goto_1

    :cond_4
    sget-object v3, Lt2/C;->b:LA2/d;

    new-instance v5, LH1/u;

    invoke-direct {v5, v1, p1, v4}, LH1/u;-><init>(Lcom/jarvis/assistant/JarvisApp;Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V

    invoke-static {v3, v5, p0}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    :goto_1
    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_2
    move-object v7, p1

    check-cast v7, Ljava/lang/String;

    sget-object p1, Lt2/C;->a:LA2/e;

    sget-object p1, Ly2/o;->a:Lu2/d;

    new-instance v1, LH1/n;

    iget-object v8, p0, LH1/o;->f:Lcom/jarvis/assistant/JarvisApp;

    iget-object v6, p0, LH1/o;->e:LJ1/b;

    iget-object v4, p0, LH1/o;->c:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v5, p0, LH1/o;->d:Ljava/lang/String;

    const/4 v9, 0x0

    move-object v3, v1

    invoke-direct/range {v3 .. v9}, LH1/n;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;LJ1/b;Ljava/lang/String;Lcom/jarvis/assistant/JarvisApp;Lb2/d;)V

    iput v2, p0, LH1/o;->b:I

    invoke-static {p1, v1, p0}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    return-object v0

    :cond_6
    :goto_3
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
