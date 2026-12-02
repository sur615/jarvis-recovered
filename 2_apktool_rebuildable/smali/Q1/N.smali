.class public final LQ1/N;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/q;


# instance fields
.field public synthetic b:Z

.field public synthetic c:Ljava/lang/String;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    check-cast p2, Ljava/lang/String;

    check-cast p3, Lb2/d;

    new-instance v0, LQ1/N;

    const/4 v1, 0x3

    invoke-direct {v0, v1, p3}, Ld2/h;-><init>(ILb2/d;)V

    iput-boolean p1, v0, LQ1/N;->b:Z

    iput-object p2, v0, LQ1/N;->c:Ljava/lang/String;

    sget-object p1, LX1/j;->a:LX1/j;

    invoke-virtual {v0, p1}, LQ1/N;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-boolean p1, p0, LQ1/N;->b:Z

    iget-object v0, p0, LQ1/N;->c:Ljava/lang/String;

    if-eqz p1, :cond_0

    const-string v0, "STANDBY"

    :cond_0
    return-object v0
.end method
