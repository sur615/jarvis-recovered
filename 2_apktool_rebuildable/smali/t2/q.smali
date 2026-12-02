.class public final Lt2/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb2/h;


# instance fields
.field public final b:Lkotlin/jvm/internal/j;

.field public final c:Lb2/h;


# direct methods
.method public constructor <init>(Lb2/h;Lk2/l;)V
    .locals 1

    const-string v0, "baseKey"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    check-cast p2, Lkotlin/jvm/internal/j;

    iput-object p2, p0, Lt2/q;->b:Lkotlin/jvm/internal/j;

    instance-of p2, p1, Lt2/q;

    if-eqz p2, :cond_0

    check-cast p1, Lt2/q;

    iget-object p1, p1, Lt2/q;->c:Lb2/h;

    :cond_0
    iput-object p1, p0, Lt2/q;->c:Lb2/h;

    return-void
.end method
