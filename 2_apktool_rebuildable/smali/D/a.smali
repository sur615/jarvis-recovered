.class public final synthetic LD/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LD/a;->b:I

    iput-object p2, p0, LD/a;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a()V
    .locals 9

    iget-object v0, p0, LD/a;->c:Ljava/lang/Object;

    check-cast v0, LL1/h;

    const/16 v1, -0x13

    :try_start_0
    invoke-static {v1}, Landroid/os/Process;->setThreadPriority(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/4 v1, 0x0

    :goto_0
    move v2, v1

    :cond_0
    :goto_1
    iget-object v3, v0, LL1/h;->a:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v3

    if-eqz v3, :cond_8

    :try_start_1
    iget-object v3, v0, LL1/h;->b:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v3

    if-nez v3, :cond_3

    iget-object v3, v0, LL1/h;->g:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/LinkedBlockingQueue;

    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v5, 0x1e

    invoke-virtual {v3, v5, v6, v4}, Ljava/util/concurrent/LinkedBlockingQueue;->poll(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    if-eqz v3, :cond_0

    array-length v4, v3

    if-nez v4, :cond_1

    goto :goto_1

    :cond_1
    iget-object v4, v0, LL1/h;->i:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v4, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v4, v0, LL1/h;->b:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3

    :try_start_2
    iget-object v2, v0, LL1/h;->c:Ljava/lang/Object;

    check-cast v2, LH1/c;

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v2, v4}, LH1/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v0, LL1/h;->f:Ljava/lang/Object;

    monitor-enter v2
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    :try_start_3
    iget-object v4, v0, LL1/h;->e:Ljava/lang/Object;

    check-cast v4, Landroid/media/AudioTrack;

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Landroid/media/AudioTrack;->getState()I

    move-result v6

    if-ne v6, v5, :cond_2

    invoke-virtual {v4}, Landroid/media/AudioTrack;->getPlayState()I

    move-result v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    const/4 v6, 0x3

    if-eq v5, v6, :cond_2

    :try_start_4
    invoke-virtual {v4}, Landroid/media/AudioTrack;->play()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v3

    goto :goto_3

    :catch_1
    move-exception v4

    :try_start_5
    const-string v5, "AudioPlayer"

    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Error calling play(): "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v5, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :cond_2
    :goto_2
    :try_start_6
    monitor-exit v2

    invoke-virtual {v0, v3}, LL1/h;->e([B)V

    array-length v2, v3

    invoke-static {v2, v3}, Lu1/a;->b(I[B)F

    move-result v2

    iget-object v3, v0, LL1/h;->d:Ljava/lang/Object;

    check-cast v3, LB1/a;

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v3, v2}, LB1/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_0

    :catch_2
    move-exception v2

    move v3, v1

    goto/16 :goto_5

    :goto_3
    monitor-exit v2

    throw v3
    :try_end_6
    .catch Ljava/lang/InterruptedException; {:try_start_6 .. :try_end_6} :catch_4
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2

    :catch_3
    move-exception v3

    move-object v8, v3

    move v3, v2

    move-object v2, v8

    goto :goto_5

    :cond_3
    :try_start_7
    iget-object v3, v0, LL1/h;->g:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/LinkedBlockingQueue;

    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v5, 0x14

    invoke-virtual {v3, v5, v6, v4}, Ljava/util/concurrent/LinkedBlockingQueue;->poll(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    if-eqz v3, :cond_5

    array-length v4, v3
    :try_end_7
    .catch Ljava/lang/InterruptedException; {:try_start_7 .. :try_end_7} :catch_4
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3

    if-nez v4, :cond_4

    goto :goto_4

    :cond_4
    :try_start_8
    array-length v2, v3

    invoke-static {v2, v3}, Lu1/a;->b(I[B)F

    move-result v2

    iget-object v4, v0, LL1/h;->d:Ljava/lang/Object;

    check-cast v4, LB1/a;

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v4, v2}, LB1/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0, v3}, LL1/h;->e([B)V
    :try_end_8
    .catch Ljava/lang/InterruptedException; {:try_start_8 .. :try_end_8} :catch_4
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_2

    goto/16 :goto_0

    :cond_5
    :goto_4
    add-int/lit8 v2, v2, 0x1

    :try_start_9
    iget-object v3, v0, LL1/h;->i:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v3

    if-eqz v3, :cond_6

    const/16 v3, 0x8

    if-ge v2, v3, :cond_7

    :cond_6
    const/16 v3, 0x28

    if-lt v2, v3, :cond_0

    :cond_7
    iget-object v3, v0, LL1/h;->b:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v3, v0, LL1/h;->b:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v3, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v3, v0, LL1/h;->c:Ljava/lang/Object;

    check-cast v3, LH1/c;

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v3, v4}, LH1/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v0, LL1/h;->d:Ljava/lang/Object;

    check-cast v3, LB1/a;

    const/4 v4, 0x0

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v3, v4}, LB1/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_9
    .catch Ljava/lang/InterruptedException; {:try_start_9 .. :try_end_9} :catch_4
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_3

    goto/16 :goto_1

    :goto_5
    const-string v4, "AudioPlayer"

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    const-string v5, "Error in playback worker: "

    invoke-static {v5, v2, v4}, Lt/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move v2, v3

    goto/16 :goto_1

    :catch_4
    :cond_8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 20

    move-object/from16 v1, p0

    const/4 v0, 0x0

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    iget v5, v1, LD/a;->b:I

    packed-switch v5, :pswitch_data_0

    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v0, [B

    :try_start_0
    new-instance v3, Landroid/media/AudioAttributes$Builder;

    invoke-direct {v3}, Landroid/media/AudioAttributes$Builder;-><init>()V

    const/16 v5, 0x10

    invoke-virtual {v3, v5}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    move-result-object v3

    const/4 v5, 0x4

    invoke-virtual {v3, v5}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    move-result-object v3

    invoke-virtual {v3}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    move-result-object v3

    new-instance v6, Landroid/media/AudioFormat$Builder;

    invoke-direct {v6}, Landroid/media/AudioFormat$Builder;-><init>()V

    const v7, 0xac44

    invoke-virtual {v6, v7}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    move-result-object v6

    invoke-virtual {v6, v5}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    move-result-object v5

    invoke-virtual {v5, v2}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    move-result-object v5

    invoke-virtual {v5}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    move-result-object v5

    new-instance v6, Landroid/media/AudioTrack$Builder;

    invoke-direct {v6}, Landroid/media/AudioTrack$Builder;-><init>()V

    invoke-virtual {v6, v3}, Landroid/media/AudioTrack$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioTrack$Builder;

    move-result-object v3

    invoke-virtual {v3, v5}, Landroid/media/AudioTrack$Builder;->setAudioFormat(Landroid/media/AudioFormat;)Landroid/media/AudioTrack$Builder;

    move-result-object v3

    array-length v5, v0

    invoke-virtual {v3, v5}, Landroid/media/AudioTrack$Builder;->setBufferSizeInBytes(I)Landroid/media/AudioTrack$Builder;

    move-result-object v3

    invoke-virtual {v3, v4}, Landroid/media/AudioTrack$Builder;->setTransferMode(I)Landroid/media/AudioTrack$Builder;

    move-result-object v3

    invoke-virtual {v3}, Landroid/media/AudioTrack$Builder;->build()Landroid/media/AudioTrack;

    move-result-object v3

    const-string v5, "build(...)"

    invoke-static {v5, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    array-length v5, v0

    invoke-virtual {v3, v0, v4, v5}, Landroid/media/AudioTrack;->write([BII)I

    invoke-virtual {v3}, Landroid/media/AudioTrack;->play()V

    array-length v0, v0

    div-int/2addr v0, v2

    int-to-long v4, v0

    const-wide/16 v8, 0x3e8

    mul-long/2addr v4, v8

    int-to-long v6, v7

    div-long/2addr v4, v6

    const/16 v0, 0x3c

    int-to-long v6, v0

    add-long/2addr v4, v6

    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-virtual {v3}, Landroid/media/AudioTrack;->stop()V

    invoke-virtual {v3}, Landroid/media/AudioTrack;->release()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v2, "Error playing sound effect: "

    const-string v3, "JarvisSoundEffects"

    invoke-static {v2, v0, v3}, Lt/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :catch_1
    :goto_0
    return-void

    :pswitch_0
    invoke-direct/range {p0 .. p0}, LD/a;->a()V

    return-void

    :pswitch_1
    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/timepicker/e;

    invoke-virtual {v0}, Lcom/google/android/material/timepicker/e;->l()V

    return-void

    :pswitch_2
    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v0, Lb/p;

    invoke-static {v0}, Lb/p;->a(Lb/p;)V

    return-void

    :pswitch_3
    const-string v2, "this$0"

    iget-object v3, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v3, Lb/k;

    invoke-static {v2, v3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, v3, Lb/k;->c:Ljava/lang/Runnable;

    if-eqz v2, :cond_0

    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    iput-object v0, v3, Lb/k;->c:Ljava/lang/Runnable;

    :cond_0
    return-void

    :pswitch_4
    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/room/InvalidationTracker;

    invoke-static {v0}, Landroidx/room/InvalidationTracker;->a(Landroidx/room/InvalidationTracker;)V

    return-void

    :pswitch_5
    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/lifecycle/K;

    const-string v2, "this$0"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget v2, v0, Landroidx/lifecycle/K;->c:I

    iget-object v4, v0, Landroidx/lifecycle/K;->g:Landroidx/lifecycle/x;

    if-nez v2, :cond_1

    iput-boolean v3, v0, Landroidx/lifecycle/K;->d:Z

    sget-object v2, Landroidx/lifecycle/n;->ON_PAUSE:Landroidx/lifecycle/n;

    invoke-virtual {v4, v2}, Landroidx/lifecycle/x;->d(Landroidx/lifecycle/n;)V

    :cond_1
    iget v2, v0, Landroidx/lifecycle/K;->b:I

    if-nez v2, :cond_2

    iget-boolean v2, v0, Landroidx/lifecycle/K;->d:Z

    if-eqz v2, :cond_2

    sget-object v2, Landroidx/lifecycle/n;->ON_STOP:Landroidx/lifecycle/n;

    invoke-virtual {v4, v2}, Landroidx/lifecycle/x;->d(Landroidx/lifecycle/n;)V

    iput-boolean v3, v0, Landroidx/lifecycle/K;->e:Z

    :cond_2
    return-void

    :pswitch_6
    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, LZ/r;

    const-string v0, "fetchFonts result is not OK. ("

    iget-object v5, v3, LZ/r;->e:Ljava/lang/Object;

    monitor-enter v5

    :try_start_2
    iget-object v6, v3, LZ/r;->i:La/a;

    if-nez v6, :cond_3

    monitor-exit v5

    goto/16 :goto_6

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :cond_3
    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {v3}, LZ/r;->c()LM/h;

    move-result-object v5

    iget v6, v5, LM/h;->e:I

    if-ne v6, v2, :cond_4

    iget-object v2, v3, LZ/r;->e:Ljava/lang/Object;

    monitor-enter v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    monitor-exit v2

    goto :goto_1

    :catchall_1
    move-exception v0

    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :catchall_2
    move-exception v0

    goto/16 :goto_4

    :cond_4
    :goto_1
    if-nez v6, :cond_7

    :try_start_6
    const-string v0, "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface"

    sget v2, LL/j;->a:I

    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    iget-object v0, v3, LZ/r;->d:LU0/e;

    iget-object v2, v3, LZ/r;->b:Landroid/content/Context;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    filled-new-array {v5}, [LM/h;

    move-result-object v0

    sget-object v6, LG/g;->a:LK2/l;

    invoke-virtual {v6, v2, v0, v4}, LK2/l;->l(Landroid/content/Context;[LM/h;I)Landroid/graphics/Typeface;

    move-result-object v0

    iget-object v2, v3, LZ/r;->b:Landroid/content/Context;

    iget-object v4, v5, LM/h;->a:Landroid/net/Uri;

    invoke-static {v2, v4}, LS2/a;->I(Landroid/content/Context;Landroid/net/Uri;)Ljava/nio/MappedByteBuffer;

    move-result-object v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    if-eqz v2, :cond_6

    if-eqz v0, :cond_6

    :try_start_7
    const-string v4, "EmojiCompat.MetadataRepo.create"

    invoke-static {v4}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    new-instance v4, LB/j;

    invoke-static {v2}, LK2/l;->x0(Ljava/nio/MappedByteBuffer;)La0/b;

    move-result-object v2

    invoke-direct {v4, v0, v2}, LB/j;-><init>(Landroid/graphics/Typeface;La0/b;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    :try_start_8
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    :try_start_9
    invoke-static {}, Landroid/os/Trace;->endSection()V

    iget-object v2, v3, LZ/r;->e:Ljava/lang/Object;

    monitor-enter v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    :try_start_a
    iget-object v0, v3, LZ/r;->i:La/a;

    if-eqz v0, :cond_5

    invoke-virtual {v0, v4}, La/a;->J(LB/j;)V

    goto :goto_2

    :catchall_3
    move-exception v0

    goto :goto_3

    :cond_5
    :goto_2
    monitor-exit v2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    :try_start_b
    invoke-virtual {v3}, LZ/r;->b()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    goto :goto_6

    :goto_3
    :try_start_c
    monitor-exit v2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    :try_start_d
    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    :catchall_4
    move-exception v0

    :try_start_e
    sget v2, LL/j;->a:I

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :cond_6
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v2, "Unable to open file."

    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_5

    :catchall_5
    move-exception v0

    :try_start_f
    sget v2, LL/j;->a:I

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :cond_7
    new-instance v2, Ljava/lang/RuntimeException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    :goto_4
    iget-object v2, v3, LZ/r;->e:Ljava/lang/Object;

    monitor-enter v2

    :try_start_10
    iget-object v4, v3, LZ/r;->i:La/a;

    if-eqz v4, :cond_8

    invoke-virtual {v4, v0}, La/a;->G(Ljava/lang/Throwable;)V

    goto :goto_5

    :catchall_6
    move-exception v0

    goto :goto_7

    :cond_8
    :goto_5
    monitor-exit v2
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_6

    invoke-virtual {v3}, LZ/r;->b()V

    :goto_6
    return-void

    :goto_7
    :try_start_11
    monitor-exit v2
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_6

    throw v0

    :goto_8
    :try_start_12
    monitor-exit v5
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_0

    throw v0

    :pswitch_7
    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v0, v0, Lcom/google/android/material/textfield/TextInputLayout;->e:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    return-void

    :pswitch_8
    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v0, LX0/i;

    iget-object v2, v0, LX0/i;->h:Landroid/widget/AutoCompleteTextView;

    invoke-virtual {v2}, Landroid/widget/AutoCompleteTextView;->isPopupShowing()Z

    move-result v2

    invoke-virtual {v0, v2}, LX0/i;->t(Z)V

    iput-boolean v2, v0, LX0/i;->m:Z

    return-void

    :pswitch_9
    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v0, LX0/d;

    invoke-virtual {v0, v3}, LX0/d;->t(Z)V

    return-void

    :pswitch_a
    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v0, Landroid/app/NotificationManager;

    const/16 v2, 0x22c3

    :try_start_13
    invoke-virtual {v0, v2}, Landroid/app/NotificationManager;->cancel(I)V
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_2

    :catch_2
    return-void

    :pswitch_b
    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v0, LE0/i;

    iput-boolean v4, v0, LE0/i;->c:Z

    iget-object v3, v0, LE0/i;->e:LB/b;

    check-cast v3, Lcom/google/android/material/sidesheet/SideSheetBehavior;

    iget-object v4, v3, Lcom/google/android/material/sidesheet/SideSheetBehavior;->i:LY/e;

    if-eqz v4, :cond_9

    invoke-virtual {v4}, LY/e;->f()Z

    move-result v4

    if-eqz v4, :cond_9

    iget v2, v0, LE0/i;->b:I

    invoke-virtual {v0, v2}, LE0/i;->a(I)V

    goto :goto_9

    :cond_9
    iget v4, v3, Lcom/google/android/material/sidesheet/SideSheetBehavior;->h:I

    if-ne v4, v2, :cond_a

    iget v0, v0, LE0/i;->b:I

    invoke-virtual {v3, v0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->w(I)V

    :cond_a
    :goto_9
    return-void

    :pswitch_c
    iget-object v2, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/ui/settings/PersonaActivity;

    iget-object v2, v2, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v2, :cond_b

    iget-object v0, v2, LL1/f;->r:Landroid/widget/ScrollView;

    invoke-virtual {v0, v4, v4}, Landroid/widget/ScrollView;->scrollTo(II)V

    return-void

    :cond_b
    const-string v2, "binding"

    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v0

    :pswitch_d
    sget v0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->E:I

    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->x()LJ1/b;

    move-result-object v2

    invoke-virtual {v2}, LJ1/b;->k()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->v(Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;Ljava/lang/String;)V

    return-void

    :pswitch_e
    sget v0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->E:I

    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/internal/q;

    iput-boolean v3, v0, Lkotlin/jvm/internal/q;->b:Z

    return-void

    :pswitch_f
    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const-class v4, Landroid/view/inputmethod/InputMethodManager;

    invoke-static {v2, v4}, LE/b;->b(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual {v2, v0, v3}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    return-void

    :pswitch_10
    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/carousel/CarouselLayoutManager;

    invoke-virtual {v0}, Ll0/V;->n0()V

    return-void

    :pswitch_11
    iget-object v0, v1, LD/a;->c:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Landroid/app/Activity;

    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_16

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1c

    if-lt v0, v5, :cond_c

    sget-object v0, LD/e;->a:Ljava/lang/Class;

    invoke-virtual {v2}, Landroid/app/Activity;->recreate()V

    goto/16 :goto_12

    :cond_c
    sget-object v5, LD/e;->a:Ljava/lang/Class;

    const/16 v5, 0x1b

    const/16 v6, 0x1a

    if-eq v0, v6, :cond_e

    if-ne v0, v5, :cond_d

    goto :goto_a

    :cond_d
    move v7, v4

    goto :goto_b

    :cond_e
    :goto_a
    move v7, v3

    :goto_b
    sget-object v8, LD/e;->f:Ljava/lang/reflect/Method;

    if-eqz v7, :cond_f

    if-nez v8, :cond_f

    goto/16 :goto_11

    :cond_f
    sget-object v7, LD/e;->e:Ljava/lang/reflect/Method;

    if-nez v7, :cond_10

    sget-object v7, LD/e;->d:Ljava/lang/reflect/Method;

    if-nez v7, :cond_10

    goto/16 :goto_11

    :cond_10
    :try_start_14
    sget-object v7, LD/e;->c:Ljava/lang/reflect/Field;

    invoke-virtual {v7, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    if-nez v9, :cond_11

    goto/16 :goto_11

    :cond_11
    sget-object v7, LD/e;->b:Ljava/lang/reflect/Field;

    invoke-virtual {v7, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    if-nez v7, :cond_12

    goto/16 :goto_11

    :cond_12
    invoke-virtual {v2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v15

    new-instance v14, LD/d;

    invoke-direct {v14, v2}, LD/d;-><init>(Landroid/app/Activity;)V

    invoke-virtual {v15, v14}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_9

    sget-object v13, LD/e;->g:Landroid/os/Handler;

    :try_start_15
    new-instance v10, LD/c;

    invoke-direct {v10, v14, v4, v9}, LD/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-virtual {v13, v10}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_9

    if-eq v0, v6, :cond_14

    if-ne v0, v5, :cond_13

    goto :goto_c

    :cond_13
    move v0, v4

    goto :goto_d

    :cond_14
    :goto_c
    move v0, v3

    :goto_d
    if-eqz v0, :cond_15

    :try_start_16
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    sget-object v17, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_8

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v0, 0x0

    const/4 v5, 0x0

    move-object v6, v13

    move-object/from16 v13, v17

    move-object/from16 v18, v14

    move-object v14, v0

    move-object/from16 v19, v15

    move-object v15, v5

    move-object/from16 v16, v17

    :try_start_17
    filled-new-array/range {v9 .. v17}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v8, v7, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_f

    :catchall_7
    move-exception v0

    :goto_e
    move-object/from16 v7, v18

    move-object/from16 v5, v19

    goto :goto_10

    :catchall_8
    move-exception v0

    move-object v6, v13

    move-object/from16 v18, v14

    move-object/from16 v19, v15

    goto :goto_e

    :cond_15
    move-object v6, v13

    move-object/from16 v18, v14

    move-object/from16 v19, v15

    invoke-virtual {v2}, Landroid/app/Activity;->recreate()V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_7

    :goto_f
    :try_start_18
    new-instance v0, LD/c;

    move-object/from16 v7, v18

    move-object/from16 v5, v19

    invoke-direct {v0, v5, v7, v3, v4}, LD/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    invoke-virtual {v6, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_12

    :goto_10
    new-instance v8, LD/c;

    invoke-direct {v8, v5, v7, v3, v4}, LD/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    invoke-virtual {v6, v8}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    throw v0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_9

    :catchall_9
    :goto_11
    invoke-virtual {v2}, Landroid/app/Activity;->recreate()V

    :cond_16
    :goto_12
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
