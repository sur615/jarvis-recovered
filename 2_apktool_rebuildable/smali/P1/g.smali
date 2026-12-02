.class public final synthetic LP1/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/jarvis/assistant/data/model/ChatTurn;


# direct methods
.method public synthetic constructor <init>(LP1/i;Landroid/content/Context;Lcom/jarvis/assistant/data/model/ChatTurn;I)V
    .locals 0

    .line 1
    iput p4, p0, LP1/g;->b:I

    iput-object p2, p0, LP1/g;->c:Ljava/lang/Object;

    iput-object p3, p0, LP1/g;->d:Lcom/jarvis/assistant/data/model/ChatTurn;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LP1/j;Lcom/jarvis/assistant/data/model/ChatTurn;)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, LP1/g;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP1/g;->c:Ljava/lang/Object;

    iput-object p2, p0, LP1/g;->d:Lcom/jarvis/assistant/data/model/ChatTurn;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget p1, p0, LP1/g;->b:I

    packed-switch p1, :pswitch_data_0

    iget-object p1, p0, LP1/g;->c:Ljava/lang/Object;

    check-cast p1, LP1/j;

    iget-object p1, p1, LP1/j;->e:LH1/c;

    if-eqz p1, :cond_0

    iget-object v0, p0, LP1/g;->d:Lcom/jarvis/assistant/data/model/ChatTurn;

    invoke-virtual {v0}, Lcom/jarvis/assistant/data/model/ChatTurn;->getUserTranscript()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LH1/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void

    :pswitch_0
    iget-object p1, p0, LP1/g;->c:Ljava/lang/Object;

    check-cast p1, Landroid/content/Context;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, p0, LP1/g;->d:Lcom/jarvis/assistant/data/model/ChatTurn;

    invoke-virtual {v0}, Lcom/jarvis/assistant/data/model/ChatTurn;->getJarvisResponse()Ljava/lang/String;

    move-result-object v0

    const-string v1, "clipboard"

    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type android.content.ClipboardManager"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v1, Landroid/content/ClipboardManager;

    const-string v2, "Jarvis response"

    invoke-static {v2, v0}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    const-string v0, "Copied to clipboard"

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void

    :pswitch_1
    iget-object p1, p0, LP1/g;->c:Ljava/lang/Object;

    check-cast p1, Landroid/content/Context;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, p0, LP1/g;->d:Lcom/jarvis/assistant/data/model/ChatTurn;

    invoke-virtual {v0}, Lcom/jarvis/assistant/data/model/ChatTurn;->getUserTranscript()Ljava/lang/String;

    move-result-object v0

    const-string v1, "clipboard"

    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type android.content.ClipboardManager"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v1, Landroid/content/ClipboardManager;

    const-string v2, "User message"

    invoke-static {v2, v0}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    const-string v0, "Copied to clipboard"

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
