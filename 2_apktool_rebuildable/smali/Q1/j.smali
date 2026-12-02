.class public final LQ1/j;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/q;


# instance fields
.field public synthetic b:Z

.field public synthetic c:Z


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    check-cast p3, Lb2/d;

    new-instance v0, LQ1/j;

    const/4 v1, 0x3

    invoke-direct {v0, v1, p3}, Ld2/h;-><init>(ILb2/d;)V

    iput-boolean p1, v0, LQ1/j;->b:Z

    iput-boolean p2, v0, LQ1/j;->c:Z

    sget-object p1, LX1/j;->a:LX1/j;

    invoke-virtual {v0, p1}, LQ1/j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-boolean p1, p0, LQ1/j;->b:Z

    iget-boolean v0, p0, LQ1/j;->c:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v1, LX1/d;

    invoke-direct {v1, p1, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v1
.end method
