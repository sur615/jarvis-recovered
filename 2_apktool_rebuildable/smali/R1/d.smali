.class public final synthetic LR1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Landroid/widget/EditText;

.field public final synthetic d:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/EditText;Landroid/widget/Spinner;Lcom/jarvis/assistant/ui/memory/MemoryActivity;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LR1/d;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR1/d;->c:Landroid/widget/EditText;

    iput-object p2, p0, LR1/d;->e:Ljava/lang/Object;

    iput-object p3, p0, LR1/d;->d:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/widget/EditText;Lcom/jarvis/assistant/ui/memory/MemoryActivity;LI1/j;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LR1/d;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR1/d;->c:Landroid/widget/EditText;

    iput-object p2, p0, LR1/d;->d:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    iput-object p3, p0, LR1/d;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 5

    const/4 p1, 0x3

    const/4 p2, 0x0

    iget-object v0, p0, LR1/d;->e:Ljava/lang/Object;

    iget-object v1, p0, LR1/d;->d:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    iget-object v2, p0, LR1/d;->c:Landroid/widget/EditText;

    iget v3, p0, LR1/d;->b:I

    packed-switch v3, :pswitch_data_0

    sget v3, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->H:I

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-static {v1}, Landroidx/lifecycle/Y;->e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;

    move-result-object v3

    new-instance v4, LR1/j;

    check-cast v0, LI1/j;

    invoke-direct {v4, v1, v0, v2, p2}, LR1/j;-><init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;LI1/j;Ljava/lang/String;Lb2/d;)V

    invoke-static {v3, p2, p2, v4, p1}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    :cond_0
    return-void

    :pswitch_0
    sget v3, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->H:I

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    check-cast v0, Landroid/widget/Spinner;

    invoke-virtual {v0}, Landroid/widget/AdapterView;->getSelectedItem()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_1

    invoke-static {v1}, Landroidx/lifecycle/Y;->e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;

    move-result-object v3

    new-instance v4, LR1/i;

    invoke-direct {v4, v1, v2, v0, p2}, LR1/i;-><init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;Ljava/lang/String;Ljava/lang/String;Lb2/d;)V

    invoke-static {v3, p2, p2, v4, p1}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    :cond_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
