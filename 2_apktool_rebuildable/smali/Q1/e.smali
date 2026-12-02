.class public final synthetic LQ1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    iput p2, p0, LQ1/e;->b:I

    iput-object p1, p0, LQ1/e;->c:Ljava/lang/Object;

    iput-object p3, p0, LQ1/e;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    iget-object v0, p0, LQ1/e;->d:Ljava/lang/Object;

    iget-object v1, p0, LQ1/e;->c:Ljava/lang/Object;

    iget v2, p0, LQ1/e;->b:I

    packed-switch v2, :pswitch_data_0

    check-cast v1, Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result p2

    if-nez p2, :cond_0

    check-cast v0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->Q()LJ1/b;

    move-result-object p2

    invoke-virtual {p2, p1}, LJ1/b;->u(Ljava/lang/String;)V

    invoke-virtual {v0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->R()V

    :cond_0
    return-void

    :pswitch_0
    check-cast v1, [Ljava/lang/String;

    aget-object p2, v1, p2

    check-cast v0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->Q()LJ1/b;

    move-result-object v1

    invoke-virtual {v1, p2}, LJ1/b;->t(Ljava/lang/String;)V

    iget-object v0, v0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->t:Landroid/widget/TextView;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void

    :pswitch_1
    sget p1, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->H:I

    check-cast v1, Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    invoke-static {v1}, Landroidx/lifecycle/Y;->e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;

    move-result-object p1

    new-instance p2, LR1/e;

    check-cast v0, LI1/j;

    const/4 v2, 0x0

    invoke-direct {p2, v1, v0, v2}, LR1/e;-><init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;LI1/j;Lb2/d;)V

    const/4 v0, 0x3

    invoke-static {p1, v2, v2, p2, v0}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    return-void

    :pswitch_2
    check-cast v1, [Ljava/lang/String;

    aget-object p2, v1, p2

    check-cast v0, LQ1/v;

    invoke-virtual {v0}, LQ1/v;->S()LJ1/b;

    move-result-object v1

    invoke-virtual {v1, p2}, LJ1/b;->t(Ljava/lang/String;)V

    iget-object v0, v0, LQ1/v;->V:LL1/i;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/i;->t:Landroid/widget/TextView;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
