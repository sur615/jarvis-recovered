.class public final LP1/f;
.super Ll0/c;
.source "SourceFile"


# instance fields
.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LP1/f;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    iget v0, p0, LP1/f;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LI1/j;

    check-cast p2, LI1/j;

    invoke-virtual {p1, p2}, LI1/j;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :pswitch_0
    check-cast p1, Lcom/jarvis/assistant/data/model/ChatTurn;

    check-cast p2, Lcom/jarvis/assistant/data/model/ChatTurn;

    invoke-virtual {p1, p2}, Lcom/jarvis/assistant/data/model/ChatTurn;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 2

    iget v0, p0, LP1/f;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LI1/j;

    check-cast p2, LI1/j;

    iget-wide v0, p1, LI1/j;->a:J

    iget-wide p1, p2, LI1/j;->a:J

    cmp-long p1, v0, p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1

    :pswitch_0
    check-cast p1, Lcom/jarvis/assistant/data/model/ChatTurn;

    check-cast p2, Lcom/jarvis/assistant/data/model/ChatTurn;

    invoke-virtual {p1}, Lcom/jarvis/assistant/data/model/ChatTurn;->getId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Lcom/jarvis/assistant/data/model/ChatTurn;->getId()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
