.class public final Lw2/l;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/q;


# instance fields
.field public final synthetic b:I

.field public c:I

.field public synthetic d:Lw2/e;

.field public synthetic e:[Ljava/lang/Object;

.field public final synthetic f:Ld2/h;


# direct methods
.method public constructor <init>(Lb2/d;LH1/D;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lw2/l;->b:I

    .line 1
    check-cast p2, Ld2/h;

    iput-object p2, p0, Lw2/l;->f:Ld2/h;

    const/4 p2, 0x3

    invoke-direct {p0, p2, p1}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method

.method public constructor <init>(Lk2/q;Lb2/d;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lw2/l;->b:I

    .line 2
    check-cast p1, Ld2/h;

    iput-object p1, p0, Lw2/l;->f:Ld2/h;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lw2/l;->b:I

    check-cast p1, Lw2/e;

    check-cast p2, [Ljava/lang/Object;

    check-cast p3, Lb2/d;

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lw2/l;

    iget-object v1, p0, Lw2/l;->f:Ld2/h;

    invoke-direct {v0, v1, p3}, Lw2/l;-><init>(Lk2/q;Lb2/d;)V

    iput-object p1, v0, Lw2/l;->d:Lw2/e;

    iput-object p2, v0, Lw2/l;->e:[Ljava/lang/Object;

    sget-object p1, LX1/j;->a:LX1/j;

    invoke-virtual {v0, p1}, Lw2/l;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_0
    new-instance v0, Lw2/l;

    iget-object v1, p0, Lw2/l;->f:Ld2/h;

    check-cast v1, LH1/D;

    invoke-direct {v0, p3, v1}, Lw2/l;-><init>(Lb2/d;LH1/D;)V

    iput-object p1, v0, Lw2/l;->d:Lw2/e;

    iput-object p2, v0, Lw2/l;->e:[Ljava/lang/Object;

    sget-object p1, LX1/j;->a:LX1/j;

    invoke-virtual {v0, p1}, Lw2/l;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, Lw2/l;->b:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, Lw2/l;->c:I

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
    iget-object v1, p0, Lw2/l;->d:Lw2/e;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object v1, p0, Lw2/l;->d:Lw2/e;

    iget-object p1, p0, Lw2/l;->e:[Ljava/lang/Object;

    const/4 v4, 0x0

    aget-object v4, p1, v4

    aget-object p1, p1, v3

    iput-object v1, p0, Lw2/l;->d:Lw2/e;

    iput v3, p0, Lw2/l;->c:I

    iget-object v3, p0, Lw2/l;->f:Ld2/h;

    invoke-interface {v3, v4, p1, p0}, Lk2/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_2

    :cond_3
    :goto_0
    const/4 v3, 0x0

    iput-object v3, p0, Lw2/l;->d:Lw2/e;

    iput v2, p0, Lw2/l;->c:I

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

    iget v1, p0, Lw2/l;->c:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_7

    if-eq v1, v3, :cond_6

    if-ne v1, v2, :cond_5

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    iget-object v1, p0, Lw2/l;->d:Lw2/e;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_4

    :cond_7
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object v1, p0, Lw2/l;->d:Lw2/e;

    iget-object p1, p0, Lw2/l;->e:[Ljava/lang/Object;

    const/4 v4, 0x0

    aget-object v4, p1, v4

    aget-object v5, p1, v3

    aget-object v6, p1, v2

    const/4 v7, 0x3

    aget-object p1, p1, v7

    iput-object v1, p0, Lw2/l;->d:Lw2/e;

    iput v3, p0, Lw2/l;->c:I

    iget-object v3, p0, Lw2/l;->f:Ld2/h;

    check-cast v3, LH1/D;

    iget v3, v3, LH1/D;->b:I

    packed-switch v3, :pswitch_data_1

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    check-cast v6, Lcom/jarvis/assistant/data/model/ConversationState;

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    new-instance v5, LH1/D;

    const/4 v7, 0x5

    const/4 v8, 0x1

    invoke-direct {v5, v7, p0, v8}, LH1/D;-><init>(ILb2/d;I)V

    iput-boolean v3, v5, LH1/D;->c:Z

    iput-boolean v4, v5, LH1/D;->d:Z

    iput-object v6, v5, LH1/D;->f:Ljava/lang/Object;

    iput-boolean p1, v5, LH1/D;->e:Z

    sget-object p1, LX1/j;->a:LX1/j;

    invoke-virtual {v5, p1}, LH1/D;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_3

    :pswitch_1
    check-cast v4, LB1/o;

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    new-instance v6, LH1/D;

    const/4 v7, 0x5

    const/4 v8, 0x0

    invoke-direct {v6, v7, p0, v8}, LH1/D;-><init>(ILb2/d;I)V

    iput-object v4, v6, LH1/D;->f:Ljava/lang/Object;

    iput-boolean v3, v6, LH1/D;->c:Z

    iput-boolean v5, v6, LH1/D;->d:Z

    iput-boolean p1, v6, LH1/D;->e:Z

    sget-object p1, LX1/j;->a:LX1/j;

    invoke-virtual {v6, p1}, LH1/D;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    :goto_3
    if-ne p1, v0, :cond_8

    goto :goto_6

    :cond_8
    :goto_4
    const/4 v3, 0x0

    iput-object v3, p0, Lw2/l;->d:Lw2/e;

    iput v2, p0, Lw2/l;->c:I

    invoke-interface {v1, p1, p0}, Lw2/e;->a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_9

    goto :goto_6

    :cond_9
    :goto_5
    sget-object v0, LX1/j;->a:LX1/j;

    :goto_6
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1
    .end packed-switch
.end method
