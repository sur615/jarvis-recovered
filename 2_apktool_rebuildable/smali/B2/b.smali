.class public final LB2/b;
.super Lkotlin/jvm/internal/j;
.source "SourceFile"

# interfaces
.implements Lk2/l;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    iput p2, p0, LB2/b;->b:I

    iput-object p1, p0, LB2/b;->c:Ljava/lang/Object;

    iput-object p3, p0, LB2/b;->d:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LB2/b;->b:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/Throwable;

    iget-object p1, p0, LB2/b;->c:Ljava/lang/Object;

    check-cast p1, Lu2/d;

    iget-object p1, p1, Lu2/d;->d:Landroid/os/Handler;

    iget-object v0, p0, LB2/b;->d:Ljava/lang/Object;

    check-cast v0, LD/c;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    sget-object p1, LB2/d;->g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    iget-object v0, p0, LB2/b;->d:Ljava/lang/Object;

    check-cast v0, LB2/c;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LB2/b;->c:Ljava/lang/Object;

    check-cast v0, LB2/d;

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, LB2/d;->e(Ljava/lang/Object;)V

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :pswitch_1
    check-cast p1, Ljava/lang/Throwable;

    iget-object p1, p0, LB2/b;->d:Ljava/lang/Object;

    check-cast p1, LB2/c;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p0, LB2/b;->c:Ljava/lang/Object;

    check-cast p1, LB2/d;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LB2/d;->e(Ljava/lang/Object;)V

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
