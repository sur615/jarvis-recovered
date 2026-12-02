.class public final LC2/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# static fields
.field public static final C:Ljava/util/List;

.field public static final D:Ljava/util/List;


# instance fields
.field public final A:J

.field public final B:LB/a;

.field public final b:LB/j;

.field public final c:LB/a;

.field public final d:Ljava/util/List;

.field public final e:Ljava/util/List;

.field public final f:LD2/a;

.field public final g:Z

.field public final h:LC2/b;

.field public final i:Z

.field public final j:Z

.field public final k:LC2/b;

.field public final l:LC2/b;

.field public final m:Ljava/net/ProxySelector;

.field public final n:LC2/b;

.field public final o:Ljavax/net/SocketFactory;

.field public final p:Ljavax/net/ssl/SSLSocketFactory;

.field public final q:Ljavax/net/ssl/X509TrustManager;

.field public final r:Ljava/util/List;

.field public final s:Ljava/util/List;

.field public final t:LO2/c;

.field public final u:LC2/e;

.field public final v:LS2/a;

.field public final w:I

.field public final x:I

.field public final y:I

.field public final z:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LC2/u;->f:LC2/u;

    sget-object v1, LC2/u;->d:LC2/u;

    filled-new-array {v0, v1}, [LC2/u;

    move-result-object v0

    invoke-static {v0}, LD2/c;->l([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LC2/t;->C:Ljava/util/List;

    sget-object v0, LC2/i;->e:LC2/i;

    sget-object v1, LC2/i;->f:LC2/i;

    filled-new-array {v0, v1}, [LC2/i;

    move-result-object v0

    invoke-static {v0}, LD2/c;->l([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LC2/t;->D:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(LC2/s;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, LC2/s;->a:LB/j;

    iput-object v0, p0, LC2/t;->b:LB/j;

    iget-object v0, p1, LC2/s;->b:LB/a;

    iput-object v0, p0, LC2/t;->c:LB/a;

    iget-object v0, p1, LC2/s;->c:Ljava/util/ArrayList;

    invoke-static {v0}, LD2/c;->x(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, LC2/t;->d:Ljava/util/List;

    iget-object v0, p1, LC2/s;->d:Ljava/util/ArrayList;

    invoke-static {v0}, LD2/c;->x(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, LC2/t;->e:Ljava/util/List;

    iget-object v0, p1, LC2/s;->e:LD2/a;

    iput-object v0, p0, LC2/t;->f:LD2/a;

    iget-boolean v0, p1, LC2/s;->f:Z

    iput-boolean v0, p0, LC2/t;->g:Z

    iget-object v0, p1, LC2/s;->g:LC2/b;

    iput-object v0, p0, LC2/t;->h:LC2/b;

    iget-boolean v0, p1, LC2/s;->h:Z

    iput-boolean v0, p0, LC2/t;->i:Z

    iget-boolean v0, p1, LC2/s;->i:Z

    iput-boolean v0, p0, LC2/t;->j:Z

    iget-object v0, p1, LC2/s;->j:LC2/b;

    iput-object v0, p0, LC2/t;->k:LC2/b;

    iget-object v0, p1, LC2/s;->k:LC2/b;

    iput-object v0, p0, LC2/t;->l:LC2/b;

    iget-object v0, p1, LC2/s;->l:Ljava/net/ProxySelector;

    if-nez v0, :cond_0

    invoke-static {}, Ljava/net/ProxySelector;->getDefault()Ljava/net/ProxySelector;

    move-result-object v0

    :cond_0
    if-nez v0, :cond_1

    sget-object v0, LM2/a;->a:LM2/a;

    :cond_1
    iput-object v0, p0, LC2/t;->m:Ljava/net/ProxySelector;

    iget-object v0, p1, LC2/s;->m:LC2/b;

    iput-object v0, p0, LC2/t;->n:LC2/b;

    iget-object v0, p1, LC2/s;->n:Ljavax/net/SocketFactory;

    iput-object v0, p0, LC2/t;->o:Ljavax/net/SocketFactory;

    iget-object v0, p1, LC2/s;->q:Ljava/util/List;

    iput-object v0, p0, LC2/t;->r:Ljava/util/List;

    iget-object v1, p1, LC2/s;->r:Ljava/util/List;

    iput-object v1, p0, LC2/t;->s:Ljava/util/List;

    iget-object v1, p1, LC2/s;->s:LO2/c;

    iput-object v1, p0, LC2/t;->t:LO2/c;

    iget v1, p1, LC2/s;->v:I

    iput v1, p0, LC2/t;->w:I

    iget v1, p1, LC2/s;->w:I

    iput v1, p0, LC2/t;->x:I

    iget v1, p1, LC2/s;->x:I

    iput v1, p0, LC2/t;->y:I

    iget v1, p1, LC2/s;->y:I

    iput v1, p0, LC2/t;->z:I

    iget-wide v1, p1, LC2/s;->z:J

    iput-wide v1, p0, LC2/t;->A:J

    iget-object v1, p1, LC2/s;->A:LB/a;

    if-nez v1, :cond_2

    new-instance v1, LB/a;

    const/4 v2, 0x7

    invoke-direct {v1, v2}, LB/a;-><init>(I)V

    :cond_2
    iput-object v1, p0, LC2/t;->B:LB/a;

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_3

    goto/16 :goto_2

    :cond_3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LC2/i;

    iget-boolean v2, v2, LC2/i;->a:Z

    if-eqz v2, :cond_4

    iget-object v0, p1, LC2/s;->o:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz v0, :cond_6

    iput-object v0, p0, LC2/t;->p:Ljavax/net/ssl/SSLSocketFactory;

    iget-object v0, p1, LC2/s;->u:LS2/a;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iput-object v0, p0, LC2/t;->v:LS2/a;

    iget-object v2, p1, LC2/s;->p:Ljavax/net/ssl/X509TrustManager;

    invoke-static {v2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iput-object v2, p0, LC2/t;->q:Ljavax/net/ssl/X509TrustManager;

    iget-object p1, p1, LC2/s;->t:LC2/e;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, p1, LC2/e;->b:LS2/a;

    invoke-static {v2, v0}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    goto :goto_0

    :cond_5
    new-instance v2, LC2/e;

    iget-object p1, p1, LC2/e;->a:Ljava/util/Set;

    invoke-direct {v2, p1, v0}, LC2/e;-><init>(Ljava/util/Set;LS2/a;)V

    move-object p1, v2

    :goto_0
    iput-object p1, p0, LC2/t;->u:LC2/e;

    goto :goto_3

    :cond_6
    sget-object v0, LK2/n;->a:LK2/n;

    sget-object v0, LK2/n;->a:LK2/n;

    invoke-virtual {v0}, LK2/n;->m()Ljavax/net/ssl/X509TrustManager;

    move-result-object v0

    iput-object v0, p0, LC2/t;->q:Ljavax/net/ssl/X509TrustManager;

    sget-object v2, LK2/n;->a:LK2/n;

    invoke-virtual {v2, v0}, LK2/n;->l(Ljavax/net/ssl/X509TrustManager;)Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v2

    iput-object v2, p0, LC2/t;->p:Ljavax/net/ssl/SSLSocketFactory;

    sget-object v2, LK2/n;->a:LK2/n;

    invoke-virtual {v2, v0}, LK2/n;->b(Ljavax/net/ssl/X509TrustManager;)LS2/a;

    move-result-object v0

    iput-object v0, p0, LC2/t;->v:LS2/a;

    iget-object p1, p1, LC2/s;->t:LC2/e;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, p1, LC2/e;->b:LS2/a;

    invoke-static {v2, v0}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    goto :goto_1

    :cond_7
    new-instance v2, LC2/e;

    iget-object p1, p1, LC2/e;->a:Ljava/util/Set;

    invoke-direct {v2, p1, v0}, LC2/e;-><init>(Ljava/util/Set;LS2/a;)V

    move-object p1, v2

    :goto_1
    iput-object p1, p0, LC2/t;->u:LC2/e;

    goto :goto_3

    :cond_8
    :goto_2
    iput-object v1, p0, LC2/t;->p:Ljavax/net/ssl/SSLSocketFactory;

    iput-object v1, p0, LC2/t;->v:LS2/a;

    iput-object v1, p0, LC2/t;->q:Ljavax/net/ssl/X509TrustManager;

    sget-object p1, LC2/e;->c:LC2/e;

    iput-object p1, p0, LC2/t;->u:LC2/e;

    :goto_3
    iget-object p1, p0, LC2/t;->d:Ljava/util/List;

    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p1, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_14

    iget-object p1, p0, LC2/t;->e:Ljava/util/List;

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p1, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13

    iget-object p1, p0, LC2/t;->q:Ljavax/net/ssl/X509TrustManager;

    iget-object v0, p0, LC2/t;->v:LS2/a;

    iget-object v1, p0, LC2/t;->p:Ljavax/net/ssl/SSLSocketFactory;

    iget-object v2, p0, LC2/t;->r:Ljava/util/List;

    if-eqz v2, :cond_9

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_9

    goto :goto_4

    :cond_9
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_e

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LC2/i;

    iget-boolean v3, v3, LC2/i;->a:Z

    if-eqz v3, :cond_a

    if-eqz v1, :cond_d

    if-eqz v0, :cond_c

    if-eqz p1, :cond_b

    goto :goto_5

    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "x509TrustManager == null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "certificateChainCleaner == null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_d
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "sslSocketFactory == null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_e
    :goto_4
    const-string v2, "Check failed."

    if-nez v1, :cond_12

    if-nez v0, :cond_11

    if-nez p1, :cond_10

    iget-object p1, p0, LC2/t;->u:LC2/e;

    sget-object v0, LC2/e;->c:LC2/e;

    invoke-static {p1, v0}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_f

    :goto_5
    return-void

    :cond_f
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_11
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_12
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_13
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Null network interceptor: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_14
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Null interceptor: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final a(LI1/g;LB/a;)LP2/f;
    .locals 11

    const/4 v0, 0x0

    new-instance v10, LP2/f;

    sget-object v2, LF2/d;->i:LF2/d;

    new-instance v5, Ljava/util/Random;

    invoke-direct {v5}, Ljava/util/Random;-><init>()V

    iget v1, p0, LC2/t;->z:I

    int-to-long v6, v1

    iget-wide v8, p0, LC2/t;->A:J

    move-object v1, v10

    move-object v3, p1

    move-object v4, p2

    invoke-direct/range {v1 .. v9}, LP2/f;-><init>(LF2/d;LI1/g;LB/a;Ljava/util/Random;JJ)V

    const-string p2, "Sec-WebSocket-Extensions"

    iget-object v1, p1, LI1/g;->e:Ljava/lang/Object;

    check-cast v1, LC2/n;

    invoke-virtual {v1, p2}, LC2/n;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const/4 v1, 0x0

    if-eqz p2, :cond_0

    new-instance p1, Ljava/net/ProtocolException;

    const-string p2, "Request header not permitted: \'Sec-WebSocket-Extensions\'"

    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, p1, v1}, LP2/f;->c(Ljava/lang/Exception;LC2/w;)V

    goto/16 :goto_2

    :cond_0
    new-instance p2, LC2/s;

    invoke-direct {p2}, LC2/s;-><init>()V

    iget-object v2, p0, LC2/t;->b:LB/j;

    iput-object v2, p2, LC2/s;->a:LB/j;

    iget-object v2, p0, LC2/t;->c:LB/a;

    iput-object v2, p2, LC2/s;->b:LB/a;

    iget-object v2, p2, LC2/s;->c:Ljava/util/ArrayList;

    iget-object v3, p0, LC2/t;->d:Ljava/util/List;

    invoke-static {v2, v3}, LY1/o;->l0(Ljava/util/Collection;Ljava/lang/Iterable;)V

    iget-object v2, p2, LC2/s;->d:Ljava/util/ArrayList;

    iget-object v3, p0, LC2/t;->e:Ljava/util/List;

    invoke-static {v2, v3}, LY1/o;->l0(Ljava/util/Collection;Ljava/lang/Iterable;)V

    iget-boolean v2, p0, LC2/t;->g:Z

    iput-boolean v2, p2, LC2/s;->f:Z

    iget-object v2, p0, LC2/t;->h:LC2/b;

    iput-object v2, p2, LC2/s;->g:LC2/b;

    iget-boolean v2, p0, LC2/t;->i:Z

    iput-boolean v2, p2, LC2/s;->h:Z

    iget-boolean v2, p0, LC2/t;->j:Z

    iput-boolean v2, p2, LC2/s;->i:Z

    iget-object v2, p0, LC2/t;->k:LC2/b;

    iput-object v2, p2, LC2/s;->j:LC2/b;

    iget-object v2, p0, LC2/t;->l:LC2/b;

    iput-object v2, p2, LC2/s;->k:LC2/b;

    iget-object v2, p0, LC2/t;->m:Ljava/net/ProxySelector;

    iput-object v2, p2, LC2/s;->l:Ljava/net/ProxySelector;

    iget-object v2, p0, LC2/t;->n:LC2/b;

    iput-object v2, p2, LC2/s;->m:LC2/b;

    iget-object v2, p0, LC2/t;->o:Ljavax/net/SocketFactory;

    iput-object v2, p2, LC2/s;->n:Ljavax/net/SocketFactory;

    iget-object v2, p0, LC2/t;->p:Ljavax/net/ssl/SSLSocketFactory;

    iput-object v2, p2, LC2/s;->o:Ljavax/net/ssl/SSLSocketFactory;

    iget-object v2, p0, LC2/t;->q:Ljavax/net/ssl/X509TrustManager;

    iput-object v2, p2, LC2/s;->p:Ljavax/net/ssl/X509TrustManager;

    iget-object v2, p0, LC2/t;->r:Ljava/util/List;

    iput-object v2, p2, LC2/s;->q:Ljava/util/List;

    iget-object v2, p0, LC2/t;->s:Ljava/util/List;

    iput-object v2, p2, LC2/s;->r:Ljava/util/List;

    iget-object v2, p0, LC2/t;->t:LO2/c;

    iput-object v2, p2, LC2/s;->s:LO2/c;

    iget-object v2, p0, LC2/t;->u:LC2/e;

    iput-object v2, p2, LC2/s;->t:LC2/e;

    iget-object v2, p0, LC2/t;->v:LS2/a;

    iput-object v2, p2, LC2/s;->u:LS2/a;

    iget v2, p0, LC2/t;->w:I

    iput v2, p2, LC2/s;->v:I

    iget v2, p0, LC2/t;->x:I

    iput v2, p2, LC2/s;->w:I

    iget v2, p0, LC2/t;->y:I

    iput v2, p2, LC2/s;->x:I

    iget v2, p0, LC2/t;->z:I

    iput v2, p2, LC2/s;->y:I

    iget-wide v2, p0, LC2/t;->A:J

    iput-wide v2, p2, LC2/s;->z:J

    iget-object v2, p0, LC2/t;->B:LB/a;

    iput-object v2, p2, LC2/s;->A:LB/a;

    new-instance v2, LD2/a;

    invoke-direct {v2, v0}, LD2/a;-><init>(I)V

    iput-object v2, p2, LC2/s;->e:LD2/a;

    sget-object v2, LP2/f;->w:Ljava/util/List;

    const-string v3, "protocols"

    invoke-static {v3, v2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v2}, LY1/i;->F0(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v2

    sget-object v3, LC2/u;->g:LC2/u;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    sget-object v4, LC2/u;->d:LC2/u;

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "protocols must contain h2_prior_knowledge or http/1.1: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_2
    :goto_0
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_4

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-gt v3, v4, :cond_3

    goto :goto_1

    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "protocols containing h2_prior_knowledge cannot use other protocols: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_4
    :goto_1
    sget-object v3, LC2/u;->c:LC2/u;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_8

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    sget-object v3, LC2/u;->e:LC2/u;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v3, p2, LC2/s;->r:Ljava/util/List;

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5

    iput-object v1, p2, LC2/s;->A:LB/a;

    :cond_5
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    const-string v2, "unmodifiableList(protocolsCopy)"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v1, p2, LC2/s;->r:Ljava/util/List;

    new-instance v1, LC2/t;

    invoke-direct {v1, p2}, LC2/t;-><init>(LC2/s;)V

    invoke-virtual {p1}, LI1/g;->a()LB/j;

    move-result-object p1

    const-string p2, "Upgrade"

    const-string v2, "websocket"

    invoke-virtual {p1, p2, v2}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    const-string p2, "Connection"

    const-string v2, "Upgrade"

    invoke-virtual {p1, p2, v2}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    const-string p2, "Sec-WebSocket-Key"

    iget-object v2, v10, LP2/f;->f:Ljava/lang/String;

    invoke-virtual {p1, p2, v2}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    const-string p2, "Sec-WebSocket-Version"

    const-string v2, "13"

    invoke-virtual {p1, p2, v2}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    const-string p2, "Sec-WebSocket-Extensions"

    const-string v2, "permessage-deflate"

    invoke-virtual {p1, p2, v2}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, LB/j;->c()LI1/g;

    move-result-object p1

    new-instance p2, LG2/j;

    invoke-direct {p2, v1, p1, v4}, LG2/j;-><init>(LC2/t;LI1/g;Z)V

    iput-object p2, v10, LP2/f;->g:LG2/j;

    new-instance v2, LE2/c;

    const/4 v3, 0x7

    invoke-direct {v2, v10, p1, v3, v0}, LE2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    iget-object p1, p2, LG2/j;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1, v0, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result p1

    if-eqz p1, :cond_6

    sget-object p1, LK2/n;->a:LK2/n;

    sget-object p1, LK2/n;->a:LK2/n;

    invoke-virtual {p1}, LK2/n;->g()Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p2, LG2/j;->h:Ljava/lang/Object;

    iget-object p1, v1, LC2/t;->b:LB/j;

    new-instance v0, LG2/g;

    invoke-direct {v0, p2, v2}, LG2/g;-><init>(LG2/j;LE2/c;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    monitor-enter p1

    :try_start_0
    iget-object p2, p1, LB/j;->c:Ljava/lang/Object;

    check-cast p2, Ljava/util/ArrayDeque;

    invoke-virtual {p2, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    invoke-virtual {p1}, LB/j;->B()V

    :goto_2
    return-object v10

    :catchall_0
    move-exception p2

    monitor-exit p1

    throw p2

    :cond_6
    const-string p1, "Already Executed"

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "protocols must not contain null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "protocols must not contain http/1.0: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final clone()Ljava/lang/Object;
    .locals 1

    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
