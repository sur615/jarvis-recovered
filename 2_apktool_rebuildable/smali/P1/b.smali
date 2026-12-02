.class public final synthetic LP1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 1

    sget-object p1, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object p1

    invoke-virtual {p1}, Lcom/jarvis/assistant/JarvisApp;->a()LG1/h;

    move-result-object p1

    monitor-enter p1

    :try_start_0
    iget-object p2, p1, LG1/h;->c:Ljava/lang/Object;

    check-cast p2, Lw2/v;

    sget-object v0, LY1/r;->b:LY1/r;

    invoke-virtual {p2, v0}, Lw2/v;->g(Ljava/lang/Object;)V

    iget-object p2, p1, LG1/h;->b:Ljava/lang/Object;

    check-cast p2, LJ1/b;

    iget-object p2, p2, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {p2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    const-string v0, "key_chat_history"

    invoke-interface {p2, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    invoke-interface {p2}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    return-void

    :goto_0
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p2

    :catchall_0
    move-exception p2

    goto :goto_0
.end method
