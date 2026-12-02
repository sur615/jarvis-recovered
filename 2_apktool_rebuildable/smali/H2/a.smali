.class public final LH2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LC2/q;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LC2/b;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LH2/a;->a:I

    const-string v0, "cookieJar"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH2/a;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LC2/t;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LH2/a;->a:I

    const-string v0, "client"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH2/a;->b:Ljava/lang/Object;

    return-void
.end method

.method public static d(LC2/w;I)I
    .locals 1

    const-string v0, "Retry-After"

    invoke-static {p0, v0}, LC2/w;->a(LC2/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_0

    return p1

    :cond_0
    const-string p1, "\\d+"

    const-string v0, "compile(...)"

    invoke-static {p1, v0, p0}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p0

    const-string p1, "valueOf(header)"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p0

    return p0

    :cond_1
    const p0, 0x7fffffff

    return p0
.end method


# virtual methods
.method public final a(LH2/g;)LC2/w;
    .locals 30

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    iget v0, v1, LH2/a;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, v2, LH2/g;->e:LI1/g;

    iget-object v3, v2, LH2/g;->a:LG2/j;

    sget-object v4, LY1/r;->b:LY1/r;

    move-object v8, v4

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v4, v0

    :goto_0
    const/4 v0, 0x1

    :goto_1
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v11, v3, LG2/j;->l:LG2/e;

    if-nez v11, :cond_f

    monitor-enter v3

    :try_start_0
    iget-boolean v11, v3, LG2/j;->n:Z

    if-nez v11, :cond_e

    iget-boolean v11, v3, LG2/j;->m:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez v11, :cond_d

    monitor-exit v3

    if-eqz v0, :cond_2

    new-instance v0, LG2/f;

    iget-object v11, v3, LG2/j;->e:LG2/n;

    iget-object v12, v4, LI1/g;->c:Ljava/lang/Object;

    check-cast v12, LC2/p;

    iget-boolean v13, v12, LC2/p;->i:Z

    iget-object v14, v3, LG2/j;->b:LC2/t;

    if-eqz v13, :cond_1

    iget-object v13, v14, LC2/t;->p:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz v13, :cond_0

    iget-object v15, v14, LC2/t;->t:LO2/c;

    iget-object v5, v14, LC2/t;->u:LC2/e;

    move-object/from16 v23, v5

    move-object/from16 v21, v13

    move-object/from16 v22, v15

    goto :goto_2

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "CLEARTEXT-only client"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    :goto_2
    new-instance v5, LC2/a;

    iget-object v13, v14, LC2/t;->l:LC2/b;

    iget-object v15, v14, LC2/t;->o:Ljavax/net/SocketFactory;

    iget-object v7, v14, LC2/t;->n:LC2/b;

    iget-object v6, v14, LC2/t;->s:Ljava/util/List;

    move-object/from16 v28, v8

    iget-object v8, v14, LC2/t;->r:Ljava/util/List;

    iget-object v14, v14, LC2/t;->m:Ljava/net/ProxySelector;

    move/from16 v29, v10

    iget-object v10, v12, LC2/p;->d:Ljava/lang/String;

    iget v12, v12, LC2/p;->e:I

    move-object/from16 v16, v5

    move-object/from16 v17, v10

    move/from16 v18, v12

    move-object/from16 v19, v13

    move-object/from16 v20, v15

    move-object/from16 v24, v7

    move-object/from16 v25, v6

    move-object/from16 v26, v8

    move-object/from16 v27, v14

    invoke-direct/range {v16 .. v27}, LC2/a;-><init>(Ljava/lang/String;ILC2/b;Ljavax/net/SocketFactory;Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/HostnameVerifier;LC2/e;LC2/b;Ljava/util/List;Ljava/util/List;Ljava/net/ProxySelector;)V

    invoke-direct {v0, v11, v5, v3}, LG2/f;-><init>(LG2/n;LC2/a;LG2/j;)V

    iput-object v0, v3, LG2/j;->i:LG2/f;

    goto :goto_3

    :cond_2
    move-object/from16 v28, v8

    move/from16 v29, v10

    :goto_3
    :try_start_1
    iget-boolean v0, v3, LG2/j;->p:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v0, :cond_c

    :try_start_2
    invoke-virtual {v2, v4}, LH2/g;->b(LI1/g;)LC2/w;

    move-result-object v0
    :try_end_2
    .catch LG2/o; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v9, :cond_4

    :try_start_3
    invoke-virtual {v0}, LC2/w;->f()LC2/v;

    move-result-object v0

    invoke-virtual {v9}, LC2/w;->f()LC2/v;

    move-result-object v4

    const/4 v5, 0x0

    iput-object v5, v4, LC2/v;->g:LC2/x;

    invoke-virtual {v4}, LC2/v;->a()LC2/w;

    move-result-object v4

    iget-object v6, v4, LC2/w;->h:LC2/x;

    if-nez v6, :cond_3

    iput-object v4, v0, LC2/v;->j:LC2/w;

    invoke-virtual {v0}, LC2/v;->a()LC2/w;

    move-result-object v0

    :goto_4
    move-object v9, v0

    goto :goto_5

    :catchall_0
    move-exception v0

    const/4 v2, 0x1

    goto/16 :goto_8

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "priorResponse.body != null"

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    const/4 v5, 0x0

    goto :goto_4

    :goto_5
    iget-object v0, v3, LG2/j;->l:LG2/e;

    invoke-virtual {v1, v9, v0}, LH2/a;->b(LC2/w;LG2/e;)LI1/g;

    move-result-object v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-nez v4, :cond_5

    const/4 v6, 0x0

    invoke-virtual {v3, v6}, LG2/j;->f(Z)V

    return-object v9

    :cond_5
    :try_start_4
    iget-object v0, v9, LC2/w;->h:LC2/x;

    if-eqz v0, :cond_6

    invoke-static {v0}, LD2/c;->c(Ljava/io/Closeable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :cond_6
    add-int/lit8 v10, v29, 0x1

    const/16 v0, 0x14

    if-gt v10, v0, :cond_7

    const/4 v6, 0x1

    invoke-virtual {v3, v6}, LG2/j;->f(Z)V

    move-object/from16 v8, v28

    goto/16 :goto_0

    :cond_7
    :try_start_5
    new-instance v0, Ljava/net/ProtocolException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Too many follow-up requests: "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :catch_0
    move-exception v0

    const/4 v5, 0x0

    move-object v6, v0

    nop

    instance-of v0, v6, LJ2/a;

    const/4 v7, 0x1

    xor-int/2addr v0, v7

    invoke-virtual {v1, v6, v3, v4, v0}, LH2/a;->c(Ljava/io/IOException;LG2/j;LI1/g;Z)Z

    move-result v0

    if-eqz v0, :cond_8

    new-instance v0, Ljava/util/ArrayList;

    invoke-interface/range {v28 .. v28}, Ljava/util/Collection;->size()I

    move-result v8

    add-int/2addr v8, v7

    invoke-direct {v0, v8}, Ljava/util/ArrayList;-><init>(I)V

    move-object/from16 v8, v28

    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    invoke-virtual {v3, v7}, LG2/j;->f(Z)V

    move-object v8, v0

    move/from16 v10, v29

    const/4 v0, 0x0

    goto/16 :goto_1

    :cond_8
    move-object/from16 v8, v28

    :try_start_6
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Exception;

    invoke-static {v6, v2}, LK2/l;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    goto :goto_6

    :cond_9
    throw v6

    :catch_1
    move-exception v0

    move-object/from16 v8, v28

    const/4 v5, 0x0

    move-object v6, v0

    iget-object v0, v6, LG2/o;->c:Ljava/io/IOException;

    const/4 v7, 0x0

    invoke-virtual {v1, v0, v3, v4, v7}, LH2/a;->c(Ljava/io/IOException;LG2/j;LI1/g;Z)Z

    move-result v0

    if-eqz v0, :cond_a

    iget-object v0, v6, LG2/o;->b:Ljava/io/IOException;

    new-instance v6, Ljava/util/ArrayList;

    invoke-interface {v8}, Ljava/util/Collection;->size()I

    move-result v10

    const/4 v11, 0x1

    add-int/2addr v10, v11

    invoke-direct {v6, v10}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    invoke-virtual {v3, v11}, LG2/j;->f(Z)V

    move-object v8, v6

    move v0, v7

    move/from16 v10, v29

    goto/16 :goto_1

    :cond_a
    :try_start_7
    iget-object v0, v6, LG2/o;->b:Ljava/io/IOException;

    const-string v2, "<this>"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Exception;

    invoke-static {v0, v4}, LK2/l;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    goto :goto_7

    :cond_b
    throw v0

    :cond_c
    new-instance v0, Ljava/io/IOException;

    const-string v2, "Canceled"

    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    :goto_8
    invoke-virtual {v3, v2}, LG2/j;->f(Z)V

    throw v0

    :cond_d
    :try_start_8
    const-string v0, "Check failed."

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2

    :catchall_1
    move-exception v0

    goto :goto_9

    :cond_e
    const-string v0, "cannot make a new request because the previous response is still open: please call response.close()"

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    :goto_9
    monitor-exit v3

    throw v0

    :cond_f
    const-string v0, "Check failed."

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2

    :pswitch_0
    iget-object v0, v2, LH2/g;->e:LI1/g;

    invoke-virtual {v0}, LI1/g;->a()LB/j;

    move-result-object v3

    const/4 v4, 0x0

    const-wide/16 v7, -0x1

    const-string v5, "Content-Length"

    iget-object v6, v0, LI1/g;->e:Ljava/lang/Object;

    check-cast v6, LC2/n;

    const-string v9, "Host"

    invoke-virtual {v6, v9}, LC2/n;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    iget-object v11, v0, LI1/g;->c:Ljava/lang/Object;

    check-cast v11, LC2/p;

    if-nez v10, :cond_10

    invoke-static {v11, v4}, LD2/c;->w(LC2/p;Z)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v3, v9, v10}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    :cond_10
    const-string v9, "Connection"

    invoke-virtual {v6, v9}, LC2/n;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_11

    const-string v10, "Keep-Alive"

    invoke-virtual {v3, v9, v10}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    :cond_11
    const-string v9, "Accept-Encoding"

    invoke-virtual {v6, v9}, LC2/n;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v12, "gzip"

    if-nez v10, :cond_12

    const-string v10, "Range"

    invoke-virtual {v6, v10}, LC2/n;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_12

    invoke-virtual {v3, v9, v12}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v4, 0x1

    :cond_12
    iget-object v9, v1, LH2/a;->b:Ljava/lang/Object;

    check-cast v9, LC2/b;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v10, "url"

    invoke-static {v10, v11}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v10, "User-Agent"

    invoke-virtual {v6, v10}, LC2/n;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_13

    const-string v6, "okhttp/4.12.0"

    invoke-virtual {v3, v10, v6}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    :cond_13
    invoke-virtual {v3}, LB/j;->c()LI1/g;

    move-result-object v3

    invoke-virtual {v2, v3}, LH2/g;->b(LI1/g;)LC2/w;

    move-result-object v2

    iget-object v3, v2, LC2/w;->g:LC2/n;

    invoke-static {v9, v11, v3}, LH2/f;->b(LC2/b;LC2/p;LC2/n;)V

    invoke-virtual {v2}, LC2/w;->f()LC2/v;

    move-result-object v11

    iput-object v0, v11, LC2/v;->a:LI1/g;

    if-eqz v4, :cond_14

    const-string v0, "Content-Encoding"

    invoke-static {v2, v0}, LC2/w;->a(LC2/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v12, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_14

    invoke-static {v2}, LH2/f;->a(LC2/w;)Z

    move-result v4

    if-eqz v4, :cond_14

    iget-object v4, v2, LC2/w;->h:LC2/x;

    if-eqz v4, :cond_14

    new-instance v6, LQ2/m;

    invoke-virtual {v4}, LC2/x;->b()LQ2/j;

    move-result-object v4

    invoke-direct {v6, v4}, LQ2/m;-><init>(LQ2/x;)V

    invoke-virtual {v3}, LC2/n;->h()LC2/m;

    move-result-object v3

    invoke-virtual {v3, v0}, LC2/m;->c(Ljava/lang/String;)V

    invoke-virtual {v3, v5}, LC2/m;->c(Ljava/lang/String;)V

    invoke-virtual {v3}, LC2/m;->b()LC2/n;

    move-result-object v0

    invoke-virtual {v0}, LC2/n;->h()LC2/m;

    move-result-object v0

    iput-object v0, v11, LC2/v;->f:LC2/m;

    const-string v0, "Content-Type"

    invoke-static {v2, v0}, LC2/w;->a(LC2/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v2, LC2/x;

    new-instance v9, LQ2/r;

    invoke-direct {v9, v6}, LQ2/r;-><init>(LQ2/x;)V

    const/4 v10, 0x1

    move-object v5, v2

    move-object v6, v0

    invoke-direct/range {v5 .. v10}, LC2/x;-><init>(Ljava/lang/Object;JLQ2/j;I)V

    iput-object v2, v11, LC2/v;->g:LC2/x;

    :cond_14
    invoke-virtual {v11}, LC2/v;->a()LC2/w;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public b(LC2/w;LG2/e;)LI1/g;
    .locals 11

    const/4 v0, 0x0

    const/4 v1, 0x0

    if-eqz p2, :cond_0

    iget-object v2, p2, LG2/e;->e:LG2/m;

    if-eqz v2, :cond_0

    iget-object v2, v2, LG2/m;->b:LC2/y;

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    iget v3, p1, LC2/w;->e:I

    iget-object v4, p1, LC2/w;->b:LI1/g;

    iget-object v4, v4, LI1/g;->d:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/16 v7, 0x134

    const/16 v8, 0x133

    if-eq v3, v8, :cond_e

    if-eq v3, v7, :cond_e

    const/16 v9, 0x191

    if-eq v3, v9, :cond_d

    const/16 v9, 0x1a5

    if-eq v3, v9, :cond_a

    const/16 p2, 0x1f7

    if-eq v3, p2, :cond_7

    const/16 p2, 0x197

    if-eq v3, p2, :cond_5

    const/16 p2, 0x198

    if-eq v3, p2, :cond_1

    packed-switch v3, :pswitch_data_0

    return-object v1

    :cond_1
    iget-object v0, p0, LH2/a;->b:Ljava/lang/Object;

    check-cast v0, LC2/t;

    iget-boolean v0, v0, LC2/t;->g:Z

    if-nez v0, :cond_2

    return-object v1

    :cond_2
    iget-object v0, p1, LC2/w;->k:LC2/w;

    if-eqz v0, :cond_3

    iget v0, v0, LC2/w;->e:I

    if-ne v0, p2, :cond_3

    return-object v1

    :cond_3
    invoke-static {p1, v5}, LH2/a;->d(LC2/w;I)I

    move-result p2

    if-lez p2, :cond_4

    return-object v1

    :cond_4
    iget-object p1, p1, LC2/w;->b:LI1/g;

    return-object p1

    :cond_5
    invoke-static {v2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, v2, LC2/y;->b:Ljava/net/Proxy;

    invoke-virtual {p1}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object p1

    sget-object p2, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;

    if-ne p1, p2, :cond_6

    iget-object p1, p0, LH2/a;->b:Ljava/lang/Object;

    check-cast p1, LC2/t;

    iget-object p1, p1, LC2/t;->n:LC2/b;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v1

    :cond_6
    new-instance p1, Ljava/net/ProtocolException;

    const-string p2, "Received HTTP_PROXY_AUTH (407) code while not using proxy"

    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    iget-object v0, p1, LC2/w;->k:LC2/w;

    if-eqz v0, :cond_8

    iget v0, v0, LC2/w;->e:I

    if-ne v0, p2, :cond_8

    return-object v1

    :cond_8
    const p2, 0x7fffffff

    invoke-static {p1, p2}, LH2/a;->d(LC2/w;I)I

    move-result p2

    if-nez p2, :cond_9

    iget-object p1, p1, LC2/w;->b:LI1/g;

    return-object p1

    :cond_9
    return-object v1

    :cond_a
    if-eqz p2, :cond_c

    iget-object v0, p2, LG2/e;->b:LG2/f;

    iget-object v0, v0, LG2/f;->b:LC2/a;

    iget-object v0, v0, LC2/a;->h:LC2/p;

    iget-object v0, v0, LC2/p;->d:Ljava/lang/String;

    iget-object v2, p2, LG2/e;->e:LG2/m;

    iget-object v2, v2, LG2/m;->b:LC2/y;

    iget-object v2, v2, LC2/y;->a:LC2/a;

    iget-object v2, v2, LC2/a;->h:LC2/p;

    iget-object v2, v2, LC2/p;->d:Ljava/lang/String;

    invoke-static {v0, v2}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    goto :goto_1

    :cond_b
    iget-object p2, p2, LG2/e;->e:LG2/m;

    monitor-enter p2

    :try_start_0
    iput-boolean v6, p2, LG2/m;->k:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    iget-object p1, p1, LC2/w;->b:LI1/g;

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_c
    :goto_1
    return-object v1

    :cond_d
    iget-object p1, p0, LH2/a;->b:Ljava/lang/Object;

    check-cast p1, LC2/t;

    iget-object p1, p1, LC2/t;->h:LC2/b;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v1

    :cond_e
    :pswitch_0
    iget-object p2, p0, LH2/a;->b:Ljava/lang/Object;

    check-cast p2, LC2/t;

    iget-boolean v2, p2, LC2/t;->i:Z

    if-nez v2, :cond_f

    goto/16 :goto_5

    :cond_f
    const-string v2, "Location"

    invoke-static {p1, v2}, LC2/w;->a(LC2/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_10

    goto/16 :goto_5

    :cond_10
    iget-object v3, p1, LC2/w;->b:LI1/g;

    iget-object v9, v3, LI1/g;->c:Ljava/lang/Object;

    check-cast v9, LC2/p;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_2
    new-instance v10, LC2/o;

    invoke-direct {v10}, LC2/o;-><init>()V

    invoke-virtual {v10, v9, v2}, LC2/o;->c(LC2/p;Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :catch_0
    move-object v10, v1

    :goto_2
    if-eqz v10, :cond_11

    invoke-virtual {v10}, LC2/o;->a()LC2/p;

    move-result-object v2

    goto :goto_3

    :cond_11
    move-object v2, v1

    :goto_3
    if-nez v2, :cond_12

    goto/16 :goto_5

    :cond_12
    iget-object v9, v3, LI1/g;->c:Ljava/lang/Object;

    check-cast v9, LC2/p;

    iget-object v9, v9, LC2/p;->a:Ljava/lang/String;

    iget-object v10, v2, LC2/p;->a:Ljava/lang/String;

    invoke-static {v10, v9}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_13

    iget-boolean p2, p2, LC2/t;->j:Z

    if-nez p2, :cond_13

    goto :goto_5

    :cond_13
    invoke-virtual {v3}, LI1/g;->a()LB/j;

    move-result-object p2

    invoke-static {v4}, LS2/a;->L(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_17

    const-string v9, "PROPFIND"

    invoke-virtual {v4, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    iget p1, p1, LC2/w;->e:I

    if-nez v10, :cond_14

    if-eq p1, v7, :cond_14

    if-ne p1, v8, :cond_15

    :cond_14
    move v5, v6

    :cond_15
    invoke-virtual {v4, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_16

    if-eq p1, v7, :cond_16

    if-eq p1, v8, :cond_16

    const-string p1, "GET"

    invoke-virtual {p2, p1, v1}, LB/j;->x(Ljava/lang/String;LK2/l;)V

    goto :goto_4

    :cond_16
    invoke-virtual {p2, v4, v0}, LB/j;->x(Ljava/lang/String;LK2/l;)V

    :goto_4
    if-nez v5, :cond_17

    const-string p1, "Transfer-Encoding"

    iget-object v0, p2, LB/j;->d:Ljava/lang/Object;

    check-cast v0, LC2/m;

    invoke-virtual {v0, p1}, LC2/m;->c(Ljava/lang/String;)V

    const-string p1, "Content-Length"

    iget-object v0, p2, LB/j;->d:Ljava/lang/Object;

    check-cast v0, LC2/m;

    invoke-virtual {v0, p1}, LC2/m;->c(Ljava/lang/String;)V

    const-string p1, "Content-Type"

    iget-object v0, p2, LB/j;->d:Ljava/lang/Object;

    check-cast v0, LC2/m;

    invoke-virtual {v0, p1}, LC2/m;->c(Ljava/lang/String;)V

    :cond_17
    iget-object p1, v3, LI1/g;->c:Ljava/lang/Object;

    check-cast p1, LC2/p;

    invoke-static {p1, v2}, LD2/c;->a(LC2/p;LC2/p;)Z

    move-result p1

    if-nez p1, :cond_18

    const-string p1, "Authorization"

    iget-object v0, p2, LB/j;->d:Ljava/lang/Object;

    check-cast v0, LC2/m;

    invoke-virtual {v0, p1}, LC2/m;->c(Ljava/lang/String;)V

    :cond_18
    iput-object v2, p2, LB/j;->b:Ljava/lang/Object;

    invoke-virtual {p2}, LB/j;->c()LI1/g;

    move-result-object v1

    :goto_5
    return-object v1

    :pswitch_data_0
    .packed-switch 0x12c
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public c(Ljava/io/IOException;LG2/j;LI1/g;Z)Z
    .locals 3

    iget-object p3, p0, LH2/a;->b:Ljava/lang/Object;

    check-cast p3, LC2/t;

    iget-boolean p3, p3, LC2/t;->g:Z

    const/4 v0, 0x0

    if-nez p3, :cond_0

    return v0

    :cond_0
    if-eqz p4, :cond_1

    instance-of p3, p1, Ljava/io/FileNotFoundException;

    if-eqz p3, :cond_1

    return v0

    :cond_1
    instance-of p3, p1, Ljava/net/ProtocolException;

    if-eqz p3, :cond_2

    goto :goto_0

    :cond_2
    instance-of p3, p1, Ljava/io/InterruptedIOException;

    if-eqz p3, :cond_3

    instance-of p1, p1, Ljava/net/SocketTimeoutException;

    if-eqz p1, :cond_5

    if-nez p4, :cond_5

    goto :goto_1

    :cond_3
    instance-of p3, p1, Ljavax/net/ssl/SSLHandshakeException;

    if-eqz p3, :cond_4

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p3

    instance-of p3, p3, Ljava/security/cert/CertificateException;

    if-eqz p3, :cond_4

    goto :goto_0

    :cond_4
    instance-of p1, p1, Ljavax/net/ssl/SSLPeerUnverifiedException;

    if-eqz p1, :cond_6

    :cond_5
    :goto_0
    return v0

    :cond_6
    :goto_1
    iget-object p1, p2, LG2/j;->i:LG2/f;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget p2, p1, LG2/f;->f:I

    const/4 p3, 0x1

    if-nez p2, :cond_7

    iget p4, p1, LG2/f;->g:I

    if-nez p4, :cond_7

    iget p4, p1, LG2/f;->h:I

    if-nez p4, :cond_7

    move p1, v0

    goto :goto_4

    :cond_7
    iget-object p4, p1, LG2/f;->i:LC2/y;

    if-eqz p4, :cond_8

    :goto_2
    move p1, p3

    goto :goto_4

    :cond_8
    const/4 p4, 0x0

    if-gt p2, p3, :cond_d

    iget p2, p1, LG2/f;->g:I

    if-gt p2, p3, :cond_d

    iget p2, p1, LG2/f;->h:I

    if-lez p2, :cond_9

    goto :goto_3

    :cond_9
    iget-object p2, p1, LG2/f;->c:LG2/j;

    iget-object p2, p2, LG2/j;->j:LG2/m;

    if-nez p2, :cond_a

    goto :goto_3

    :cond_a
    monitor-enter p2

    :try_start_0
    iget v1, p2, LG2/m;->l:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_b

    monitor-exit p2

    goto :goto_3

    :cond_b
    :try_start_1
    iget-object v1, p2, LG2/m;->b:LC2/y;

    iget-object v1, v1, LC2/y;->a:LC2/a;

    iget-object v1, v1, LC2/a;->h:LC2/p;

    iget-object v2, p1, LG2/f;->b:LC2/a;

    iget-object v2, v2, LC2/a;->h:LC2/p;

    invoke-static {v1, v2}, LD2/c;->a(LC2/p;LC2/p;)Z

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v1, :cond_c

    monitor-exit p2

    goto :goto_3

    :cond_c
    :try_start_2
    iget-object p4, p2, LG2/m;->b:LC2/y;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p2

    goto :goto_3

    :catchall_0
    move-exception p1

    monitor-exit p2

    throw p1

    :cond_d
    :goto_3
    if-eqz p4, :cond_e

    iput-object p4, p1, LG2/f;->i:LC2/y;

    goto :goto_2

    :cond_e
    iget-object p2, p1, LG2/f;->d:LE0/e;

    if-eqz p2, :cond_f

    invoke-virtual {p2}, LE0/e;->b()Z

    move-result p2

    if-ne p2, p3, :cond_f

    goto :goto_2

    :cond_f
    iget-object p1, p1, LG2/f;->e:LG2/p;

    if-nez p1, :cond_10

    goto :goto_2

    :cond_10
    invoke-virtual {p1}, LG2/p;->i()Z

    move-result p1

    :goto_4
    if-nez p1, :cond_11

    return v0

    :cond_11
    return p3
.end method
