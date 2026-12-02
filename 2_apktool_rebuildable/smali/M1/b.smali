.class public final LM1/b;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LM1/c;


# direct methods
.method public constructor <init>(LM1/c;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LM1/b;->d:LM1/c;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance v0, LM1/b;

    iget-object v1, p0, LM1/b;->d:LM1/c;

    invoke-direct {v0, v1, p2}, LM1/b;-><init>(LM1/c;Lb2/d;)V

    iput-object p1, v0, LM1/b;->c:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LM1/b;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LM1/b;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LM1/b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LM1/b;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, LM1/b;->c:Ljava/lang/Object;

    check-cast v0, Lt2/t;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LM1/b;->c:Ljava/lang/Object;

    check-cast p1, Lt2/t;

    iput-object p1, p0, LM1/b;->c:Ljava/lang/Object;

    iput v2, p0, LM1/b;->b:I

    const-wide/32 v1, 0x83d60

    invoke-static {v1, v2, p0}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_2

    return-object v0

    :cond_2
    move-object v0, p1

    :goto_0
    invoke-static {v0}, Lt2/v;->o(Lt2/t;)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, LM1/b;->d:LM1/c;

    iget-object v0, p1, LM1/c;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_3

    const-string v0, "GeminiLiveWebSocket"

    const-string v1, "9-minute session threshold reached. Seamlessly renewing session..."

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p1, LM1/c;->g:LP2/f;

    if-eqz p1, :cond_3

    const-string v0, "Session renewal"

    const/16 v1, 0x3e8

    invoke-virtual {p1, v1, v0}, LP2/f;->b(ILjava/lang/String;)Z

    :cond_3
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
