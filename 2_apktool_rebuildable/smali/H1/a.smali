.class public final synthetic LH1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk2/q;


# instance fields
.field public final synthetic b:Lcom/jarvis/assistant/background/JarvisConversationService;

.field public final synthetic c:LJ1/b;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/background/JarvisConversationService;LJ1/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH1/a;->b:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object p2, p0, LH1/a;->c:LJ1/b;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v1, p0

    iget-object v0, v1, LH1/a;->b:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v1, LH1/a;->c:LJ1/b;

    move-object/from16 v3, p1

    check-cast v3, [B

    move-object/from16 v4, p2

    check-cast v4, Ljava/lang/Float;

    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    move-result v5

    move-object/from16 v6, p3

    check-cast v6, Lz1/a;

    sget-object v7, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    const-string v7, "chunk"

    invoke-static {v7, v3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v7, "frequencyData"

    invoke-static {v7, v6}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v7, Lcom/jarvis/assistant/background/JarvisConversationService;->D0:Lw2/v;

    invoke-virtual {v7}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Boolean;

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    if-eqz v7, :cond_2e

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    iget-wide v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->n:J

    sub-long v9, v7, v9

    const-wide/16 v11, 0x96

    cmp-long v9, v9, v11

    const/4 v10, 0x0

    if-gez v9, :cond_0

    iput v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->q:I

    goto/16 :goto_1a

    :cond_0
    iget-object v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    const/4 v11, 0x1

    if-eqz v9, :cond_1

    invoke-virtual {v9}, LL1/h;->d()Z

    move-result v9

    if-ne v9, v11, :cond_1

    goto :goto_0

    :cond_1
    iget-object v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->o0:Landroid/speech/tts/TextToSpeech;

    if-eqz v9, :cond_2

    invoke-virtual {v9}, Landroid/speech/tts/TextToSpeech;->isSpeaking()Z

    move-result v9

    if-ne v9, v11, :cond_2

    goto :goto_0

    :cond_2
    sget-object v9, Lcom/jarvis/assistant/background/JarvisConversationService;->J0:Lw2/v;

    invoke-virtual {v9}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v9

    sget-object v12, Lcom/jarvis/assistant/data/model/ConversationState;->SPEAKING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-ne v9, v12, :cond_9

    :goto_0
    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->t0:Lz1/e;

    if-eqz v4, :cond_8

    iget-boolean v4, v4, Lz1/e;->e:Z

    if-ne v4, v11, :cond_8

    const/high16 v4, 0x3e800000    # 0.25f

    cmpl-float v4, v5, v4

    if-lez v4, :cond_7

    iget v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->q:I

    add-int/2addr v4, v11

    iput v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->q:I

    const/4 v6, 0x4

    if-lt v4, v6, :cond_2e

    const-string v4, "JarvisService"

    new-instance v9, Ljava/lang/StringBuilder;

    const-string v12, "Headset voice barge-in: user spoke over assistant (amp="

    invoke-direct {v9, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v5, ")"

    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz v4, :cond_3

    invoke-virtual {v4}, LL1/h;->b()V

    :cond_3
    :try_start_0
    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->o0:Landroid/speech/tts/TextToSpeech;

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Landroid/speech/tts/TextToSpeech;->stop()I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_4
    sget-object v4, Lcom/jarvis/assistant/data/model/ConversationState;->LISTENING:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {v0, v4}, Lcom/jarvis/assistant/background/JarvisConversationService;->f0(Lcom/jarvis/assistant/data/model/ConversationState;)V

    iput-wide v7, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->m:J

    iput-boolean v11, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    iput-boolean v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->p:Z

    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-static {v4}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-static {v4}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    sget-object v4, Lcom/jarvis/assistant/background/JarvisConversationService;->Q0:Lw2/v;

    const-string v5, ""

    invoke-virtual {v4, v5}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v4, Lcom/jarvis/assistant/background/JarvisConversationService;->R0:Lw2/v;

    const-string v5, ""

    invoke-virtual {v4, v5}, Lw2/v;->g(Ljava/lang/Object;)V

    iput-boolean v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w0:Z

    iput v6, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->r:I

    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    monitor-enter v4

    :try_start_1
    iget-object v5, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->reset()V

    iget-object v5, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v5, v3}, Ljava/io/OutputStream;->write([B)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v4

    invoke-virtual {v2}, LJ1/b;->p()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-virtual {v2}, LJ1/b;->o()Z

    move-result v2

    if-nez v2, :cond_6

    :cond_5
    move v10, v11

    :cond_6
    iput-boolean v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    goto/16 :goto_1a

    :catchall_0
    move-exception v0

    monitor-exit v4

    throw v0

    :cond_7
    iput v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->q:I

    goto/16 :goto_1a

    :cond_8
    iput v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->q:I

    goto/16 :goto_1a

    :cond_9
    iget-object v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    const/16 v12, 0x3c

    if-eqz v9, :cond_d

    invoke-virtual {v9}, LM1/c;->d()Z

    move-result v9

    if-ne v9, v11, :cond_d

    :cond_a
    :goto_1
    iget-object v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->z:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v9}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_c

    iget-object v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->z:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v9}, Ljava/util/concurrent/ConcurrentLinkedQueue;->poll()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, [B

    if-nez v9, :cond_b

    goto :goto_2

    :cond_b
    iget-object v13, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz v13, :cond_a

    invoke-virtual {v13, v9}, LM1/c;->e([B)V

    goto :goto_1

    :cond_c
    :goto_2
    iget-object v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz v9, :cond_e

    invoke-virtual {v9, v3}, LM1/c;->e([B)V

    goto :goto_3

    :cond_d
    iget-object v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->z:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v9}, Ljava/util/concurrent/ConcurrentLinkedQueue;->size()I

    move-result v9

    if-ge v9, v12, :cond_e

    iget-object v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->z:Ljava/util/concurrent/ConcurrentLinkedQueue;

    array-length v13, v3

    invoke-static {v3, v13}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v13

    const-string v14, "copyOf(...)"

    invoke-static {v14, v13}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v9, v13}, Ljava/util/concurrent/ConcurrentLinkedQueue;->offer(Ljava/lang/Object;)Z

    :cond_e
    :goto_3
    const v9, 0x3dcccccd    # 0.1f

    cmpg-float v13, v5, v9

    if-gez v13, :cond_f

    iget v13, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->s:F

    const v14, 0x3f7851ec    # 0.97f

    mul-float/2addr v13, v14

    const v14, 0x3cf5c28f    # 0.03f

    mul-float/2addr v14, v5

    add-float/2addr v14, v13

    const v13, 0x3c75c28f    # 0.015f

    invoke-static {v14, v13, v9}, La/a;->l(FFF)F

    move-result v9

    iput v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->s:F

    :cond_f
    iget-object v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->y:Ljava/util/ArrayDeque;

    monitor-enter v9

    :try_start_2
    iget-object v13, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->y:Ljava/util/ArrayDeque;

    invoke-virtual {v13}, Ljava/util/ArrayDeque;->size()I

    move-result v13

    const/16 v14, 0xa

    if-lt v13, v14, :cond_10

    iget-object v13, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->y:Ljava/util/ArrayDeque;

    invoke-virtual {v13}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    goto :goto_4

    :catchall_1
    move-exception v0

    goto/16 :goto_19

    :cond_10
    :goto_4
    iget-object v13, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->y:Ljava/util/ArrayDeque;

    array-length v14, v3

    invoke-static {v3, v14}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v14

    const-string v15, "copyOf(...)"

    invoke-static {v15, v14}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v13, v14}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit v9

    iget v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->a0:F

    iget v13, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->s:F

    iget v14, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->b0:F

    mul-float/2addr v13, v14

    invoke-static {v9, v13}, Ljava/lang/Math;->max(FF)F

    move-result v9

    cmpl-float v5, v5, v9

    const/4 v9, 0x0

    const v13, 0x75300

    if-lez v5, :cond_17

    iget v5, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->q:I

    add-int/2addr v5, v11

    iput v5, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->q:I

    iput-wide v7, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->m:J

    sget-object v5, Lcom/jarvis/assistant/background/JarvisConversationService;->N0:Lw2/v;

    invoke-virtual {v5, v4}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v4, Lcom/jarvis/assistant/background/JarvisConversationService;->O0:Lw2/v;

    invoke-virtual {v4, v6}, Lw2/v;->g(Ljava/lang/Object;)V

    iget v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->q:I

    iget v5, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->c0:I

    if-lt v4, v5, :cond_2e

    iget-boolean v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    if-nez v4, :cond_14

    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-static {v4}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-static {v4}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    sget-object v4, Lcom/jarvis/assistant/background/JarvisConversationService;->Q0:Lw2/v;

    const-string v5, ""

    invoke-virtual {v4, v5}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v4, Lcom/jarvis/assistant/background/JarvisConversationService;->R0:Lw2/v;

    const-string v5, ""

    invoke-virtual {v4, v5}, Lw2/v;->g(Ljava/lang/Object;)V

    iput-boolean v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w0:Z

    iput v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->r:I

    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    monitor-enter v4

    :try_start_3
    iget-object v5, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->reset()V

    iget-object v5, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->y:Ljava/util/ArrayDeque;

    monitor-enter v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    :try_start_4
    iget-object v6, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->y:Ljava/util/ArrayDeque;

    invoke-virtual {v6}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    move-result-object v6

    const-string v7, "iterator(...)"

    invoke-static {v7, v6}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    :goto_5
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_11

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, [B

    iget-object v8, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v8, v7}, Ljava/io/OutputStream;->write([B)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_5

    :catchall_2
    move-exception v0

    goto :goto_8

    :cond_11
    :try_start_5
    monitor-exit v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    monitor-exit v4

    invoke-virtual {v2}, LJ1/b;->p()Z

    move-result v4

    if-eqz v4, :cond_13

    invoke-virtual {v2}, LJ1/b;->o()Z

    move-result v4

    if-nez v4, :cond_12

    goto :goto_6

    :cond_12
    move v4, v10

    goto :goto_7

    :cond_13
    :goto_6
    move v4, v11

    :goto_7
    iput-boolean v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    goto :goto_a

    :catchall_3
    move-exception v0

    goto :goto_9

    :goto_8
    :try_start_6
    monitor-exit v5

    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    :goto_9
    monitor-exit v4

    throw v0

    :cond_14
    :goto_a
    iput-boolean v11, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    iput-boolean v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->p:Z

    iget v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->r:I

    add-int/2addr v4, v11

    iput v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->r:I

    iget-boolean v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    if-nez v4, :cond_15

    invoke-virtual {v2}, LJ1/b;->p()Z

    move-result v4

    if-eqz v4, :cond_15

    invoke-virtual {v2}, LJ1/b;->o()Z

    move-result v4

    if-eqz v4, :cond_15

    iget v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->r:I

    const/16 v5, 0xf

    if-ne v4, v5, :cond_15

    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    monitor-enter v4

    :try_start_7
    iget-object v5, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v5
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    monitor-exit v4

    array-length v4, v5

    int-to-double v6, v4

    const-wide v10, 0x40bf400000000000L    # 8000.0

    cmpl-double v4, v6, v10

    if-ltz v4, :cond_15

    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    sget-object v6, Lt2/C;->a:LA2/e;

    new-instance v7, LH1/p;

    invoke-direct {v7, v5, v2, v0, v9}, LH1/p;-><init>([BLJ1/b;Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V

    const/4 v2, 0x2

    invoke-static {v4, v6, v9, v7, v2}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    goto :goto_b

    :catchall_4
    move-exception v0

    monitor-exit v4

    throw v0

    :cond_15
    :goto_b
    iget-object v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    monitor-enter v2

    :try_start_8
    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v4}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result v4

    if-ge v4, v13, :cond_16

    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v4, v3}, Ljava/io/OutputStream;->write([B)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    goto :goto_c

    :catchall_5
    move-exception v0

    goto :goto_d

    :cond_16
    :goto_c
    monitor-exit v2

    sget-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->J0:Lw2/v;

    invoke-virtual {v2}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, Lcom/jarvis/assistant/data/model/ConversationState;->LISTENING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-eq v2, v3, :cond_2e

    invoke-virtual {v0, v3}, Lcom/jarvis/assistant/background/JarvisConversationService;->f0(Lcom/jarvis/assistant/data/model/ConversationState;)V

    goto/16 :goto_1a

    :goto_d
    monitor-exit v2

    throw v0

    :cond_17
    iget v5, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->q:I

    if-lez v5, :cond_18

    add-int/lit8 v5, v5, -0x1

    iput v5, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->q:I

    :cond_18
    iget-wide v14, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->m:J

    sub-long v14, v7, v14

    iget-boolean v5, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    const-wide/16 v16, 0x1c2

    if-eqz v5, :cond_1a

    cmp-long v5, v14, v16

    if-gez v5, :cond_1a

    iget-object v5, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    monitor-enter v5

    :try_start_9
    iget-object v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v9}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result v9

    if-ge v9, v13, :cond_19

    iget-object v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v9, v3}, Ljava/io/OutputStream;->write([B)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    goto :goto_e

    :catchall_6
    move-exception v0

    goto :goto_f

    :cond_19
    :goto_e
    monitor-exit v5

    goto :goto_10

    :goto_f
    monitor-exit v5

    throw v0

    :cond_1a
    :goto_10
    sget-object v3, Lcom/jarvis/assistant/background/JarvisConversationService;->J0:Lw2/v;

    invoke-virtual {v3}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v5

    sget-object v9, Lcom/jarvis/assistant/data/model/ConversationState;->LISTENING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-ne v5, v9, :cond_2d

    sget-object v3, Lcom/jarvis/assistant/background/JarvisConversationService;->N0:Lw2/v;

    invoke-virtual {v3, v4}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v3, Lcom/jarvis/assistant/background/JarvisConversationService;->O0:Lw2/v;

    invoke-virtual {v3, v6}, Lw2/v;->g(Ljava/lang/Object;)V

    cmp-long v3, v14, v16

    if-lez v3, :cond_2e

    invoke-virtual {v2}, LJ1/b;->p()Z

    move-result v3

    if-eqz v3, :cond_22

    invoke-virtual {v2}, LJ1/b;->o()Z

    move-result v3

    if-eqz v3, :cond_22

    iget-wide v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->x:J

    sub-long v3, v7, v3

    const-wide/32 v5, 0x1d4c0

    cmp-long v3, v3, v5

    if-gez v3, :cond_1b

    iput-wide v7, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->x:J

    iput-boolean v11, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    invoke-virtual {v0, v11}, Lcom/jarvis/assistant/background/JarvisConversationService;->d0(Z)V

    goto/16 :goto_14

    :cond_1b
    iget-boolean v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    if-nez v3, :cond_22

    iget-object v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    monitor-enter v3

    :try_start_a
    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v4}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v4
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    monitor-exit v3

    array-length v3, v4

    int-to-double v5, v3

    const-wide v13, 0x40c2c00000000000L    # 9600.0

    cmpl-double v3, v5, v13

    if-ltz v3, :cond_1f

    sget-object v3, Lz1/g;->a:Lz1/g;

    invoke-virtual {v3, v4, v2}, Lz1/g;->c([BLJ1/b;)Lz1/h;

    move-result-object v3

    iget-boolean v4, v3, Lz1/h;->a:Z

    if-nez v4, :cond_1e

    iget v4, v3, Lz1/h;->b:F

    iget v5, v3, Lz1/h;->d:F

    const v6, 0x3faccccd    # 1.35f

    mul-float/2addr v5, v6

    cmpg-float v4, v4, v5

    if-gez v4, :cond_1c

    goto :goto_11

    :cond_1c
    iput-boolean v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz v4, :cond_1d

    invoke-virtual {v4}, LL1/h;->b()V

    :cond_1d
    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-static {v4}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    sget-object v4, Lcom/jarvis/assistant/background/JarvisConversationService;->R0:Lw2/v;

    const-string v5, ""

    invoke-virtual {v4, v5}, Lw2/v;->g(Ljava/lang/Object;)V

    const-string v4, "JarvisService"

    iget v5, v3, Lz1/h;->b:F

    iget v3, v3, Lz1/h;->d:F

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Speech verification rejected: Non-owner (dist: "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v5, ", thr: "

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v3, ")"

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v4, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v0, v10}, Lcom/jarvis/assistant/background/JarvisConversationService;->d0(Z)V

    goto :goto_14

    :cond_1e
    :goto_11
    iput-wide v7, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->x:J

    iput-boolean v11, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    const-string v4, "JarvisService"

    iget v5, v3, Lz1/h;->b:F

    iget v3, v3, Lz1/h;->c:I

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Speech verification passed: Owner confirmed (dist: "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v5, ", sim: "

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "%)"

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v4, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v0, v11}, Lcom/jarvis/assistant/background/JarvisConversationService;->d0(Z)V

    goto :goto_14

    :cond_1f
    invoke-virtual {v2}, LJ1/b;->p()Z

    move-result v3

    if-eqz v3, :cond_21

    invoke-virtual {v2}, LJ1/b;->o()Z

    move-result v3

    if-nez v3, :cond_20

    goto :goto_12

    :cond_20
    move v3, v10

    goto :goto_13

    :cond_21
    :goto_12
    move v3, v11

    :goto_13
    iput-boolean v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    iget-boolean v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    if-nez v3, :cond_22

    invoke-virtual {v0, v10}, Lcom/jarvis/assistant/background/JarvisConversationService;->d0(Z)V

    goto :goto_14

    :catchall_7
    move-exception v0

    monitor-exit v3

    throw v0

    :cond_22
    :goto_14
    iget v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->r:I

    iget v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->d0:I

    if-ge v3, v4, :cond_24

    iget-object v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-static {v3}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v3

    if-lez v3, :cond_23

    goto :goto_15

    :cond_23
    iput-boolean v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    iput-boolean v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->p:Z

    sget-object v2, Lcom/jarvis/assistant/data/model/ConversationState;->IDLE:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {v0, v2}, Lcom/jarvis/assistant/background/JarvisConversationService;->f0(Lcom/jarvis/assistant/data/model/ConversationState;)V

    goto/16 :goto_1a

    :cond_24
    :goto_15
    invoke-virtual {v2}, LJ1/b;->p()Z

    move-result v3

    if-eqz v3, :cond_29

    invoke-virtual {v2}, LJ1/b;->o()Z

    move-result v2

    if-eqz v2, :cond_29

    iget-boolean v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    if-nez v2, :cond_29

    iget-object v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "toString(...)"

    invoke-static {v3, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v2}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "JarvisService"

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Non-owner speech ended: \'"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\'; IGNORING utterance, suppressing reply, and recording to history."

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v3

    instance-of v4, v3, Lcom/jarvis/assistant/JarvisApp;

    if-eqz v4, :cond_25

    move-object v9, v3

    check-cast v9, Lcom/jarvis/assistant/JarvisApp;

    goto :goto_16

    :cond_25
    const/4 v9, 0x0

    :goto_16
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_26

    goto :goto_17

    :cond_26
    const-string v2, "(Unrecognized voice)"

    :goto_17
    if-eqz v9, :cond_27

    invoke-virtual {v9}, Lcom/jarvis/assistant/JarvisApp;->a()LG1/h;

    move-result-object v3

    const-string v4, "[Non-Owner Voice]: "

    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v4, "[IGNORED] Voice not recognized as owner"

    invoke-virtual {v3, v2, v4}, LG1/h;->b(Ljava/lang/String;Ljava/lang/String;)V

    :cond_27
    iget-object v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz v2, :cond_28

    invoke-virtual {v2}, LL1/h;->b()V

    :cond_28
    iget-object v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-static {v2}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    iget-object v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-static {v2}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    sget-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->Q0:Lw2/v;

    const-string v3, ""

    invoke-virtual {v2, v3}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->R0:Lw2/v;

    const-string v3, ""

    invoke-virtual {v2, v3}, Lw2/v;->g(Ljava/lang/Object;)V

    iput-boolean v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    iput-boolean v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->p:Z

    iput v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->q:I

    iput v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->r:I

    iget-object v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    monitor-enter v2

    :try_start_b
    iget-object v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->reset()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    monitor-exit v2

    sget-object v2, Lcom/jarvis/assistant/data/model/ConversationState;->IDLE:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {v0, v2}, Lcom/jarvis/assistant/background/JarvisConversationService;->f0(Lcom/jarvis/assistant/data/model/ConversationState;)V

    invoke-virtual {v0, v10}, Lcom/jarvis/assistant/background/JarvisConversationService;->d0(Z)V

    goto :goto_1a

    :catchall_8
    move-exception v0

    monitor-exit v2

    throw v0

    :cond_29
    iget-boolean v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->p:Z

    if-nez v2, :cond_2b

    iput-boolean v11, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->p:Z

    sget-object v2, LW1/d;->s:LU0/e;

    invoke-virtual {v2}, LU0/e;->p()LW1/d;

    move-result-object v3

    iget-object v3, v3, LW1/d;->h:Ll0/d;

    iget-object v3, v3, Ll0/d;->c:Ljava/lang/Object;

    check-cast v3, Lw2/n;

    check-cast v3, Lw2/v;

    invoke-virtual {v3}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_2b

    invoke-virtual {v2}, LU0/e;->p()LW1/d;

    move-result-object v2

    invoke-virtual {v2, v12}, LW1/d;->a(I)[B

    move-result-object v2

    if-eqz v2, :cond_2b

    array-length v3, v2

    if-nez v3, :cond_2a

    goto :goto_18

    :cond_2a
    iget-object v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz v3, :cond_2b

    invoke-virtual {v3, v2}, LM1/c;->g([B)V

    :cond_2b
    :goto_18
    sget-object v2, Lcom/jarvis/assistant/data/model/ConversationState;->THINKING:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {v0, v2}, Lcom/jarvis/assistant/background/JarvisConversationService;->f0(Lcom/jarvis/assistant/data/model/ConversationState;)V

    iget-object v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->t:Lt2/m0;

    const/4 v3, 0x0

    if-eqz v2, :cond_2c

    invoke-virtual {v2, v3}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_2c
    iget-object v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    new-instance v4, LH1/r;

    invoke-direct {v4, v0, v3}, LH1/r;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V

    const/4 v5, 0x3

    invoke-static {v2, v3, v3, v4, v5}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    move-result-object v2

    iput-object v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->t:Lt2/m0;

    goto :goto_1a

    :cond_2d
    invoke-virtual {v3}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    sget-object v2, Lcom/jarvis/assistant/data/model/ConversationState;->IDLE:Lcom/jarvis/assistant/data/model/ConversationState;

    if-ne v0, v2, :cond_2e

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->N0:Lw2/v;

    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v0, v2}, Lw2/v;->g(Ljava/lang/Object;)V

    goto :goto_1a

    :goto_19
    monitor-exit v9

    throw v0

    :cond_2e
    :goto_1a
    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0
.end method
