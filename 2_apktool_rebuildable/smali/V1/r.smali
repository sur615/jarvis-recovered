.class public final LV1/r;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:Landroid/location/Location;

.field public synthetic c:Ljava/lang/Object;

.field public d:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LV1/r;->c:Ljava/lang/Object;

    iget p1, p0, LV1/r;->d:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LV1/r;->d:I

    sget-object p1, LV1/u;->a:LC2/t;

    const/4 p1, 0x0

    invoke-static {p1, p0}, LV1/u;->a(Landroid/content/Context;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
