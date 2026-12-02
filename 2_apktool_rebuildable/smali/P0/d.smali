.class public final synthetic LP0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/window/OnBackInvokedCallback;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LP0/d;->a:I

    iput-object p2, p0, LP0/d;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onBackInvoked()V
    .locals 2

    iget v0, p0, LP0/d;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LP0/d;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    return-void

    :pswitch_0
    iget-object v0, p0, LP0/d;->b:Ljava/lang/Object;

    check-cast v0, Lh/B;

    invoke-virtual {v0}, Lh/B;->C()Z

    return-void

    :pswitch_1
    iget-object v0, p0, LP0/d;->b:Ljava/lang/Object;

    check-cast v0, Lk2/a;

    const-string v1, "$onBackInvoked"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v0}, Lk2/a;->invoke()Ljava/lang/Object;

    return-void

    :pswitch_2
    iget-object v0, p0, LP0/d;->b:Ljava/lang/Object;

    check-cast v0, LP0/b;

    invoke-interface {v0}, LP0/b;->b()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
