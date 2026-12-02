.class public final LP2/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LC2/A;


# static fields
.field public static final w:Ljava/util/List;


# instance fields
.field public final a:LB/a;

.field public final b:Ljava/util/Random;

.field public final c:J

.field public d:LP2/g;

.field public final e:J

.field public final f:Ljava/lang/String;

.field public g:LG2/j;

.field public h:LP2/e;

.field public i:LP2/h;

.field public j:LP2/i;

.field public final k:LF2/c;

.field public l:Ljava/lang/String;

.field public m:LG2/l;

.field public final n:Ljava/util/ArrayDeque;

.field public final o:Ljava/util/ArrayDeque;

.field public p:J

.field public q:Z

.field public r:I

.field public s:Ljava/lang/String;

.field public t:Z

.field public u:I

.field public v:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LC2/u;->d:LC2/u;

    invoke-static {v0}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LP2/f;->w:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(LF2/d;LI1/g;LB/a;Ljava/util/Random;JJ)V
    .locals 1

    const-string v0, "taskRunner"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LP2/f;->a:LB/a;

    iput-object p4, p0, LP2/f;->b:Ljava/util/Random;

    iput-wide p5, p0, LP2/f;->c:J

    const/4 p3, 0x0

    iput-object p3, p0, LP2/f;->d:LP2/g;

    iput-wide p7, p0, LP2/f;->e:J

    invoke-virtual {p1}, LF2/d;->e()LF2/c;

    move-result-object p1

    iput-object p1, p0, LP2/f;->k:LF2/c;

    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, LP2/f;->n:Ljava/util/ArrayDeque;

    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, LP2/f;->o:Ljava/util/ArrayDeque;

    const/4 p1, -0x1

    iput p1, p0, LP2/f;->r:I

    const-string p1, "GET"

    iget-object p2, p2, LI1/g;->d:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, LQ2/k;->e:LQ2/k;

    const/16 p1, 0x10

    new-array p1, p1, [B

    invoke-virtual {p4, p1}, Ljava/util/Random;->nextBytes([B)V

    invoke-static {p1}, LU0/e;->A([B)LQ2/k;

    move-result-object p1

    invoke-virtual {p1}, LQ2/k;->a()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LP2/f;->f:Ljava/lang/String;

    return-void

    :cond_0
    const-string p1, "Request must be GET: "

    invoke-static {p1, p2}, Lt/a;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method


# virtual methods
.method public final a(LC2/w;LG2/e;)V
    .locals 4

    const/16 v0, 0x65

    const/16 v1, 0x27

    iget v2, p1, LC2/w;->e:I

    if-ne v2, v0, :cond_4

    const-string v0, "Connection"

    invoke-static {p1, v0}, LC2/w;->a(LC2/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "Upgrade"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-static {p1, v2}, LC2/w;->a(LC2/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "websocket"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2

    const-string v0, "Sec-WebSocket-Accept"

    invoke-static {p1, v0}, LC2/w;->a(LC2/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v0, LQ2/k;->e:LQ2/k;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LP2/f;->f:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LU0/e;->k(Ljava/lang/String;)LQ2/k;

    move-result-object v0

    const-string v2, "SHA-1"

    invoke-virtual {v0, v2}, LQ2/k;->b(Ljava/lang/String;)LQ2/k;

    move-result-object v0

    invoke-virtual {v0}, LQ2/k;->a()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    if-eqz p2, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/net/ProtocolException;

    const-string p2, "Web Socket exchange missing: bad interceptor?"

    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p2, Ljava/net/ProtocolException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Expected \'Sec-WebSocket-Accept\' header value \'"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\' but was \'"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_2
    new-instance p1, Ljava/net/ProtocolException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v2, "Expected \'Upgrade\' header value \'websocket\' but was \'"

    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    new-instance p1, Ljava/net/ProtocolException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v2, "Expected \'Connection\' header value \'Upgrade\' but was \'"

    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p2, Ljava/net/ProtocolException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Expected HTTP 101 response but was \'"

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v2, 0x20

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object p1, p1, LC2/w;->d:Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final b(ILjava/lang/String;)Z
    .locals 7

    const-string v0, "reason.size() > 123: "

    monitor-enter p0

    const/16 v1, 0x3e8

    const/4 v2, 0x0

    if-lt p1, v1, :cond_3

    const/16 v1, 0x1388

    if-lt p1, v1, :cond_0

    goto :goto_1

    :cond_0
    const/16 v1, 0x3ec

    if-gt v1, p1, :cond_1

    const/16 v1, 0x3ef

    if-ge p1, v1, :cond_1

    goto :goto_0

    :cond_1
    const/16 v1, 0x3f7

    if-gt v1, p1, :cond_2

    const/16 v1, 0xbb8

    if-ge p1, v1, :cond_2

    :goto_0
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Code "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " is reserved and may not be used."

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    :cond_2
    move-object v1, v2

    goto :goto_2

    :cond_3
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Code must be in range [1000,5000): "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_2
    if-nez v1, :cond_8

    if-eqz p2, :cond_5

    sget-object v1, LQ2/k;->e:LQ2/k;

    invoke-static {p2}, LU0/e;->k(Ljava/lang/String;)LQ2/k;

    move-result-object v2

    iget-object v1, v2, LQ2/k;->b:[B

    array-length v1, v1

    int-to-long v3, v1

    const-wide/16 v5, 0x7b

    cmp-long v1, v3, v5

    if-gtz v1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :catchall_0
    move-exception p1

    goto :goto_6

    :cond_5
    :goto_3
    iget-boolean p2, p0, LP2/f;->t:Z

    if-nez p2, :cond_7

    iget-boolean p2, p0, LP2/f;->q:Z

    if-eqz p2, :cond_6

    goto :goto_4

    :cond_6
    const/4 p2, 0x1

    iput-boolean p2, p0, LP2/f;->q:Z

    iget-object v0, p0, LP2/f;->o:Ljava/util/ArrayDeque;

    new-instance v1, LP2/c;

    invoke-direct {v1, p1, v2}, LP2/c;-><init>(ILQ2/k;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0}, LP2/f;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    goto :goto_5

    :cond_7
    :goto_4
    monitor-exit p0

    const/4 p2, 0x0

    :goto_5
    return p2

    :cond_8
    :try_start_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :goto_6
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final c(Ljava/lang/Exception;LC2/w;)V
    .locals 4

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LP2/f;->t:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    const/4 v0, 0x1

    :try_start_1
    iput-boolean v0, p0, LP2/f;->t:Z

    iget-object v0, p0, LP2/f;->m:LG2/l;

    const/4 v1, 0x0

    iput-object v1, p0, LP2/f;->m:LG2/l;

    iget-object v2, p0, LP2/f;->i:LP2/h;

    iput-object v1, p0, LP2/f;->i:LP2/h;

    iget-object v3, p0, LP2/f;->j:LP2/i;

    iput-object v1, p0, LP2/f;->j:LP2/i;

    iget-object v1, p0, LP2/f;->k:LF2/c;

    invoke-virtual {v1}, LF2/c;->e()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit p0

    :try_start_2
    iget-object v1, p0, LP2/f;->a:LB/a;

    invoke-virtual {v1, p0, p1, p2}, LB/a;->r(LP2/f;Ljava/lang/Exception;LC2/w;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v0, :cond_1

    invoke-static {v0}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_1
    if-eqz v2, :cond_2

    invoke-static {v2}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_2
    if-eqz v3, :cond_3

    invoke-static {v3}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_3
    return-void

    :catchall_0
    move-exception p1

    if-eqz v0, :cond_4

    invoke-static {v0}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_4
    if-eqz v2, :cond_5

    invoke-static {v2}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_5
    if-eqz v3, :cond_6

    invoke-static {v3}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_6
    throw p1

    :catchall_1
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final d(Ljava/lang/String;LG2/l;)V
    .locals 11

    const-string v0, " ping"

    const-string v1, "name"

    invoke-static {v1, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, p0, LP2/f;->d:LP2/g;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    monitor-enter p0

    :try_start_0
    iput-object p1, p0, LP2/f;->l:Ljava/lang/String;

    iput-object p2, p0, LP2/f;->m:LG2/l;

    new-instance v9, LP2/i;

    iget-object v3, p2, LG2/l;->c:LQ2/q;

    iget-object v4, p0, LP2/f;->b:Ljava/util/Random;

    iget-boolean v5, v1, LP2/g;->a:Z

    iget-boolean v6, v1, LP2/g;->c:Z

    iget-wide v7, p0, LP2/f;->e:J

    move-object v2, v9

    invoke-direct/range {v2 .. v8}, LP2/i;-><init>(LQ2/q;Ljava/util/Random;ZZJ)V

    iput-object v9, p0, LP2/f;->j:LP2/i;

    new-instance v2, LP2/e;

    invoke-direct {v2, p0}, LP2/e;-><init>(LP2/f;)V

    iput-object v2, p0, LP2/f;->h:LP2/e;

    iget-wide v2, p0, LP2/f;->c:J

    const-wide/16 v4, 0x0

    cmp-long v4, v2, v4

    if-eqz v4, :cond_0

    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v4, v2, v3}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v2

    iget-object v4, p0, LP2/f;->k:LF2/c;

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    new-instance p1, LJ2/n;

    const/4 v10, 0x1

    move-object v5, p1

    move-object v7, p0

    move-wide v8, v2

    invoke-direct/range {v5 .. v10}, LJ2/n;-><init>(Ljava/lang/String;Ljava/lang/Object;JI)V

    invoke-virtual {v4, p1, v2, v3}, LF2/c;->c(LF2/a;J)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    iget-object p1, p0, LP2/f;->o:Ljava/util/ArrayDeque;

    invoke-virtual {p1}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1

    invoke-virtual {p0}, LP2/f;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit p0

    new-instance p1, LP2/h;

    iget-object p2, p2, LG2/l;->b:LQ2/r;

    iget-boolean v0, v1, LP2/g;->a:Z

    iget-boolean v1, v1, LP2/g;->e:Z

    invoke-direct {p1, p2, p0, v0, v1}, LP2/h;-><init>(LQ2/r;LP2/f;ZZ)V

    iput-object p1, p0, LP2/f;->i:LP2/h;

    return-void

    :goto_1
    monitor-exit p0

    throw p1
.end method

.method public final e()V
    .locals 12

    const/4 v0, 0x1

    :goto_0
    iget v1, p0, LP2/f;->r:I

    const/4 v2, -0x1

    if-ne v1, v2, :cond_f

    iget-object v1, p0, LP2/f;->i:LP2/h;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {v1}, LP2/h;->b()V

    iget-boolean v2, v1, LP2/h;->j:Z

    if-eqz v2, :cond_0

    invoke-virtual {v1}, LP2/h;->a()V

    goto :goto_0

    :cond_0
    iget v2, v1, LP2/h;->g:I

    const-string v3, "toHexString(this)"

    if-eq v2, v0, :cond_2

    const/4 v4, 0x2

    if-ne v2, v4, :cond_1

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/net/ProtocolException;

    sget-object v1, LD2/c;->a:[B

    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "Unknown opcode: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    :goto_1
    iget-boolean v4, v1, LP2/h;->f:Z

    if-nez v4, :cond_e

    iget-wide v4, v1, LP2/h;->h:J

    const-wide/16 v6, 0x0

    cmp-long v8, v4, v6

    iget-object v9, v1, LP2/h;->m:LQ2/h;

    if-lez v8, :cond_3

    iget-object v8, v1, LP2/h;->b:LQ2/r;

    invoke-virtual {v8, v9, v4, v5}, LQ2/r;->k(LQ2/h;J)V

    :cond_3
    iget-boolean v4, v1, LP2/h;->i:Z

    if-nez v4, :cond_7

    :goto_2
    iget-boolean v4, v1, LP2/h;->f:Z

    if-nez v4, :cond_5

    invoke-virtual {v1}, LP2/h;->b()V

    iget-boolean v4, v1, LP2/h;->j:Z

    if-nez v4, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {v1}, LP2/h;->a()V

    goto :goto_2

    :cond_5
    :goto_3
    iget v4, v1, LP2/h;->g:I

    if-nez v4, :cond_6

    goto :goto_1

    :cond_6
    new-instance v0, Ljava/net/ProtocolException;

    iget v1, v1, LP2/h;->g:I

    sget-object v2, LD2/c;->a:[B

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "Expected continuation opcode. Got: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    iget-boolean v3, v1, LP2/h;->k:Z

    if-eqz v3, :cond_c

    iget-object v3, v1, LP2/h;->n:LP2/a;

    if-nez v3, :cond_8

    new-instance v3, LP2/a;

    iget-boolean v4, v1, LP2/h;->e:Z

    invoke-direct {v3, v0, v4}, LP2/a;-><init>(IZ)V

    iput-object v3, v1, LP2/h;->n:LP2/a;

    :cond_8
    iget-object v4, v3, LP2/a;->d:LQ2/h;

    iget-wide v10, v4, LQ2/h;->c:J

    cmp-long v5, v10, v6

    if-nez v5, :cond_b

    iget-object v5, v3, LP2/a;->e:Ljava/lang/Object;

    check-cast v5, Ljava/util/zip/Inflater;

    iget-boolean v6, v3, LP2/a;->c:Z

    if-eqz v6, :cond_9

    invoke-virtual {v5}, Ljava/util/zip/Inflater;->reset()V

    :cond_9
    invoke-virtual {v4, v9}, LQ2/h;->y(LQ2/x;)V

    const v6, 0xffff

    invoke-virtual {v4, v6}, LQ2/h;->B(I)V

    invoke-virtual {v5}, Ljava/util/zip/Inflater;->getBytesRead()J

    move-result-wide v6

    iget-wide v10, v4, LQ2/h;->c:J

    add-long/2addr v6, v10

    :cond_a
    iget-object v4, v3, LP2/a;->f:Ljava/io/Closeable;

    check-cast v4, LQ2/n;

    const-wide v10, 0x7fffffffffffffffL

    invoke-virtual {v4, v9, v10, v11}, LQ2/n;->a(LQ2/h;J)J

    invoke-virtual {v5}, Ljava/util/zip/Inflater;->getBytesRead()J

    move-result-wide v10

    cmp-long v4, v10, v6

    if-ltz v4, :cond_a

    goto :goto_4

    :cond_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Failed requirement."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_c
    :goto_4
    iget-object v1, v1, LP2/h;->c:LP2/f;

    iget-object v1, v1, LP2/f;->a:LB/a;

    if-ne v2, v0, :cond_d

    invoke-virtual {v9}, LQ2/h;->r()Ljava/lang/String;

    move-result-object v2

    iget-object v1, v1, LB/a;->c:Ljava/lang/Object;

    check-cast v1, LM1/c;

    invoke-static {v1, v2}, LM1/c;->a(LM1/c;Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_d
    iget-wide v2, v9, LQ2/h;->c:J

    invoke-virtual {v9, v2, v3}, LQ2/h;->m(J)LQ2/k;

    move-result-object v2

    const-string v3, "bytes"

    invoke-static {v3, v2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2}, LQ2/k;->j()Ljava/lang/String;

    move-result-object v2

    iget-object v1, v1, LB/a;->c:Ljava/lang/Object;

    check-cast v1, LM1/c;

    invoke-static {v1, v2}, LM1/c;->a(LM1/c;Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_e
    new-instance v0, Ljava/io/IOException;

    const-string v1, "closed"

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_f
    return-void
.end method

.method public final f()V
    .locals 4

    sget-object v0, LD2/c;->a:[B

    iget-object v0, p0, LP2/f;->h:LP2/e;

    if-eqz v0, :cond_0

    iget-object v1, p0, LP2/f;->k:LF2/c;

    const-wide/16 v2, 0x0

    invoke-virtual {v1, v0, v2, v3}, LF2/c;->c(LF2/a;J)V

    :cond_0
    return-void
.end method

.method public final g(Ljava/lang/String;)Z
    .locals 8

    const-string v0, "text"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, LQ2/k;->e:LQ2/k;

    invoke-static {p1}, LU0/e;->k(Ljava/lang/String;)LQ2/k;

    move-result-object p1

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LP2/f;->t:Z

    const/4 v1, 0x0

    if-nez v0, :cond_2

    iget-boolean v0, p0, LP2/f;->q:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-wide v2, p0, LP2/f;->p:J

    iget-object v0, p1, LQ2/k;->b:[B

    array-length v4, v0

    int-to-long v4, v4

    add-long/2addr v4, v2

    const-wide/32 v6, 0x1000000

    cmp-long v4, v4, v6

    if-lez v4, :cond_1

    const/16 p1, 0x3e9

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, LP2/f;->b(ILjava/lang/String;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :try_start_1
    array-length v0, v0

    int-to-long v0, v0

    add-long/2addr v2, v0

    iput-wide v2, p0, LP2/f;->p:J

    iget-object v0, p0, LP2/f;->o:Ljava/util/ArrayDeque;

    new-instance v1, LP2/d;

    invoke-direct {v1, p1}, LP2/d;-><init>(LQ2/k;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0}, LP2/f;->f()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    const/4 v1, 0x1

    goto :goto_1

    :cond_2
    :goto_0
    monitor-exit p0

    :goto_1
    return v1

    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public final h()Z
    .locals 12

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LP2/f;->t:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    monitor-exit p0

    return v1

    :cond_0
    :try_start_1
    iget-object v0, p0, LP2/f;->j:LP2/i;

    iget-object v2, p0, LP2/f;->n:Ljava/util/ArrayDeque;

    invoke-virtual {v2}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, -0x1

    if-nez v2, :cond_4

    iget-object v5, p0, LP2/f;->o:Ljava/util/ArrayDeque;

    invoke-virtual {v5}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v5

    instance-of v6, v5, LP2/c;

    if-eqz v6, :cond_2

    iget v1, p0, LP2/f;->r:I

    iget-object v6, p0, LP2/f;->s:Ljava/lang/String;

    if-eq v1, v4, :cond_1

    iget-object v4, p0, LP2/f;->m:LG2/l;

    iput-object v3, p0, LP2/f;->m:LG2/l;

    iget-object v7, p0, LP2/f;->i:LP2/h;

    iput-object v3, p0, LP2/f;->i:LP2/h;

    iget-object v8, p0, LP2/f;->j:LP2/i;

    iput-object v3, p0, LP2/f;->j:LP2/i;

    iget-object v9, p0, LP2/f;->k:LF2/c;

    invoke-virtual {v9}, LF2/c;->e()V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_7

    :cond_1
    move-object v4, v5

    check-cast v4, LP2/c;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, p0, LP2/f;->k:LF2/c;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v8, p0, LP2/f;->l:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, " cancel"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    sget-object v8, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/32 v9, 0xea60

    invoke-virtual {v8, v9, v10}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v8

    new-instance v10, LP2/e;

    invoke-direct {v10, v7, p0}, LP2/e;-><init>(Ljava/lang/String;LP2/f;)V

    invoke-virtual {v4, v10, v8, v9}, LF2/c;->c(LF2/a;J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object v4, v3

    move-object v7, v4

    move-object v8, v7

    goto :goto_1

    :cond_2
    if-nez v5, :cond_3

    monitor-exit p0

    return v1

    :cond_3
    move-object v6, v3

    :goto_0
    move-object v7, v6

    move-object v8, v7

    move v1, v4

    move-object v4, v8

    goto :goto_1

    :cond_4
    move-object v5, v3

    move-object v6, v5

    goto :goto_0

    :goto_1
    monitor-exit p0

    const/4 v9, 0x1

    if-eqz v2, :cond_5

    :try_start_2
    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    check-cast v2, LQ2/k;

    const/16 v1, 0xa

    invoke-virtual {v0, v1, v2}, LP2/i;->a(ILQ2/k;)V

    goto/16 :goto_5

    :catchall_1
    move-exception v0

    goto/16 :goto_6

    :cond_5
    instance-of v2, v5, LP2/d;

    if-eqz v2, :cond_6

    check-cast v5, LP2/d;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v5, LP2/d;->a:LQ2/k;

    invoke-virtual {v0, v1}, LP2/i;->b(LQ2/k;)V

    monitor-enter p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    iget-wide v0, p0, LP2/f;->p:J

    iget-object v2, v5, LP2/d;->a:LQ2/k;

    iget-object v2, v2, LQ2/k;->b:[B

    array-length v2, v2

    int-to-long v2, v2

    sub-long/2addr v0, v2

    iput-wide v0, p0, LP2/f;->p:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    monitor-exit p0

    goto/16 :goto_5

    :catchall_2
    move-exception v0

    monitor-exit p0

    throw v0

    :cond_6
    instance-of v2, v5, LP2/c;

    if-eqz v2, :cond_11

    check-cast v5, LP2/c;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget v2, v5, LP2/c;->a:I

    iget-object v5, v5, LP2/c;->b:LQ2/k;

    sget-object v10, LQ2/k;->e:LQ2/k;

    const/16 v10, 0x3e8

    if-lt v2, v10, :cond_9

    const/16 v10, 0x1388

    if-lt v2, v10, :cond_7

    goto :goto_3

    :cond_7
    const/16 v10, 0x3ec

    if-gt v10, v2, :cond_8

    const/16 v10, 0x3ef

    if-ge v2, v10, :cond_8

    goto :goto_2

    :cond_8
    const/16 v10, 0x3f7

    if-gt v10, v2, :cond_a

    const/16 v10, 0xbb8

    if-ge v2, v10, :cond_a

    :goto_2
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v10, "Code "

    invoke-direct {v3, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, " is reserved and may not be used."

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_4

    :cond_9
    :goto_3
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v10, "Code must be in range [1000,5000): "

    invoke-direct {v3, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_a
    :goto_4
    if-nez v3, :cond_10

    new-instance v3, LQ2/h;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v3, v2}, LQ2/h;->C(I)V

    if-eqz v5, :cond_b

    invoke-virtual {v3, v5}, LQ2/h;->w(LQ2/k;)V

    :cond_b
    iget-wide v10, v3, LQ2/h;->c:J

    invoke-virtual {v3, v10, v11}, LQ2/h;->m(J)LQ2/k;

    move-result-object v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    const/16 v3, 0x8

    :try_start_5
    invoke-virtual {v0, v3, v2}, LP2/i;->a(ILQ2/k;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    :try_start_6
    iput-boolean v9, v0, LP2/i;->i:Z

    if-eqz v4, :cond_c

    iget-object v0, p0, LP2/f;->a:LB/a;

    invoke-static {v6}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {v0, p0, v1, v6}, LB/a;->q(LP2/f;ILjava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :cond_c
    :goto_5
    if-eqz v4, :cond_d

    invoke-static {v4}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_d
    if-eqz v7, :cond_e

    invoke-static {v7}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_e
    if-eqz v8, :cond_f

    invoke-static {v8}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_f
    return v9

    :catchall_3
    move-exception v1

    :try_start_7
    iput-boolean v9, v0, LP2/i;->i:Z

    throw v1

    :cond_10
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_11
    new-instance v0, Ljava/lang/AssertionError;

    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :goto_6
    if-eqz v4, :cond_12

    invoke-static {v4}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_12
    if-eqz v7, :cond_13

    invoke-static {v7}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_13
    if-eqz v8, :cond_14

    invoke-static {v8}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_14
    throw v0

    :goto_7
    monitor-exit p0

    throw v0
.end method
