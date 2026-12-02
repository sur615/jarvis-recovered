.class public final Lc2/c;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:I

.field public final synthetic c:Lk2/p;

.field public final synthetic d:Lb2/d;


# direct methods
.method public constructor <init>(Lb2/d;Lb2/i;Lk2/p;Lb2/d;)V
    .locals 0

    iput-object p3, p0, Lc2/c;->c:Lk2/p;

    iput-object p4, p0, Lc2/c;->d:Lb2/d;

    invoke-direct {p0, p1, p2}, Ld2/c;-><init>(Lb2/d;Lb2/i;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lc2/c;->b:I

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    if-ne v0, v2, :cond_0

    iput v1, p0, Lc2/c;->b:I

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "This coroutine had already completed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iput v2, p0, Lc2/c;->b:I

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, Lc2/c;->c:Lk2/p;

    const-string v0, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1, p1}, Lkotlin/jvm/internal/w;->a(ILjava/lang/Object;)V

    iget-object v0, p0, Lc2/c;->d:Lb2/d;

    invoke-interface {p1, v0, p0}, Lk2/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    :goto_0
    return-object p1
.end method
