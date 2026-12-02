.class public final LQ1/k;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:LQ1/v;


# direct methods
.method public constructor <init>(LQ1/v;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LQ1/k;->c:LQ1/v;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LQ1/k;

    iget-object v0, p0, LQ1/k;->c:LQ1/v;

    invoke-direct {p1, v0, p2}, LQ1/k;-><init>(LQ1/v;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LQ1/k;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LQ1/k;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LQ1/k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    const/4 v0, 0x1

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, p0, LQ1/k;->b:I

    sget-object v3, LX1/j;->a:LX1/j;

    if-eqz v2, :cond_1

    if-ne v2, v0, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object p1, LW1/d;->s:LU0/e;

    invoke-virtual {p1}, LU0/e;->p()LW1/d;

    move-result-object p1

    new-instance v2, LQ1/j;

    const/4 v4, 0x3

    const/4 v5, 0x0

    invoke-direct {v2, v4, v5}, Ld2/h;-><init>(ILb2/d;)V

    new-instance v4, LQ1/h;

    iget-object v6, p0, LQ1/k;->c:LQ1/v;

    invoke-direct {v4, v6, v0}, LQ1/h;-><init>(LQ1/v;I)V

    iput v0, p0, LQ1/k;->b:I

    iget-object v6, p1, LW1/d;->h:Ll0/d;

    iget-object p1, p1, LW1/d;->j:Ll0/d;

    const/4 v7, 0x2

    new-array v7, v7, [Lw2/d;

    const/4 v8, 0x0

    aput-object v6, v7, v8

    aput-object p1, v7, v0

    new-instance p1, Lw2/l;

    invoke-direct {p1, v2, v5}, Lw2/l;-><init>(Lk2/q;Lb2/d;)V

    invoke-static {v4, v7, p1, p0}, Lx2/c;->a(Lw2/e;[Lw2/d;Lk2/q;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v3

    :goto_0
    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    return-object v3
.end method
