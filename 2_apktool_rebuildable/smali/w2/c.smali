.class public final Lw2/c;
.super LZ/g;
.source "SourceFile"


# instance fields
.field public final f:Lk2/p;


# direct methods
.method public constructor <init>(Lk2/p;Lb2/i;ILv2/a;)V
    .locals 0

    invoke-direct {p0, p2, p3, p4}, LZ/g;-><init>(Lb2/i;ILv2/a;)V

    iput-object p1, p0, Lw2/c;->f:Lk2/p;

    return-void
.end method


# virtual methods
.method public final a(Lv2/u;Lb2/d;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p2, Lw2/b;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lw2/b;

    iget v1, v0, Lw2/b;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lw2/b;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, Lw2/b;

    check-cast p2, Ld2/c;

    invoke-direct {v0, p0, p2}, Lw2/b;-><init>(Lw2/c;Ld2/c;)V

    :goto_0
    iget-object p2, v0, Lw2/b;->c:Ljava/lang/Object;

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, Lw2/b;->e:I

    sget-object v3, LX1/j;->a:LX1/j;

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, Lw2/b;->b:Lv2/u;

    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V

    iput-object p1, v0, Lw2/b;->b:Lv2/u;

    iput v4, v0, Lw2/b;->e:I

    iget-object p2, p0, Lw2/c;->f:Lk2/p;

    invoke-interface {p2, p1, v0}, Lk2/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    goto :goto_1

    :cond_3
    move-object p2, v3

    :goto_1
    if-ne p2, v1, :cond_4

    return-object v1

    :cond_4
    :goto_2
    check-cast p1, Lv2/t;

    iget-object p1, p1, Lv2/t;->e:Lv2/e;

    invoke-virtual {p1}, Lv2/e;->t()Z

    move-result p1

    if-eqz p1, :cond_5

    return-object v3

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "\'awaitClose { yourCallbackOrListener.cancel() }\' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "block["

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lw2/c;->f:Lk2/p;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "] -> "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-super {p0}, LZ/g;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
