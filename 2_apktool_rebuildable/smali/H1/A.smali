.class public final LH1/A;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:Ljava/lang/Object;

.field public c:Ljava/io/Serializable;

.field public d:Ljava/lang/Object;

.field public e:Z

.field public f:Z

.field public g:I

.field public final synthetic h:Lcom/jarvis/assistant/background/JarvisConversationService;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Lorg/json/JSONObject;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object p2, p0, LH1/A;->i:Ljava/lang/String;

    iput-object p3, p0, LH1/A;->j:Ljava/lang/String;

    iput-object p4, p0, LH1/A;->k:Lorg/json/JSONObject;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 6

    new-instance p1, LH1/A;

    iget-object v3, p0, LH1/A;->j:Ljava/lang/String;

    iget-object v4, p0, LH1/A;->k:Lorg/json/JSONObject;

    iget-object v1, p0, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, p0, LH1/A;->i:Ljava/lang/String;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LH1/A;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LH1/A;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LH1/A;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LH1/A;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 33

    move-object/from16 v7, p0

    const/4 v0, 0x1

    sget-object v8, Lc2/a;->b:Lc2/a;

    iget v1, v7, LH1/A;->g:I

    const/4 v9, 0x0

    const/16 v3, 0x8

    const-wide/16 v4, 0xc8

    const/4 v11, 0x0

    packed-switch v1, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v2, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto/16 :goto_49

    :pswitch_1
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->d:Ljava/lang/Object;

    check-cast v2, LB1/t;

    iget-object v3, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v3, Ljava/lang/String;

    iget-object v4, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v4, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v12, v1

    move-object/from16 v1, p1

    goto/16 :goto_69

    :pswitch_2
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v2, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto/16 :goto_63

    :pswitch_3
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v2, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto/16 :goto_25

    :pswitch_4
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v2, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto/16 :goto_23

    :pswitch_5
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v3, Ljava/lang/String;

    iget-object v4, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v4, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v12, v1

    move-object/from16 v1, p1

    goto/16 :goto_31

    :pswitch_6
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v4, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v4, Ljava/lang/String;

    iget-object v5, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v5, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto/16 :goto_3e

    :pswitch_7
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v4, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v4, Ljava/lang/String;

    iget-object v5, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v5, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto/16 :goto_3b

    :pswitch_8
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v2, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto/16 :goto_71

    :pswitch_9
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v3, Ljava/lang/String;

    iget-object v4, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v4, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v5, p1

    goto/16 :goto_f

    :pswitch_a
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v3, Ljava/lang/String;

    iget-object v4, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v4, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto/16 :goto_e

    :pswitch_b
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v3, Ljava/lang/String;

    iget-object v6, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v6, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v12, v1

    move-object/from16 v1, p1

    goto/16 :goto_c

    :pswitch_c
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v2, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v3, p1

    goto/16 :goto_a

    :pswitch_d
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v2, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto/16 :goto_9

    :pswitch_e
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v2, Ljava/util/List;

    iget-object v3, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v3, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v12, v1

    move-object/from16 v17, v2

    move-object/from16 v1, p1

    goto/16 :goto_7

    :pswitch_f
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v2, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto/16 :goto_1a

    :pswitch_10
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v3, Ljava/util/List;

    iget-object v4, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v4, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    move-object v5, v2

    move-object/from16 v20, v3

    move-object v2, v4

    goto/16 :goto_18

    :pswitch_11
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v3, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto/16 :goto_16

    :pswitch_12
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v2, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v0, v2

    move v2, v1

    move-object/from16 v1, p1

    goto/16 :goto_5b

    :pswitch_13
    iget-boolean v1, v7, LH1/A;->f:Z

    iget-boolean v2, v7, LH1/A;->e:Z

    iget-object v3, v7, LH1/A;->d:Ljava/lang/Object;

    check-cast v3, LW1/A;

    iget-object v4, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v4, Ljava/lang/String;

    iget-object v5, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v5, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v11, v1

    move-object v0, v5

    move-object/from16 v1, p1

    goto/16 :goto_54

    :pswitch_14
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v3, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v12, v1

    move-object v10, v2

    move-object v0, v3

    move-object/from16 v1, p1

    goto/16 :goto_53

    :pswitch_15
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v3, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto/16 :goto_51

    :pswitch_16
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v3, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto/16 :goto_4e

    :pswitch_17
    iget-boolean v1, v7, LH1/A;->e:Z

    iget-object v2, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v3, Lorg/json/JSONObject;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto/16 :goto_4d

    :pswitch_18
    iget-object v0, v7, LH1/A;->c:Ljava/io/Serializable;

    check-cast v0, Ljava/lang/String;

    iget-object v1, v7, LH1/A;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v2, v0

    move-object/from16 v0, p1

    goto/16 :goto_6

    :pswitch_19
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v1}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v1

    instance-of v12, v1, Lcom/jarvis/assistant/JarvisApp;

    if-eqz v12, :cond_0

    check-cast v1, Lcom/jarvis/assistant/JarvisApp;

    goto :goto_0

    :cond_0
    move-object v1, v9

    :goto_0
    if-nez v1, :cond_1

    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :cond_1
    iget-object v12, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v12}, Lcom/jarvis/assistant/background/JarvisConversationService;->C(Lcom/jarvis/assistant/background/JarvisConversationService;)V

    iget-object v12, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v13

    invoke-static {v12, v13, v14}, Lcom/jarvis/assistant/background/JarvisConversationService;->D(Lcom/jarvis/assistant/background/JarvisConversationService;J)V

    const-string v15, "open_app"

    const-string v16, "open_website"

    const-string v17, "search_in_chrome"

    const-string v18, "click_ui_element"

    const-string v19, "type_text"

    const-string v20, "scroll_screen"

    const-string v21, "press_key"

    filled-new-array/range {v15 .. v21}, [Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v12

    iget-object v13, v7, LH1/A;->i:Ljava/lang/String;

    invoke-interface {v12, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_3

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v13, v13, Lcom/jarvis/assistant/background/JarvisConversationService;->e0:Z

    if-eqz v13, :cond_3

    const-string v0, "JarvisService"

    iget-object v1, v7, LH1/A;->i:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Automation tool \'"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' refused: hard stop is active."

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz v0, :cond_2

    iget-object v1, v7, LH1/A;->j:Ljava/lang/String;

    iget-object v2, v7, LH1/A;->i:Ljava/lang/String;

    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    const-string v4, "success"

    invoke-virtual {v3, v4, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v4, "autonomous_status"

    const-string v5, "STOPPED"

    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v4, "message"

    const-string v5, "STOPPED: automation was halted (repeated failures or too many steps). Do NOT call any more tools. Tell the user honestly, in one or two short sentences, what you actually completed and where you got stuck, then wait for their next instruction."

    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v0, v1, v2, v3}, LM1/c;->h(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    :cond_2
    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :cond_3
    if-eqz v12, :cond_9

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v13}, Lcom/jarvis/assistant/background/JarvisConversationService;->Z()LJ1/b;

    move-result-object v13

    invoke-virtual {v13}, LJ1/b;->q()Z

    move-result v13

    if-eqz v13, :cond_4

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v13}, Lcom/jarvis/assistant/background/JarvisConversationService;->e(Lcom/jarvis/assistant/background/JarvisConversationService;)LL1/h;

    move-result-object v13

    if-eqz v13, :cond_4

    invoke-virtual {v13}, LL1/h;->b()V

    :cond_4
    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v13}, Lcom/jarvis/assistant/background/JarvisConversationService;->w(Lcom/jarvis/assistant/background/JarvisConversationService;)V

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v11, v13, Lcom/jarvis/assistant/background/JarvisConversationService;->L:Z

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v13}, Lcom/jarvis/assistant/background/JarvisConversationService;->p(Lcom/jarvis/assistant/background/JarvisConversationService;)Z

    move-result v13

    if-nez v13, :cond_8

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v14, v13, Lcom/jarvis/assistant/background/JarvisConversationService;->R:Ljava/util/ArrayList;

    monitor-enter v14

    :try_start_0
    iget-object v15, v13, Lcom/jarvis/assistant/background/JarvisConversationService;->R:Ljava/util/ArrayList;

    invoke-virtual {v15}, Ljava/util/ArrayList;->clear()V

    invoke-static {v13}, Lcom/jarvis/assistant/background/JarvisConversationService;->z(Lcom/jarvis/assistant/background/JarvisConversationService;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v14

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v0, v13, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v0, v13, Lcom/jarvis/assistant/background/JarvisConversationService;->J:I

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v11, v13, Lcom/jarvis/assistant/background/JarvisConversationService;->U:Z

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v11, v13, Lcom/jarvis/assistant/background/JarvisConversationService;->V:Z

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v11, v13, Lcom/jarvis/assistant/background/JarvisConversationService;->W:Z

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    const-string v14, ""

    iput-object v14, v13, Lcom/jarvis/assistant/background/JarvisConversationService;->X:Ljava/lang/String;

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v13, v13, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    const-string v14, "toString(...)"

    invoke-static {v14, v13}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v13}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v13

    iget-object v14, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v15

    if-lez v15, :cond_5

    goto :goto_1

    :cond_5
    iget-object v13, v7, LH1/A;->i:Ljava/lang/String;

    const-string v15, "Complete "

    const-string v10, " automation task"

    invoke-static {v15, v13, v10}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    :goto_1
    invoke-static {v14, v13}, Lcom/jarvis/assistant/background/JarvisConversationService;->A(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)V

    sget-object v10, LB1/n;->a:LB1/n;

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v13}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v13

    const-string v14, "gemini-live-tools"

    invoke-virtual {v10, v13, v14}, LB1/n;->b(Ljava/lang/String;Ljava/lang/String;)LB1/e;

    iget-object v10, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v10, v11}, Lcom/jarvis/assistant/background/JarvisConversationService;->B(Lcom/jarvis/assistant/background/JarvisConversationService;Z)V

    iget-object v10, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v11, v10, Lcom/jarvis/assistant/background/JarvisConversationService;->H:I

    iget-object v10, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v9, v10, Lcom/jarvis/assistant/background/JarvisConversationService;->I:LB1/p;

    sget-object v10, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {}, LU0/e;->r()Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    move-result-object v10

    if-eqz v10, :cond_6

    invoke-virtual {v10}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v10

    goto :goto_2

    :cond_6
    move-object v10, v9

    :goto_2
    new-instance v13, LU0/e;

    invoke-direct {v13}, LU0/e;-><init>()V

    invoke-virtual {v13, v10}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v10

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v10}, LU0/e;->x(Ljava/util/List;)Z

    move-result v10

    if-eqz v10, :cond_7

    iget-object v10, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v10}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v14

    invoke-static {v10, v14}, Lcom/jarvis/assistant/background/JarvisConversationService;->s(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_7

    move v10, v0

    goto :goto_3

    :cond_7
    move v10, v11

    :goto_3
    iput-boolean v10, v13, Lcom/jarvis/assistant/background/JarvisConversationService;->U:Z

    const-string v10, "JarvisService"

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v13}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v13

    new-instance v14, Ljava/lang/StringBuilder;

    const-string v15, "Started autonomous task loop with goal: \'"

    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v13, "\'"

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-static {v10, v13}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_4

    :catchall_0
    move-exception v0

    monitor-exit v14

    throw v0

    :cond_8
    iget-object v10, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v10}, Lcom/jarvis/assistant/background/JarvisConversationService;->g(Lcom/jarvis/assistant/background/JarvisConversationService;)I

    move-result v10

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    add-int/2addr v10, v0

    iput v10, v13, Lcom/jarvis/assistant/background/JarvisConversationService;->J:I

    const-string v10, "JarvisService"

    iget-object v13, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v13}, Lcom/jarvis/assistant/background/JarvisConversationService;->g(Lcom/jarvis/assistant/background/JarvisConversationService;)I

    move-result v13

    new-instance v14, Ljava/lang/StringBuilder;

    const-string v15, "Autonomous task advancing to step "

    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-static {v10, v13}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_9
    :goto_4
    const-string v10, "click_ui_element"

    const-string v13, "type_text"

    const-string v14, "scroll_screen"

    const-string v15, "press_key"

    filled-new-array {v10, v13, v14, v15}, [Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v10

    iget-object v13, v7, LH1/A;->i:Ljava/lang/String;

    invoke-interface {v10, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_e

    iget-object v10, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v10}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lcom/jarvis/assistant/background/JarvisConversationService;->W(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    sget-object v13, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {}, LU0/e;->r()Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    move-result-object v13

    if-eqz v13, :cond_a

    invoke-virtual {v13}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v13

    if-eqz v13, :cond_a

    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v13

    if-eqz v13, :cond_a

    invoke-virtual {v13}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v13

    if-eqz v13, :cond_a

    sget-object v14, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v15, "ROOT"

    const-string v2, "toLowerCase(...)"

    invoke-static {v14, v15, v13, v14, v2}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_5

    :cond_a
    move-object v2, v9

    :goto_5
    if-nez v2, :cond_b

    const-string v2, ""

    :cond_b
    if-eqz v10, :cond_e

    invoke-static {v2, v10}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_e

    const-string v1, "JarvisService"

    iget-object v3, v7, LH1/A;->i:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Blocked stale cross-app action \'"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\': task expects \'"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\', foreground is \'"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\'."

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v1, LW1/A;->k:LU0/e;

    invoke-virtual {v1}, LU0/e;->q()LW1/A;

    move-result-object v1

    iput-object v10, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v2, v7, LH1/A;->c:Ljava/io/Serializable;

    iput v0, v7, LH1/A;->g:I

    invoke-virtual {v1, v7}, LW1/A;->t(Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_c

    return-object v8

    :cond_c
    move-object v1, v10

    :goto_6
    check-cast v0, Ljava/lang/String;

    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    const-string v4, "success"

    invoke-virtual {v3, v4, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v4, "verified"

    invoke-virtual {v3, v4, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v4, "message"

    const-string v5, "Action blocked because the foreground app does not match the user\'s current task. Expected an app matching \'"

    const-string v6, "\', but the current app is \'"

    const-string v8, "\'. Reopen the intended app and inspect it before continuing."

    invoke-static {v5, v1, v6, v2, v8}, LC1/a;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "current_screen_elements"

    invoke-virtual {v3, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz v0, :cond_d

    iget-object v1, v7, LH1/A;->j:Ljava/lang/String;

    iget-object v2, v7, LH1/A;->i:Ljava/lang/String;

    invoke-virtual {v0, v1, v2, v3}, LM1/c;->h(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    :cond_d
    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :cond_e
    const-string v2, "JarvisService"

    iget-object v10, v7, LH1/A;->i:Ljava/lang/String;

    iget-object v13, v7, LH1/A;->k:Lorg/json/JSONObject;

    new-instance v14, Ljava/lang/StringBuilder;

    const-string v15, "Handling native toolCall: "

    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, " with args: "

    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v2, v10}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    iget-object v10, v7, LH1/A;->i:Ljava/lang/String;

    invoke-virtual {v10}, Ljava/lang/String;->hashCode()I

    move-result v13

    const-wide/16 v14, 0x4e20

    const/16 v6, 0x32

    sparse-switch v13, :sswitch_data_0

    goto/16 :goto_72

    :sswitch_0
    const-string v3, "search_in_chrome"

    invoke-virtual {v10, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_f

    goto/16 :goto_72

    :cond_f
    iget-object v3, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v6, "query"

    const-string v10, ""

    invoke-virtual {v3, v6, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v6, "optString(...)"

    invoke-static {v6, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v3}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, Lcom/jarvis/assistant/JarvisApp;->c()LE1/e;

    invoke-static {v3}, LE1/e;->c(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v6

    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v10

    if-nez v10, :cond_14

    const-string v3, "open-search-results"

    new-instance v10, LH1/x;

    invoke-direct {v10, v1, v6, v9}, LH1/x;-><init>(Lcom/jarvis/assistant/JarvisApp;Ljava/util/ArrayList;Lb2/d;)V

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v6, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/16 v1, 0xb

    iput v1, v7, LH1/A;->g:I

    sget-object v1, LB1/n;->a:LB1/n;

    invoke-virtual {v1, v3, v10, v7}, LB1/n;->e(Ljava/lang/String;Lk2/l;Ld2/c;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v8, :cond_10

    return-object v8

    :cond_10
    move-object v3, v2

    move-object/from16 v17, v6

    :goto_7
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const-string v2, "success"

    invoke-virtual {v3, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    move-result v2

    if-le v2, v0, :cond_11

    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    move-result v2

    const-string v18, ", "

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v19, 0x0

    const/16 v22, 0x3e

    invoke-static/range {v17 .. v22}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v6

    new-instance v10, Ljava/lang/StringBuilder;

    const-string v13, "Opened "

    invoke-direct {v10, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " websites in separate Chrome tabs: "

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "."

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_8

    :cond_11
    invoke-static/range {v17 .. v17}, LY1/i;->p0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v10, "Opened "

    invoke-direct {v6, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " in Chrome."

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    :goto_8
    invoke-virtual {v3, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iput-object v3, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v9, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/16 v1, 0xc

    iput v1, v7, LH1/A;->g:I

    invoke-static {v4, v5, v7}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v8, :cond_12

    return-object v8

    :cond_12
    move-object v2, v3

    move v1, v12

    :goto_9
    sget-object v3, LW1/A;->k:LU0/e;

    invoke-virtual {v3}, LU0/e;->q()LW1/A;

    move-result-object v3

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-boolean v1, v7, LH1/A;->e:Z

    const/16 v4, 0xd

    iput v4, v7, LH1/A;->g:I

    invoke-virtual {v3, v7}, LW1/A;->t(Ld2/c;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v8, :cond_13

    return-object v8

    :cond_13
    :goto_a
    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_3a

    const-string v4, "current_screen_elements"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_1b

    :cond_14
    invoke-virtual {v1}, Lcom/jarvis/assistant/JarvisApp;->c()LE1/e;

    invoke-static {v3}, LE1/e;->h(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_15

    invoke-static {v3}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v13, "https://www.google.com/search?q="

    invoke-static {v13, v10}, Lt/a;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    goto :goto_b

    :cond_15
    move-object v10, v6

    :goto_b
    const-string v13, "open-search-url"

    new-instance v14, LH1/y;

    invoke-direct {v14, v1, v10, v9}, LH1/y;-><init>(Lcom/jarvis/assistant/JarvisApp;Ljava/lang/String;Lb2/d;)V

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v3, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-object v6, v7, LH1/A;->d:Ljava/lang/Object;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/16 v1, 0xe

    iput v1, v7, LH1/A;->g:I

    sget-object v1, LB1/n;->a:LB1/n;

    invoke-virtual {v1, v13, v14, v7}, LB1/n;->e(Ljava/lang/String;Lk2/l;Ld2/c;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v8, :cond_16

    return-object v8

    :cond_16
    move-object/from16 v32, v6

    move-object v6, v2

    move-object/from16 v2, v32

    :goto_c
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const-string v9, "success"

    invoke-virtual {v6, v9, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    if-eqz v2, :cond_17

    const-string v9, "Opened "

    const-string v10, " in Chrome."

    invoke-static {v9, v2, v10}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    goto :goto_d

    :cond_17
    const-string v9, "Searched \""

    const-string v10, "\" in Chrome."

    invoke-static {v9, v3, v10}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    :goto_d
    invoke-virtual {v6, v1, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iput-object v6, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v3, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-object v2, v7, LH1/A;->d:Ljava/lang/Object;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/16 v1, 0xf

    iput v1, v7, LH1/A;->g:I

    invoke-static {v4, v5, v7}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v8, :cond_18

    return-object v8

    :cond_18
    move-object v4, v6

    move v1, v12

    :goto_e
    sget-object v5, LW1/A;->k:LU0/e;

    invoke-virtual {v5}, LU0/e;->q()LW1/A;

    move-result-object v5

    iput-object v4, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v3, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-object v2, v7, LH1/A;->d:Ljava/lang/Object;

    iput-boolean v1, v7, LH1/A;->e:Z

    const/16 v6, 0x10

    iput v6, v7, LH1/A;->g:I

    invoke-virtual {v5, v7}, LW1/A;->t(Ld2/c;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v8, :cond_19

    return-object v8

    :cond_19
    :goto_f
    check-cast v5, Ljava/lang/String;

    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_1a

    const-string v6, "current_screen_elements"

    invoke-virtual {v4, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_1a
    if-nez v2, :cond_1b

    const-string v2, "action_required"

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "CRITICAL NEXT STEP: You are on the Google Search results page for \""

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\". Look at the search result links in current_screen_elements and IMMEDIATELY call click_ui_element with the link name or element_id to open the website! Do NOT claim you refined or created the video until you enter the website and submit the generation!"

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_1b
    move v12, v1

    goto/16 :goto_34

    :sswitch_1
    const-string v3, "set_brightness"

    invoke-virtual {v10, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1c

    goto/16 :goto_72

    :cond_1c
    iget-object v3, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "action"

    const-string v5, ""

    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "optString(...)"

    invoke-static {v4, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v3}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    iget-object v4, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v5, "percentage"

    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1d

    iget-object v4, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v5, "percentage"

    invoke-virtual {v4, v5, v6}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v4

    invoke-static {v4}, Ld2/f;->b(I)Ljava/lang/Integer;

    move-result-object v9

    :cond_1d
    const-string v4, "set"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1e

    if-eqz v9, :cond_1e

    invoke-virtual {v1}, Lcom/jarvis/assistant/JarvisApp;->c()LE1/e;

    move-result-object v1

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-virtual {v1, v3}, LE1/e;->j(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_10

    :cond_1e
    const-string v4, "increase"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1f

    invoke-virtual {v1}, Lcom/jarvis/assistant/JarvisApp;->c()LE1/e;

    move-result-object v1

    invoke-virtual {v1, v0}, LE1/e;->a(Z)Ljava/lang/String;

    move-result-object v1

    goto :goto_10

    :cond_1f
    const-string v4, "decrease"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_20

    invoke-virtual {v1}, Lcom/jarvis/assistant/JarvisApp;->c()LE1/e;

    move-result-object v1

    invoke-virtual {v1, v11}, LE1/e;->a(Z)Ljava/lang/String;

    move-result-object v1

    goto :goto_10

    :cond_20
    const-string v1, "Brightness unchanged."

    :goto_10
    const-string v3, "success"

    invoke-virtual {v2, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v3, "message"

    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :sswitch_2
    const-string v4, "open_website"

    invoke-virtual {v10, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_21

    goto/16 :goto_72

    :cond_21
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    iget-object v5, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v6, "urls"

    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v5

    if-eqz v5, :cond_23

    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    move-result v6

    move v10, v11

    :goto_11
    if-ge v10, v6, :cond_23

    invoke-virtual {v5, v10}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    move-result-object v13

    const-string v11, "getString(...)"

    invoke-static {v11, v13}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v13}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v13

    if-lez v13, :cond_22

    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_22
    add-int/2addr v10, v0

    const/4 v11, 0x0

    goto :goto_11

    :cond_23
    iget-object v5, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v6, "query"

    const-string v10, ""

    invoke-virtual {v5, v6, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "optString(...)"

    invoke-static {v6, v5}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v5}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_26

    invoke-virtual {v1}, Lcom/jarvis/assistant/JarvisApp;->c()LE1/e;

    invoke-static {v5}, LE1/e;->c(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v6

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_24
    :goto_12
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_25

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_24

    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_25
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_26

    invoke-virtual {v1}, Lcom/jarvis/assistant/JarvisApp;->c()LE1/e;

    invoke-static {v5}, LE1/e;->h(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_26

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_26
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_27

    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_27

    invoke-static {v5}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v10, "https://www.google.com/search?q="

    invoke-direct {v6, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_27
    invoke-static {v4}, LY1/i;->q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    if-nez v5, :cond_28

    const-string v5, ""

    :cond_28
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_29

    goto :goto_13

    :cond_29
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_2a
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_2b

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    const-string v11, "flow.google"

    invoke-static {v10, v11, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v10

    if-eqz v10, :cond_2a

    iget-object v6, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v6}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v6, v10}, Lcom/jarvis/assistant/background/JarvisConversationService;->s(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_2b

    iget-object v6, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v0, v6, Lcom/jarvis/assistant/background/JarvisConversationService;->U:Z

    :cond_2b
    :goto_13
    sget-object v6, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {}, LU0/e;->r()Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    move-result-object v6

    if-eqz v6, :cond_2c

    invoke-virtual {v6}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v6

    if-eqz v6, :cond_2c

    invoke-virtual {v6}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v6

    if-eqz v6, :cond_2c

    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_2d

    :cond_2c
    const-string v6, ""

    :cond_2d
    const-string v10, "chrome"

    invoke-static {v6, v10, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v10

    if-nez v10, :cond_2f

    const-string v10, "browser"

    invoke-static {v6, v10, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v6

    if-eqz v6, :cond_2e

    goto :goto_14

    :cond_2e
    const/4 v6, 0x0

    goto :goto_15

    :cond_2f
    :goto_14
    move v6, v0

    :goto_15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    if-eqz v6, :cond_32

    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_32

    iget-object v6, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v6, v6, Lcom/jarvis/assistant/background/JarvisConversationService;->C:Ljava/lang/String;

    invoke-static {v6, v5}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_32

    iget-object v6, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    move-object/from16 p1, v1

    iget-wide v0, v6, Lcom/jarvis/assistant/background/JarvisConversationService;->D:J

    sub-long v0, v10, v0

    cmp-long v0, v0, v14

    if-gez v0, :cond_33

    const-string v0, "JarvisService"

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "open_website: already on "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " in Chrome. Suppressing redundant reload."

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, LW1/A;->k:LU0/e;

    invoke-virtual {v0}, LU0/e;->q()LW1/A;

    move-result-object v0

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v5, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-boolean v12, v7, LH1/A;->e:Z

    iput v3, v7, LH1/A;->g:I

    invoke-static {v1, v0, v5, v7}, Lcom/jarvis/assistant/background/JarvisConversationService;->I(Lcom/jarvis/assistant/background/JarvisConversationService;LW1/A;Ljava/lang/String;Ld2/c;)Ljava/io/Serializable;

    move-result-object v0

    if-ne v0, v8, :cond_30

    return-object v8

    :cond_30
    move-object v3, v2

    move-object v2, v5

    move v1, v12

    :goto_16
    check-cast v0, LX1/d;

    invoke-virtual {v0}, LX1/d;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v4, "success"

    const/4 v5, 0x1

    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v4, "message"

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Already on "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " in Chrome. The web page is currently loading/open on screen. DO NOT call open_website again! Look at current_screen_elements or video feed to type prompt or click buttons."

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_31

    const-string v2, "current_screen_elements"

    invoke-virtual {v3, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_31
    :goto_17
    move v12, v1

    move-object v2, v3

    goto/16 :goto_74

    :cond_32
    move-object/from16 p1, v1

    :cond_33
    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_34

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v5, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->C:Ljava/lang/String;

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-wide v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->D:J

    :cond_34
    const-string v0, "open-urls"

    new-instance v1, LH1/w;

    move-object/from16 v3, p1

    invoke-direct {v1, v3, v4, v9}, LH1/w;-><init>(Lcom/jarvis/assistant/JarvisApp;Ljava/util/ArrayList;Lb2/d;)V

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v4, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-object v5, v7, LH1/A;->d:Ljava/lang/Object;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/16 v3, 0x9

    iput v3, v7, LH1/A;->g:I

    sget-object v3, LB1/n;->a:LB1/n;

    invoke-virtual {v3, v0, v1, v7}, LB1/n;->e(Ljava/lang/String;Lk2/l;Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_35

    return-object v8

    :cond_35
    move-object/from16 v20, v4

    move v1, v12

    :goto_18
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const-string v3, "success"

    invoke-virtual {v2, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    if-eqz v0, :cond_3b

    const-string v0, "message"

    invoke-interface/range {v20 .. v20}, Ljava/util/List;->size()I

    move-result v3

    const/4 v4, 0x1

    if-le v3, v4, :cond_36

    invoke-interface/range {v20 .. v20}, Ljava/util/List;->size()I

    move-result v3

    const-string v21, ", "

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v22, 0x0

    const/16 v25, 0x3e

    invoke-static/range {v20 .. v25}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v4

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v10, "Opened "

    invoke-direct {v6, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " websites in separate Chrome tabs: "

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "."

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_19

    :cond_36
    invoke-static/range {v20 .. v20}, LY1/i;->q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    if-nez v3, :cond_37

    const-string v3, "website"

    :cond_37
    const-string v4, "Opened "

    const-string v6, " in Chrome."

    invoke-static {v4, v3, v6}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :goto_19
    invoke-virtual {v2, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    sget-object v0, LW1/A;->k:LU0/e;

    invoke-virtual {v0}, LU0/e;->q()LW1/A;

    move-result-object v0

    iget-object v3, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v9, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-object v9, v7, LH1/A;->d:Ljava/lang/Object;

    iput-boolean v1, v7, LH1/A;->e:Z

    const/16 v4, 0xa

    iput v4, v7, LH1/A;->g:I

    invoke-static {v3, v0, v5, v7}, Lcom/jarvis/assistant/background/JarvisConversationService;->I(Lcom/jarvis/assistant/background/JarvisConversationService;LW1/A;Ljava/lang/String;Ld2/c;)Ljava/io/Serializable;

    move-result-object v0

    if-ne v0, v8, :cond_38

    return-object v8

    :cond_38
    :goto_1a
    check-cast v0, LX1/d;

    iget-object v3, v0, LX1/d;->b:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    invoke-virtual {v0}, LX1/d;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_39

    const-string v4, "current_screen_elements"

    invoke-virtual {v2, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_39
    if-nez v3, :cond_3a

    const-string v0, "message"

    const-string v3, "Navigation was requested, but Chrome has not confirmed the destination page yet. Wait and inspect before acting."

    invoke-virtual {v2, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_3a
    :goto_1b
    move v12, v1

    goto/16 :goto_74

    :cond_3b
    const-string v0, "message"

    const-string v3, "Could not open the requested websites."

    invoke-virtual {v2, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_1b

    :sswitch_3
    const-string v0, "youtube_accessibility_action"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3c

    goto/16 :goto_72

    :cond_3c
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "action"

    const-string v3, ""

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {}, LU0/e;->r()Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    move-result-object v1

    if-eqz v1, :cond_44

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v3

    sparse-switch v3, :sswitch_data_1

    goto :goto_1c

    :sswitch_4
    const-string v3, "skip_ad"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3d

    goto :goto_1c

    :cond_3d
    invoke-virtual {v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->U()Z

    move-result v1

    goto :goto_1d

    :sswitch_5
    const-string v3, "click_first"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3e

    goto :goto_1c

    :cond_3e
    invoke-virtual {v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->j()Z

    move-result v1

    goto :goto_1d

    :sswitch_6
    const-string v3, "open_channel"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3f

    goto :goto_1c

    :cond_3f
    invoke-virtual {v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->L()Z

    move-result v1

    goto :goto_1d

    :sswitch_7
    const-string v3, "subscribe"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_40

    goto :goto_1c

    :cond_40
    invoke-virtual {v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->Y()Z

    move-result v1

    goto :goto_1d

    :sswitch_8
    const-string v3, "fullscreen"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_41

    goto :goto_1c

    :cond_41
    invoke-virtual {v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->Z()Z

    move-result v1

    goto :goto_1d

    :sswitch_9
    const-string v3, "like"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_42

    :goto_1c
    const/4 v1, 0x0

    goto :goto_1d

    :cond_42
    invoke-virtual {v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->J()Z

    move-result v1

    :goto_1d
    const-string v3, "success"

    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v3, "message"

    if-eqz v1, :cond_43

    const-string v1, "Action \'"

    const-string v4, "\' executed."

    :goto_1e
    invoke-static {v1, v0, v4}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_1f

    :cond_43
    const-string v1, "Could not perform action \'"

    const-string v4, "\'."

    goto :goto_1e

    :goto_1f
    invoke-virtual {v2, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :cond_44
    const-string v0, "success"

    const/4 v1, 0x0

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "message"

    const-string v1, "Accessibility service is not enabled. Please enable it in Settings."

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :sswitch_a
    const-string v0, "scroll_screen"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_45

    goto/16 :goto_72

    :cond_45
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "direction"

    const-string v3, "down"

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v3, "distance"

    const-string v4, "small"

    invoke-virtual {v1, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sget-object v3, LW1/A;->k:LU0/e;

    invoke-virtual {v3}, LU0/e;->q()LW1/A;

    move-result-object v3

    sget-object v4, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {}, LU0/e;->r()Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    move-result-object v4

    if-eqz v4, :cond_46

    invoke-virtual {v4}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v4

    goto :goto_20

    :cond_46
    move-object v4, v9

    :goto_20
    if-eqz v4, :cond_49

    invoke-virtual {v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v5

    if-eqz v5, :cond_49

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_49

    const-string v6, "instagram"

    const/4 v10, 0x1

    invoke-static {v5, v6, v10}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-ne v5, v10, :cond_49

    new-instance v5, LU0/e;

    invoke-direct {v5}, LU0/e;-><init>()V

    invoke-virtual {v5, v4}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_47

    goto :goto_21

    :cond_47
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_48
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_49

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LW1/f;

    invoke-virtual {v5}, LW1/f;->i()Z

    move-result v6

    if-eqz v6, :cond_48

    invoke-virtual {v5}, LW1/f;->f()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v6, "Unlike"

    const/4 v10, 0x1

    invoke-static {v5, v6, v10}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v5

    if-eqz v5, :cond_48

    const/4 v4, 0x1

    goto :goto_22

    :cond_49
    :goto_21
    const/4 v4, 0x0

    :goto_22
    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v5}, Lcom/jarvis/assistant/background/JarvisConversationService;->t(Lcom/jarvis/assistant/background/JarvisConversationService;)Z

    move-result v5

    if-eqz v5, :cond_4b

    if-eqz v4, :cond_4b

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v0

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/16 v1, 0x15

    iput v1, v7, LH1/A;->g:I

    sget-object v1, Lt2/C;->b:LA2/d;

    new-instance v4, LW1/u;

    invoke-direct {v4, v3, v9, v0}, LW1/u;-><init>(LW1/A;Lb2/d;Ljava/lang/String;)V

    invoke-static {v1, v4, v7}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_4a

    return-object v8

    :cond_4a
    move v1, v12

    :goto_23
    check-cast v0, LW1/e;

    :goto_24
    move v12, v1

    goto :goto_26

    :cond_4b
    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/16 v4, 0x16

    iput v4, v7, LH1/A;->g:I

    sget-object v4, Lt2/C;->b:LA2/d;

    new-instance v5, LW1/o;

    invoke-direct {v5, v3, v0, v1, v9}, LW1/o;-><init>(LW1/A;Ljava/lang/String;Ljava/lang/String;Lb2/d;)V

    invoke-static {v4, v5, v7}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_4c

    return-object v8

    :cond_4c
    move v1, v12

    :goto_25
    check-cast v0, LW1/e;

    goto :goto_24

    :goto_26
    const-string v1, "success"

    invoke-virtual {v0}, LW1/e;->d()Z

    move-result v3

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    invoke-virtual {v0}, LW1/e;->b()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v0}, LW1/e;->e()Ljava/lang/Boolean;

    move-result-object v1

    if-eqz v1, :cond_4d

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const-string v3, "verified"

    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    :cond_4d
    invoke-virtual {v0}, LW1/e;->a()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_4e

    const-string v1, "current_screen_elements"

    invoke-virtual {v0}, LW1/e;->a()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_4e
    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->t(Lcom/jarvis/assistant/background/JarvisConversationService;)Z

    move-result v1

    if-eqz v1, :cond_4f

    invoke-virtual {v0}, LW1/e;->e()Ljava/lang/Boolean;

    move-result-object v1

    const/4 v3, 0x1

    invoke-static {v3}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-static {v1, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4f

    invoke-virtual {v0}, LW1/e;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "stable end"

    invoke-static {v0, v1, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_4f

    const/4 v0, 0x1

    goto :goto_27

    :cond_4f
    const/4 v0, 0x0

    :goto_27
    if-eqz v0, :cond_52

    sget-object v1, LB1/n;->a:LB1/n;

    sget-object v1, LB1/n;->b:LB1/e;

    iget-object v3, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz v1, :cond_50

    iget-object v4, v1, LB1/e;->H:LB1/d;

    goto :goto_28

    :cond_50
    move-object v4, v9

    :goto_28
    sget-object v5, LB1/d;->e:LB1/d;

    if-ne v4, v5, :cond_51

    iget-object v1, v1, LB1/e;->r:Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_51

    const/4 v1, 0x1

    goto :goto_29

    :cond_51
    const/4 v1, 0x0

    :goto_29
    invoke-static {v3, v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->B(Lcom/jarvis/assistant/background/JarvisConversationService;Z)V

    :cond_52
    if-nez v0, :cond_eb

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->p(Lcom/jarvis/assistant/background/JarvisConversationService;)Z

    move-result v0

    if-eqz v0, :cond_eb

    sget-object v0, LB1/t;->f:Ljava/util/List;

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LK2/l;->a0(Ljava/lang/String;)LB1/t;

    move-result-object v0

    iget-boolean v0, v0, LB1/t;->b:Z

    if-eqz v0, :cond_eb

    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {}, LU0/e;->r()Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    move-result-object v0

    if-eqz v0, :cond_53

    invoke-virtual {v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    goto :goto_2a

    :cond_53
    move-object v0, v9

    :goto_2a
    invoke-static {v0}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v0

    invoke-virtual {v0}, LB1/p;->b()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_54

    invoke-virtual {v0}, LB1/p;->a()I

    move-result v1

    if-lez v1, :cond_54

    const/4 v1, 0x1

    goto :goto_2b

    :cond_54
    const/4 v1, 0x0

    :goto_2b
    if-eqz v1, :cond_55

    iget-object v3, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v3}, Lcom/jarvis/assistant/background/JarvisConversationService;->i(Lcom/jarvis/assistant/background/JarvisConversationService;)LB1/p;

    move-result-object v3

    if-eqz v3, :cond_55

    invoke-virtual {v3, v0}, LB1/p;->c(LB1/p;)Z

    move-result v3

    const/4 v4, 0x1

    if-ne v3, v4, :cond_55

    iget-object v3, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget v3, v3, Lcom/jarvis/assistant/background/JarvisConversationService;->H:I

    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    add-int/lit8 v6, v3, 0x1

    iput v6, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->H:I

    invoke-static {v3}, Ld2/f;->b(I)Ljava/lang/Integer;

    goto :goto_2c

    :cond_55
    iget-object v3, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 v4, 0x0

    iput v4, v3, Lcom/jarvis/assistant/background/JarvisConversationService;->H:I

    :goto_2c
    iget-object v3, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz v1, :cond_56

    move-object v9, v0

    :cond_56
    iput-object v9, v3, Lcom/jarvis/assistant/background/JarvisConversationService;->I:LB1/p;

    iget v0, v3, Lcom/jarvis/assistant/background/JarvisConversationService;->H:I

    const/4 v1, 0x2

    if-lt v0, v1, :cond_57

    const/4 v0, 0x1

    goto :goto_2d

    :cond_57
    const/4 v0, 0x0

    :goto_2d
    invoke-static {v3, v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->B(Lcom/jarvis/assistant/background/JarvisConversationService;Z)V

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->G:Z

    if-eqz v0, :cond_eb

    const-string v0, "success"

    const/4 v1, 0x1

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "bulk_end_of_list_verified"

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "message"

    const-string v1, "Two consecutive fresh screen observations after scrolling showed no further list content. Recheck that the visible batch is processed, then the requested list is at its end."

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :sswitch_b
    const-string v0, "type_text"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_58

    goto/16 :goto_72

    :cond_58
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "text"

    const-string v3, ""

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "target_input_name"

    const-string v4, ""

    invoke-virtual {v0, v1, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "submit"

    const/4 v5, 0x0

    invoke-virtual {v1, v4, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v25

    iget-object v1, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "x"

    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_59

    iget-object v1, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "x"

    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    move-result v1

    invoke-static {v1}, Ld2/f;->b(I)Ljava/lang/Integer;

    move-result-object v1

    move-object/from16 v23, v1

    goto :goto_2e

    :cond_59
    move-object/from16 v23, v9

    :goto_2e
    iget-object v1, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "y"

    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_5a

    iget-object v1, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "y"

    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    move-result v1

    invoke-static {v1}, Ld2/f;->b(I)Ljava/lang/Integer;

    move-result-object v1

    move-object/from16 v24, v1

    goto :goto_2f

    :cond_5a
    move-object/from16 v24, v9

    :goto_2f
    sget-object v1, LW1/A;->k:LU0/e;

    invoke-virtual {v1}, LU0/e;->q()LW1/A;

    move-result-object v21

    invoke-static {v3}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_5b

    move-object/from16 v22, v0

    goto :goto_30

    :cond_5b
    move-object/from16 v22, v9

    :goto_30
    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v3, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-object v0, v7, LH1/A;->d:Ljava/lang/Object;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/16 v1, 0x14

    iput v1, v7, LH1/A;->g:I

    sget-object v1, Lt2/C;->b:LA2/d;

    new-instance v4, LW1/q;

    const/16 v27, 0x0

    move-object/from16 v20, v4

    move-object/from16 v26, v3

    invoke-direct/range {v20 .. v27}, LW1/q;-><init>(LW1/A;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;Lb2/d;)V

    invoke-static {v1, v4, v7}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v8, :cond_5c

    return-object v8

    :cond_5c
    move-object v4, v2

    move-object v2, v0

    :goto_31
    check-cast v1, LW1/e;

    const-string v0, "success"

    invoke-virtual {v1}, LW1/e;->d()Z

    move-result v5

    invoke-virtual {v4, v0, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "message"

    invoke-virtual {v1}, LW1/e;->b()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v0, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v1}, LW1/e;->e()Ljava/lang/Boolean;

    move-result-object v0

    if-eqz v0, :cond_5d

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const-string v5, "verified"

    invoke-virtual {v4, v5, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    :cond_5d
    invoke-virtual {v1}, LW1/e;->a()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_5e

    const-string v0, "current_screen_elements"

    invoke-virtual {v1}, LW1/e;->a()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v0, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_5e
    invoke-static {v2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const-string v0, "prompt"

    const/4 v5, 0x1

    invoke-static {v2, v0, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_60

    const-string v0, "create"

    invoke-static {v2, v0, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_60

    const-string v0, "describe"

    invoke-static {v2, v0, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_5f

    goto :goto_32

    :cond_5f
    const/4 v0, 0x0

    goto :goto_33

    :cond_60
    :goto_32
    const/4 v0, 0x1

    :goto_33
    iget-object v2, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->U:Z

    if-eqz v2, :cond_61

    if-eqz v0, :cond_61

    invoke-virtual {v1}, LW1/e;->d()Z

    move-result v0

    if-eqz v0, :cond_61

    invoke-virtual {v1}, LW1/e;->e()Ljava/lang/Boolean;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {v1}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-static {v0, v2}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_61

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->V:Z

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->X:Ljava/lang/String;

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->W:Z

    const-string v0, "JarvisService"

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Google Flow prompt readback verified ("

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " chars)"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_61
    :goto_34
    move-object v2, v4

    goto/16 :goto_74

    :sswitch_c
    const-string v0, "click_ui_element"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_62

    goto/16 :goto_72

    :cond_62
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "target_name"

    const-string v4, ""

    invoke-virtual {v0, v1, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "element_id"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_63

    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "element_id"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ld2/f;->b(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v29, v0

    goto :goto_35

    :cond_63
    move-object/from16 v29, v9

    :goto_35
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "is_toggle"

    const/4 v5, 0x0

    invoke-virtual {v0, v1, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v28

    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "description"

    const-string v5, ""

    invoke-virtual {v0, v1, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v24

    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "x"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_64

    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "x"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ld2/f;->b(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v25, v0

    goto :goto_36

    :cond_64
    move-object/from16 v25, v9

    :goto_36
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "y"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_65

    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "y"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ld2/f;->b(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v26, v0

    goto :goto_37

    :cond_65
    move-object/from16 v26, v9

    :goto_37
    sget-object v0, LW1/A;->k:LU0/e;

    invoke-virtual {v0}, LU0/e;->q()LW1/A;

    move-result-object v0

    sget-object v1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {}, LU0/e;->r()Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    move-result-object v1

    if-eqz v1, :cond_66

    invoke-virtual {v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v1

    goto :goto_38

    :cond_66
    move-object v1, v9

    :goto_38
    if-eqz v1, :cond_69

    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v5

    if-eqz v5, :cond_69

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_69

    const-string v6, "instagram"

    const/4 v10, 0x1

    invoke-static {v5, v6, v10}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-ne v5, v10, :cond_69

    new-instance v5, LU0/e;

    invoke-direct {v5}, LU0/e;-><init>()V

    invoke-virtual {v5, v1}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_67

    goto :goto_39

    :cond_67
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_68
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_69

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LW1/f;

    invoke-virtual {v5}, LW1/f;->i()Z

    move-result v6

    if-eqz v6, :cond_68

    invoke-virtual {v5}, LW1/f;->f()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v6, "Unlike"

    const/4 v10, 0x1

    invoke-static {v5, v6, v10}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v5

    if-eqz v5, :cond_68

    const/4 v1, 0x1

    goto :goto_3a

    :cond_69
    :goto_39
    const/4 v1, 0x0

    :goto_3a
    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v5}, Lcom/jarvis/assistant/background/JarvisConversationService;->t(Lcom/jarvis/assistant/background/JarvisConversationService;)Z

    move-result v5

    if-eqz v5, :cond_6b

    if-eqz v1, :cond_6b

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v1

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v4, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/16 v5, 0x12

    iput v5, v7, LH1/A;->g:I

    sget-object v5, Lt2/C;->b:LA2/d;

    new-instance v6, LW1/u;

    invoke-direct {v6, v0, v9, v1}, LW1/u;-><init>(LW1/A;Lb2/d;Ljava/lang/String;)V

    invoke-static {v5, v6, v7}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_6a

    return-object v8

    :cond_6a
    move-object v5, v2

    move v1, v12

    :goto_3b
    check-cast v0, LW1/e;

    :goto_3c
    move v12, v1

    move-object v2, v5

    goto :goto_3f

    :cond_6b
    invoke-static {v4}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v1

    const-string v5, "chrome"

    const/4 v6, 0x1

    invoke-static {v1, v5, v6}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_6c

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v1

    const-string v5, "settings"

    invoke-static {v1, v5, v6}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_6c

    const/16 v30, 0x1

    goto :goto_3d

    :cond_6c
    const/16 v30, 0x0

    :goto_3d
    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->t(Lcom/jarvis/assistant/background/JarvisConversationService;)Z

    move-result v27

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v21

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v4, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/16 v1, 0x13

    iput v1, v7, LH1/A;->g:I

    sget-object v1, Lt2/C;->b:LA2/d;

    new-instance v5, LW1/m;

    const/16 v31, 0x0

    move-object/from16 v20, v5

    move-object/from16 v22, v0

    move-object/from16 v23, v4

    invoke-direct/range {v20 .. v31}, LW1/m;-><init>(Ljava/lang/String;LW1/A;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZZLjava/lang/Integer;ZLb2/d;)V

    invoke-static {v1, v5, v7}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_6d

    return-object v8

    :cond_6d
    move-object v5, v2

    move v1, v12

    :goto_3e
    check-cast v0, LW1/e;

    goto :goto_3c

    :goto_3f
    const-string v1, "success"

    invoke-virtual {v0}, LW1/e;->d()Z

    move-result v5

    invoke-virtual {v2, v1, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    invoke-virtual {v0}, LW1/e;->b()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v1, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v0}, LW1/e;->e()Ljava/lang/Boolean;

    move-result-object v1

    if-eqz v1, :cond_6e

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const-string v5, "verified"

    invoke-virtual {v2, v5, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    :cond_6e
    invoke-virtual {v0}, LW1/e;->a()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_6f

    const-string v1, "current_screen_elements"

    invoke-virtual {v0}, LW1/e;->a()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v1, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_6f
    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->t(Lcom/jarvis/assistant/background/JarvisConversationService;)Z

    move-result v1

    if-eqz v1, :cond_70

    invoke-virtual {v0}, LW1/e;->e()Ljava/lang/Boolean;

    move-result-object v1

    const/4 v5, 0x1

    invoke-static {v5}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-static {v1, v6}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_71

    invoke-virtual {v0}, LW1/e;->b()Ljava/lang/String;

    move-result-object v1

    const-string v6, "stable end"

    invoke-static {v1, v6, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_71

    move v1, v5

    goto :goto_40

    :cond_70
    const/4 v5, 0x1

    :cond_71
    const/4 v1, 0x0

    :goto_40
    if-eqz v1, :cond_73

    iget-object v6, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v6, v5}, Lcom/jarvis/assistant/background/JarvisConversationService;->B(Lcom/jarvis/assistant/background/JarvisConversationService;Z)V

    sget-object v5, LB1/n;->a:LB1/n;

    sget-object v5, LB1/n;->b:LB1/e;

    if-eqz v5, :cond_73

    iget-object v6, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v8, v5, LB1/e;->H:LB1/d;

    sget-object v10, LB1/d;->e:LB1/d;

    if-ne v8, v10, :cond_72

    iget-object v5, v5, LB1/e;->r:Ljava/util/Set;

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_72

    const/4 v5, 0x1

    goto :goto_41

    :cond_72
    const/4 v5, 0x0

    :goto_41
    invoke-static {v6, v5}, Lcom/jarvis/assistant/background/JarvisConversationService;->B(Lcom/jarvis/assistant/background/JarvisConversationService;Z)V

    :cond_73
    if-nez v1, :cond_74

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->p(Lcom/jarvis/assistant/background/JarvisConversationService;)Z

    move-result v1

    if-eqz v1, :cond_74

    sget-object v1, LB1/t;->f:Ljava/util/List;

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LK2/l;->a0(Ljava/lang/String;)LB1/t;

    move-result-object v1

    iget-boolean v1, v1, LB1/t;->b:Z

    if-eqz v1, :cond_74

    invoke-virtual {v0}, LW1/e;->d()Z

    move-result v1

    if-eqz v1, :cond_74

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 v5, 0x0

    invoke-static {v1, v5}, Lcom/jarvis/assistant/background/JarvisConversationService;->B(Lcom/jarvis/assistant/background/JarvisConversationService;Z)V

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v5, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->H:I

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v9, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->I:LB1/p;

    :cond_74
    invoke-static {v4}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v5, "ROOT"

    const-string v6, "toLowerCase(...)"

    invoke-static {v1, v5, v4, v1, v6}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "generate"

    invoke-static {v4, v5}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_76

    const-string v5, "start generation"

    invoke-static {v4, v5}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_76

    const-string v5, "submit"

    invoke-static {v4, v5}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_76

    const-string v5, "create arrow"

    invoke-static {v4, v5}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_75

    goto :goto_42

    :cond_75
    const/4 v4, 0x0

    goto :goto_43

    :cond_76
    :goto_42
    const/4 v4, 0x1

    :goto_43
    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v5, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->U:Z

    if-eqz v5, :cond_7c

    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v5, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->V:Z

    if-eqz v5, :cond_7c

    if-eqz v4, :cond_7c

    invoke-virtual {v0}, LW1/e;->d()Z

    move-result v4

    if-eqz v4, :cond_7c

    invoke-virtual {v0}, LW1/e;->a()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "toLowerCase(...)"

    invoke-static {v5, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v5}, Lcom/jarvis/assistant/background/JarvisConversationService;->m(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    const-string v5, "toLowerCase(...)"

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v5, 0x14

    invoke-static {v5, v1}, Ls2/j;->g1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v5

    if-lt v5, v3, :cond_77

    invoke-static {v4, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_77

    const/4 v1, 0x1

    goto :goto_44

    :cond_77
    const/4 v1, 0x0

    :goto_44
    const-string v3, "created oct"

    const-string v5, "generating"

    const-string v6, "generation in progress"

    const-string v8, "video generated"

    filled-new-array {v3, v5, v6, v8}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_79

    :cond_78
    const/4 v3, 0x0

    goto :goto_45

    :cond_79
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_7a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_78

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/CharSequence;

    invoke-static {v4, v5}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_7a

    const/4 v3, 0x1

    :goto_45
    iget-object v4, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz v1, :cond_7b

    if-eqz v3, :cond_7b

    const/4 v1, 0x1

    goto :goto_46

    :cond_7b
    const/4 v1, 0x0

    :goto_46
    iput-boolean v1, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->W:Z

    const-string v1, "JarvisService"

    iget-object v3, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v3, v3, Lcom/jarvis/assistant/background/JarvisConversationService;->V:Z

    iget-object v4, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v4, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->W:Z

    invoke-virtual {v0}, LW1/e;->e()Ljava/lang/Boolean;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v8, "Flow submit verification: prompt="

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, ", generation="

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, ", tapVerified="

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_7c
    invoke-virtual {v0}, LW1/e;->c()Z

    move-result v0

    if-eqz v0, :cond_eb

    const-string v0, "requires_confirmation"

    const/4 v1, 0x1

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->L:Z

    sget-object v0, LB1/n;->a:LB1/n;

    sget-object v1, LB1/g;->l:LB1/g;

    invoke-virtual {v0, v1}, LB1/n;->x(LB1/g;)V

    goto/16 :goto_74

    :sswitch_d
    move-object v3, v1

    const-string v0, "set_flashlight"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7d

    goto/16 :goto_72

    :cond_7d
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "enabled"

    const/4 v4, 0x1

    invoke-virtual {v0, v1, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {v3}, Lcom/jarvis/assistant/JarvisApp;->c()LE1/e;

    move-result-object v1

    invoke-virtual {v1, v0}, LE1/e;->k(Z)Ljava/lang/String;

    move-result-object v0

    const-string v1, "success"

    invoke-virtual {v2, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    invoke-virtual {v2, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :sswitch_e
    const-string v0, "media_playback_control"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7e

    goto/16 :goto_72

    :cond_7e
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "action"

    const-string v3, ""

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1, v0}, La/a;->R(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v1

    const-string v3, "success"

    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Media action \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\' performed."

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :sswitch_f
    const-string v0, "whatsapp_call"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7f

    goto/16 :goto_72

    :cond_7f
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "recipient_name"

    const-string v3, ""

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v3, "call_type"

    const-string v4, "voice"

    invoke-virtual {v1, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "optString(...)"

    invoke-static {v3, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v3, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "app_number"

    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_80

    iget-object v3, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "app_number"

    const/4 v5, 0x1

    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v3

    invoke-static {v3}, Ld2/f;->b(I)Ljava/lang/Integer;

    move-result-object v9

    goto :goto_47

    :cond_80
    const/4 v5, 0x1

    :goto_47
    iget-object v3, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "confirmed"

    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v3

    iget-object v4, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v4}, Lcom/jarvis/assistant/background/JarvisConversationService;->e(Lcom/jarvis/assistant/background/JarvisConversationService;)LL1/h;

    move-result-object v4

    if-eqz v4, :cond_81

    invoke-virtual {v4}, LL1/h;->b()V

    :cond_81
    iget-object v4, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v4, v0, v1, v9, v3}, LK2/l;->u0(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)La/a;

    move-result-object v0

    instance-of v1, v0, LV1/C;

    if-eqz v1, :cond_82

    new-instance v1, LX1/d;

    const/4 v3, 0x1

    invoke-static {v3}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v4

    check-cast v0, LV1/C;

    invoke-virtual {v0}, LV1/C;->e0()Ljava/lang/String;

    move-result-object v0

    const-string v5, "Calling "

    const-string v6, " on WhatsApp."

    invoke-static {v5, v0, v6}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v4, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_48

    :cond_82
    const/4 v3, 0x1

    instance-of v1, v0, LV1/B;

    if-eqz v1, :cond_83

    new-instance v1, LX1/d;

    invoke-static {v3}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v4

    check-cast v0, LV1/B;

    invoke-virtual {v0}, LV1/B;->e0()Ljava/lang/String;

    move-result-object v0

    const-string v3, "Please confirm WhatsApp call to "

    const-string v5, "."

    invoke-static {v3, v0, v5}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v4, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_48

    :cond_83
    instance-of v1, v0, LV1/z;

    if-eqz v1, :cond_84

    new-instance v1, LX1/d;

    const/4 v3, 0x0

    invoke-static {v3}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v4, "Multiple WhatsApp apps found. Please specify WhatsApp 1 or 2."

    invoke-direct {v1, v0, v4}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_48

    :cond_84
    const/4 v3, 0x0

    instance-of v1, v0, LV1/w;

    if-eqz v1, :cond_85

    new-instance v1, LX1/d;

    invoke-static {v3}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v4

    check-cast v0, LV1/w;

    invoke-virtual {v0}, LV1/w;->e0()Ljava/lang/String;

    move-result-object v0

    const-string v5, "Could not find contact "

    const-string v6, "."

    invoke-static {v5, v0, v6}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v4, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_48

    :cond_85
    instance-of v1, v0, LV1/A;

    if-eqz v1, :cond_86

    new-instance v1, LX1/d;

    invoke-static {v3}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v4

    check-cast v0, LV1/A;

    invoke-virtual {v0}, LV1/A;->e0()Ljava/lang/String;

    move-result-object v0

    const-string v5, "Multiple contacts found for "

    const-string v6, "."

    invoke-static {v5, v0, v6}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v4, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_48

    :cond_86
    instance-of v1, v0, LV1/y;

    if-eqz v1, :cond_87

    new-instance v1, LX1/d;

    invoke-static {v3}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v4, "Contacts permission not granted."

    invoke-direct {v1, v0, v4}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_48

    :cond_87
    instance-of v1, v0, LV1/x;

    if-eqz v1, :cond_88

    new-instance v1, LX1/d;

    invoke-static {v3}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v4

    check-cast v0, LV1/x;

    invoke-virtual {v0}, LV1/x;->e0()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v4, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_48
    iget-object v0, v1, LX1/d;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {v1}, LX1/d;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const-string v3, "success"

    invoke-virtual {v2, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "message"

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :cond_88
    new-instance v0, LX1/b;

    invoke-direct {v0}, LX1/b;-><init>()V

    throw v0

    :sswitch_10
    const-string v0, "inspect_screen"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_89

    goto/16 :goto_72

    :cond_89
    sget-object v0, LW1/A;->k:LU0/e;

    invoke-virtual {v0}, LU0/e;->q()LW1/A;

    move-result-object v0

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/16 v1, 0x19

    iput v1, v7, LH1/A;->g:I

    invoke-virtual {v0, v7}, LW1/A;->t(Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_8a

    return-object v8

    :cond_8a
    move v1, v12

    :goto_49
    check-cast v0, Ljava/lang/String;

    const-string v3, "success"

    const/4 v4, 0x1

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v3, "screen_summary"

    invoke-virtual {v2, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "message"

    const-string v3, "Screen inspected successfully."

    invoke-virtual {v2, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_1b

    :sswitch_11
    const-string v0, "go_to_background"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8b

    goto/16 :goto_72

    :cond_8b
    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v3, "toString(...)"

    invoke-static {v3, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0, v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->r(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_8c

    const-string v0, "success"

    const/4 v1, 0x0

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "message"

    const-string v3, "REFUSED: The user\'s current request did not explicitly ask Jarvis to go to standby. Keep the conversation active and continue the requested task."

    invoke-virtual {v2, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :cond_8c
    const/4 v1, 0x0

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->p(Lcom/jarvis/assistant/background/JarvisConversationService;)Z

    move-result v0

    if-eqz v0, :cond_8d

    const-string v0, "success"

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "message"

    const-string v1, "REFUSED: a task is still running. Do NOT go to background. Continue the task, or tell the user honestly what is blocking it."

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :cond_8d
    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->u(Lcom/jarvis/assistant/background/JarvisConversationService;)V

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->d(Lcom/jarvis/assistant/background/JarvisConversationService;)V

    const-string v0, "success"

    const/4 v1, 0x1

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "message"

    const-string v1, "Sent JARVIS to background standby mode."

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :sswitch_12
    move-object v3, v1

    const-string v0, "open_app"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8e

    goto/16 :goto_72

    :cond_8e
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "app_name"

    const-string v4, ""

    invoke-virtual {v0, v1, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "app_number"

    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_8f

    iget-object v1, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "app_number"

    const/4 v5, 0x1

    invoke-virtual {v1, v4, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v1

    invoke-static {v1}, Ld2/f;->b(I)Ljava/lang/Integer;

    move-result-object v1

    goto :goto_4a

    :cond_8f
    const/4 v5, 0x1

    move-object v1, v9

    :goto_4a
    invoke-virtual {v3}, Lcom/jarvis/assistant/JarvisApp;->c()LE1/e;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {v0}, LE1/e;->h(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_9c

    const-string v1, "flow.google"

    invoke-static {v4, v1, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_90

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v1, v6}, Lcom/jarvis/assistant/background/JarvisConversationService;->s(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_90

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v5, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->U:Z

    :cond_90
    const-string v1, "JarvisService"

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "open_app: \'"

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\' is web platform, target URL: "

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {}, LU0/e;->r()Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    move-result-object v0

    if-eqz v0, :cond_91

    invoke-virtual {v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    if-eqz v0, :cond_91

    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v0

    if-eqz v0, :cond_91

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_92

    :cond_91
    const-string v0, ""

    :cond_92
    const-string v1, "chrome"

    const/4 v5, 0x1

    invoke-static {v0, v1, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-nez v1, :cond_94

    const-string v1, "browser"

    invoke-static {v0, v1, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_93

    goto :goto_4b

    :cond_93
    const/4 v0, 0x0

    goto :goto_4c

    :cond_94
    :goto_4b
    const/4 v0, 0x1

    :goto_4c
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    if-eqz v0, :cond_96

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->C:Ljava/lang/String;

    invoke-static {v0, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_96

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-wide v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->D:J

    sub-long v0, v5, v0

    cmp-long v0, v0, v14

    if-gez v0, :cond_96

    const-string v0, "JarvisService"

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "open_app: already on "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " in Chrome. Suppressing redundant re-open."

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, LW1/A;->k:LU0/e;

    invoke-virtual {v0}, LU0/e;->q()LW1/A;

    move-result-object v0

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v4, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/4 v3, 0x2

    iput v3, v7, LH1/A;->g:I

    invoke-static {v1, v0, v4, v7}, Lcom/jarvis/assistant/background/JarvisConversationService;->I(Lcom/jarvis/assistant/background/JarvisConversationService;LW1/A;Ljava/lang/String;Ld2/c;)Ljava/io/Serializable;

    move-result-object v0

    if-ne v0, v8, :cond_95

    return-object v8

    :cond_95
    move-object v3, v2

    move-object v2, v4

    move v1, v12

    :goto_4d
    check-cast v0, LX1/d;

    invoke-virtual {v0}, LX1/d;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v4, "success"

    const/4 v5, 0x1

    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v4, "verified"

    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v4, "message"

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Already on "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " in Chrome. The page is currently open on screen. DO NOT call open_app or open_website again! Locate UI elements on screen (e.g. \'+ New project\' or prompt box) and proceed."

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_31

    const-string v2, "current_screen_elements"

    invoke-virtual {v3, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_17

    :cond_96
    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->C:Ljava/lang/String;

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-wide v5, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->D:J

    const-string v0, "open-url:"

    invoke-virtual {v0, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, LH1/z;

    invoke-direct {v1, v3, v4, v9}, LH1/z;-><init>(Lcom/jarvis/assistant/JarvisApp;Ljava/lang/String;Lb2/d;)V

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v4, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/4 v3, 0x3

    iput v3, v7, LH1/A;->g:I

    sget-object v3, LB1/n;->a:LB1/n;

    invoke-virtual {v3, v0, v1, v7}, LB1/n;->e(Ljava/lang/String;Lk2/l;Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_97

    return-object v8

    :cond_97
    move-object v3, v2

    move-object v2, v4

    move v1, v12

    :goto_4e
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const-string v4, "success"

    invoke-virtual {v3, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v4, "message"

    if-eqz v0, :cond_98

    const-string v0, "Opened "

    const-string v5, " in Chrome."

    :goto_4f
    invoke-static {v0, v2, v5}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_50

    :cond_98
    const-string v0, "Failed to open "

    const-string v5, "."

    goto :goto_4f

    :goto_50
    invoke-virtual {v3, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    sget-object v0, LW1/A;->k:LU0/e;

    invoke-virtual {v0}, LU0/e;->q()LW1/A;

    move-result-object v0

    iget-object v4, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v3, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v2, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-boolean v1, v7, LH1/A;->e:Z

    const/4 v5, 0x4

    iput v5, v7, LH1/A;->g:I

    invoke-static {v4, v0, v2, v7}, Lcom/jarvis/assistant/background/JarvisConversationService;->I(Lcom/jarvis/assistant/background/JarvisConversationService;LW1/A;Ljava/lang/String;Ld2/c;)Ljava/io/Serializable;

    move-result-object v0

    if-ne v0, v8, :cond_99

    return-object v8

    :cond_99
    :goto_51
    check-cast v0, LX1/d;

    iget-object v4, v0, LX1/d;->b:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    invoke-virtual {v0}, LX1/d;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_9a

    const-string v2, "current_screen_elements"

    invoke-virtual {v3, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_52

    :cond_9a
    const-string v0, "current_screen_elements"

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Navigated to "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ". Use the latest available screen context; inspect_screen returns accessibility text unless Screen Share has a confirmed frame."

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :goto_52
    if-nez v4, :cond_9b

    const-string v0, "message"

    const-string v2, "Navigation was requested, but Chrome has not yet confirmed the destination page. Wait and inspect the current screen before tapping or typing."

    invoke-virtual {v3, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_9b
    const-string v0, "verified"

    invoke-virtual {v3, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    goto/16 :goto_17

    :cond_9c
    const-string v3, "open-app:"

    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-instance v4, LH1/v;

    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-direct {v4, v5, v0, v1, v9}, LH1/v;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;Ljava/lang/Integer;Lb2/d;)V

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v0, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/4 v1, 0x5

    iput v1, v7, LH1/A;->g:I

    sget-object v1, LB1/n;->a:LB1/n;

    invoke-virtual {v1, v3, v4, v7}, LB1/n;->e(Ljava/lang/String;Lk2/l;Ld2/c;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v8, :cond_9d

    return-object v8

    :cond_9d
    move-object v10, v0

    move-object v0, v2

    :goto_53
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    if-eqz v11, :cond_ac

    const-string v1, "JarvisService"

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "open_app: launched native app \'"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    const-string v1, "success"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Opened "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " app."

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    sget-object v1, LW1/A;->k:LU0/e;

    invoke-virtual {v1}, LU0/e;->q()LW1/A;

    move-result-object v14

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->W(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v0, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v10, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-object v14, v7, LH1/A;->d:Ljava/lang/Object;

    iput-boolean v12, v7, LH1/A;->e:Z

    iput-boolean v11, v7, LH1/A;->f:Z

    const/4 v1, 0x6

    iput v1, v7, LH1/A;->g:I

    const/4 v2, 0x0

    const-wide/16 v4, 0x2ee0

    move-object v1, v14

    move-object/from16 v6, p0

    invoke-virtual/range {v1 .. v6}, LW1/A;->w(LB1/p;Ljava/lang/String;JLd2/h;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v8, :cond_9e

    return-object v8

    :cond_9e
    move-object v4, v10

    move v2, v12

    move-object v3, v14

    :goto_54
    check-cast v1, LW1/g;

    iget-object v5, v1, LW1/g;->c:Ljava/util/List;

    iget-object v6, v1, LW1/g;->b:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-static {v6, v5}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_9f

    const-string v6, "current_screen_elements"

    invoke-virtual {v0, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_55

    :cond_9f
    const-string v5, "current_screen_elements"

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v10, "Opened "

    invoke-direct {v6, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, ". Use the latest available screen context; inspect_screen returns accessibility text unless Screen Share has a confirmed frame."

    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :goto_55
    sget-object v5, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {}, LU0/e;->r()Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    move-result-object v5

    if-eqz v5, :cond_a0

    invoke-virtual {v5}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v5

    if-eqz v5, :cond_a0

    invoke-virtual {v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v5

    if-eqz v5, :cond_a0

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    goto :goto_56

    :cond_a0
    move-object v5, v9

    :goto_56
    if-nez v5, :cond_a1

    const-string v5, ""

    :cond_a1
    iget-object v6, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v6}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lcom/jarvis/assistant/background/JarvisConversationService;->W(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1}, LW1/g;->a()Z

    move-result v1

    if-eqz v1, :cond_a4

    if-eqz v6, :cond_a2

    const/4 v1, 0x1

    invoke-static {v5, v6, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    goto :goto_57

    :cond_a2
    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_a3

    const/4 v5, 0x1

    goto :goto_57

    :cond_a3
    const/4 v5, 0x0

    :goto_57
    if-eqz v5, :cond_a4

    const/4 v1, 0x1

    goto :goto_58

    :cond_a4
    const/4 v1, 0x0

    :goto_58
    const-string v5, "verified"

    invoke-virtual {v0, v5, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->W(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v5, "spotify"

    invoke-static {v1, v5}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a8

    const-string v1, "play"

    const-string v5, "bajao"

    const-string v6, "chalao"

    const-string v10, "gaana chala"

    const-string v12, "gana chala"

    filled-new-array {v1, v5, v6, v10, v12}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_a6

    :cond_a5
    const/4 v1, 0x0

    goto :goto_59

    :cond_a6
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_a7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_a5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v5}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v10

    const/4 v12, 0x1

    invoke-static {v10, v6, v12}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v6

    if-eqz v6, :cond_a7

    const/4 v1, 0x1

    :goto_59
    if-eqz v1, :cond_a8

    const/4 v1, 0x1

    goto :goto_5a

    :cond_a8
    const/4 v1, 0x0

    :goto_5a
    if-eqz v11, :cond_ab

    if-eqz v1, :cond_ab

    invoke-static {v4}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const-string v1, "spotify"

    const/4 v5, 0x1

    invoke-static {v4, v1, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_ab

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v1

    iput-object v0, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v9, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-object v9, v7, LH1/A;->d:Ljava/lang/Object;

    iput-boolean v2, v7, LH1/A;->e:Z

    const/4 v4, 0x7

    iput v4, v7, LH1/A;->g:I

    invoke-virtual {v3, v1, v7}, LW1/A;->v(Ljava/lang/String;LH1/A;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v8, :cond_a9

    return-object v8

    :cond_a9
    :goto_5b
    check-cast v1, LW1/e;

    const-string v3, "success"

    invoke-virtual {v1}, LW1/e;->d()Z

    move-result v4

    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v3, "verified"

    invoke-virtual {v1}, LW1/e;->e()Ljava/lang/Boolean;

    move-result-object v4

    if-eqz v4, :cond_aa

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    goto :goto_5c

    :cond_aa
    const/4 v4, 0x0

    :goto_5c
    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v3, "message"

    invoke-virtual {v1}, LW1/e;->b()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v1}, LW1/e;->a()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_ab

    const-string v3, "current_screen_elements"

    invoke-virtual {v1}, LW1/e;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_ab
    move v12, v2

    goto :goto_5d

    :cond_ac
    const-string v1, "success"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Could not find or open "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "."

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :goto_5d
    move-object v2, v0

    goto/16 :goto_74

    :sswitch_13
    move-object v3, v1

    const-string v0, "search_youtube"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_ad

    goto/16 :goto_72

    :cond_ad
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "query"

    const-string v4, ""

    invoke-virtual {v0, v1, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    const-string v4, "toLowerCase(...)"

    invoke-static {v4, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "play "

    invoke-static {v1, v4}, Ls2/r;->F0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_af

    const-string v4, "play"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_af

    const-string v4, "video"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_af

    const-string v4, "play video"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_af

    const-string v4, "a video"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_af

    const-string v4, "song"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_af

    const-string v4, "play song"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_af

    const-string v4, "a song"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_af

    const-string v4, "music"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_af

    const-string v4, " chalao"

    invoke-static {v1, v4}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_af

    const-string v4, " bajao"

    invoke-static {v1, v4}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_ae

    goto :goto_5e

    :cond_ae
    const/4 v1, 0x0

    goto :goto_5f

    :cond_af
    :goto_5e
    const/4 v1, 0x1

    :goto_5f
    if-eqz v1, :cond_b6

    const-string v1, "JarvisService"

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "STRICT RULE INTERCEPTION: search_youtube called with play intent (\'"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\') -> rerouting to search_and_play_youtube!"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v1, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->e(Lcom/jarvis/assistant/background/JarvisConversationService;)LL1/h;

    move-result-object v1

    if-eqz v1, :cond_b0

    invoke-virtual {v1}, LL1/h;->b()V

    :cond_b0
    iget-object v1, v3, Lcom/jarvis/assistant/JarvisApp;->g:LE2/c;

    if-eqz v1, :cond_b5

    invoke-virtual {v1}, LE2/c;->z()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_b2

    const-string v4, "video"

    invoke-static {v0, v4}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_b2

    const-string v4, "play video"

    invoke-static {v0, v4}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_b2

    const-string v4, "song"

    invoke-static {v0, v4}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_b2

    const-string v4, "play song"

    invoke-static {v0, v4}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_b2

    const-string v4, "a song"

    invoke-static {v0, v4}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_b2

    const-string v4, "songs"

    invoke-static {v0, v4}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_b1

    goto :goto_60

    :cond_b1
    const-string v4, "(?i)^play\\s+"

    const-string v5, "compile(...)"

    const-string v6, ""

    const-string v8, "replaceAll(...)"

    invoke-static {v4, v5, v0, v6, v8}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_61

    :cond_b2
    :goto_60
    const-string v0, "my favorite song"

    :goto_61
    invoke-virtual {v3}, Lcom/jarvis/assistant/JarvisApp;->b()Lh1/o;

    move-result-object v4

    invoke-virtual {v4, v0}, Lh1/o;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3}, Lcom/jarvis/assistant/JarvisApp;->b()Lh1/o;

    move-result-object v3

    invoke-virtual {v3, v0}, Lh1/o;->p(Ljava/lang/String;)V

    iget-object v3, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v3, v0, v1}, La/a;->P(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)LG1/i;

    move-result-object v1

    const-string v3, "success"

    iget-boolean v4, v1, LG1/i;->a:Z

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v3, "message"

    iget-object v4, v1, LG1/i;->c:Ljava/lang/String;

    if-nez v4, :cond_b4

    iget-boolean v1, v1, LG1/i;->a:Z

    if-eqz v1, :cond_b3

    const-string v1, "Playing "

    const-string v4, " on YouTube."

    invoke-static {v1, v0, v4}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    goto :goto_62

    :cond_b3
    const-string v4, "Could not play on YouTube."

    :cond_b4
    :goto_62
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :cond_b5
    const-string v0, "youTubePreferences"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v9

    :cond_b6
    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1, v0}, La/a;->Q(Landroid/content/Context;Ljava/lang/String;)LG1/i;

    move-result-object v0

    const-string v1, "success"

    iget-boolean v3, v0, LG1/i;->a:Z

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    iget-object v0, v0, LG1/i;->c:Ljava/lang/String;

    if-nez v0, :cond_b7

    const-string v0, "Opened YouTube search results."

    :cond_b7
    invoke-virtual {v2, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :sswitch_14
    const-string v0, "press_key"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b8

    goto/16 :goto_72

    :cond_b8
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "key"

    const-string v3, "back"

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sget-object v1, LW1/A;->k:LU0/e;

    invoke-virtual {v1}, LU0/e;->q()LW1/A;

    move-result-object v1

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/16 v3, 0x17

    iput v3, v7, LH1/A;->g:I

    invoke-virtual {v1, v0, v7}, LW1/A;->s(Ljava/lang/String;LH1/A;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_b9

    return-object v8

    :cond_b9
    move v1, v12

    :goto_63
    check-cast v0, LW1/e;

    const-string v3, "success"

    invoke-virtual {v0}, LW1/e;->d()Z

    move-result v4

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v3, "message"

    invoke-virtual {v0}, LW1/e;->b()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_1b

    :sswitch_15
    const-string v0, "call_contact"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_ba

    goto/16 :goto_72

    :cond_ba
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "contact_name"

    const-string v3, ""

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->e(Lcom/jarvis/assistant/background/JarvisConversationService;)LL1/h;

    move-result-object v1

    if-eqz v1, :cond_bb

    invoke-virtual {v1}, LL1/h;->b()V

    :cond_bb
    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1, v0}, LK2/d;->h(Landroid/content/Context;Ljava/lang/String;)La/a;

    move-result-object v1

    instance-of v3, v1, LV1/o;

    if-eqz v3, :cond_bc

    new-instance v0, LX1/d;

    const/4 v3, 0x1

    invoke-static {v3}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v4

    check-cast v1, LV1/o;

    invoke-virtual {v1}, LV1/o;->e0()LV1/p;

    move-result-object v1

    invoke-virtual {v1}, LV1/p;->a()Ljava/lang/String;

    move-result-object v1

    const-string v3, "Calling "

    const-string v5, "."

    invoke-static {v3, v1, v5}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v4, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_65

    :cond_bc
    instance-of v3, v1, LV1/n;

    if-eqz v3, :cond_bd

    new-instance v1, LX1/d;

    const/4 v3, 0x0

    invoke-static {v3}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v4

    const-string v5, "Could not find contact "

    const-string v6, "."

    invoke-static {v5, v0, v6}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v4, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_64
    move-object v0, v1

    goto :goto_65

    :cond_bd
    const/4 v3, 0x0

    instance-of v4, v1, LV1/m;

    if-eqz v4, :cond_be

    new-instance v1, LX1/d;

    invoke-static {v3}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v4

    const-string v5, "Multiple contacts found for "

    const-string v6, "."

    invoke-static {v5, v0, v6}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v4, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_64

    :cond_be
    instance-of v0, v1, LV1/l;

    if-eqz v0, :cond_bf

    new-instance v0, LX1/d;

    invoke-static {v3}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v4, "Contacts permission is not granted, so JARVIS cannot look up that saved contact."

    invoke-direct {v0, v1, v4}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_65

    :cond_bf
    instance-of v0, v1, LV1/k;

    if-eqz v0, :cond_c0

    new-instance v0, LX1/d;

    invoke-static {v3}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v4, "Phone call permission is not granted."

    invoke-direct {v0, v1, v4}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_65

    :cond_c0
    instance-of v0, v1, LV1/j;

    if-eqz v0, :cond_c1

    new-instance v0, LX1/d;

    invoke-static {v3}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v3, "Could not place phone call."

    invoke-direct {v0, v1, v3}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_65
    iget-object v1, v0, LX1/d;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    invoke-virtual {v0}, LX1/d;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v3, "success"

    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    invoke-virtual {v2, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :cond_c1
    new-instance v0, LX1/b;

    invoke-direct {v0}, LX1/b;-><init>()V

    throw v0

    :sswitch_16
    move-object v3, v1

    const-string v0, "set_volume"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c2

    goto/16 :goto_72

    :cond_c2
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "action"

    const-string v4, ""

    invoke-virtual {v0, v1, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "percentage"

    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_c3

    iget-object v1, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "percentage"

    invoke-virtual {v1, v4, v6}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v1

    invoke-static {v1}, Ld2/f;->b(I)Ljava/lang/Integer;

    move-result-object v9

    :cond_c3
    const-string v1, "set"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_c4

    if-eqz v9, :cond_c4

    invoke-virtual {v3}, Lcom/jarvis/assistant/JarvisApp;->c()LE1/e;

    move-result-object v0

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v1}, LE1/e;->l(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    goto :goto_66

    :cond_c4
    const-string v1, "increase"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_c5

    invoke-virtual {v3}, Lcom/jarvis/assistant/JarvisApp;->c()LE1/e;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LE1/e;->b(Z)Ljava/lang/String;

    move-result-object v0

    goto :goto_66

    :cond_c5
    const/4 v1, 0x1

    const-string v4, "decrease"

    invoke-static {v0, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c6

    invoke-virtual {v3}, Lcom/jarvis/assistant/JarvisApp;->c()LE1/e;

    move-result-object v0

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, LE1/e;->b(Z)Ljava/lang/String;

    move-result-object v0

    goto :goto_66

    :cond_c6
    const-string v0, "Volume unchanged."

    :goto_66
    const-string v3, "success"

    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    invoke-virtual {v2, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :sswitch_17
    const-string v0, "task_completed"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c7

    goto/16 :goto_72

    :cond_c7
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "summary"

    const-string v3, "Task completed."

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->p(Lcom/jarvis/assistant/background/JarvisConversationService;)Z

    move-result v0

    if-nez v0, :cond_cb

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->j(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_c9

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_c8

    goto :goto_67

    :cond_c8
    const/4 v0, 0x0

    goto :goto_68

    :cond_c9
    :goto_67
    const/4 v0, 0x1

    :goto_68
    if-eqz v0, :cond_ca

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object v4, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v4}, Lcom/jarvis/assistant/background/JarvisConversationService;->l(Lcom/jarvis/assistant/background/JarvisConversationService;)J

    move-result-wide v4

    sub-long/2addr v0, v4

    const-wide/16 v4, 0x3a98

    cmp-long v0, v0, v4

    if-gez v0, :cond_cb

    :cond_ca
    const-string v0, "JarvisService"

    const-string v1, "Ignored a duplicate task_completed call after verified task completion"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    const-string v0, "success"

    const/4 v1, 0x1

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "already_completed"

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "message"

    const-string v1, "This task was already completed and verified. Do not repeat the result."

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "system_directive"

    const-string v1, "DUPLICATE COMPLETION: You already gave the final result. Remain silent and wait for the user."

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :cond_cb
    sget-object v0, LB1/t;->f:Ljava/util/List;

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LK2/l;->a0(Ljava/lang/String;)LB1/t;

    move-result-object v0

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v4

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-object v3, v7, LH1/A;->c:Ljava/io/Serializable;

    iput-object v0, v7, LH1/A;->d:Ljava/lang/Object;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/16 v5, 0x18

    iput v5, v7, LH1/A;->g:I

    invoke-static {v1, v4}, Lcom/jarvis/assistant/background/JarvisConversationService;->H(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)LX1/d;

    move-result-object v1

    if-ne v1, v8, :cond_cc

    return-object v8

    :cond_cc
    move-object v4, v2

    move-object v2, v0

    :goto_69
    check-cast v1, LX1/d;

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->U:Z

    if-eqz v0, :cond_ce

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->V:Z

    if-eqz v0, :cond_cd

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->W:Z

    if-nez v0, :cond_ce

    :cond_cd
    const-string v0, "JarvisService"

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v1, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->V:Z

    iget-object v2, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->W:Z

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "Rejected Google Flow completion without verified prompt and submission (prompt="

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", generation="

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    const-string v0, "success"

    const/4 v1, 0x0

    invoke-virtual {v4, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "message"

    const-string v1, "Google Flow task is not verified complete. Confirm the prompt text is visible and a generated or processing video item is visible before reporting completion."

    invoke-virtual {v4, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "system_directive"

    const-string v1, "COMPLETION REJECTED: Do not tell the user the video was submitted. Inspect the current Flow screen. If the prompt is missing, enter it and verify it; if Generate has not started, click the visible Generate button and wait for a processing or generated item. Report a blocker honestly if the screen cannot confirm it."

    invoke-virtual {v4, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_34

    :cond_ce
    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->p(Lcom/jarvis/assistant/background/JarvisConversationService;)Z

    move-result v0

    if-eqz v0, :cond_cf

    iget-boolean v0, v2, LB1/t;->b:Z

    if-eqz v0, :cond_cf

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->G:Z

    if-nez v0, :cond_cf

    const-string v0, "JarvisService"

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Premature task_completed rejected for bulk action goal: \'"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\'"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    const-string v0, "success"

    const/4 v1, 0x0

    invoke-virtual {v4, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "message"

    const-string v1, "Bulk task completion rejected: no end-of-list evidence yet. Continue processing matching visible items, then scroll and re-observe until two consecutive screen signatures show no further list content."

    invoke-virtual {v4, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "system_directive"

    const-string v1, "COMPLETION REJECTED: The request explicitly applies to ALL matching items. Do not claim completion. Inspect the fresh screen, process each visible matching target once, then scroll and observe again. Repeat until the app shows no further content; do not scroll past a visible target before processing it."

    invoke-virtual {v4, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_34

    :cond_cf
    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->p(Lcom/jarvis/assistant/background/JarvisConversationService;)Z

    move-result v0

    if-eqz v0, :cond_d6

    invoke-virtual {v1}, LX1/d;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_d0

    goto/16 :goto_6d

    :cond_d0
    sget-object v0, LB1/n;->a:LB1/n;

    sget-object v2, LB1/d;->c:LB1/d;

    iget-object v1, v1, LX1/d;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v2, v1}, LB1/n;->p(LB1/d;Ljava/lang/String;)V

    const-string v1, "JarvisService"

    const-string v2, "task_completed received: Autonomous task marked COMPLETE."

    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-static {v1, v5, v6}, Lcom/jarvis/assistant/background/JarvisConversationService;->F(Lcom/jarvis/assistant/background/JarvisConversationService;J)V

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 v2, 0x0

    iput-boolean v2, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    sget-object v1, LB1/g;->m:LB1/g;

    invoke-virtual {v0, v1, v9}, LB1/n;->h(LB1/g;Ljava/lang/String;)Z

    move-result v0

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v2, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->J:I

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1, v2}, Lcom/jarvis/assistant/background/JarvisConversationService;->B(Lcom/jarvis/assistant/background/JarvisConversationService;Z)V

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v2, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->H:I

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v9, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->I:LB1/p;

    iput-boolean v2, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->U:Z

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v2, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->V:Z

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v2, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->W:Z

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    const-string v2, ""

    iput-object v2, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->X:Ljava/lang/String;

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->f(Lcom/jarvis/assistant/background/JarvisConversationService;)Lt2/X;

    move-result-object v1

    if-eqz v1, :cond_d1

    invoke-static {v1}, Lt2/v;->e(Lt2/X;)V

    :cond_d1
    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->y(Lcom/jarvis/assistant/background/JarvisConversationService;)V

    const-string v1, "success"

    invoke-virtual {v4, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    if-eqz v0, :cond_d2

    const-string v0, "Task completed and locally verified: "

    invoke-static {v0, v3}, Lt/a;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_6a

    :cond_d2
    const-string v0, "Task completion was rejected because local verification did not pass."

    :goto_6a
    invoke-virtual {v4, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->A:Ljava/lang/String;

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->Z()LJ1/b;

    move-result-object v0

    invoke-virtual {v0}, LJ1/b;->q()Z

    move-result v0

    if-eqz v0, :cond_d3

    const-string v0, "system_directive"

    const-string v1, "SILENT EXECUTION: Do NOT speak or play audio. Task completed silently."

    invoke-virtual {v4, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_34

    :cond_d3
    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    monitor-enter v1

    :try_start_1
    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v1

    if-nez v0, :cond_d4

    const-string v1, "system_directive"

    const-string v2, "TASK RECORDED: You already confirmed completion aloud to the user. Do NOT repeat yourself. Remain completely silent."

    invoke-virtual {v4, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_6b

    :cond_d4
    const-string v1, "system_directive"

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v5, "TASK COMPLETED: Speak ONE short confirmation sentence to the user in your natural voice: \'"

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\'. Do NOT repeat if already spoken."

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :goto_6b
    if-eqz v0, :cond_61

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz v0, :cond_d5

    invoke-virtual {v0}, LM1/c;->d()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_d5

    const/4 v0, 0x1

    goto :goto_6c

    :cond_d5
    const/4 v0, 0x0

    :goto_6c
    if-nez v0, :cond_61

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->A:Ljava/lang/String;

    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->o(Lcom/jarvis/assistant/background/JarvisConversationService;)Landroid/speech/tts/TextToSpeech;

    move-result-object v0

    if-eqz v0, :cond_61

    const-string v1, "task_done"

    const/4 v2, 0x0

    invoke-virtual {v0, v3, v2, v9, v1}, Landroid/speech/tts/TextToSpeech;->speak(Ljava/lang/CharSequence;ILandroid/os/Bundle;Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ld2/f;->b(I)Ljava/lang/Integer;

    goto/16 :goto_34

    :catchall_1
    move-exception v0

    monitor-exit v1

    throw v0

    :cond_d6
    :goto_6d
    sget-object v0, LB1/n;->a:LB1/n;

    sget-object v2, LB1/d;->b:LB1/d;

    iget-object v3, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v3}, Lcom/jarvis/assistant/background/JarvisConversationService;->p(Lcom/jarvis/assistant/background/JarvisConversationService;)Z

    move-result v3

    if-eqz v3, :cond_d7

    iget-object v3, v1, LX1/d;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    goto :goto_6e

    :cond_d7
    const-string v3, "There is no active autonomous task to complete"

    :goto_6e
    invoke-virtual {v0, v2, v3}, LB1/n;->p(LB1/d;Ljava/lang/String;)V

    const-string v0, "success"

    const/4 v2, 0x0

    invoke-virtual {v4, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "message"

    iget-object v2, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v2}, Lcom/jarvis/assistant/background/JarvisConversationService;->p(Lcom/jarvis/assistant/background/JarvisConversationService;)Z

    move-result v2

    if-eqz v2, :cond_d8

    iget-object v1, v1, LX1/d;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    goto :goto_6f

    :cond_d8
    const-string v1, "There is no active autonomous task to complete"

    :goto_6f
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Completion is unverified: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "system_directive"

    const-string v1, "COMPLETION REJECTED: Do not claim the task is done. The app has not verified the requested final state. Re-observe, continue only with a clear safe action, or report the blocker honestly."

    invoke-virtual {v4, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_34

    :sswitch_18
    move-object v3, v1

    const-string v0, "search_and_play_youtube"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d9

    goto/16 :goto_72

    :cond_d9
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "query"

    const-string v4, ""

    invoke-virtual {v0, v1, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->e(Lcom/jarvis/assistant/background/JarvisConversationService;)LL1/h;

    move-result-object v1

    if-eqz v1, :cond_da

    invoke-virtual {v1}, LL1/h;->b()V

    :cond_da
    iget-object v1, v3, Lcom/jarvis/assistant/JarvisApp;->g:LE2/c;

    if-eqz v1, :cond_df

    invoke-virtual {v1}, LE2/c;->z()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_db

    const-string v4, "video"

    invoke-static {v0, v4}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_db

    const-string v4, "song"

    invoke-static {v0, v4}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_db

    const-string v4, "a song"

    invoke-static {v0, v4}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_db

    const-string v4, "songs"

    invoke-static {v0, v4}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_dc

    :cond_db
    const-string v0, "my favorite song"

    :cond_dc
    invoke-virtual {v3}, Lcom/jarvis/assistant/JarvisApp;->b()Lh1/o;

    move-result-object v4

    invoke-virtual {v4, v0}, Lh1/o;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3}, Lcom/jarvis/assistant/JarvisApp;->b()Lh1/o;

    move-result-object v3

    invoke-virtual {v3, v0}, Lh1/o;->p(Ljava/lang/String;)V

    iget-object v3, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v3, v0, v1}, La/a;->P(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)LG1/i;

    move-result-object v1

    const-string v3, "success"

    iget-boolean v4, v1, LG1/i;->a:Z

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v3, "message"

    iget-object v4, v1, LG1/i;->c:Ljava/lang/String;

    if-nez v4, :cond_de

    iget-boolean v1, v1, LG1/i;->a:Z

    if-eqz v1, :cond_dd

    const-string v1, "Playing "

    const-string v4, " on YouTube."

    invoke-static {v1, v0, v4}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    goto :goto_70

    :cond_dd
    const-string v4, "Could not play on YouTube."

    :cond_de
    :goto_70
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :cond_df
    const-string v0, "youTubePreferences"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v9

    :sswitch_19
    const-string v0, "builtin_chrome_search"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e0

    goto :goto_72

    :cond_e0
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "query"

    const-string v3, ""

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, LV1/i;->a:LX1/g;

    iput-object v2, v7, LH1/A;->b:Ljava/lang/Object;

    iput-boolean v12, v7, LH1/A;->e:Z

    const/16 v1, 0x11

    iput v1, v7, LH1/A;->g:I

    invoke-static {v0, v7}, LV1/i;->c(Ljava/lang/String;LH1/A;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_e1

    return-object v8

    :cond_e1
    move v1, v12

    :goto_71
    check-cast v0, Ljava/lang/String;

    const-string v3, "success"

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v4

    const/4 v5, 0x1

    xor-int/2addr v4, v5

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v3, "result"

    invoke-virtual {v2, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_1b

    :sswitch_1a
    const-string v0, "send_whatsapp_message"

    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e2

    :goto_72
    const-string v0, "JarvisService"

    iget-object v1, v7, LH1/A;->i:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Unknown toolCall name: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    const-string v0, "success"

    const/4 v1, 0x0

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "message"

    iget-object v1, v7, LH1/A;->i:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Unknown tool: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :cond_e2
    iget-object v0, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v1, "recipient_name"

    const-string v3, ""

    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v3, "message"

    const-string v4, ""

    invoke-virtual {v1, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "optString(...)"

    invoke-static {v3, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v3, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "app_number"

    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_e3

    iget-object v3, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "app_number"

    const/4 v5, 0x1

    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v3

    invoke-static {v3}, Ld2/f;->b(I)Ljava/lang/Integer;

    move-result-object v9

    goto :goto_73

    :cond_e3
    const/4 v5, 0x1

    :goto_73
    iget-object v3, v7, LH1/A;->k:Lorg/json/JSONObject;

    const-string v4, "confirmed"

    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v3

    iget-object v4, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v4}, Lcom/jarvis/assistant/background/JarvisConversationService;->e(Lcom/jarvis/assistant/background/JarvisConversationService;)LL1/h;

    move-result-object v4

    if-eqz v4, :cond_e4

    invoke-virtual {v4}, LL1/h;->b()V

    :cond_e4
    iget-object v4, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v4, v0, v1, v9, v3}, LK2/l;->A0(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)LK2/d;

    move-result-object v0

    instance-of v1, v0, LV1/J;

    if-eqz v1, :cond_e5

    const-string v1, "success"

    const/4 v3, 0x1

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "sent"

    const/4 v3, 0x0

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    check-cast v0, LV1/J;

    invoke-virtual {v0}, LV1/J;->u0()Ljava/lang/String;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Opened WhatsApp for "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " and queued the send action. Sending is not yet verified. Inspect the current chat; only report it sent if the outgoing message is visible, not while it remains a draft."

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :cond_e5
    instance-of v1, v0, LV1/I;

    if-eqz v1, :cond_e6

    const-string v1, "success"

    const/4 v3, 0x0

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "requires_confirmation"

    const/4 v3, 0x1

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    check-cast v0, LV1/I;

    invoke-virtual {v0}, LV1/I;->u0()Ljava/lang/String;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Please confirm sending the WhatsApp message to "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "."

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :cond_e6
    instance-of v1, v0, LV1/G;

    if-eqz v1, :cond_e7

    const-string v0, "success"

    const/4 v1, 0x0

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "message"

    const-string v3, "Multiple WhatsApp apps found. Please specify WhatsApp 1 or 2."

    invoke-virtual {v2, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_74

    :cond_e7
    const/4 v1, 0x0

    instance-of v3, v0, LV1/D;

    if-eqz v3, :cond_e8

    const-string v3, "success"

    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    check-cast v0, LV1/D;

    invoke-virtual {v0}, LV1/D;->u0()Ljava/lang/String;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Could not find contact "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "."

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_74

    :cond_e8
    instance-of v1, v0, LV1/H;

    if-eqz v1, :cond_e9

    const-string v1, "success"

    const/4 v3, 0x0

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    check-cast v0, LV1/H;

    invoke-virtual {v0}, LV1/H;->u0()Ljava/lang/String;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Multiple contacts found for "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "."

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_74

    :cond_e9
    instance-of v1, v0, LV1/F;

    if-eqz v1, :cond_ea

    const-string v0, "success"

    const/4 v1, 0x0

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "message"

    const-string v3, "Contacts permission not granted."

    invoke-virtual {v2, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_74

    :cond_ea
    const/4 v1, 0x0

    instance-of v3, v0, LV1/E;

    if-eqz v3, :cond_f9

    const-string v3, "success"

    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "message"

    check-cast v0, LV1/E;

    invoke-virtual {v0}, LV1/E;->u0()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_eb
    :goto_74
    if-eqz v12, :cond_f7

    iget-object v0, v7, LH1/A;->i:Ljava/lang/String;

    const-string v1, "task_completed"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f7

    const-string v0, "success"

    const/4 v1, 0x1

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    sget-object v1, LB1/n;->a:LB1/n;

    iget-object v3, v7, LH1/A;->i:Ljava/lang/String;

    const-string v4, "message"

    const-string v5, "Tool action completed"

    invoke-virtual {v2, v4, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "optString(...)"

    invoke-static {v5, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v5, "verified"

    const/4 v6, 0x0

    invoke-virtual {v2, v5, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v5

    invoke-virtual {v1, v3, v4, v5}, LB1/n;->q(Ljava/lang/String;Ljava/lang/String;Z)V

    if-nez v0, :cond_ec

    const-string v3, "message"

    const-string v4, "Tool action failed"

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "optString(...)"

    invoke-static {v4, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "requires_confirmation"

    invoke-virtual {v2, v4, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {v1, v3, v4}, LB1/n;->g(Ljava/lang/String;Z)V

    :cond_ec
    sget-object v3, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {}, LU0/e;->s()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_ed

    const-string v4, " [SYSTEM OTP DETECTED: \'"

    const-string v5, "\']"

    invoke-static {v4, v3, v5}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_75

    :cond_ed
    const-string v3, ""

    :goto_75
    sget-object v4, LB1/t;->f:Ljava/util/List;

    iget-object v4, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v4}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, LK2/l;->a0(Ljava/lang/String;)LB1/t;

    move-result-object v4

    iget-boolean v5, v4, LB1/t;->b:Z

    if-eqz v5, :cond_ee

    invoke-virtual {v4}, LB1/t;->a()Ljava/util/List;

    move-result-object v20

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v25, 0x3f

    invoke-static/range {v20 .. v25}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v4

    const-string v5, " [PERSISTENT BULK ACTION MODE: Goal involves \'"

    const-string v6, "\'. Process ALL matching items by scrolling down iteratively! Do NOT declare completion after only one screen.]"

    invoke-static {v5, v4, v6}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    goto :goto_76

    :cond_ee
    const-string v4, ""

    :goto_76
    const-string v5, "step_number"

    iget-object v6, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v6}, Lcom/jarvis/assistant/background/JarvisConversationService;->g(Lcom/jarvis/assistant/background/JarvisConversationService;)I

    move-result v6

    invoke-virtual {v2, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v5, "autonomous_goal"

    iget-object v6, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v6}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz v0, :cond_ef

    const/4 v6, 0x0

    iput v6, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->f0:I

    goto :goto_77

    :cond_ef
    iget v5, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->f0:I

    iget-object v6, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 v8, 0x1

    add-int/lit8 v9, v5, 0x1

    iput v9, v6, Lcom/jarvis/assistant/background/JarvisConversationService;->f0:I

    invoke-static {v5}, Ld2/f;->b(I)Ljava/lang/Integer;

    :goto_77
    iget-object v5, v7, LH1/A;->i:Ljava/lang/String;

    iget-object v6, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v8, v7, LH1/A;->k:Lorg/json/JSONObject;

    invoke-static {v6, v8}, Lcom/jarvis/assistant/background/JarvisConversationService;->v(Lcom/jarvis/assistant/background/JarvisConversationService;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v6

    const-string v8, ":"

    invoke-static {v5, v8, v6}, Lt/a;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iget-object v6, v7, LH1/A;->i:Ljava/lang/String;

    const-string v8, "scroll_screen"

    invoke-static {v6, v8}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_f0

    iget-object v6, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v6}, Lcom/jarvis/assistant/background/JarvisConversationService;->k(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_f0

    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget v6, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->i0:I

    const/4 v8, 0x1

    add-int/2addr v8, v6

    iput v8, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->i0:I

    invoke-static {v6}, Ld2/f;->b(I)Ljava/lang/Integer;

    goto :goto_78

    :cond_f0
    iget-object v6, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v6, v5}, Lcom/jarvis/assistant/background/JarvisConversationService;->E(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)V

    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 v6, 0x1

    iput v6, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->i0:I

    :goto_78
    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget v5, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->f0:I

    iget-object v6, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v6}, Lcom/jarvis/assistant/background/JarvisConversationService;->n(Lcom/jarvis/assistant/background/JarvisConversationService;)I

    move-result v6

    if-ge v5, v6, :cond_f3

    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget v6, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->i0:I

    const/4 v8, 0x3

    if-lt v6, v8, :cond_f1

    invoke-static {v5}, Lcom/jarvis/assistant/background/JarvisConversationService;->t(Lcom/jarvis/assistant/background/JarvisConversationService;)Z

    move-result v5

    if-eqz v5, :cond_f3

    :cond_f1
    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v5}, Lcom/jarvis/assistant/background/JarvisConversationService;->g(Lcom/jarvis/assistant/background/JarvisConversationService;)I

    move-result v5

    iget-object v6, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v6}, Lcom/jarvis/assistant/background/JarvisConversationService;->a0()Z

    move-result v8

    if-eqz v8, :cond_f2

    const/16 v6, 0x190

    goto :goto_79

    :cond_f2
    iget v6, v6, Lcom/jarvis/assistant/background/JarvisConversationService;->Z:I

    :goto_79
    if-lt v5, v6, :cond_f4

    :cond_f3
    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v5}, Lcom/jarvis/assistant/background/JarvisConversationService;->x(Lcom/jarvis/assistant/background/JarvisConversationService;)V

    :cond_f4
    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v5, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->e0:Z

    if-eqz v5, :cond_f5

    sget-object v0, LB1/g;->n:LB1/g;

    const-string v3, "Autonomous safety limit reached after repeated failures or actions."

    invoke-virtual {v1, v0, v3}, LB1/n;->h(LB1/g;Ljava/lang/String;)Z

    const-string v0, "autonomous_status"

    const-string v1, "STOPPED"

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "system_directive"

    const-string v1, "HARD STOP: you are repeating actions or failing repeatedly. Do NOT call any more tools. Tell the user honestly, in one or two short sentences, what you actually completed and what went wrong (do NOT claim success), then wait for their next instruction."

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto/16 :goto_7a

    :cond_f5
    if-eqz v0, :cond_f6

    const-string v0, "autonomous_status"

    const-string v1, "EXECUTED"

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "system_directive"

    iget-object v1, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->g(Lcom/jarvis/assistant/background/JarvisConversationService;)I

    move-result v1

    iget-object v5, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v5}, Lcom/jarvis/assistant/background/JarvisConversationService;->h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v8, "AUTONOMOUS STEP "

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " EXECUTED. OVERARCHING GOAL: \'"

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\'"

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ". MANDATE: Inspect the screen. If the OVERARCHING GOAL is not yet 100% finished on screen, you MUST IMMEDIATELY take the next concrete action (click, type, scroll, wait for install/open). NEVER ABANDON THE TASK MID-WAY! NEVER call task_completed until the ultimate goal is fully achieved on screen!"

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_7a

    :cond_f6
    const-string v0, "autonomous_status"

    const-string v1, "FAILED"

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "message"

    const-string v1, "Action failed"

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "system_directive"

    iget-object v4, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v4}, Lcom/jarvis/assistant/background/JarvisConversationService;->g(Lcom/jarvis/assistant/background/JarvisConversationService;)I

    move-result v4

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "CRITICAL WARNING: STEP "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, " FAILED ("

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ". You MUST NOT claim the action succeeded, do NOT say you completed it, and do NOT call task_completed! Either retry the action, tap the field to focus it first, or truthfully inform the user."

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_f7
    :goto_7a
    iget-object v0, v7, LH1/A;->h:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz v0, :cond_f8

    iget-object v1, v7, LH1/A;->j:Ljava/lang/String;

    iget-object v3, v7, LH1/A;->i:Ljava/lang/String;

    invoke-virtual {v0, v1, v3, v2}, LM1/c;->h(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    :cond_f8
    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :cond_f9
    new-instance v0, LX1/b;

    invoke-direct {v0}, LX1/b;-><init>()V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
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

    :sswitch_data_0
    .sparse-switch
        -0x75d90dcf -> :sswitch_1a
        -0x69c0c80f -> :sswitch_19
        -0x641c2fc9 -> :sswitch_18
        -0x43d53bef -> :sswitch_17
        -0x40df2a69 -> :sswitch_16
        -0x3a83f8c1 -> :sswitch_15
        -0x3635679d -> :sswitch_14
        -0x31def074 -> :sswitch_13
        -0x1e0f6554 -> :sswitch_12
        -0x1c0285a5 -> :sswitch_11
        -0x12116309 -> :sswitch_10
        -0x4ac0b15 -> :sswitch_f
        -0x40231cc -> :sswitch_e
        0x72c2323 -> :sswitch_d
        0x1bd04b68 -> :sswitch_c
        0x1ef4e312 -> :sswitch_b
        0x2372061e -> :sswitch_a
        0x46c599e3 -> :sswitch_3
        0x65ffc3a6 -> :sswitch_2
        0x7452944e -> :sswitch_1
        0x74780cfd -> :sswitch_0
    .end sparse-switch

    :sswitch_data_1
    .sparse-switch
        0x32af97 -> :sswitch_9
        0x68f7bbb -> :sswitch_8
        0x1eafdd4a -> :sswitch_7
        0x4911600e -> :sswitch_6
        0x63b8b539 -> :sswitch_5
        0x7fff26e3 -> :sswitch_4
    .end sparse-switch
.end method
