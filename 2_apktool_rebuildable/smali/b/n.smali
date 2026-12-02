.class public final Lb/n;
.super Lkotlin/jvm/internal/j;
.source "SourceFile"

# interfaces
.implements Lk2/a;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lh/i;


# direct methods
.method public synthetic constructor <init>(Lh/i;I)V
    .locals 0

    iput p2, p0, Lb/n;->b:I

    iput-object p1, p0, Lb/n;->c:Lh/i;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    iget v0, p0, Lb/n;->b:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lb/z;

    new-instance v1, Lb/d;

    iget-object v2, p0, Lb/n;->c:Lh/i;

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Lb/d;-><init>(Lh/i;I)V

    invoke-direct {v0, v1}, Lb/z;-><init>(Ljava/lang/Runnable;)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x21

    if-lt v1, v3, :cond_1

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-static {v1, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-direct {v1, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v3, LF/n;

    const/4 v4, 0x6

    invoke-direct {v3, v2, v4, v0}, LF/n;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-virtual {v1, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    new-instance v1, Lb/h;

    invoke-direct {v1, v0, v2}, Lb/h;-><init>(Lb/z;Lh/i;)V

    iget-object v2, v2, Lb/o;->b:Landroidx/lifecycle/x;

    invoke-virtual {v2, v1}, Landroidx/lifecycle/x;->a(Landroidx/lifecycle/u;)V

    :cond_1
    :goto_0
    return-object v0

    :pswitch_0
    new-instance v0, Lb/q;

    iget-object v1, p0, Lb/n;->c:Lh/i;

    new-instance v2, Lb/n;

    const/4 v3, 0x1

    invoke-direct {v2, v1, v3}, Lb/n;-><init>(Lh/i;I)V

    iget-object v1, v1, Lb/o;->g:Lb/k;

    invoke-direct {v0, v1, v2}, Lb/q;-><init>(Ljava/util/concurrent/Executor;Lb/n;)V

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lb/n;->c:Lh/i;

    invoke-virtual {v0}, Lb/o;->reportFullyDrawn()V

    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :pswitch_2
    new-instance v0, Landroidx/lifecycle/b0;

    iget-object v1, p0, Lb/n;->c:Lh/i;

    invoke-virtual {v1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v2

    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v3

    goto :goto_1

    :cond_2
    const/4 v3, 0x0

    :goto_1
    invoke-direct {v0, v2, v1, v3}, Landroidx/lifecycle/b0;-><init>(Landroid/app/Application;Lh/i;Landroid/os/Bundle;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
