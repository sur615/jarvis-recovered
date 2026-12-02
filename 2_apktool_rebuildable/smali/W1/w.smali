.class public final LW1/w;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Lkotlin/jvm/internal/t;

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:LW1/A;


# direct methods
.method public constructor <init>(LW1/A;Lb2/d;Ljava/lang/String;)V
    .locals 0

    iput-object p3, p0, LW1/w;->h:Ljava/lang/String;

    iput-object p1, p0, LW1/w;->i:LW1/A;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 3

    new-instance v0, LW1/w;

    iget-object v1, p0, LW1/w;->h:Ljava/lang/String;

    iget-object v2, p0, LW1/w;->i:LW1/A;

    invoke-direct {v0, v2, p2, v1}, LW1/w;-><init>(LW1/A;Lb2/d;Ljava/lang/String;)V

    iput-object p1, v0, LW1/w;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LW1/w;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LW1/w;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LW1/w;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 33

    move-object/from16 v6, p0

    const/4 v7, 0x7

    const/4 v8, 0x1

    sget-object v9, Lc2/a;->b:Lc2/a;

    iget v1, v6, LW1/w;->f:I

    const-string v2, "input"

    const-string v10, "compile(...)"

    const-string v12, "Verify playback"

    const-string v13, "Select one unique match"

    const-string v14, "Search for the requested track"

    packed-switch v1, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    iget-object v0, v6, LW1/w;->d:Ljava/lang/Object;

    check-cast v0, LW1/e;

    iget-object v1, v6, LW1/w;->c:Ljava/lang/Object;

    check-cast v1, LW1/f;

    iget-object v2, v6, LW1/w;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v6, LW1/w;->g:Ljava/lang/Object;

    check-cast v3, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v14, v0

    const/4 v15, 0x2

    move-object/from16 v0, p1

    goto/16 :goto_18

    :pswitch_1
    iget-object v0, v6, LW1/w;->c:Ljava/lang/Object;

    check-cast v0, LW1/f;

    iget-object v1, v6, LW1/w;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, v6, LW1/w;->g:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v7, v0

    move-object v8, v1

    move-object v11, v2

    const/4 v15, 0x2

    move-object/from16 v1, p1

    goto/16 :goto_17

    :pswitch_2
    iget-object v0, v6, LW1/w;->e:Lkotlin/jvm/internal/t;

    iget-object v1, v6, LW1/w;->d:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/internal/t;

    iget-object v2, v6, LW1/w;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v6, LW1/w;->b:Ljava/lang/Object;

    check-cast v3, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iget-object v4, v6, LW1/w;->g:Ljava/lang/Object;

    check-cast v4, Lt2/t;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v4, p1

    const/4 v15, 0x2

    goto/16 :goto_14

    :pswitch_3
    iget-object v0, v6, LW1/w;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, v6, LW1/w;->b:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iget-object v2, v6, LW1/w;->g:Ljava/lang/Object;

    check-cast v2, Lt2/t;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v3, v1

    move-object v11, v2

    const/4 v15, 0x2

    move-object v2, v0

    move-object/from16 v0, p1

    goto/16 :goto_13

    :pswitch_4
    iget-object v0, v6, LW1/w;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, v6, LW1/w;->b:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iget-object v2, v6, LW1/w;->g:Ljava/lang/Object;

    check-cast v2, Lt2/t;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v3, p1

    :cond_0
    move-object v7, v0

    move-object v8, v1

    move-object v11, v2

    goto/16 :goto_12

    :pswitch_5
    iget-object v0, v6, LW1/w;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, v6, LW1/w;->b:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iget-object v2, v6, LW1/w;->g:Ljava/lang/Object;

    check-cast v2, Lt2/t;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    const/4 v5, 0x2

    goto/16 :goto_c

    :pswitch_6
    iget-object v0, v6, LW1/w;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, v6, LW1/w;->b:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iget-object v2, v6, LW1/w;->g:Ljava/lang/Object;

    check-cast v2, Lt2/t;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v3, v2

    move-object/from16 v2, p1

    goto/16 :goto_b

    :pswitch_7
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object v1, v6, LW1/w;->g:Ljava/lang/Object;

    check-cast v1, Lt2/t;

    sget-object v3, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    sget-object v3, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-nez v3, :cond_1

    new-instance v0, LW1/e;

    sget-object v21, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v17, 0x0

    const-string v18, "Accessibility Service is not running."

    const/16 v22, 0xc

    move-object/from16 v16, v0

    invoke-direct/range {v16 .. v22}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_1
    invoke-virtual {v3}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v4

    if-eqz v4, :cond_3a

    invoke-virtual {v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v16

    if-eqz v16, :cond_3a

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v15

    if-eqz v15, :cond_3a

    const-string v11, "spotify"

    invoke-static {v15, v11, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v11

    if-ne v11, v8, :cond_3a

    iget-object v11, v6, LW1/w;->h:Ljava/lang/String;

    const-string v15, "(?i)\\b(jarvis|spotify|please|find|search|look for|play|song|track|music|playlist|bajao|chalao|karo|kar do|do|dhundo|dhoondho|dhoondh|talaash|gaana|gana|meri|mera|par|mein|ko|the|a|an|on|in|my)\\b"

    invoke-static {v15}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v15

    invoke-static {v10, v15}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v2, v11}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v15, v11}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v2

    const-string v11, " "

    invoke-virtual {v2, v11}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v15, "replaceAll(...)"

    invoke-static {v15, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v18, "\\s+"

    invoke-static/range {v18 .. v18}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v5

    invoke-static {v10, v5}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v5, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v2

    invoke-virtual {v2, v11}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v15, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-array v5, v7, [C

    fill-array-data v5, :array_0

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v11

    sub-int/2addr v11, v8

    const/4 v15, 0x0

    const/16 v18, 0x0

    :goto_0
    if-gt v15, v11, :cond_9

    if-nez v18, :cond_2

    move v0, v15

    goto :goto_1

    :cond_2
    move v0, v11

    :goto_1
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/4 v8, 0x0

    :goto_2
    if-ge v8, v7, :cond_4

    aget-char v7, v5, v8

    if-ne v0, v7, :cond_3

    const/4 v7, 0x1

    goto :goto_3

    :cond_3
    const/4 v7, 0x1

    add-int/2addr v8, v7

    const/4 v7, 0x7

    goto :goto_2

    :cond_4
    const/4 v7, 0x1

    const/4 v8, -0x1

    :goto_3
    if-ltz v8, :cond_5

    move v0, v7

    goto :goto_4

    :cond_5
    const/4 v0, 0x0

    :goto_4
    if-nez v18, :cond_7

    if-nez v0, :cond_6

    move v8, v7

    move/from16 v18, v8

    :goto_5
    const/4 v7, 0x7

    goto :goto_0

    :cond_6
    add-int/2addr v15, v7

    :goto_6
    move v8, v7

    goto :goto_5

    :cond_7
    if-nez v0, :cond_8

    goto :goto_7

    :cond_8
    const/4 v0, -0x1

    add-int/2addr v11, v0

    goto :goto_6

    :cond_9
    move v7, v8

    :goto_7
    add-int/2addr v11, v7

    invoke-virtual {v2, v15, v11}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v5, 0x2

    if-ge v2, v5, :cond_a

    new-instance v0, LW1/e;

    sget-object v28, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v24, 0x0

    const-string v25, "Could not identify a song title in the request."

    const/16 v29, 0xc

    move-object/from16 v23, v0

    invoke-direct/range {v23 .. v29}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_a
    sget-object v2, LB1/n;->a:LB1/n;

    iget-object v5, v6, LW1/w;->h:Ljava/lang/String;

    const-string v7, "spotify-smart-search"

    invoke-virtual {v2, v5, v7}, LB1/n;->b(Ljava/lang/String;Ljava/lang/String;)LB1/e;

    const-string v5, "Understand goal"

    const-string v7, "Open Spotify"

    filled-new-array {v5, v7, v14, v13, v12}, [Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    invoke-virtual {v2, v5}, LB1/n;->r(Ljava/util/List;)V

    const-string v5, "Spotify is confirmed in the foreground"

    const/4 v8, 0x1

    invoke-virtual {v2, v7, v5, v8}, LB1/n;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    sget-object v5, LB1/g;->d:LB1/g;

    invoke-virtual {v2, v5}, LB1/n;->x(LB1/g;)V

    iget-object v2, v6, LW1/w;->i:LW1/A;

    iget-object v2, v2, LW1/A;->a:LU0/e;

    invoke-virtual {v2, v4}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_b

    goto :goto_8

    :cond_b
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_c
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_d

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LW1/f;

    iget-boolean v7, v7, LW1/f;->j:Z

    if-eqz v7, :cond_c

    const/4 v5, 0x2

    move-object/from16 v32, v2

    move-object v2, v1

    move-object v1, v3

    move-object/from16 v3, v32

    goto/16 :goto_d

    :cond_d
    :goto_8
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_9
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_10

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v11, v8

    check-cast v11, LW1/f;

    iget-boolean v15, v11, LW1/f;->g:Z

    if-eqz v15, :cond_f

    iget-boolean v15, v11, LW1/f;->j:Z

    if-nez v15, :cond_f

    invoke-virtual {v11}, LW1/f;->f()Ljava/lang/String;

    move-result-object v11

    const-string v15, "search"

    move-object/from16 p1, v7

    const/4 v7, 0x1

    invoke-static {v11, v15, v7}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v11

    if-eqz v11, :cond_e

    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_e
    :goto_a
    move-object/from16 v7, p1

    goto :goto_9

    :cond_f
    move-object/from16 p1, v7

    const/4 v7, 0x1

    goto :goto_a

    :cond_10
    const/4 v7, 0x1

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v8

    if-eq v8, v7, :cond_11

    sget-object v0, LB1/n;->a:LB1/n;

    const-string v1, "resolve Spotify Search"

    const-string v3, "Search control is ambiguous or unavailable"

    const/4 v5, 0x0

    invoke-virtual {v0, v1, v3, v5}, LB1/n;->o(Ljava/lang/String;Ljava/lang/String;Z)V

    new-instance v0, LW1/e;

    iget-object v1, v6, LW1/w;->i:LW1/A;

    iget-object v1, v1, LW1/A;->a:LU0/e;

    invoke-static {v4, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v10

    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v9, "Spotify Search is not uniquely visible; stopped without guessing."

    const/4 v11, 0x0

    const/4 v8, 0x0

    const/16 v13, 0x8

    move-object v7, v0

    invoke-direct/range {v7 .. v13}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_11
    iget-object v2, v6, LW1/w;->i:LW1/A;

    invoke-static {v5}, LY1/i;->x0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LW1/f;

    invoke-virtual {v4}, LW1/f;->f()Ljava/lang/String;

    move-result-object v4

    iget-object v5, v6, LW1/w;->h:Ljava/lang/String;

    iput-object v1, v6, LW1/w;->g:Ljava/lang/Object;

    iput-object v3, v6, LW1/w;->b:Ljava/lang/Object;

    iput-object v0, v6, LW1/w;->c:Ljava/lang/Object;

    const/4 v7, 0x1

    iput v7, v6, LW1/w;->f:I

    invoke-static {v2, v4, v5, v6}, LW1/A;->r(LW1/A;Ljava/lang/String;Ljava/lang/String;LW1/w;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v9, :cond_12

    return-object v9

    :cond_12
    move-object/from16 v32, v3

    move-object v3, v1

    move-object/from16 v1, v32

    :goto_b
    check-cast v2, LW1/e;

    iget-boolean v4, v2, LW1/e;->a:Z

    if-nez v4, :cond_13

    return-object v2

    :cond_13
    iput-object v3, v6, LW1/w;->g:Ljava/lang/Object;

    iput-object v1, v6, LW1/w;->b:Ljava/lang/Object;

    iput-object v0, v6, LW1/w;->c:Ljava/lang/Object;

    const/4 v5, 0x2

    iput v5, v6, LW1/w;->f:I

    const-wide/16 v7, 0x1f4

    invoke-static {v7, v8, v6}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v9, :cond_14

    return-object v9

    :cond_14
    move-object v2, v3

    :goto_c
    iget-object v3, v6, LW1/w;->i:LW1/A;

    iget-object v3, v3, LW1/A;->a:LU0/e;

    invoke-virtual {v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v4

    invoke-virtual {v3, v4}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v3

    :goto_d
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_e
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_17

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v11, v8

    check-cast v11, LW1/f;

    iget-boolean v15, v11, LW1/f;->j:Z

    if-nez v15, :cond_16

    iget-object v11, v11, LW1/f;->d:Ljava/lang/String;

    const-string v15, "EditText"

    const/4 v5, 0x1

    invoke-static {v11, v15, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v11

    if-eqz v11, :cond_15

    goto :goto_10

    :cond_15
    :goto_f
    const/4 v5, 0x2

    goto :goto_e

    :cond_16
    const/4 v5, 0x1

    :goto_10
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_f

    :cond_17
    const/4 v5, 0x1

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v7

    if-eq v7, v5, :cond_18

    sget-object v0, LB1/n;->a:LB1/n;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v2

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Expected one editable search field; found "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v4, "resolve Spotify search field"

    const/4 v5, 0x0

    invoke-virtual {v0, v4, v2, v5}, LB1/n;->o(Ljava/lang/String;Ljava/lang/String;Z)V

    new-instance v0, LW1/e;

    iget-object v2, v6, LW1/w;->i:LW1/A;

    iget-object v2, v2, LW1/A;->a:LU0/e;

    invoke-virtual {v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v1

    invoke-static {v1, v3}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v10

    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v9, "Spotify search field is ambiguous; no text was entered."

    const/4 v11, 0x0

    const/4 v8, 0x0

    const/16 v13, 0x8

    move-object v7, v0

    invoke-direct/range {v7 .. v13}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_18
    sget-object v3, LB1/n;->a:LB1/n;

    sget-object v5, LB1/g;->f:LB1/g;

    invoke-virtual {v3, v5}, LB1/n;->x(LB1/g;)V

    iget-object v3, v6, LW1/w;->i:LW1/A;

    invoke-static {v4}, LY1/i;->x0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LW1/f;

    invoke-virtual {v4}, LW1/f;->f()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_19

    move-object/from16 v25, v4

    goto :goto_11

    :cond_19
    const/16 v25, 0x0

    :goto_11
    iput-object v2, v6, LW1/w;->g:Ljava/lang/Object;

    iput-object v1, v6, LW1/w;->b:Ljava/lang/Object;

    iput-object v0, v6, LW1/w;->c:Ljava/lang/Object;

    const/4 v4, 0x3

    iput v4, v6, LW1/w;->f:I

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lt2/C;->b:LA2/d;

    new-instance v5, LW1/q;

    const/16 v30, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x1

    move-object/from16 v23, v5

    move-object/from16 v24, v3

    move-object/from16 v29, v0

    invoke-direct/range {v23 .. v30}, LW1/q;-><init>(LW1/A;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;Lb2/d;)V

    invoke-static {v4, v5, v6}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_0

    return-object v9

    :goto_12
    check-cast v3, LW1/e;

    iget-boolean v0, v3, LW1/e;->a:Z

    if-nez v0, :cond_1a

    return-object v3

    :cond_1a
    invoke-virtual {v8}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    iget-object v1, v6, LW1/w;->i:LW1/A;

    iget-object v1, v1, LW1/A;->a:LU0/e;

    invoke-virtual {v1, v0}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v8, v1}, LW1/A;->u(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Ljava/lang/String;)V

    sget-object v1, LB1/n;->a:LB1/n;

    const-string v2, "search Spotify: "

    invoke-static {v2, v7}, Lt/a;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iget-object v3, v3, LW1/e;->e:Ljava/lang/Boolean;

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const-string v4, "Search text entered and read back"

    invoke-virtual {v1, v2, v4, v3}, LB1/n;->o(Ljava/lang/String;Ljava/lang/String;Z)V

    iget-object v1, v6, LW1/w;->i:LW1/A;

    invoke-static {v0}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v2

    iput-object v11, v6, LW1/w;->g:Ljava/lang/Object;

    iput-object v8, v6, LW1/w;->b:Ljava/lang/Object;

    iput-object v7, v6, LW1/w;->c:Ljava/lang/Object;

    const/4 v0, 0x4

    iput v0, v6, LW1/w;->f:I

    const-string v3, "spotify"

    const-wide/16 v4, 0x1f40

    move-object v0, v1

    move-object v1, v2

    move-object v2, v3

    move-wide v3, v4

    const/4 v15, 0x2

    move-object/from16 v5, p0

    invoke-virtual/range {v0 .. v5}, LW1/A;->w(LB1/p;Ljava/lang/String;JLd2/h;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_1b

    return-object v9

    :cond_1b
    move-object v2, v7

    move-object v3, v8

    :goto_13
    check-cast v0, LW1/g;

    iget-boolean v1, v0, LW1/g;->a:Z

    if-nez v1, :cond_1c

    new-instance v1, LW1/e;

    iget-object v2, v6, LW1/w;->i:LW1/A;

    iget-object v2, v2, LW1/A;->a:LU0/e;

    iget-object v2, v0, LW1/g;->c:Ljava/util/List;

    iget-object v0, v0, LW1/g;->b:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-static {v0, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v26

    sget-object v28, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v25, "Spotify search results did not become stable before the wait limit."

    const/16 v27, 0x0

    const/16 v24, 0x0

    const/16 v29, 0x8

    move-object/from16 v23, v1

    invoke-direct/range {v23 .. v29}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v1

    :cond_1c
    new-instance v1, Lkotlin/jvm/internal/t;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lkotlin/jvm/internal/t;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v29, Lkotlin/jvm/internal/t;

    invoke-direct/range {v29 .. v29}, Ljava/lang/Object;-><init>()V

    new-instance v30, Lkotlin/jvm/internal/s;

    invoke-direct/range {v30 .. v30}, Ljava/lang/Object;-><init>()V

    sget-object v4, LB1/n;->a:LB1/n;

    new-instance v5, LW1/v;

    iget-object v7, v6, LW1/w;->i:LW1/A;

    const/16 v31, 0x0

    move-object/from16 v23, v5

    move-object/from16 v24, v0

    move-object/from16 v25, v3

    move-object/from16 v26, v7

    move-object/from16 v27, v2

    move-object/from16 v28, v1

    invoke-direct/range {v23 .. v31}, LW1/v;-><init>(Lkotlin/jvm/internal/t;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;LW1/A;Ljava/lang/String;Lkotlin/jvm/internal/t;Lkotlin/jvm/internal/t;Lkotlin/jvm/internal/s;Lb2/d;)V

    iput-object v11, v6, LW1/w;->g:Ljava/lang/Object;

    iput-object v3, v6, LW1/w;->b:Ljava/lang/Object;

    iput-object v2, v6, LW1/w;->c:Ljava/lang/Object;

    iput-object v1, v6, LW1/w;->d:Ljava/lang/Object;

    iput-object v0, v6, LW1/w;->e:Lkotlin/jvm/internal/t;

    const/4 v7, 0x5

    iput v7, v6, LW1/w;->f:I

    const/4 v7, 0x7

    invoke-virtual {v4, v7, v5, v6}, LB1/n;->w(ILk2/q;Ld2/c;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v9, :cond_1d

    return-object v9

    :cond_1d
    :goto_14
    check-cast v4, LB1/f;

    iget-object v0, v0, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    if-eqz v0, :cond_1e

    return-object v0

    :cond_1e
    iget-object v0, v1, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    check-cast v0, LW1/f;

    if-nez v0, :cond_20

    iget-object v0, v6, LW1/w;->i:LW1/A;

    sget-object v1, LB1/n;->a:LB1/n;

    sget-object v2, LB1/d;->d:LB1/d;

    const-string v5, "No unique Spotify title match was found after bounded scrolling"

    invoke-virtual {v1, v2, v5}, LB1/n;->p(LB1/d;Ljava/lang/String;)V

    iget-boolean v2, v4, LB1/f;->b:Z

    if-eqz v2, :cond_1f

    const-string v2, "Spotify search reached its bounded scroll limit without a unique match."

    :goto_15
    const/4 v4, 0x1

    goto :goto_16

    :cond_1f
    const-string v2, "No unique Spotify match was found in the observed search results."

    goto :goto_15

    :goto_16
    invoke-virtual {v1, v2, v4}, LB1/n;->g(Ljava/lang/String;Z)V

    new-instance v1, LW1/e;

    iget-object v0, v0, LW1/A;->a:LU0/e;

    invoke-virtual {v3}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v2

    invoke-virtual {v0, v2}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v3}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v2

    invoke-static {v2, v0}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v10

    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v9, "Could not find a unique matching Spotify result after searching and scrolling."

    const/4 v11, 0x0

    const/4 v8, 0x0

    const/16 v13, 0x8

    move-object v7, v1

    invoke-direct/range {v7 .. v13}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v1

    :cond_20
    sget-object v1, LB1/n;->a:LB1/n;

    const-string v4, "Searched \'"

    const-string v5, "\' and found one unique title match"

    invoke-static {v4, v2, v5}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x1

    invoke-virtual {v1, v14, v4, v5}, LB1/n;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    sget-object v4, LB1/g;->e:LB1/g;

    invoke-virtual {v1, v4}, LB1/n;->x(LB1/g;)V

    iget-object v1, v6, LW1/w;->i:LW1/A;

    invoke-virtual {v0}, LW1/f;->f()Ljava/lang/String;

    move-result-object v4

    iget-object v5, v6, LW1/w;->h:Ljava/lang/String;

    iput-object v3, v6, LW1/w;->g:Ljava/lang/Object;

    iput-object v2, v6, LW1/w;->b:Ljava/lang/Object;

    iput-object v0, v6, LW1/w;->c:Ljava/lang/Object;

    const/4 v7, 0x0

    iput-object v7, v6, LW1/w;->d:Ljava/lang/Object;

    iput-object v7, v6, LW1/w;->e:Lkotlin/jvm/internal/t;

    const/4 v7, 0x6

    iput v7, v6, LW1/w;->f:I

    invoke-static {v1, v4, v5, v6}, LW1/A;->r(LW1/A;Ljava/lang/String;Ljava/lang/String;LW1/w;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v9, :cond_21

    return-object v9

    :cond_21
    move-object v7, v0

    move-object v8, v2

    move-object v11, v3

    :goto_17
    move-object v14, v1

    check-cast v14, LW1/e;

    iget-boolean v0, v14, LW1/e;->a:Z

    if-nez v0, :cond_22

    return-object v14

    :cond_22
    iget-object v0, v6, LW1/w;->i:LW1/A;

    invoke-virtual {v11}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v1

    invoke-static {v1}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v1

    iput-object v11, v6, LW1/w;->g:Ljava/lang/Object;

    iput-object v8, v6, LW1/w;->b:Ljava/lang/Object;

    iput-object v7, v6, LW1/w;->c:Ljava/lang/Object;

    iput-object v14, v6, LW1/w;->d:Ljava/lang/Object;

    const/4 v2, 0x7

    iput v2, v6, LW1/w;->f:I

    const-string v2, "spotify"

    const-wide/16 v3, 0x1f40

    move-object/from16 v5, p0

    invoke-virtual/range {v0 .. v5}, LW1/A;->w(LB1/p;Ljava/lang/String;JLd2/h;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_23

    return-object v9

    :cond_23
    move-object v1, v7

    move-object v2, v8

    move-object v3, v11

    :goto_18
    check-cast v0, LW1/g;

    iget-object v4, v0, LW1/g;->b:Landroid/view/accessibility/AccessibilityNodeInfo;

    if-nez v4, :cond_24

    invoke-virtual {v3}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v4

    :cond_24
    iget-object v0, v0, LW1/g;->c:Ljava/util/List;

    iget-object v3, v6, LW1/w;->i:LW1/A;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_25

    iget-object v0, v3, LW1/A;->a:LU0/e;

    invoke-virtual {v0, v4}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v0

    :cond_25
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v5, "ROOT"

    const-string v7, "toLowerCase(...)"

    invoke-static {v3, v5, v2, v3, v7}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "[^\\p{L}\\p{N}]+"

    invoke-static {v3}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v3

    invoke-static {v10, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v8, 0x0

    invoke-static {v8}, Ls2/j;->Y0(I)V

    invoke-virtual {v3, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/regex/Matcher;->find()Z

    move-result v8

    if-nez v8, :cond_26

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    goto :goto_19

    :cond_26
    new-instance v8, Ljava/util/ArrayList;

    const/16 v9, 0xa

    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v9, 0x0

    :cond_27
    invoke-static {v3, v2, v9, v8}, LC1/a;->h(Ljava/util/regex/Matcher;Ljava/lang/String;ILjava/util/ArrayList;)I

    move-result v9

    invoke-virtual {v3}, Ljava/util/regex/Matcher;->find()Z

    move-result v10

    if-nez v10, :cond_27

    invoke-static {v2, v9, v8}, LC1/a;->A(Ljava/lang/String;ILjava/util/ArrayList;)V

    move-object v2, v8

    :goto_19
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_28
    :goto_1a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_29

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-lt v9, v15, :cond_28

    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1a

    :cond_29
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2a

    const/4 v2, 0x0

    const/4 v15, 0x1

    goto :goto_1d

    :cond_2a
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_2f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LW1/f;

    iget-boolean v9, v8, LW1/f;->j:Z

    if-nez v9, :cond_2e

    invoke-virtual {v8}, LW1/f;->d()Z

    move-result v9

    if-eqz v9, :cond_2e

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_2c

    :cond_2b
    const/4 v15, 0x1

    goto :goto_1c

    :cond_2c
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_2d
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_2b

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    invoke-virtual {v8}, LW1/f;->f()Ljava/lang/String;

    move-result-object v11

    const/4 v15, 0x1

    invoke-static {v11, v10, v15}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v10

    if-nez v10, :cond_2d

    goto :goto_1b

    :goto_1c
    move v2, v15

    goto :goto_1d

    :cond_2e
    const/4 v15, 0x1

    goto :goto_1b

    :cond_2f
    const/4 v15, 0x1

    const/4 v2, 0x0

    :goto_1d
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_30

    const/4 v7, 0x0

    const/4 v10, 0x0

    goto :goto_1f

    :cond_30
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_31
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_34

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LW1/f;

    invoke-virtual {v8}, LW1/f;->f()Ljava/lang/String;

    move-result-object v8

    sget-object v9, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v9, v5, v8, v9, v7}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v9, "pause"

    invoke-virtual {v8, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_32

    const-string v9, "pause playback"

    const/4 v10, 0x0

    invoke-static {v8, v9, v10}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v9

    if-nez v9, :cond_33

    const-string v9, "now playing"

    invoke-static {v8, v9, v10}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v9

    if-nez v9, :cond_33

    const-string v9, "currently playing"

    invoke-static {v8, v9, v10}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-eqz v8, :cond_31

    goto :goto_1e

    :cond_32
    const/4 v10, 0x0

    :cond_33
    :goto_1e
    move v7, v15

    goto :goto_1f

    :cond_34
    const/4 v10, 0x0

    move v7, v10

    :goto_1f
    if-eqz v2, :cond_35

    if-eqz v7, :cond_35

    goto :goto_20

    :cond_35
    move v15, v10

    :goto_20
    sget-object v3, LB1/n;->a:LB1/n;

    if-eqz v15, :cond_36

    sget-object v5, LB1/d;->c:LB1/d;

    goto :goto_21

    :cond_36
    sget-object v5, LB1/d;->g:LB1/d;

    :goto_21
    if-eqz v15, :cond_37

    const-string v8, "Requested song and active playback controls are visible"

    goto :goto_22

    :cond_37
    const-string v8, "Playback state or requested song title is not visible after selection"

    :goto_22
    invoke-virtual {v3, v5, v8}, LB1/n;->p(LB1/d;Ljava/lang/String;)V

    invoke-virtual {v1}, LW1/f;->f()Ljava/lang/String;

    move-result-object v5

    const-string v8, "play "

    invoke-virtual {v8, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "trackVisible="

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v10, ", activePlayback="

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v3, v5, v8, v15}, LB1/n;->o(Ljava/lang/String;Ljava/lang/String;Z)V

    invoke-virtual {v1}, LW1/f;->f()Ljava/lang/String;

    move-result-object v5

    const-string v8, "Selected \'"

    const-string v10, "\'"

    invoke-static {v8, v5, v10}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iget-object v10, v14, LW1/e;->e:Ljava/lang/Boolean;

    sget-object v11, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v10, v11}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    invoke-virtual {v3, v13, v5, v10}, LB1/n;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, "; activePlayback="

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v12, v2, v15}, LB1/n;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    if-eqz v15, :cond_38

    sget-object v2, LB1/g;->m:LB1/g;

    goto :goto_23

    :cond_38
    sget-object v2, LB1/g;->j:LB1/g;

    :goto_23
    invoke-virtual {v3, v2}, LB1/n;->x(LB1/g;)V

    new-instance v2, LW1/e;

    invoke-virtual {v1}, LW1/f;->f()Ljava/lang/String;

    move-result-object v1

    if-eqz v15, :cond_39

    const-string v3, "Verified Spotify is playing \'"

    const-string v5, "\'."

    invoke-static {v3, v1, v5}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :goto_24
    move-object/from16 v18, v1

    goto :goto_25

    :cond_39
    const-string v3, "\', but playback could not be verified."

    invoke-static {v8, v1, v3}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_24

    :goto_25
    iget-object v1, v6, LW1/w;->i:LW1/A;

    iget-object v1, v1, LW1/A;->a:LU0/e;

    invoke-static {v4, v0}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v19

    invoke-static {v15}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v21

    const/16 v22, 0x8

    const/16 v20, 0x0

    move-object/from16 v16, v2

    move/from16 v17, v15

    invoke-direct/range {v16 .. v22}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v2

    :cond_3a
    new-instance v0, LW1/e;

    sget-object v21, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v17, 0x0

    const-string v18, "Spotify is not the foreground app."

    const/16 v22, 0xc

    move-object/from16 v16, v0

    invoke-direct/range {v16 .. v22}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :array_0
    .array-data 2
        0x20s
        0x2cs
        0x2es
        0x21s
        0x3fs
        0x22s
        0x27s
    .end array-data
.end method
