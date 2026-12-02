.class public final LQ1/B;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/r;


# instance fields
.field public synthetic b:Z

.field public synthetic c:Lcom/jarvis/assistant/data/model/ConversationState;

.field public synthetic d:Z


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-boolean p1, p0, LQ1/B;->b:Z

    iget-object v0, p0, LQ1/B;->c:Lcom/jarvis/assistant/data/model/ConversationState;

    iget-boolean v1, p0, LQ1/B;->d:Z

    new-instance v2, LX1/h;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-direct {v2, p1, v0, v1}, LX1/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;)V

    return-object v2
.end method
