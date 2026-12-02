.class public final Lw2/g;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/q;


# instance fields
.field public final synthetic b:I

.field public c:I

.field public synthetic d:Lw2/e;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ld2/h;


# direct methods
.method public constructor <init>(LR1/f;Lb2/d;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lw2/g;->b:I

    .line 1
    iput-object p1, p0, Lw2/g;->f:Ld2/h;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method

.method public constructor <init>(Lb2/d;LQ1/B;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lw2/g;->b:I

    .line 2
    iput-object p2, p0, Lw2/g;->f:Ld2/h;

    const/4 p2, 0x3

    invoke-direct {p0, p2, p1}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lw2/g;->b:I

    check-cast p1, Lw2/e;

    packed-switch v0, :pswitch_data_0

    check-cast p2, [Ljava/lang/Object;

    check-cast p3, Lb2/d;

    new-instance v0, Lw2/g;

    iget-object v1, p0, Lw2/g;->f:Ld2/h;

    check-cast v1, LQ1/B;

    invoke-direct {v0, p3, v1}, Lw2/g;-><init>(Lb2/d;LQ1/B;)V

    iput-object p1, v0, Lw2/g;->d:Lw2/e;

    iput-object p2, v0, Lw2/g;->e:Ljava/lang/Object;

    sget-object p1, LX1/j;->a:LX1/j;

    invoke-virtual {v0, p1}, Lw2/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p3, Lb2/d;

    new-instance v0, Lw2/g;

    iget-object v1, p0, Lw2/g;->f:Ld2/h;

    check-cast v1, LR1/f;

    invoke-direct {v0, v1, p3}, Lw2/g;-><init>(LR1/f;Lb2/d;)V

    iput-object p1, v0, Lw2/g;->d:Lw2/e;

    iput-object p2, v0, Lw2/g;->e:Ljava/lang/Object;

    sget-object p1, LX1/j;->a:LX1/j;

    invoke-virtual {v0, p1}, Lw2/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, Lw2/g;->b:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, Lw2/g;->c:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lw2/g;->d:Lw2/e;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object v1, p0, Lw2/g;->d:Lw2/e;

    iget-object p1, p0, Lw2/g;->e:Ljava/lang/Object;

    check-cast p1, [Ljava/lang/Object;

    const/4 v4, 0x0

    aget-object v4, p1, v4

    aget-object v5, p1, v3

    aget-object p1, p1, v2

    iput-object v1, p0, Lw2/g;->d:Lw2/e;

    iput v3, p0, Lw2/g;->c:I

    iget-object v3, p0, Lw2/g;->f:Ld2/h;

    check-cast v3, LQ1/B;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    check-cast v5, Lcom/jarvis/assistant/data/model/ConversationState;

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    move-object v4, p0

    check-cast v4, Lb2/d;

    new-instance v6, LQ1/B;

    const/4 v7, 0x4

    invoke-direct {v6, v7, v4}, Ld2/h;-><init>(ILb2/d;)V

    iput-boolean v3, v6, LQ1/B;->b:Z

    iput-object v5, v6, LQ1/B;->c:Lcom/jarvis/assistant/data/model/ConversationState;

    iput-boolean p1, v6, LQ1/B;->d:Z

    sget-object p1, LX1/j;->a:LX1/j;

    invoke-virtual {v6, p1}, LQ1/B;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_2

    :cond_3
    :goto_0
    const/4 v3, 0x0

    iput-object v3, p0, Lw2/g;->d:Lw2/e;

    iput v2, p0, Lw2/g;->c:I

    invoke-interface {v1, p1, p0}, Lw2/e;->a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    sget-object v0, LX1/j;->a:LX1/j;

    :goto_2
    return-object v0

    :pswitch_0
    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, Lw2/g;->c:I

    sget-object v2, LX1/j;->a:LX1/j;

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v1, :cond_7

    if-eq v1, v4, :cond_6

    if-ne v1, v3, :cond_5

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_4

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    iget-object v1, p0, Lw2/g;->d:Lw2/e;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_3

    :cond_7
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object v1, p0, Lw2/g;->d:Lw2/e;

    iget-object p1, p0, Lw2/g;->e:Ljava/lang/Object;

    iput-object v1, p0, Lw2/g;->d:Lw2/e;

    iput v4, p0, Lw2/g;->c:I

    iget-object v4, p0, Lw2/g;->f:Ld2/h;

    check-cast v4, LR1/f;

    invoke-virtual {v4, p1, p0}, LR1/f;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-ne v2, v0, :cond_8

    goto :goto_5

    :cond_8
    move-object p1, v2

    :goto_3
    const/4 v4, 0x0

    iput-object v4, p0, Lw2/g;->d:Lw2/e;

    iput v3, p0, Lw2/g;->c:I

    invoke-interface {v1, p1, p0}, Lw2/e;->a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_9

    goto :goto_5

    :cond_9
    :goto_4
    move-object v0, v2

    :goto_5
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
