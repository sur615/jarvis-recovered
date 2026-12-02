.class public final LQ1/D;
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

    iput-object p1, p0, LQ1/D;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LQ1/D;

    iget-object v0, p0, LQ1/D;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-direct {p1, v0, p2}, LQ1/D;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LQ1/D;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LQ1/D;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LQ1/D;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    const/4 v0, 0x0

    const/4 v1, 0x1

    sget-object v2, Lc2/a;->b:Lc2/a;

    iget v3, p0, LQ1/D;->b:I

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

    iget-object p1, p0, LQ1/D;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/home/MainActivity;->w()LQ1/V;

    move-result-object v3

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/home/MainActivity;->w()LQ1/V;

    move-result-object v5

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/home/MainActivity;->w()LQ1/V;

    move-result-object v6

    new-instance v7, LQ1/B;

    const/4 v8, 0x4

    const/4 v9, 0x0

    invoke-direct {v7, v8, v9}, Ld2/h;-><init>(ILb2/d;)V

    iget-object v3, v3, LQ1/V;->j:Ll0/d;

    iget-object v5, v5, LQ1/V;->e:Ll0/d;

    iget-object v6, v6, LQ1/V;->d:Ll0/d;

    const/4 v8, 0x3

    new-array v8, v8, [Lw2/d;

    aput-object v3, v8, v0

    aput-object v5, v8, v1

    const/4 v3, 0x2

    aput-object v6, v8, v3

    new-instance v3, LQ1/C;

    invoke-direct {v3, p1, v0}, LQ1/C;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V

    iput v1, p0, LQ1/D;->b:I

    new-instance p1, Lw2/g;

    invoke-direct {p1, v9, v7}, Lw2/g;-><init>(Lb2/d;LQ1/B;)V

    invoke-static {v3, v8, p1, p0}, Lx2/c;->a(Lw2/e;[Lw2/d;Lk2/q;Ld2/c;)Ljava/lang/Object;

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
