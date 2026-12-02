.class public final Lt2/z;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public synthetic b:Ljava/lang/Object;

.field public c:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lt2/z;->b:Ljava/lang/Object;

    iget p1, p0, Lt2/z;->c:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lt2/z;->c:I

    invoke-static {p0}, Lt2/v;->c(Ld2/c;)V

    sget-object p1, Lc2/a;->b:Lc2/a;

    return-object p1
.end method
