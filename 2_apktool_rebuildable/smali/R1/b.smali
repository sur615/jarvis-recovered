.class public final synthetic LR1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Landroid/widget/TextView;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;Ljava/lang/String;Ljava/util/List;Landroid/widget/TextView;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR1/b;->b:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    iput-object p2, p0, LR1/b;->c:Ljava/lang/String;

    iput-object p3, p0, LR1/b;->d:Ljava/util/List;

    iput-object p4, p0, LR1/b;->e:Landroid/widget/TextView;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 5

    iget-object p1, p0, LR1/b;->b:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    iget-object v0, p0, LR1/b;->c:Ljava/lang/String;

    iput-object v0, p1, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->F:Ljava/lang/String;

    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const v2, 0x7f04046e

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v0, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v0, v0, Landroid/util/TypedValue;->data:I

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const v0, 0x7f060315

    invoke-static {p1, v0}, LE/b;->a(Landroid/content/Context;I)I

    move-result v0

    :goto_0
    new-instance v1, Landroid/util/TypedValue;

    invoke-direct {v1}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v2

    const v4, 0x7f040485

    invoke-virtual {v2, v4, v1, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v1, v1, Landroid/util/TypedValue;->data:I

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    const v1, 0x7f060330

    invoke-static {p1, v1}, LE/b;->a(Landroid/content/Context;I)I

    move-result v1

    :goto_1
    iget-object v2, p0, LR1/b;->d:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LX1/d;

    iget-object v3, v3, LX1/d;->b:Ljava/lang/Object;

    const-string v4, "component1(...)"

    invoke-static {v4, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v3, Landroid/widget/TextView;

    iget-object v4, p0, LR1/b;->e:Landroid/widget/TextView;

    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const v4, 0x7f08007b

    invoke-virtual {v3, v4}, Landroid/view/View;->setBackgroundResource(I)V

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_2

    :cond_2
    const v4, 0x7f08007c

    invoke-virtual {v3, v4}, Landroid/view/View;->setBackgroundResource(I)V

    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_2

    :cond_3
    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->v()V

    return-void
.end method
