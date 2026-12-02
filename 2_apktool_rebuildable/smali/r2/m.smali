.class public final Lr2/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr2/g;
.implements Lr2/d;


# instance fields
.field public final a:Lr2/g;

.field public final b:I

.field public final c:I


# direct methods
.method public constructor <init>(Lr2/g;II)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr2/m;->a:Lr2/g;

    iput p2, p0, Lr2/m;->b:I

    iput p3, p0, Lr2/m;->c:I

    if-ltz p2, :cond_2

    if-ltz p3, :cond_1

    if-lt p3, p2, :cond_0

    return-void

    :cond_0
    const-string p1, "endIndex should be not less than startIndex, but was "

    const-string v0, " < "

    invoke-static {p3, p2, p1, v0}, LC1/a;->i(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_1
    const-string p1, "endIndex should be non-negative, but is "

    invoke-static {p3, p1}, LC1/a;->j(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_2
    const-string p1, "startIndex should be non-negative, but is "

    invoke-static {p2, p1}, LC1/a;->j(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method


# virtual methods
.method public final a(I)Lr2/g;
    .locals 3

    iget v0, p0, Lr2/m;->c:I

    iget v1, p0, Lr2/m;->b:I

    sub-int v2, v0, v1

    if-lt p1, v2, :cond_0

    sget-object p1, Lr2/e;->a:Lr2/e;

    goto :goto_0

    :cond_0
    new-instance v2, Lr2/m;

    add-int/2addr v1, p1

    iget-object p1, p0, Lr2/m;->a:Lr2/g;

    invoke-direct {v2, p1, v1, v0}, Lr2/m;-><init>(Lr2/g;II)V

    move-object p1, v2

    :goto_0
    return-object p1
.end method

.method public final b()Lr2/g;
    .locals 4

    iget v0, p0, Lr2/m;->c:I

    iget v1, p0, Lr2/m;->b:I

    sub-int/2addr v0, v1

    const/16 v2, 0xc

    if-lt v2, v0, :cond_0

    move-object v0, p0

    goto :goto_0

    :cond_0
    new-instance v0, Lr2/m;

    add-int/lit8 v2, v1, 0xc

    iget-object v3, p0, Lr2/m;->a:Lr2/g;

    invoke-direct {v0, v3, v1, v2}, Lr2/m;-><init>(Lr2/g;II)V

    :goto_0
    return-object v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    new-instance v0, Lr2/f;

    invoke-direct {v0, p0}, Lr2/f;-><init>(Lr2/m;)V

    return-object v0
.end method
