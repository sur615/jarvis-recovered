.class public final Lh0/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;
.implements Lt2/t;


# instance fields
.field public final b:Lb2/i;


# direct methods
.method public constructor <init>(Lb2/i;)V
    .locals 1

    const-string v0, "coroutineContext"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/a;->b:Lb2/i;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    const/4 v0, 0x0

    iget-object v1, p0, Lh0/a;->b:Lb2/i;

    invoke-static {v1, v0}, Lt2/v;->d(Lb2/i;Ljava/util/concurrent/CancellationException;)V

    return-void
.end method

.method public final g()Lb2/i;
    .locals 1

    iget-object v0, p0, Lh0/a;->b:Lb2/i;

    return-object v0
.end method
