.class public abstract Lu1/a;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(I[B)Lz1/a;
    .locals 21

    const/16 v0, 0x1f

    const/4 v1, 0x0

    if-gtz p0, :cond_0

    new-instance v2, Lz1/a;

    invoke-direct {v2, v0, v1}, Lz1/a;-><init>(IF)V

    return-object v2

    :cond_0
    div-int/lit8 v2, p0, 0x2

    const/4 v3, 0x4

    if-ge v2, v3, :cond_1

    new-instance v2, Lz1/a;

    invoke-direct {v2, v0, v1}, Lz1/a;-><init>(IF)V

    return-object v2

    :cond_1
    const/4 v0, 0x0

    const-wide/16 v3, 0x0

    move v5, v0

    move-wide v6, v3

    move-wide v8, v6

    move-wide v10, v8

    move-wide v12, v10

    move v3, v5

    move v4, v3

    :goto_0
    const/4 v14, 0x1

    add-int/lit8 v15, p0, -0x1

    if-ge v0, v15, :cond_6

    aget-byte v14, p1, v0

    and-int/lit16 v14, v14, 0xff

    add-int/lit8 v15, v0, 0x1

    aget-byte v15, p1, v15

    shl-int/lit8 v15, v15, 0x8

    or-int/2addr v14, v15

    mul-int v15, v14, v14

    move/from16 v17, v2

    int-to-double v1, v15

    add-double/2addr v6, v1

    if-lez v3, :cond_5

    if-ltz v14, :cond_2

    if-ltz v5, :cond_3

    :cond_2
    if-gez v14, :cond_4

    if-ltz v5, :cond_4

    :cond_3
    add-int/lit8 v4, v4, 0x1

    :cond_4
    sub-int v1, v14, v5

    mul-int/2addr v1, v1

    int-to-double v1, v1

    add-double/2addr v10, v1

    :cond_5
    int-to-double v1, v14

    sub-double/2addr v1, v12

    const-wide v18, 0x3fc5c28f5c28f5c3L    # 0.17

    mul-double v1, v1, v18

    add-double/2addr v12, v1

    mul-double v1, v12, v12

    add-double/2addr v8, v1

    add-int/lit8 v3, v3, 0x1

    add-int/lit8 v0, v0, 0x2

    move v5, v14

    move/from16 v2, v17

    const/4 v1, 0x0

    goto :goto_0

    :cond_6
    move v0, v2

    int-to-double v1, v0

    div-double/2addr v6, v1

    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v5

    const-wide v12, 0x40ab580000000000L    # 3500.0

    div-double/2addr v5, v12

    double-to-float v3, v5

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    invoke-static {v3, v6, v5}, La/a;->l(FFF)F

    move-result v3

    const v6, 0x3c75c28f    # 0.015f

    cmpg-float v6, v3, v6

    if-gez v6, :cond_7

    new-instance v0, Lz1/a;

    const/16 v1, 0x1e

    invoke-direct {v0, v1, v3}, Lz1/a;-><init>(IF)V

    return-object v0

    :cond_7
    int-to-float v4, v4

    sub-int/2addr v0, v14

    if-ge v0, v14, :cond_8

    move v6, v14

    goto :goto_1

    :cond_8
    move v6, v0

    :goto_1
    int-to-float v6, v6

    div-float/2addr v4, v6

    const/16 v6, 0x3e80

    int-to-float v6, v6

    const/high16 v7, 0x40000000    # 2.0f

    div-float/2addr v6, v7

    mul-float/2addr v6, v4

    const/high16 v4, 0x42a00000    # 80.0f

    const v7, 0x455ac000    # 3500.0f

    invoke-static {v6, v4, v7}, La/a;->l(FFF)F

    move-result v17

    div-double/2addr v8, v1

    invoke-static {v8, v9}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v1

    const-wide v6, 0x40a3880000000000L    # 2500.0

    div-double/2addr v1, v6

    double-to-float v1, v1

    const v2, 0x3f99999a    # 1.2f

    mul-float/2addr v1, v2

    const/4 v2, 0x0

    invoke-static {v1, v2, v5}, La/a;->l(FFF)F

    move-result v18

    if-ge v0, v14, :cond_9

    goto :goto_2

    :cond_9
    move v14, v0

    :goto_2
    int-to-double v0, v14

    div-double/2addr v10, v0

    invoke-static {v10, v11}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v0

    const-wide v6, 0x40a7700000000000L    # 3000.0

    div-double/2addr v0, v6

    double-to-float v0, v0

    const v1, 0x3f8ccccd    # 1.1f

    mul-float/2addr v0, v1

    const/4 v1, 0x0

    invoke-static {v0, v1, v5}, La/a;->l(FFF)F

    move-result v20

    const v0, 0x3fa66666    # 1.3f

    mul-float/2addr v0, v3

    const v2, 0x3ecccccd    # 0.4f

    mul-float v2, v2, v18

    sub-float/2addr v0, v2

    const v2, 0x3e99999a    # 0.3f

    mul-float v2, v2, v20

    sub-float/2addr v0, v2

    invoke-static {v0, v1, v5}, La/a;->l(FFF)F

    move-result v19

    new-instance v0, Lz1/a;

    move-object v15, v0

    move/from16 v16, v3

    invoke-direct/range {v15 .. v20}, Lz1/a;-><init>(FFFFF)V

    return-object v0
.end method

.method public static b(I[B)F
    .locals 7

    const/4 v0, 0x0

    if-gtz p0, :cond_0

    return v0

    :cond_0
    div-int/lit8 v1, p0, 0x2

    if-nez v1, :cond_1

    return v0

    :cond_1
    const-wide/16 v2, 0x0

    const/4 v4, 0x0

    :goto_0
    add-int/lit8 v5, p0, -0x1

    if-ge v4, v5, :cond_2

    aget-byte v5, p1, v4

    and-int/lit16 v5, v5, 0xff

    add-int/lit8 v6, v4, 0x1

    aget-byte v6, p1, v6

    shl-int/lit8 v6, v6, 0x8

    or-int/2addr v5, v6

    mul-int/2addr v5, v5

    int-to-double v5, v5

    add-double/2addr v2, v5

    add-int/lit8 v4, v4, 0x2

    goto :goto_0

    :cond_2
    int-to-double p0, v1

    div-double/2addr v2, p0

    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide p0

    const-wide v1, 0x40ab580000000000L    # 3500.0

    div-double/2addr p0, v1

    double-to-float p0, p0

    const/high16 p1, 0x3f800000    # 1.0f

    invoke-static {p0, v0, p1}, La/a;->l(FFF)F

    move-result p0

    return p0
.end method

.method public static c(Landroid/view/View;I)Landroid/view/View;
    .locals 4

    instance-of v0, p0, Landroid/view/ViewGroup;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    check-cast p0, Landroid/view/ViewGroup;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_2

    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    if-eqz v3, :cond_1

    return-object v3

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return-object v1
.end method


# virtual methods
.method public abstract d(Ljava/lang/reflect/Field;Ljava/lang/Class;)Ljava/lang/reflect/Method;
.end method

.method public abstract e(Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
.end method

.method public abstract f(Ljava/lang/Class;)[Ljava/lang/String;
.end method

.method public abstract g(Ljava/lang/Class;)Z
.end method
