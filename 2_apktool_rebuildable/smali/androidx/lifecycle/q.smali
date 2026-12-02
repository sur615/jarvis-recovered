.class public final Landroidx/lifecycle/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/t;
.implements Lt2/t;


# instance fields
.field public final b:Landroidx/lifecycle/x;

.field public final c:Lb2/i;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/x;Lb2/i;)V
    .locals 1

    const-string v0, "coroutineContext"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/lifecycle/q;->b:Landroidx/lifecycle/x;

    iput-object p2, p0, Landroidx/lifecycle/q;->c:Lb2/i;

    iget-object p1, p1, Landroidx/lifecycle/x;->d:Landroidx/lifecycle/o;

    sget-object v0, Landroidx/lifecycle/o;->b:Landroidx/lifecycle/o;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    invoke-static {p2, p1}, Lt2/v;->d(Lb2/i;Ljava/util/concurrent/CancellationException;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/v;Landroidx/lifecycle/n;)V
    .locals 1

    iget-object p1, p0, Landroidx/lifecycle/q;->b:Landroidx/lifecycle/x;

    iget-object p2, p1, Landroidx/lifecycle/x;->d:Landroidx/lifecycle/o;

    sget-object v0, Landroidx/lifecycle/o;->b:Landroidx/lifecycle/o;

    invoke-virtual {p2, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result p2

    if-gtz p2, :cond_0

    invoke-virtual {p1, p0}, Landroidx/lifecycle/x;->f(Landroidx/lifecycle/u;)V

    const/4 p1, 0x0

    iget-object p2, p0, Landroidx/lifecycle/q;->c:Lb2/i;

    invoke-static {p2, p1}, Lt2/v;->d(Lb2/i;Ljava/util/concurrent/CancellationException;)V

    :cond_0
    return-void
.end method

.method public final g()Lb2/i;
    .locals 1

    iget-object v0, p0, Landroidx/lifecycle/q;->c:Lb2/i;

    return-object v0
.end method
