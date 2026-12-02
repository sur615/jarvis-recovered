.class public final LJ2/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ2/x;


# instance fields
.field public final b:J

.field public c:Z

.field public final d:LQ2/h;

.field public final e:LQ2/h;

.field public f:Z

.field public final synthetic g:LJ2/x;


# direct methods
.method public constructor <init>(LJ2/x;JZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ2/v;->g:LJ2/x;

    iput-wide p2, p0, LJ2/v;->b:J

    iput-boolean p4, p0, LJ2/v;->c:Z

    new-instance p1, LQ2/h;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ2/v;->d:LQ2/h;

    new-instance p1, LQ2/h;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ2/v;->e:LQ2/h;

    return-void
.end method


# virtual methods
.method public final c()LQ2/z;
    .locals 1

    iget-object v0, p0, LJ2/v;->g:LJ2/x;

    iget-object v0, v0, LJ2/x;->k:LJ2/w;

    return-object v0
.end method

.method public final close()V
    .locals 4

    iget-object v0, p0, LJ2/v;->g:LJ2/x;

    monitor-enter v0

    const/4 v1, 0x1

    :try_start_0
    iput-boolean v1, p0, LJ2/v;->f:Z

    iget-object v1, p0, LJ2/v;->e:LQ2/h;

    iget-wide v2, v1, LQ2/h;->c:J

    invoke-virtual {v1, v2, v3}, LQ2/h;->s(J)V

    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    const-wide/16 v0, 0x0

    cmp-long v0, v2, v0

    if-lez v0, :cond_0

    sget-object v0, LD2/c;->a:[B

    iget-object v0, p0, LJ2/v;->g:LJ2/x;

    iget-object v0, v0, LJ2/x;->b:LJ2/p;

    invoke-virtual {v0, v2, v3}, LJ2/p;->k(J)V

    :cond_0
    iget-object v0, p0, LJ2/v;->g:LJ2/x;

    invoke-virtual {v0}, LJ2/x;->a()V

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final e(LQ2/h;J)J
    .locals 9

    const-string p2, "sink"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :goto_0
    iget-object p2, p0, LJ2/v;->g:LJ2/x;

    monitor-enter p2

    :try_start_0
    iget-object p3, p2, LJ2/x;->k:LJ2/w;

    invoke-virtual {p3}, LQ2/f;->i()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    monitor-enter p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    iget p3, p2, LJ2/x;->m:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    :try_start_3
    monitor-exit p2

    if-eqz p3, :cond_0

    iget-boolean p3, p0, LJ2/v;->c:Z

    if-nez p3, :cond_0

    iget-object p3, p2, LJ2/x;->n:Ljava/io/IOException;

    if-nez p3, :cond_1

    new-instance p3, LJ2/D;

    monitor-enter p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    iget v0, p2, LJ2/x;->m:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    monitor-exit p2

    invoke-static {v0}, LC1/a;->x(I)V

    invoke-direct {p3, v0}, LJ2/D;-><init>(I)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :catchall_1
    move-exception p1

    :try_start_6
    monitor-exit p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :try_start_7
    throw p1

    :cond_0
    const/4 p3, 0x0

    :cond_1
    :goto_1
    iget-boolean v0, p0, LJ2/v;->f:Z

    if-nez v0, :cond_8

    iget-object v0, p0, LJ2/v;->e:LQ2/h;

    iget-wide v1, v0, LQ2/h;->c:J

    const-wide/16 v3, 0x0

    cmp-long v3, v1, v3

    const-wide/16 v4, -0x1

    const/4 v6, 0x0

    if-lez v3, :cond_2

    const-wide/16 v7, 0x2000

    invoke-static {v7, v8, v1, v2}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v1

    invoke-virtual {v0, p1, v1, v2}, LQ2/h;->e(LQ2/h;J)J

    move-result-wide v0

    iget-wide v2, p2, LJ2/x;->c:J

    add-long/2addr v2, v0

    iput-wide v2, p2, LJ2/x;->c:J

    iget-wide v7, p2, LJ2/x;->d:J

    sub-long/2addr v2, v7

    if-nez p3, :cond_4

    iget-object v7, p2, LJ2/x;->b:LJ2/p;

    iget-object v7, v7, LJ2/p;->r:LJ2/C;

    invoke-virtual {v7}, LJ2/C;->a()I

    move-result v7

    div-int/lit8 v7, v7, 0x2

    int-to-long v7, v7

    cmp-long v7, v2, v7

    if-ltz v7, :cond_4

    iget-object v7, p2, LJ2/x;->b:LJ2/p;

    iget v8, p2, LJ2/x;->a:I

    invoke-virtual {v7, v8, v2, v3}, LJ2/p;->n(IJ)V

    iget-wide v2, p2, LJ2/x;->c:J

    iput-wide v2, p2, LJ2/x;->d:J

    goto :goto_2

    :cond_2
    iget-boolean v0, p0, LJ2/v;->c:Z

    if-nez v0, :cond_3

    if-nez p3, :cond_3

    invoke-virtual {p2}, LJ2/x;->k()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    const/4 v6, 0x1

    :cond_3
    move-wide v0, v4

    :cond_4
    :goto_2
    :try_start_8
    iget-object v2, p2, LJ2/x;->k:LJ2/w;

    invoke-virtual {v2}, LJ2/w;->l()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    monitor-exit p2

    if-eqz v6, :cond_5

    goto :goto_0

    :cond_5
    cmp-long p1, v0, v4

    if-eqz p1, :cond_6

    return-wide v0

    :cond_6
    if-nez p3, :cond_7

    return-wide v4

    :cond_7
    throw p3

    :catchall_2
    move-exception p1

    goto :goto_4

    :cond_8
    :try_start_9
    new-instance p1, Ljava/io/IOException;

    const-string p3, "stream closed"

    invoke-direct {p1, p3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    :catchall_3
    move-exception p1

    :try_start_a
    monitor-exit p2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    :try_start_b
    throw p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    :goto_3
    :try_start_c
    iget-object p3, p2, LJ2/x;->k:LJ2/w;

    invoke-virtual {p3}, LJ2/w;->l()V

    throw p1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    :goto_4
    monitor-exit p2

    throw p1
.end method
