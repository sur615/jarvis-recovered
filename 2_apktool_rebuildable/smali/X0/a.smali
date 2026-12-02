.class public final synthetic LX0/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LX0/o;


# direct methods
.method public synthetic constructor <init>(LX0/o;I)V
    .locals 0

    iput p2, p0, LX0/a;->a:I

    iput-object p1, p0, LX0/a;->b:LX0/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onFocusChange(Landroid/view/View;Z)V
    .locals 0

    iget p1, p0, LX0/a;->a:I

    packed-switch p1, :pswitch_data_0

    iget-object p1, p0, LX0/a;->b:LX0/o;

    check-cast p1, LX0/i;

    iput-boolean p2, p1, LX0/i;->l:Z

    invoke-virtual {p1}, LX0/o;->q()V

    if-nez p2, :cond_0

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LX0/i;->t(Z)V

    iput-boolean p2, p1, LX0/i;->m:Z

    :cond_0
    return-void

    :pswitch_0
    iget-object p1, p0, LX0/a;->b:LX0/o;

    check-cast p1, LX0/d;

    invoke-virtual {p1}, LX0/d;->u()Z

    move-result p2

    invoke-virtual {p1, p2}, LX0/d;->t(Z)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
