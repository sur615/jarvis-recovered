.class public final LZ/e;
.super La/a;
.source "SourceFile"


# instance fields
.field public final synthetic g:LZ/f;


# direct methods
.method public constructor <init>(LZ/f;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ/e;->g:LZ/f;

    return-void
.end method


# virtual methods
.method public final G(Ljava/lang/Throwable;)V
    .locals 1

    iget-object v0, p0, LZ/e;->g:LZ/f;

    iget-object v0, v0, LZ/f;->a:LZ/j;

    invoke-virtual {v0, p1}, LZ/j;->d(Ljava/lang/Throwable;)V

    return-void
.end method

.method public final J(LB/j;)V
    .locals 6

    iget-object v0, p0, LZ/e;->g:LZ/f;

    iput-object p1, v0, LZ/f;->c:LB/j;

    new-instance p1, LG1/h;

    iget-object v1, v0, LZ/f;->c:LB/j;

    iget-object v2, v0, LZ/f;->a:LZ/j;

    iget-object v3, v2, LZ/j;->g:LU0/e;

    iget-object v2, v2, LZ/j;->i:LZ/d;

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x22

    if-lt v4, v5, :cond_0

    invoke-static {}, LZ/n;->a()Ljava/util/Set;

    move-result-object v4

    goto :goto_0

    :cond_0
    invoke-static {}, LK2/d;->G()Ljava/util/Set;

    move-result-object v4

    :goto_0
    invoke-direct {p1, v1, v3, v2, v4}, LG1/h;-><init>(LB/j;LU0/e;LZ/d;Ljava/util/Set;)V

    iput-object p1, v0, LZ/f;->b:LG1/h;

    iget-object p1, v0, LZ/f;->a:LZ/j;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p1, LZ/j;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->lock()V

    const/4 v1, 0x1

    :try_start_0
    iput v1, p1, LZ/j;->c:I

    iget-object v1, p1, LZ/j;->b:Ls/c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    iget-object v1, p1, LZ/j;->b:Ls/c;

    invoke-virtual {v1}, Ls/c;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, p1, LZ/j;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    iget-object v1, p1, LZ/j;->d:Landroid/os/Handler;

    new-instance v2, LM/a;

    iget p1, p1, LZ/j;->c:I

    const/4 v3, 0x0

    invoke-direct {v2, v0, p1, v3}, LM/a;-><init>(Ljava/util/List;ILjava/lang/Throwable;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :catchall_0
    move-exception v0

    iget-object p1, p1, LZ/j;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw v0
.end method
