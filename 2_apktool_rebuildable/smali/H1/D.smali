.class public final LH1/D;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements LX1/a;


# instance fields
.field public final synthetic b:I

.field public synthetic c:Z

.field public synthetic d:Z

.field public synthetic e:Z

.field public synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILb2/d;I)V
    .locals 0

    iput p3, p0, LH1/D;->b:I

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, LH1/D;->b:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-boolean p1, p0, LH1/D;->c:Z

    iget-boolean v0, p0, LH1/D;->d:Z

    iget-object v1, p0, LH1/D;->f:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/data/model/ConversationState;

    iget-boolean v2, p0, LH1/D;->e:Z

    new-instance v3, LQ1/w;

    invoke-direct {v3, p1, v0, v1, v2}, LQ1/w;-><init>(ZZLcom/jarvis/assistant/data/model/ConversationState;Z)V

    return-object v3

    :pswitch_0
    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LH1/D;->f:Ljava/lang/Object;

    check-cast p1, LB1/o;

    iget-boolean v0, p0, LH1/D;->c:Z

    iget-boolean v1, p0, LH1/D;->d:Z

    iget-boolean v2, p0, LH1/D;->e:Z

    sget-object v3, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object v3

    invoke-virtual {v3}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v3

    invoke-virtual {v3}, LJ1/b;->m()Ljava/lang/String;

    move-result-object v3

    const-string v4, "always"

    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    if-nez v0, :cond_0

    if-nez v1, :cond_1

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v1, LX1/d;

    invoke-direct {v1, p1, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
