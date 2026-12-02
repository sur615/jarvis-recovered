.class public final Ll0/I;
.super LZ/g;
.source "SourceFile"


# instance fields
.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Ll0/V;I)V
    .locals 0

    iput p2, p0, Ll0/I;->f:I

    invoke-direct {p0, p1}, LZ/g;-><init>(Ll0/V;)V

    return-void
.end method


# virtual methods
.method public final c(Landroid/view/View;)I
    .locals 2

    iget v0, p0, Ll0/I;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Ll0/W;

    iget-object v1, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v1, Ll0/V;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Ll0/W;

    iget-object p1, p1, Ll0/W;->b:Landroid/graphics/Rect;

    iget p1, p1, Landroid/graphics/Rect;->bottom:I

    add-int/2addr v1, p1

    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int/2addr v1, p1

    return v1

    :pswitch_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Ll0/W;

    iget-object v1, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v1, Ll0/V;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Ll0/W;

    iget-object p1, p1, Ll0/W;->b:Landroid/graphics/Rect;

    iget p1, p1, Landroid/graphics/Rect;->right:I

    add-int/2addr v1, p1

    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    add-int/2addr v1, p1

    return v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final d(Landroid/view/View;)I
    .locals 2

    iget v0, p0, Ll0/I;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Ll0/W;

    iget-object v1, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v1, Ll0/V;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ll0/V;->z(Landroid/view/View;)I

    move-result p1

    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    add-int/2addr p1, v1

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int/2addr p1, v0

    return p1

    :pswitch_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Ll0/W;

    iget-object v1, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v1, Ll0/V;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ll0/V;->A(Landroid/view/View;)I

    move-result p1

    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    add-int/2addr p1, v1

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    add-int/2addr p1, v0

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final e(Landroid/view/View;)I
    .locals 2

    iget v0, p0, Ll0/I;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Ll0/W;

    iget-object v1, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v1, Ll0/V;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ll0/V;->A(Landroid/view/View;)I

    move-result p1

    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    add-int/2addr p1, v1

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    add-int/2addr p1, v0

    return p1

    :pswitch_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Ll0/W;

    iget-object v1, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v1, Ll0/V;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ll0/V;->z(Landroid/view/View;)I

    move-result p1

    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    add-int/2addr p1, v1

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int/2addr p1, v0

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final f(Landroid/view/View;)I
    .locals 2

    iget v0, p0, Ll0/I;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Ll0/W;

    iget-object v1, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v1, Ll0/V;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Ll0/W;

    iget-object p1, p1, Ll0/W;->b:Landroid/graphics/Rect;

    iget p1, p1, Landroid/graphics/Rect;->top:I

    sub-int/2addr v1, p1

    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    sub-int/2addr v1, p1

    return v1

    :pswitch_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Ll0/W;

    iget-object v1, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v1, Ll0/V;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Ll0/W;

    iget-object p1, p1, Ll0/W;->b:Landroid/graphics/Rect;

    iget p1, p1, Landroid/graphics/Rect;->left:I

    sub-int/2addr v1, p1

    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    sub-int/2addr v1, p1

    return v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final g()I
    .locals 1

    iget v0, p0, Ll0/I;->f:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    iget v0, v0, Ll0/V;->o:I

    return v0

    :pswitch_0
    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    iget v0, v0, Ll0/V;->n:I

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final i()I
    .locals 2

    iget v0, p0, Ll0/I;->f:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    iget v1, v0, Ll0/V;->o:I

    invoke-virtual {v0}, Ll0/V;->D()I

    move-result v0

    sub-int/2addr v1, v0

    return v1

    :pswitch_0
    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    iget v1, v0, Ll0/V;->n:I

    invoke-virtual {v0}, Ll0/V;->F()I

    move-result v0

    sub-int/2addr v1, v0

    return v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final j()I
    .locals 1

    iget v0, p0, Ll0/I;->f:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    invoke-virtual {v0}, Ll0/V;->D()I

    move-result v0

    return v0

    :pswitch_0
    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    invoke-virtual {v0}, Ll0/V;->F()I

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final k()I
    .locals 1

    iget v0, p0, Ll0/I;->f:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    iget v0, v0, Ll0/V;->m:I

    return v0

    :pswitch_0
    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    iget v0, v0, Ll0/V;->l:I

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final l()I
    .locals 1

    iget v0, p0, Ll0/I;->f:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    iget v0, v0, Ll0/V;->l:I

    return v0

    :pswitch_0
    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    iget v0, v0, Ll0/V;->m:I

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final m()I
    .locals 1

    iget v0, p0, Ll0/I;->f:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    invoke-virtual {v0}, Ll0/V;->G()I

    move-result v0

    return v0

    :pswitch_0
    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    invoke-virtual {v0}, Ll0/V;->E()I

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final n()I
    .locals 3

    iget v0, p0, Ll0/I;->f:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    iget v1, v0, Ll0/V;->o:I

    invoke-virtual {v0}, Ll0/V;->G()I

    move-result v2

    sub-int/2addr v1, v2

    invoke-virtual {v0}, Ll0/V;->D()I

    move-result v0

    sub-int/2addr v1, v0

    return v1

    :pswitch_0
    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    iget v1, v0, Ll0/V;->n:I

    invoke-virtual {v0}, Ll0/V;->E()I

    move-result v2

    sub-int/2addr v1, v2

    invoke-virtual {v0}, Ll0/V;->F()I

    move-result v0

    sub-int/2addr v1, v0

    return v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final p(Landroid/view/View;)I
    .locals 2

    iget v0, p0, Ll0/I;->f:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    iget-object v1, p0, LZ/g;->e:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Rect;

    invoke-virtual {v0, p1, v1}, Ll0/V;->K(Landroid/view/View;Landroid/graphics/Rect;)V

    iget p1, v1, Landroid/graphics/Rect;->bottom:I

    return p1

    :pswitch_0
    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    iget-object v1, p0, LZ/g;->e:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Rect;

    invoke-virtual {v0, p1, v1}, Ll0/V;->K(Landroid/view/View;Landroid/graphics/Rect;)V

    iget p1, v1, Landroid/graphics/Rect;->right:I

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final q(Landroid/view/View;)I
    .locals 2

    iget v0, p0, Ll0/I;->f:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    iget-object v1, p0, LZ/g;->e:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Rect;

    invoke-virtual {v0, p1, v1}, Ll0/V;->K(Landroid/view/View;Landroid/graphics/Rect;)V

    iget p1, v1, Landroid/graphics/Rect;->top:I

    return p1

    :pswitch_0
    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    iget-object v1, p0, LZ/g;->e:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Rect;

    invoke-virtual {v0, p1, v1}, Ll0/V;->K(Landroid/view/View;Landroid/graphics/Rect;)V

    iget p1, v1, Landroid/graphics/Rect;->left:I

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final r(I)V
    .locals 1

    iget v0, p0, Ll0/I;->f:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    invoke-virtual {v0, p1}, Ll0/V;->P(I)V

    return-void

    :pswitch_0
    iget-object v0, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v0, Ll0/V;

    invoke-virtual {v0, p1}, Ll0/V;->O(I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
