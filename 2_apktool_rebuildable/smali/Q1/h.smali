.class public final LQ1/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw2/e;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:LQ1/v;


# direct methods
.method public synthetic constructor <init>(LQ1/v;I)V
    .locals 0

    iput p2, p0, LQ1/h;->b:I

    iput-object p1, p0, LQ1/h;->c:LQ1/v;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;
    .locals 7

    iget p2, p0, LQ1/h;->b:I

    packed-switch p2, :pswitch_data_0

    check-cast p1, Ljava/lang/String;

    const/4 p2, 0x0

    const-string v0, "ERROR"

    invoke-static {p1, v0, p2}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p2

    if-eqz p2, :cond_0

    iget-object p2, p0, LQ1/h;->c:LQ1/v;

    iget-object v0, p2, LQ1/v;->V:LL1/i;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/i;->q:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const-string p2, "#EF4444"

    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p2

    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    iget-object p1, p1, LL1/i;->k:Landroid/view/View;

    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    :cond_0
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :pswitch_0
    check-cast p1, LH1/O;

    iget-object p2, p0, LQ1/h;->c:LQ1/v;

    if-nez p1, :cond_1

    const/4 p1, 0x0

    invoke-virtual {p2, p1}, LQ1/v;->U(Lk2/a;)V

    goto/16 :goto_2

    :cond_1
    iget-object v0, p2, LQ1/v;->V:LL1/i;

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    iget-object v0, v0, LL1/i;->i:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v1

    const/high16 v2, 0x3f800000    # 1.0f

    if-nez v1, :cond_3

    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    move-result v1

    cmpg-float v1, v1, v2

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    const v1, 0x3f59999a    # 0.85f

    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleX(F)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleY(F)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const-wide/16 v1, 0xf0

    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    new-instance v1, Landroid/view/animation/OvershootInterpolator;

    const v2, 0x3f933333    # 1.15f

    invoke-direct {v1, v2}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    :goto_0
    iget-object v0, p2, LQ1/v;->V:LL1/i;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/i;->s:Landroid/widget/TextView;

    iget-object v1, p1, LH1/O;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p2, LQ1/v;->V:LL1/i;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/i;->r:Landroid/widget/TextView;

    iget-object v1, p1, LH1/O;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p2, LQ1/v;->V:LL1/i;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/i;->d:Landroid/widget/Button;

    iget-object v1, p1, LH1/O;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p1, LH1/O;->c:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v1, 0x7f0800f8

    const v2, 0x7f0800eb

    const-string v3, "#EF4444"

    const-string v4, "#F59E0B"

    sparse-switch v0, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v0, "API_KEY_INVALID"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    goto/16 :goto_1

    :sswitch_1
    const-string v0, "ACCESSIBILITY_DISABLED"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto/16 :goto_1

    :cond_4
    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->l:Landroid/widget/ImageView;

    invoke-virtual {p1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {v4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    iget-object p1, p1, LL1/i;->l:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->s:Landroid/widget/TextView;

    invoke-static {v4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LQ1/f;

    const/16 v1, 0x9

    invoke-direct {v0, p2, v1}, LQ1/f;-><init>(LQ1/v;I)V

    iget-object p1, p1, LL1/i;->d:Landroid/widget/Button;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    goto/16 :goto_2

    :sswitch_2
    const-string v0, "API_KEY_MISSING"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    :cond_5
    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->l:Landroid/widget/ImageView;

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    iget-object p1, p1, LL1/i;->l:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->s:Landroid/widget/TextView;

    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LQ1/f;

    const/16 v1, 0x8

    invoke-direct {v0, p2, v1}, LQ1/f;-><init>(LQ1/v;I)V

    iget-object p1, p1, LL1/i;->d:Landroid/widget/Button;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    goto/16 :goto_2

    :sswitch_3
    const-string v0, "PERMISSIONS_MISSING"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    :cond_6
    :goto_1
    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->l:Landroid/widget/ImageView;

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    iget-object p1, p1, LL1/i;->l:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->s:Landroid/widget/TextView;

    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LQ1/f;

    const/16 v1, 0xb

    invoke-direct {v0, p2, v1}, LQ1/f;-><init>(LQ1/v;I)V

    iget-object p1, p1, LL1/i;->d:Landroid/widget/Button;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    goto :goto_2

    :cond_7
    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->l:Landroid/widget/ImageView;

    invoke-virtual {p1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {v4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    iget-object p1, p1, LL1/i;->l:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->s:Landroid/widget/TextView;

    invoke-static {v4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LQ1/f;

    const/16 v1, 0xa

    invoke-direct {v0, p2, v1}, LQ1/f;-><init>(LQ1/v;I)V

    iget-object p1, p1, LL1/i;->d:Landroid/widget/Button;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :goto_2
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :pswitch_1
    check-cast p1, Lz1/a;

    iget p2, p1, Lz1/a;->a:F

    iget-object v0, p0, LQ1/h;->c:LQ1/v;

    iget-boolean v1, v0, LQ1/v;->X:Z

    if-nez v1, :cond_8

    goto :goto_3

    :cond_8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iget-wide v3, v0, LQ1/v;->b0:J

    sub-long v3, v1, v3

    const-wide/16 v5, 0x21

    cmp-long v3, v3, v5

    if-gez v3, :cond_9

    goto :goto_3

    :cond_9
    iput-wide v1, v0, LQ1/v;->b0:J

    invoke-virtual {v0}, Ld0/t;->g()Lh/i;

    move-result-object v1

    if-eqz v1, :cond_a

    new-instance v2, LQ1/d;

    iget v3, p1, Lz1/a;->c:F

    iget p1, p1, Lz1/a;->e:F

    invoke-direct {v2, v0, p2, v3, p1}, LQ1/d;-><init>(LQ1/v;FFF)V

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_a
    :goto_3
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :pswitch_2
    check-cast p1, LQ1/w;

    iget-boolean p2, p1, LQ1/w;->a:Z

    const/4 v0, 0x0

    const-string v1, "idle"

    iget-object v2, p0, LQ1/h;->c:LQ1/v;

    if-nez p2, :cond_b

    invoke-virtual {v2, v1}, LQ1/v;->W(Ljava/lang/String;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->q:Landroid/widget/TextView;

    const-string p2, "JARVIS OFF \u2022 TAP TO START"

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ld0/t;->K()Landroid/content/Context;

    move-result-object p2

    const v1, 0x7f060331

    invoke-static {p2, v1}, LE/b;->a(Landroid/content/Context;I)I

    move-result p2

    iget-object p1, p1, LL1/i;->q:Landroid/widget/TextView;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->p:Landroid/widget/TextView;

    const-string p2, "Tap mic or orb to power on"

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->p:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const-string p2, "#64748B"

    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p2

    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    iget-object p1, p1, LL1/i;->k:Landroid/view/View;

    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    goto/16 :goto_4

    :cond_b
    iget-boolean p2, p1, LQ1/w;->b:Z

    if-eqz p2, :cond_c

    invoke-virtual {v2, v1}, LQ1/v;->W(Ljava/lang/String;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->q:Landroid/widget/TextView;

    const-string p2, "MIC MUTED (OFF) \u2022 TAP TO TALK"

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const-string p2, "#EF4444"

    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    iget-object p1, p1, LL1/i;->q:Landroid/widget/TextView;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->p:Landroid/widget/TextView;

    const-string v1, "Microphone is muted \u2022 Tap mic to unmute"

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->p:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p2

    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    iget-object p1, p1, LL1/i;->k:Landroid/view/View;

    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    goto/16 :goto_4

    :cond_c
    iget-boolean p2, p1, LQ1/w;->d:Z

    if-eqz p2, :cond_d

    invoke-virtual {v2, v1}, LQ1/v;->W(Ljava/lang/String;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->q:Landroid/widget/TextView;

    const-string p2, "STANDBY \u2022 SAY \'HEY JARVIS\'"

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const-string p2, "#3B82F6"

    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    iget-object p1, p1, LL1/i;->q:Landroid/widget/TextView;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->p:Landroid/widget/TextView;

    const-string v1, "Listening for wake word \u2022 Hold mic to power off"

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->p:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p2

    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    iget-object p1, p1, LL1/i;->k:Landroid/view/View;

    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    goto/16 :goto_4

    :cond_d
    iget-object p2, v2, LQ1/v;->V:LL1/i;

    invoke-static {p2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p2, p2, LL1/i;->p:Landroid/widget/TextView;

    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    sget-object p2, LQ1/l;->a:[I

    iget-object p1, p1, LQ1/w;->c:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, p2, p1

    const/4 p2, 0x1

    const-string v0, "#10B981"

    if-eq p1, p2, :cond_11

    const/4 p2, 0x2

    if-eq p1, p2, :cond_10

    const/4 p2, 0x3

    if-eq p1, p2, :cond_f

    const/4 p2, 0x4

    if-ne p1, p2, :cond_e

    invoke-virtual {v2, v1}, LQ1/v;->W(Ljava/lang/String;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->q:Landroid/widget/TextView;

    const-string p2, "MIC ON \u2022 READY"

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->q:Landroid/widget/TextView;

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->p:Landroid/widget/TextView;

    const-string p2, "Tap to mute \u2022 Hold to power off"

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p2

    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    iget-object p1, p1, LL1/i;->k:Landroid/view/View;

    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    goto/16 :goto_4

    :cond_e
    new-instance p1, LX1/b;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_f
    const-string p1, "thinking"

    invoke-virtual {v2, p1}, LQ1/v;->W(Ljava/lang/String;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->q:Landroid/widget/TextView;

    const-string p2, "THINKING..."

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const-string p2, "#F59E0B"

    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    iget-object p1, p1, LL1/i;->q:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->p:Landroid/widget/TextView;

    const-string v0, "Processing request..."

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p2

    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    iget-object p1, p1, LL1/i;->k:Landroid/view/View;

    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    goto/16 :goto_4

    :cond_10
    const-string p1, "speaking"

    invoke-virtual {v2, p1}, LQ1/v;->W(Ljava/lang/String;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->q:Landroid/widget/TextView;

    const-string p2, "JARVIS SPEAKING..."

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const-string p2, "#06B6D4"

    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    iget-object p1, p1, LL1/i;->q:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->p:Landroid/widget/TextView;

    const-string v0, "Tap mic to interrupt"

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p2

    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    iget-object p1, p1, LL1/i;->k:Landroid/view/View;

    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    goto :goto_4

    :cond_11
    const-string p1, "listening"

    invoke-virtual {v2, p1}, LQ1/v;->W(Ljava/lang/String;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->q:Landroid/widget/TextView;

    const-string p2, "MIC ON \u2022 LISTENING..."

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->q:Landroid/widget/TextView;

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->p:Landroid/widget/TextView;

    const-string p2, "Speak now \u2022 Tap to mute \u2022 Hold to power off"

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v2, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p2

    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    iget-object p1, p1, LL1/i;->k:Landroid/view/View;

    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    :goto_4
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :pswitch_3
    check-cast p1, LX1/d;

    iget-object p2, p1, LX1/d;->b:Ljava/lang/Object;

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    iget-object p1, p1, LX1/d;->c:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iget-object v0, p0, LQ1/h;->c:LQ1/v;

    iget-object v1, v0, LQ1/v;->V:LL1/i;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    if-nez p2, :cond_12

    const-string v2, "Share screen"

    goto :goto_5

    :cond_12
    if-nez p1, :cond_13

    const-string v2, "Starting\u2026"

    goto :goto_5

    :cond_13
    const-string v2, "Stop sharing"

    :goto_5
    iget-object v1, v1, LL1/i;->u:Landroid/widget/TextView;

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, v0, LQ1/v;->V:LL1/i;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    if-eqz p2, :cond_14

    if-eqz p1, :cond_14

    const-string p1, "#10B981"

    invoke-static {p1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p1

    goto :goto_6

    :cond_14
    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object p1

    const p2, 0x7f060331

    invoke-static {p1, p2}, LE/b;->a(Landroid/content/Context;I)I

    move-result p1

    :goto_6
    iget-object p2, v1, LL1/i;->u:Landroid/widget/TextView;

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setTextColor(I)V

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :pswitch_4
    check-cast p1, LB1/o;

    iget-object p2, p0, LQ1/h;->c:LQ1/v;

    invoke-virtual {p2, p1}, LQ1/v;->V(LB1/o;)V

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :sswitch_data_0
    .sparse-switch
        -0x454c6795 -> :sswitch_3
        0x3dfe5c81 -> :sswitch_2
        0x575df66d -> :sswitch_1
        0x730fcd12 -> :sswitch_0
    .end sparse-switch
.end method
