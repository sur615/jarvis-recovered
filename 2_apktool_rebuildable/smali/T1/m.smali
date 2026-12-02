.class public final LT1/m;
.super LE0/p;
.source "SourceFile"


# instance fields
.field public l0:LL1/g;

.field public final m0:LX1/g;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, LE0/p;-><init>()V

    new-instance v0, LG1/b;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, LG1/b;-><init>(I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    iput-object v1, p0, LT1/m;->m0:LX1/g;

    return-void
.end method


# virtual methods
.method public final G(Landroid/view/View;)V
    .locals 2

    const-string v0, "view"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, LT1/m;->m0:LX1/g;

    invoke-virtual {p1}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ1/b;

    invoke-virtual {v0}, LJ1/b;->c()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LT1/m;->V(Ljava/lang/String;)V

    invoke-virtual {p1}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LJ1/b;

    invoke-virtual {p1}, LJ1/b;->d()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LT1/m;->l0:LL1/g;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/g;->f:Landroid/widget/EditText;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :try_start_0
    iget-object v0, p0, LT1/m;->l0:LL1/g;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/g;->r:Landroid/view/View;

    invoke-static {p1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    iget-object p1, p0, LT1/m;->l0:LL1/g;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/l;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, LT1/l;-><init>(LT1/m;I)V

    iget-object p1, p1, LL1/g;->c:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LT1/m;->l0:LL1/g;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/l;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, LT1/l;-><init>(LT1/m;I)V

    iget-object p1, p1, LL1/g;->b:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LT1/m;->l0:LL1/g;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/l;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, LT1/l;-><init>(LT1/m;I)V

    iget-object p1, p1, LL1/g;->d:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LT1/m;->l0:LL1/g;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/l;

    const/4 v1, 0x6

    invoke-direct {v0, p0, v1}, LT1/l;-><init>(LT1/m;I)V

    iget-object p1, p1, LL1/g;->e:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LT1/m;->l0:LL1/g;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/l;

    const/4 v1, 0x7

    invoke-direct {v0, p0, v1}, LT1/l;-><init>(LT1/m;I)V

    iget-object p1, p1, LL1/g;->a:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LT1/m;->l0:LL1/g;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/l;

    const/16 v1, 0x8

    invoke-direct {v0, p0, v1}, LT1/l;-><init>(LT1/m;I)V

    iget-object p1, p1, LL1/g;->l:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LT1/m;->l0:LL1/g;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/l;

    const/16 v1, 0x9

    invoke-direct {v0, p0, v1}, LT1/l;-><init>(LT1/m;I)V

    iget-object p1, p1, LL1/g;->m:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LT1/m;->l0:LL1/g;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/l;

    const/16 v1, 0xa

    invoke-direct {v0, p0, v1}, LT1/l;-><init>(LT1/m;I)V

    iget-object p1, p1, LL1/g;->n:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LT1/m;->l0:LL1/g;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/l;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LT1/l;-><init>(LT1/m;I)V

    iget-object p1, p1, LL1/g;->o:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LT1/m;->l0:LL1/g;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/l;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LT1/l;-><init>(LT1/m;I)V

    iget-object p1, p1, LL1/g;->p:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LT1/m;->l0:LL1/g;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/l;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, LT1/l;-><init>(LT1/m;I)V

    iget-object p1, p1, LL1/g;->q:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public final T(Ljava/lang/String;)V
    .locals 6

    const-string v0, "#"

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_0
    :try_start_0
    invoke-static {p1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v0, p0, LT1/m;->m0:LX1/g;

    invoke-virtual {v0}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LJ1/b;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "value"

    invoke-static {v3, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, v2, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-static {p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "key_custom_theme_color"

    invoke-interface {v2, v4, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    invoke-virtual {v0}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ1/b;

    iget-object v0, v0, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v2, "key_app_theme"

    const-string v3, "custom"

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    invoke-virtual {p0, v3}, LT1/m;->V(Ljava/lang/String;)V

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v0

    const-string v2, "Custom theme set to "

    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    invoke-virtual {p0}, Ld0/t;->g()Lh/i;

    move-result-object v0

    instance-of v2, v0, Lcom/jarvis/assistant/ui/home/MainActivity;

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    check-cast v0, Lcom/jarvis/assistant/ui/home/MainActivity;

    goto :goto_1

    :cond_1
    move-object v0, v4

    :goto_1
    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lh/i;->n()Ld0/I;

    move-result-object v0

    if-eqz v0, :cond_4

    iget-object v0, v0, Ld0/I;->c:LB/j;

    invoke-virtual {v0}, LB/j;->q()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_4

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, LQ1/v;

    if-eqz v5, :cond_2

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_3
    invoke-static {v2}, LY1/i;->q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LQ1/v;

    :cond_4
    if-eqz v4, :cond_5

    invoke-virtual {v4, v3, p1}, LQ1/v;->X(Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    iget-object p1, p0, Ld0/m;->g0:Landroid/app/Dialog;

    instance-of v0, p1, LE0/o;

    if-eqz v0, :cond_7

    check-cast p1, LE0/o;

    iget-object v0, p1, LE0/o;->g:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    if-nez v0, :cond_6

    invoke-virtual {p1}, LE0/o;->i()V

    :cond_6
    iget-object p1, p1, LE0/o;->g:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    iget-boolean p1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->I:Z

    :cond_7
    invoke-virtual {p0, v1, v1}, Ld0/m;->Q(ZZ)V

    invoke-virtual {p0}, Ld0/t;->g()Lh/i;

    move-result-object p1

    if-eqz p1, :cond_8

    invoke-virtual {p1}, Landroid/app/Activity;->recreate()V

    :cond_8
    return-void

    :catch_0
    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object p1

    const-string v0, "Invalid HEX color format (e.g. #1E1B4B)"

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method public final U(Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    iget-object v0, p0, LT1/m;->m0:LX1/g;

    invoke-virtual {v0}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ1/b;

    iget-object v0, v0, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "key_app_theme"

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    invoke-virtual {p0, p1}, LT1/m;->V(Ljava/lang/String;)V

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v0

    const-string v1, "Theme set to "

    invoke-virtual {v1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const/4 v1, 0x0

    invoke-static {v0, p2, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p2

    invoke-virtual {p2}, Landroid/widget/Toast;->show()V

    invoke-virtual {p0}, Ld0/t;->g()Lh/i;

    move-result-object p2

    instance-of v0, p2, Lcom/jarvis/assistant/ui/home/MainActivity;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    check-cast p2, Lcom/jarvis/assistant/ui/home/MainActivity;

    goto :goto_0

    :cond_0
    move-object p2, v2

    :goto_0
    if-eqz p2, :cond_3

    invoke-virtual {p2}, Lh/i;->n()Ld0/I;

    move-result-object p2

    if-eqz p2, :cond_3

    iget-object p2, p2, Ld0/I;->c:LB/j;

    invoke-virtual {p2}, LB/j;->q()Ljava/util/List;

    move-result-object p2

    if-eqz p2, :cond_3

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_1
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, LQ1/v;

    if-eqz v4, :cond_1

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    invoke-static {v0}, LY1/i;->q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LQ1/v;

    goto :goto_2

    :cond_3
    move-object p2, v2

    :goto_2
    if-eqz p2, :cond_4

    invoke-virtual {p2, p1, v2}, LQ1/v;->X(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    iget-object p1, p0, Ld0/m;->g0:Landroid/app/Dialog;

    instance-of p2, p1, LE0/o;

    if-eqz p2, :cond_6

    check-cast p1, LE0/o;

    iget-object p2, p1, LE0/o;->g:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    if-nez p2, :cond_5

    invoke-virtual {p1}, LE0/o;->i()V

    :cond_5
    iget-object p1, p1, LE0/o;->g:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    iget-boolean p1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->I:Z

    :cond_6
    invoke-virtual {p0, v1, v1}, Ld0/m;->Q(ZZ)V

    invoke-virtual {p0}, Ld0/t;->g()Lh/i;

    move-result-object p1

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Landroid/app/Activity;->recreate()V

    :cond_7
    return-void
.end method

.method public final V(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, LT1/m;->l0:LL1/g;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const-string v1, "light"

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/16 v2, 0x8

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    move v1, v3

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    iget-object v0, v0, LL1/g;->i:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, LT1/m;->l0:LL1/g;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const-string v1, "dark"

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    move v1, v3

    goto :goto_1

    :cond_1
    move v1, v2

    :goto_1
    iget-object v0, v0, LL1/g;->h:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, LT1/m;->l0:LL1/g;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const-string v1, "red"

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    move v1, v3

    goto :goto_2

    :cond_2
    move v1, v2

    :goto_2
    iget-object v0, v0, LL1/g;->j:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, LT1/m;->l0:LL1/g;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const-string v1, "sunset"

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    move v1, v3

    goto :goto_3

    :cond_3
    move v1, v2

    :goto_3
    iget-object v0, v0, LL1/g;->k:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, LT1/m;->l0:LL1/g;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const-string v1, "custom"

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    move v2, v3

    :cond_4
    iget-object p1, v0, LL1/g;->g:Landroid/widget/ImageView;

    invoke-virtual {p1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    return-void
.end method

.method public final w(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 23

    move-object/from16 v0, p1

    const-string v1, "inflater"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v1, 0x7f0c0026

    const/4 v2, 0x0

    move-object/from16 v3, p2

    invoke-virtual {v0, v1, v3, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    const v1, 0x7f090069

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Lcom/google/android/material/button/MaterialButton;

    if-eqz v5, :cond_0

    const v1, 0x7f0900aa

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/LinearLayout;

    if-eqz v2, :cond_0

    const v1, 0x7f0900ab

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Landroid/widget/LinearLayout;

    if-eqz v6, :cond_0

    const v1, 0x7f0900ac

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Landroid/widget/LinearLayout;

    if-eqz v7, :cond_0

    const v1, 0x7f0900ad

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Landroid/widget/LinearLayout;

    if-eqz v8, :cond_0

    const v1, 0x7f0900ae

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Landroid/widget/LinearLayout;

    if-eqz v9, :cond_0

    const v1, 0x7f09010c

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Landroid/widget/EditText;

    if-eqz v10, :cond_0

    const v1, 0x7f090146

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v11, v2

    check-cast v11, Landroid/widget/ImageView;

    if-eqz v11, :cond_0

    const v1, 0x7f090147

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v12, v2

    check-cast v12, Landroid/widget/ImageView;

    if-eqz v12, :cond_0

    const v1, 0x7f090148

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v13, v2

    check-cast v13, Landroid/widget/ImageView;

    if-eqz v13, :cond_0

    const v1, 0x7f090149

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v14, v2

    check-cast v14, Landroid/widget/ImageView;

    if-eqz v14, :cond_0

    const v1, 0x7f09014a

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v15, v2

    check-cast v15, Landroid/widget/ImageView;

    if-eqz v15, :cond_0

    const v1, 0x7f090259

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v16

    if-eqz v16, :cond_0

    const v1, 0x7f09025a

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v17

    if-eqz v17, :cond_0

    const v1, 0x7f09025b

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v18

    if-eqz v18, :cond_0

    const v1, 0x7f09025c

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v19

    if-eqz v19, :cond_0

    const v1, 0x7f09025d

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v20

    if-eqz v20, :cond_0

    const v1, 0x7f09025e

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v21

    if-eqz v21, :cond_0

    const v1, 0x7f0902a3

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    if-eqz v2, :cond_0

    const v1, 0x7f0902e3

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v22

    if-eqz v22, :cond_0

    new-instance v1, LL1/g;

    move-object v3, v1

    check-cast v0, Landroid/widget/LinearLayout;

    move-object v4, v0

    invoke-direct/range {v3 .. v22}, LL1/g;-><init>(Landroid/widget/LinearLayout;Lcom/google/android/material/button/MaterialButton;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/EditText;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V

    move-object/from16 v2, p0

    iput-object v1, v2, LT1/m;->l0:LL1/g;

    const-string v1, "getRoot(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0

    :cond_0
    move-object/from16 v2, p0

    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/NullPointerException;

    const-string v3, "Missing required view with ID: "

    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final x()V
    .locals 1

    invoke-super {p0}, Ld0/m;->x()V

    const/4 v0, 0x0

    iput-object v0, p0, LT1/m;->l0:LL1/g;

    return-void
.end method
