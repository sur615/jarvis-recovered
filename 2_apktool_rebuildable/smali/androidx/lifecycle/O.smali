.class public final Landroidx/lifecycle/O;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:Lkotlin/jvm/internal/t;

.field public c:Lkotlin/jvm/internal/t;

.field public d:I

.field public final synthetic e:Landroidx/lifecycle/x;

.field public final synthetic f:Lt2/t;

.field public final synthetic g:Ld2/h;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/x;Lt2/t;Lk2/p;Lb2/d;)V
    .locals 0

    iput-object p1, p0, Landroidx/lifecycle/O;->e:Landroidx/lifecycle/x;

    iput-object p2, p0, Landroidx/lifecycle/O;->f:Lt2/t;

    check-cast p3, Ld2/h;

    iput-object p3, p0, Landroidx/lifecycle/O;->g:Ld2/h;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 3

    new-instance p1, Landroidx/lifecycle/O;

    iget-object v0, p0, Landroidx/lifecycle/O;->g:Ld2/h;

    iget-object v1, p0, Landroidx/lifecycle/O;->e:Landroidx/lifecycle/x;

    iget-object v2, p0, Landroidx/lifecycle/O;->f:Lt2/t;

    invoke-direct {p1, v1, v2, v0, p2}, Landroidx/lifecycle/O;-><init>(Landroidx/lifecycle/x;Lt2/t;Lk2/p;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/O;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, Landroidx/lifecycle/O;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, Landroidx/lifecycle/O;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v2, v1, Landroidx/lifecycle/O;->d:I

    sget-object v3, LX1/j;->a:LX1/j;

    iget-object v5, v1, Landroidx/lifecycle/O;->e:Landroidx/lifecycle/x;

    const/4 v6, 0x1

    if-eqz v2, :cond_1

    if-ne v2, v6, :cond_0

    iget-object v2, v1, Landroidx/lifecycle/O;->c:Lkotlin/jvm/internal/t;

    iget-object v6, v1, Landroidx/lifecycle/O;->b:Lkotlin/jvm/internal/t;

    :try_start_0
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_1

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object v2, v5, Landroidx/lifecycle/x;->d:Landroidx/lifecycle/o;

    sget-object v7, Landroidx/lifecycle/o;->b:Landroidx/lifecycle/o;

    if-ne v2, v7, :cond_2

    return-object v3

    :cond_2
    new-instance v2, Lkotlin/jvm/internal/t;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v7, Lkotlin/jvm/internal/t;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    :try_start_1
    sget-object v8, Landroidx/lifecycle/o;->e:Landroidx/lifecycle/o;

    iget-object v11, v1, Landroidx/lifecycle/O;->f:Lt2/t;

    iget-object v15, v1, Landroidx/lifecycle/O;->g:Ld2/h;

    iput-object v2, v1, Landroidx/lifecycle/O;->b:Lkotlin/jvm/internal/t;

    iput-object v7, v1, Landroidx/lifecycle/O;->c:Lkotlin/jvm/internal/t;

    iput v6, v1, Landroidx/lifecycle/O;->d:I

    new-instance v14, Lt2/g;

    invoke-static/range {p0 .. p0}, LK2/d;->S(Lb2/d;)Lb2/d;

    move-result-object v9

    invoke-direct {v14, v6, v9}, Lt2/g;-><init>(ILb2/d;)V

    invoke-virtual {v14}, Lt2/g;->r()V

    sget-object v6, Landroidx/lifecycle/n;->Companion:Landroidx/lifecycle/l;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Landroidx/lifecycle/n;->ON_START:Landroidx/lifecycle/n;

    invoke-static {v8}, Landroidx/lifecycle/l;->a(Landroidx/lifecycle/o;)Landroidx/lifecycle/n;

    move-result-object v12

    invoke-static {}, LB2/e;->a()LB2/d;

    move-result-object v6

    new-instance v13, Landroidx/lifecycle/N;

    move-object v8, v13

    move-object v10, v2

    move-object v4, v13

    move-object v13, v14

    move-object/from16 v16, v14

    move-object v14, v6

    invoke-direct/range {v8 .. v15}, Landroidx/lifecycle/N;-><init>(Landroidx/lifecycle/n;Lkotlin/jvm/internal/t;Lt2/t;Landroidx/lifecycle/n;Lt2/g;LB2/d;Lk2/p;)V

    iput-object v4, v7, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    invoke-virtual {v5, v4}, Landroidx/lifecycle/x;->a(Landroidx/lifecycle/u;)V

    invoke-virtual/range {v16 .. v16}, Lt2/g;->q()Ljava/lang/Object;

    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v4, v0, :cond_3

    return-object v0

    :cond_3
    move-object v6, v2

    move-object v2, v7

    :goto_0
    iget-object v0, v6, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    check-cast v0, Lt2/X;

    if-eqz v0, :cond_4

    const/4 v4, 0x0

    invoke-interface {v0, v4}, Lt2/X;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_4
    iget-object v0, v2, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/lifecycle/t;

    if-eqz v0, :cond_5

    invoke-virtual {v5, v0}, Landroidx/lifecycle/x;->f(Landroidx/lifecycle/u;)V

    :cond_5
    return-object v3

    :catchall_1
    move-exception v0

    move-object v6, v2

    move-object v2, v7

    :goto_1
    iget-object v3, v6, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    check-cast v3, Lt2/X;

    if-eqz v3, :cond_6

    const/4 v4, 0x0

    invoke-interface {v3, v4}, Lt2/X;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_6
    iget-object v2, v2, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    check-cast v2, Landroidx/lifecycle/t;

    if-eqz v2, :cond_7

    invoke-virtual {v5, v2}, Landroidx/lifecycle/x;->f(Landroidx/lifecycle/u;)V

    :cond_7
    throw v0
.end method
