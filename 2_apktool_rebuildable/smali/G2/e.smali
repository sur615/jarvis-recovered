.class public final LG2/e;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LG2/j;

.field public final b:LG2/f;

.field public final c:LH2/e;

.field public d:Z

.field public final e:LG2/m;


# direct methods
.method public constructor <init>(LG2/j;LG2/f;LH2/e;)V
    .locals 1

    const-string v0, "call"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "finder"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG2/e;->a:LG2/j;

    iput-object p2, p0, LG2/e;->b:LG2/f;

    iput-object p3, p0, LG2/e;->c:LH2/e;

    invoke-interface {p3}, LH2/e;->h()LG2/m;

    move-result-object p1

    iput-object p1, p0, LG2/e;->e:LG2/m;

    return-void
.end method


# virtual methods
.method public final a(ZZLjava/io/IOException;)Ljava/io/IOException;
    .locals 2

    if-eqz p3, :cond_0

    invoke-virtual {p0, p3}, LG2/e;->e(Ljava/io/IOException;)V

    :cond_0
    const-string v0, "call"

    iget-object v1, p0, LG2/e;->a:LG2/j;

    if-eqz p2, :cond_2

    if-eqz p3, :cond_1

    invoke-static {v0, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-static {v0, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_2
    :goto_0
    if-eqz p1, :cond_4

    if-eqz p3, :cond_3

    invoke-static {v0, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {v0, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_4
    :goto_1
    invoke-virtual {v1, p0, p2, p1, p3}, LG2/j;->h(LG2/e;ZZLjava/io/IOException;)Ljava/io/IOException;

    move-result-object p1

    return-object p1
.end method

.method public final b()LG2/l;
    .locals 5

    iget-object v0, p0, LG2/e;->a:LG2/j;

    iget-boolean v1, v0, LG2/j;->k:Z

    if-nez v1, :cond_0

    const/4 v1, 0x1

    iput-boolean v1, v0, LG2/j;->k:Z

    iget-object v0, v0, LG2/j;->f:LG2/i;

    invoke-virtual {v0}, LQ2/f;->j()Z

    iget-object v0, p0, LG2/e;->c:LH2/e;

    invoke-interface {v0}, LH2/e;->h()LG2/m;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v0, LG2/m;->d:Ljava/net/Socket;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v2, v0, LG2/m;->h:LQ2/r;

    invoke-static {v2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v3, v0, LG2/m;->i:LQ2/q;

    invoke-static {v3}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const/4 v4, 0x0

    invoke-virtual {v1, v4}, Ljava/net/Socket;->setSoTimeout(I)V

    invoke-virtual {v0}, LG2/m;->k()V

    new-instance v0, LG2/l;

    invoke-direct {v0, v2, v3, p0}, LG2/l;-><init>(LQ2/r;LQ2/q;LG2/e;)V

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Check failed."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final c(LC2/w;)LC2/x;
    .locals 8

    iget-object v0, p0, LG2/e;->c:LH2/e;

    :try_start_0
    const-string v1, "Content-Type"

    invoke-static {p1, v1}, LC2/w;->a(LC2/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, p1}, LH2/e;->a(LC2/w;)J

    move-result-wide v4

    invoke-interface {v0, p1}, LH2/e;->b(LC2/w;)LQ2/x;

    move-result-object p1

    new-instance v0, LG2/d;

    invoke-direct {v0, p0, p1, v4, v5}, LG2/d;-><init>(LG2/e;LQ2/x;J)V

    new-instance p1, LC2/x;

    new-instance v6, LQ2/r;

    invoke-direct {v6, v0}, LQ2/r;-><init>(LQ2/x;)V

    const/4 v7, 0x1

    move-object v2, p1

    invoke-direct/range {v2 .. v7}, LC2/x;-><init>(Ljava/lang/Object;JLQ2/j;I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    const-string v0, "call"

    iget-object v1, p0, LG2/e;->a:LG2/j;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, LG2/e;->e(Ljava/io/IOException;)V

    throw p1
.end method

.method public final d(Z)LC2/v;
    .locals 2

    :try_start_0
    iget-object v0, p0, LG2/e;->c:LH2/e;

    invoke-interface {v0, p1}, LH2/e;->g(Z)LC2/v;

    move-result-object p1

    if-eqz p1, :cond_0

    iput-object p0, p1, LC2/v;->m:LG2/e;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_0
    return-object p1

    :catch_0
    move-exception p1

    const-string v0, "call"

    iget-object v1, p0, LG2/e;->a:LG2/j;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, LG2/e;->e(Ljava/io/IOException;)V

    throw p1
.end method

.method public final e(Ljava/io/IOException;)V
    .locals 5

    const/4 v0, 0x1

    iput-boolean v0, p0, LG2/e;->d:Z

    iget-object v1, p0, LG2/e;->b:LG2/f;

    invoke-virtual {v1, p1}, LG2/f;->c(Ljava/io/IOException;)V

    iget-object v1, p0, LG2/e;->c:LH2/e;

    invoke-interface {v1}, LH2/e;->h()LG2/m;

    move-result-object v1

    iget-object v2, p0, LG2/e;->a:LG2/j;

    monitor-enter v1

    :try_start_0
    const-string v3, "call"

    invoke-static {v3, v2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    instance-of v3, p1, LJ2/D;

    if-eqz v3, :cond_2

    move-object v3, p1

    check-cast v3, LJ2/D;

    iget v3, v3, LJ2/D;->b:I

    const/16 v4, 0x8

    if-ne v3, v4, :cond_0

    iget p1, v1, LG2/m;->n:I

    add-int/2addr p1, v0

    iput p1, v1, LG2/m;->n:I

    if-le p1, v0, :cond_5

    iput-boolean v0, v1, LG2/m;->j:Z

    iget p1, v1, LG2/m;->l:I

    add-int/2addr p1, v0

    iput p1, v1, LG2/m;->l:I

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    check-cast p1, LJ2/D;

    iget p1, p1, LJ2/D;->b:I

    const/16 v3, 0x9

    if-ne p1, v3, :cond_1

    iget-boolean p1, v2, LG2/j;->p:Z

    if-nez p1, :cond_5

    :cond_1
    iput-boolean v0, v1, LG2/m;->j:Z

    iget p1, v1, LG2/m;->l:I

    add-int/2addr p1, v0

    iput p1, v1, LG2/m;->l:I

    goto :goto_1

    :cond_2
    iget-object v3, v1, LG2/m;->g:LJ2/p;

    if-eqz v3, :cond_3

    move v3, v0

    goto :goto_0

    :cond_3
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_4

    instance-of v3, p1, LJ2/a;

    if-eqz v3, :cond_5

    :cond_4
    iput-boolean v0, v1, LG2/m;->j:Z

    iget v3, v1, LG2/m;->m:I

    if-nez v3, :cond_5

    iget-object v2, v2, LG2/j;->b:LC2/t;

    iget-object v3, v1, LG2/m;->b:LC2/y;

    invoke-static {v2, v3, p1}, LG2/m;->d(LC2/t;LC2/y;Ljava/io/IOException;)V

    iget p1, v1, LG2/m;->l:I

    add-int/2addr p1, v0

    iput p1, v1, LG2/m;->l:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_5
    :goto_1
    monitor-exit v1

    return-void

    :goto_2
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
