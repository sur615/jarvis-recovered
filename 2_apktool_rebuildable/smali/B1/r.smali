.class public final LB1/r;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:J

.field public c:J

.field public d:J

.field public e:LB2/a;

.field public f:Ljava/lang/String;

.field public g:Ld2/h;

.field public h:I

.field public final synthetic i:J

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:J

.field public final synthetic l:Ld2/h;


# direct methods
.method public constructor <init>(JLjava/lang/String;JLk2/l;Lb2/d;)V
    .locals 0

    iput-wide p1, p0, LB1/r;->i:J

    iput-object p3, p0, LB1/r;->j:Ljava/lang/String;

    iput-wide p4, p0, LB1/r;->k:J

    check-cast p6, Ld2/h;

    iput-object p6, p0, LB1/r;->l:Ld2/h;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 8

    new-instance p1, LB1/r;

    iget-object v6, p0, LB1/r;->l:Ld2/h;

    iget-wide v1, p0, LB1/r;->i:J

    iget-object v3, p0, LB1/r;->j:Ljava/lang/String;

    iget-wide v4, p0, LB1/r;->k:J

    move-object v0, p1

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, LB1/r;-><init>(JLjava/lang/String;JLk2/l;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LB1/r;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LB1/r;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LB1/r;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v1, p0

    const-string v2, "Exception during action \'"

    const-string v0, "<<< COMPLETED ACTION \'"

    const-string v3, "!!! ACTION TIMED OUT after "

    const-string v4, ">>> STARTING SERIALIZED ACTION: \'"

    sget-object v5, Lc2/a;->b:Lc2/a;

    iget v6, v1, LB1/r;->h:I

    const/4 v7, 0x2

    const/4 v8, 0x1

    const-string v9, "\'"

    const-string v10, "SerializedActionExec"

    const-string v12, "Action \'"

    if-eqz v6, :cond_2

    if-eq v6, v8, :cond_1

    if-ne v6, v7, :cond_0

    iget-wide v4, v1, LB1/r;->b:J

    iget-object v6, v1, LB1/r;->f:Ljava/lang/String;

    iget-object v7, v1, LB1/r;->e:LB2/a;

    :try_start_0
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object/from16 v16, v2

    move-object/from16 v17, v3

    move-object v15, v6

    move-object v6, v9

    move-object/from16 v2, p1

    goto/16 :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_d

    :catch_0
    move-exception v0

    move-object/from16 v16, v2

    goto/16 :goto_8

    :catch_1
    move-exception v0

    goto/16 :goto_a

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-wide v13, v1, LB1/r;->d:J

    iget-wide v7, v1, LB1/r;->c:J

    move-wide/from16 v16, v7

    iget-wide v6, v1, LB1/r;->b:J

    iget-object v8, v1, LB1/r;->g:Ld2/h;

    check-cast v8, Lk2/l;

    iget-object v15, v1, LB1/r;->f:Ljava/lang/String;

    iget-object v11, v1, LB1/r;->e:LB2/a;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-wide/from16 v20, v16

    move-object/from16 v16, v2

    move-object/from16 v17, v3

    move-wide v2, v13

    move-wide v13, v6

    move-object v6, v9

    move-object v9, v8

    move-wide/from16 v7, v20

    goto :goto_0

    :cond_2
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object v6, LB1/s;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v6

    iget-object v7, v1, LB1/r;->j:Ljava/lang/String;

    if-nez v6, :cond_3

    sget-object v6, LB1/s;->c:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    move-result-wide v13

    move-object v6, v9

    iget-wide v8, v1, LB1/r;->i:J

    cmp-long v13, v8, v13

    if-eqz v13, :cond_4

    :cond_3
    const/4 v2, 0x0

    goto/16 :goto_e

    :cond_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v13

    new-instance v15, Ljava/lang/StringBuilder;

    const-string v11, "Requesting lock for UI action: \'"

    invoke-direct {v15, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v15, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-static {v10, v11}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v11, LB1/s;->a:LB2/d;

    iput-object v11, v1, LB1/r;->e:LB2/a;

    iput-object v7, v1, LB1/r;->f:Ljava/lang/String;

    iget-object v15, v1, LB1/r;->l:Ld2/h;

    iput-object v15, v1, LB1/r;->g:Ld2/h;

    iput-wide v13, v1, LB1/r;->b:J

    iput-wide v8, v1, LB1/r;->c:J

    move-wide/from16 v16, v8

    iget-wide v8, v1, LB1/r;->k:J

    iput-wide v8, v1, LB1/r;->d:J

    move-wide/from16 v18, v8

    const/4 v8, 0x1

    iput v8, v1, LB1/r;->h:I

    invoke-virtual {v11, v1}, LB2/d;->c(Ld2/h;)Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v5, :cond_5

    return-object v5

    :cond_5
    move-object v9, v15

    move-object v15, v7

    move-wide/from16 v7, v16

    move-object/from16 v16, v2

    move-object/from16 v17, v3

    move-wide/from16 v2, v18

    :goto_0
    :try_start_1
    sget-object v18, LB1/s;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual/range {v18 .. v18}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v18

    if-nez v18, :cond_9

    sget-object v18, LB1/s;->c:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual/range {v18 .. v18}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    move-result-wide v18

    cmp-long v7, v7, v18

    if-eqz v7, :cond_6

    goto/16 :goto_b

    :cond_6
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v10, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    new-instance v4, LB1/q;

    const/4 v7, 0x0

    invoke-direct {v4, v9, v7}, LB1/q;-><init>(Lk2/l;Lb2/d;)V

    iput-object v11, v1, LB1/r;->e:LB2/a;

    iput-object v15, v1, LB1/r;->f:Ljava/lang/String;

    iput-object v7, v1, LB1/r;->g:Ld2/h;

    iput-wide v13, v1, LB1/r;->b:J

    const/4 v7, 0x2

    iput v7, v1, LB1/r;->h:I

    invoke-static {v2, v3, v4, v1}, Lt2/v;->A(JLk2/p;Ld2/c;)Ljava/lang/Object;

    move-result-object v2
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_4
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-ne v2, v5, :cond_7

    return-object v5

    :cond_7
    move-object v7, v11

    move-wide v4, v13

    :goto_1
    :try_start_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    sub-long/2addr v8, v4

    if-nez v2, :cond_8

    new-instance v0, Ljava/lang/StringBuilder;

    move-object/from16 v3, v17

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v3, "ms: \'"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_4

    :catch_2
    move-exception v0

    :goto_2
    move-object v6, v15

    goto :goto_8

    :catch_3
    move-exception v0

    :goto_3
    move-object v6, v15

    goto :goto_a

    :cond_8
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\' in "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, "ms"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v10, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_4
    move-object v11, v7

    goto :goto_c

    :goto_5
    move-object v7, v11

    goto :goto_d

    :goto_6
    move-object v7, v11

    goto :goto_2

    :goto_7
    move-object v7, v11

    goto :goto_3

    :catchall_1
    move-exception v0

    goto :goto_5

    :catch_4
    move-exception v0

    goto :goto_6

    :catch_5
    move-exception v0

    goto :goto_7

    :goto_8
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    move-object/from16 v4, v16

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "\': "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v10, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move-object v11, v7

    :goto_9
    const/4 v2, 0x0

    goto :goto_c

    :goto_a
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "\' was cancelled: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v10, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :cond_9
    :goto_b
    :try_start_5
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\' aborted after lock acquisition: Task is cancelled"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v10, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    goto :goto_9

    :goto_c
    check-cast v11, LB2/d;

    const/4 v3, 0x0

    invoke-virtual {v11, v3}, LB2/d;->e(Ljava/lang/Object;)V

    return-object v2

    :goto_d
    check-cast v7, LB2/d;

    const/4 v2, 0x0

    invoke-virtual {v7, v2}, LB2/d;->e(Ljava/lang/Object;)V

    throw v0

    :goto_e
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\' rejected: Task is cancelled"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v10, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    return-object v2
.end method
