.class public final synthetic LR1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk2/l;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;I)V
    .locals 0

    iput p2, p0, LR1/c;->b:I

    iput-object p1, p0, LR1/c;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LX1/j;->a:LX1/j;

    const-string v1, "CANCEL"

    const/4 v2, 0x1

    iget-object v3, p0, LR1/c;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    const-string v4, "memory"

    iget v5, p0, LR1/c;->b:I

    check-cast p1, LI1/j;

    packed-switch v5, :pswitch_data_0

    sget v5, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->H:I

    invoke-static {v4, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, LL0/b;

    invoke-direct {v4, v3}, LL0/b;-><init>(Landroid/content/Context;)V

    const-string v5, "Delete Memory"

    iget-object v6, v4, LE0/e;->c:Ljava/lang/Object;

    check-cast v6, Lh/b;

    iput-object v5, v6, Lh/b;->d:Ljava/lang/CharSequence;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v7, "Are you sure you want JARVIS to forget this fact?\n\n\""

    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v7, p1, LI1/j;->e:Ljava/lang/String;

    const-string v8, "\""

    invoke-static {v5, v7, v8}, LC1/a;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v6, Lh/b;->f:Ljava/lang/String;

    new-instance v5, LQ1/e;

    invoke-direct {v5, v3, v2, p1}, LQ1/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    const-string p1, "DELETE"

    invoke-virtual {v4, p1, v5}, LL0/b;->e(Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V

    iput-object v1, v6, Lh/b;->i:Ljava/lang/String;

    invoke-virtual {v4}, LE0/e;->d()V

    return-object v0

    :pswitch_0
    sget v5, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->H:I

    invoke-static {v4, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, Landroid/util/TypedValue;

    invoke-direct {v4}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {v3}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v5

    const v6, 0x7f040484

    invoke-virtual {v5, v6, v4, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v2, v4, Landroid/util/TypedValue;->data:I

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    const v2, 0x7f06032f

    invoke-static {v3, v2}, LE/b;->a(Landroid/content/Context;I)I

    move-result v2

    :goto_0
    new-instance v4, Landroid/widget/EditText;

    invoke-direct {v4, v3}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    iget-object v5, p1, LI1/j;->e:Ljava/lang/String;

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v4, v2}, Landroid/widget/TextView;->setTextColor(I)V

    const v2, 0x7f080081

    invoke-virtual {v4, v2}, Landroid/view/View;->setBackgroundResource(I)V

    const/16 v2, 0x18

    invoke-virtual {v4, v2, v2, v2, v2}, Landroid/view/View;->setPadding(IIII)V

    new-instance v5, Landroid/widget/LinearLayout;

    invoke-direct {v5, v3}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/16 v6, 0x10

    const/16 v7, 0x30

    invoke-virtual {v5, v7, v2, v7, v6}, Landroid/view/View;->setPadding(IIII)V

    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance v2, LL0/b;

    invoke-direct {v2, v3}, LL0/b;-><init>(Landroid/content/Context;)V

    const-string v6, "Edit Memory"

    iget-object v7, v2, LE0/e;->c:Ljava/lang/Object;

    check-cast v7, Lh/b;

    iput-object v6, v7, Lh/b;->d:Ljava/lang/CharSequence;

    iput-object v5, v7, Lh/b;->q:Landroid/view/View;

    new-instance v5, LR1/d;

    invoke-direct {v5, v4, v3, p1}, LR1/d;-><init>(Landroid/widget/EditText;Lcom/jarvis/assistant/ui/memory/MemoryActivity;LI1/j;)V

    const-string p1, "UPDATE"

    invoke-virtual {v2, p1, v5}, LL0/b;->e(Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V

    iput-object v1, v7, Lh/b;->i:Ljava/lang/String;

    invoke-virtual {v2}, LE0/e;->d()V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
