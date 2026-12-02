.class public final synthetic LT1/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:LT1/m;


# direct methods
.method public synthetic constructor <init>(LT1/m;I)V
    .locals 0

    iput p2, p0, LT1/l;->b:I

    iput-object p1, p0, LT1/l;->c:LT1/m;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    iget p1, p0, LT1/l;->b:I

    packed-switch p1, :pswitch_data_0

    const-string p1, "#042F2E"

    iget-object v0, p0, LT1/l;->c:LT1/m;

    invoke-virtual {v0, p1}, LT1/m;->T(Ljava/lang/String;)V

    return-void

    :pswitch_0
    const-string p1, "#1E1B4B"

    iget-object v0, p0, LT1/l;->c:LT1/m;

    invoke-virtual {v0, p1}, LT1/m;->T(Ljava/lang/String;)V

    return-void

    :pswitch_1
    const-string p1, "#000000"

    iget-object v0, p0, LT1/l;->c:LT1/m;

    invoke-virtual {v0, p1}, LT1/m;->T(Ljava/lang/String;)V

    return-void

    :pswitch_2
    iget-object p1, p0, LT1/l;->c:LT1/m;

    iget-object v0, p1, LT1/m;->l0:LL1/g;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/g;->f:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LT1/m;->T(Ljava/lang/String;)V

    return-void

    :pswitch_3
    const-string p1, "sunset"

    const-string v0, "Sunset"

    iget-object v1, p0, LT1/l;->c:LT1/m;

    invoke-virtual {v1, p1, v0}, LT1/m;->U(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_4
    const-string p1, "red"

    const-string v0, "Red"

    iget-object v1, p0, LT1/l;->c:LT1/m;

    invoke-virtual {v1, p1, v0}, LT1/m;->U(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_5
    const-string p1, "dark"

    const-string v0, "Dark"

    iget-object v1, p0, LT1/l;->c:LT1/m;

    invoke-virtual {v1, p1, v0}, LT1/m;->U(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_6
    const-string p1, "#FAF5FF"

    iget-object v0, p0, LT1/l;->c:LT1/m;

    invoke-virtual {v0, p1}, LT1/m;->T(Ljava/lang/String;)V

    return-void

    :pswitch_7
    const-string p1, "light"

    const-string v0, "Light"

    iget-object v1, p0, LT1/l;->c:LT1/m;

    invoke-virtual {v1, p1, v0}, LT1/m;->U(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_8
    const-string p1, "#F0FDF4"

    iget-object v0, p0, LT1/l;->c:LT1/m;

    invoke-virtual {v0, p1}, LT1/m;->T(Ljava/lang/String;)V

    return-void

    :pswitch_9
    const-string p1, "#451A03"

    iget-object v0, p0, LT1/l;->c:LT1/m;

    invoke-virtual {v0, p1}, LT1/m;->T(Ljava/lang/String;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
