.class public final Lb/z;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Runnable;

.field public final b:LY1/g;

.field public c:LQ1/H;

.field public final d:Landroid/window/OnBackInvokedCallback;

.field public e:Landroid/window/OnBackInvokedDispatcher;

.field public f:Z

.field public g:Z


# direct methods
.method public constructor <init>(Ljava/lang/Runnable;)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/z;->a:Ljava/lang/Runnable;

    new-instance p1, LY1/g;

    invoke-direct {p1}, LY1/g;-><init>()V

    iput-object p1, p0, Lb/z;->b:LY1/g;

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x21

    if-lt p1, v0, :cond_1

    const/16 v0, 0x22

    if-lt p1, v0, :cond_0

    sget-object p1, Lb/v;->a:Lb/v;

    new-instance v0, Lb/r;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lb/r;-><init>(Lb/z;I)V

    new-instance v1, Lb/r;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lb/r;-><init>(Lb/z;I)V

    new-instance v2, Lb/s;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, Lb/s;-><init>(Lb/z;I)V

    new-instance v3, Lb/s;

    const/4 v4, 0x1

    invoke-direct {v3, p0, v4}, Lb/s;-><init>(Lb/z;I)V

    invoke-virtual {p1, v0, v1, v2, v3}, Lb/v;->a(Lk2/l;Lk2/l;Lk2/a;Lk2/a;)Landroid/window/OnBackInvokedCallback;

    move-result-object p1

    goto :goto_0

    :cond_0
    sget-object p1, Lb/t;->a:Lb/t;

    new-instance v0, Lb/s;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Lb/s;-><init>(Lb/z;I)V

    invoke-virtual {p1, v0}, Lb/t;->a(Lk2/a;)Landroid/window/OnBackInvokedCallback;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lb/z;->d:Landroid/window/OnBackInvokedCallback;

    :cond_1
    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/v;LQ1/H;)V
    .locals 9

    const-string v0, "onBackPressedCallback"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p1}, Landroidx/lifecycle/v;->e()Landroidx/lifecycle/x;

    move-result-object p1

    iget-object v0, p1, Landroidx/lifecycle/x;->d:Landroidx/lifecycle/o;

    sget-object v1, Landroidx/lifecycle/o;->b:Landroidx/lifecycle/o;

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, Lb/w;

    invoke-direct {v0, p0, p1, p2}, Lb/w;-><init>(Lb/z;Landroidx/lifecycle/x;LQ1/H;)V

    iget-object p1, p2, LQ1/H;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0}, Lb/z;->e()V

    new-instance p1, Lb/y;

    const-class v4, Lb/z;

    const-string v5, "updateEnabledCallbacks"

    const/4 v2, 0x0

    const-string v6, "updateEnabledCallbacks()V"

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v1, p1

    move-object v3, p0

    invoke-direct/range {v1 .. v8}, Lb/y;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    iput-object p1, p2, LQ1/H;->c:Lkotlin/jvm/internal/h;

    return-void
.end method

.method public final b()V
    .locals 4

    iget-object v0, p0, Lb/z;->c:LQ1/H;

    const/4 v1, 0x0

    if-nez v0, :cond_2

    iget-object v0, p0, Lb/z;->b:LY1/g;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    invoke-interface {v0, v2}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LQ1/H;

    iget-boolean v3, v3, LQ1/H;->a:Z

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_1
    move-object v2, v1

    :goto_0
    check-cast v2, LQ1/H;

    :cond_2
    iput-object v1, p0, Lb/z;->c:LQ1/H;

    return-void
.end method

