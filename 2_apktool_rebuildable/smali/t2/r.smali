.class public abstract Lt2/r;
.super Lb2/a;
.source "SourceFile"

# interfaces
.implements Lb2/f;


# static fields
.field public static final c:Lt2/q;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lt2/q;

    sget-object v1, Lb2/e;->b:Lb2/e;

    sget-object v2, Lt2/p;->b:Lt2/p;

    invoke-direct {v0, v1, v2}, Lt2/q;-><init>(Lb2/h;Lk2/l;)V

    sput-object v0, Lt2/r;->c:Lt2/q;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    sget-object v0, Lb2/e;->b:Lb2/e;

    invoke-direct {p0, v0}, Lb2/a;-><init>(Lb2/h;)V

    return-void
.end method


# virtual methods
.method public final get(Lb2/h;)Lb2/g;
    .locals 3

    const-string v0, "key"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    instance-of v0, p1, Lt2/q;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    check-cast p1, Lt2/q;

    iget-object v0, p0, Lb2/a;->b:Lb2/h;

    if-eq v0, p1, :cond_0

    iget-object v2, p1, Lt2/q;->c:Lb2/h;

    if-ne v2, v0, :cond_2

    :cond_0
    iget-object p1, p1, Lt2/q;->b:Lkotlin/jvm/internal/j;

    invoke-interface {p1, p0}, Lk2/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lb2/g;

    if-eqz p1, :cond_2

    move-object v1, p1

    goto :goto_0

    :cond_1
    sget-object v0, Lb2/e;->b:Lb2/e;

    if-ne v0, p1, :cond_2

    move-object v1, p0

    :cond_2
    :goto_0
    return-object v1
.end method

.method public abstract k(Lb2/i;Ljava/lang/Runnable;)V
.end method

.method public l(Lb2/i;Ljava/lang/Runnable;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, Lt2/r;->k(Lb2/i;Ljava/lang/Runnable;)V

    return-void
.end method

.method public m()Z
    .locals 1

    instance-of v0, p0, Lt2/s0;

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public final minusKey(Lb2/h;)Lb2/i;
    .locals 3

    const-string v0, "key"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    instance-of v0, p1, Lt2/q;

    sget-object v1, Lb2/j;->b:Lb2/j;

    if-eqz v0, :cond_2

    check-cast p1, Lt2/q;

    iget-object v0, p0, Lb2/a;->b:Lb2/h;

    if-eq v0, p1, :cond_0

    iget-object v2, p1, Lt2/q;->c:Lb2/h;

    if-ne v2, v0, :cond_1

    :cond_0
    iget-object p1, p1, Lt2/q;->b:Lkotlin/jvm/internal/j;

    invoke-interface {p1, p0}, Lk2/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lb2/g;

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    move-object v1, p0

    goto :goto_0

    :cond_2
    sget-object v0, Lb2/e;->b:Lb2/e;

    if-ne v0, p1, :cond_1

    :goto_0
    return-object v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x40

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lt2/v;->k(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
