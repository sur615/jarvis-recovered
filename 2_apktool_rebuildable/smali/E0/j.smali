.class public final LE0/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LE0/j;->b:I

    iput-object p2, p0, LE0/j;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget v0, p0, LE0/j;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object p1, p0, LE0/j;->c:Ljava/lang/Object;

    check-cast p1, Landroidx/appcompat/widget/Toolbar;

    iget-object p1, p1, Landroidx/appcompat/widget/Toolbar;->M:Ln/X0;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    iget-object p1, p1, Ln/X0;->c:Lm/o;

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lm/o;->collapseActionView()Z

    :cond_1
    return-void

    :pswitch_0
    iget-object p1, p0, LE0/j;->c:Ljava/lang/Object;

    check-cast p1, Ll/a;

    invoke-virtual {p1}, Ll/a;->a()V

    return-void

    :pswitch_1
    iget-object v0, p0, LE0/j;->c:Ljava/lang/Object;

    check-cast v0, Lh/e;

    iget-object v1, v0, Lh/e;->i:Landroid/widget/Button;

    if-ne p1, v1, :cond_2

    iget-object v1, v0, Lh/e;->k:Landroid/os/Message;

    if-eqz v1, :cond_2

    invoke-static {v1}, Landroid/os/Message;->obtain(Landroid/os/Message;)Landroid/os/Message;

    move-result-object p1

    goto :goto_1

    :cond_2
    iget-object v1, v0, Lh/e;->l:Landroid/widget/Button;

    if-ne p1, v1, :cond_3

    iget-object v1, v0, Lh/e;->n:Landroid/os/Message;

    if-eqz v1, :cond_3

    invoke-static {v1}, Landroid/os/Message;->obtain(Landroid/os/Message;)Landroid/os/Message;

    move-result-object p1

    goto :goto_1

    :cond_3
    iget-object v1, v0, Lh/e;->o:Landroid/widget/Button;

    if-ne p1, v1, :cond_4

    iget-object p1, v0, Lh/e;->q:Landroid/os/Message;

    if-eqz p1, :cond_4

    invoke-static {p1}, Landroid/os/Message;->obtain(Landroid/os/Message;)Landroid/os/Message;

    move-result-object p1

    goto :goto_1

    :cond_4
    const/4 p1, 0x0

    :goto_1
    if-eqz p1, :cond_5

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_5
    iget-object p1, v0, Lh/e;->E:Lh/c;

    iget-object v0, v0, Lh/e;->b:Lh/f;

    const/4 v1, 0x1

    invoke-virtual {p1, v1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    return-void

    :pswitch_2
    iget-object p1, p0, LE0/j;->c:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/material/datepicker/j;

    iget v0, p1, Lcom/google/android/material/datepicker/j;->Z:I

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-ne v0, v1, :cond_6

    invoke-virtual {p1, v2}, Lcom/google/android/material/datepicker/j;->R(I)V

    goto :goto_2

    :cond_6
    if-ne v0, v2, :cond_7

    invoke-virtual {p1, v1}, Lcom/google/android/material/datepicker/j;->R(I)V

    :cond_7
    :goto_2
    return-void

    :pswitch_3
    iget-object p1, p0, LE0/j;->c:Ljava/lang/Object;

    check-cast p1, LE0/o;

    iget-boolean v0, p1, LE0/o;->k:Z

    if-eqz v0, :cond_9

    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_9

    iget-boolean v0, p1, LE0/o;->m:Z

    if-nez v0, :cond_8

    invoke-virtual {p1}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object v0

    const v1, 0x101035b

    filled-new-array {v1}, [I

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, p1, LE0/o;->l:Z

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    iput-boolean v2, p1, LE0/o;->m:Z

    :cond_8
    iget-boolean v0, p1, LE0/o;->l:Z

    if-eqz v0, :cond_9

    invoke-virtual {p1}, LE0/o;->cancel()V

    :cond_9
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
