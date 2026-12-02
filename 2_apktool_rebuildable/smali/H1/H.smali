.class public final LH1/H;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:Ljava/util/List;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lcom/jarvis/assistant/background/JarvisConversationService;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LH1/H;->e:Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance v0, LH1/H;

    iget-object v1, p0, LH1/H;->e:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-direct {v0, v1, p2}, LH1/H;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V

    iput-object p1, v0, LH1/H;->d:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LH1/H;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LH1/H;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LH1/H;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, LH1/H;->c:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_1

    if-ne v2, v4, :cond_0

    iget-object v2, v0, LH1/H;->b:Ljava/util/List;

    iget-object v5, v0, LH1/H;->d:Ljava/lang/Object;

    check-cast v5, Lt2/t;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object v2, v0, LH1/H;->d:Ljava/lang/Object;

    check-cast v2, Lt2/t;

    move-object v5, v2

    move-object v2, v3

    :cond_2
    :goto_0
    invoke-static {v5}, Lt2/v;->o(Lt2/t;)Z

    move-result v6

    if-eqz v6, :cond_c

    iput-object v5, v0, LH1/H;->d:Ljava/lang/Object;

    iput-object v2, v0, LH1/H;->b:Ljava/util/List;

    iput v4, v0, LH1/H;->c:I

    const-wide/16 v6, 0x384

    invoke-static {v6, v7, v0}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    sget-object v6, Lcom/jarvis/assistant/background/JarvisConversationService;->D0:Lw2/v;

    invoke-virtual {v6}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Boolean;

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    const-string v8, "JarvisService"

    const-string v9, "context"

    if-eqz v7, :cond_5

    iget-object v7, v0, LH1/H;->e:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v9, v7}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v10, "android.permission.RECORD_AUDIO"

    invoke-static {v7, v10}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v7

    if-nez v7, :cond_4

    iget-object v7, v0, LH1/H;->e:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v9, v7}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v11, 0x21

    if-lt v10, v11, :cond_5

    const-string v10, "android.permission.POST_NOTIFICATIONS"

    invoke-static {v7, v10}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v7

    if-nez v7, :cond_4

    goto :goto_2

    :cond_4
    const-string v7, "A required runtime permission was revoked during the live session; stopping the session"

    invoke-static {v8, v7}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v7, v0, LH1/H;->e:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v7}, Lcom/jarvis/assistant/background/JarvisConversationService;->g0()V

    iget-object v7, v0, LH1/H;->e:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v7, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    new-instance v10, LH1/G;

    const/4 v11, 0x2

    invoke-direct {v10, v11, v3}, Ld2/h;-><init>(ILb2/d;)V

    const/4 v11, 0x3

    invoke-static {v7, v3, v3, v10, v11}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    :cond_5
    :goto_2
    sget-object v7, LB1/n;->a:LB1/n;

    sget-object v10, LB1/n;->b:LB1/e;

    const/4 v11, 0x0

    if-eqz v10, :cond_8

    iget-object v10, v0, LH1/H;->e:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v9, v10}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v12, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    sget-object v12, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-eqz v12, :cond_6

    move v10, v4

    goto :goto_3

    :cond_6
    invoke-virtual {v10}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v12

    const-class v13, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-virtual {v13}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v13

    const-string v14, "/"

    invoke-static {v12, v14, v13}, Lt/a;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v10}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v10

    const-string v13, "enabled_accessibility_services"

    invoke-static {v10, v13}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_7

    move v10, v11

    goto :goto_3

    :cond_7
    invoke-static {v10, v12, v11}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v10

    :goto_3
    if-nez v10, :cond_8

    const-string v10, "Accessibility was disabled during an active task; clearing task progress"

    invoke-static {v8, v10}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v8, v0, LH1/H;->e:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v11, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    invoke-virtual {v7}, LB1/n;->u()V

    :cond_8
    sget-object v7, LB1/n;->d:Ll0/d;

    iget-object v7, v7, Ll0/d;->c:Ljava/lang/Object;

    check-cast v7, Lw2/n;

    check-cast v7, Lw2/v;

    invoke-virtual {v7}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LB1/o;

    iget-object v8, v0, LH1/H;->e:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v8}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v8

    const-string v10, "null cannot be cast to non-null type com.jarvis.assistant.JarvisApp"

    invoke-static {v10, v8}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v8, Lcom/jarvis/assistant/JarvisApp;

    invoke-virtual {v8}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v8

    sget-object v10, Lcom/jarvis/assistant/JarvisApp;->o:Ll0/d;

    iget-object v10, v10, Ll0/d;->c:Ljava/lang/Object;

    check-cast v10, Lw2/n;

    check-cast v10, Lw2/v;

    invoke-virtual {v10}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v10

    move-object/from16 v17, v10

    check-cast v17, Ljava/lang/Boolean;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    invoke-virtual {v8}, LJ1/b;->m()Ljava/lang/String;

    move-result-object v12

    const-string v13, "always"

    invoke-virtual {v12, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_9

    if-nez v10, :cond_a

    invoke-virtual {v6}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Boolean;

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    if-nez v10, :cond_9

    sget-object v10, Lcom/jarvis/assistant/background/JarvisConversationService;->F0:Lw2/v;

    invoke-virtual {v10}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Boolean;

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    if-eqz v10, :cond_a

    :cond_9
    move v11, v4

    :cond_a
    invoke-virtual {v8}, LJ1/b;->r()Z

    move-result v10

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v12

    iget-object v10, v0, LH1/H;->e:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v9, v10}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v10}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    move-result v9

    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v13

    invoke-virtual {v8}, LJ1/b;->k()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v8}, LJ1/b;->m()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v8}, LJ1/b;->l()Ljava/lang/String;

    move-result-object v16

    invoke-virtual {v6}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v18

    sget-object v6, Lcom/jarvis/assistant/background/JarvisConversationService;->F0:Lw2/v;

    invoke-virtual {v6}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v19

    filled-new-array/range {v12 .. v19}, [Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    invoke-virtual {v6, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_2

    iget-object v2, v0, LH1/H;->e:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->c:LO1/c;

    if-eqz v2, :cond_b

    invoke-virtual {v2, v7, v11}, LO1/c;->g(LB1/o;Z)Z

    :cond_b
    move-object v2, v6

    goto/16 :goto_0

    :cond_c
    sget-object v1, LX1/j;->a:LX1/j;

    return-object v1
.end method
