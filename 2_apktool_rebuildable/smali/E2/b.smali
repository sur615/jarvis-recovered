.class public final LE2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LC2/q;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method


# virtual methods
.method public final a(LH2/g;)LC2/w;
    .locals 29

    move-object/from16 v0, p1

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    iget-object v5, v0, LH2/g;->e:LI1/g;

    new-instance v4, LE2/c;

    invoke-direct {v4, v5, v2, v1}, LE2/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    iget-object v6, v5, LI1/g;->g:Ljava/lang/Object;

    check-cast v6, LC2/c;

    if-nez v6, :cond_1c

    sget v6, LC2/c;->n:I

    iget-object v6, v5, LI1/g;->e:Ljava/lang/Object;

    check-cast v6, LC2/n;

    invoke-virtual {v6}, LC2/n;->size()I

    move-result v7

    move-object v11, v1

    move v9, v2

    move v12, v9

    move v13, v12

    move/from16 v16, v13

    move/from16 v17, v16

    move/from16 v18, v17

    move/from16 v21, v18

    move/from16 v22, v21

    move/from16 v23, v22

    const/4 v10, 0x1

    const/4 v14, -0x1

    const/4 v15, -0x1

    const/16 v19, -0x1

    const/16 v20, -0x1

    :goto_0
    if-ge v9, v7, :cond_1a

    invoke-virtual {v6, v9}, LC2/n;->g(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v9}, LC2/n;->i(I)Ljava/lang/String;

    move-result-object v8

    const-string v2, "Cache-Control"

    invoke-static {v1, v2}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    if-eqz v11, :cond_0

    :goto_1
    const/4 v10, 0x0

    goto :goto_2

    :cond_0
    move-object v11, v8

    goto :goto_2

    :cond_1
    const-string v2, "Pragma"

    invoke-static {v1, v2}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_19

    goto :goto_1

    :goto_2
    const/4 v1, 0x0

    :goto_3
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v1, v2, :cond_19

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v2

    move v3, v1

    :goto_4
    if-ge v3, v2, :cond_3

    move/from16 v25, v2

    invoke-virtual {v8, v3}, Ljava/lang/String;->charAt(I)C

    move-result v2

    move-object/from16 v26, v4

    const-string v4, "=,;"

    invoke-static {v4, v2}, Ls2/j;->H0(Ljava/lang/CharSequence;C)Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_5

    :cond_2
    const/4 v2, 0x1

    add-int/2addr v3, v2

    move/from16 v2, v25

    move-object/from16 v4, v26

    goto :goto_4

    :cond_3
    move-object/from16 v26, v4

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v3

    :goto_5
    invoke-virtual {v8, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    const-string v2, "this as java.lang.String\u2026ing(startIndex, endIndex)"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v4

    if-eq v3, v4, :cond_c

    invoke-virtual {v8, v3}, Ljava/lang/String;->charAt(I)C

    move-result v4

    move-object/from16 v25, v6

    const/16 v6, 0x2c

    if-eq v4, v6, :cond_4

    invoke-virtual {v8, v3}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const/16 v6, 0x3b

    if-ne v4, v6, :cond_5

    :cond_4
    :goto_6
    move/from16 v27, v7

    const/4 v4, 0x1

    goto/16 :goto_b

    :cond_5
    const/4 v4, 0x1

    add-int/2addr v3, v4

    sget-object v4, LD2/c;->a:[B

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v4

    :goto_7
    if-ge v3, v4, :cond_7

    invoke-virtual {v8, v3}, Ljava/lang/String;->charAt(I)C

    move-result v6

    move/from16 v27, v4

    const/16 v4, 0x20

    if-eq v6, v4, :cond_6

    const/16 v4, 0x9

    if-eq v6, v4, :cond_6

    const/4 v4, 0x1

    goto :goto_8

    :cond_6
    const/4 v4, 0x1

    add-int/2addr v3, v4

    move/from16 v4, v27

    goto :goto_7

    :cond_7
    const/4 v4, 0x1

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v3

    :goto_8
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v6

    if-ge v3, v6, :cond_8

    invoke-virtual {v8, v3}, Ljava/lang/String;->charAt(I)C

    move-result v6

    move/from16 v27, v7

    const/16 v7, 0x22

    if-ne v6, v7, :cond_9

    add-int/2addr v3, v4

    const/4 v6, 0x4

    const/4 v4, 0x0

    invoke-static {v8, v7, v3, v4, v6}, Ls2/j;->N0(Ljava/lang/CharSequence;CIZI)I

    move-result v6

    invoke-virtual {v8, v3, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v2, 0x1

    add-int/2addr v6, v2

    move-object v2, v3

    goto :goto_c

    :cond_8
    move/from16 v27, v7

    :cond_9
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v4

    move v6, v3

    :goto_9
    if-ge v6, v4, :cond_b

    invoke-virtual {v8, v6}, Ljava/lang/String;->charAt(I)C

    move-result v7

    move/from16 v28, v4

    const-string v4, ",;"

    invoke-static {v4, v7}, Ls2/j;->H0(Ljava/lang/CharSequence;C)Z

    move-result v4

    if-eqz v4, :cond_a

    const/4 v4, 0x1

    goto :goto_a

    :cond_a
    const/4 v4, 0x1

    add-int/2addr v6, v4

    move/from16 v4, v28

    goto :goto_9

    :cond_b
    const/4 v4, 0x1

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v6

    :goto_a
    invoke-virtual {v8, v3, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v3}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_c

    :cond_c
    move-object/from16 v25, v6

    goto/16 :goto_6

    :goto_b
    add-int/2addr v3, v4

    move v6, v3

    const/4 v2, 0x0

    :goto_c
    const-string v3, "no-cache"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_d

    move v1, v6

    move-object/from16 v6, v25

    move-object/from16 v4, v26

    move/from16 v7, v27

    const/4 v12, 0x1

    goto/16 :goto_3

    :cond_d
    const-string v3, "no-store"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_e

    move v1, v6

    move-object/from16 v6, v25

    move-object/from16 v4, v26

    move/from16 v7, v27

    const/4 v13, 0x1

    goto/16 :goto_3

    :cond_e
    const-string v3, "max-age"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_10

    const/4 v3, -0x1

    invoke-static {v3, v2}, LD2/c;->y(ILjava/lang/String;)I

    move-result v14

    :cond_f
    :goto_d
    move v1, v6

    move-object/from16 v6, v25

    move-object/from16 v4, v26

    move/from16 v7, v27

    goto/16 :goto_3

    :cond_10
    const/4 v3, -0x1

    const-string v4, "s-maxage"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_11

    invoke-static {v3, v2}, LD2/c;->y(ILjava/lang/String;)I

    move-result v15

    goto :goto_d

    :cond_11
    const-string v3, "private"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_12

    move v1, v6

    move-object/from16 v6, v25

    move-object/from16 v4, v26

    move/from16 v7, v27

    const/16 v16, 0x1

    goto/16 :goto_3

    :cond_12
    const-string v3, "public"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_13

    move v1, v6

    move-object/from16 v6, v25

    move-object/from16 v4, v26

    move/from16 v7, v27

    const/16 v17, 0x1

    goto/16 :goto_3

    :cond_13
    const-string v3, "must-revalidate"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_14

    move v1, v6

    move-object/from16 v6, v25

    move-object/from16 v4, v26

    move/from16 v7, v27

    const/16 v18, 0x1

    goto/16 :goto_3

    :cond_14
    const-string v3, "max-stale"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_15

    const v1, 0x7fffffff

    invoke-static {v1, v2}, LD2/c;->y(ILjava/lang/String;)I

    move-result v19

    goto :goto_d

    :cond_15
    const-string v3, "min-fresh"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_16

    const/4 v3, -0x1

    invoke-static {v3, v2}, LD2/c;->y(ILjava/lang/String;)I

    move-result v20

    goto :goto_d

    :cond_16
    const/4 v3, -0x1

    const-string v2, "only-if-cached"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_17

    move v1, v6

    move-object/from16 v6, v25

    move-object/from16 v4, v26

    move/from16 v7, v27

    const/16 v21, 0x1

    goto/16 :goto_3

    :cond_17
    const-string v2, "no-transform"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_18

    move v1, v6

    move-object/from16 v6, v25

    move-object/from16 v4, v26

    move/from16 v7, v27

    const/16 v22, 0x1

    goto/16 :goto_3

    :cond_18
    const-string v2, "immutable"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_f

    move v1, v6

    move-object/from16 v6, v25

    move-object/from16 v4, v26

    move/from16 v7, v27

    const/16 v23, 0x1

    goto/16 :goto_3

    :cond_19
    move-object/from16 v26, v4

    move-object/from16 v25, v6

    move/from16 v27, v7

    const/4 v3, -0x1

    const/4 v1, 0x1

    add-int/2addr v9, v1

    move-object/from16 v6, v25

    move-object/from16 v4, v26

    move/from16 v7, v27

    const/4 v1, 0x0

    const/4 v2, 0x0

    goto/16 :goto_0

    :cond_1a
    move-object/from16 v26, v4

    if-nez v10, :cond_1b

    const/16 v24, 0x0

    goto :goto_e

    :cond_1b
    move-object/from16 v24, v11

    :goto_e
    new-instance v6, LC2/c;

    move-object v11, v6

    invoke-direct/range {v11 .. v24}, LC2/c;-><init>(ZZIIZZZIIZZZLjava/lang/String;)V

    iput-object v6, v5, LI1/g;->g:Ljava/lang/Object;

    goto :goto_f

    :cond_1c
    move-object/from16 v26, v4

    :goto_f
    iget-boolean v1, v6, LC2/c;->j:Z

    if-eqz v1, :cond_1d

    new-instance v4, LE2/c;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v4, v2, v1, v2}, LE2/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    goto :goto_10

    :cond_1d
    move-object/from16 v4, v26

    :goto_10
    const/16 v1, 0x14

    const-string v2, "call"

    iget-object v3, v0, LH2/g;->a:LG2/j;

    iget-object v6, v4, LE2/c;->c:Ljava/lang/Object;

    check-cast v6, LI1/g;

    iget-object v4, v4, LE2/c;->d:Ljava/lang/Object;

    check-cast v4, LC2/w;

    if-nez v6, :cond_1e

    if-nez v4, :cond_1e

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    sget-object v6, LC2/u;->d:LC2/u;

    sget-object v11, LD2/c;->c:LC2/x;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v17

    new-instance v10, LC2/n;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    invoke-direct {v10, v0}, LC2/n;-><init>([Ljava/lang/String;)V

    new-instance v0, LC2/w;

    const-wide/16 v15, -0x1

    const/16 v19, 0x0

    const-string v7, "Unsatisfiable Request (only-if-cached)"

    const/16 v8, 0x1f8

    const/4 v9, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-object v4, v0

    invoke-direct/range {v4 .. v19}, LC2/w;-><init>(LI1/g;LC2/u;Ljava/lang/String;ILC2/l;LC2/n;LC2/x;LC2/w;LC2/w;LC2/w;JJLG2/e;)V

    invoke-static {v2, v3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0

    :cond_1e
    const-string v5, "cacheResponse"

    if-nez v6, :cond_1f

    invoke-static {v4}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {v4}, LC2/w;->f()LC2/v;

    move-result-object v0

    invoke-static {v4}, LE2/a;->a(LC2/w;)LC2/w;

    move-result-object v1

    invoke-static {v1, v5}, LC2/v;->b(LC2/w;Ljava/lang/String;)V

    iput-object v1, v0, LC2/v;->i:LC2/w;

    invoke-virtual {v0}, LC2/v;->a()LC2/w;

    move-result-object v0

    invoke-static {v2, v3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0

    :cond_1f
    if-eqz v4, :cond_20

    invoke-static {v2, v3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_20
    invoke-virtual {v0, v6}, LH2/g;->b(LI1/g;)LC2/w;

    move-result-object v0

    const-string v2, "networkResponse"

    if-eqz v4, :cond_2b

    const/16 v3, 0x130

    iget v6, v0, LC2/w;->e:I

    if-ne v6, v3, :cond_2a

    invoke-virtual {v4}, LC2/w;->f()LC2/v;

    move-result-object v3

    iget-object v6, v0, LC2/w;->g:LC2/n;

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7, v1}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v1, v4, LC2/w;->g:LC2/n;

    invoke-virtual {v1}, LC2/n;->size()I

    move-result v8

    const/4 v9, 0x0

    :goto_11
    const-string v10, "value"

    const-string v11, "name"

    const-string v12, "Content-Type"

    const-string v13, "Content-Encoding"

    const-string v14, "Content-Length"

    if-ge v9, v8, :cond_26

    invoke-virtual {v1, v9}, LC2/n;->g(I)Ljava/lang/String;

    move-result-object v15

    move/from16 p1, v8

    invoke-virtual {v1, v9}, LC2/n;->i(I)Ljava/lang/String;

    move-result-object v8

    move-object/from16 v16, v1

    const-string v1, "Warning"

    invoke-virtual {v1, v15}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_22

    const-string v1, "1"

    move-object/from16 v17, v2

    const/4 v2, 0x0

    invoke-static {v8, v1, v2}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_23

    :cond_21
    :goto_12
    const/4 v1, 0x1

    goto :goto_14

    :cond_22
    move-object/from16 v17, v2

    :cond_23
    invoke-virtual {v14, v15}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_25

    invoke-virtual {v13, v15}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_25

    invoke-virtual {v12, v15}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_24

    goto :goto_13

    :cond_24
    invoke-static {v15}, LE2/a;->b(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_25

    invoke-virtual {v6, v15}, LC2/n;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_21

    :cond_25
    :goto_13
    invoke-static {v11, v15}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v10, v8}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v7, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v8}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :goto_14
    add-int/2addr v9, v1

    move/from16 v8, p1

    move-object/from16 v1, v16

    move-object/from16 v2, v17

    goto :goto_11

    :cond_26
    move-object/from16 v17, v2

    invoke-virtual {v6}, LC2/n;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_15
    if-ge v2, v1, :cond_29

    invoke-virtual {v6, v2}, LC2/n;->g(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v14, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_28

    invoke-virtual {v13, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_28

    invoke-virtual {v12, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_27

    goto :goto_16

    :cond_27
    invoke-static {v8}, LE2/a;->b(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_28

    invoke-virtual {v6, v2}, LC2/n;->i(I)Ljava/lang/String;

    move-result-object v9

    invoke-static {v11, v8}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v10, v9}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v9}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_28
    :goto_16
    const/4 v8, 0x1

    add-int/2addr v2, v8

    goto :goto_15

    :cond_29
    new-instance v1, LC2/n;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/String;

    invoke-virtual {v7, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Ljava/lang/String;

    invoke-direct {v1, v2}, LC2/n;-><init>([Ljava/lang/String;)V

    invoke-virtual {v1}, LC2/n;->h()LC2/m;

    move-result-object v1

    iput-object v1, v3, LC2/v;->f:LC2/m;

    iget-wide v1, v0, LC2/w;->l:J

    iput-wide v1, v3, LC2/v;->k:J

    iget-wide v1, v0, LC2/w;->m:J

    iput-wide v1, v3, LC2/v;->l:J

    invoke-static {v4}, LE2/a;->a(LC2/w;)LC2/w;

    move-result-object v1

    invoke-static {v1, v5}, LC2/v;->b(LC2/w;Ljava/lang/String;)V

    iput-object v1, v3, LC2/v;->i:LC2/w;

    invoke-static {v0}, LE2/a;->a(LC2/w;)LC2/w;

    move-result-object v1

    move-object/from16 v2, v17

    invoke-static {v1, v2}, LC2/v;->b(LC2/w;Ljava/lang/String;)V

    iput-object v1, v3, LC2/v;->h:LC2/w;

    invoke-virtual {v3}, LC2/v;->a()LC2/w;

    iget-object v0, v0, LC2/w;->h:LC2/x;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, LC2/x;->close()V

    const/4 v0, 0x0

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    throw v0

    :cond_2a
    iget-object v1, v4, LC2/w;->h:LC2/x;

    if-eqz v1, :cond_2b

    invoke-static {v1}, LD2/c;->c(Ljava/io/Closeable;)V

    :cond_2b
    invoke-virtual {v0}, LC2/w;->f()LC2/v;

    move-result-object v1

    invoke-static {v4}, LE2/a;->a(LC2/w;)LC2/w;

    move-result-object v3

    invoke-static {v3, v5}, LC2/v;->b(LC2/w;Ljava/lang/String;)V

    iput-object v3, v1, LC2/v;->i:LC2/w;

    invoke-static {v0}, LE2/a;->a(LC2/w;)LC2/w;

    move-result-object v0

    invoke-static {v0, v2}, LC2/v;->b(LC2/w;Ljava/lang/String;)V

    iput-object v0, v1, LC2/v;->h:LC2/w;

    invoke-virtual {v1}, LC2/v;->a()LC2/w;

    move-result-object v0

    return-object v0
.end method
