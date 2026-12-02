.class public final Lv2/d;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lv2/e;

.field public d:I


# direct methods
.method public constructor <init>(Lv2/e;Ld2/c;)V
    .locals 0

    iput-object p1, p0, Lv2/d;->c:Lv2/e;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, Lv2/d;->b:Ljava/lang/Object;

    iget p1, p0, Lv2/d;->d:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lv2/d;->d:I

    const/4 v2, 0x0

    const-wide/16 v3, 0x0

    iget-object v0, p0, Lv2/d;->c:Lv2/e;

    const/4 v1, 0x0

    move-object v5, p0

    invoke-virtual/range {v0 .. v5}, Lv2/e;->z(Lv2/n;IJLd2/c;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lc2/a;->b:Lc2/a;

    if-ne p1, v0, :cond_0

    return-object p1

    :cond_0
    new-instance v0, Lv2/m;

    invoke-direct {v0, p1}, Lv2/m;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method
