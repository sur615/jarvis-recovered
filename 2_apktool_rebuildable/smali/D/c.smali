.class public final LD/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LD/c;->b:I

    iput-object p1, p0, LD/c;->c:Ljava/lang/Object;

    iput-object p3, p0, LD/c;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V
    .locals 0

    .line 2
    iput p3, p0, LD/c;->b:I

    iput-object p1, p0, LD/c;->d:Ljava/lang/Object;

    iput-object p2, p0, LD/c;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 21

    move-object/from16 v1, p0

    iget v0, v1, LD/c;->b:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    move v2, v0

    :cond_0
    :try_start_0
    iget-object v0, v1, LD/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    sget-object v3, Lb2/j;->b:Lb2/j;

    invoke-static {v3, v0}, Lt2/v;->m(Lb2/i;Ljava/lang/Throwable;)V

    :goto_0
    iget-object v0, v1, LD/c;->d:Ljava/lang/Object;

    check-cast v0, Ly2/i;

    invoke-virtual {v0}, Ly2/i;->n()Ljava/lang/Runnable;

    move-result-object v3

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    iput-object v3, v1, LD/c;->c:Ljava/lang/Object;

    add-int/lit8 v2, v2, 0x1

    const/16 v3, 0x10

    if-lt v2, v3, :cond_0

    iget-object v2, v0, Ly2/i;->d:LA2/m;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2, v0, v1}, LA2/m;->k(Lb2/i;Ljava/lang/Runnable;)V

    :goto_1
    return-void

    :pswitch_0
    iget-object v0, v1, LD/c;->c:Ljava/lang/Object;

    check-cast v0, Lt2/g;

    iget-object v2, v1, LD/c;->d:Ljava/lang/Object;

    check-cast v2, Lu2/d;

    invoke-virtual {v0, v2}, Lt2/g;->z(Lt2/r;)V

    return-void

    :pswitch_1
    iget-object v0, v1, LD/c;->d:Ljava/lang/Object;

    check-cast v0, Lt2/g;

    iget-object v2, v1, LD/c;->c:Ljava/lang/Object;

    check-cast v2, Lt2/O;

    invoke-virtual {v0, v2}, Lt2/g;->z(Lt2/r;)V

    return-void

    :pswitch_2
    iget-object v0, v1, LD/c;->d:Ljava/lang/Object;

    check-cast v0, Ll0/e;

    iget-object v2, v0, Ll0/e;->f:Ll0/f;

    iget v3, v2, Ll0/f;->g:I

    iget v4, v0, Ll0/e;->d:I

    if-ne v3, v4, :cond_f

    iget-object v3, v0, Ll0/e;->c:Ljava/util/List;

    iput-object v3, v2, Ll0/f;->e:Ljava/util/List;

    invoke-static {v3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v3

    iput-object v3, v2, Ll0/f;->f:Ljava/util/List;

    iget-object v3, v1, LD/c;->c:Ljava/lang/Object;

    check-cast v3, Ll0/q;

    iget-object v4, v2, Ll0/f;->a:LB/a;

    new-instance v5, Ll0/g;

    invoke-direct {v5, v4}, Ll0/g;-><init>(LB/a;)V

    new-instance v4, Ljava/util/ArrayDeque;

    invoke-direct {v4}, Ljava/util/ArrayDeque;-><init>()V

    iget-object v6, v3, Ll0/q;->a:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v8, 0x1

    sub-int/2addr v7, v8

    iget v9, v3, Ll0/q;->e:I

    iget v10, v3, Ll0/q;->f:I

    move v11, v10

    move v10, v9

    :goto_2
    if-ltz v7, :cond_e

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ll0/p;

    iget v13, v12, Ll0/p;->a:I

    iget v14, v12, Ll0/p;->c:I

    add-int/2addr v13, v14

    iget v15, v12, Ll0/p;->b:I

    add-int v8, v15, v14

    move-object/from16 v16, v6

    :goto_3
    iget-object v6, v3, Ll0/q;->b:[I

    move/from16 v17, v11

    iget-object v11, v3, Ll0/q;->d:Ll0/d;

    move/from16 v18, v15

    const/4 v15, 0x0

    if-le v10, v13, :cond_6

    add-int/lit8 v10, v10, -0x1

    aget v6, v6, v10

    and-int/lit8 v19, v6, 0xc

    if-eqz v19, :cond_3

    move/from16 v19, v13

    shr-int/lit8 v13, v6, 0x4

    invoke-static {v4, v13, v15}, Ll0/q;->a(Ljava/util/ArrayDeque;IZ)Ll0/r;

    move-result-object v15

    if-eqz v15, :cond_2

    iget v15, v15, Ll0/r;->b:I

    sub-int v15, v9, v15

    const/4 v1, 0x1

    sub-int/2addr v15, v1

    invoke-virtual {v5, v10, v15}, Ll0/g;->c(II)V

    and-int/lit8 v6, v6, 0x4

    if-eqz v6, :cond_5

    invoke-virtual {v11, v10, v13}, Ll0/d;->p(II)V

    invoke-virtual {v5, v15, v1}, Ll0/g;->b(II)V

    goto :goto_5

    :cond_2
    const/4 v1, 0x1

    new-instance v6, Ll0/r;

    sub-int v11, v9, v10

    sub-int/2addr v11, v1

    invoke-direct {v6, v10, v11, v1}, Ll0/r;-><init>(IIZ)V

    invoke-virtual {v4, v6}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_3
    move/from16 v19, v13

    const/4 v1, 0x1

    iget v6, v5, Ll0/g;->b:I

    const/4 v11, 0x2

    if-ne v6, v11, :cond_4

    iget v6, v5, Ll0/g;->c:I

    if-lt v6, v10, :cond_4

    add-int/lit8 v13, v10, 0x1

    if-gt v6, v13, :cond_4

    iget v6, v5, Ll0/g;->d:I

    add-int/2addr v6, v1

    iput v6, v5, Ll0/g;->d:I

    iput v10, v5, Ll0/g;->c:I

    goto :goto_4

    :cond_4
    invoke-virtual {v5}, Ll0/g;->a()V

    iput v10, v5, Ll0/g;->c:I

    iput v1, v5, Ll0/g;->d:I

    iput v11, v5, Ll0/g;->b:I

    :goto_4
    add-int/lit8 v9, v9, -0x1

    :cond_5
    :goto_5
    move-object/from16 v1, p0

    move/from16 v11, v17

    move/from16 v15, v18

    move/from16 v13, v19

    goto :goto_3

    :cond_6
    move/from16 v1, v17

    :goto_6
    if-le v1, v8, :cond_b

    add-int/lit8 v1, v1, -0x1

    iget-object v13, v3, Ll0/q;->c:[I

    aget v13, v13, v1

    and-int/lit8 v17, v13, 0xc

    if-eqz v17, :cond_8

    shr-int/lit8 v15, v13, 0x4

    move-object/from16 v19, v3

    move/from16 v20, v8

    const/4 v3, 0x1

    invoke-static {v4, v15, v3}, Ll0/q;->a(Ljava/util/ArrayDeque;IZ)Ll0/r;

    move-result-object v8

    if-nez v8, :cond_7

    new-instance v8, Ll0/r;

    sub-int v13, v9, v10

    const/4 v15, 0x0

    invoke-direct {v8, v1, v13, v15}, Ll0/r;-><init>(IIZ)V

    invoke-virtual {v4, v8}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    move/from16 v17, v15

    goto :goto_8

    :cond_7
    const/16 v17, 0x0

    iget v8, v8, Ll0/r;->b:I

    sub-int v8, v9, v8

    sub-int/2addr v8, v3

    invoke-virtual {v5, v8, v10}, Ll0/g;->c(II)V

    and-int/lit8 v8, v13, 0x4

    if-eqz v8, :cond_a

    invoke-virtual {v11, v15, v1}, Ll0/d;->p(II)V

    invoke-virtual {v5, v10, v3}, Ll0/g;->b(II)V

    goto :goto_8

    :cond_8
    move-object/from16 v19, v3

    move/from16 v20, v8

    move/from16 v17, v15

    iget v3, v5, Ll0/g;->b:I

    const/4 v8, 0x1

    if-ne v3, v8, :cond_9

    iget v3, v5, Ll0/g;->c:I

    if-lt v10, v3, :cond_9

    iget v13, v5, Ll0/g;->d:I

    add-int v15, v3, v13

    if-gt v10, v15, :cond_9

    const/4 v15, 0x1

    add-int/2addr v13, v15

    iput v13, v5, Ll0/g;->d:I

    invoke-static {v10, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    iput v3, v5, Ll0/g;->c:I

    goto :goto_7

    :cond_9
    const/4 v15, 0x1

    invoke-virtual {v5}, Ll0/g;->a()V

    iput v10, v5, Ll0/g;->c:I

    iput v15, v5, Ll0/g;->d:I

    iput v8, v5, Ll0/g;->b:I

    :goto_7
    add-int/lit8 v9, v9, 0x1

    :cond_a
    :goto_8
    move/from16 v15, v17

    move-object/from16 v3, v19

    move/from16 v8, v20

    goto :goto_6

    :cond_b
    move-object/from16 v19, v3

    move/from16 v17, v15

    iget v10, v12, Ll0/p;->a:I

    move v1, v10

    move/from16 v3, v18

    :goto_9
    if-ge v15, v14, :cond_d

    aget v8, v6, v1

    and-int/lit8 v8, v8, 0xf

    const/4 v12, 0x2

    if-ne v8, v12, :cond_c

    invoke-virtual {v11, v1, v3}, Ll0/d;->p(II)V

    const/4 v8, 0x1

    invoke-virtual {v5, v1, v8}, Ll0/g;->b(II)V

    goto :goto_a

    :cond_c
    const/4 v8, 0x1

    :goto_a
    add-int/lit8 v1, v1, 0x1

    add-int/lit8 v3, v3, 0x1

    add-int/lit8 v15, v15, 0x1

    goto :goto_9

    :cond_d
    const/4 v8, 0x1

    add-int/lit8 v7, v7, -0x1

    move-object/from16 v1, p0

    move-object/from16 v6, v16

    move/from16 v11, v18

    move-object/from16 v3, v19

    goto/16 :goto_2

    :cond_e
    invoke-virtual {v5}, Ll0/g;->a()V

    iget-object v0, v0, Ll0/e;->e:LF/n;

    invoke-virtual {v2, v0}, Ll0/f;->a(LF/n;)V

    :cond_f
    return-void

    :pswitch_3
    iget-object v0, v1, LD/c;->c:Ljava/lang/Object;

    check-cast v0, LM/e;

    iget-object v2, v1, LD/c;->d:Ljava/lang/Object;

    invoke-virtual {v0, v2}, LM/e;->a(Ljava/lang/Object;)V

    return-void

    :pswitch_4
    iget-object v0, v1, LD/c;->c:Ljava/lang/Object;

    check-cast v0, LB/a;

    iget-object v0, v0, LB/a;->c:Ljava/lang/Object;

    check-cast v0, LF/b;

    if-eqz v0, :cond_10

    iget-object v2, v1, LD/c;->d:Ljava/lang/Object;

    check-cast v2, Landroid/graphics/Typeface;

    invoke-virtual {v0, v2}, LF/b;->h(Landroid/graphics/Typeface;)V

    :cond_10
    return-void

    :pswitch_5
    :try_start_1
    sget-object v0, LD/e;->d:Ljava/lang/reflect/Method;
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    iget-object v2, v1, LD/c;->c:Ljava/lang/Object;

    iget-object v3, v1, LD/c;->d:Ljava/lang/Object;

    if-eqz v0, :cond_11

    :try_start_2
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v5, "AppCompat recreation"

    filled-new-array {v2, v4, v5}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_d

    :catchall_1
    move-exception v0

    goto :goto_b

    :catch_0
    move-exception v0

    goto :goto_c

    :cond_11
    sget-object v0, LD/e;->e:Ljava/lang/reflect/Method;

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    filled-new-array {v2, v4}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_d

    :goto_b
    const-string v2, "ActivityRecreator"

    const-string v3, "Exception while invoking performStopActivity"

    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_d

    :goto_c
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-class v3, Ljava/lang/RuntimeException;

    if-ne v2, v3, :cond_13

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_13

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Unable to stop"

    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_12

    goto :goto_d

    :cond_12
    throw v0

    :cond_13
    :goto_d
    return-void

    :pswitch_6
    iget-object v0, v1, LD/c;->d:Ljava/lang/Object;

    check-cast v0, Landroid/app/Application;

    iget-object v2, v1, LD/c;->c:Ljava/lang/Object;

    check-cast v2, LD/d;

    invoke-virtual {v0, v2}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    return-void

    :pswitch_7
    iget-object v0, v1, LD/c;->c:Ljava/lang/Object;

    check-cast v0, LD/d;

    iget-object v2, v1, LD/c;->d:Ljava/lang/Object;

    iput-object v2, v0, LD/d;->a:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
