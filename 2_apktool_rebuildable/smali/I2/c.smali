.class public final LI2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ2/v;


# instance fields
.field public final b:LQ2/l;

.field public c:Z

.field public final synthetic d:LG2/p;


# direct methods
.method public constructor <init>(LG2/p;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI2/c;->d:LG2/p;

    new-instance v0, LQ2/l;

    iget-object p1, p1, LG2/p;->e:Ljava/lang/Object;

    check-cast p1, LQ2/q;

    iget-object p1, p1, LQ2/q;->b:LQ2/v;

    invoke-interface {p1}, LQ2/v;->c()LQ2/z;

    move-result-object p1

    invoke-direct {v0, p1}, LQ2/l;-><init>(LQ2/z;)V

    iput-object v0, p0, LI2/c;->b:LQ2/l;

    return-void
.end method


# virtual methods
.method public final c()LQ2/z;
    .locals 1

    iget-object v0, p0, LI2/c;->b:LQ2/l;

    return-object v0
.end method

.method public final declared-synchronized close()V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LI2/c;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    const/4 v0, 0x1

    :try_start_1
    iput-boolean v0, p0, LI2/c;->c:Z

    iget-object v0, p0, LI2/c;->d:LG2/p;

    iget-object v0, v0, LG2/p;->e:Ljava/lang/Object;

    check-cast v0, LQ2/q;

    const-string v1, "0\r\n\r\n"

    invoke-virtual {v0, v1}, LQ2/q;->i(Ljava/lang/String;)LQ2/i;

    iget-object v0, p0, LI2/c;->d:LG2/p;

    iget-object v1, p0, LI2/c;->b:LQ2/l;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v1, LQ2/l;->e:LQ2/z;

    sget-object v2, LQ2/z;->d:LQ2/y;

    iput-object v2, v1, LQ2/l;->e:LQ2/z;

    invoke-virtual {v0}, LQ2/z;->a()LQ2/z;

    invoke-virtual {v0}, LQ2/z;->b()LQ2/z;

    iget-object v0, p0, LI2/c;->d:LG2/p;

    const/4 v1, 0x3

    iput v1, v0, LG2/p;->a:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method

.method public final d(LQ2/h;J)V
    .locals 4

    iget-boolean v0, p0, LI2/c;->c:Z

    const-string v1, "closed"

    if-nez v0, :cond_2

    const-wide/16 v2, 0x0

    cmp-long v0, p2, v2

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LI2/c;->d:LG2/p;

    iget-object v2, v0, LG2/p;->e:Ljava/lang/Object;

    check-cast v2, LQ2/q;

    iget-boolean v3, v2, LQ2/q;->d:Z

    if-nez v3, :cond_1

    iget-object v1, v2, LQ2/q;->c:LQ2/h;

    invoke-virtual {v1, p2, p3}, LQ2/h;->A(J)V

    invoke-virtual {v2}, LQ2/q;->a()LQ2/i;

    iget-object v0, v0, LG2/p;->e:Ljava/lang/Object;

    check-cast v0, LQ2/q;

    const-string v1, "\r\n"

    invoke-virtual {v0, v1}, LQ2/q;->i(Ljava/lang/String;)LQ2/i;

    invoke-virtual {v0, p1, p2, p3}, LQ2/q;->d(LQ2/h;J)V

    invoke-virtual {v0, v1}, LQ2/q;->i(Ljava/lang/String;)LQ2/i;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final declared-synchronized flush()V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LI2/c;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iget-object v0, p0, LI2/c;->d:LG2/p;

    iget-object v0, v0, LG2/p;->e:Ljava/lang/Object;

    check-cast v0, LQ2/q;

    invoke-virtual {v0}, LQ2/q;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method
