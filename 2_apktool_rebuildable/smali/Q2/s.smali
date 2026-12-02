.class public final LQ2/s;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:[B

.field public b:I

.field public c:I

.field public d:Z

.field public final e:Z

.field public f:LQ2/s;

.field public g:LQ2/s;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x2000

    .line 2
    new-array v0, v0, [B

    iput-object v0, p0, LQ2/s;->a:[B

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, LQ2/s;->e:Z

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, LQ2/s;->d:Z

    return-void
.end method

.method public constructor <init>([BIIZZ)V
    .locals 1

    const-string v0, "data"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, LQ2/s;->a:[B

    .line 7
    iput p2, p0, LQ2/s;->b:I

    .line 8
    iput p3, p0, LQ2/s;->c:I

    .line 9
    iput-boolean p4, p0, LQ2/s;->d:Z

    .line 10
    iput-boolean p5, p0, LQ2/s;->e:Z

    return-void
.end method


# virtual methods
.method public final a()LQ2/s;
    .locals 4

    iget-object v0, p0, LQ2/s;->f:LQ2/s;

    const/4 v1, 0x0

    if-eq v0, p0, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    iget-object v2, p0, LQ2/s;->g:LQ2/s;

    invoke-static {v2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v3, p0, LQ2/s;->f:LQ2/s;

    iput-object v3, v2, LQ2/s;->f:LQ2/s;

    iget-object v2, p0, LQ2/s;->f:LQ2/s;

    invoke-static {v2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v3, p0, LQ2/s;->g:LQ2/s;

    iput-object v3, v2, LQ2/s;->g:LQ2/s;

    iput-object v1, p0, LQ2/s;->f:LQ2/s;

    iput-object v1, p0, LQ2/s;->g:LQ2/s;

    return-object v0
.end method

.method public final b(LQ2/s;)V
    .locals 1

    const-string v0, "segment"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p0, p1, LQ2/s;->g:LQ2/s;

    iget-object v0, p0, LQ2/s;->f:LQ2/s;

    iput-object v0, p1, LQ2/s;->f:LQ2/s;

    iget-object v0, p0, LQ2/s;->f:LQ2/s;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iput-object p1, v0, LQ2/s;->g:LQ2/s;

    iput-object p1, p0, LQ2/s;->f:LQ2/s;

    return-void
.end method

.method public final c()LQ2/s;
    .locals 7

    const/4 v0, 0x1

    iput-boolean v0, p0, LQ2/s;->d:Z

    new-instance v0, LQ2/s;

    iget v3, p0, LQ2/s;->b:I

    iget v4, p0, LQ2/s;->c:I

    const/4 v5, 0x1

    const/4 v6, 0x0

    iget-object v2, p0, LQ2/s;->a:[B

    move-object v1, v0

    invoke-direct/range {v1 .. v6}, LQ2/s;-><init>([BIIZZ)V

    return-object v0
.end method

.method public final d(LQ2/s;I)V
    .locals 5

    const-string v0, "sink"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p1, LQ2/s;->e:Z

    if-eqz v0, :cond_3

    iget v0, p1, LQ2/s;->c:I

    add-int v1, v0, p2

    iget-object v2, p1, LQ2/s;->a:[B

    const/16 v3, 0x2000

    if-le v1, v3, :cond_2

    iget-boolean v4, p1, LQ2/s;->d:Z

    if-nez v4, :cond_1

    iget v4, p1, LQ2/s;->b:I

    sub-int/2addr v1, v4

    if-gt v1, v3, :cond_0

    const/4 v1, 0x0

    invoke-static {v1, v4, v0, v2, v2}, LY1/h;->V(III[B[B)V

    iget v0, p1, LQ2/s;->c:I

    iget v3, p1, LQ2/s;->b:I

    sub-int/2addr v0, v3

    iput v0, p1, LQ2/s;->c:I

    iput v1, p1, LQ2/s;->b:I

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    :cond_2
    :goto_0
    iget v0, p1, LQ2/s;->c:I

    iget v1, p0, LQ2/s;->b:I

    add-int v3, v1, p2

    iget-object v4, p0, LQ2/s;->a:[B

    invoke-static {v0, v1, v3, v4, v2}, LY1/h;->V(III[B[B)V

    iget v0, p1, LQ2/s;->c:I

    add-int/2addr v0, p2

    iput v0, p1, LQ2/s;->c:I

    iget p1, p0, LQ2/s;->b:I

    add-int/2addr p1, p2

    iput p1, p0, LQ2/s;->b:I

    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "only owner can write"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
