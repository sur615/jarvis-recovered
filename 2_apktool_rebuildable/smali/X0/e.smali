.class public final LX0/e;
.super LX0/o;
.source "SourceFile"


# instance fields
.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(LX0/n;I)V
    .locals 0

    iput p2, p0, LX0/e;->e:I

    invoke-direct {p0, p1}, LX0/o;-><init>(LX0/n;)V

    return-void
.end method


# virtual methods
.method public r()V
    .locals 2

    iget v0, p0, LX0/e;->e:I

    packed-switch v0, :pswitch_data_0

    return-void

    :pswitch_0
    iget-object v0, p0, LX0/o;->b:LX0/n;

    const/4 v1, 0x0

    iput-object v1, v0, LX0/n;->p:Landroid/view/View$OnLongClickListener;

    iget-object v0, v0, LX0/n;->h:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    invoke-static {v0, v1}, LK2/d;->m0(Lcom/google/android/material/internal/CheckableImageButton;Landroid/view/View$OnLongClickListener;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
