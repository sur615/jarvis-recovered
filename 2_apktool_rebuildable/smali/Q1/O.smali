.class public final LQ1/O;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:LQ1/V;


# direct methods
.method public constructor <init>(LQ1/V;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LQ1/O;->c:LQ1/V;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LQ1/O;

    iget-object v0, p0, LQ1/O;->c:LQ1/V;

    invoke-direct {p1, v0, p2}, LQ1/O;-><init>(LQ1/V;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LQ1/O;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LQ1/O;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LQ1/O;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    const/4 v0, 0x2

    const/4 v1, 0x1

    sget-object v2, Lc2/a;->b:Lc2/a;

    iget v3, p0, LQ1/O;->b:I

    sget-object v4, LX1/j;->a:LX1/j;

    if-eqz v3, :cond_1

    if-ne v3, v1, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    new-instance p1, LQ1/N;

    const/4 v3, 0x3

    const/4 v5, 0x0

    invoke-direct {p1, v3, v5}, Ld2/h;-><init>(ILb2/d;)V

    new-instance v3, LQ1/K;

    iget-object v6, p0, LQ1/O;->c:LQ1/V;

    invoke-direct {v3, v6, v0}, LQ1/K;-><init>(LQ1/V;I)V

    iput v1, p0, LQ1/O;->b:I

    new-array v0, v0, [Lw2/d;

    sget-object v6, Lcom/jarvis/assistant/background/JarvisConversationService;->G0:Ll0/d;

    const/4 v7, 0x0

    aput-object v6, v0, v7

    sget-object v6, Lcom/jarvis/assistant/background/JarvisConversationService;->M0:Ll0/d;

    aput-object v6, v0, v1

    new-instance v1, Lw2/l;

    invoke-direct {v1, p1, v5}, Lw2/l;-><init>(Lk2/q;Lb2/d;)V

    invoke-static {v3, v0, v1, p0}, Lx2/c;->a(Lw2/e;[Lw2/d;Lk2/q;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_2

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
