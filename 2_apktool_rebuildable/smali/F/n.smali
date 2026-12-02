.class public final synthetic LF/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    iput p2, p0, LF/n;->b:I

    iput-object p1, p0, LF/n;->c:Ljava/lang/Object;

    iput-object p3, p0, LF/n;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 23

    move-object/from16 v1, p0

    const/4 v0, 0x0

    const/4 v2, 0x1

    iget-object v3, v1, LF/n;->d:Ljava/lang/Object;

    iget-object v4, v1, LF/n;->c:Ljava/lang/Object;

    iget v5, v1, LF/n;->b:I

    packed-switch v5, :pswitch_data_0

    check-cast v4, Landroidx/profileinstaller/ProfileInstallerInitializer;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1c

    if-lt v0, v4, :cond_0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {v0}, Lj0/i;->a(Landroid/os/Looper;)Landroid/os/Handler;

    move-result-object v0

    goto :goto_0

    :cond_0
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v4

    invoke-direct {v0, v4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    :goto_0
    new-instance v4, Ljava/util/Random;

    invoke-direct {v4}, Ljava/util/Random;-><init>()V

    const/16 v5, 0x3e8

    invoke-static {v5, v2}, Ljava/lang/Math;->max(II)I

    move-result v5

    invoke-virtual {v4, v5}, Ljava/util/Random;->nextInt(I)I

    move-result v4

    new-instance v5, Lh/k;

    check-cast v3, Landroid/content/Context;

    invoke-direct {v5, v3, v2}, Lh/k;-><init>(Landroid/content/Context;I)V

    add-int/lit16 v4, v4, 0x1388

    int-to-long v2, v4

    invoke-virtual {v0, v5, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void

    :pswitch_0
    check-cast v3, Ljava/lang/Runnable;

    check-cast v4, Lh/n;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v4}, Lh/n;->a()V

    return-void

    :catchall_0
    move-exception v0

    move-object v2, v0

    invoke-virtual {v4}, Lh/n;->a()V

    throw v2

    :pswitch_1
    check-cast v4, Lh/i;

    check-cast v3, Lb/z;

    sget v0, Lb/o;->u:I

    new-instance v0, Lb/h;

    invoke-direct {v0, v3, v4}, Lb/h;-><init>(Lb/z;Lh/i;)V

    iget-object v2, v4, Lb/o;->b:Landroidx/lifecycle/x;

    invoke-virtual {v2, v0}, Landroidx/lifecycle/x;->a(Landroidx/lifecycle/u;)V

    return-void

    :pswitch_2
    check-cast v4, Ljava/lang/Runnable;

    check-cast v3, Landroidx/room/TransactionExecutor;

    invoke-static {v4, v3}, Landroidx/room/TransactionExecutor;->a(Ljava/lang/Runnable;Landroidx/room/TransactionExecutor;)V

    return-void

    :pswitch_3
    check-cast v4, Landroidx/room/MultiInstanceInvalidationClient;

    check-cast v3, [Ljava/lang/String;

    invoke-static {v4, v3}, Landroidx/room/MultiInstanceInvalidationClient$callback$1;->a(Landroidx/room/MultiInstanceInvalidationClient;[Ljava/lang/String;)V

    return-void

    :pswitch_4
    sget v2, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->E:I

    check-cast v4, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->x()LJ1/b;

    move-result-object v2

    check-cast v3, Ljava/lang/String;

    const-string v5, "value"

    invoke-static {v5, v3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v21, "star"

    const-string v22, "triangle"

    const-string v6, "alien"

    const-string v7, "blob"

    const-string v8, "cat"

    const-string v9, "circle"

    const-string v10, "cloud"

    const-string v11, "droid"

    const-string v12, "drop"

    const-string v13, "flower"

    const-string v14, "ghost"

    const-string v15, "hexagon"

    const-string v16, "mech"

    const-string v17, "pebble"

    const-string v18, "pill"

    const-string v19, "puddle"

    const-string v20, "square"

    filled-new-array/range {v6 .. v22}, [Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    iget-object v2, v2, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-interface {v5, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_bj

    const-string v5, "brinjal"

    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    :cond_bj
    if-eqz v5, :cond_1

    move-object v0, v3

    :cond_1
    if-nez v0, :cond_2

    const-string v0, "brinjal"

    :cond_2
    const-string v3, "key_task_overlay_avatar"

    invoke-interface {v2, v3, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    invoke-static {}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->x()LJ1/b;

    move-result-object v0

    invoke-virtual {v0}, LJ1/b;->k()Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->v(Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;Ljava/lang/String;)V

    return-void

    :pswitch_5
    check-cast v4, LQ1/v;

    iget-object v2, v4, LQ1/v;->V:LL1/i;

    invoke-static {v2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "window.JarvisOrb && window.JarvisOrb.setState(\'"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\');"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    iget-object v2, v2, LL1/i;->n:Landroid/webkit/WebView;

    invoke-virtual {v2, v3, v0}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    return-void

    :pswitch_6
    check-cast v4, Ljava/util/List;

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    check-cast v3, LP1/e;

    iget-object v0, v3, LP1/e;->V:LL1/h;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v3

    sub-int/2addr v3, v2

    iget-object v0, v0, LL1/h;->i:Ljava/lang/Object;

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    iget-boolean v2, v0, Landroidx/recyclerview/widget/RecyclerView;->y:Z

    if-eqz v2, :cond_3

    goto :goto_1

    :cond_3
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->o:Ll0/V;

    if-nez v2, :cond_4

    const-string v0, "RecyclerView"

    const-string v2, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument."

    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :cond_4
    invoke-virtual {v2, v0, v3}, Ll0/V;->z0(Landroidx/recyclerview/widget/RecyclerView;I)V

    :cond_5
    :goto_1
    return-void

    :pswitch_7
    check-cast v4, LF/b;

    check-cast v3, Landroid/graphics/Typeface;

    invoke-virtual {v4, v3}, LF/b;->h(Landroid/graphics/Typeface;)V

    return-void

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
.end method
