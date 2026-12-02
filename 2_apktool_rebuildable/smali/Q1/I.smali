.class public final LQ1/I;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/home/MainActivity;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/ui/home/MainActivity;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LQ1/I;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LQ1/I;

    iget-object v0, p0, LQ1/I;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-direct {p1, v0, p2}, LQ1/I;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LQ1/I;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LQ1/I;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LQ1/I;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LQ1/I;->b:I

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

    iput v2, p0, LQ1/I;->b:I

    const-wide/16 v3, 0x9c4

    invoke-static {v3, v4, p0}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LW1/d;->s:LU0/e;

    invoke-virtual {p1}, LU0/e;->p()LW1/d;

    move-result-object v0

    iget-object v1, v0, LW1/d;->h:Ll0/d;

    iget-object v1, v1, Ll0/d;->c:Ljava/lang/Object;

    check-cast v1, Lw2/n;

    check-cast v1, Lw2/v;

    invoke-virtual {v1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    sget-object v3, LX1/j;->a:LX1/j;

    if-nez v1, :cond_3

    return-object v3

    :cond_3
    iget-object v0, v0, LW1/d;->j:Ll0/d;

    iget-object v0, v0, Ll0/d;->c:Ljava/lang/Object;

    check-cast v0, Lw2/n;

    check-cast v0, Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v1, p0, LQ1/I;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    if-eqz v0, :cond_4

    const-string p1, "Screen sharing is live. Jarvis is receiving screen frames."

    invoke-static {v1, p1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_1

    :cond_4
    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {p1}, LU0/e;->p()LW1/d;

    move-result-object p1

    invoke-virtual {p1}, LW1/d;->d()V

    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Lcom/jarvis/assistant/background/JarvisConversationService;->R()V

    :cond_5
    const-string p1, "No screen frames arrived, so sharing was stopped. Please try again."

    invoke-static {v1, p1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :goto_1
    return-object v3
.end method
