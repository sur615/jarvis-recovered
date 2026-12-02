.class public final Lw2/v;
.super Lx2/b;
.source "SourceFile"

# interfaces
.implements Lw2/n;
.implements Lw2/d;


# static fields
.field public static final synthetic f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field private volatile synthetic _state$volatile:Ljava/lang/Object;

.field public e:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-class v0, Ljava/lang/Object;

    const-string v1, "_state$volatile"

    const-class v2, Lw2/v;

    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v0

    sput-object v0, Lw2/v;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lw2/v;->_state$volatile:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method

.method public final c()Lx2/d;
    .locals 1

    new-instance v0, Lw2/w;

    invoke-direct {v0}, Lw2/w;-><init>()V

    return-object v0
.end method

.method public final d()[Lx2/d;
    .locals 1

    const/4 v0, 0x2

    new-array v0, v0, [Lw2/w;

    return-object v0
.end method

.method public final f()Ljava/lang/Object;
    .locals 2

    sget-object v0, Lx2/c;->b:LZ/p;

    sget-object v1, Lw2/v;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_0

    const/4 v1, 0x0

    :cond_0
    return-object v1
.end method

.method public final g(Ljava/lang/Object;)V
    .locals 8

    if-nez p1, :cond_0

    sget-object p1, Lx2/c;->b:LZ/p;

    :cond_0
    monitor-enter p0

    :try_start_0
    sget-object v0, Lw2/v;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, p1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v1, :cond_1

    monitor-exit p0

    goto/16 :goto_5

    :cond_1
    :try_start_1
    invoke-virtual {v0, p0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    iget p1, p0, Lw2/v;->e:I

    and-int/lit8 v0, p1, 0x1

    if-nez v0, :cond_b

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lw2/v;->e:I

    iget-object v0, p0, Lx2/b;->b:[Lx2/d;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit p0

    :goto_0
    check-cast v0, [Lw2/w;

    if-eqz v0, :cond_9

    array-length v1, v0

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v1, :cond_9

    aget-object v3, v0, v2

    if-eqz v3, :cond_8

    iget-object v3, v3, Lw2/w;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :goto_2
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_2

    goto :goto_3

    :cond_2
    sget-object v5, Lw2/r;->c:LZ/p;

    if-ne v4, v5, :cond_3

    goto :goto_3

    :cond_3
    sget-object v6, Lw2/r;->b:LZ/p;

    if-ne v4, v6, :cond_6

    :cond_4
    invoke-virtual {v3, v4, v5}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v6

    if-eq v6, v4, :cond_4

    goto :goto_2

    :cond_6
    invoke-virtual {v3, v4, v6}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7

    check-cast v4, Lt2/g;

    sget-object v3, LX1/j;->a:LX1/j;

    invoke-virtual {v4, v3}, Lt2/g;->resumeWith(Ljava/lang/Object;)V

    goto :goto_3

    :cond_7
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v5

    if-eq v5, v4, :cond_6

    goto :goto_2

    :cond_8
    :goto_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_9
    monitor-enter p0

    :try_start_2
    iget v0, p0, Lw2/v;->e:I

    if-ne v0, p1, :cond_a

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lw2/v;->e:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    goto :goto_5

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_a
    :try_start_3
    iget-object p1, p0, Lx2/b;->b:[Lx2/d;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    monitor-exit p0

    move v7, v0

    move-object v0, p1

    move p1, v7

    goto :goto_0

    :goto_4
    monitor-exit p0

    throw p1

    :catchall_1
    move-exception p1

    goto :goto_6

    :cond_b
    add-int/lit8 p1, p1, 0x2

    :try_start_4
    iput p1, p0, Lw2/v;->e:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    monitor-exit p0

    :goto_5
    return-void

    :goto_6
    monitor-exit p0

    throw p1
.end method

.method public final h(Lw2/e;Lb2/d;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p2

    instance-of v1, v0, Lw2/u;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Lw2/u;

    iget v2, v1, Lw2/u;->i:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lw2/u;->i:I

    move-object/from16 v2, p0

    goto :goto_0

    :cond_0
    new-instance v1, Lw2/u;

    move-object/from16 v2, p0

    invoke-direct {v1, v2, v0}, Lw2/u;-><init>(Lw2/v;Lb2/d;)V

    :goto_0
    iget-object v0, v1, Lw2/u;->g:Ljava/lang/Object;

    sget-object v3, Lc2/a;->b:Lc2/a;

    iget v4, v1, Lw2/u;->i:I

    const/4 v6, 0x3

    const/4 v7, 0x2

    const/4 v8, 0x1

    if-eqz v4, :cond_4

    if-eq v4, v8, :cond_3

    if-eq v4, v7, :cond_2

    if-ne v4, v6, :cond_1

    iget-object v4, v1, Lw2/u;->f:Ljava/lang/Object;

    iget-object v9, v1, Lw2/u;->e:Lt2/X;

    iget-object v10, v1, Lw2/u;->d:Lw2/w;

    iget-object v11, v1, Lw2/u;->c:Lw2/e;

    iget-object v12, v1, Lw2/u;->b:Lw2/v;

    :try_start_0
    invoke-static {v0}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v0, v4

    goto :goto_2

    :catchall_0
    move-exception v0

    goto/16 :goto_7

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v4, v1, Lw2/u;->f:Ljava/lang/Object;

    iget-object v9, v1, Lw2/u;->e:Lt2/X;

    iget-object v10, v1, Lw2/u;->d:Lw2/w;

    iget-object v11, v1, Lw2/u;->c:Lw2/e;

    iget-object v12, v1, Lw2/u;->b:Lw2/v;

    :try_start_1
    invoke-static {v0}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_5

    :cond_3
    iget-object v10, v1, Lw2/u;->d:Lw2/w;

    iget-object v4, v1, Lw2/u;->c:Lw2/e;

    iget-object v12, v1, Lw2/u;->b:Lw2/v;

    :try_start_2
    invoke-static {v0}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :cond_4
    invoke-static {v0}, LS2/a;->P(Ljava/lang/Object;)V

    invoke-virtual/range {p0 .. p0}, Lx2/b;->b()Lx2/d;

    move-result-object v0

    check-cast v0, Lw2/w;

    move-object/from16 v4, p1

    move-object v10, v0

    move-object v12, v2

    :goto_1
    :try_start_3
    invoke-interface {v1}, Lb2/d;->getContext()Lb2/i;

    move-result-object v0

    sget-object v9, Lt2/s;->c:Lt2/s;

    invoke-interface {v0, v9}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v0

    check-cast v0, Lt2/X;

    move-object v9, v0

    move-object v11, v4

    const/4 v0, 0x0

    :cond_5
    :goto_2
    sget-object v4, Lw2/v;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v4, v12}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v9, :cond_7

    invoke-interface {v9}, Lt2/X;->b()Z

    move-result v13

    if-eqz v13, :cond_6

    goto :goto_3

    :cond_6
    check-cast v9, Lt2/g0;

    invoke-virtual {v9}, Lt2/g0;->w()Ljava/util/concurrent/CancellationException;

    move-result-object v0

    throw v0

    :cond_7
    :goto_3
    if-eqz v0, :cond_8

    invoke-virtual {v0, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_b

    :cond_8
    sget-object v0, Lx2/c;->b:LZ/p;

    if-ne v4, v0, :cond_9

    const/4 v0, 0x0

    goto :goto_4

    :cond_9
    move-object v0, v4

    :goto_4
    iput-object v12, v1, Lw2/u;->b:Lw2/v;

    iput-object v11, v1, Lw2/u;->c:Lw2/e;

    iput-object v10, v1, Lw2/u;->d:Lw2/w;

    iput-object v9, v1, Lw2/u;->e:Lt2/X;

    iput-object v4, v1, Lw2/u;->f:Ljava/lang/Object;

    iput v7, v1, Lw2/u;->i:I

    invoke-interface {v11, v0, v1}, Lw2/e;->a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_a

    return-object v3

    :cond_a
    :goto_5
    move-object v0, v4

    :cond_b
    iget-object v4, v10, Lw2/w;->a:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v13, Lw2/r;->b:LZ/p;

    invoke-virtual {v4, v13}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    sget-object v14, Lw2/r;->c:LZ/p;

    if-ne v4, v14, :cond_c

    goto :goto_2

    :cond_c
    iput-object v12, v1, Lw2/u;->b:Lw2/v;

    iput-object v11, v1, Lw2/u;->c:Lw2/e;

    iput-object v10, v1, Lw2/u;->d:Lw2/w;

    iput-object v9, v1, Lw2/u;->e:Lt2/X;

    iput-object v0, v1, Lw2/u;->f:Ljava/lang/Object;

    iput v6, v1, Lw2/u;->i:I

    new-instance v4, Lt2/g;

    invoke-static {v1}, LK2/d;->S(Lb2/d;)Lb2/d;

    move-result-object v14

    invoke-direct {v4, v8, v14}, Lt2/g;-><init>(ILb2/d;)V

    invoke-virtual {v4}, Lt2/g;->r()V

    iget-object v14, v10, Lw2/w;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_d
    invoke-virtual {v14, v13, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v15

    sget-object v5, LX1/j;->a:LX1/j;

    if-eqz v15, :cond_e

    goto :goto_6

    :cond_e
    invoke-virtual {v14}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v15

    if-eq v15, v13, :cond_d

    invoke-virtual {v4, v5}, Lt2/g;->resumeWith(Ljava/lang/Object;)V

    :goto_6
    invoke-virtual {v4}, Lt2/g;->q()Ljava/lang/Object;

    move-result-object v4

    sget-object v13, Lc2/a;->b:Lc2/a;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-ne v4, v13, :cond_f

    move-object v5, v4

    :cond_f
    if-ne v5, v3, :cond_5

    return-object v3

    :goto_7
    invoke-virtual {v12, v10}, Lx2/b;->e(Lx2/d;)V

    throw v0
.end method
