.class public final Ll0/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LB/a;

.field public b:I

.field public c:I

.field public d:I


# direct methods
.method public constructor <init>(LB/a;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Ll0/g;->b:I

    const/4 v0, -0x1

    iput v0, p0, Ll0/g;->c:I

    iput v0, p0, Ll0/g;->d:I

    iput-object p1, p0, Ll0/g;->a:LB/a;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget v0, p0, Ll0/g;->b:I

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v1, 0x1

    iget-object v2, p0, Ll0/g;->a:LB/a;

    if-eq v0, v1, :cond_3

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    goto :goto_0

    :cond_1
    iget v0, p0, Ll0/g;->c:I

    iget v1, p0, Ll0/g;->d:I

    iget-object v2, v2, LB/a;->c:Ljava/lang/Object;

    check-cast v2, Ll0/H;

    iget-object v2, v2, Ll0/M;->a:Ll0/N;

    invoke-virtual {v2, v0, v1}, Ll0/N;->c(II)V

    goto :goto_0

    :cond_2
    iget v0, p0, Ll0/g;->c:I

    iget v1, p0, Ll0/g;->d:I

    invoke-virtual {v2, v0, v1}, LB/a;->u(II)V

    goto :goto_0

    :cond_3
    iget v0, p0, Ll0/g;->c:I

    iget v1, p0, Ll0/g;->d:I

    invoke-virtual {v2, v0, v1}, LB/a;->s(II)V

    :goto_0
    const/4 v0, 0x0

    iput v0, p0, Ll0/g;->b:I

    return-void
.end method

.method public final b(II)V
    .locals 4

    iget v0, p0, Ll0/g;->b:I

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    iget v0, p0, Ll0/g;->c:I

    iget v2, p0, Ll0/g;->d:I

    add-int/2addr v2, v0

    if-gt p1, v2, :cond_0

    add-int v3, p1, p2

    if-lt v3, v0, :cond_0

    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    move-result p1

    iput p1, p0, Ll0/g;->c:I

    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result p1

    iget p2, p0, Ll0/g;->c:I

    sub-int/2addr p1, p2

    iput p1, p0, Ll0/g;->d:I

    return-void

    :cond_0
    invoke-virtual {p0}, Ll0/g;->a()V

    iput p1, p0, Ll0/g;->c:I

    iput p2, p0, Ll0/g;->d:I

    iput v1, p0, Ll0/g;->b:I

    return-void
.end method

.method public final c(II)V
    .locals 1

    invoke-virtual {p0}, Ll0/g;->a()V

    iget-object v0, p0, Ll0/g;->a:LB/a;

    iget-object v0, v0, LB/a;->c:Ljava/lang/Object;

    check-cast v0, Ll0/H;

    iget-object v0, v0, Ll0/M;->a:Ll0/N;

    invoke-virtual {v0, p1, p2}, Ll0/N;->b(II)V

    return-void
.end method
