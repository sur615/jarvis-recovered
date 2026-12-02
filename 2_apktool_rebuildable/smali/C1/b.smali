.class public final LC1/b;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:LS2/a;

.field public final synthetic d:LB/j;


# direct methods
.method public constructor <init>(LS2/a;LB/j;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LC1/b;->c:LS2/a;

    iput-object p2, p0, LC1/b;->d:LB/j;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance p1, LC1/b;

    iget-object v0, p0, LC1/b;->c:LS2/a;

    iget-object v1, p0, LC1/b;->d:LB/j;

    invoke-direct {p1, v0, v1, p2}, LC1/b;-><init>(LS2/a;LB/j;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LC1/b;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LC1/b;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LC1/b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    move-object/from16 v1, p0

    const/4 v0, 0x5

    const/4 v2, 0x4

    const/4 v3, 0x1

    sget-object v4, Lc2/a;->b:Lc2/a;

    iget v5, v1, LC1/b;->b:I

    packed-switch v5, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    move-object v9, v1

    goto/16 :goto_2c

    :pswitch_1
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    move-object v9, v1

    goto/16 :goto_2b

    :pswitch_2
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    move-object v9, v1

    goto/16 :goto_2a

    :pswitch_3
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    move-object v9, v1

    goto/16 :goto_29

    :pswitch_4
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    move-object v9, v1

    goto/16 :goto_28

    :pswitch_5
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    move-object v9, v1

    goto/16 :goto_12

    :pswitch_6
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto/16 :goto_2

    :pswitch_7
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto :goto_0

    :pswitch_8
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object v5, v1, LC1/b;->c:LS2/a;

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Executing command: "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v6, "CommandExecutor"

    invoke-static {v6, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v5, v1, LC1/b;->c:LS2/a;

    instance-of v6, v5, LC1/o;

    const/4 v7, 0x0

    if-eqz v6, :cond_1

    iget-object v0, v1, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->e:Ljava/lang/Object;

    check-cast v0, Lh1/o;

    check-cast v5, LC1/o;

    iget-object v2, v5, LC1/o;->a:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lh1/o;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v2, v1, LC1/b;->d:LB/j;

    iget-object v2, v2, LB/j;->e:Ljava/lang/Object;

    check-cast v2, Lh1/o;

    invoke-virtual {v2, v0}, Lh1/o;->p(Ljava/lang/String;)V

    iget-object v2, v1, LC1/b;->d:LB/j;

    iget-object v2, v2, LB/j;->c:Ljava/lang/Object;

    check-cast v2, LG1/h;

    iput v3, v1, LC1/b;->b:I

    sget-object v3, Lt2/C;->b:LA2/d;

    new-instance v5, LG1/f;

    invoke-direct {v5, v2, v0, v7}, LG1/f;-><init>(LG1/h;Ljava/lang/String;Lb2/d;)V

    invoke-static {v3, v5, v1}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_0

    return-object v4

    :cond_0
    :goto_0
    check-cast v0, Ljava/lang/String;

    :goto_1
    move-object v9, v1

    goto/16 :goto_2d

    :cond_1
    instance-of v6, v5, LC1/w;

    if-eqz v6, :cond_3

    iget-object v0, v1, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->c:Ljava/lang/Object;

    check-cast v0, LG1/h;

    check-cast v5, LC1/w;

    iget-object v2, v5, LC1/w;->a:Ljava/lang/String;

    const/4 v3, 0x2

    iput v3, v1, LC1/b;->b:I

    sget-object v3, Lt2/C;->b:LA2/d;

    new-instance v5, LG1/g;

    invoke-direct {v5, v0, v2, v7}, LG1/g;-><init>(LG1/h;Ljava/lang/String;Lb2/d;)V

    invoke-static {v3, v5, v1}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_2

    return-object v4

    :cond_2
    :goto_2
    check-cast v0, Ljava/lang/String;

    goto :goto_1

    :cond_3
    instance-of v6, v5, LC1/m;

    if-eqz v6, :cond_4

    iget-object v0, v1, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->c:Ljava/lang/Object;

    check-cast v0, LG1/h;

    iget-object v0, v0, LG1/h;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/JarvisApp;

    const-string v2, "pause"

    invoke-static {v0, v2}, La/a;->R(Landroid/content/Context;Ljava/lang/String;)Z

    const-string v0, "Pausing playback."

    goto :goto_1

    :cond_4
    instance-of v6, v5, LC1/u;

    if-eqz v6, :cond_5

    iget-object v0, v1, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->c:Ljava/lang/Object;

    check-cast v0, LG1/h;

    iget-object v0, v0, LG1/h;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/JarvisApp;

    const-string v2, "play"

    invoke-static {v0, v2}, La/a;->R(Landroid/content/Context;Ljava/lang/String;)Z

    const-string v0, "Resuming playback."

    goto :goto_1

    :cond_5
    instance-of v6, v5, LC1/j;

    if-eqz v6, :cond_6

    iget-object v0, v1, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->c:Ljava/lang/Object;

    check-cast v0, LG1/h;

    iget-object v0, v0, LG1/h;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/JarvisApp;

    const-string v2, "next"

    invoke-static {v0, v2}, La/a;->R(Landroid/content/Context;Ljava/lang/String;)Z

    const-string v0, "Skipping to next."

    goto :goto_1

    :cond_6
    instance-of v6, v5, LC1/p;

    if-eqz v6, :cond_7

    iget-object v0, v1, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->c:Ljava/lang/Object;

    check-cast v0, LG1/h;

    iget-object v0, v0, LG1/h;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/JarvisApp;

    const-string v2, "previous"

    invoke-static {v0, v2}, La/a;->R(Landroid/content/Context;Ljava/lang/String;)Z

    const-string v0, "Going to previous."

    goto :goto_1

    :cond_7
    instance-of v6, v5, LC1/x;

    const-string v8, "JarvisAccessibility"

    if-eqz v6, :cond_9

    iget-object v0, v1, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->c:Ljava/lang/Object;

    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-eqz v0, :cond_8

    iput-boolean v3, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->m:Z

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iput-wide v3, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->n:J

    const-string v3, "Armed for YouTube subscribe"

    invoke-static {v8, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v3, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->b:Landroid/os/Handler;

    new-instance v4, LA1/c;

    invoke-direct {v4, v0, v2}, LA1/c;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;I)V

    const-wide/16 v5, 0x1f4

    invoke-virtual {v3, v4, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_8
    const-string v0, "Subscribing to this channel."

    goto/16 :goto_1

    :cond_9
    instance-of v6, v5, LC1/y;

    if-eqz v6, :cond_b

    iget-object v2, v1, LC1/b;->d:LB/j;

    iget-object v2, v2, LB/j;->c:Ljava/lang/Object;

    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-eqz v2, :cond_a

    iput-boolean v3, v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->o:Z

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iput-wide v3, v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->p:J

    const-string v3, "Armed for YouTube fullscreen toggle"

    invoke-static {v8, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v3, v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->b:Landroid/os/Handler;

    new-instance v4, LA1/c;

    invoke-direct {v4, v2, v0}, LA1/c;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;I)V

    const-wide/16 v5, 0x190

    invoke-virtual {v3, v4, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_a
    const-string v0, "Switching to full screen."

    goto/16 :goto_1

    :cond_b
    instance-of v6, v5, LC1/g;

    if-eqz v6, :cond_c

    iget-object v0, v1, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->b:Ljava/lang/Object;

    check-cast v0, LE1/e;

    check-cast v5, LC1/g;

    iget-boolean v2, v5, LC1/g;->a:Z

    invoke-virtual {v0, v2}, LE1/e;->k(Z)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_1

    :cond_c
    instance-of v6, v5, LC1/d;

    if-eqz v6, :cond_f

    check-cast v5, LC1/d;

    iget-boolean v0, v5, LC1/d;->b:Z

    if-eqz v0, :cond_e

    iget-object v0, v1, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->b:Ljava/lang/Object;

    check-cast v0, LE1/e;

    iget v2, v5, LC1/d;->c:I

    if-lez v2, :cond_d

    goto :goto_3

    :cond_d
    const/4 v3, 0x0

    :goto_3
    invoke-virtual {v0, v3}, LE1/e;->a(Z)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_1

    :cond_e
    iget-object v0, v1, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->b:Ljava/lang/Object;

    check-cast v0, LE1/e;

    iget v2, v5, LC1/d;->a:I

    invoke-virtual {v0, v2}, LE1/e;->j(I)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_1

    :cond_f
    instance-of v6, v5, LC1/z;

    if-eqz v6, :cond_12

    check-cast v5, LC1/z;

    iget-boolean v0, v5, LC1/z;->b:Z

    if-eqz v0, :cond_11

    iget-object v0, v1, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->b:Ljava/lang/Object;

    check-cast v0, LE1/e;

    iget v2, v5, LC1/z;->c:I

    if-lez v2, :cond_10

    goto :goto_4

    :cond_10
    const/4 v3, 0x0

    :goto_4
    invoke-virtual {v0, v3}, LE1/e;->b(Z)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_1

    :cond_11
    iget-object v0, v1, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->b:Ljava/lang/Object;

    check-cast v0, LE1/e;

    iget v2, v5, LC1/z;->a:I

    invoke-virtual {v0, v2}, LE1/e;->l(I)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_1

    :cond_12
    instance-of v6, v5, LC1/k;

    const-string v9, "android.intent.action.VIEW"

    const-string v10, "substring(...)"

    const-string v11, "compile(...)"

    const-string v12, "."

    const-string v14, ""

    const-string v15, "www."

    const-string v0, "https://"

    const-string v2, "http://"

    const-string v7, "matcher(...)"

    const-string v3, ".*\\b([a-zA-Z0-9-]+\\.(?:com|org|net|in|io|co|ai|edu|gov|app|dev|me)(?:/[^\\s]*)?)\\b.*"

    const-string v8, "PhoneControlManager"

    if-eqz v6, :cond_2e

    iget-object v4, v1, LC1/b;->d:LB/j;

    iget-object v4, v4, LB/j;->b:Ljava/lang/Object;

    check-cast v4, LE1/e;

    check-cast v5, LC1/k;

    iget-object v5, v5, LC1/k;->a:Ljava/lang/String;

    const-string v6, "Opening Camera."

    const-string v13, "Opening "

    move-object/from16 v16, v6

    const-string v6, "Successfully launched via ActivityLauncherHelper: "

    const-string v1, "appNameOrPackage"

    invoke-static {v1, v5}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v5}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v19, v9

    sget-object v9, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    move-object/from16 v17, v5

    const-string v5, "ROOT"

    move-object/from16 v20, v12

    const-string v12, "toLowerCase(...)"

    invoke-static {v9, v5, v1, v9, v12}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v9, "openApp called with: \'"

    invoke-direct {v5, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, "\'"

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v8, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v5, Ls2/i;->b:[Ls2/i;

    const/16 v5, 0x42

    invoke-static {v3, v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v3

    invoke-static {v11, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v3, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v3

    invoke-static {v7, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v5, 0x0

    invoke-static {v3, v5, v1}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v3

    if-nez v3, :cond_2b

    invoke-static {v1, v2, v5}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_2b

    invoke-static {v1, v0, v5}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_2b

    invoke-static {v1, v15, v5}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_13

    goto/16 :goto_f

    :cond_13
    const-string v0, "camera"

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    iget-object v3, v4, LE1/e;->a:Lcom/jarvis/assistant/JarvisApp;

    if-nez v2, :cond_28

    const-string v2, "cam"

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_14

    goto/16 :goto_d

    :cond_14
    const-string v0, "settings"

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_27

    const-string v0, "setting"

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_15

    goto/16 :goto_c

    :cond_15
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v2, -0x3af3777f

    const-string v5, "photos"

    const-string v7, "gallery"

    if-eq v0, v2, :cond_18

    const v2, -0xbf3009c

    if-eq v0, v2, :cond_17

    const v2, -0xbb388ae

    if-eq v0, v2, :cond_16

    goto :goto_5

    :cond_16
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_19

    goto/16 :goto_a

    :cond_17
    const-string v0, "photo gallery"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_23

    goto :goto_5

    :cond_18
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_23

    :cond_19
    :goto_5
    const-string v0, "google play"

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1b

    const-string v0, "com.google.android.apps.nbu.paisa.user"

    :try_start_0
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    const/4 v5, 0x0

    invoke-virtual {v2, v0, v5}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v2, :cond_1a

    goto :goto_6

    :catch_0
    :cond_1a
    const-string v0, "com.android.vending"

    goto :goto_6

    :cond_1b
    sget-object v0, LE1/e;->f:Ljava/lang/Object;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_1c

    const-string v2, " "

    invoke-static {v1, v2, v14}, Ls2/r;->C0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_1c

    const-string v2, "-"

    invoke-static {v1, v2, v14}, Ls2/r;->C0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    goto :goto_6

    :cond_1c
    move-object v0, v2

    :goto_6
    if-nez v0, :cond_1d

    invoke-virtual {v4, v1}, LE1/e;->i(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_1d
    move-object v2, v0

    if-eqz v2, :cond_21

    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    if-eqz v0, :cond_1e

    const/high16 v5, 0x10000000

    invoke-virtual {v0, v5}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-object v7, v0

    goto :goto_7

    :cond_1e
    const/4 v7, 0x0

    :goto_7
    if-eqz v7, :cond_20

    :try_start_1
    invoke-static {v3, v7}, LK2/l;->G0(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " ("

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v8, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_1f

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    move-result v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v3

    const-string v4, "null cannot be cast to non-null type java.lang.String"

    invoke-static {v4, v3}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v3, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "toUpperCase(...)"

    invoke-static {v4, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v10, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_8

    :catch_1
    move-exception v0

    goto :goto_9

    :cond_1f
    :goto_8
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v1, v20

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto/16 :goto_11

    :goto_9
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Failed to launch "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ": "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const-string v0, "Failed to launch app."

    goto/16 :goto_11

    :cond_20
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Package "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " found but no launch intent available"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v8, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_21
    invoke-static {v1}, LE1/e;->h(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_22

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "No native app found for \'"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', falling back to web platform: "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v8, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v4, v0}, LE1/e;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_11

    :cond_22
    const-string v0, "I could not find "

    const-string v1, " installed on this device."

    move-object/from16 v2, v17

    invoke-static {v0, v2, v1}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_11

    :cond_23
    :goto_a
    invoke-virtual {v4, v7}, LE1/e;->i(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_24

    invoke-virtual {v4, v5}, LE1/e;->i(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_24

    const-string v0, "com.google.android.apps.photos"

    :cond_24
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_25

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-object v7, v0

    goto :goto_b

    :cond_25
    const/4 v7, 0x0

    :goto_b
    const-string v0, "Opening Gallery."

    if-eqz v7, :cond_26

    invoke-static {v3, v7}, LK2/l;->G0(Landroid/content/Context;Landroid/content/Intent;)Z

    goto/16 :goto_11

    :cond_26
    new-instance v2, Landroid/content/Intent;

    move-object/from16 v6, v19

    invoke-direct {v2, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v4, "image/*"

    invoke-virtual {v2, v4}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {v2, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    :try_start_2
    invoke-static {v3, v2}, LK2/l;->G0(Landroid/content/Context;Landroid/content/Intent;)Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto/16 :goto_11

    :catch_2
    const-string v0, "Failed to open Gallery."

    goto :goto_11

    :cond_27
    :goto_c
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.settings.SETTINGS"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    :try_start_3
    invoke-static {v3, v0}, LK2/l;->G0(Landroid/content/Context;Landroid/content/Intent;)Z

    const-string v0, "Opening Settings."
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_11

    :catch_3
    const-string v0, "Failed to open Settings."

    goto :goto_11

    :cond_28
    :goto_d
    new-instance v1, Landroid/content/Intent;

    const-string v2, "android.media.action.STILL_IMAGE_CAMERA"

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/high16 v2, 0x10000000

    invoke-virtual {v1, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    :try_start_4
    invoke-static {v3, v1}, LK2/l;->G0(Landroid/content/Context;Landroid/content/Intent;)Z
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    move-object/from16 v6, v16

    goto :goto_e

    :catch_4
    invoke-virtual {v4, v0}, LE1/e;->i(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_29

    const-string v0, "com.android.camera"

    :cond_29
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    if-eqz v0, :cond_2a

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object v0

    const-string v1, "addFlags(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v3, v0}, LK2/l;->G0(Landroid/content/Context;Landroid/content/Intent;)Z

    move-object/from16 v0, v16

    goto :goto_11

    :cond_2a
    const-string v6, "Failed to open Camera."

    :goto_e
    move-object v0, v6

    goto :goto_11

    :cond_2b
    :goto_f
    if-eqz v3, :cond_2d

    invoke-virtual {v3}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2c

    goto :goto_10

    :cond_2c
    move-object v1, v0

    :cond_2d
    :goto_10
    invoke-virtual {v4, v1}, LE1/e;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_11
    move-object/from16 v9, p0

    goto/16 :goto_2d

    :cond_2e
    move-object v6, v9

    move-object v1, v12

    instance-of v9, v5, LC1/l;

    const/4 v12, 0x3

    if-eqz v9, :cond_30

    move-object/from16 v9, p0

    iget-object v0, v9, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->b:Ljava/lang/Object;

    check-cast v0, LE1/e;

    check-cast v5, LC1/l;

    iget-object v1, v5, LC1/l;->a:Ljava/util/List;

    iput v12, v9, LC1/b;->b:I

    invoke-virtual {v0, v1, v9}, LE1/e;->e(Ljava/util/List;Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_2f

    return-object v4

    :cond_2f
    :goto_12
    check-cast v0, Ljava/lang/String;

    goto/16 :goto_2d

    :cond_30
    move-object/from16 v9, p0

    instance-of v13, v5, LC1/n;

    const-string v12, "replaceAll(...)"

    move-object/from16 v20, v4

    const-string v4, "? I found "

    move-object/from16 v21, v6

    const-string v6, "Which "

    move-object/from16 v22, v10

    const-string v10, "[^0-9+]"

    move-object/from16 v23, v15

    const/4 v15, 0x7

    if-eqz v13, :cond_3a

    iget-object v0, v9, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->b:Ljava/lang/Object;

    check-cast v0, LE1/e;

    check-cast v5, LC1/n;

    iget-object v2, v5, LC1/n;->a:Ljava/lang/String;

    invoke-static {v2}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_31

    const-string v0, "Who would you like to call?"

    goto/16 :goto_2d

    :cond_31
    invoke-static {v10, v11, v2, v14, v12}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v5

    if-lt v5, v15, :cond_34

    const-string v5, "+"

    const/4 v7, 0x0

    invoke-static {v2, v5, v7}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v5

    if-nez v5, :cond_33

    const/4 v5, 0x0

    :goto_13
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v7

    if-ge v5, v7, :cond_33

    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    move-result v7

    invoke-static {v7}, Ljava/lang/Character;->isDigit(C)Z

    move-result v10

    if-nez v10, :cond_32

    invoke-static {v7}, LS2/a;->E(C)Z

    move-result v10

    if-nez v10, :cond_32

    const/16 v10, 0x2d

    if-ne v7, v10, :cond_34

    :cond_32
    const/4 v7, 0x1

    add-int/2addr v5, v7

    goto :goto_13

    :cond_33
    const/16 v18, 0x1

    goto :goto_14

    :cond_34
    const/16 v18, 0x0

    :goto_14
    iget-object v5, v0, LE1/e;->a:Lcom/jarvis/assistant/JarvisApp;

    if-eqz v18, :cond_35

    move-object v0, v3

    goto :goto_15

    :cond_35
    iget-object v0, v0, LE1/e;->b:LD1/f;

    invoke-virtual {v0, v2}, LD1/f;->a(Ljava/lang/String;)La/a;

    move-result-object v0

    instance-of v3, v0, LD1/e;

    if-eqz v3, :cond_38

    check-cast v0, LD1/e;

    iget-object v0, v0, LD1/e;->g:LD1/a;

    iget-object v3, v0, LD1/a;->c:Ljava/lang/String;

    iget-object v0, v0, LD1/a;->b:Ljava/lang/String;

    :goto_15
    invoke-static {v3}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_36

    const-string v0, "No phone number found for "

    invoke-static {v0, v2, v1}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_2d

    :cond_36
    :try_start_5
    const-string v2, "android.permission.CALL_PHONE"

    invoke-static {v5, v2}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v2
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    const-string v4, "tel:"

    if-nez v2, :cond_37

    :try_start_6
    new-instance v2, Landroid/content/Intent;

    const-string v6, "android.intent.action.CALL"

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    invoke-direct {v2, v6, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    const/high16 v3, 0x10000000

    invoke-virtual {v2, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    goto :goto_16

    :catch_5
    move-exception v0

    goto :goto_17

    :cond_37
    new-instance v2, Landroid/content/Intent;

    const-string v6, "android.intent.action.DIAL"

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    invoke-direct {v2, v6, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    const/high16 v3, 0x10000000

    invoke-virtual {v2, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    :goto_16
    invoke-static {v5, v2}, LK2/l;->G0(Landroid/content/Context;Landroid/content/Intent;)Z

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Calling "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5

    goto/16 :goto_2d

    :goto_17
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Failed to place call: "

    invoke-static {v2, v1, v8, v0}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    const-string v0, "Could not initiate phone call."

    goto/16 :goto_2d

    :cond_38
    instance-of v3, v0, LD1/b;

    if-eqz v3, :cond_39

    check-cast v0, LD1/b;

    iget-object v0, v0, LD1/b;->g:Ljava/util/ArrayList;

    const/4 v3, 0x3

    invoke-static {v0, v3}, LY1/i;->A0(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v10

    new-instance v14, LB1/a;

    const/4 v0, 0x1

    invoke-direct {v14, v0}, LB1/a;-><init>(I)V

    const/4 v13, 0x0

    const/16 v15, 0x1e

    const-string v11, " or "

    const/4 v12, 0x0

    invoke-static/range {v10 .. v15}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v6, v2, v4, v0, v1}, LC1/a;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_2d

    :cond_39
    const-string v0, "I could not find a phone number for "

    invoke-static {v0, v2, v1}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_2d

    :cond_3a
    instance-of v8, v5, LC1/v;

    if-eqz v8, :cond_40

    iget-object v1, v9, LC1/b;->d:LB/j;

    iget-object v1, v1, LB/j;->b:Ljava/lang/Object;

    check-cast v1, LE1/e;

    check-cast v5, LC1/v;

    iget-object v4, v5, LC1/v;->a:Ljava/lang/String;

    invoke-static {v4}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_3b

    const-string v0, "Please specify what you want to search for."

    goto/16 :goto_2d

    :cond_3b
    sget-object v5, Ls2/i;->b:[Ls2/i;

    const/16 v5, 0x42

    invoke-static {v3, v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v3

    invoke-static {v11, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v3, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v3

    invoke-static {v7, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v5, 0x0

    invoke-static {v3, v5, v4}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v3

    if-nez v3, :cond_3d

    invoke-static {v4, v2, v5}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_3d

    invoke-static {v4, v0, v5}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_3d

    move-object/from16 v0, v23

    invoke-static {v4, v0, v5}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_3c

    goto :goto_18

    :cond_3c
    const-string v0, "UTF-8"

    invoke-static {v4, v0}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "https://www.google.com/search?q="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, LE1/e;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_2d

    :cond_3d
    :goto_18
    if-eqz v3, :cond_3f

    invoke-virtual {v3}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_3e

    goto :goto_19

    :cond_3e
    move-object v4, v0

    :cond_3f
    :goto_19
    invoke-virtual {v1, v4}, LE1/e;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_2d

    :cond_40
    instance-of v0, v5, LC1/D;

    const-string v2, "Draft ready for "

    const-string v3, "targetContact"

    if-eqz v0, :cond_4c

    iget-object v0, v9, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->d:Ljava/lang/Object;

    check-cast v0, LB/j;

    check-cast v5, LC1/D;

    iget-object v7, v5, LC1/D;->a:Ljava/lang/String;

    iget-object v5, v5, LC1/D;->b:Ljava/lang/String;

    invoke-static {v3, v7}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "messageText"

    invoke-static {v3, v5}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v5}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v3}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v7

    const-string v8, "Who would you like to message on WhatsApp, sir?"

    if-eqz v7, :cond_42

    :cond_41
    :goto_1a
    move-object v0, v8

    goto/16 :goto_2d

    :cond_42
    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v7

    const-string v13, "?"

    const-string v15, "What message would you like to send to "

    if-eqz v7, :cond_43

    invoke-static {v15, v3, v13}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_2d

    :cond_43
    invoke-static {v3}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v5}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v3}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_44

    goto/16 :goto_1d

    :cond_44
    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_45

    invoke-static {v15, v3, v13}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    goto/16 :goto_1d

    :cond_45
    iget-object v7, v0, LB/j;->c:Ljava/lang/Object;

    check-cast v7, LD1/f;

    invoke-virtual {v7, v3}, LD1/f;->a(Ljava/lang/String;)La/a;

    move-result-object v7

    instance-of v8, v7, LD1/e;

    const-string v13, "\". Should I send it?"

    const-string v15, ": \""

    if-eqz v8, :cond_46

    const/4 v8, 0x0

    iput-object v8, v0, LB/j;->d:Ljava/lang/Object;

    check-cast v7, LD1/e;

    new-instance v1, LF1/a;

    iget-object v3, v7, LD1/e;->g:LD1/a;

    iget-object v4, v3, LD1/a;->b:Ljava/lang/String;

    iget-object v6, v3, LD1/a;->c:Ljava/lang/String;

    invoke-direct {v1, v4, v6, v5}, LF1/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iput-object v1, v0, LB/j;->e:Ljava/lang/Object;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, v3, LD1/a;->b:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    goto/16 :goto_1d

    :cond_46
    instance-of v8, v7, LD1/b;

    if-eqz v8, :cond_48

    check-cast v7, LD1/b;

    iget-object v2, v7, LD1/b;->g:Ljava/util/ArrayList;

    iput-object v2, v0, LB/j;->d:Ljava/lang/Object;

    const/4 v5, 0x3

    invoke-static {v2, v5}, LY1/i;->A0(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v2

    new-instance v10, Ljava/util/ArrayList;

    invoke-static {v2}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v5

    invoke-direct {v10, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_47

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LD1/a;

    iget-object v5, v5, LD1/a;->b:Ljava/lang/String;

    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1b

    :cond_47
    const/4 v13, 0x0

    const/4 v14, 0x0

    const-string v11, " and "

    const/4 v12, 0x0

    const/16 v15, 0x3e

    invoke-static/range {v10 .. v15}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v6, v3, v4, v2, v1}, LC1/a;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    goto :goto_1d

    :cond_48
    instance-of v1, v7, LD1/c;

    if-eqz v1, :cond_4a

    const/4 v1, 0x0

    iput-object v1, v0, LB/j;->d:Ljava/lang/Object;

    invoke-static {v10}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v11, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-virtual {v1, v14}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v12, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v4, 0x7

    if-lt v1, v4, :cond_49

    invoke-static {v10, v11, v3, v14, v12}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    goto :goto_1c

    :cond_49
    const/4 v7, 0x0

    :goto_1c
    new-instance v1, LF1/a;

    invoke-direct {v1, v3, v7, v5}, LF1/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iput-object v1, v0, LB/j;->e:Ljava/lang/Object;

    invoke-static {v2, v3, v15, v5, v13}, LC1/a;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    goto :goto_1d

    :cond_4a
    instance-of v1, v7, LD1/d;

    if-eqz v1, :cond_4b

    const/4 v1, 0x0

    iput-object v1, v0, LB/j;->d:Ljava/lang/Object;

    new-instance v4, LF1/a;

    invoke-direct {v4, v3, v1, v5}, LF1/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iput-object v4, v0, LB/j;->e:Ljava/lang/Object;

    const-string v1, ". Note: Contacts permission is needed for automatic phone resolution. Should I send it?"

    invoke-static {v2, v3, v1}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    :goto_1d
    iget-object v1, v0, LB/j;->e:Ljava/lang/Object;

    check-cast v1, LF1/a;

    if-eqz v1, :cond_41

    invoke-virtual {v0}, LB/j;->f()Ljava/lang/String;

    move-result-object v8

    goto/16 :goto_1a

    :cond_4b
    new-instance v0, LX1/b;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_4c
    instance-of v0, v5, LC1/B;

    if-eqz v0, :cond_58

    iget-object v0, v9, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->d:Ljava/lang/Object;

    check-cast v0, LB/j;

    check-cast v5, LC1/B;

    iget-object v2, v5, LC1/B;->a:Ljava/lang/String;

    iget-boolean v5, v5, LC1/B;->b:Z

    const-string v7, "Starting WhatsApp "

    const-string v8, "https://api.whatsapp.com/send?phone="

    invoke-static {v3, v2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v2}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_4d

    const-string v0, "Who would you like to call on WhatsApp?"

    goto/16 :goto_2d

    :cond_4d
    iget-object v3, v0, LB/j;->c:Ljava/lang/Object;

    check-cast v3, LD1/f;

    invoke-virtual {v3, v2}, LD1/f;->a(Ljava/lang/String;)La/a;

    move-result-object v3

    instance-of v10, v3, LD1/e;

    if-eqz v10, :cond_4e

    check-cast v3, LD1/e;

    iget-object v3, v3, LD1/e;->g:LD1/a;

    goto :goto_1f

    :cond_4e
    instance-of v10, v3, LD1/b;

    if-eqz v10, :cond_50

    check-cast v3, LD1/b;

    iget-object v3, v3, LD1/b;->g:Ljava/util/ArrayList;

    iput-object v3, v0, LB/j;->d:Ljava/lang/Object;

    const/4 v0, 0x3

    invoke-static {v3, v0}, LY1/i;->A0(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    new-instance v10, Ljava/util/ArrayList;

    invoke-static {v0}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v3

    invoke-direct {v10, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD1/a;

    iget-object v3, v3, LD1/a;->b:Ljava/lang/String;

    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1e

    :cond_4f
    const/4 v12, 0x0

    const/16 v15, 0x3e

    const-string v11, " and "

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static/range {v10 .. v15}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v6, v2, v4, v0, v1}, LC1/a;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_2d

    :cond_50
    const/4 v3, 0x0

    :goto_1f
    if-eqz v5, :cond_51

    const-string v4, "video call"

    goto :goto_20

    :cond_51
    const-string v4, "voice call"

    :goto_20
    if-eqz v3, :cond_57

    iget-object v6, v3, LD1/a;->c:Ljava/lang/String;

    invoke-static {v6}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_52

    goto/16 :goto_25

    :cond_52
    const-string v2, "[^0-9]"

    invoke-static {v2, v11, v6, v14, v12}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v6

    const/16 v10, 0xa

    const-string v11, "91"

    if-ne v6, v10, :cond_53

    invoke-virtual {v11, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_21

    :cond_53
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v6

    const/16 v10, 0xb

    if-ne v6, v10, :cond_54

    const-string v6, "0"

    const/4 v10, 0x0

    invoke-static {v2, v6, v10}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_54

    const/4 v6, 0x1

    invoke-virtual {v2, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v6, v22

    invoke-static {v6, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v11, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :cond_54
    :goto_21
    :try_start_7
    sget-object v6, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {v5}, LU0/e;->D(Z)V

    if-eqz v5, :cond_55

    const-string v5, "vnd.android.cursor.item/vnd.com.whatsapp.video.call"

    goto :goto_22

    :catch_6
    move-exception v0

    goto :goto_24

    :cond_55
    const-string v5, "vnd.android.cursor.item/vnd.com.whatsapp.voip.call"

    :goto_22
    iget-object v6, v3, LD1/a;->a:Ljava/lang/String;

    invoke-virtual {v0, v6, v5}, LB/j;->s(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v6
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_6

    const-string v10, "com.whatsapp"

    if-eqz v6, :cond_56

    :try_start_8
    new-instance v2, Landroid/content/Intent;

    move-object/from16 v11, v21

    invoke-direct {v2, v11}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v6, v5}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {v2, v10}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v5, 0x10000000

    invoke-virtual {v2, v5}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    goto :goto_23

    :cond_56
    move-object/from16 v11, v21

    new-instance v5, Landroid/content/Intent;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    invoke-direct {v5, v11, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-virtual {v5, v10}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v2, 0x10000000

    invoke-virtual {v5, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-object v2, v5

    :goto_23
    iget-object v0, v0, LB/j;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/JarvisApp;

    invoke-static {v0, v2}, LK2/l;->G0(Landroid/content/Context;Landroid/content/Intent;)Z

    iget-object v0, v3, LD1/a;->b:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " to "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_6

    goto/16 :goto_2d

    :goto_24
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Failed to start WhatsApp call: "

    const-string v3, "WhatsAppAssistant"

    invoke-static {v2, v1, v3, v0}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    const-string v0, "Could not initiate WhatsApp call."

    goto/16 :goto_2d

    :cond_57
    :goto_25
    const-string v0, "I couldn\'t find a phone number for "

    const-string v3, " to initiate a WhatsApp "

    invoke-static {v0, v2, v3, v4, v1}, LC1/a;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_2d

    :cond_58
    instance-of v0, v5, LC1/C;

    if-eqz v0, :cond_59

    iget-object v0, v9, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->d:Ljava/lang/Object;

    check-cast v0, LB/j;

    check-cast v5, LC1/C;

    iget-object v1, v5, LC1/C;->a:Ljava/lang/String;

    iget-boolean v2, v5, LC1/C;->b:Z

    invoke-virtual {v0, v1, v2}, LB/j;->g(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_2d

    :cond_59
    instance-of v0, v5, LC1/e;

    if-eqz v0, :cond_5c

    check-cast v5, LC1/e;

    iget-boolean v0, v5, LC1/e;->a:Z

    if-eqz v0, :cond_5a

    iget-object v0, v9, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->d:Ljava/lang/Object;

    check-cast v0, LB/j;

    invoke-virtual {v0}, LB/j;->f()Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_2d

    :cond_5a
    iget-object v0, v9, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->d:Ljava/lang/Object;

    check-cast v0, LB/j;

    iget-object v1, v0, LB/j;->e:Ljava/lang/Object;

    check-cast v1, LF1/a;

    if-eqz v1, :cond_5b

    iget-object v1, v1, LF1/a;->a:Ljava/lang/String;

    const/4 v2, 0x0

    iput-object v2, v0, LB/j;->e:Ljava/lang/Object;

    const-string v0, "Draft cancelled for "

    const-string v2, ". I did not send it."

    invoke-static {v0, v1, v2}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_2d

    :cond_5b
    const-string v0, "No active draft to cancel."

    goto/16 :goto_2d

    :cond_5c
    instance-of v0, v5, LC1/f;

    if-eqz v0, :cond_64

    iget-object v0, v9, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->d:Ljava/lang/Object;

    check-cast v0, LB/j;

    check-cast v5, LC1/f;

    iget-object v1, v5, LC1/f;->a:Ljava/lang/String;

    iget-object v3, v0, LB/j;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayList;

    if-nez v3, :cond_5d

    const-string v0, "No contact disambiguation in progress."

    goto/16 :goto_2d

    :cond_5d
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_5e
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5f

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v5, v8

    check-cast v5, LD1/a;

    iget-object v6, v5, LD1/a;->b:Ljava/lang/String;

    const/4 v7, 0x1

    invoke-static {v6, v1, v7}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v6

    if-nez v6, :cond_60

    iget-object v5, v5, LD1/a;->b:Ljava/lang/String;

    invoke-static {v1, v5, v7}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-eqz v5, :cond_5e

    goto :goto_26

    :cond_5f
    const/4 v8, 0x0

    :cond_60
    :goto_26
    check-cast v8, LD1/a;

    if-nez v8, :cond_61

    invoke-static {v3}, LY1/i;->q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    move-object v8, v1

    check-cast v8, LD1/a;

    :cond_61
    const/4 v1, 0x0

    iput-object v1, v0, LB/j;->d:Ljava/lang/Object;

    if-eqz v8, :cond_63

    invoke-static {v14}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_62

    goto :goto_27

    :cond_62
    const-string v14, "Hello"

    :goto_27
    new-instance v1, LF1/a;

    iget-object v3, v8, LD1/a;->c:Ljava/lang/String;

    iget-object v4, v8, LD1/a;->b:Ljava/lang/String;

    invoke-direct {v1, v4, v3, v14}, LF1/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iput-object v1, v0, LB/j;->e:Ljava/lang/Object;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v8, LD1/a;->b:Ljava/lang/String;

    const-string v2, ". Should I send it?"

    invoke-static {v0, v1, v2}, LC1/a;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_2d

    :cond_63
    const-string v0, "I couldn\'t identify which contact you meant, sir."

    goto/16 :goto_2d

    :cond_64
    instance-of v0, v5, LC1/t;

    if-eqz v0, :cond_66

    iget-object v0, v9, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->e:Ljava/lang/Object;

    check-cast v0, Lh1/o;

    check-cast v5, LC1/t;

    iget-object v1, v5, LC1/t;->a:Ljava/lang/String;

    const/4 v2, 0x4

    iput v2, v9, LC1/b;->b:I

    invoke-virtual {v0, v1, v9}, Lh1/o;->m(Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v2, v20

    if-ne v0, v2, :cond_65

    return-object v2

    :cond_65
    :goto_28
    check-cast v0, Ljava/lang/String;

    goto/16 :goto_2d

    :cond_66
    move-object/from16 v2, v20

    instance-of v0, v5, LC1/h;

    if-eqz v0, :cond_68

    iget-object v0, v9, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->e:Ljava/lang/Object;

    check-cast v0, Lh1/o;

    check-cast v5, LC1/h;

    iget-object v1, v5, LC1/h;->a:Ljava/lang/String;

    const/4 v3, 0x5

    iput v3, v9, LC1/b;->b:I

    invoke-virtual {v0, v1, v9}, Lh1/o;->e(Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_67

    return-object v2

    :cond_67
    :goto_29
    check-cast v0, Ljava/lang/String;

    goto/16 :goto_2d

    :cond_68
    instance-of v0, v5, LC1/A;

    if-eqz v0, :cond_6a

    iget-object v0, v9, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->e:Ljava/lang/Object;

    check-cast v0, Lh1/o;

    const/4 v1, 0x6

    iput v1, v9, LC1/b;->b:I

    invoke-virtual {v0, v9}, Lh1/o;->k(Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_69

    return-object v2

    :cond_69
    :goto_2a
    check-cast v0, Ljava/lang/String;

    goto :goto_2d

    :cond_6a
    instance-of v0, v5, LC1/q;

    if-eqz v0, :cond_6c

    iget-object v0, v9, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->e:Ljava/lang/Object;

    check-cast v0, Lh1/o;

    const/4 v1, 0x7

    iput v1, v9, LC1/b;->b:I

    invoke-virtual {v0, v9}, Lh1/o;->f(Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_6b

    return-object v2

    :cond_6b
    :goto_2b
    check-cast v0, Ljava/lang/String;

    goto :goto_2d

    :cond_6c
    instance-of v0, v5, LC1/r;

    if-eqz v0, :cond_6d

    iget-object v0, v9, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->e:Ljava/lang/Object;

    check-cast v0, Lh1/o;

    const-string v2, "my favorite song"

    invoke-virtual {v0, v2}, Lh1/o;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "Sir, your favorite song is "

    invoke-static {v3, v2, v1}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v0, v0, Lh1/o;->c:Ljava/lang/Object;

    check-cast v0, LG1/h;

    const-string v2, "What is my favorite song?"

    invoke-virtual {v0, v2, v1}, LG1/h;->b(Ljava/lang/String;Ljava/lang/String;)V

    move-object v0, v1

    goto :goto_2d

    :cond_6d
    instance-of v0, v5, LC1/s;

    if-eqz v0, :cond_6f

    iget-object v0, v9, LC1/b;->d:LB/j;

    iget-object v0, v0, LB/j;->e:Ljava/lang/Object;

    check-cast v0, Lh1/o;

    const/16 v1, 0x8

    iput v1, v9, LC1/b;->b:I

    invoke-virtual {v0, v9}, Lh1/o;->h(Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_6e

    return-object v2

    :cond_6e
    :goto_2c
    check-cast v0, Ljava/lang/String;

    goto :goto_2d

    :cond_6f
    instance-of v0, v5, LC1/i;

    if-eqz v0, :cond_70

    const-string v0, "Going to background."

    :goto_2d
    return-object v0

    :cond_70
    new-instance v0, LX1/b;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
