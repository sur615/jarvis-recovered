.class public final Lw2/f;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:Lw2/e;

.field public c:Lv2/w;

.field public d:Lv2/b;

.field public e:Z

.field public synthetic f:Ljava/lang/Object;

.field public g:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lw2/f;->f:Ljava/lang/Object;

    iget p1, p0, Lw2/f;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lw2/f;->g:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    invoke-static {p1, p1, v0, p0}, Lw2/r;->d(Lw2/e;Lv2/i;ZLd2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
