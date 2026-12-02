.class public final synthetic LR1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;I)V
    .locals 0

    iput p2, p0, LR1/a;->b:I

    iput-object p1, p0, LR1/a;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 9

    iget-object p1, p0, LR1/a;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    iget v0, p0, LR1/a;->b:I

    packed-switch v0, :pswitch_data_0

    sget v0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->H:I

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v2, 0x30

    const/16 v3, 0x18

    const/16 v4, 0x10

    invoke-virtual {v0, v2, v3, v2, v4}, Landroid/view/View;->setPadding(IIII)V

    new-instance v2, Landroid/widget/Spinner;

    invoke-direct {v2, p1}, Landroid/widget/Spinner;-><init>(Landroid/content/Context;)V

    new-instance v5, Landroid/widget/ArrayAdapter;

    sget-object v6, LI1/j;->g:Ljava/util/List;

    const v7, 0x1090009

    invoke-direct {v5, p1, v7, v6}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;ILjava/util/List;)V

    invoke-virtual {v2, v5}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    const v5, 0x7f080081

    invoke-virtual {v2, v5}, Landroid/view/View;->setBackgroundResource(I)V

    invoke-virtual {v2, v4, v4, v4, v4}, Landroid/view/View;->setPadding(IIII)V

    new-instance v4, Landroid/util/TypedValue;

    invoke-direct {v4}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v6

    const v7, 0x7f040484

    invoke-virtual {v6, v7, v4, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v4, v4, Landroid/util/TypedValue;->data:I

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    const v4, 0x7f06032f

    invoke-static {p1, v4}, LE/b;->a(Landroid/content/Context;I)I

    move-result v4

    :goto_0
    new-instance v6, Landroid/util/TypedValue;

    invoke-direct {v6}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v7

    const v8, 0x7f040483

    invoke-virtual {v7, v8, v6, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v1, v6, Landroid/util/TypedValue;->data:I

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    const v1, 0x7f06032e

    invoke-static {p1, v1}, LE/b;->a(Landroid/content/Context;I)I

    move-result v1

    :goto_1
    new-instance v6, Landroid/widget/EditText;

    invoke-direct {v6, p1}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    const-string v7, "e.g., My favorite song is Believer"

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    invoke-virtual {v6, v4}, Landroid/widget/TextView;->setTextColor(I)V

    invoke-virtual {v6, v1}, Landroid/widget/TextView;->setHintTextColor(I)V

    invoke-virtual {v6, v5}, Landroid/view/View;->setBackgroundResource(I)V

    invoke-virtual {v6, v3, v3, v3, v3}, Landroid/view/View;->setPadding(IIII)V

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v4, -0x1

    const/4 v5, -0x2

    invoke-direct {v1, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    iput v3, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    invoke-virtual {v6, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    invoke-virtual {v0, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance v1, LL0/b;

    invoke-direct {v1, p1}, LL0/b;-><init>(Landroid/content/Context;)V

    const-string v3, "Add New Memory"

    iget-object v4, v1, LE0/e;->c:Ljava/lang/Object;

    check-cast v4, Lh/b;

    iput-object v3, v4, Lh/b;->d:Ljava/lang/CharSequence;

    iput-object v0, v4, Lh/b;->q:Landroid/view/View;

    new-instance v0, LR1/d;

    invoke-direct {v0, v6, v2, p1}, LR1/d;-><init>(Landroid/widget/EditText;Landroid/widget/Spinner;Lcom/jarvis/assistant/ui/memory/MemoryActivity;)V

    const-string p1, "SAVE"

    invoke-virtual {v1, p1, v0}, LL0/b;->e(Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V

    const-string p1, "CANCEL"

    iput-object p1, v4, Lh/b;->i:Ljava/lang/String;

    invoke-virtual {v1}, LE0/e;->d()V

    return-void

    :pswitch_0
    sget v0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->H:I

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
