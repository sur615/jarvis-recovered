.class public final Lz1/b;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:[B

.field public c:Landroid/media/AudioRecord;

.field public d:I

.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Landroid/media/AudioRecord;

.field public final synthetic h:Lz1/c;

.field public final synthetic i:I


# direct methods
.method public constructor <init>(Landroid/media/AudioRecord;Lz1/c;ILb2/d;)V
    .locals 0

    iput-object p1, p0, Lz1/b;->g:Landroid/media/AudioRecord;

    iput-object p2, p0, Lz1/b;->h:Lz1/c;

    iput p3, p0, Lz1/b;->i:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 4

    new-instance v0, Lz1/b;

    iget-object v1, p0, Lz1/b;->h:Lz1/c;

    iget v2, p0, Lz1/b;->i:I

    iget-object v3, p0, Lz1/b;->g:Landroid/media/AudioRecord;

    invoke-direct {v0, v3, v1, v2, p2}, Lz1/b;-><init>(Landroid/media/AudioRecord;Lz1/c;ILb2/d;)V

    iput-object p1, v0, Lz1/b;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, Lz1/b;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, Lz1/b;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, Lz1/b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    move-object/from16 v1, p0

    sget-object v2, Lc2/a;->b:Lc2/a;

    iget v0, v1, Lz1/b;->e:I

    iget-object v3, v1, Lz1/b;->h:Lz1/c;

    const/4 v4, 0x1

    const/4 v7, 0x5

    const/4 v8, 0x4

    const/4 v9, 0x3

    const/4 v10, 0x2

    const/4 v11, 0x0

    const-string v12, "AudioRecorder"

    iget-object v13, v3, Lz1/c;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    if-eqz v0, :cond_6

    if-eq v0, v4, :cond_5

    if-eq v0, v10, :cond_4

    if-eq v0, v9, :cond_3

    if-eq v0, v8, :cond_2

    if-ne v0, v7, :cond_1

    iget-object v0, v1, Lz1/b;->c:Landroid/media/AudioRecord;

    iget-object v14, v1, Lz1/b;->b:[B

    iget-object v15, v1, Lz1/b;->f:Ljava/lang/Object;

    check-cast v15, Lt2/t;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v6, v8

    const-wide/16 v4, 0x3e8

    move v8, v7

    :cond_0
    move-object v7, v14

    move-object v14, v0

    move-object v0, v15

    goto/16 :goto_c

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v14, v1, Lz1/b;->c:Landroid/media/AudioRecord;

    iget-object v15, v1, Lz1/b;->b:[B

    iget-object v0, v1, Lz1/b;->f:Ljava/lang/Object;

    move-object/from16 v16, v0

    check-cast v16, Lt2/t;

    :try_start_0
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move v6, v8

    move v5, v9

    move-object v7, v15

    move-object/from16 v0, v16

    goto/16 :goto_a

    :catch_0
    move-exception v0

    move-object v7, v0

    move v6, v8

    move v5, v9

    move-object v0, v14

    move-object v14, v15

    move-object/from16 v15, v16

    goto/16 :goto_b

    :cond_3
    iget-object v0, v1, Lz1/b;->c:Landroid/media/AudioRecord;

    iget-object v14, v1, Lz1/b;->b:[B

    iget-object v15, v1, Lz1/b;->f:Ljava/lang/Object;

    check-cast v15, Lt2/t;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v5, v9

    move-object v7, v14

    move-object v14, v0

    goto/16 :goto_7

    :cond_4
    iget v0, v1, Lz1/b;->d:I

    iget-object v14, v1, Lz1/b;->c:Landroid/media/AudioRecord;

    iget-object v15, v1, Lz1/b;->b:[B

    iget-object v7, v1, Lz1/b;->f:Ljava/lang/Object;

    check-cast v7, Lt2/t;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move/from16 v17, v0

    goto/16 :goto_4

    :cond_5
    iget v7, v1, Lz1/b;->d:I

    iget-object v14, v1, Lz1/b;->c:Landroid/media/AudioRecord;

    iget-object v15, v1, Lz1/b;->b:[B

    iget-object v0, v1, Lz1/b;->f:Ljava/lang/Object;

    move-object/from16 v17, v0

    check-cast v17, Lt2/t;

    :try_start_1
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    move v5, v7

    move-object/from16 v7, v17

    goto/16 :goto_3

    :catch_1
    move-exception v0

    move v5, v7

    move-object/from16 v7, v17

    goto/16 :goto_5

    :cond_6
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object v0, v1, Lz1/b;->f:Ljava/lang/Object;

    check-cast v0, Lt2/t;

    const/16 v7, -0x13

    :try_start_2
    invoke-static {v7}, Landroid/os/Process;->setThreadPriority(I)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    const/16 v7, 0x280

    new-array v7, v7, [B

    iget-object v14, v1, Lz1/b;->g:Landroid/media/AudioRecord;

    :goto_0
    invoke-static {v0}, Lt2/v;->o(Lt2/t;)Z

    move-result v15

    if-eqz v15, :cond_12

    invoke-virtual {v13}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v15

    if-eqz v15, :cond_12

    move-object v15, v7

    move/from16 v17, v11

    move-object v7, v0

    :goto_1
    invoke-static {v7}, Lt2/v;->o(Lt2/t;)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-virtual {v13}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_a

    if-eqz v14, :cond_a

    :try_start_3
    array-length v0, v15

    invoke-virtual {v14, v15, v11, v0}, Landroid/media/AudioRecord;->read([BII)I

    move-result v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_6

    if-lez v0, :cond_8

    :try_start_4
    invoke-static {v0, v15}, Lu1/a;->a(I[B)Lz1/a;

    move-result-object v5

    iget-object v6, v3, Lz1/c;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v6
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    iget-object v8, v3, Lz1/c;->a:LH1/a;

    if-nez v6, :cond_7

    :try_start_5
    invoke-static {v15, v0}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v0

    const-string v6, "copyOf(...)"

    invoke-static {v6, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iget v6, v5, Lz1/a;->a:F

    new-instance v9, Ljava/lang/Float;

    invoke-direct {v9, v6}, Ljava/lang/Float;-><init>(F)V

    invoke-virtual {v8, v0, v9, v5}, LH1/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    goto :goto_2

    :catch_3
    move-exception v0

    move v5, v11

    goto/16 :goto_5

    :cond_7
    :try_start_6
    new-array v0, v11, [B

    new-instance v5, Ljava/lang/Float;

    const/4 v6, 0x0

    invoke-direct {v5, v6}, Ljava/lang/Float;-><init>(F)V

    new-instance v9, Lz1/a;

    const/16 v11, 0x1f

    invoke-direct {v9, v11, v6}, Lz1/a;-><init>(IF)V

    invoke-virtual {v8, v0, v5, v9}, LH1/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_4

    :goto_2
    const/4 v8, 0x4

    const/4 v9, 0x3

    const/4 v11, 0x0

    const/16 v17, 0x0

    goto :goto_1

    :catch_4
    move-exception v0

    const/4 v5, 0x0

    goto :goto_5

    :cond_8
    if-gez v0, :cond_c

    add-int/lit8 v5, v17, 0x1

    :try_start_7
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "AudioRecord read error code: "

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " (error count: "

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v12, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    iput-object v7, v1, Lz1/b;->f:Ljava/lang/Object;

    iput-object v15, v1, Lz1/b;->b:[B

    iput-object v14, v1, Lz1/b;->c:Landroid/media/AudioRecord;

    iput v5, v1, Lz1/b;->d:I

    iput v4, v1, Lz1/b;->e:I

    const-wide/16 v8, 0x28

    invoke-static {v8, v9, v1}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_9

    return-object v2

    :cond_9
    :goto_3
    const/16 v0, 0xa

    if-le v5, v0, :cond_b

    invoke-virtual {v13}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_b

    const-string v0, "Consecutive AudioRecord read errors exceeded limit. Attempting auto-recovery..."

    invoke-static {v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_5

    :cond_a
    move-object v0, v7

    move-object v7, v15

    goto :goto_6

    :catch_5
    move-exception v0

    goto :goto_5

    :cond_b
    move/from16 v17, v5

    :cond_c
    :goto_4
    const/4 v8, 0x4

    const/4 v9, 0x3

    const/4 v11, 0x0

    goto/16 :goto_1

    :catch_6
    move-exception v0

    move/from16 v5, v17

    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v6

    const-string v8, "Exception during AudioRecord read loop: "

    invoke-static {v8, v6, v12, v0}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    iput-object v7, v1, Lz1/b;->f:Ljava/lang/Object;

    iput-object v15, v1, Lz1/b;->b:[B

    iput-object v14, v1, Lz1/b;->c:Landroid/media/AudioRecord;

    iput v5, v1, Lz1/b;->d:I

    iput v10, v1, Lz1/b;->e:I

    const-wide/16 v8, 0x32

    invoke-static {v8, v9, v1}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_b

    return-object v2

    :goto_6
    invoke-static {v0}, Lt2/v;->o(Lt2/t;)Z

    move-result v5

    if-eqz v5, :cond_11

    invoke-virtual {v13}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v5

    if-eqz v5, :cond_11

    iput-object v0, v1, Lz1/b;->f:Ljava/lang/Object;

    iput-object v7, v1, Lz1/b;->b:[B

    iput-object v14, v1, Lz1/b;->c:Landroid/media/AudioRecord;

    const/4 v5, 0x3

    iput v5, v1, Lz1/b;->e:I

    const-wide/16 v8, 0x190

    invoke-static {v8, v9, v1}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v2, :cond_d

    return-object v2

    :cond_d
    move-object v15, v0

    :goto_7
    if-eqz v14, :cond_e

    :try_start_8
    invoke-virtual {v14}, Landroid/media/AudioRecord;->release()V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_7

    :catch_7
    :cond_e
    :try_start_9
    new-instance v6, Landroid/media/AudioRecord;

    iget v0, v1, Lz1/b;->i:I

    const/16 v21, 0x10

    const/16 v22, 0x2

    const/16 v19, 0x7

    const/16 v20, 0x3e80

    move-object/from16 v18, v6

    move/from16 v23, v0

    invoke-direct/range {v18 .. v23}, Landroid/media/AudioRecord;-><init>(IIIII)V

    invoke-virtual {v6}, Landroid/media/AudioRecord;->getState()I

    move-result v0

    if-ne v0, v4, :cond_f

    invoke-virtual {v6}, Landroid/media/AudioRecord;->startRecording()V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_9

    :try_start_a
    iput-object v6, v3, Lz1/c;->b:Landroid/media/AudioRecord;

    const-string v0, "AudioRecord successfully auto-recovered and restarted!"

    invoke-static {v12, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ld2/f;->b(I)Ljava/lang/Integer;
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_8

    move v9, v5

    move-object v14, v6

    move-object v0, v15

    const/4 v8, 0x4

    :goto_8
    const/4 v11, 0x0

    goto/16 :goto_0

    :catch_8
    move-exception v0

    move-object v14, v7

    move-object v7, v0

    move-object v0, v6

    const/4 v6, 0x4

    goto :goto_b

    :catch_9
    move-exception v0

    const/4 v6, 0x4

    :goto_9
    move-object/from16 v24, v7

    move-object v7, v0

    move-object v0, v14

    move-object/from16 v14, v24

    goto :goto_b

    :cond_f
    :try_start_b
    invoke-virtual {v6}, Landroid/media/AudioRecord;->release()V

    iput-object v15, v1, Lz1/b;->f:Ljava/lang/Object;

    iput-object v7, v1, Lz1/b;->b:[B

    iput-object v14, v1, Lz1/b;->c:Landroid/media/AudioRecord;
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_9

    const/4 v6, 0x4

    :try_start_c
    iput v6, v1, Lz1/b;->e:I

    const-wide/16 v8, 0x3e8

    invoke-static {v8, v9, v1}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_a

    if-ne v0, v2, :cond_10

    return-object v2

    :cond_10
    move-object v0, v15

    :goto_a
    move v9, v5

    move v8, v6

    goto :goto_8

    :catch_a
    move-exception v0

    goto :goto_9

    :goto_b
    invoke-virtual {v7}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v7

    const-string v8, "AudioRecord auto-recovery failed: "

    invoke-static {v8, v7, v12}, Lt/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iput-object v15, v1, Lz1/b;->f:Ljava/lang/Object;

    iput-object v14, v1, Lz1/b;->b:[B

    iput-object v0, v1, Lz1/b;->c:Landroid/media/AudioRecord;

    const/4 v8, 0x5

    iput v8, v1, Lz1/b;->e:I

    const-wide/16 v4, 0x3e8

    invoke-static {v4, v5, v1}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v2, :cond_0

    return-object v2

    :goto_c
    move v8, v6

    const/4 v4, 0x1

    const/4 v9, 0x3

    goto :goto_8

    :cond_11
    const-wide/16 v4, 0x3e8

    const/4 v6, 0x4

    const/4 v8, 0x5

    goto :goto_c

    :cond_12
    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0
.end method
