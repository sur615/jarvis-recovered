.class public final LH1/B;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:Lorg/json/JSONObject;

.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lcom/jarvis/assistant/background/JarvisConversationService;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Lorg/json/JSONObject;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LH1/B;->j:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object p2, p0, LH1/B;->k:Ljava/lang/String;

    iput-object p3, p0, LH1/B;->l:Ljava/lang/String;

    iput-object p4, p0, LH1/B;->m:Lorg/json/JSONObject;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 7

    new-instance v6, LH1/B;

    iget-object v3, p0, LH1/B;->l:Ljava/lang/String;

    iget-object v4, p0, LH1/B;->m:Lorg/json/JSONObject;

    iget-object v1, p0, LH1/B;->j:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, p0, LH1/B;->k:Ljava/lang/String;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LH1/B;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lb2/d;)V

    iput-object p1, v6, LH1/B;->i:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LH1/B;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LH1/B;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LH1/B;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    move-object/from16 v1, p0

    const-string v2, "Error: "

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v3, v1, LH1/B;->h:I

    const-string v4, "\' (callId="

    const-string v5, "message"

    const-string v6, "success"

    const/4 v7, 0x2

    const-string v8, "JarvisService"

    const/4 v9, 0x1

    const-string v12, "Tool call \'"

    if-eqz v3, :cond_3

    if-eq v3, v9, :cond_2

    if-ne v3, v7, :cond_1

    iget-object v3, v1, LH1/B;->e:Ljava/lang/String;

    iget-object v0, v1, LH1/B;->d:Ljava/lang/Object;

    move-object v7, v0

    check-cast v7, Ljava/lang/String;

    iget-object v0, v1, LH1/B;->c:Ljava/lang/Object;

    move-object v9, v0

    check-cast v9, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v1, LH1/B;->b:Ljava/lang/Object;

    move-object v13, v0

    check-cast v13, LB2/a;

    iget-object v0, v1, LH1/B;->i:Ljava/lang/Object;

    move-object v14, v0

    check-cast v14, Lt2/X;

    :try_start_0
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_0
    .catch Lt2/p0; {:try_start_0 .. :try_end_0} :catch_a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    const/4 v2, 0x0

    goto/16 :goto_1

    :catchall_0
    move-exception v0

    const/4 v2, 0x0

    goto/16 :goto_9

    :catch_0
    move-exception v0

    goto/16 :goto_5

    :catch_1
    move-exception v0

    goto/16 :goto_6

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v3, v1, LH1/B;->g:Lorg/json/JSONObject;

    iget-object v13, v1, LH1/B;->f:Ljava/lang/String;

    iget-object v14, v1, LH1/B;->e:Ljava/lang/String;

    iget-object v15, v1, LH1/B;->d:Ljava/lang/Object;

    check-cast v15, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v10, v1, LH1/B;->c:Ljava/lang/Object;

    check-cast v10, LB2/a;

    iget-object v7, v1, LH1/B;->b:Ljava/lang/Object;

    check-cast v7, Lt2/X;

    iget-object v11, v1, LH1/B;->i:Ljava/lang/Object;

    check-cast v11, Lt2/t;

    :try_start_1
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object/from16 v20, v3

    move-object v3, v13

    move-object v9, v15

    move-object v13, v10

    move-object/from16 v22, v14

    move-object v14, v7

    move-object/from16 v7, v22

    goto :goto_0

    :catchall_1
    move-exception v0

    goto/16 :goto_c

    :cond_3
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object v3, v1, LH1/B;->i:Ljava/lang/Object;

    move-object v11, v3

    check-cast v11, Lt2/t;

    invoke-interface {v11}, Lt2/t;->g()Lb2/i;

    move-result-object v3

    sget-object v7, Lt2/s;->c:Lt2/s;

    invoke-interface {v3, v7}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v3

    move-object v7, v3

    check-cast v7, Lt2/X;

    if-eqz v7, :cond_4

    iget-object v3, v1, LH1/B;->j:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v3, v3, Lcom/jarvis/assistant/background/JarvisConversationService;->k0:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v3, v7}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    :cond_4
    :try_start_2
    iget-object v3, v1, LH1/B;->j:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v10, v3, Lcom/jarvis/assistant/background/JarvisConversationService;->j0:LB2/d;

    iget-object v13, v1, LH1/B;->k:Ljava/lang/String;

    iget-object v14, v1, LH1/B;->l:Ljava/lang/String;

    iget-object v15, v1, LH1/B;->m:Lorg/json/JSONObject;

    iput-object v11, v1, LH1/B;->i:Ljava/lang/Object;

    iput-object v7, v1, LH1/B;->b:Ljava/lang/Object;

    iput-object v10, v1, LH1/B;->c:Ljava/lang/Object;

    iput-object v3, v1, LH1/B;->d:Ljava/lang/Object;

    iput-object v13, v1, LH1/B;->e:Ljava/lang/String;

    iput-object v14, v1, LH1/B;->f:Ljava/lang/String;

    iput-object v15, v1, LH1/B;->g:Lorg/json/JSONObject;

    iput v9, v1, LH1/B;->h:I

    invoke-virtual {v10, v1}, LB2/d;->c(Ld2/h;)Ljava/lang/Object;

    move-result-object v9
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-ne v9, v0, :cond_5

    return-object v0

    :cond_5
    move-object v9, v3

    move-object v3, v14

    move-object/from16 v20, v15

    move-object v14, v7

    move-object v7, v13

    move-object v13, v10

    :goto_0
    :try_start_3
    invoke-static {v11}, Lt2/v;->o(Lt2/t;)Z

    move-result v10

    if-eqz v10, :cond_8

    const/4 v10, 0x1

    iput-boolean v10, v9, Lcom/jarvis/assistant/background/JarvisConversationService;->u:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    invoke-static {v9}, Lcom/jarvis/assistant/background/JarvisConversationService;->a(Lcom/jarvis/assistant/background/JarvisConversationService;)J

    move-result-wide v10

    new-instance v15, LH1/A;

    const/16 v21, 0x0

    move-object/from16 v16, v15

    move-object/from16 v17, v9

    move-object/from16 v18, v7

    move-object/from16 v19, v3

    invoke-direct/range {v16 .. v21}, LH1/A;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lb2/d;)V

    iput-object v14, v1, LH1/B;->i:Ljava/lang/Object;

    iput-object v13, v1, LH1/B;->b:Ljava/lang/Object;

    iput-object v9, v1, LH1/B;->c:Ljava/lang/Object;

    iput-object v7, v1, LH1/B;->d:Ljava/lang/Object;
    :try_end_4
    .catch Lt2/p0; {:try_start_4 .. :try_end_4} :catch_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_9
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_8
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    iput-object v3, v1, LH1/B;->e:Ljava/lang/String;
    :try_end_5
    .catch Lt2/p0; {:try_start_5 .. :try_end_5} :catch_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_6
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    move-object/from16 p1, v3

    const/4 v3, 0x0

    :try_start_6
    iput-object v3, v1, LH1/B;->f:Ljava/lang/String;

    iput-object v3, v1, LH1/B;->g:Lorg/json/JSONObject;

    const/4 v3, 0x2

    iput v3, v1, LH1/B;->h:I

    invoke-static {v10, v11, v15, v1}, Lt2/v;->z(JLH1/A;LH1/B;)Ljava/lang/Object;

    move-result-object v2
    :try_end_6
    .catch Lt2/p0; {:try_start_6 .. :try_end_6} :catch_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_4
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    if-ne v2, v0, :cond_0

    return-object v0

    :goto_1
    :try_start_7
    iput-boolean v2, v9, Lcom/jarvis/assistant/background/JarvisConversationService;->u:Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    goto/16 :goto_8

    :goto_2
    move-object v7, v14

    goto/16 :goto_b

    :goto_3
    move-object/from16 v3, p1

    goto :goto_5

    :goto_4
    move-object/from16 v3, p1

    goto :goto_6

    :catch_2
    move-object/from16 v3, p1

    goto/16 :goto_7

    :catch_3
    move-exception v0

    goto :goto_3

    :catch_4
    move-exception v0

    goto :goto_4

    :catch_5
    move-exception v0

    move-object/from16 p1, v3

    goto :goto_3

    :catch_6
    move-exception v0

    move-object/from16 p1, v3

    goto :goto_4

    :catch_7
    move-object/from16 p1, v3

    goto :goto_7

    :catch_8
    move-exception v0

    move-object/from16 p1, v3

    goto :goto_5

    :catch_9
    move-exception v0

    move-object/from16 p1, v3

    goto :goto_6

    :goto_5
    :try_start_8
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v11, "\' execution failed: "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v8, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    const/4 v8, 0x0

    invoke-virtual {v4, v6, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v5, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-object v0, v9, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz v0, :cond_6

    invoke-virtual {v0, v3, v7, v4}, LM1/c;->h(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    :cond_6
    const/4 v2, 0x0

    :try_start_9
    iput-boolean v2, v9, Lcom/jarvis/assistant/background/JarvisConversationService;->u:Z
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    goto :goto_8

    :goto_6
    :try_start_a
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ") was cancelled."

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v8, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    throw v0

    :catch_a
    :goto_7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ") timed out after 25 seconds."

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const/4 v2, 0x0

    invoke-virtual {v0, v6, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v2, "Tool execution timed out after 25 seconds."

    invoke-virtual {v0, v5, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-object v2, v9, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz v2, :cond_7

    invoke-virtual {v2, v3, v7, v0}, LM1/c;->h(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    :cond_7
    const/4 v2, 0x0

    :try_start_b
    iput-boolean v2, v9, Lcom/jarvis/assistant/background/JarvisConversationService;->u:Z

    :cond_8
    :goto_8
    move-object v7, v14

    goto :goto_a

    :goto_9
    iput-boolean v2, v9, Lcom/jarvis/assistant/background/JarvisConversationService;->u:Z

    throw v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    :catchall_2
    move-exception v0

    goto/16 :goto_2

    :goto_a
    :try_start_c
    check-cast v13, LB2/d;

    const/4 v2, 0x0

    invoke-virtual {v13, v2}, LB2/d;->e(Ljava/lang/Object;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    if-eqz v7, :cond_9

    iget-object v0, v1, LH1/B;->j:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k0:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, v7}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    :cond_9
    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :goto_b
    :try_start_d
    check-cast v13, LB2/d;

    const/4 v2, 0x0

    invoke-virtual {v13, v2}, LB2/d;->e(Ljava/lang/Object;)V

    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    :goto_c
    if-eqz v7, :cond_a

    iget-object v2, v1, LH1/B;->j:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->k0:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v2, v7}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    :cond_a
    throw v0
.end method
