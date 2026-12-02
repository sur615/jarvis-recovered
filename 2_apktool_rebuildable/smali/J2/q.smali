.class public final LJ2/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LH2/e;


# static fields
.field public static final g:Ljava/util/List;

.field public static final h:Ljava/util/List;


# instance fields
.field public final a:LG2/m;

.field public final b:LH2/g;

.field public final c:LJ2/p;

.field public volatile d:LJ2/x;

.field public final e:LC2/u;

.field public volatile f:Z


# direct methods
.method static constructor <clinit>()V
    .locals 12

    const-string v8, ":method"

    const-string v9, ":path"

    const-string v0, "connection"

    const-string v1, "host"

    const-string v2, "keep-alive"

    const-string v3, "proxy-connection"

    const-string v4, "te"

    const-string v5, "transfer-encoding"

    const-string v6, "encoding"

    const-string v7, "upgrade"

    const-string v10, ":scheme"

    const-string v11, ":authority"

    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LD2/c;->l([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LJ2/q;->g:Ljava/util/List;

    const-string v5, "te"

    const-string v6, "transfer-encoding"

    const-string v1, "connection"

    const-string v2, "host"

    const-string v3, "keep-alive"

    const-string v4, "proxy-connection"

    const-string v7, "encoding"

    const-string v8, "upgrade"

    filled-new-array/range {v1 .. v8}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LD2/c;->l([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LJ2/q;->h:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(LC2/t;LG2/m;LH2/g;LJ2/p;)V
    .locals 1

    const-string v0, "client"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "connection"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "http2Connection"

    invoke-static {v0, p4}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LJ2/q;->a:LG2/m;

    iput-object p3, p0, LJ2/q;->b:LH2/g;

    iput-object p4, p0, LJ2/q;->c:LJ2/p;

    sget-object p2, LC2/u;->g:LC2/u;

    iget-object p1, p1, LC2/t;->s:Ljava/util/List;

    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    sget-object p2, LC2/u;->f:LC2/u;

    :goto_0
    iput-object p2, p0, LJ2/q;->e:LC2/u;

    return-void
.end method


# virtual methods
.method public final a(LC2/w;)J
    .locals 2

    invoke-static {p1}, LH2/f;->a(LC2/w;)Z

    move-result v0

    if-nez v0, :cond_0

    const-wide/16 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-static {p1}, LD2/c;->k(LC2/w;)J

    move-result-wide v0

    :goto_0
    return-wide v0
.end method

.method public final b(LC2/w;)LQ2/x;
    .locals 0

    iget-object p1, p0, LJ2/q;->d:LJ2/x;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LJ2/x;->i:LJ2/v;

    return-object p1
.end method

.method public final c(LI1/g;J)LQ2/v;
    .locals 0

    iget-object p1, p0, LJ2/q;->d:LJ2/x;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {p1}, LJ2/x;->f()LJ2/u;

    move-result-object p1

    return-object p1
.end method

.method public final cancel()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, LJ2/q;->f:Z

    iget-object v0, p0, LJ2/q;->d:LJ2/x;

    if-eqz v0, :cond_0

    const/16 v1, 0x9

    invoke-virtual {v0, v1}, LJ2/x;->e(I)V

    :cond_0
    return-void
.end method

.method public final d()V
    .locals 1

    iget-object v0, p0, LJ2/q;->d:LJ2/x;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, LJ2/x;->f()LJ2/u;

    move-result-object v0

    invoke-virtual {v0}, LJ2/u;->close()V

    return-void
.end method

.method public final e()V
    .locals 1

    iget-object v0, p0, LJ2/q;->c:LJ2/p;

    invoke-virtual {v0}, LJ2/p;->flush()V

    return-void
.end method

.method public final f(LI1/g;)V
    .locals 11

    iget-object v0, p0, LJ2/q;->d:LJ2/x;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p1, LI1/g;->e:Ljava/lang/Object;

    check-cast v2, LC2/n;

    invoke-virtual {v2}, LC2/n;->size()I

    move-result v3

    add-int/lit8 v3, v3, 0x4

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v3, LJ2/b;

    sget-object v4, LJ2/b;->f:LQ2/k;

    iget-object v5, p1, LI1/g;->d:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    invoke-direct {v3, v4, v5}, LJ2/b;-><init>(LQ2/k;Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v3, LJ2/b;

    sget-object v4, LJ2/b;->g:LQ2/k;

    const-string v5, "url"

    iget-object v6, p1, LI1/g;->c:Ljava/lang/Object;

    check-cast v6, LC2/p;

    invoke-static {v5, v6}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v6}, LC2/p;->b()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v6}, LC2/p;->d()Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_1

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v5, 0x3f

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    :cond_1
    invoke-direct {v3, v4, v5}, LJ2/b;-><init>(LQ2/k;Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "Host"

    iget-object p1, p1, LI1/g;->e:Ljava/lang/Object;

    check-cast p1, LC2/n;

    invoke-virtual {p1, v3}, LC2/n;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    new-instance v3, LJ2/b;

    sget-object v4, LJ2/b;->i:LQ2/k;

    invoke-direct {v3, v4, p1}, LJ2/b;-><init>(LQ2/k;Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    new-instance p1, LJ2/b;

    sget-object v3, LJ2/b;->h:LQ2/k;

    iget-object v4, v6, LC2/p;->a:Ljava/lang/String;

    invoke-direct {p1, v3, v4}, LJ2/b;-><init>(LQ2/k;Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, LC2/n;->size()I

    move-result p1

    move v3, v0

    :goto_0
    if-ge v3, p1, :cond_5

    invoke-virtual {v2, v3}, LC2/n;->g(I)Ljava/lang/String;

    move-result-object v4

    sget-object v5, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v6, "US"

    const-string v7, "this as java.lang.String).toLowerCase(locale)"

    invoke-static {v5, v6, v4, v5, v7}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    sget-object v5, LJ2/q;->g:Ljava/util/List;

    invoke-interface {v5, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    const-string v5, "te"

    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-virtual {v2, v3}, LC2/n;->i(I)Ljava/lang/String;

    move-result-object v5

    const-string v6, "trailers"

    invoke-static {v5, v6}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    :cond_3
    new-instance v5, LJ2/b;

    invoke-virtual {v2, v3}, LC2/n;->i(I)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v5, v4, v6}, LJ2/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_4
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_5
    iget-object p1, p0, LJ2/q;->c:LJ2/p;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    xor-int/lit8 v0, v0, 0x1

    iget-object v2, p1, LJ2/p;->y:LJ2/y;

    monitor-enter v2

    :try_start_0
    monitor-enter p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget v3, p1, LJ2/p;->f:I

    const v4, 0x3fffffff    # 1.9999999f

    if-le v3, v4, :cond_6

    const/16 v3, 0x8

    invoke-virtual {p1, v3}, LJ2/p;->g(I)V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_2

    :cond_6
    :goto_1
    iget-boolean v3, p1, LJ2/p;->g:Z

    if-nez v3, :cond_9

    iget v3, p1, LJ2/p;->f:I

    add-int/lit8 v4, v3, 0x2

    iput v4, p1, LJ2/p;->f:I

    new-instance v10, LJ2/x;

    const/4 v9, 0x0

    const/4 v8, 0x0

    move-object v4, v10

    move v5, v3

    move-object v6, p1

    move v7, v0

    invoke-direct/range {v4 .. v9}, LJ2/x;-><init>(ILJ2/p;ZZLC2/n;)V

    invoke-virtual {v10}, LJ2/x;->h()Z

    move-result v4

    if-eqz v4, :cond_7

    iget-object v4, p1, LJ2/p;->c:Ljava/util/LinkedHashMap;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v4, v5, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_7
    :try_start_2
    monitor-exit p1

    iget-object v4, p1, LJ2/p;->y:LJ2/y;

    invoke-virtual {v4, v0, v3, v1}, LJ2/y;->k(ZILjava/util/ArrayList;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit v2

    iget-object p1, p1, LJ2/p;->y:LJ2/y;

    invoke-virtual {p1}, LJ2/y;->flush()V

    iput-object v10, p0, LJ2/q;->d:LJ2/x;

    iget-boolean p1, p0, LJ2/q;->f:Z

    if-nez p1, :cond_8

    iget-object p1, p0, LJ2/q;->d:LJ2/x;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LJ2/x;->k:LJ2/w;

    iget-object v0, p0, LJ2/q;->b:LH2/g;

    iget v0, v0, LH2/g;->g:I

    int-to-long v0, v0

    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p1, v0, v1, v2}, LQ2/z;->g(JLjava/util/concurrent/TimeUnit;)LQ2/z;

    iget-object p1, p0, LJ2/q;->d:LJ2/x;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LJ2/x;->l:LJ2/w;

    iget-object v0, p0, LJ2/q;->b:LH2/g;

    iget v0, v0, LH2/g;->h:I

    int-to-long v0, v0

    invoke-virtual {p1, v0, v1, v2}, LQ2/z;->g(JLjava/util/concurrent/TimeUnit;)LQ2/z;

    return-void

    :cond_8
    iget-object p1, p0, LJ2/q;->d:LJ2/x;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const/16 v0, 0x9

    invoke-virtual {p1, v0}, LJ2/x;->e(I)V

    new-instance p1, Ljava/io/IOException;

    const-string v0, "Canceled"

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :catchall_1
    move-exception p1

    goto :goto_3

    :cond_9
    :try_start_3
    new-instance v0, LJ2/a;

    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_2
    :try_start_4
    monitor-exit p1

    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_3
    monitor-exit v2

    throw p1
.end method

.method public final g(Z)LC2/v;
    .locals 11

    iget-object v0, p0, LJ2/q;->d:LJ2/x;

    if-eqz v0, :cond_8

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, LJ2/x;->k:LJ2/w;

    invoke-virtual {v1}, LQ2/f;->i()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :goto_0
    :try_start_1
    iget-object v1, v0, LJ2/x;->g:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    iget v1, v0, LJ2/x;->m:I

    if-nez v1, :cond_0

    invoke-virtual {v0}, LJ2/x;->k()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :cond_0
    :try_start_2
    iget-object v1, v0, LJ2/x;->k:LJ2/w;

    invoke-virtual {v1}, LJ2/w;->l()V

    iget-object v1, v0, LJ2/x;->g:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_6

    iget-object v1, v0, LJ2/x;->g:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    move-result-object v1

    const-string v2, "headersQueue.removeFirst()"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v1, LC2/n;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit v0

    iget-object v0, p0, LJ2/q;->e:LC2/u;

    const-string v2, "protocol"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0x14

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1}, LC2/n;->size()I

    move-result v3

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v7, v4

    move v6, v5

    :goto_1
    if-ge v6, v3, :cond_3

    invoke-virtual {v1, v6}, LC2/n;->g(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v6}, LC2/n;->i(I)Ljava/lang/String;

    move-result-object v9

    const-string v10, ":status"

    invoke-static {v8, v10}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_1

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "HTTP/1.1 "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, La/a;->K(Ljava/lang/String;)LF/d;

    move-result-object v7

    goto :goto_2

    :cond_1
    sget-object v10, LJ2/q;->h:Ljava/util/List;

    invoke-interface {v10, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_2

    const-string v10, "name"

    invoke-static {v10, v8}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v10, "value"

    invoke-static {v10, v9}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v9}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_2
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_3
    if-eqz v7, :cond_5

    new-instance v1, LC2/v;

    invoke-direct {v1}, LC2/v;-><init>()V

    iput-object v0, v1, LC2/v;->b:LC2/u;

    iget v0, v7, LF/d;->b:I

    iput v0, v1, LC2/v;->c:I

    iget-object v0, v7, LF/d;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iput-object v0, v1, LC2/v;->d:Ljava/lang/String;

    new-array v0, v5, [Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    new-instance v2, LC2/m;

    invoke-direct {v2}, LC2/m;-><init>()V

    iget-object v3, v2, LC2/m;->a:Ljava/util/ArrayList;

    invoke-static {v3, v0}, LY1/o;->m0(Ljava/util/Collection;[Ljava/lang/Object;)V

    iput-object v2, v1, LC2/v;->f:LC2/m;

    if-eqz p1, :cond_4

    iget p1, v1, LC2/v;->c:I

    const/16 v0, 0x64

    if-ne p1, v0, :cond_4

    goto :goto_3

    :cond_4
    move-object v4, v1

    :goto_3
    return-object v4

    :cond_5
    new-instance p1, Ljava/net/ProtocolException;

    const-string v0, "Expected \':status\' header not present"

    invoke-direct {p1, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p1

    :catchall_1
    move-exception p1

    goto :goto_6

    :cond_6
    :try_start_3
    iget-object p1, v0, LJ2/x;->n:Ljava/io/IOException;

    if-eqz p1, :cond_7

    goto :goto_4

    :cond_7
    new-instance p1, LJ2/D;

    iget v1, v0, LJ2/x;->m:I

    invoke-static {v1}, LC1/a;->x(I)V

    invoke-direct {p1, v1}, LJ2/D;-><init>(I)V

    :goto_4
    throw p1

    :goto_5
    iget-object v1, v0, LJ2/x;->k:LJ2/w;

    invoke-virtual {v1}, LJ2/w;->l()V

    throw p1

    :goto_6
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw p1

    :cond_8
    new-instance p1, Ljava/io/IOException;

    const-string v0, "stream wasn\'t created"

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final h()LG2/m;
    .locals 1

    iget-object v0, p0, LJ2/q;->a:LG2/m;

    return-object v0
.end method
