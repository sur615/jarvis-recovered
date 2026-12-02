.class public final synthetic LR1/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:LR1/m;

.field public final synthetic d:LI1/j;


# direct methods
.method public synthetic constructor <init>(LR1/m;LI1/j;I)V
    .locals 0

    iput p3, p0, LR1/k;->b:I

    iput-object p1, p0, LR1/k;->c:LR1/m;

    iput-object p2, p0, LR1/k;->d:LI1/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    iget p1, p0, LR1/k;->b:I

    packed-switch p1, :pswitch_data_0

    iget-object p1, p0, LR1/k;->c:LR1/m;

    iget-object p1, p1, LR1/m;->f:LR1/c;

    iget-object v0, p0, LR1/k;->d:LI1/j;

    invoke-virtual {p1, v0}, LR1/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :pswitch_0
    iget-object p1, p0, LR1/k;->c:LR1/m;

    iget-object p1, p1, LR1/m;->e:LR1/c;

    iget-object v0, p0, LR1/k;->d:LI1/j;

    invoke-virtual {p1, v0}, LR1/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
