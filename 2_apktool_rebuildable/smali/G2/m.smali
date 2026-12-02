.class public final LG2/m;
.super LJ2/h;
.source "SourceFile"


# instance fields
.field public final b:LC2/y;

.field public c:Ljava/net/Socket;

.field public d:Ljava/net/Socket;

.field public e:LC2/l;

.field public f:LC2/u;

.field public g:LJ2/p;

.field public h:LQ2/r;

.field public i:LQ2/q;

.field public j:Z

.field public k:Z

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public final p:Ljava/util/ArrayList;

.field public q:J


# direct methods
.method public constructor <init>(LG2/n;LC2/y;)V
    .locals 1

    const-string v0, "connectionPool"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "route"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LG2/m;->b:LC2/y;

    const/4 p1, 0x1

    iput p1, p0, LG2/m;->o:I

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LG2/m;->p:Ljava/util/ArrayList;

    const-wide p1, 0x7fffffffffffffffL

    iput-wide p1, p0, LG2/m;->q:J

    return-void
.end method

.method public static d(LC2/t;LC2/y;Ljava/io/IOException;)V
    .locals 3

    const-string v0, "client"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "failedRoute"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "failure"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p1, LC2/y;->b:Ljava/net/Proxy;

    invoke-virtual {v0}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v0

    sget-object v1, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    if-eq v0, v1, :cond_0

    iget-object v0, p1, LC2/y;->a:LC2/a;

    iget-object v1, v0, LC2/a;->g:Ljava/net/ProxySelector;

    iget-object v0, v0, LC2/a;->h:LC2/p;

    invoke-virtual {v0}, LC2/p;->g()Ljava/net/URI;

    move-result-object v0

    iget-object v2, p1, LC2/y;->b:Ljava/net/Proxy;

    invoke-virtual {v2}, Ljava/net/Proxy;->address()Ljava/net/SocketAddress;

    move-result-object v2

    invoke-virtual {v1, v0, v2, p2}, Ljava/net/ProxySelector;->connectFailed(Ljava/net/URI;Ljava/net/SocketAddress;Ljava/io/IOException;)V

    :cond_0
    iget-object p0, p0, LC2/t;->B:LB/a;

    monitor-enter p0

    :try_start_0
    iget-object p2, p0, LB/a;->c:Ljava/lang/Object;

    check-cast p2, Ljava/util/LinkedHashSet;

    invoke-interface {p2, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method


# virtual methods
.method public final declared-synchronized a(LJ2/p;LJ2/C;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "connection"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "settings"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget p1, p2, LJ2/C;->a:I

    and-int/lit8 p1, p1, 0x10

    if-eqz p1, :cond_0

    iget-object p1, p2, LJ2/C;->b:[I

    const/4 p2, 0x4

    aget p1, p1, p2

    goto :goto_0

    :cond_0
    const p1, 0x7fffffff

    :goto_0
    iput p1, p0, LG2/m;->o:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final b(LJ2/x;)V
    .locals 2

    const/16 v0, 0x8

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, LJ2/x;->c(ILjava/io/IOException;)V

    return-void
.end method

.method public final c(IIIIZLG2/j;)V
    .locals 7

    const-string v0, "inetSocketAddress"

    const-string v1, "call"

    invoke-static {v1, p6}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, p0, LG2/m;->f:LC2/u;

    if-nez v1, :cond_e

    iget-object v1, p0, LG2/m;->b:LC2/y;

    iget-object v1, v1, LC2/y;->a:LC2/a;

    iget-object v1, v1, LC2/a;->j:Ljava/util/List;

    new-instance v2, LG2/b;

    invoke-direct {v2, v1}, LG2/b;-><init>(Ljava/util/List;)V

    iget-object v3, p0, LG2/m;->b:LC2/y;

    iget-object v3, v3, LC2/y;->a:LC2/a;

    iget-object v4, v3, LC2/a;->c:Ljavax/net/ssl/SSLSocketFactory;

    if-nez v4, :cond_2

    sget-object v3, LC2/i;->f:LC2/i;

    invoke-interface {v1, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LG2/m;->b:LC2/y;

    iget-object v1, v1, LC2/y;->a:LC2/a;

    iget-object v1, v1, LC2/a;->h:LC2/p;

    iget-object v1, v1, LC2/p;->d:Ljava/lang/String;

    sget-object v3, LK2/n;->a:LK2/n;

    sget-object v3, LK2/n;->a:LK2/n;

    invoke-virtual {v3, v1}, LK2/n;->h(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, LG2/o;

    new-instance p2, Ljava/net/UnknownServiceException;

    const-string p3, "CLEARTEXT communication to "

    const-string p4, " not permitted by network security policy"

    invoke-static {p3, v1, p4}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, LG2/o;-><init>(Ljava/io/IOException;)V

    throw p1

    :cond_1
    new-instance p1, LG2/o;

    new-instance p2, Ljava/net/UnknownServiceException;

    const-string p3, "CLEARTEXT communication not enabled for client"

    invoke-direct {p2, p3}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, LG2/o;-><init>(Ljava/io/IOException;)V

    throw p1

    :cond_2
    iget-object v1, v3, LC2/a;->i:Ljava/util/List;

    sget-object v3, LC2/u;->g:LC2/u;

    invoke-interface {v1, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    :goto_0
    const/4 v1, 0x0

    move-object v3, v1

    :goto_1
    const/4 v4, 0x1

    :try_start_0
    iget-object v5, p0, LG2/m;->b:LC2/y;

    iget-object v6, v5, LC2/y;->a:LC2/a;

    iget-object v6, v6, LC2/a;->c:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz v6, :cond_3

    iget-object v5, v5, LC2/y;->b:Ljava/net/Proxy;

    invoke-virtual {v5}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v5

    sget-object v6, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;

    if-ne v5, v6, :cond_3

    move v5, v4

    goto :goto_2

    :cond_3
    const/4 v5, 0x0

    :goto_2
    if-eqz v5, :cond_4

    invoke-virtual {p0, p1, p2, p3, p6}, LG2/m;->f(IIILG2/j;)V

    iget-object v5, p0, LG2/m;->c:Ljava/net/Socket;

    if-nez v5, :cond_5

    goto :goto_3

    :catch_0
    move-exception v5

    goto :goto_5

    :cond_4
    invoke-virtual {p0, p1, p2, p6}, LG2/m;->e(IILG2/j;)V

    :cond_5
    invoke-virtual {p0, v2, p4, p6}, LG2/m;->g(LG2/b;ILG2/j;)V

    iget-object v5, p0, LG2/m;->b:LC2/y;

    iget-object v5, v5, LC2/y;->c:Ljava/net/InetSocketAddress;

    invoke-static {v0, v5}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_3
    iget-object p1, p0, LG2/m;->b:LC2/y;

    iget-object p2, p1, LC2/y;->a:LC2/a;

    iget-object p2, p2, LC2/a;->c:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz p2, :cond_7

    iget-object p1, p1, LC2/y;->b:Ljava/net/Proxy;

    invoke-virtual {p1}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object p1

    sget-object p2, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;

    if-ne p1, p2, :cond_7

    iget-object p1, p0, LG2/m;->c:Ljava/net/Socket;

    if-eqz p1, :cond_6

    goto :goto_4

    :cond_6
    new-instance p1, LG2/o;

    new-instance p2, Ljava/net/ProtocolException;

    const-string p3, "Too many tunnel connections attempted: 21"

    invoke-direct {p2, p3}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, LG2/o;-><init>(Ljava/io/IOException;)V

    throw p1

    :cond_7
    :goto_4
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide p1

    iput-wide p1, p0, LG2/m;->q:J

    return-void

    :goto_5
    iget-object v6, p0, LG2/m;->d:Ljava/net/Socket;

    if-eqz v6, :cond_8

    invoke-static {v6}, LD2/c;->d(Ljava/net/Socket;)V

    :cond_8
    iget-object v6, p0, LG2/m;->c:Ljava/net/Socket;

    if-eqz v6, :cond_9

    invoke-static {v6}, LD2/c;->d(Ljava/net/Socket;)V

    :cond_9
    iput-object v1, p0, LG2/m;->d:Ljava/net/Socket;

    iput-object v1, p0, LG2/m;->c:Ljava/net/Socket;

    iput-object v1, p0, LG2/m;->h:LQ2/r;

    iput-object v1, p0, LG2/m;->i:LQ2/q;

    iput-object v1, p0, LG2/m;->e:LC2/l;

    iput-object v1, p0, LG2/m;->f:LC2/u;

    iput-object v1, p0, LG2/m;->g:LJ2/p;

    iput v4, p0, LG2/m;->o:I

    iget-object v6, p0, LG2/m;->b:LC2/y;

    iget-object v6, v6, LC2/y;->c:Ljava/net/InetSocketAddress;

    invoke-static {v0, v6}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    if-nez v3, :cond_a

    new-instance v3, LG2/o;

    invoke-direct {v3, v5}, LG2/o;-><init>(Ljava/io/IOException;)V

    goto :goto_6

    :cond_a
    iget-object v6, v3, LG2/o;->b:Ljava/io/IOException;

    invoke-static {v6, v5}, LK2/l;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    iput-object v5, v3, LG2/o;->c:Ljava/io/IOException;

    :goto_6
    if-eqz p5, :cond_c

    iput-boolean v4, v2, LG2/b;->d:Z

    iget-boolean v4, v2, LG2/b;->c:Z

    if-eqz v4, :cond_c

    instance-of v4, v5, Ljava/net/ProtocolException;

    if-nez v4, :cond_c

    instance-of v4, v5, Ljava/io/InterruptedIOException;

    if-nez v4, :cond_c

    instance-of v4, v5, Ljavax/net/ssl/SSLHandshakeException;

    if-eqz v4, :cond_b

    invoke-virtual {v5}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    instance-of v4, v4, Ljava/security/cert/CertificateException;

    if-nez v4, :cond_c

    :cond_b
    instance-of v4, v5, Ljavax/net/ssl/SSLPeerUnverifiedException;

    if-nez v4, :cond_c

    instance-of v4, v5, Ljavax/net/ssl/SSLException;

    if-eqz v4, :cond_c

    goto/16 :goto_1

    :cond_c
    throw v3

    :cond_d
    new-instance p1, LG2/o;

    new-instance p2, Ljava/net/UnknownServiceException;

    const-string p3, "H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"

    invoke-direct {p2, p3}, Ljava/net/UnknownServiceException;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, LG2/o;-><init>(Ljava/io/IOException;)V

    throw p1

    :cond_e
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "already connected"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final e(IILG2/j;)V
    .locals 4

    iget-object v0, p0, LG2/m;->b:LC2/y;

    iget-object v1, v0, LC2/y;->b:Ljava/net/Proxy;

    iget-object v0, v0, LC2/y;->a:LC2/a;

    invoke-virtual {v1}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v2

    if-nez v2, :cond_0

    const/4 v2, -0x1

    goto :goto_0

    :cond_0
    sget-object v3, LG2/k;->a:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v3, v2

    :goto_0
    const/4 v3, 0x1

    if-eq v2, v3, :cond_1

    const/4 v3, 0x2

    if-eq v2, v3, :cond_1

    new-instance v0, Ljava/net/Socket;

    invoke-direct {v0, v1}, Ljava/net/Socket;-><init>(Ljava/net/Proxy;)V

    goto :goto_1

    :cond_1
    iget-object v0, v0, LC2/a;->b:Ljavax/net/SocketFactory;

    invoke-virtual {v0}, Ljavax/net/SocketFactory;->createSocket()Ljava/net/Socket;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    :goto_1
    iput-object v0, p0, LG2/m;->c:Ljava/net/Socket;

    iget-object v1, p0, LG2/m;->b:LC2/y;

    iget-object v1, v1, LC2/y;->c:Ljava/net/InetSocketAddress;

    const-string v2, "call"

    invoke-static {v2, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p3, "inetSocketAddress"

    invoke-static {p3, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, p2}, Ljava/net/Socket;->setSoTimeout(I)V

    :try_start_0
    sget-object p2, LK2/n;->a:LK2/n;

    sget-object p2, LK2/n;->a:LK2/n;

    iget-object p3, p0, LG2/m;->b:LC2/y;

    iget-object p3, p3, LC2/y;->c:Ljava/net/InetSocketAddress;

    invoke-virtual {p2, v0, p3, p1}, LK2/n;->e(Ljava/net/Socket;Ljava/net/InetSocketAddress;I)V
    :try_end_0
    .catch Ljava/net/ConnectException; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    invoke-static {v0}, LQ2/b;->g(Ljava/net/Socket;)LQ2/e;

    move-result-object p1

    new-instance p2, LQ2/r;

    invoke-direct {p2, p1}, LQ2/r;-><init>(LQ2/x;)V

    iput-object p2, p0, LG2/m;->h:LQ2/r;

    invoke-static {v0}, LQ2/b;->f(Ljava/net/Socket;)LQ2/d;

    move-result-object p1

    new-instance p2, LQ2/q;

    invoke-direct {p2, p1}, LQ2/q;-><init>(LQ2/v;)V

    iput-object p2, p0, LG2/m;->i:LQ2/q;
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    const-string p3, "throw with null exception"

    invoke-static {p2, p3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    :goto_2
    return-void

    :cond_2
    new-instance p2, Ljava/io/IOException;

    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :catch_1
    move-exception p1

    new-instance p2, Ljava/net/ConnectException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Failed to connect to "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, LG2/m;->b:LC2/y;

    iget-object v0, v0, LC2/y;->c:Ljava/net/InetSocketAddress;

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3}, Ljava/net/ConnectException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw p2
.end method

.method public final f(IIILG2/j;)V
    .locals 9

    new-instance v0, LB/j;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LB/j;-><init>(I)V

    iget-object v1, p0, LG2/m;->b:LC2/y;

    iget-object v2, v1, LC2/y;->a:LC2/a;

    const-string v3, "url"

    iget-object v2, v2, LC2/a;->h:LC2/p;

    invoke-static {v3, v2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v2, v0, LB/j;->b:Ljava/lang/Object;

    const-string v2, "CONNECT"

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3}, LB/j;->x(Ljava/lang/String;LK2/l;)V

    iget-object v1, v1, LC2/y;->a:LC2/a;

    iget-object v2, v1, LC2/a;->h:LC2/p;

    const/4 v4, 0x1

    invoke-static {v2, v4}, LD2/c;->w(LC2/p;Z)Ljava/lang/String;

    move-result-object v2

    const-string v5, "Host"

    invoke-virtual {v0, v5, v2}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "Proxy-Connection"

    const-string v5, "Keep-Alive"

    invoke-virtual {v0, v2, v5}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "User-Agent"

    const-string v5, "okhttp/4.12.0"

    invoke-virtual {v0, v2, v5}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, LB/j;->c()LI1/g;

    move-result-object v0

    new-instance v2, LC2/m;

    invoke-direct {v2}, LC2/m;-><init>()V

    const-string v5, "Proxy-Authenticate"

    invoke-static {v5}, LS2/a;->g(Ljava/lang/String;)V

    const-string v6, "OkHttp-Preemptive"

    invoke-static {v6, v5}, LS2/a;->j(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2, v5}, LC2/m;->c(Ljava/lang/String;)V

    invoke-virtual {v2, v5, v6}, LC2/m;->a(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2}, LC2/m;->b()LC2/n;

    iget-object v2, v1, LC2/a;->f:LC2/b;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0, p1, p2, p4}, LG2/m;->e(IILG2/j;)V

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p4, "CONNECT "

    invoke-direct {p1, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p4, v0, LI1/g;->c:Ljava/lang/Object;

    check-cast p4, LC2/p;

    invoke-static {p4, v4}, LD2/c;->w(LC2/p;Z)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, " HTTP/1.1"

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object p4, p0, LG2/m;->h:LQ2/r;

    invoke-static {p4}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v2, p0, LG2/m;->i:LQ2/q;

    invoke-static {v2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v4, LG2/p;

    invoke-direct {v4, v3, p0, p4, v2}, LG2/p;-><init>(LC2/t;LG2/m;LQ2/r;LQ2/q;)V

    iget-object v3, p4, LQ2/r;->b:LQ2/x;

    invoke-interface {v3}, LQ2/x;->c()LQ2/z;

    move-result-object v3

    int-to-long v5, p2

    sget-object p2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v3, v5, v6, p2}, LQ2/z;->g(JLjava/util/concurrent/TimeUnit;)LQ2/z;

    iget-object v3, v2, LQ2/q;->b:LQ2/v;

    invoke-interface {v3}, LQ2/v;->c()LQ2/z;

    move-result-object v3

    int-to-long v5, p3

    invoke-virtual {v3, v5, v6, p2}, LQ2/z;->g(JLjava/util/concurrent/TimeUnit;)LQ2/z;

    iget-object p3, v0, LI1/g;->e:Ljava/lang/Object;

    check-cast p3, LC2/n;

    invoke-virtual {v4, p3, p1}, LG2/p;->k(LC2/n;Ljava/lang/String;)V

    invoke-virtual {v4}, LG2/p;->d()V

    const/4 p1, 0x0

    invoke-virtual {v4, p1}, LG2/p;->g(Z)LC2/v;

    move-result-object p1

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iput-object v0, p1, LC2/v;->a:LI1/g;

    invoke-virtual {p1}, LC2/v;->a()LC2/w;

    move-result-object p1

    invoke-static {p1}, LD2/c;->k(LC2/w;)J

    move-result-wide v5

    const-wide/16 v7, -0x1

    cmp-long p3, v5, v7

    if-nez p3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v4, v5, v6}, LG2/p;->j(J)LI2/e;

    move-result-object p3

    const v0, 0x7fffffff

    invoke-static {p3, v0, p2}, LD2/c;->u(LQ2/x;ILjava/util/concurrent/TimeUnit;)Z

    invoke-virtual {p3}, LI2/e;->close()V

    :goto_0
    const/16 p2, 0xc8

    iget p1, p1, LC2/w;->e:I

    if-eq p1, p2, :cond_2

    const/16 p2, 0x197

    if-ne p1, p2, :cond_1

    iget-object p1, v1, LC2/a;->f:LC2/b;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/io/IOException;

    const-string p2, "Failed to authenticate with proxy"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p2, Ljava/io/IOException;

    const-string p3, "Unexpected response code for CONNECT: "

    invoke-static {p1, p3}, LC1/a;->j(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_2
    iget-object p1, p4, LQ2/r;->c:LQ2/h;

    invoke-virtual {p1}, LQ2/h;->a()Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, v2, LQ2/q;->c:LQ2/h;

    invoke-virtual {p1}, LQ2/h;->a()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    new-instance p1, Ljava/io/IOException;

    const-string p2, "TLS tunnel buffered too many bytes!"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final g(LG2/b;ILG2/j;)V
    .locals 12

    const/4 v0, 0x2

    const/4 v1, 0x1

    iget-object v2, p0, LG2/m;->b:LC2/y;

    iget-object v2, v2, LC2/y;->a:LC2/a;

    iget-object v3, v2, LC2/a;->c:Ljavax/net/ssl/SSLSocketFactory;

    sget-object v4, LC2/u;->d:LC2/u;

    if-nez v3, :cond_1

    iget-object p1, v2, LC2/a;->i:Ljava/util/List;

    sget-object p3, LC2/u;->g:LC2/u;

    invoke-interface {p1, p3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LG2/m;->c:Ljava/net/Socket;

    iput-object p1, p0, LG2/m;->d:Ljava/net/Socket;

    iput-object p3, p0, LG2/m;->f:LC2/u;

    invoke-virtual {p0, p2}, LG2/m;->l(I)V

    return-void

    :cond_0
    iget-object p1, p0, LG2/m;->c:Ljava/net/Socket;

    iput-object p1, p0, LG2/m;->d:Ljava/net/Socket;

    iput-object v4, p0, LG2/m;->f:LC2/u;

    return-void

    :cond_1
    const-string v2, "call"

    invoke-static {v2, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p3, "Hostname "

    const-string v2, "\n              |Hostname "

    iget-object v3, p0, LG2/m;->b:LC2/y;

    iget-object v3, v3, LC2/y;->a:LC2/a;

    iget-object v5, v3, LC2/a;->c:Ljavax/net/ssl/SSLSocketFactory;

    const/4 v6, 0x0

    :try_start_0
    invoke-static {v5}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v7, p0, LG2/m;->c:Ljava/net/Socket;

    iget-object v8, v3, LC2/a;->h:LC2/p;

    iget-object v9, v8, LC2/p;->d:Ljava/lang/String;

    iget v8, v8, LC2/p;->e:I

    invoke-virtual {v5, v7, v9, v8, v1}, Ljavax/net/ssl/SSLSocketFactory;->createSocket(Ljava/net/Socket;Ljava/lang/String;IZ)Ljava/net/Socket;

    move-result-object v5

    const-string v7, "null cannot be cast to non-null type javax.net.ssl.SSLSocket"

    invoke-static {v7, v5}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v5, Ljavax/net/ssl/SSLSocket;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-virtual {p1, v5}, LG2/b;->a(Ljavax/net/ssl/SSLSocket;)LC2/i;

    move-result-object p1

    iget-boolean v7, p1, LC2/i;->b:Z

    if-eqz v7, :cond_2

    sget-object v7, LK2/n;->a:LK2/n;

    sget-object v7, LK2/n;->a:LK2/n;

    iget-object v8, v3, LC2/a;->h:LC2/p;

    iget-object v8, v8, LC2/p;->d:Ljava/lang/String;

    iget-object v9, v3, LC2/a;->i:Ljava/util/List;

    invoke-virtual {v7, v5, v8, v9}, LK2/n;->d(Ljavax/net/ssl/SSLSocket;Ljava/lang/String;Ljava/util/List;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    move-object v6, v5

    goto/16 :goto_1

    :cond_2
    :goto_0
    invoke-virtual {v5}, Ljavax/net/ssl/SSLSocket;->startHandshake()V

    invoke-virtual {v5}, Ljavax/net/ssl/SSLSocket;->getSession()Ljavax/net/ssl/SSLSession;

    move-result-object v7

    const-string v8, "sslSocketSession"

    invoke-static {v8, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7}, LK2/l;->b0(Ljavax/net/ssl/SSLSession;)LC2/l;

    move-result-object v8

    iget-object v9, v3, LC2/a;->d:Ljavax/net/ssl/HostnameVerifier;

    invoke-static {v9}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v10, v3, LC2/a;->h:LC2/p;

    iget-object v10, v10, LC2/p;->d:Ljava/lang/String;

    invoke-interface {v9, v10, v7}, Ljavax/net/ssl/HostnameVerifier;->verify(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    move-result v7

    if-nez v7, :cond_4

    invoke-virtual {v8}, LC2/l;->a()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_3

    const/4 p2, 0x0

    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Ljava/security/cert/X509Certificate;

    new-instance p2, Ljavax/net/ssl/SSLPeerUnverifiedException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v3, LC2/a;->h:LC2/p;

    iget-object v1, v1, LC2/p;->d:Ljava/lang/String;

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " not verified:\n              |    certificate: "

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v1, LC2/e;->c:LC2/e;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "sha256/"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v2, LQ2/k;->e:LQ2/k;

    invoke-virtual {p1}, Ljava/security/cert/Certificate;->getPublicKey()Ljava/security/PublicKey;

    move-result-object v2

    invoke-interface {v2}, Ljava/security/Key;->getEncoded()[B

    move-result-object v2

    const-string v3, "publicKey.encoded"

    invoke-static {v3, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v2}, LU0/e;->A([B)LQ2/k;

    move-result-object v2

    const-string v3, "SHA-256"

    invoke-virtual {v2, v3}, LQ2/k;->b(Ljava/lang/String;)LQ2/k;

    move-result-object v2

    invoke-virtual {v2}, LQ2/k;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\n              |    DN: "

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/security/cert/X509Certificate;->getSubjectDN()Ljava/security/Principal;

    move-result-object v1

    invoke-interface {v1}, Ljava/security/Principal;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\n              |    subjectAltNames: "

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v1, 0x7

    invoke-static {p1, v1}, LO2/c;->a(Ljava/security/cert/X509Certificate;I)Ljava/util/List;

    move-result-object v1

    invoke-static {p1, v0}, LO2/c;->a(Ljava/security/cert/X509Certificate;I)Ljava/util/List;

    move-result-object p1

    invoke-static {v1, p1}, LY1/i;->w0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "\n              "

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ls2/k;->v0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljavax/net/ssl/SSLPeerUnverifiedException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_3
    new-instance p1, Ljavax/net/ssl/SSLPeerUnverifiedException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p3, v3, LC2/a;->h:LC2/p;

    iget-object p3, p3, LC2/p;->d:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, " not verified (no certificates)"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljavax/net/ssl/SSLPeerUnverifiedException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    iget-object p3, v3, LC2/a;->e:LC2/e;

    invoke-static {p3}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v2, LC2/l;

    iget-object v7, v8, LC2/l;->a:LC2/z;

    iget-object v9, v8, LC2/l;->b:LC2/g;

    iget-object v10, v8, LC2/l;->c:Ljava/util/List;

    new-instance v11, LC2/d;

    invoke-direct {v11, p3, v8, v3, v1}, LC2/d;-><init>(LC2/e;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-direct {v2, v7, v9, v10, v11}, LC2/l;-><init>(LC2/z;LC2/g;Ljava/util/List;Lk2/a;)V

    iput-object v2, p0, LG2/m;->e:LC2/l;

    iget-object v1, v3, LC2/a;->h:LC2/p;

    iget-object v1, v1, LC2/p;->d:Ljava/lang/String;

    new-instance v2, LC2/k;

    invoke-direct {v2, v0, p0}, LC2/k;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p3, v1, v2}, LC2/e;->a(Ljava/lang/String;Lk2/a;)V

    iget-boolean p1, p1, LC2/i;->b:Z

    if-eqz p1, :cond_5

    sget-object p1, LK2/n;->a:LK2/n;

    sget-object p1, LK2/n;->a:LK2/n;

    invoke-virtual {p1, v5}, LK2/n;->f(Ljavax/net/ssl/SSLSocket;)Ljava/lang/String;

    move-result-object v6

    :cond_5
    iput-object v5, p0, LG2/m;->d:Ljava/net/Socket;

    invoke-static {v5}, LQ2/b;->g(Ljava/net/Socket;)LQ2/e;

    move-result-object p1

    new-instance p3, LQ2/r;

    invoke-direct {p3, p1}, LQ2/r;-><init>(LQ2/x;)V

    iput-object p3, p0, LG2/m;->h:LQ2/r;

    invoke-static {v5}, LQ2/b;->f(Ljava/net/Socket;)LQ2/d;

    move-result-object p1

    new-instance p3, LQ2/q;

    invoke-direct {p3, p1}, LQ2/q;-><init>(LQ2/v;)V

    iput-object p3, p0, LG2/m;->i:LQ2/q;

    if-eqz v6, :cond_6

    invoke-static {v6}, LK2/d;->y(Ljava/lang/String;)LC2/u;

    move-result-object v4

    :cond_6
    iput-object v4, p0, LG2/m;->f:LC2/u;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    sget-object p1, LK2/n;->a:LK2/n;

    sget-object p1, LK2/n;->a:LK2/n;

    invoke-virtual {p1, v5}, LK2/n;->a(Ljavax/net/ssl/SSLSocket;)V

    iget-object p1, p0, LG2/m;->f:LC2/u;

    sget-object p3, LC2/u;->f:LC2/u;

    if-ne p1, p3, :cond_7

    invoke-virtual {p0, p2}, LG2/m;->l(I)V

    :cond_7
    return-void

    :catchall_1
    move-exception p1

    :goto_1
    if-eqz v6, :cond_8

    sget-object p2, LK2/n;->a:LK2/n;

    sget-object p2, LK2/n;->a:LK2/n;

    invoke-virtual {p2, v6}, LK2/n;->a(Ljavax/net/ssl/SSLSocket;)V

    :cond_8
    if-eqz v6, :cond_9

    invoke-static {v6}, LD2/c;->d(Ljava/net/Socket;)V

    :cond_9
    throw p1
.end method

.method public final h(LC2/a;Ljava/util/ArrayList;)Z
    .locals 8

    const/4 v0, 0x0

    sget-object v1, LD2/c;->a:[B

    iget-object v1, p0, LG2/m;->p:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    iget v2, p0, LG2/m;->o:I

    if-ge v1, v2, :cond_9

    iget-boolean v1, p0, LG2/m;->j:Z

    if-eqz v1, :cond_0

    goto/16 :goto_1

    :cond_0
    iget-object v1, p0, LG2/m;->b:LC2/y;

    iget-object v2, v1, LC2/y;->a:LC2/a;

    invoke-virtual {v2, p1}, LC2/a;->a(LC2/a;)Z

    move-result v2

    if-nez v2, :cond_1

    return v0

    :cond_1
    iget-object v2, p1, LC2/a;->h:LC2/p;

    iget-object v3, v2, LC2/p;->d:Ljava/lang/String;

    iget-object v4, v1, LC2/y;->a:LC2/a;

    iget-object v5, v4, LC2/a;->h:LC2/p;

    iget-object v5, v5, LC2/p;->d:Ljava/lang/String;

    invoke-static {v3, v5}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const/4 v5, 0x1

    if-eqz v3, :cond_2

    return v5

    :cond_2
    iget-object v3, p0, LG2/m;->g:LJ2/p;

    if-nez v3, :cond_3

    return v0

    :cond_3
    if-eqz p2, :cond_9

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_4

    goto/16 :goto_1

    :cond_4
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_5
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LC2/y;

    iget-object v6, v3, LC2/y;->b:Ljava/net/Proxy;

    invoke-virtual {v6}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v6

    sget-object v7, Ljava/net/Proxy$Type;->DIRECT:Ljava/net/Proxy$Type;

    if-ne v6, v7, :cond_5

    iget-object v6, v1, LC2/y;->b:Ljava/net/Proxy;

    invoke-virtual {v6}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v6

    if-ne v6, v7, :cond_5

    iget-object v3, v3, LC2/y;->c:Ljava/net/InetSocketAddress;

    iget-object v6, v1, LC2/y;->c:Ljava/net/InetSocketAddress;

    invoke-static {v6, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    sget-object p2, LO2/c;->a:LO2/c;

    iget-object v1, p1, LC2/a;->d:Ljavax/net/ssl/HostnameVerifier;

    if-eq v1, p2, :cond_6

    return v0

    :cond_6
    sget-object p2, LD2/c;->a:[B

    iget-object p2, v4, LC2/a;->h:LC2/p;

    iget v1, p2, LC2/p;->e:I

    iget v3, v2, LC2/p;->e:I

    if-eq v3, v1, :cond_7

    goto :goto_1

    :cond_7
    iget-object p2, p2, LC2/p;->d:Ljava/lang/String;

    iget-object v1, v2, LC2/p;->d:Ljava/lang/String;

    invoke-static {v1, p2}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_8

    goto :goto_0

    :cond_8
    iget-boolean p2, p0, LG2/m;->k:Z

    if-nez p2, :cond_9

    iget-object p2, p0, LG2/m;->e:LC2/l;

    if-eqz p2, :cond_9

    invoke-virtual {p2}, LC2/l;->a()Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_9

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    const-string v2, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    invoke-static {v2, p2}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p2, Ljava/security/cert/X509Certificate;

    invoke-static {v1, p2}, LO2/c;->c(Ljava/lang/String;Ljava/security/cert/X509Certificate;)Z

    move-result p2

    if-eqz p2, :cond_9

    :goto_0
    :try_start_0
    iget-object p1, p1, LC2/a;->e:LC2/e;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p2, p0, LG2/m;->e:LC2/l;

    invoke-static {p2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {p2}, LC2/l;->a()Ljava/util/List;

    move-result-object p2

    const-string v2, "hostname"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "peerCertificates"

    invoke-static {v2, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v2, LC2/d;

    invoke-direct {v2, p1, p2, v1, v0}, LC2/d;-><init>(LC2/e;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p1, v1, v2}, LC2/e;->a(Ljava/lang/String;Lk2/a;)V
    :try_end_0
    .catch Ljavax/net/ssl/SSLPeerUnverifiedException; {:try_start_0 .. :try_end_0} :catch_0

    return v5

    :catch_0
    :cond_9
    :goto_1
    return v0
.end method

.method public final i(Z)Z
    .locals 9

    sget-object v0, LD2/c;->a:[B

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    iget-object v2, p0, LG2/m;->c:Ljava/net/Socket;

    invoke-static {v2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v3, p0, LG2/m;->d:Ljava/net/Socket;

    invoke-static {v3}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v4, p0, LG2/m;->h:LQ2/r;

    invoke-static {v4}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/net/Socket;->isClosed()Z

    move-result v2

    const/4 v5, 0x0

    if-nez v2, :cond_5

    invoke-virtual {v3}, Ljava/net/Socket;->isClosed()Z

    move-result v2

    if-nez v2, :cond_5

    invoke-virtual {v3}, Ljava/net/Socket;->isInputShutdown()Z

    move-result v2

    if-nez v2, :cond_5

    invoke-virtual {v3}, Ljava/net/Socket;->isOutputShutdown()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_3

    :cond_0
    iget-object v2, p0, LG2/m;->g:LJ2/p;

    const/4 v6, 0x1

    if-eqz v2, :cond_3

    monitor-enter v2

    :try_start_0
    iget-boolean p1, v2, LJ2/p;->g:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_1

    monitor-exit v2

    goto :goto_0

    :cond_1
    :try_start_1
    iget-wide v3, v2, LJ2/p;->p:J

    iget-wide v7, v2, LJ2/p;->o:J

    cmp-long p1, v3, v7

    if-gez p1, :cond_2

    iget-wide v3, v2, LJ2/p;->q:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    cmp-long p1, v0, v3

    if-ltz p1, :cond_2

    monitor-exit v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_2
    monitor-exit v2

    move v5, v6

    :goto_0
    return v5

    :goto_1
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    :cond_3
    monitor-enter p0

    :try_start_3
    iget-wide v7, p0, LG2/m;->q:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    sub-long/2addr v0, v7

    monitor-exit p0

    const-wide v7, 0x2540be400L

    cmp-long v0, v0, v7

    if-ltz v0, :cond_4

    if-eqz p1, :cond_4

    :try_start_4
    invoke-virtual {v3}, Ljava/net/Socket;->getSoTimeout()I

    move-result p1
    :try_end_4
    .catch Ljava/net/SocketTimeoutException; {:try_start_4 .. :try_end_4} :catch_0
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1

    :try_start_5
    invoke-virtual {v3, v6}, Ljava/net/Socket;->setSoTimeout(I)V

    invoke-virtual {v4}, LQ2/r;->a()Z

    move-result v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    xor-int/2addr v0, v6

    :try_start_6
    invoke-virtual {v3, p1}, Ljava/net/Socket;->setSoTimeout(I)V

    move v5, v0

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {v3, p1}, Ljava/net/Socket;->setSoTimeout(I)V

    throw v0
    :try_end_6
    .catch Ljava/net/SocketTimeoutException; {:try_start_6 .. :try_end_6} :catch_0
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1

    :catch_0
    move v5, v6

    :catch_1
    :goto_2
    return v5

    :cond_4
    return v6

    :catchall_2
    move-exception p1

    monitor-exit p0

    throw p1

    :cond_5
    :goto_3
    return v5
.end method

.method public final j(LC2/t;LH2/g;)LH2/e;
    .locals 6

    const-string v0, "client"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LG2/m;->d:Ljava/net/Socket;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v1, p0, LG2/m;->h:LQ2/r;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v2, p0, LG2/m;->i:LQ2/q;

    invoke-static {v2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v3, p0, LG2/m;->g:LJ2/p;

    if-eqz v3, :cond_0

    new-instance v0, LJ2/q;

    invoke-direct {v0, p1, p0, p2, v3}, LJ2/q;-><init>(LC2/t;LG2/m;LH2/g;LJ2/p;)V

    goto :goto_0

    :cond_0
    iget v3, p2, LH2/g;->g:I

    invoke-virtual {v0, v3}, Ljava/net/Socket;->setSoTimeout(I)V

    iget-object v0, v1, LQ2/r;->b:LQ2/x;

    invoke-interface {v0}, LQ2/x;->c()LQ2/z;

    move-result-object v0

    int-to-long v3, v3

    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v3, v4, v5}, LQ2/z;->g(JLjava/util/concurrent/TimeUnit;)LQ2/z;

    iget-object v0, v2, LQ2/q;->b:LQ2/v;

    invoke-interface {v0}, LQ2/v;->c()LQ2/z;

    move-result-object v0

    iget p2, p2, LH2/g;->h:I

    int-to-long v3, p2

    invoke-virtual {v0, v3, v4, v5}, LQ2/z;->g(JLjava/util/concurrent/TimeUnit;)LQ2/z;

    new-instance v0, LG2/p;

    invoke-direct {v0, p1, p0, v1, v2}, LG2/p;-><init>(LC2/t;LG2/m;LQ2/r;LQ2/q;)V

    :goto_0
    return-object v0
.end method

.method public final declared-synchronized k()V
    .locals 1

    monitor-enter p0

    const/4 v0, 0x1

    :try_start_0
    iput-boolean v0, p0, LG2/m;->j:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final l(I)V
    .locals 9

    iget-object v0, p0, LG2/m;->d:Ljava/net/Socket;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v1, p0, LG2/m;->h:LQ2/r;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v2, p0, LG2/m;->i:LQ2/q;

    invoke-static {v2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Ljava/net/Socket;->setSoTimeout(I)V

    new-instance v4, LG2/p;

    sget-object v5, LF2/d;->i:LF2/d;

    invoke-direct {v4, v5}, LG2/p;-><init>(LF2/d;)V

    iget-object v6, p0, LG2/m;->b:LC2/y;

    iget-object v6, v6, LC2/y;->a:LC2/a;

    iget-object v6, v6, LC2/a;->h:LC2/p;

    iget-object v6, v6, LC2/p;->d:Ljava/lang/String;

    const-string v7, "peerName"

    invoke-static {v7, v6}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v0, v4, LG2/p;->c:Ljava/lang/Object;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v7, LD2/c;->g:Ljava/lang/String;

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v7, 0x20

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v6, "<set-?>"

    invoke-static {v6, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v0, v4, LG2/p;->d:Ljava/lang/Object;

    iput-object v1, v4, LG2/p;->e:Ljava/lang/Object;

    iput-object v2, v4, LG2/p;->f:Ljava/lang/Object;

    iput-object p0, v4, LG2/p;->g:Ljava/lang/Object;

    iput p1, v4, LG2/p;->a:I

    new-instance p1, LJ2/p;

    invoke-direct {p1, v4}, LJ2/p;-><init>(LG2/p;)V

    iput-object p1, p0, LG2/m;->g:LJ2/p;

    sget-object v0, LJ2/p;->B:LJ2/C;

    iget v1, v0, LJ2/C;->a:I

    and-int/lit8 v1, v1, 0x10

    const/4 v2, 0x4

    if-eqz v1, :cond_0

    iget-object v0, v0, LJ2/C;->b:[I

    aget v0, v0, v2

    goto :goto_0

    :cond_0
    const v0, 0x7fffffff

    :goto_0
    iput v0, p0, LG2/m;->o:I

    iget-object v0, p1, LJ2/p;->y:LJ2/y;

    const-string v1, ">> CONNECTION "

    monitor-enter v0

    :try_start_0
    iget-boolean v4, v0, LJ2/y;->e:Z

    if-nez v4, :cond_b

    sget-object v4, LJ2/y;->g:Ljava/util/logging/Logger;

    sget-object v6, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    invoke-virtual {v4, v6}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    move-result v6

    if-eqz v6, :cond_1

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v1, LJ2/f;->a:LQ2/k;

    invoke-virtual {v1}, LQ2/k;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-array v6, v3, [Ljava/lang/Object;

    invoke-static {v1, v6}, LD2/c;->i(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto/16 :goto_7

    :cond_1
    :goto_1
    iget-object v1, v0, LJ2/y;->b:LQ2/q;

    sget-object v4, LJ2/f;->a:LQ2/k;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v6, "byteString"

    invoke-static {v6, v4}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v6, v1, LQ2/q;->d:Z

    if-nez v6, :cond_a

    iget-object v6, v1, LQ2/q;->c:LQ2/h;

    invoke-virtual {v6, v4}, LQ2/h;->w(LQ2/k;)V

    invoke-virtual {v1}, LQ2/q;->a()LQ2/i;

    iget-object v1, v0, LJ2/y;->b:LQ2/q;

    invoke-virtual {v1}, LQ2/q;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    iget-object v1, p1, LJ2/p;->y:LJ2/y;

    iget-object v0, p1, LJ2/p;->r:LJ2/C;

    monitor-enter v1

    :try_start_1
    const-string v4, "settings"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v4, v1, LJ2/y;->e:Z

    if-nez v4, :cond_9

    iget v4, v0, LJ2/C;->a:I

    invoke-static {v4}, Ljava/lang/Integer;->bitCount(I)I

    move-result v4

    mul-int/lit8 v4, v4, 0x6

    invoke-virtual {v1, v3, v4, v2, v3}, LJ2/y;->f(IIII)V

    move v4, v3

    :goto_2
    const/16 v6, 0xa

    if-ge v4, v6, :cond_7

    const/4 v6, 0x1

    shl-int v7, v6, v4

    iget v8, v0, LJ2/C;->a:I

    and-int/2addr v7, v8

    if-eqz v7, :cond_2

    goto :goto_3

    :cond_2
    move v6, v3

    :goto_3
    if-eqz v6, :cond_6

    if-eq v4, v2, :cond_4

    const/4 v6, 0x7

    if-eq v4, v6, :cond_3

    move v6, v4

    goto :goto_4

    :cond_3
    move v6, v2

    goto :goto_4

    :cond_4
    const/4 v6, 0x3

    :goto_4
    iget-object v7, v1, LJ2/y;->b:LQ2/q;

    iget-boolean v8, v7, LQ2/q;->d:Z

    if-nez v8, :cond_5

    iget-object v8, v7, LQ2/q;->c:LQ2/h;

    invoke-virtual {v8, v6}, LQ2/h;->C(I)V

    invoke-virtual {v7}, LQ2/q;->a()LQ2/i;

    iget-object v6, v1, LJ2/y;->b:LQ2/q;

    iget-object v7, v0, LJ2/C;->b:[I

    aget v7, v7, v4

    invoke-virtual {v6, v7}, LQ2/q;->f(I)LQ2/i;

    goto :goto_5

    :catchall_1
    move-exception p1

    goto :goto_6

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "closed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    :goto_5
    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_7
    iget-object v0, v1, LJ2/y;->b:LQ2/q;

    invoke-virtual {v0}, LQ2/q;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v1

    iget-object v0, p1, LJ2/p;->r:LJ2/C;

    invoke-virtual {v0}, LJ2/C;->a()I

    move-result v0

    const v1, 0xffff

    if-eq v0, v1, :cond_8

    iget-object v2, p1, LJ2/p;->y:LJ2/y;

    sub-int/2addr v0, v1

    int-to-long v0, v0

    invoke-virtual {v2, v3, v0, v1}, LJ2/y;->n(IJ)V

    :cond_8
    invoke-virtual {v5}, LF2/d;->e()LF2/c;

    move-result-object v0

    iget-object v1, p1, LJ2/p;->d:Ljava/lang/String;

    iget-object p1, p1, LJ2/p;->z:LJ2/k;

    new-instance v2, LF2/b;

    const/4 v3, 0x0

    invoke-direct {v2, v1, p1, v3}, LF2/b;-><init>(Ljava/lang/String;Ljava/lang/Object;I)V

    const-wide/16 v3, 0x0

    invoke-virtual {v0, v2, v3, v4}, LF2/c;->c(LF2/a;J)V

    return-void

    :cond_9
    :try_start_2
    new-instance p1, Ljava/io/IOException;

    const-string v0, "closed"

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :goto_6
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1

    :cond_a
    :try_start_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v1, "closed"

    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_b
    new-instance p1, Ljava/io/IOException;

    const-string v1, "closed"

    invoke-direct {p1, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :goto_7
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Connection{"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LG2/m;->b:LC2/y;

    iget-object v2, v1, LC2/y;->a:LC2/a;

    iget-object v2, v2, LC2/a;->h:LC2/p;

    iget-object v2, v2, LC2/p;->d:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x3a

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v2, v1, LC2/y;->a:LC2/a;

    iget-object v2, v2, LC2/a;->h:LC2/p;

    iget v2, v2, LC2/p;->e:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", proxy="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LC2/y;->b:Ljava/net/Proxy;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " hostAddress="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, LC2/y;->c:Ljava/net/InetSocketAddress;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " cipherSuite="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LG2/m;->e:LC2/l;

    if-eqz v1, :cond_0

    iget-object v1, v1, LC2/l;->b:LC2/g;

    if-nez v1, :cond_1

    :cond_0
    const-string v1, "none"

    :cond_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " protocol="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LG2/m;->f:LC2/u;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
