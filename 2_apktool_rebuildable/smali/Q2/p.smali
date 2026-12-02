.class public final LQ2/p;
.super LY1/c;
.source "SourceFile"

# interfaces
.implements Ljava/util/RandomAccess;


# instance fields
.field public final b:[LQ2/k;

.field public final c:[I


# direct methods
.method public constructor <init>([LQ2/k;[I)V
    .locals 0

    invoke-direct {p0}, LY1/c;-><init>()V

    iput-object p1, p0, LQ2/p;->b:[LQ2/k;

    iput-object p2, p0, LQ2/p;->c:[I

    return-void
.end method


# virtual methods
.method public final bridge contains(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LQ2/k;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    check-cast p1, LQ2/k;

    invoke-super {p0, p1}, LY1/c;->contains(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final f()I
    .locals 1

    iget-object v0, p0, LQ2/p;->b:[LQ2/k;

    array-length v0, v0

    return v0
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LQ2/p;->b:[LQ2/k;

    aget-object p1, v0, p1

    return-object p1
.end method

.method public final bridge indexOf(Ljava/lang/Object;)I
    .locals 1

    instance-of v0, p1, LQ2/k;

    if-nez v0, :cond_0

    const/4 p1, -0x1

    return p1

    :cond_0
    check-cast p1, LQ2/k;

    invoke-super {p0, p1}, LY1/c;->indexOf(Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method public final bridge lastIndexOf(Ljava/lang/Object;)I
    .locals 1

    instance-of v0, p1, LQ2/k;

    if-nez v0, :cond_0

    const/4 p1, -0x1

    return p1

    :cond_0
    check-cast p1, LQ2/k;

    invoke-super {p0, p1}, LY1/c;->lastIndexOf(Ljava/lang/Object;)I

    move-result p1

    return p1
.end method
