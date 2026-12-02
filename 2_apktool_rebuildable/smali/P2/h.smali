.class public final LP2/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final b:LQ2/r;

.field public final c:LP2/f;

.field public final d:Z

.field public final e:Z

.field public f:Z

.field public g:I

.field public h:J

.field public i:Z

.field public j:Z

.field public k:Z

.field public final l:LQ2/h;

.field public final m:LQ2/h;

.field public n:LP2/a;

.field public final o:[B


# direct methods
.method public constructor <init>(LQ2/r;LP2/f;ZZ)V
    .locals 1

    const-string v0, "source"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP2/h;->b:LQ2/r;

    iput-object p2, p0, LP2/h;->c:LP2/f;

    iput-boolean p3, p0, LP2/h;->d:Z

    iput-boolean p4, p0, LP2/h;->e:Z

    new-instance p1, LQ2/h;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP2/h;->l:LQ2/h;

    new-instance p1, LQ2/h;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP2/h;->m:LQ2/h;

    const/4 p1, 0x0

    iput-object p1, p0, LP2/h;->o:[B

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 11

    iget-wide v0, p0, LP2/h;->h:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-lez v4, :cond_0

    iget-object v4, p0, LP2/h;->b:LQ2/r;

    iget-object v5, p0, LP2/h;->l:LQ2/h;

    invoke-virtual {v4, v5, v0, v1}, LQ2/r;->k(LQ2/h;J)V

    :cond_0
    iget v0, p0, LP2/h;->g:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/net/ProtocolException;

    iget v1, p0, LP2/h;->g:I

    sget-object v2, LD2/c;->a:[B

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    const-string v2, "toHexString(this)"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "Unknown control opcode: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    iget-object v0, p0, LP2/h;->c:LP2/f;

    iget-object v1, p0, LP2/h;->l:LQ2/h;

    iget-wide v2, v1, LQ2/h;->c:J

    invoke-virtual {v1, v2, v3}, LQ2/h;->m(J)LQ2/k;

    move-result-object v1

    monitor-enter v0

    :try_start_0
    const-string v2, "payload"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LP2/f;->v:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    goto/16 :goto_8

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1

    :pswitch_1
    iget-object v0, p0, LP2/h;->c:LP2/f;

    iget-object v1, p0, LP2/h;->l:LQ2/h;

    iget-wide v2, v1, LQ2/h;->c:J

    invoke-virtual {v1, v2, v3}, LQ2/h;->m(J)LQ2/k;

    move-result-object v1

    monitor-enter v0

    :try_start_2
    const-string v2, "payload"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v2, v0, LP2/f;->t:Z

    if-nez v2, :cond_2

    iget-boolean v2, v0, LP2/f;->q:Z

    if-eqz v2, :cond_1

    iget-object v2, v0, LP2/f;->o:Ljava/util/ArrayDeque;

    invoke-virtual {v2}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :catchall_1
    move-exception v1

    goto :goto_1

    :cond_1
    iget-object v2, v0, LP2/f;->n:Ljava/util/ArrayDeque;

    invoke-virtual {v2, v1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, LP2/f;->f()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit v0

    goto/16 :goto_8

    :cond_2
    :goto_0
    monitor-exit v0

    goto/16 :goto_8

    :goto_1
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v1

    :pswitch_2
    const-string v0, ""

    iget-object v1, p0, LP2/h;->l:LQ2/h;

    iget-wide v4, v1, LQ2/h;->c:J

    const-wide/16 v6, 0x1

    cmp-long v6, v4, v6

    if-eqz v6, :cond_13

    cmp-long v2, v4, v2

    const/16 v3, 0x3e8

    const/4 v4, 0x0

    if-eqz v2, :cond_8

    invoke-virtual {v1}, LQ2/h;->p()S

    move-result v0

    iget-object v1, p0, LP2/h;->l:LQ2/h;

    invoke-virtual {v1}, LQ2/h;->r()Ljava/lang/String;

    move-result-object v1

    if-lt v0, v3, :cond_6

    const/16 v2, 0x1388

    if-lt v0, v2, :cond_3

    goto :goto_3

    :cond_3
    const/16 v2, 0x3ec

    if-gt v2, v0, :cond_4

    const/16 v2, 0x3ef

    if-ge v0, v2, :cond_4

    goto :goto_2

    :cond_4
    const/16 v2, 0x3f7

    if-gt v2, v0, :cond_5

    const/16 v2, 0xbb8

    if-ge v0, v2, :cond_5

    :goto_2
    const-string v2, "Code "

    const-string v5, " is reserved and may not be used."

    invoke-static {v0, v2, v5}, LC1/a;->k(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_4

    :cond_5
    move-object v2, v4

    goto :goto_4

    :cond_6
    :goto_3
    const-string v2, "Code must be in range [1000,5000): "

    invoke-static {v0, v2}, LC1/a;->j(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :goto_4
    if-nez v2, :cond_7

    goto :goto_5

    :cond_7
    new-instance v0, Ljava/net/ProtocolException;

    invoke-direct {v0, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    const/16 v1, 0x3ed

    move v10, v1

    move-object v1, v0

    move v0, v10

    :goto_5
    iget-object v2, p0, LP2/h;->c:LP2/f;

    const/4 v5, -0x1

    if-eq v0, v5, :cond_12

    monitor-enter v2

    :try_start_4
    iget v6, v2, LP2/f;->r:I

    if-ne v6, v5, :cond_11

    iput v0, v2, LP2/f;->r:I

    iput-object v1, v2, LP2/f;->s:Ljava/lang/String;

    iget-boolean v5, v2, LP2/f;->q:Z

    if-eqz v5, :cond_9

    iget-object v5, v2, LP2/f;->o:Ljava/util/ArrayDeque;

    invoke-virtual {v5}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_9

    iget-object v5, v2, LP2/f;->m:LG2/l;

    iput-object v4, v2, LP2/f;->m:LG2/l;

    iget-object v6, v2, LP2/f;->i:LP2/h;

    iput-object v4, v2, LP2/f;->i:LP2/h;

    iget-object v7, v2, LP2/f;->j:LP2/i;

    iput-object v4, v2, LP2/f;->j:LP2/i;

    iget-object v8, v2, LP2/f;->k:LF2/c;

    invoke-virtual {v8}, LF2/c;->e()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_6

    :catchall_2
    move-exception v0

    goto :goto_a

    :cond_9
    move-object v5, v4

    move-object v6, v5

    move-object v7, v6

    :goto_6
    monitor-exit v2

    :try_start_5
    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "WebSocket closing: "

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v9, " / "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    const-string v9, "GeminiLiveWebSocket"

    invoke-static {v9, v8}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v2, v3, v4}, LP2/f;->b(ILjava/lang/String;)Z

    if-eqz v5, :cond_a

    iget-object v3, v2, LP2/f;->a:LB/a;

    invoke-virtual {v3, v2, v0, v1}, LB/a;->q(LP2/f;ILjava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto :goto_7

    :catchall_3
    move-exception v0

    goto :goto_9

    :cond_a
    :goto_7
    if-eqz v5, :cond_b

    invoke-static {v5}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_b
    if-eqz v6, :cond_c

    invoke-static {v6}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_c
    if-eqz v7, :cond_d

    invoke-static {v7}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_d
    const/4 v0, 0x1

    iput-boolean v0, p0, LP2/h;->f:Z

    :goto_8
    return-void

    :goto_9
    if-eqz v5, :cond_e

    invoke-static {v5}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_e
    if-eqz v6, :cond_f

    invoke-static {v6}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_f
    if-eqz v7, :cond_10

    invoke-static {v7}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_10
    throw v0

    :cond_11
    :try_start_6
    const-string v0, "already closed"

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :goto_a
    monitor-exit v2

    throw v0

    :cond_12
    const-string v0, "Failed requirement."

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_13
    new-instance v0, Ljava/net/ProtocolException;

    const-string v1, "Malformed close payload length of 1."

    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b()V
    .locals 21

    move-object/from16 v1, p0

    const-wide/16 v2, 0x8

    const/16 v0, 0x10

    const/16 v4, 0x20

    const/4 v5, 0x2

    const/16 v6, 0x8

    const/4 v7, 0x1

    iget-boolean v8, v1, LP2/h;->f:Z

    if-nez v8, :cond_18

    iget-object v8, v1, LP2/h;->b:LQ2/r;

    iget-object v9, v8, LQ2/r;->b:LQ2/x;

    invoke-interface {v9}, LQ2/x;->c()LQ2/z;

    move-result-object v9

    invoke-virtual {v9}, LQ2/z;->h()J

    move-result-wide v9

    iget-object v11, v8, LQ2/r;->b:LQ2/x;

    invoke-interface {v11}, LQ2/x;->c()LQ2/z;

    move-result-object v12

    invoke-virtual {v12}, LQ2/z;->b()LQ2/z;

    :try_start_0
    invoke-virtual {v8}, LQ2/r;->f()B

    move-result v12

    sget-object v13, LD2/c;->a:[B
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {v11}, LQ2/x;->c()LQ2/z;

    move-result-object v11

    sget-object v13, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v11, v9, v10, v13}, LQ2/z;->g(JLjava/util/concurrent/TimeUnit;)LQ2/z;

    and-int/lit8 v9, v12, 0xf

    iput v9, v1, LP2/h;->g:I

    and-int/lit16 v10, v12, 0x80

    if-eqz v10, :cond_0

    move v10, v7

    goto :goto_0

    :cond_0
    const/4 v10, 0x0

    :goto_0
    iput-boolean v10, v1, LP2/h;->i:Z

    and-int/lit8 v13, v12, 0x8

    if-eqz v13, :cond_1

    move v13, v7

    goto :goto_1

    :cond_1
    const/4 v13, 0x0

    :goto_1
    iput-boolean v13, v1, LP2/h;->j:Z

    if-eqz v13, :cond_3

    if-eqz v10, :cond_2

    goto :goto_2

    :cond_2
    new-instance v0, Ljava/net/ProtocolException;

    const-string v2, "Control frames must be final."

    invoke-direct {v0, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    :goto_2
    and-int/lit8 v10, v12, 0x40

    if-eqz v10, :cond_4

    move v10, v7

    goto :goto_3

    :cond_4
    const/4 v10, 0x0

    :goto_3
    const-string v13, "Unexpected rsv1 flag"

    if-eq v9, v7, :cond_6

    if-eq v9, v5, :cond_6

    if-nez v10, :cond_5

    goto :goto_5

    :cond_5
    new-instance v0, Ljava/net/ProtocolException;

    invoke-direct {v0, v13}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    if-eqz v10, :cond_8

    iget-boolean v9, v1, LP2/h;->d:Z

    if-eqz v9, :cond_7

    move v9, v7

    goto :goto_4

    :cond_7
    new-instance v0, Ljava/net/ProtocolException;

    invoke-direct {v0, v13}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    const/4 v9, 0x0

    :goto_4
    iput-boolean v9, v1, LP2/h;->k:Z

    :goto_5
    and-int/lit8 v9, v12, 0x20

    if-nez v9, :cond_17

    and-int/lit8 v9, v12, 0x10

    if-nez v9, :cond_16

    invoke-virtual {v8}, LQ2/r;->f()B

    move-result v9

    and-int/lit16 v10, v9, 0x80

    if-eqz v10, :cond_9

    move v10, v7

    goto :goto_6

    :cond_9
    const/4 v10, 0x0

    :goto_6
    if-eq v10, v7, :cond_15

    and-int/lit8 v9, v9, 0x7f

    int-to-long v12, v9

    iput-wide v12, v1, LP2/h;->h:J

    const-wide/16 v14, 0x7e

    cmp-long v9, v12, v14

    iget-object v11, v8, LQ2/r;->c:LQ2/h;

    if-nez v9, :cond_a

    invoke-virtual {v8}, LQ2/r;->o()S

    move-result v0

    const v2, 0xffff

    and-int/2addr v0, v2

    int-to-long v2, v0

    iput-wide v2, v1, LP2/h;->h:J

    goto/16 :goto_9

    :cond_a
    const-wide/16 v16, 0x7f

    cmp-long v9, v12, v16

    if-nez v9, :cond_f

    invoke-virtual {v8, v2, v3}, LQ2/r;->r(J)V

    iget-wide v12, v11, LQ2/h;->c:J

    cmp-long v9, v12, v2

    if-ltz v9, :cond_e

    iget-object v9, v11, LQ2/h;->b:LQ2/s;

    invoke-static {v9}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget v12, v9, LQ2/s;->b:I

    iget v13, v9, LQ2/s;->c:I

    sub-int v14, v13, v12

    int-to-long v14, v14

    cmp-long v14, v14, v2

    if-gez v14, :cond_b

    invoke-virtual {v11}, LQ2/h;->o()I

    move-result v0

    int-to-long v2, v0

    const-wide v5, 0xffffffffL

    and-long/2addr v2, v5

    shl-long/2addr v2, v4

    invoke-virtual {v11}, LQ2/h;->o()I

    move-result v0

    int-to-long v12, v0

    and-long v4, v12, v5

    or-long/2addr v2, v4

    goto :goto_8

    :cond_b
    add-int/2addr v7, v12

    iget-object v14, v9, LQ2/s;->a:[B

    aget-byte v15, v14, v12

    int-to-long v2, v15

    const-wide/16 v18, 0xff

    and-long v2, v2, v18

    const/16 v15, 0x38

    shl-long/2addr v2, v15

    add-int/2addr v5, v12

    aget-byte v7, v14, v7

    int-to-long v6, v7

    and-long v6, v6, v18

    const/16 v20, 0x30

    shl-long v6, v6, v20

    or-long/2addr v2, v6

    add-int/lit8 v6, v12, 0x3

    aget-byte v5, v14, v5

    int-to-long v0, v5

    and-long v0, v0, v18

    const/16 v5, 0x28

    shl-long/2addr v0, v5

    or-long/2addr v0, v2

    add-int/lit8 v2, v12, 0x4

    aget-byte v3, v14, v6

    int-to-long v5, v3

    and-long v5, v5, v18

    shl-long v3, v5, v4

    or-long/2addr v0, v3

    add-int/lit8 v3, v12, 0x5

    aget-byte v2, v14, v2

    int-to-long v4, v2

    and-long v4, v4, v18

    const/16 v2, 0x18

    shl-long/2addr v4, v2

    or-long/2addr v0, v4

    add-int/lit8 v2, v12, 0x6

    aget-byte v3, v14, v3

    int-to-long v3, v3

    and-long v3, v3, v18

    const/16 v5, 0x10

    shl-long/2addr v3, v5

    or-long/2addr v0, v3

    add-int/lit8 v3, v12, 0x7

    aget-byte v2, v14, v2

    int-to-long v4, v2

    and-long v4, v4, v18

    const/16 v2, 0x8

    shl-long/2addr v4, v2

    or-long/2addr v0, v4

    add-int/2addr v12, v2

    aget-byte v2, v14, v3

    int-to-long v2, v2

    and-long v2, v2, v18

    or-long/2addr v2, v0

    iget-wide v0, v11, LQ2/h;->c:J

    const-wide/16 v4, 0x8

    sub-long/2addr v0, v4

    iput-wide v0, v11, LQ2/h;->c:J

    if-ne v12, v13, :cond_c

    invoke-virtual {v9}, LQ2/s;->a()LQ2/s;

    move-result-object v0

    iput-object v0, v11, LQ2/h;->b:LQ2/s;

    invoke-static {v9}, LQ2/t;->a(LQ2/s;)V

    goto :goto_7

    :cond_c
    iput v12, v9, LQ2/s;->b:I

    :goto_7
    move-object/from16 v1, p0

    :goto_8
    iput-wide v2, v1, LP2/h;->h:J

    const-wide/16 v4, 0x0

    cmp-long v0, v2, v4

    if-ltz v0, :cond_d

    goto :goto_9

    :cond_d
    new-instance v0, Ljava/net/ProtocolException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Frame length 0x"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v3, v1, LP2/h;->h:J

    invoke-static {v3, v4}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v3

    const-string v4, "toHexString(this)"

    invoke-static {v4, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " > 0x7FFFFFFFFFFFFFFF"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_e
    new-instance v0, Ljava/io/EOFException;

    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    throw v0

    :cond_f
    :goto_9
    iget-boolean v0, v1, LP2/h;->j:Z

    if-eqz v0, :cond_11

    iget-wide v2, v1, LP2/h;->h:J

    const-wide/16 v4, 0x7d

    cmp-long v0, v2, v4

    if-gtz v0, :cond_10

    goto :goto_a

    :cond_10
    new-instance v0, Ljava/net/ProtocolException;

    const-string v2, "Control frame must be less than 125B."

    invoke-direct {v0, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_11
    :goto_a
    if-eqz v10, :cond_14

    iget-object v2, v1, LP2/h;->o:[B

    invoke-static {v2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    :try_start_1
    array-length v0, v2

    int-to-long v3, v0

    invoke-virtual {v8, v3, v4}, LQ2/r;->r(J)V
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0

    invoke-virtual {v11, v2}, LQ2/h;->n([B)V

    goto :goto_c

    :catch_0
    move-exception v0

    const/4 v3, 0x0

    :goto_b
    iget-wide v4, v11, LQ2/h;->c:J

    const-wide/16 v6, 0x0

    cmp-long v8, v4, v6

    if-lez v8, :cond_13

    long-to-int v4, v4

    invoke-virtual {v11, v3, v4, v2}, LQ2/h;->f(II[B)I

    move-result v4

    const/4 v5, -0x1

    if-eq v4, v5, :cond_12

    add-int/2addr v3, v4

    goto :goto_b

    :cond_12
    new-instance v0, Ljava/lang/AssertionError;

    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    throw v0

    :cond_13
    throw v0

    :cond_14
    :goto_c
    return-void

    :cond_15
    new-instance v0, Ljava/net/ProtocolException;

    const-string v2, "Server-sent frames must not be masked."

    invoke-direct {v0, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_16
    new-instance v0, Ljava/net/ProtocolException;

    const-string v2, "Unexpected rsv3 flag"

    invoke-direct {v0, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_17
    new-instance v0, Ljava/net/ProtocolException;

    const-string v2, "Unexpected rsv2 flag"

    invoke-direct {v0, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :catchall_0
    move-exception v0

    invoke-interface {v11}, LQ2/x;->c()LQ2/z;

    move-result-object v2

    sget-object v3, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v2, v9, v10, v3}, LQ2/z;->g(JLjava/util/concurrent/TimeUnit;)LQ2/z;

    throw v0

    :cond_18
    new-instance v0, Ljava/io/IOException;

    const-string v2, "closed"

    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final close()V
    .locals 1

    iget-object v0, p0, LP2/h;->n:LP2/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LP2/a;->close()V

    :cond_0
    return-void
.end method
