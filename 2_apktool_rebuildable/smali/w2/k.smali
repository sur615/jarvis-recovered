.class public final Lw2/k;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:Lk2/p;

.field public c:Lkotlin/jvm/internal/t;

.field public d:Lw2/j;

.field public synthetic e:Ljava/lang/Object;

.field public f:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lw2/k;->e:Ljava/lang/Object;

    iget p1, p0, Lw2/k;->f:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lw2/k;->f:I

    const/4 p1, 0x0

    invoke-static {p1, p1, p0}, Lw2/r;->e(Lw2/t;Lk2/p;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
