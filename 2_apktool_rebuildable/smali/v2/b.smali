.class public final Lv2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt2/v0;


# instance fields
.field public b:Ljava/lang/Object;

.field public c:Lt2/g;

.field public final synthetic d:Lv2/e;


# direct methods
.method public constructor <init>(Lv2/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv2/b;->d:Lv2/e;

    sget-object p1, Lv2/g;->p:LZ/p;

    iput-object p1, p0, Lv2/b;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ly2/u;I)V
    .locals 1

    iget-object v0, p0, Lv2/b;->c:Lt2/g;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1, p2}, Lt2/g;->a(Ly2/u;I)V

    :cond_0
    return-void
.end method

.method public final b(Ld2/c;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v7, p0

    sget-object v0, Lv2/e;->i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    iget-object v8, v7, Lv2/b;->d:Lv2/e;

    invoke-virtual {v0, v8}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv2/n;

    :cond_0
    :goto_0
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lv2/e;->d:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    invoke-virtual {v1, v8}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->get(Ljava/lang/Object;)J

    move-result-wide v1

    const/4 v9, 0x1

    invoke-virtual {v8, v1, v2, v9}, Lv2/e;->s(JZ)Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object v0, Lv2/g;->l:LZ/p;

    iput-object v0, v7, Lv2/b;->b:Ljava/lang/Object;

    invoke-virtual {v8}, Lv2/e;->o()Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_1

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto/16 :goto_6

    :cond_1
    sget v1, Ly2/v;->a:I

    throw v0

    :cond_2
    sget-object v1, Lv2/e;->e:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    invoke-virtual {v1, v8}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    move-result-wide v10

    sget v1, Lv2/g;->b:I

    int-to-long v1, v1

    div-long v3, v10, v1

    rem-long v1, v10, v1

    long-to-int v12, v1

    iget-wide v1, v0, Ly2/u;->c:J

    cmp-long v1, v1, v3

    if-eqz v1, :cond_4

    invoke-virtual {v8, v3, v4, v0}, Lv2/e;->n(JLv2/n;)Lv2/n;

    move-result-object v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    move-object v0, v1

    :cond_4
    const/4 v6, 0x0

    move-object v1, v8

    move-object v2, v0

    move v3, v12

    move-wide v4, v10

    invoke-virtual/range {v1 .. v6}, Lv2/e;->D(Lv2/n;IJLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    sget-object v13, Lv2/g;->m:LZ/p;

    if-eq v1, v13, :cond_13

    sget-object v14, Lv2/g;->o:LZ/p;

    if-ne v1, v14, :cond_5

    invoke-virtual {v8}, Lv2/e;->q()J

    move-result-wide v1

    cmp-long v1, v10, v1

    if-gez v1, :cond_0

    invoke-virtual {v0}, Ly2/d;->a()V

    goto :goto_0

    :cond_5
    sget-object v2, Lv2/g;->n:LZ/p;

    if-ne v1, v2, :cond_12

    iget-object v15, v7, Lv2/b;->d:Lv2/e;

    invoke-static/range {p1 .. p1}, LK2/d;->S(Lb2/d;)Lb2/d;

    move-result-object v1

    invoke-static {v1}, Lt2/v;->l(Lb2/d;)Lt2/g;

    move-result-object v6

    :try_start_0
    iput-object v6, v7, Lv2/b;->c:Lt2/g;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    move-object v1, v15

    move-object v2, v0

    move v3, v12

    move-wide v4, v10

    move-object v9, v6

    move-object/from16 v6, p0

    :try_start_1
    invoke-virtual/range {v1 .. v6}, Lv2/e;->D(Lv2/n;IJLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v13, :cond_6

    invoke-virtual {v7, v0, v12}, Lv2/b;->a(Ly2/u;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto/16 :goto_4

    :cond_6
    const/4 v12, 0x0

    iget-object v13, v9, Lt2/g;->f:Lb2/i;

    iget-object v6, v15, Lv2/e;->c:Lk2/l;

    if-ne v1, v14, :cond_11

    :try_start_2
    invoke-virtual {v15}, Lv2/e;->q()J

    move-result-wide v1

    cmp-long v1, v10, v1

    if-gez v1, :cond_7

    invoke-virtual {v0}, Ly2/d;->a()V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_5

    :cond_7
    :goto_1
    sget-object v0, Lv2/e;->i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, v15}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv2/n;

    :goto_2
    sget-object v1, Lv2/e;->d:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    invoke-virtual {v1, v15}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->get(Ljava/lang/Object;)J

    move-result-wide v1

    const/4 v10, 0x1

    invoke-virtual {v15, v1, v2, v10}, Lv2/e;->s(JZ)Z

    move-result v1

    if-eqz v1, :cond_9

    iget-object v0, v7, Lv2/b;->c:Lt2/g;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iput-object v12, v7, Lv2/b;->c:Lt2/g;

    sget-object v1, Lv2/g;->l:LZ/p;

    iput-object v1, v7, Lv2/b;->b:Ljava/lang/Object;

    invoke-virtual {v8}, Lv2/e;->o()Ljava/lang/Throwable;

    move-result-object v1

    if-nez v1, :cond_8

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lt2/g;->resumeWith(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_8
    invoke-static {v1}, LS2/a;->s(Ljava/lang/Throwable;)LX1/e;

    move-result-object v1

    invoke-virtual {v0, v1}, Lt2/g;->resumeWith(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_9
    sget-object v1, Lv2/e;->e:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    invoke-virtual {v1, v15}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    move-result-wide v16

    sget v1, Lv2/g;->b:I

    int-to-long v1, v1

    div-long v3, v16, v1

    rem-long v1, v16, v1

    long-to-int v11, v1

    iget-wide v1, v0, Ly2/u;->c:J

    cmp-long v1, v1, v3

    if-eqz v1, :cond_b

    invoke-virtual {v15, v3, v4, v0}, Lv2/e;->n(JLv2/n;)Lv2/n;

    move-result-object v1

    if-nez v1, :cond_a

    goto :goto_2

    :cond_a
    move-object v0, v1

    :cond_b
    move-object v1, v15

    move-object v2, v0

    move v3, v11

    move-wide/from16 v4, v16

    move-object v14, v6

    move-object/from16 v6, p0

    invoke-virtual/range {v1 .. v6}, Lv2/e;->D(Lv2/n;IJLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    sget-object v2, Lv2/g;->m:LZ/p;

    if-ne v1, v2, :cond_c

    invoke-virtual {v7, v0, v11}, Lv2/b;->a(Ly2/u;I)V

    goto :goto_4

    :cond_c
    sget-object v2, Lv2/g;->o:LZ/p;

    if-ne v1, v2, :cond_e

    invoke-virtual {v15}, Lv2/e;->q()J

    move-result-wide v1

    cmp-long v1, v16, v1

    if-gez v1, :cond_d

    invoke-virtual {v0}, Ly2/d;->a()V

    :cond_d
    move-object v6, v14

    goto :goto_2

    :cond_e
    sget-object v2, Lv2/g;->n:LZ/p;

    if-eq v1, v2, :cond_10

    invoke-virtual {v0}, Ly2/d;->a()V

    iput-object v1, v7, Lv2/b;->b:Ljava/lang/Object;

    iput-object v12, v7, Lv2/b;->c:Lt2/g;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    if-eqz v14, :cond_f

    new-instance v12, Ly2/p;

    invoke-direct {v12, v14, v1, v13}, Ly2/p;-><init>(Lk2/l;Ljava/lang/Object;Lb2/i;)V

    :cond_f
    :goto_3
    invoke-virtual {v9, v0, v12}, Lt2/g;->j(Ljava/lang/Object;Lk2/l;)V

    goto :goto_4

    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "unexpected"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_11
    move-object v14, v6

    invoke-virtual {v0}, Ly2/d;->a()V

    iput-object v1, v7, Lv2/b;->b:Ljava/lang/Object;

    iput-object v12, v7, Lv2/b;->c:Lt2/g;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    if-eqz v14, :cond_f

    new-instance v12, Ly2/p;

    invoke-direct {v12, v14, v1, v13}, Ly2/p;-><init>(Lk2/l;Ljava/lang/Object;Lb2/i;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_3

    :goto_4
    invoke-virtual {v9}, Lt2/g;->q()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lc2/a;->b:Lc2/a;

    return-object v0

    :catchall_1
    move-exception v0

    move-object v9, v6

    :goto_5
    invoke-virtual {v9}, Lt2/g;->x()V

    throw v0

    :cond_12
    invoke-virtual {v0}, Ly2/d;->a()V

    iput-object v1, v7, Lv2/b;->b:Ljava/lang/Object;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    :goto_6
    return-object v0

    :cond_13
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "unreachable"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final c()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lv2/b;->b:Ljava/lang/Object;

    sget-object v1, Lv2/g;->p:LZ/p;

    if-eq v0, v1, :cond_2

    iput-object v1, p0, Lv2/b;->b:Ljava/lang/Object;

    sget-object v1, Lv2/g;->l:LZ/p;

    if-eq v0, v1, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lv2/b;->d:Lv2/e;

    invoke-virtual {v0}, Lv2/e;->o()Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_1

    new-instance v0, Lv2/o;

    const-string v1, "Channel was closed"

    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    :cond_1
    sget v1, Ly2/v;->a:I

    throw v0

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "`hasNext()` has not been invoked"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
