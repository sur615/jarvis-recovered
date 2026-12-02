.class public final Landroidx/lifecycle/M;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:LB2/a;

.field public c:Ld2/h;

.field public d:I

.field public final synthetic e:LB2/d;

.field public final synthetic f:Ld2/h;


# direct methods
.method public constructor <init>(LB2/d;Lk2/p;Lb2/d;)V
    .locals 0

    iput-object p1, p0, Landroidx/lifecycle/M;->e:LB2/d;

    check-cast p2, Ld2/h;

    iput-object p2, p0, Landroidx/lifecycle/M;->f:Ld2/h;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance p1, Landroidx/lifecycle/M;

    iget-object v0, p0, Landroidx/lifecycle/M;->e:LB2/d;

    iget-object v1, p0, Landroidx/lifecycle/M;->f:Ld2/h;

    invoke-direct {p1, v0, v1, p2}, Landroidx/lifecycle/M;-><init>(LB2/d;Lk2/p;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/M;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, Landroidx/lifecycle/M;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, Landroidx/lifecycle/M;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, Landroidx/lifecycle/M;->d:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Landroidx/lifecycle/M;->b:LB2/a;

    :try_start_0
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Landroidx/lifecycle/M;->c:Ld2/h;

    check-cast v1, Lk2/p;

    iget-object v3, p0, Landroidx/lifecycle/M;->b:LB2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object p1, v3

    goto :goto_0

    :cond_2
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, Landroidx/lifecycle/M;->e:LB2/d;

    iput-object p1, p0, Landroidx/lifecycle/M;->b:LB2/a;

    iget-object v1, p0, Landroidx/lifecycle/M;->f:Ld2/h;

    iput-object v1, p0, Landroidx/lifecycle/M;->c:Ld2/h;

    iput v3, p0, Landroidx/lifecycle/M;->d:I

    invoke-virtual {p1, p0}, LB2/d;->c(Ld2/h;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    :try_start_1
    new-instance v3, Landroidx/lifecycle/L;

    invoke-direct {v3, v1, v4}, Landroidx/lifecycle/L;-><init>(Lk2/p;Lb2/d;)V

    iput-object p1, p0, Landroidx/lifecycle/M;->b:LB2/a;

    iput-object v4, p0, Landroidx/lifecycle/M;->c:Ld2/h;

    iput v2, p0, Landroidx/lifecycle/M;->d:I

    invoke-static {v3, p0}, Lt2/v;->f(Lk2/p;Ld2/c;)Ljava/lang/Object;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v1, v0, :cond_4

    return-object v0

    :cond_4
    move-object v0, p1

    :goto_1
    check-cast v0, LB2/d;

    invoke-virtual {v0, v4}, LB2/d;->e(Ljava/lang/Object;)V

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :goto_2
    move-object v5, v0

    move-object v0, p1

    move-object p1, v5

    goto :goto_3

    :catchall_1
    move-exception v0

    goto :goto_2

    :goto_3
    check-cast v0, LB2/d;

    invoke-virtual {v0, v4}, LB2/d;->e(Ljava/lang/Object;)V

    throw p1
.end method
