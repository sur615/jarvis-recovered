.class public abstract LO/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/Object;

.field public static b:[C


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LO/e;->a:Ljava/lang/Object;

    const/16 v0, 0x18

    new-array v0, v0, [C

    sput-object v0, LO/e;->b:[C

    return-void
.end method

.method public static a(Ljava/lang/String;Z)V
    .locals 0

    if-eqz p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static b(IIILjava/lang/String;)V
    .locals 3

    const-string v0, ", "

    const-string v1, " is out of range of ["

    if-lt p0, p1, :cond_1

    if-gt p0, p2, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, "] (too high)"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, "] (too low)"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static c(I)V
    .locals 0

    if-ltz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method

.method public static d(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    if-eqz p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, p0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static e(JLjava/lang/StringBuilder;)V
    .locals 2

    sget-object v0, LO/e;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-static {p0, p1}, LO/e;->f(J)I

    move-result p0

    sget-object p1, LO/e;->b:[C

    const/4 v1, 0x0

    invoke-virtual {p2, p1, v1, p0}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method

.method public static f(J)I
    .locals 12

    sget-object v0, LO/e;->b:[C

    array-length v0, v0

    const/4 v1, 0x0

    if-gez v0, :cond_0

    new-array v0, v1, [C

    sput-object v0, LO/e;->b:[C

    :cond_0
    sget-object v0, LO/e;->b:[C

    const-wide/16 v2, 0x0

    cmp-long v2, p0, v2

    const/4 v8, 0x1

    if-nez v2, :cond_1

    const/16 p0, 0x30

    aput-char p0, v0, v1

    return v8

    :cond_1
    if-lez v2, :cond_2

    const/16 v2, 0x2b

    goto :goto_0

    :cond_2
    neg-long p0, p0

    const/16 v2, 0x2d

    :goto_0
    const-wide/16 v3, 0x3e8

    rem-long v5, p0, v3

    long-to-int v9, v5

    div-long/2addr p0, v3

    long-to-double p0, p0

    invoke-static {p0, p1}, Ljava/lang/Math;->floor(D)D

    move-result-wide p0

    double-to-int p0, p0

    const p1, 0x15180

    if-le p0, p1, :cond_3

    div-int v3, p0, p1

    mul-int/2addr p1, v3

    sub-int/2addr p0, p1

    goto :goto_1

    :cond_3
    move v3, v1

    :goto_1
    const/16 p1, 0xe10

    if-le p0, p1, :cond_4

    div-int/lit16 p1, p0, 0xe10

    mul-int/lit16 v4, p1, 0xe10

    sub-int/2addr p0, v4

    goto :goto_2

    :cond_4
    move p1, v1

    :goto_2
    const/16 v4, 0x3c

    if-le p0, v4, :cond_5

    div-int/lit8 v4, p0, 0x3c

    mul-int/lit8 v5, v4, 0x3c

    sub-int/2addr p0, v5

    move v10, p0

    move p0, v4

    goto :goto_3

    :cond_5
    move v10, p0

    move p0, v1

    :goto_3
    aput-char v2, v0, v1

    const/4 v7, 0x0

    const/16 v4, 0x64

    const/4 v11, 0x1

    const/4 v6, 0x0

    move-object v2, v0

    move v5, v11

    invoke-static/range {v2 .. v7}, LO/e;->g([CICIZI)I

    move-result v5

    if-eq v5, v11, :cond_6

    move v6, v8

    goto :goto_4

    :cond_6
    move v6, v1

    :goto_4
    const/4 v7, 0x0

    const/16 v4, 0x68

    move-object v2, v0

    move v3, p1

    invoke-static/range {v2 .. v7}, LO/e;->g([CICIZI)I

    move-result v5

    if-eq v5, v11, :cond_7

    move v6, v8

    goto :goto_5

    :cond_7
    move v6, v1

    :goto_5
    const/4 v7, 0x0

    const/16 v4, 0x6d

    move-object v2, v0

    move v3, p0

    invoke-static/range {v2 .. v7}, LO/e;->g([CICIZI)I

    move-result v5

    if-eq v5, v11, :cond_8

    move v6, v8

    goto :goto_6

    :cond_8
    move v6, v1

    :goto_6
    const/4 v7, 0x0

    const/16 v4, 0x73

    move-object v2, v0

    move v3, v10

    invoke-static/range {v2 .. v7}, LO/e;->g([CICIZI)I

    move-result v5

    const/16 v4, 0x6d

    const/4 v6, 0x1

    const/4 v7, 0x0

    move-object v2, v0

    move v3, v9

    invoke-static/range {v2 .. v7}, LO/e;->g([CICIZI)I

    move-result p0

    const/16 p1, 0x73

    aput-char p1, v0, p0

    add-int/2addr p0, v8

    return p0
.end method

.method public static g([CICIZI)I
    .locals 2

    if-nez p4, :cond_0

    if-lez p1, :cond_7

    :cond_0
    if-eqz p4, :cond_1

    const/4 v0, 0x3

    if-ge p5, v0, :cond_2

    :cond_1
    const/16 v0, 0x63

    if-le p1, v0, :cond_3

    :cond_2
    div-int/lit8 v0, p1, 0x64

    add-int/lit8 v1, v0, 0x30

    int-to-char v1, v1

    aput-char v1, p0, p3

    add-int/lit8 v1, p3, 0x1

    mul-int/lit8 v0, v0, 0x64

    sub-int/2addr p1, v0

    goto :goto_0

    :cond_3
    move v1, p3

    :goto_0
    const/4 v0, 0x2

    if-eqz p4, :cond_4

    if-ge p5, v0, :cond_5

    :cond_4
    const/16 p4, 0x9

    if-gt p1, p4, :cond_5

    if-eq p3, v1, :cond_6

    :cond_5
    div-int/lit8 p3, p1, 0xa

    add-int/lit8 p4, p3, 0x30

    int-to-char p4, p4

    aput-char p4, p0, v1

    add-int/lit8 v1, v1, 0x1

    mul-int/lit8 p3, p3, 0xa

    sub-int/2addr p1, p3

    :cond_6
    add-int/lit8 p1, p1, 0x30

    int-to-char p1, p1

    aput-char p1, p0, v1

    add-int/lit8 p1, v1, 0x1

    aput-char p2, p0, p1

    add-int/lit8 p3, v1, 0x2

    :cond_7
    return p3
.end method
