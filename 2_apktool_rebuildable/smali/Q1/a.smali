.class public final synthetic LQ1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LQ1/v;Landroid/widget/LinearLayout;Lk2/a;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LQ1/a;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ1/a;->c:Ljava/lang/Object;

    iput-object p2, p0, LQ1/a;->d:Ljava/lang/Object;

    iput-object p3, p0, LQ1/a;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/room/QueryInterceptorDatabase;Ljava/lang/String;Ljava/io/Serializable;I)V
    .locals 0

    .line 2
    iput p4, p0, LQ1/a;->b:I

    iput-object p1, p0, LQ1/a;->e:Ljava/lang/Object;

    iput-object p2, p0, LQ1/a;->d:Ljava/lang/Object;

    iput-object p3, p0, LQ1/a;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 3
    iput p4, p0, LQ1/a;->b:I

    iput-object p1, p0, LQ1/a;->d:Ljava/lang/Object;

    iput-object p2, p0, LQ1/a;->e:Ljava/lang/Object;

    iput-object p3, p0, LQ1/a;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget v0, p0, LQ1/a;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LQ1/a;->c:Ljava/lang/Object;

    check-cast v0, LZ1/c;

    iget-object v1, p0, LQ1/a;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/room/QueryInterceptorDatabase;

    iget-object v2, p0, LQ1/a;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static {v1, v2, v0}, Landroidx/room/QueryInterceptorDatabase;->g(Landroidx/room/QueryInterceptorDatabase;Ljava/lang/String;LZ1/c;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LQ1/a;->c:Ljava/lang/Object;

    check-cast v0, [Ljava/lang/Object;

    iget-object v1, p0, LQ1/a;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/room/QueryInterceptorDatabase;

    iget-object v2, p0, LQ1/a;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static {v1, v2, v0}, Landroidx/room/QueryInterceptorDatabase;->m(Landroidx/room/QueryInterceptorDatabase;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LQ1/a;->d:Ljava/lang/Object;

    check-cast v0, LB/a;

    iget-object v1, p0, LQ1/a;->e:Ljava/lang/Object;

    check-cast v1, La/a;

    iget-object v2, p0, LQ1/a;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/ThreadPoolExecutor;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    iget-object v0, v0, LB/a;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, LS2/a;->r(Landroid/content/Context;)LZ/s;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v3, v0, LZ/g;->d:Ljava/lang/Object;

    check-cast v3, LZ/i;

    check-cast v3, LZ/r;

    iget-object v4, v3, LZ/r;->e:Ljava/lang/Object;

    monitor-enter v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iput-object v2, v3, LZ/r;->g:Ljava/util/concurrent/ThreadPoolExecutor;

    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    iget-object v0, v0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, LZ/i;

    new-instance v3, LZ/l;

    invoke-direct {v3, v1, v2}, LZ/l;-><init>(La/a;Ljava/util/concurrent/ThreadPoolExecutor;)V

    invoke-interface {v0, v3}, LZ/i;->a(La/a;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_0

    :catchall_1
    move-exception v0

    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    throw v0

    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v3, "EmojiCompat font provider not available on this device."

    invoke-direct {v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_0
    invoke-virtual {v1, v0}, La/a;->G(Ljava/lang/Throwable;)V

    invoke-virtual {v2}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    :goto_1
    return-void

    :pswitch_2
    iget-object v0, p0, LQ1/a;->c:Ljava/lang/Object;

    check-cast v0, LQ1/v;

    iget-object v0, v0, LQ1/v;->V:LL1/i;

    if-eqz v0, :cond_1

    const/16 v0, 0x8

    iget-object v1, p0, LQ1/a;->d:Ljava/lang/Object;

    check-cast v1, Landroid/widget/LinearLayout;

    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    :cond_1
    iget-object v0, p0, LQ1/a;->e:Ljava/lang/Object;

    check-cast v0, Lk2/a;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Lk2/a;->invoke()Ljava/lang/Object;

    :cond_2
    return-void

    :pswitch_3
    const-string v0, "custom"

    iget-object v1, p0, LQ1/a;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    iget-object v2, p0, LQ1/a;->c:Ljava/lang/Object;

    check-cast v2, LQ1/v;

    const/4 v3, 0x0

    const-string v4, "\');"

    if-eqz v0, :cond_4

    iget-object v0, p0, LQ1/a;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_4

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_3

    goto :goto_2

    :cond_3
    iget-object v1, v2, LQ1/v;->V:LL1/i;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v5, "window.JarvisOrb && window.JarvisOrb.setBackground(\'"

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v1, LL1/i;->n:Landroid/webkit/WebView;

    invoke-virtual {v1, v0, v3}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    goto :goto_5

    :cond_4
    :goto_2
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v5, -0x351e356a    # -7398731.0f

    if-eq v0, v5, :cond_7

    const v5, 0x1b891

    if-eq v0, v5, :cond_6

    const v5, 0x2eef76

    if-eq v0, v5, :cond_5

    goto :goto_3

    :cond_5
    const-string v0, "dark"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    goto :goto_4

    :cond_6
    const-string v0, "red"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto :goto_3

    :cond_7
    const-string v0, "sunset"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    :cond_8
    :goto_3
    const-string v0, "light"

    :cond_9
    :goto_4
    iget-object v1, v2, LQ1/v;->V:LL1/i;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v5, "window.JarvisOrb && window.JarvisOrb.setTheme(\'"

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v1, LL1/i;->n:Landroid/webkit/WebView;

    invoke-virtual {v1, v0, v3}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    :goto_5
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
