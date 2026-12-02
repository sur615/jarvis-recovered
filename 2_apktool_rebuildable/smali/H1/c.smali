.class public final synthetic LH1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk2/l;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LH1/c;->b:I

    iput-object p2, p0, LH1/c;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LH1/c;->b:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/String;

    const-string v0, "text"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LH1/c;->c:Ljava/lang/Object;

    check-cast v0, LP1/e;

    iget-object v1, v0, LP1/e;->V:LL1/h;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v1, v1, LL1/h;->h:Ljava/lang/Object;

    check-cast v1, Landroid/widget/EditText;

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, v0, LP1/e;->V:LL1/h;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v1, v1, LL1/h;->h:Ljava/lang/Object;

    check-cast v1, Landroid/widget/EditText;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    invoke-virtual {v1, p1}, Landroid/widget/EditText;->setSelection(I)V

    iget-object p1, v0, LP1/e;->V:LL1/h;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/h;->h:Ljava/lang/Object;

    check-cast p1, Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, p0, LH1/c;->c:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz p1, :cond_0

    sget-object p1, Lcom/jarvis/assistant/data/model/ConversationState;->SPEAKING:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {v0, p1}, Lcom/jarvis/assistant/background/JarvisConversationService;->f0(Lcom/jarvis/assistant/data/model/ConversationState;)V

    goto :goto_0

    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iput-wide v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->n:J

    invoke-virtual {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->X()V

    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->D0:Lw2/v;

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    sget-object p1, Lcom/jarvis/assistant/data/model/ConversationState;->IDLE:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {v0, p1}, Lcom/jarvis/assistant/background/JarvisConversationService;->f0(Lcom/jarvis/assistant/data/model/ConversationState;)V

    :cond_1
    :goto_0
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :pswitch_1
    check-cast p1, Ljava/lang/String;

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    const-string v0, "k"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LH1/c;->c:Ljava/lang/Object;

    check-cast v0, Lorg/json/JSONObject;

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "="

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