.method public final c()V
    .locals 4

    iget-object v0, p0, Lb/z;->c:LQ1/H;

    const/4 v1, 0x0

    if-nez v0, :cond_2

    iget-object v0, p0, Lb/z;->b:LY1/g;

    invoke-virtual {v0}, LY1/g;->f()I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/util/AbstractList;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LQ1/H;

    iget-boolean v3, v3, LQ1/H;->a:Z

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_1
    move-object v2, v1

    :goto_0
    move-object v0, v2

    check-cast v0, LQ1/H;

    :cond_2
    iput-object v1, p0, Lb/z;->c:LQ1/H;

    if-eqz v0, :cond_7

    iget v1, v0, LQ1/H;->d:I

    packed-switch v1, :pswitch_data_0

    iget-object v0, v0, LQ1/H;->e:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ld0/I;->y(Z)Z

    iget-object v1, v0, Ld0/I;->h:LQ1/H;

    iget-boolean v1, v1, LQ1/H;->a:Z

    if-eqz v1, :cond_3

    invoke-virtual {v0}, Ld0/I;->M()Z

    goto :goto_1

    :cond_3
    iget-object v0, v0, Ld0/I;->g:Lb/z;

    invoke-virtual {v0}, Lb/z;->c()V

    goto :goto_1

    :pswitch_0
    iget-object v1, v0, LQ1/H;->e:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/ui/home/MainActivity;

    iget v2, v1, Lcom/jarvis/assistant/ui/home/MainActivity;->E:I

    const/4 v3, 0x0

    if-eqz v2, :cond_4

    invoke-virtual {v1, v3}, Lcom/jarvis/assistant/ui/home/MainActivity;->z(I)V

    goto :goto_1

    :cond_4
    iput-boolean v3, v0, LQ1/H;->a:Z

    iget-object v2, v0, LQ1/H;->c:Lkotlin/jvm/internal/h;

    if-eqz v2, :cond_5

    invoke-interface {v2}, Lk2/a;->invoke()Ljava/lang/Object;

    :cond_5
    invoke-virtual {v1}, Lb/o;->i()Lb/z;

    move-result-object v1

    invoke-virtual {v1}, Lb/z;->c()V

    const/4 v1, 0x1

    iput-boolean v1, v0, LQ1/H;->a:Z

    iget-object v0, v0, LQ1/H;->c:Lkotlin/jvm/internal/h;

    if-eqz v0, :cond_6

    invoke-interface {v0}, Lk2/a;->invoke()Ljava/lang/Object;

    :cond_6
    :goto_1
    return-void

    :cond_7
    iget-object v0, p0, Lb/z;->a:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final d(Z)V
    .locals 5

    iget-object v0, p0, Lb/z;->e:Landroid/window/OnBackInvokedDispatcher;

    iget-object v1, p0, Lb/z;->d:Landroid/window/OnBackInvokedCallback;

    if-eqz v0, :cond_1

    if-eqz v1, :cond_1

    sget-object v2, Lb/t;->a:Lb/t;

    const/4 v3, 0x0

    if-eqz p1, :cond_0

    iget-boolean v4, p0, Lb/z;->f:Z

    if-nez v4, :cond_0

    invoke-virtual {v2, v0, v3, v1}, Lb/t;->b(Ljava/lang/Object;ILjava/lang/Object;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lb/z;->f:Z

    goto :goto_0

    :cond_0
    if-nez p1, :cond_1

    iget-boolean p1, p0, Lb/z;->f:Z

    if-eqz p1, :cond_1

    invoke-virtual {v2, v0, v1}, Lb/t;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    iput-boolean v3, p0, Lb/z;->f:Z

    :cond_1
    :goto_0
    return-void
.end method

.method public final e()V
    .locals 4

    iget-boolean v0, p0, Lb/z;->g:Z

    const/4 v1, 0x0

    iget-object v2, p0, Lb/z;->b:LY1/g;

    if-eqz v2, :cond_0

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LQ1/H;

    iget-boolean v3, v3, LQ1/H;->a:Z

    if-eqz v3, :cond_1

    const/4 v1, 0x1

    :cond_2
    :goto_0
    iput-boolean v1, p0, Lb/z;->g:Z

    if-eq v1, v0, :cond_3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x21

    if-lt v0, v2, :cond_3

    invoke-virtual {p0, v1}, Lb/z;->d(Z)V

    :cond_3
    return-void
.end method
