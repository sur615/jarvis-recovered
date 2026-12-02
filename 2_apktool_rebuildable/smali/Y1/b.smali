.class public final LY1/b;
.super LY1/c;
.source "SourceFile"

# interfaces
.implements Ljava/util/RandomAccess;


# instance fields
.field public final b:LY1/c;

.field public final c:I

.field public final d:I


# direct methods
.method public constructor <init>(LY1/c;II)V
    .locals 1

    const-string v0, "list"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, LY1/c;-><init>()V

    iput-object p1, p0, LY1/b;->b:LY1/c;

    iput p2, p0, LY1/b;->c:I

    invoke-virtual {p1}, LY1/c;->f()I

    move-result p1

    invoke-static {p2, p3, p1}, LK2/l;->g(III)V

    sub-int/2addr p3, p2

    iput p3, p0, LY1/b;->d:I

    return-void
.end method


# virtual methods
.method public final f()I
    .locals 1

    iget v0, p0, LY1/b;->d:I

    return v0
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LY1/b;->d:I

    if-ltz p1, :cond_0

    if-ge p1, v0, :cond_0

    iget v0, p0, LY1/b;->c:I

    add-int/2addr v0, p1

    iget-object p1, p0, LY1/b;->b:LY1/c;

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance v1, Ljava/lang/IndexOutOfBoundsException;

    const-string v2, "index: "

    const-string v3, ", size: "

    invoke-static {p1, v0, v2, v3}, LC1/a;->i(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v1
.end method
