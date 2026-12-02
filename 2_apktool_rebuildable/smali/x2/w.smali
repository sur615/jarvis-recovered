.class public final Lx2/w;
.super Ld2/c;
.source "SourceFile"

# interfaces
.implements Lw2/e;


# instance fields
.field public final b:Lw2/e;

.field public final c:Lb2/i;

.field public final d:I

.field public e:Lb2/i;

.field public f:Lb2/d;


# direct methods
.method public constructor <init>(Lw2/e;Lb2/i;)V
    .locals 2

    sget-object v0, Lx2/t;->b:Lx2/t;

    sget-object v1, Lb2/j;->b:Lb2/j;

    invoke-direct {p0, v0, v1}, Ld2/c;-><init>(Lb2/d;Lb2/i;)V

    iput-object p1, p0, Lx2/w;->b:Lw2/e;

    iput-object p2, p0, Lx2/w;->c:Lb2/i;

    const/4 p1, 0x0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    sget-object v0, Lx2/v;->b:Lx2/v;

    invoke-interface {p2, p1, v0}, Lb2/i;->fold(Ljava/lang/Object;Lk2/p;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iput p1, p0, Lx2/w;->d:I

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;
    .locals 1

    :try_start_0
    invoke-virtual {p0, p2, p1}, Lx2/w;->b(Lb2/d;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object p2, Lc2/a;->b:Lc2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :catchall_0
    move-exception p1

    new-instance v0, Lx2/r;

    invoke-interface {p2}, Lb2/d;->getContext()Lb2/i;

    move-result-object p2

    invoke-direct {v0, p2, p1}, Lx2/r;-><init>(Lb2/i;Ljava/lang/Throwable;)V

    iput-object v0, p0, Lx2/w;->e:Lb2/i;

    throw p1
.end method

.method public final b(Lb2/d;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-interface {p1}, Lb2/d;->getContext()Lb2/i;

    move-result-object v0

    invoke-static {v0}, Lt2/v;->h(Lb2/i;)V

    iget-object v1, p0, Lx2/w;->e:Lb2/i;

    if-eq v1, v0, :cond_2

    instance-of v2, v1, Lx2/r;

    if-nez v2, :cond_1

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v2, Lx2/z;

    invoke-direct {v2, p0}, Lx2/z;-><init>(Lx2/w;)V

    invoke-interface {v0, v1, v2}, Lb2/i;->fold(Ljava/lang/Object;Lk2/p;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    iget v2, p0, Lx2/w;->d:I

    if-ne v1, v2, :cond_0

    iput-object v0, p0, Lx2/w;->e:Lb2/i;

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v1, "Flow invariant is violated:\n\t\tFlow was collected in "

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lx2/w;->c:Lb2/i;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ",\n\t\tbut emission happened in "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ".\n\t\tPlease refer to \'flow\' documentation or use \'flowOn\' instead"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    check-cast v1, Lx2/r;

    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "\n            Flow exception transparency is violated:\n                Previous \'emit\' call has thrown exception "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v1, Lx2/r;->b:Ljava/lang/Throwable;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", but then emission attempt of value \'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, "\' has been detected.\n                Emissions from \'catch\' blocks are prohibited in order to avoid unspecified behaviour, \'Flow.catch\' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ls2/k;->u0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_0
    iput-object p1, p0, Lx2/w;->f:Lb2/d;

    sget-object p1, Lx2/y;->a:Lx2/x;

    iget-object v0, p0, Lx2/w;->b:Lw2/e;

    const-string v1, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v0, p2, p0}, Lw2/e;->a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lc2/a;->b:Lc2/a;

    invoke-static {p1, p2}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    const/4 p2, 0x0

    iput-object p2, p0, Lx2/w;->f:Lb2/d;

    :cond_3
    return-object p1
.end method

.method public final getCallerFrame()Ld2/d;
    .locals 2

    iget-object v0, p0, Lx2/w;->f:Lb2/d;

    instance-of v1, v0, Ld2/d;

    if-eqz v1, :cond_0

    check-cast v0, Ld2/d;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final getContext()Lb2/i;
    .locals 1

    iget-object v0, p0, Lx2/w;->e:Lb2/i;

    if-nez v0, :cond_0

    sget-object v0, Lb2/j;->b:Lb2/j;

    :cond_0
    return-object v0
.end method

.method public final getStackTraceElement()Ljava/lang/StackTraceElement;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {p1}, LX1/f;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lx2/r;

    invoke-virtual {p0}, Lx2/w;->getContext()Lb2/i;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Lx2/r;-><init>(Lb2/i;Ljava/lang/Throwable;)V

    iput-object v1, p0, Lx2/w;->e:Lb2/i;

    :cond_0
    iget-object v0, p0, Lx2/w;->f:Lb2/d;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Lb2/d;->resumeWith(Ljava/lang/Object;)V

    :cond_1
    sget-object p1, Lc2/a;->b:Lc2/a;

    return-object p1
.end method
