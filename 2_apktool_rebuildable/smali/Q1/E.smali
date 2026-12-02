.class public final LQ1/E;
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

    iput-object p1, p0, LQ1/E;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LQ1/E;

    iget-object v0, p0, LQ1/E;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-direct {p1, v0, p2}, LQ1/E;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LQ1/E;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LQ1/E;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LQ1/E;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lc2/a;->b:Lc2/a;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LQ1/E;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-eq v1, v2, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LQ1/E;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/home/MainActivity;->w()LQ1/V;

    move-result-object v1

    new-instance v3, LQ1/C;

    const/4 v4, 0x1

    invoke-direct {v3, p1, v4}, LQ1/C;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V

    iput v2, p0, LQ1/E;->b:I

    iget-object p1, v1, LQ1/V;->p:Ll0/d;

    iget-object p1, p1, Ll0/d;->c:Ljava/lang/Object;

    check-cast p1, Lw2/m;

    invoke-interface {p1, v3, p0}, Lw2/d;->h(Lw2/e;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    new-instance p1, LX1/b;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1
.end method
