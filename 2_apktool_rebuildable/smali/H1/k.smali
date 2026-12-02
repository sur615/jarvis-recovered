.class public final LH1/k;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:J

.field public c:J

.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lcom/jarvis/assistant/background/JarvisConversationService;

.field public final synthetic g:J

.field public final synthetic h:I


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/background/JarvisConversationService;JILb2/d;)V
    .locals 0

    iput-object p1, p0, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-wide p2, p0, LH1/k;->g:J

    iput p4, p0, LH1/k;->h:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 7

    new-instance v6, LH1/k;

    iget-wide v2, p0, LH1/k;->g:J

    iget v4, p0, LH1/k;->h:I

    iget-object v1, p0, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LH1/k;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;JILb2/d;)V

    iput-object p1, v6, LH1/k;->e:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LH1/k;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LH1/k;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LH1/k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v7, p0

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, v7, LH1/k;->d:I

    const/4 v8, 0x0

    const/4 v9, 0x3

    const/4 v10, 0x2

    const/4 v11, 0x0

    const/4 v12, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v12, :cond_2

    if-eq v1, v10, :cond_1

    if-ne v1, v9, :cond_0

    iget-wide v1, v7, LH1/k;->b:J

    iget-object v3, v7, LH1/k;->e:Ljava/lang/Object;

    check-cast v3, Lt2/t;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-wide v13, v1

    move v15, v9

    move v9, v10

    move-object/from16 v1, p1

    goto/16 :goto_8

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-wide v1, v7, LH1/k;->b:J

    iget-object v3, v7, LH1/k;->e:Ljava/lang/Object;

    check-cast v3, Lt2/t;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v4, p1

    move-wide v13, v1

    move v9, v10

    move-object v10, v3

    goto/16 :goto_7

    :cond_2
    iget-wide v4, v7, LH1/k;->c:J

    iget-wide v13, v7, LH1/k;->b:J

    iget-object v1, v7, LH1/k;->e:Ljava/lang/Object;

    check-cast v1, Lt2/t;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    const-wide/16 v2, 0x0

    goto/16 :goto_3

    :cond_3
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object v1, v7, LH1/k;->e:Ljava/lang/Object;

    check-cast v1, Lt2/t;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    const-wide/16 v13, 0x0

    :goto_0
    invoke-static {v1}, Lt2/v;->o(Lt2/t;)Z

    move-result v6

    const-wide/32 v15, 0x15f90

    if-eqz v6, :cond_b

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v17

    sub-long v17, v17, v4

    cmp-long v6, v17, v15

    if-gez v6, :cond_b

    iget-object v6, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v6, v6, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    if-eqz v6, :cond_a

    iget-object v6, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-wide v9, v6, Lcom/jarvis/assistant/background/JarvisConversationService;->m:J

    iget-wide v2, v7, LH1/k;->g:J

    cmp-long v2, v9, v2

    if-gtz v2, :cond_a

    iget-object v2, v6, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz v2, :cond_a

    invoke-virtual {v2}, LM1/c;->d()Z

    move-result v2

    if-ne v2, v12, :cond_a

    iget-object v2, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz v2, :cond_4

    invoke-virtual {v2}, LL1/h;->d()Z

    move-result v2

    if-ne v2, v12, :cond_4

    goto :goto_1

    :cond_4
    iget-object v2, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->o0:Landroid/speech/tts/TextToSpeech;

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Landroid/speech/tts/TextToSpeech;->isSpeaking()Z

    move-result v2

    if-ne v2, v12, :cond_5

    goto :goto_1

    :cond_5
    sget-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->J0:Lw2/v;

    invoke-virtual {v2}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, Lcom/jarvis/assistant/data/model/ConversationState;->SPEAKING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-ne v2, v3, :cond_6

    :goto_1
    const-wide/16 v2, 0x0

    const-wide/16 v13, 0x0

    goto :goto_2

    :cond_6
    const-wide/16 v2, 0x0

    cmp-long v6, v13, v2

    if-nez v6, :cond_7

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    move-wide v13, v9

    goto :goto_2

    :cond_7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    sub-long/2addr v9, v13

    const-wide/16 v19, 0x15e

    cmp-long v6, v9, v19

    if-ltz v6, :cond_8

    goto :goto_4

    :cond_8
    :goto_2
    iput-object v1, v7, LH1/k;->e:Ljava/lang/Object;

    iput-wide v13, v7, LH1/k;->b:J

    iput-wide v4, v7, LH1/k;->c:J

    iput v12, v7, LH1/k;->d:I

    const-wide/16 v9, 0x64

    invoke-static {v9, v10, v7}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v0, :cond_9

    return-object v0

    :cond_9
    :goto_3
    const/4 v9, 0x3

    const/4 v10, 0x2

    goto/16 :goto_0

    :cond_a
    const-string v0, "JarvisService"

    const-string v1, "Auto-resume cancelled because the task/session changed or the user spoke"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :cond_b
    :goto_4
    invoke-static {v1}, Lt2/v;->o(Lt2/t;)Z

    move-result v2

    if-eqz v2, :cond_1c

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sub-long/2addr v2, v4

    cmp-long v2, v2, v15

    if-ltz v2, :cond_c

    goto/16 :goto_e

    :cond_c
    sget-object v2, LB1/g;->m:LB1/g;

    sget-object v3, LB1/g;->n:LB1/g;

    sget-object v4, LB1/g;->o:LB1/g;

    sget-object v5, LB1/g;->l:LB1/g;

    filled-new-array {v2, v3, v4, v5}, [LB1/g;

    move-result-object v2

    invoke-static {v2}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    sget-object v3, LB1/n;->a:LB1/n;

    sget-object v3, LB1/n;->b:LB1/e;

    if-eqz v3, :cond_d

    iget-object v3, v3, LB1/e;->F:LB1/g;

    goto :goto_5

    :cond_d
    move-object v3, v11

    :goto_5
    invoke-interface {v2, v3}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_e

    iget-object v0, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v8, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :cond_e
    iget-object v2, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    if-eqz v2, :cond_1b

    iget-object v2, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->u:Z

    if-nez v2, :cond_1b

    iget-object v2, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->k0:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1b

    iget-object v2, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->m0:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1b

    iget-object v2, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-wide v3, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->m:J

    iget-wide v5, v7, LH1/k;->g:J

    cmp-long v3, v3, v5

    if-gtz v3, :cond_1b

    iget-object v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz v2, :cond_1b

    invoke-virtual {v2}, LM1/c;->d()Z

    move-result v2

    if-ne v2, v12, :cond_1b

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    const-wide/32 v4, 0xafc8

    add-long/2addr v2, v4

    move-object v4, v11

    :goto_6
    invoke-static {v1}, Lt2/v;->o(Lt2/t;)Z

    move-result v5

    if-eqz v5, :cond_14

    iget-object v5, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v5, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    if-eqz v5, :cond_14

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    cmp-long v5, v5, v2

    if-gez v5, :cond_14

    iget-object v5, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-wide v5, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->m:J

    iget-wide v9, v7, LH1/k;->g:J

    cmp-long v5, v5, v9

    if-gtz v5, :cond_14

    if-eqz v4, :cond_f

    iget-boolean v5, v4, LW1/g;->a:Z

    if-ne v5, v12, :cond_f

    goto :goto_9

    :cond_f
    sget-object v4, LB1/n;->a:LB1/n;

    iput-object v1, v7, LH1/k;->e:Ljava/lang/Object;

    iput-wide v2, v7, LH1/k;->b:J

    const/4 v9, 0x2

    iput v9, v7, LH1/k;->d:I

    invoke-virtual {v4, v7}, LB1/n;->a(Ld2/c;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v0, :cond_10

    return-object v0

    :cond_10
    move-object v10, v1

    move-wide v13, v2

    :goto_7
    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_11

    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :cond_11
    iget-object v1, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v1, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->F:Ljava/lang/String;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->W(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    sget-object v1, LW1/A;->k:LU0/e;

    invoke-virtual {v1}, LU0/e;->q()LW1/A;

    move-result-object v1

    iput-object v10, v7, LH1/k;->e:Ljava/lang/Object;

    iput-wide v13, v7, LH1/k;->b:J

    const/4 v15, 0x3

    iput v15, v7, LH1/k;->d:I

    const/4 v2, 0x0

    const-wide/16 v4, 0x1f40

    move-object/from16 v6, p0

    invoke-virtual/range {v1 .. v6}, LW1/A;->w(LB1/p;Ljava/lang/String;JLd2/h;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_12

    return-object v0

    :cond_12
    move-object v3, v10

    :goto_8
    move-object v4, v1

    check-cast v4, LW1/g;

    iget-boolean v1, v4, LW1/g;->a:Z

    if-nez v1, :cond_13

    sget-object v1, LB1/n;->a:LB1/n;

    iget-object v2, v4, LW1/g;->f:Ljava/lang/String;

    const-string v5, "Waiting for a stable screen before continuing: "

    invoke-virtual {v5, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    sget-object v5, LB1/g;->k:LB1/g;

    invoke-virtual {v1, v5, v2}, LB1/n;->z(LB1/g;Ljava/lang/String;)V

    :cond_13
    move-object v1, v3

    move-wide v2, v13

    goto :goto_6

    :cond_14
    :goto_9
    invoke-static {v1}, Lt2/v;->o(Lt2/t;)Z

    move-result v0

    if-eqz v0, :cond_1a

    iget-object v0, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    if-eqz v0, :cond_1a

    iget-object v0, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-wide v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->m:J

    iget-wide v2, v7, LH1/k;->g:J

    cmp-long v0, v0, v2

    if-lez v0, :cond_15

    goto :goto_c

    :cond_15
    if-eqz v4, :cond_16

    iget-object v0, v4, LW1/g;->c:Ljava/util/List;

    iget-object v1, v4, LW1/g;->b:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-static {v1, v0}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v11

    :cond_16
    if-nez v11, :cond_17

    const-string v11, ""

    :cond_17
    if-eqz v4, :cond_18

    iget-boolean v0, v4, LW1/g;->a:Z

    if-ne v0, v12, :cond_18

    goto :goto_a

    :cond_18
    sget-object v0, LB1/n;->a:LB1/n;

    const-string v1, "The UI did not become stable within 45 seconds; task needs a fresh strategy."

    invoke-virtual {v0, v1, v8}, LB1/n;->g(Ljava/lang/String;Z)V

    :goto_a
    const-string v0, "JarvisService"

    iget v1, v7, LH1/k;->h:I

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Auto-resuming task after speech playback ended (attempt "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v12, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->M:Z

    iget-object v0, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v12, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->N:Z

    iget-object v0, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->O:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->P:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    iput v8, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->Q:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    iget-object v0, v7, LH1/k;->f:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz v0, :cond_1b

    if-eqz v4, :cond_19

    iget-object v1, v4, LW1/g;->f:Ljava/lang/String;

    goto :goto_b

    :cond_19
    const-string v1, "not observed"

    :goto_b
    const/16 v2, 0x1388

    invoke-static {v2, v11}, Ls2/j;->g1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "Continue the existing task from the fresh phone state; this is an automatic continuation, not a new user command. Do not quote, paraphrase, repeat, or summarize previous assistant messages; use task state and this fresh screen only. UI readiness: "

    const-string v4, ". Latest accessibility observation: "

    const-string v5, ". Use the current observation to select the next safe plan step or recover/replan if the screen changed. Do not repeat verified steps, do not ask the user to say continue, and never claim completion without local verification. Keep the phone quiet while continuing: do not narrate each click, inspection, scroll, or repeated blocker. The task start was already acknowledged. Speak only for a new material milestone, a genuine user decision that is required, or one final verified result. Never repeat the same status wording. If a genuine clarification or permission is required, explain the blocker and wait for the user\'s answer."

    invoke-static {v3, v1, v4, v2, v5}, LC1/a;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LM1/c;->f(Ljava/lang/String;)V

    goto :goto_d

    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0

    :cond_1a
    :goto_c
    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :cond_1b
    :goto_d
    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :cond_1c
    :goto_e
    const-string v0, "JarvisService"

    const-string v1, "Auto-resume timed out waiting for speech playback to finish"

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0
.end method
