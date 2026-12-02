.class public final LQ1/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw2/e;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/home/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V
    .locals 0

    iput p2, p0, LQ1/C;->b:I

    iput-object p1, p0, LQ1/C;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;
    .locals 10

    sget-object p2, LX1/j;->a:LX1/j;

    const/4 v0, -0x1

    const-string v1, "binding"

    const/4 v2, 0x0

    iget-object v3, p0, LQ1/C;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    iget v4, p0, LQ1/C;->b:I

    packed-switch v4, :pswitch_data_0

    check-cast p1, Ljava/lang/String;

    iget-object v4, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->D:LW0/j;

    if-eqz v4, :cond_0

    const/4 v5, 0x3

    invoke-virtual {v4, v5}, LW0/i;->a(I)V

    :cond_0
    iget-object v4, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz v4, :cond_4

    iget-object v4, v4, LL1/c;->q:Landroid/view/View;

    check-cast v4, Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-static {v4, p1, v0}, LW0/j;->g(Landroid/view/View;Ljava/lang/String;I)LW0/j;

    move-result-object p1

    iget-object v0, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz v0, :cond_3

    iget-object v1, p1, LW0/i;->l:LW0/g;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, LW0/g;->a()V

    :cond_1
    iget-object v0, v0, LL1/c;->a:Landroid/widget/LinearLayout;

    new-instance v1, LW0/g;

    invoke-direct {v1, p1, v0}, LW0/g;-><init>(LW0/j;Landroid/view/View;)V

    sget-object v2, LP/P;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    :cond_2
    invoke-virtual {v0, v1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    iput-object v1, p1, LW0/i;->l:LW0/g;

    invoke-virtual {p1}, LW0/j;->h()V

    iput-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->D:LW0/j;

    return-object p2

    :cond_3
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_4
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :pswitch_0
    check-cast p1, LX1/h;

    iget-object v4, p1, LX1/h;->b:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    iget-object v5, p1, LX1/h;->c:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/data/model/ConversationState;

    iget-object p1, p1, LX1/h;->d:Ljava/io/Serializable;

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    new-instance v6, Landroid/util/TypedValue;

    invoke-direct {v6}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {v3}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v7

    const v8, 0x7f04046e

    const/4 v9, 0x1

    invoke-virtual {v7, v8, v6, v9}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v6, v6, Landroid/util/TypedValue;->data:I

    if-eqz v6, :cond_5

    goto :goto_0

    :cond_5
    const v6, 0x7f06001c

    invoke-static {v3, v6}, LE/b;->a(Landroid/content/Context;I)I

    :goto_0
    new-instance v6, Landroid/util/TypedValue;

    invoke-direct {v6}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {v3}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v7

    const v8, 0x7f040483

    invoke-virtual {v7, v8, v6, v9}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v6, v6, Landroid/util/TypedValue;->data:I

    if-eqz v6, :cond_6

    goto :goto_1

    :cond_6
    const v6, 0x7f060331

    invoke-static {v3, v6}, LE/b;->a(Landroid/content/Context;I)I

    :goto_1
    const v6, 0x7f0800d2

    const/high16 v7, 0x3f800000    # 1.0f

    if-nez p1, :cond_f

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_e

    iget-object p1, p1, LL1/c;->n:Landroid/view/View;

    check-cast p1, Landroid/widget/ImageView;

    invoke-virtual {p1, v6}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_d

    const-string v0, "#94A3B8"

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v4

    invoke-static {v4}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v4

    iget-object p1, p1, LL1/c;->n:Landroid/view/View;

    check-cast p1, Landroid/widget/ImageView;

    invoke-virtual {p1, v4}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_c

    iget-object p1, p1, LL1/c;->e:Landroid/widget/TextView;

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_b

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    const v0, 0x7f080080

    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundResource(I)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_a

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->cancel()V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_9

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    const v0, 0x3f59999a    # 0.85f

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_8

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v7}, Landroid/view/View;->setScaleX(F)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_7

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v7}, Landroid/view/View;->setScaleY(F)V

    goto/16 :goto_3

    :cond_7
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_8
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_9
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_a
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_b
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_c
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_d
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_e
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_f
    if-eqz v4, :cond_18

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_17

    iget-object p1, p1, LL1/c;->n:Landroid/view/View;

    check-cast p1, Landroid/widget/ImageView;

    const v4, 0x7f0800d3

    invoke-virtual {p1, v4}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_16

    iget-object p1, p1, LL1/c;->n:Landroid/view/View;

    check-cast p1, Landroid/widget/ImageView;

    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v4

    invoke-virtual {p1, v4}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_15

    iget-object p1, p1, LL1/c;->e:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_14

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    const v0, 0x7f08007f

    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundResource(I)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_13

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->cancel()V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_12

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v7}, Landroid/view/View;->setAlpha(F)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_11

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v7}, Landroid/view/View;->setScaleX(F)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_10

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v7}, Landroid/view/View;->setScaleY(F)V

    goto/16 :goto_3

    :cond_10
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_11
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_12
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_13
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_14
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_15
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_16
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_17
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_18
    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_23

    iget-object p1, p1, LL1/c;->n:Landroid/view/View;

    check-cast p1, Landroid/widget/ImageView;

    invoke-virtual {p1, v6}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_22

    iget-object p1, p1, LL1/c;->n:Landroid/view/View;

    check-cast p1, Landroid/widget/ImageView;

    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v4

    invoke-virtual {p1, v4}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_21

    iget-object p1, p1, LL1/c;->e:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_20

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    const v0, 0x7f08007e

    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundResource(I)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_1f

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v7}, Landroid/view/View;->setAlpha(F)V

    sget-object p1, Lcom/jarvis/assistant/data/model/ConversationState;->LISTENING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-eq v5, p1, :cond_1d

    sget-object p1, Lcom/jarvis/assistant/data/model/ConversationState;->SPEAKING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-ne v5, p1, :cond_19

    goto :goto_2

    :cond_19
    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_1c

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->cancel()V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_1b

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v7}, Landroid/view/View;->setScaleX(F)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_1a

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v7}, Landroid/view/View;->setScaleY(F)V

    goto :goto_3

    :cond_1a
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_1b
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_1c
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_1d
    :goto_2
    iget-object p1, v3, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz p1, :cond_1e

    iget-object p1, p1, LL1/c;->i:Landroid/view/View;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const v0, 0x3f8a3d71    # 1.08f

    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const-wide/16 v0, 0x12c

    invoke-virtual {p1, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    :goto_3
    return-object p2

    :cond_1e
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_1f
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_20
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_21
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_22
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_23
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
