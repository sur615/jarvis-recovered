.class public final synthetic LP1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:LP1/e;


# direct methods
.method public synthetic constructor <init>(LP1/e;I)V
    .locals 0

    iput p2, p0, LP1/a;->b:I

    iput-object p1, p0, LP1/a;->c:LP1/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 5

    const/4 p1, 0x0

    const/4 v0, 0x0

    iget v1, p0, LP1/a;->b:I

    packed-switch v1, :pswitch_data_0

    iget-object p1, p0, LP1/a;->c:LP1/e;

    invoke-virtual {p1}, Ld0/t;->K()Landroid/content/Context;

    move-result-object p1

    const-string v1, "Attachment options"

    invoke-static {p1, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void

    :pswitch_0
    iget-object p1, p0, LP1/a;->c:LP1/e;

    invoke-virtual {p1}, Ld0/t;->K()Landroid/content/Context;

    move-result-object p1

    const-string v1, "Mode: Code & Assistant"

    invoke-static {p1, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void

    :pswitch_1
    iget-object p1, p0, LP1/a;->c:LP1/e;

    invoke-virtual {p1}, Ld0/t;->K()Landroid/content/Context;

    move-result-object p1

    const-string v1, "Persona: Jarvis Active"

    invoke-static {p1, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void

    :pswitch_2
    iget-object v1, p0, LP1/a;->c:LP1/e;

    invoke-virtual {v1}, Ld0/t;->g()Lh/i;

    move-result-object v1

    instance-of v2, v1, Lcom/jarvis/assistant/ui/home/MainActivity;

    if-eqz v2, :cond_0

    move-object p1, v1

    check-cast p1, Lcom/jarvis/assistant/ui/home/MainActivity;

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1, v0}, Lcom/jarvis/assistant/ui/home/MainActivity;->z(I)V

    :cond_1
    return-void

    :pswitch_3
    new-instance p1, LE0/e;

    iget-object v0, p0, LP1/a;->c:LP1/e;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p1, v0}, LE0/e;-><init>(Landroid/content/Context;)V

    const-string v0, "New Conversation"

    iget-object v1, p1, LE0/e;->c:Ljava/lang/Object;

    check-cast v1, Lh/b;

    iput-object v0, v1, Lh/b;->d:Ljava/lang/CharSequence;

    const-string v0, "Start a new conversation and clear current history?"

    iput-object v0, v1, Lh/b;->f:Ljava/lang/String;

    new-instance v0, LP1/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const-string v2, "New Chat"

    iput-object v2, v1, Lh/b;->g:Ljava/lang/String;

    iput-object v0, v1, Lh/b;->h:Landroid/content/DialogInterface$OnClickListener;

    const-string v0, "Cancel"

    iput-object v0, v1, Lh/b;->i:Ljava/lang/String;

    invoke-virtual {p1}, LE0/e;->d()V

    return-void

    :pswitch_4
    iget-object v0, p0, LP1/a;->c:LP1/e;

    iget-object v1, v0, LP1/e;->V:LL1/h;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v1, v1, LL1/h;->h:Ljava/lang/Object;

    check-cast v1, Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    const-string v2, ""

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_3

    :cond_2
    move-object v1, v2

    :cond_3
    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_4

    goto :goto_2

    :cond_4
    sget-object v3, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    sget-object v3, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz v3, :cond_5

    goto :goto_0

    :cond_5
    invoke-virtual {v0}, Ld0/t;->g()Lh/i;

    move-result-object v3

    instance-of v4, v3, Lcom/jarvis/assistant/ui/home/MainActivity;

    if-eqz v4, :cond_6

    move-object p1, v3

    check-cast p1, Lcom/jarvis/assistant/ui/home/MainActivity;

    :cond_6
    if-eqz p1, :cond_7

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/home/MainActivity;->y()V

    :cond_7
    :goto_0
    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-nez p1, :cond_8

    goto :goto_1

    :cond_8
    iget-object p1, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz p1, :cond_9

    invoke-virtual {p1, v1}, LM1/c;->f(Ljava/lang/String;)V

    :cond_9
    sget-object p1, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object p1

    invoke-virtual {p1}, Lcom/jarvis/assistant/JarvisApp;->a()LG1/h;

    move-result-object p1

    invoke-virtual {p1, v1, v2}, LG1/h;->b(Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    iget-object p1, v0, LP1/e;->V:LL1/h;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/h;->h:Ljava/lang/Object;

    check-cast p1, Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    if-eqz p1, :cond_a

    invoke-interface {p1}, Landroid/text/Editable;->clear()V

    :cond_a
    :goto_2
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
