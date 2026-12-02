.class public final LQ1/g;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:LQ1/v;


# direct methods
.method public constructor <init>(LQ1/v;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LQ1/g;->c:LQ1/v;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LQ1/g;

    iget-object v0, p0, LQ1/g;->c:LQ1/v;

    invoke-direct {p1, v0, p2}, LQ1/g;-><init>(LQ1/v;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LQ1/g;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LQ1/g;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LQ1/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LQ1/g;->b:I

    const/4 v2, 0x1

    iget-object v3, p0, LQ1/g;->c:LQ1/v;

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object p1, LV1/u;->a:LC2/t;

    invoke-virtual {v3}, Ld0/t;->K()Landroid/content/Context;

    move-result-object p1

    iput v2, p0, LQ1/g;->b:I

    sget-object v1, Lt2/C;->b:LA2/d;

    new-instance v2, LV1/q;

    const/4 v4, 0x0

    invoke-direct {v2, p1, v4}, LV1/q;-><init>(Landroid/content/Context;Lb2/d;)V

    invoke-static {v1, v2, p0}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, LV1/v;

    iget-object v0, v3, LQ1/v;->V:LL1/i;

    if-eqz v0, :cond_3

    if-eqz p1, :cond_3

    iget-object v0, v0, LL1/i;->v:Landroid/widget/TextView;

    iget-object v1, p1, LV1/v;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, v3, LQ1/v;->V:LL1/i;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/i;->w:Landroid/widget/TextView;

    iget-object v1, p1, LV1/v;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, v3, LQ1/v;->V:LL1/i;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/i;->x:Landroid/widget/TextView;

    iget-object v1, p1, LV1/v;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, v3, LQ1/v;->V:LL1/i;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/i;->m:Landroid/widget/ImageView;

    iget v1, p1, LV1/v;->d:I

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    invoke-virtual {v3}, LQ1/v;->S()LJ1/b;

    move-result-object v0

    iget-object p1, p1, LV1/v;->e:Ljava/lang/String;

    iget-object v0, v0, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-static {p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "key_user_location"

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    goto :goto_1

    :cond_3
    if-eqz v0, :cond_4

    iget-object p1, v0, LL1/i;->w:Landroid/widget/TextView;

    const-string v0, "Live Weather \u2022 Tap to retry"

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_4
    :goto_1
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
